# DinoGame

A clone of the Chrome dinosaur game, originally made in AP Computer Science. Press space to jump over the incoming cacti.

## Requirements

- **Java 11 or later** — download from [Adoptium](https://adoptium.net/) (works on macOS, Windows, Linux)
- **Maven 3.6+** — download from [maven.apache.org](https://maven.apache.org/download.cgi)
- **Processing core.jar** — see setup below
- **Game assets** — see setup below

## Setup

### 1. Get core.jar

`core.jar` is the Processing graphics library. It is not on Maven Central.

**Option A** — copy from the VideoFilters project in this repo:
```bash
cp ../VideoFilters/lib/core.jar lib/core.jar
```

**Option B** — download from [Processing releases](https://github.com/processing/processing/releases), open the `.zip`/`.dmg`, and copy `core.jar` from inside the `core/library/` folder into `lib/`.

### 2. Get the game assets

The game expects image files one directory up from this project, in `../assets/`:

```
java-stuff/
├── assets/
│   ├── cactus1.png
│   └── t_rex_running1.png
└── DinoGame/
```

Place your cactus and T-Rex sprite images there. PNG files with transparent backgrounds work best.

## Building

```bash
mvn compile

# Package into a runnable JAR (output: out/dino-game-1.0-SNAPSHOT.jar)
mvn package
```

## Running

```bash
java -jar out/dino-game-1.0-SNAPSHOT.jar

# Or via Maven
mvn exec:java -Dexec.mainClass=Main
```

Must be run from the `DinoGame/` project root so the `../assets/` path resolves correctly.

## Controls

| Key | Action |
|---|---|
| `Space` | Jump (only works when on the ground) |

## Project Structure

```
DinoGame/
├── src/
│   ├── Main.java    # Entry point — launches the Processing sketch
│   ├── Game.java    # PApplet subclass — game loop, background, key handling
│   ├── TRex.java    # Player character — jump physics and ground detection
│   └── Cactus.java  # Obstacle — scrolls left, resets when off-screen
├── lib/
│   └── core.jar     # Processing core (not tracked — add manually, see Setup)
└── pom.xml
```

## How It Works

- `Game.draw()` runs every frame: clears the screen, moves cacti, draws the T-Rex
- `TRex` applies a constant downward gravity (`-0.4`) each frame when airborne; `istrexground()` clamps it back to y=150
- Each `Cactus` moves left at 7px/frame and resets to a random x between 800–1200 when it goes off-screen
