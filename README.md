# AERO SMP Bosses

A NeoForge mod for Minecraft 1.21.1 that adds two bosses: a disciple of Glacier and a spider queen.

## Bosses

### Harrow, Disciple of Glacier

A much weaker follower of Glacier, with a carved pumpkin head.

- **First phase:** punches, sweeps, and tears a crystal from its back to slam the ground.
- **Second phase** (half health): screams, turns dark red and draws a great sword from its back. It cleaves, swipes, slides in a full spin and drives the blade into the ground. Its ground slams cause Wither.

Spawn it with the **Harrow Spawn Egg** from the creative spawn eggs tab. Its attacks never change blocks.

### Spider Queen (mini boss)

A broodmother twice the size of a spider. She never bites.

- **Web:** she rears up and spits web. A hit deals damage and holds you in place for three seconds, while she backs away. A shield blocks it.
- **Brood:** every tenth hit she takes calls three small, fast green cave spiders and one big armored spider. No new brood comes while any of them are left.
- Her young vanish after 45 seconds, or when she dies.

Spawn her with the **Spider Queen Spawn Egg** from the creative spawn eggs tab. Her attacks never change blocks.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.229 or newer
- Java 21

## Building

```
./gradlew build
```

The mod is written to `build/libs/AeroSmpBosses.jar`. To start a development client, run `./gradlew runClient`.

## Project layout

Each boss has its own folder, and `shared` holds what both use.

| Part | Harrow | Spider Queen |
| --- | --- | --- |
| Code, in `src/main/java/com/example/aerosmpbosses/` | `harrow/` | `spiderqueen/` |
| Models and textures, in `src/main/resources/assets/aerosmpbosses/` | `.../harrow/` | `.../spiderqueen/` |
| Blockbench sources | `models/harrow/` | `models/spiderqueen/` |
| Generator scripts | `tools/harrow/` | `tools/spiderqueen/` |

## Models and textures

After editing a Blockbench source, regenerate the game files with Python:

```
python tools/shared/convert_bbmodel.py models/harrow/evilpumpkingolem.bbmodel evilpumpkingolem
python tools/shared/convert_bbmodel.py models/spiderqueen/webshot.bbmodel webshot
python tools/shared/convert_bbmodel.py models/spiderqueen/webwrap.bbmodel webwrap
python tools/spiderqueen/make_skins.py
python tools/spiderqueen/make_spider_bar.py
```

## License

All Rights Reserved.
