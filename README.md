# HubParkourVelocity

Velocity-side companion plugin for `parkour-remake`.

It listens for record announcements sent from Bukkit/Purpur servers over the `hubparkour:records` plugin messaging channel and rebroadcasts them to every connected player on the proxy.

## Features

- Rebroadcasts parkour record announcements from backend servers to the whole Velocity network
- Uses the same plugin messaging channel as `parkour-remake`
- Keeps parkour gameplay logic on the game server and proxy-wide messaging on Velocity
- Very small footprint with no external config required

## Requirements

- Velocity `3.3.0-SNAPSHOT` API at build time
- A Velocity proxy network
- `parkour-remake` installed on the backend server that should send record announcements
- Java 21 for building this project

## Runtime Behavior

The plugin registers the `hubparkour:records` channel and waits for UTF messages sent by backend servers.

When a message is received from a server connection:

- it is decoded as a UTF string
- parsed with Velocity's legacy serializer
- broadcast to all online players on the proxy

## Installation

1. Build the project with Gradle.
2. Put the resulting jar into your Velocity `plugins` folder.
3. Install and configure `parkour-remake` on the backend server.
4. Make sure `parkour-remake` has Velocity announcements enabled in its config.
5. Restart the proxy.

## Building

```bash
./gradlew build
```

## Configuration

This plugin currently has **no standalone config file**.

All formatting and announcement generation are controlled by `parkour-remake` on the backend server.

## Related Project

- `parkour-remake` — Bukkit/Purpur-side parkour plugin with leaderboards, storage, and record broadcasting

## Development Notes

- Plugin ID: `hubparkour-velocity`
- Messaging channel: `hubparkour:records`
- Main class: `org.ayosynk.hubparkour.velocity.HubParkourVelocityPlugin`
