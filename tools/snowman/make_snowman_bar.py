"""Draws the Evil Snowman's bar into assets/aerosmpbosses/textures/gui/snowman/. Run from the project folder:
    python tools/snowman/make_snowman_bar.py

frost_frame.png (140x19, hollow where the health shows) and frost_fill.png (224x5, two identical halves).
"""
import math
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / "shared"))
from bars import *
from convert_bbmodel import ASSETS, write_png

COLOURS = {"o": (20, 26, 40), "w": (250, 253, 255), "s": (176, 204, 232), "p": (214, 122, 24), "P": (246, 164, 48),
           "d": (150, 76, 14), "g": (70, 110, 46), "k": (40, 14, 6), "r": (240, 30, 24)}

# His carved pumpkin, with the one red eye
EMBLEM = [
    ".....gg.....",
    "..ooogoooo..",
    ".oPPPPPPPPo.",
    "oPpkppppkkpo",
    "oPkkkppkrkpo",
    "opkkkppkkkpo",
    "opppppppppdo",
    "opkpkkkkpkdo",
    "opkkkkkkkkdo",
    ".opkppkppdo.",
    "..oooooooo.."]


def blank():
    return [[b"\0\0\0\0"] * FRAME_W for _ in range(FRAME_H)]


def frost_frame():
    """A rim of packed snow with icicles under it and a pumpkin at each end."""
    img = blank()

    def put(x, y, c):
        if 0 <= x < FRAME_W and 0 <= y < FRAME_H:
            img[y][x] = rgba(c)

    for x in range(BAR_X - 2, BAR_X + BAR_W + 2):
        for y in range(BAR_Y - 2, BAR_Y + BAR_H + 2):
            if BAR_X <= x < BAR_X + BAR_W and BAR_Y <= y < BAR_Y + BAR_H:
                continue
            ring = max(BAR_X - x, x - (BAR_X + BAR_W - 1), BAR_Y - y, y - (BAR_Y + BAR_H - 1))
            put(x, y, (COLOURS["w"] if y < BAR_Y else COLOURS["s"]) if ring == 1 else COLOURS["o"])

    # Drifts heaped along the top, icicles hanging underneath
    for x in range(BAR_X + 1, BAR_X + BAR_W - 1):
        height = round(1.2 + math.sin(x * 0.35) + 0.6 * math.sin(x * 0.9))
        for i in range(max(0, height)):
            put(x, BAR_Y - 2 - i, COLOURS["w"])
        put(x, BAR_Y - 2 - max(0, height), COLOURS["o"])
    for i, x in enumerate(range(BAR_X + 6, BAR_X + BAR_W - 4, 9)):
        length = (3, 2, 4)[i % 3]
        for step in range(length):
            put(x, BAR_Y + BAR_H + 2 + step, COLOURS["w" if step == length - 1 else "s"])
            if step < length - 2:
                put(x + 1, BAR_Y + BAR_H + 2 + step, COLOURS["s"])

    for left in (1, FRAME_W - 13):
        for j, row in enumerate(EMBLEM):
            for i, key in enumerate(row):
                if key != ".":
                    put(left + i, BAR_Y - 4 + j, COLOURS[key])
    return img


def frost_fill():
    """Cold blue with flecks of snow."""
    flecks = {(x, 1 + x * 7 % 3) for x in range(3, BAR_W, 11)}
    img = []
    for y in range(BAR_H):
        row = []
        for x in range(BAR_W):
            c = mix((70, 140, 214), (128, 196, 244), 0.5 + 0.5 * math.sin(math.tau * x / BAR_W * 6 + y))
            if y == 0:
                c = mix(c, (255, 255, 255), 0.55)
            elif y == BAR_H - 1:
                c = mix(c, (20, 44, 96), 0.4)
            if (x, y) in flecks:
                c = (250, 253, 255)
            row.append(rgba(c))
        img.append(row + row)
    return img


if __name__ == "__main__":
    out = ASSETS / "textures/gui/snowman"
    out.mkdir(parents=True, exist_ok=True)
    write_png(out / "frost_frame.png", frost_frame())
    write_png(out / "frost_fill.png", frost_fill())
