# RznnSecurity

Java/Spigot plugin that adds an extra verification step before any player can become OP. It intercepts `/op`, sends a one‑time PIN to a Discord webhook, and requires the player to confirm with `/rznnverify <pin>`. It also tracks player IPs and automatically removes OP if the stored IP changes.

## What it does
- Blocks direct `/op` usage and generates a 6‑digit PIN for the requesting player.
- Posts the PIN, player name, and current IP to a Discord webhook (`config.yml`).
- Grants OP only after the player runs `/rznnverify <pin>`.
- Stores each player’s IP on first join; if their IP changes on a later join, OP is revoked and the player is notified.

## Commands
- `/rznnverify <pin>` — verifies the Discord PIN and grants OP on success. Alias: `/verify`.
- `/rznnclear` — clears your pending PIN so you can trigger a fresh one.

## Configuration
`src/main/resources/config.yml`
- `webhook`: Discord webhook URL that receives OP requests.
- `ips`: Auto‑maintained map of player names to last‑seen IPs (do not edit manually).

## Build
Requires Java 8+ (compiled for 1.8) and Maven.
```
mvn -q package
```
Output: `target/rznn-security-1.1.0.jar`

## Deploy
1. Place the jar in your server’s `plugins/` folder.
2. Update `config.yml` with your Discord webhook.
3. Start/restart the server. The plugin registers automatically.

## Notes
- Built against Paper API 1.20.4 (provided scope) on Java 17 — compatible with Paper 1.17+; should also run on modern Spigot forks, but Paper is recommended.
- OP is only granted after successful PIN verification; failed or missing verification leaves the player non-OP.

## Releases
- Prebuilt jar: see GitHub Releases (e.g., tag `v1.1.0` includes `rznn-security-1.1.0.jar`).
- Maven (GitHub Packages): repository `https://maven.pkg.github.com/Ariqq123/rznnverify` with coordinates `com.rznn:rznn-security:1.1.0` (provided scope).
