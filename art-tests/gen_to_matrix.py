# -*- coding: utf-8 -*-
"""Convert an AI-generated high-resolution pixel-art image into a clean 24x24 matrix.

Pipeline:
1. Detect flat background from image corners.
2. Foreground mask = pixels clearly different from background.
3. Crop to the sprite bounding box and area-downsample into a (tw x th) box
   centered in rows/cols 1..22 of the 24x24 canvas.
4. Inside each cell, classify as dark outline when mostly outline pixels, else
   take the median of non-outline foreground pixels and map to the palette.
5. Synthesize a 1px dark outline around the silhouette (4-neighbour).
"""
import sys, json, os
import numpy as np
from PIL import Image
from redesign_core import hex_to_rgb, render


def nearest_chars(pixels, palette, exclude=()):
    chars = [c for c in palette.keys() if c not in exclude]
    cols = np.array([hex_to_rgb(palette[c]) for c in chars], dtype=float)
    best = np.full(pixels.shape[0], np.inf)
    idx = np.zeros(pixels.shape[0], dtype=int)
    for i, c in enumerate(cols):
        d = ((pixels - c) ** 2).sum(axis=1)
        better = d < best
        best[better] = d[better]
        idx[better] = i
    return [chars[i] for i in idx]


def convert(image_path, palette, tw, th, fg_frac=0.38, outline=True, k_dist=70):
    im = Image.open(image_path).convert("RGB")
    a = np.asarray(im).astype(float)
    corners = np.concatenate([a[:20, :20].reshape(-1, 3), a[:20, -20:].reshape(-1, 3),
                              a[-20:, :20].reshape(-1, 3), a[-20:, -20:].reshape(-1, 3)])
    bg = np.median(corners, axis=0)
    dist = np.sqrt(((a - bg) ** 2).sum(axis=2))
    mask = dist > 48
    kcol = np.array(hex_to_rgb(palette["K"]), dtype=float)
    kdist = np.sqrt(((a - kcol) ** 2).sum(axis=2))
    dark = kdist < k_dist
    ys, xs = np.where(mask)
    x0, y0, x1, y1 = xs.min(), ys.min(), xs.max(), ys.max()
    tx0 = (24 - tw) // 2
    ty0 = (24 - th) // 2
    bbox_w = (x1 - x0 + 1)
    bbox_h = (y1 - y0 + 1)
    grid = [["."] * 24 for _ in range(24)]
    for ty in range(th):
        sy0 = int(round(y0 + ty * bbox_h / th))
        sy1 = max(sy0 + 1, int(round(y0 + (ty + 1) * bbox_h / th)))
        for tx in range(tw):
            sx0 = int(round(x0 + tx * bbox_w / tw))
            sx1 = max(sx0 + 1, int(round(x0 + (tx + 1) * bbox_w / tw)))
            cmask = mask[sy0:sy1, sx0:sx1]
            frac = cmask.mean() if cmask.size else 0.0
            if frac < fg_frac:
                continue
            ccell = a[sy0:sy1, sx0:sx1]
            cdark = dark[sy0:sy1, sx0:sx1]
            fg = ccell[cmask]
            dark_frac = (cdark & cmask).sum() / max(1, cmask.sum())
            if dark_frac >= 0.5:
                grid[ty0 + ty][tx0 + tx] = "K"
            else:
                keep = cmask & ~cdark
                src = ccell[keep] if keep.sum() >= 2 else fg
                med = np.median(src, axis=0)
                grid[ty0 + ty][tx0 + tx] = nearest_chars(med[None, :], palette, exclude=("K",))[0]
    if outline:
        outlined = [row[:] for row in grid]
        for y in range(1, 23):
            for x in range(1, 23):
                if grid[y][x] != ".":
                    continue
                for dy, dx in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                    ny, nx = y + dy, x + dx
                    if 0 <= ny < 24 and 0 <= nx < 24 and grid[ny][nx] != ".":
                        outlined[y][x] = "K"
                        break
        grid = outlined
    return ["".join(r) for r in grid]


if __name__ == "__main__":
    img, pal, tw, th, out = sys.argv[1], sys.argv[2], int(sys.argv[3]), int(sys.argv[4]), sys.argv[5]
    extra = sys.argv[6:]
    fg_frac = float(extra[0]) if len(extra) > 0 else 0.38
    palette = json.load(open(pal, encoding="utf-8"))
    rows = convert(img, palette, tw, th, fg_frac=fg_frac)
    render(rows, palette, scale=14).save(out)
    print(os.path.basename(img))
    for r in rows:
        print('    "%s",' % r)
