# AERO SMP Bosses

A NeoForge mod for Minecraft 1.21.1 that adds three bosses: a disciple of Glacier, a spider queen and an evil snowman.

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

### Evil Snowman

A snow golem gone bad, half as big again as an ordinary one, with 140 health and a frost boss bar of his own.

- **Snowballs:** his only attack. He walks into range and throws one every second and a half. It homes in on you and deals 4.5 damage, so moving will not dodge it. A shield blocks it, and so does a wall.

Spawn him with the **Evil Snowman Spawn Egg** from the creative spawn eggs tab.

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

| Part | Harrow | Spider Queen | Evil Snowman |
| --- | --- | --- | --- |
| Code, in `src/main/java/com/example/aerosmpbosses/` | `harrow/` | `spiderqueen/` | `snowman/` |
| Models and textures, in `src/main/resources/assets/aerosmpbosses/` | `.../harrow/` | `.../spiderqueen/` | `.../snowman/` |
| Blockbench sources | `models/harrow/` | `models/spiderqueen/` | `models/snowman/` |
| Generator scripts | `tools/harrow/` | `tools/spiderqueen/` | `tools/snowman/` |

## Models and textures

After editing a Blockbench source, regenerate the game files with Python:

```
python tools/shared/convert_bbmodel.py models/harrow/evilpumpkingolem.bbmodel evilpumpkingolem
python tools/shared/convert_bbmodel.py models/snowman/evilsnowman.bbmodel evilsnowman
python tools/shared/convert_bbmodel.py models/spiderqueen/webshot.bbmodel webshot
python tools/shared/convert_bbmodel.py models/spiderqueen/webwrap.bbmodel webwrap
python tools/spiderqueen/make_skins.py
python tools/snowman/make_snowman_bar.py
python tools/spiderqueen/make_spider_bar.py
```

## License

All Rights Reserved.
