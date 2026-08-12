# ServerGuard

A lightweight PaperMC plugin made to change vanilla Minecraft mechanics.

Every ServerGuard feature is **disabled by default**, you can change the "Rules" in the config file that is created after first lunch OR using the /serverguard command in game.

## Requirements

- Paper 1.21+
- Java 21+
- Maven 3.9+ (for building)

## Features

ServerGuard can disable:

- Crystal PvP damage, knockback, and block damage
- Mace enchanting through enchanting tables and anvils
- Villager and wandering trader trading
- Ender pearl usage with a configurable cooldown
- Phantom spawning
- Weather changes
- Sleeping
- Hunger
- Elytra flight
- Fire spread and block burning
- Enderman, Wither, and Ender Dragon block griefing
- Creeper block damage
- TNT block damage
- Nether portal creation
- Travel to the End
- Travel to the Nether

## Installation

1. Download or build the plugin jar.
2. Place `ServerGuard-1.5.0.jar` into your server's `plugins` folder.
3. Start or restart the server.

## Configuration

As briefly mentioned above, rules are located in:

```text
plugins/ServerGuard/config.yml
```
 
You can also use the in-game `/ServerGuard` command


## Commands

| Command | Description |
| --- | --- |
| `/serverguard list` | Displays all available rules and their current values |
| `/serverguard set <rule> <on\|off>` | Enables or disables a rule |
| `/serverguard set pearl <seconds>` | Sets the ender pearl cooldown |
| `/serverguard reload` | Reloads the configuration from disk |

Changes made with `/serverguard` are saved directly to `config.yml` and remain active after server restarts.

## Rule Names

Use these names with `/serverguard set`:

```text
crystal
mace
trading
pearl
phantom
weather
sleep
hunger
elytra
fire
enderman
creeper
tnt
portal
end
nether
```

## Permissions

| Permission | Description | Default |
| --- | --- | --- |
| `serverguard.admin` | Full ServerGuard administration | Operator |
| `serverguard.allowrulechanging` | Allows `/serverguard set` and `/serverguard list` | Operator |
| `serverguard.reload` | Allows `/serverguard reload` | Operator |

`serverguard.admin` includes the other ServerGuard permissions.

## Building

Clone the repository and run:

```bash
mvn package
```

The compiled plugin will be created at:

```text
target/ServerGuard-1.5.0.jar
```

## Compatibility

ServerGuard is made to work with the Paper API ONLY, even tho I intend to make test and make it work for Spigot/Bukkit/Purpur

## Licence 

MIT License

Copyright (c) 2026 Jorelium

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
