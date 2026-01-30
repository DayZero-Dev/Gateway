# Gateway

A lightweight Minecraft plugin for customizing join, leave, and first-join messages.

## Features

- Customizable join/leave/first-join messages via config
- Toggle each message type on/off
- Staff incognito mode (hide join/leave messages)
- MiniMessage formatting support
- Persistent incognito data across restarts
- Localized messages via messages.yml
- {player} placeholder support

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/gateway reload` | Reload configuration and messages | `gateway.reload` |
| `/gateway incognito` | Toggle incognito mode | `gateway.incognito` |
| `/incognito` | Toggle incognito mode (alias) | `gateway.incognito` |

## Configuration

**config.yml:**
```yaml
join:
  enabled: true
  message: "<yellow>{player} has joined the server."

leave:
  enabled: true
  message: "<gray>{player} has left the server."

first-join:
  enabled: true
  message: "<gold>Welcome {player} to the server for the first time!"
```

**messages.yml:**
```yaml
command:
  gateway:
    usage: "<yellow>Usage: <white>/gateway <reload|incognito>"
    unknown: "<red>Unknown subcommand. Use <white>/gateway reload<red> or <white>/gateway incognito<red>."
  reload:
    success: "<green>Gateway configuration and messages reloaded."
  incognito:
    enabled: "<green>Incognito mode <white>enabled<green>. Your join/leave messages are now hidden."
    disabled: "<green>Incognito mode <white>disabled<green>. Your join/leave messages are now visible."

error:
  no-permission: "<red>You don't have permission to do this."
  player-only: "<red>This command can only be used by players."
```

## Placeholders

- `{player}` - Player's name

## Permissions

- `gateway.use` - Access to gateway commands (default: true)
- `gateway.reload` - Reload config and messages (default: op)
- `gateway.incognito` - Toggle incognito mode (default: op)

## Requirements

- Paper 1.21.x
- Java 21
