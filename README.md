# Arena Telemetry

[Open the public dashboard](https://darpen24.github.io/arena-telemetry/)

Arena Telemetry is a systems engineering project built around a C++17 arena simulator and a Java 17 telemetry collector. The simulator emits match events as JSON over UDP. The collector design tracks event delivery, aggregates player statistics, and flags unusual accuracy and movement speed.

## Try the dashboard

Use the **Sample scenario** selector to compare a clean match, a flagged player, and packet loss. Each scenario shows event counts, packet health, player performance, and detector alerts. The public page runs entirely in the browser with illustrative data.

## Repository status

The static demo is in `docs/index.html`. The simulator and collector source import is pending.
