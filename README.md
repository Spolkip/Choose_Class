# Choose_Class

A Paper plugin for choosing an RPG class and race through in-game inventory menus. Classes issue one ability item. Races are stored on the player independently of their class.

| Class selection | Race selection |
| --- | --- |
| ![The class selection menu open in Minecraft](docs/class-menu.jpg) | ![The race selection menu open in Minecraft](docs/race-menu.jpg) |

## Install

Choose_Class targets Paper 1.20.6 and Java 21. Download the JAR from [GitHub Releases](https://github.com/Spolkip/Choose_Class/releases/latest), put it in the server's `plugins/` directory and start the server.

## Commands

| Command | Behavior |
| --- | --- |
| `/class`, `/choose` | Open the class menu. Right-click a class to preview it. Left-click to equip the class item and confirm the selection. |
| `/race` | Choose Goblin, Dwarf, Vampire, or Elf. Race selection stores a label and leaves equipment intact. |
| `/choosereload` | Reload `config.yml`. Requires `chooseclass.reload`, granted to operators by default. |

The Archer receives a multishot bow, the Rogue receives Fire of Invisibility, the Warrior receives the Holy Sword, and the Wizard receives a magic wand. To change classes, keep a free storage slot or a previously issued item in a storage slot that the plugin can reuse. Choose_Class replaces only loadout items bearing your player ID in your inventory. Older unmarked items are preserved.

## Configuration

Edit `plugins/Choose_Class/config.yml` and run `/choosereload` to apply the cooldowns. Set a value to `0` to disable that menu's cooldown. Operators bypass both cooldowns.

```yaml
cooldowns:
  class-seconds: 10
  race-seconds: 10
```

## Build and test

Run `./gradlew build` on macOS or Linux, or `.\gradlew.bat build` on Windows. The build runs JUnit tests, expands the plugin version in the packaged descriptor, and writes the JAR to `build/libs/`.

The tests check command metadata, permissions, menu selection mappings, and inventory slot planning. For a live smoke test, open each menu, try empty slots and shift-clicks, preview a class, and change class with a full inventory that contains an issued item. Try a full inventory without an issued item as well. The class should stay the same and all items should remain in place.
