# Gateway

A lightweight Minecraft plugin for customizing join, leave, and first-join messages.

## Features

- Customizable join/leave/first-join messages
- Toggle each message type on/off
- Staff incognito mode (hide join/leave messages)
- MiniMessage formatting support
- Persistent incognito data

## Commands

| Command | Description | Permission |
|---------|-------------|------------|
| `/gatewayreload` | Reload configuration | `gateway.reload` |
| `/incognito` | Toggle incognito mode | `gateway.incognito` |

## Configuration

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

## Placeholders

- `{player}` - Player's name

## Requirements

- Paper 1.21.x
- Java 21
