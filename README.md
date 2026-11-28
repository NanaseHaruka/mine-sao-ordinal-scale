# MythosCore V1.0 (Starter)

Initial source project for Mythos Chronicles RPG Core.

## Requirements
- Paper server (target: 26.3)
- Java 25
- Gradle

## Build
Run `gradle build`. The plugin JAR will be under `build/libs/`.

## Install
Copy the JAR into `plugins/` and restart the server.

## Commands
- `/mythos info`
- `/mythos exp <player> <amount>` (admin)
- `/stats`
- `/stats str <amount>` (also int, agi, vit)

## Important
This starter is an initial implementation. Validate API compatibility against the exact Paper 26.3 build before production use. SQLite operations currently run synchronously and should be moved to an asynchronous persistence layer before a live, high-load server. Mana is derived/configured but not yet implemented as a spendable resource. This V1.0 does not yet include MythicMobs/Oraxen/Vault integration or a graphical HUD.
