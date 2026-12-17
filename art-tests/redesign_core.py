# -*- coding: utf-8 -*-
"""Shared 24x24 pixel-art pipeline mirroring Kotlin's PixelGrid24 ops."""
import os
from PIL import Image, ImageDraw

ROOT = os.path.dirname(os.path.abspath(__file__))


def R(*parts):
    s = ""
    for p in parts:
        if isinstance(p, int):
            s += "." * p
        else:
            s += p
    if len(s) != 24:
        raise ValueError("row length %d != 24: %r" % (len(s), s))
    return s


class Grid:
    def __init__(self, rows):
        self.g = [list(r) for r in rows]
        self.ops = []
        if len(self.g) != 24 or any(len(r) != 24 for r in self.g):
            raise ValueError("base must be 24x24")

    def _raw(self, x, y, ch):
        if 0 <= x < 24 and 0 <= y < 24:
            self.g[y][x] = ch

    def set(self, x, y, ch):
        self._raw(x, y, ch)
        self.ops.append(("set", (x, y, ch)))
        return self

    def fill(self, x, y, w, h, ch):
        for yy in range(y, y + h):
            for xx in range(x, x + w):
                self._raw(xx, yy, ch)
        self.ops.append(("fillRect", (x, y, w, h, ch)))
        return self

    def patch(self, x, y, pattern):
        for dy, row in enumerate(pattern):
            for dx, ch in enumerate(row):
                if ch != "_":
                    self._raw(x + dx, y + dy, ch)
        self.ops.append(("patch", (x, y, tuple(pattern))))
        return self

    def shift(self, dx, dy):
        ng = [["."] * 24 for _ in range(24)]
        for y in range(24):
            for x in range(24):
                nx, ny = x + dx, y + dy
                if 0 <= nx < 24 and 0 <= ny < 24:
                    ng[ny][nx] = self.g[y][x]
        n = Grid(["".join(r) for r in ng])
        n.ops = list(self.ops) + [("shift", (dx, dy))]
        return n

    def squash(self, split=12):
        ng = [["."] * 24 for _ in range(24)]
        for y in range(24):
            dy = min(y + 2, 23) if y < split else min(y + 1, 23)
            for x in range(24):
                if self.g[y][x] != ".":
                    ng[dy][x] = self.g[y][x]
        n = Grid(["".join(r) for r in ng])
        n.ops = list(self.ops) + [("squashDown", (split,))]
        return n

    def rows(self):
        return ["".join(r) for r in self.g]


def hex_to_rgb(h):
    h = h.lstrip("#")
    return (int(h[0:2], 16), int(h[2:4], 16), int(h[4:6], 16))


def render(rows, palette, scale=12, bg=(30, 55, 70)):
    im = Image.new("RGB", (24 * scale, 24 * scale), bg)
    for y, row in enumerate(rows):
        for x, ch in enumerate(row):
            if ch in palette and ch != ".":
                col = hex_to_rgb(palette[ch])
                for dy in range(scale):
                    for dx in range(scale):
                        im.putpixel((x * scale + dx, y * scale + dy), col)
    return im


def sheet(items, path, scale=10, cols=4, labels=True, bg=(30, 55, 70)):
    """items: list of (label, rows, palette)"""
    cell = 24 * scale
    pad = 10
    label_h = 20 if labels else 0
    rows_n = (len(items) + cols - 1) // cols
    w = cols * cell + (cols + 1) * pad
    h = rows_n * (cell + label_h) + (rows_n + 1) * pad
    out = Image.new("RGB", (w, h), bg)
    d = ImageDraw.Draw(out)
    for i, (label, rows, palette) in enumerate(items):
        cx = (i % cols) * (cell + pad) + pad
        cy = (i // cols) * (cell + label_h + pad) + pad
        out.paste(render(rows, palette, scale, bg), (cx, cy))
        if labels:
            d.text((cx + 4, cy + cell + 3), label, fill=(220, 230, 240))
    out.save(path)
    return path


def emit_kotlin(base_name, palette_name, g):
    parts = ["PixelGrid24(%s)" % base_name]
    body = []

    def flush():
        if body:
            block = "\n".join("            " + b for b in body)
            parts.append(".apply {\n" + block + "\n        }")
            del body[:]

    for op, args in g.ops:
        if op == "shift":
            flush()
            parts.append(".shift(%d, %d)" % args)
        elif op == "squashDown":
            flush()
            parts.append(".squashDown(%d)" % args[0])
        elif op == "set":
            body.append("set(%d, %d, '%s')" % args)
        elif op == "fillRect":
            body.append("fillRect(%d, %d, %d, %d, '%s')" % args)
        elif op == "patch":
            x, y, pat = args
            if len(pat) == 1:
                body.append('patch(%d, %d, listOf("%s"))' % (x, y, pat[0]))
            else:
                lines = ",\n".join('                "%s"' % p for p in pat)
                body.append("patch(%d, %d, listOf(\n%s\n            ))" % (x, y, lines))
    flush()
    return "".join(parts) + ".toSprite(%s)" % palette_name


def validate_sprite(rows, palette):
    assert len(rows) == 24 and all(len(r) == 24 for r in rows)
    count = 0
    for r in rows:
        for ch in r:
            if ch != ".":
                count += 1
                assert ch in palette, "unmapped char %r" % ch
    assert count >= 40, "too few pixels: %d" % count
    return count
