# Shadow Dungeon

Shadow Dungeon is a top-down dungeon crawler game built with Java and the Bagel game engine. Players navigate through various rooms, defeat enemies, collect items, and upgrade their character to reach the end.

## Features

- **Two Playable Characters**:
  - **Robot**: Earns more money per kill (+5$ per kill).
  - **Marine**: Takes no damage in rivers.
- **Dynamic Gameplay**:
  - Multiple room types: Preparation, Battle, and End rooms.
  - Interactive environment with obstacles and doors.
- **Store System**: Purchase health potions and weapon upgrades using collected coins.
- **Combat**: Ranged combat system with different weapon levels and enemy types.

## Controls

| Action | Key / Input |
|--------|-------------|
| **Move** | `W`, `A`, `S`, `D` |
| **Shoot** | Mouse Left / Right Click |
| **Aim** | Mouse Cursor |
| **Select Character** | `R` (Robot) or `M` (Marine) |
| **Pause / Open Store** | `SPACE` |
| **Exit Game** | `ESC` |

## Requirements

- Java 17 or higher
- Maven

## Installation and Running

1. **Clone the repository** (if you haven't already):
   ```bash
   git clone <repository-url>
   ```

2. **Navigate to the project directory**:
   ```bash
   cd ShadowDungeonP2
   ```

3. **Build the project**:
   ```bash
   mvn clean install
   ```

4. **Run the game**:
   You can run the game using Maven:
   ```bash
   mvn compile exec:java -Dexec.mainClass="ShadowDungeon"
   ```
   
   *Note: Ensure you have the necessary graphics libraries (LWJGL) supported by your operating system, which are handled by the Maven dependencies.*

## Project Structure

- `src/`: Source code files.
  - `ShadowDungeon.java`: Main game class.
  - `Player.java`: Player logic and controls.
  - `Room.java` & subclasses: Room management.
- `res/`: Game assets (images, properties files).
- `pom.xml`: Maven configuration and dependencies.
