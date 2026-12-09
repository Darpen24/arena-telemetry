# Arena Telemetry

[Play Target Rush](https://darpenbhandari.com/arena-telemetry/play.html) · [Open the dashboard](https://darpenbhandari.com/arena-telemetry/)

Target Rush is a 20-second browser game. Click or tap the glowing targets and compare hits, shots, and accuracy across rounds. The C++17 engine handles target placement and hit detection. GitHub Actions compiles the engine to WebAssembly, and the browser draws the arena and records completed rounds.

## Round telemetry

Completed rounds are saved in the current browser profile. Use **Download rounds CSV** to get up to 100 recent rounds. Each row has a round UUID, UTC finish time, duration in milliseconds, shots, and hits. The public page keeps round data in the browser.

To validate and store an export on your computer, use JDK 17+ from the repository root:

    java java/RoundStore.java /path/to/arena-rounds.csv

The importer writes one file per round to arena-data/rounds/ by default. Importing the same export again skips identical rounds. An optional second argument sets a different storage directory.

## Dashboard

The dashboard shows illustrative flagged-player, clean-match, and packet-loss scenarios. The live game has its own round-history table. The original C++ bot simulator and Java UDP collector are pending import.
