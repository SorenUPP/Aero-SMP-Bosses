"""Draws the Spider Queen's bar into assets/aerosmpbosses/textures/gui/spiderqueen/. Run from the project folder:
    python tools/spiderqueen/make_spider_bar.py

web_frame.png (140x19, hollow where the health shows), web_fill.png (224x5, two identical halves so it can scroll)
and hanger.png (9x7, the little spider that hangs from the bar).
"""
import math, random
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / "shared"))
from bars import *
from convert_bbmodel import ASSETS, write_png

COLOURS = {"o": (14, 9, 14), "c": (58, 42, 50), "C": (96, 72, 78), "r": (206, 24, 34), "R": (255, 96, 72),
           "s": (232, 232, 224), "S": (158, 158, 160)}

# A queen seen from above, head down, with a red hourglass on her back
EMBLEM = [
    ".o.........o.",
    "o.o.......o.o",
    "o..o.ooo.o..o",
    "....oCCCo....",
    ".oo.crrrc.oo.",
    "o..oCcrcCo..o",
    "...ocrrrco...",
    ".oooocccoooo.",
    "o...oCCCo...o",
    "o..oRcccRo..o",
    "..o.ocroc.o..",
    ".o..s...s..o.",
    ".o.........o."]

HANGER = [
    "o..ooo..o",
    ".o.cCc.o.",
    "..ocrco..",
    "ooocccooo",
    "..oRcRo..",
    ".o.s.s.o.",
    "o.......o"]


def blank(width, height):
    return [[b"\0\0\0\0"] * width for _ in range(height)]


def stamp(img, art, left, top):
    for j, row in enumerate(art):
        for i, key in enumerate(row):
            if key != ".":
                img[top + j][left + i] = rgba(COLOURS[key])


def web_frame():
    """A rim of chitin bound with silk, thorned like a leg, with a queen at each end."""
    rng = random.Random("web")
    img = blank(FRAME_W, FRAME_H)

    def put(x, y, c, alpha=255):
        if 0 <= x < FRAME_W and 0 <= y < FRAME_H:
            img[y][x] = rgba(c, alpha)

    for x in range(BAR_X - 2, BAR_X + BAR_W + 2):
        for y in range(BAR_Y - 2, BAR_Y + BAR_H + 2):
            if BAR_X <= x < BAR_X + BAR_W and BAR_Y <= y < BAR_Y + BAR_H:
                continue
            ring = max(BAR_X - x, x - (BAR_X + BAR_W - 1), BAR_Y - y, y - (BAR_Y + BAR_H - 1))
            shell = COLOURS["C"] if x % 7 == 0 else COLOURS["c"]
            put(x, y, shell if ring == 1 else COLOURS["o"])

    # Hooked hairs along the rim
    for x in range(BAR_X + 5, BAR_X + BAR_W - 4, 7):
        put(x, BAR_Y - 3, COLOURS["o"])
        put(x + 1, BAR_Y - 4, COLOURS["o"])
        put(x + 3, BAR_Y + BAR_H + 2, COLOURS["o"])
        put(x + 2, BAR_Y + BAR_H + 3, COLOURS["o"])

    # Silk wound round the rim here and there
    x = BAR_X + 9
    while x < BAR_X + BAR_W - 8:
        for strand in range(rng.randint(2, 3)):
            for step, y in enumerate((BAR_Y - 2, BAR_Y - 1)):
                put(x + strand * 2 + step, y, COLOURS["s" if step else "S"])
            for step, y in enumerate((BAR_Y + BAR_H, BAR_Y + BAR_H + 1)):
                put(x + strand * 2 + step + 2, y, COLOURS["S" if step else "s"])
        x += rng.randint(19, 27)

    for left in (0, FRAME_W - 13):
        stamp(img, EMBLEM, left, BAR_Y - 4)
    return img


def web_fill():
    """Dark red, with veins that wind along it and a few bright beads."""
    rng = random.Random("veins")
    beads = {(rng.randrange(BAR_W), rng.randrange(1, BAR_H - 1)) for _ in range(9)}
    img = []
    for y in range(BAR_H):
        row = []
        for x in range(BAR_W):
            turn = math.tau * x / BAR_W
            c = mix((112, 8, 28), (178, 20, 40), 0.5 + 0.5 * math.sin(turn * 7 + y * 0.9))
            if y == round(2 + 1.6 * math.sin(turn * 5)):
                c = (78, 4, 34)
            if y == 0:
                c = mix(c, (255, 130, 120), 0.45)
            elif y == BAR_H - 1:
                c = mix(c, (20, 0, 14), 0.45)
            if (x, y) in beads:
                c = (255, 118, 92)
            row.append(rgba(c))
        img.append(row + row)
    return img


def hanger():
    img = blank(len(HANGER[0]), len(HANGER))
    stamp(img, HANGER, 0, 0)
    return img


if __name__ == "__main__":
    out = ASSETS / "textures/gui/spiderqueen"
    out.mkdir(parents=True, exist_ok=True)
    write_png(out / "web_frame.png", web_frame())
    write_png(out / "web_fill.png", web_fill())
    write_png(out / "hanger.png", hanger())
