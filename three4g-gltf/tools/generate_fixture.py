#!/usr/bin/env python3
# Copyright 2026 Carl Stainton
# SPDX-License-Identifier: Apache-2.0
"""Generate the small GLB fixture used by the three4g-gltf demo.

The fixture is deliberately tool-independent: it is not a Unity export, but a
deterministic cube with a child node and a looped rotation clip. It exercises
the same GLTFLoader path a UnityGLTF asset uses.
"""

import json
import math
import struct
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / "src/main/webapp/models/cube.glb"

FACES = [
    ((1, 0, 0), [(1, -1, -1), (1, 1, -1), (1, 1, 1), (1, -1, 1)]),
    ((-1, 0, 0), [(-1, -1, 1), (-1, 1, 1), (-1, 1, -1), (-1, -1, -1)]),
    ((0, 1, 0), [(-1, 1, -1), (-1, 1, 1), (1, 1, 1), (1, 1, -1)]),
    ((0, -1, 0), [(-1, -1, 1), (-1, -1, -1), (1, -1, -1), (1, -1, 1)]),
    ((0, 0, 1), [(1, -1, 1), (1, 1, 1), (-1, 1, 1), (-1, -1, 1)]),
    ((0, 0, -1), [(-1, -1, -1), (-1, 1, -1), (1, 1, -1), (1, -1, -1)]),
]

positions = []
normals = []
indices = []
for normal, corners in FACES:
    base = len(positions) // 3
    for corner in corners:
        positions.extend(corner)
        normals.extend(normal)
    indices.extend([base, base + 1, base + 2, base, base + 2, base + 3])

times = [0.0, 1.0, 2.0, 3.0, 4.0]
quaternions = [
    0.0, 0.0, 0.0, 1.0,
    0.0, math.sin(math.pi / 4), 0.0, math.cos(math.pi / 4),
    0.0, 1.0, 0.0, 0.0,
    0.0, math.sin(3 * math.pi / 4), 0.0, math.cos(3 * math.pi / 4),
    0.0, 0.0, 0.0, -1.0,
]

buffer = bytearray()


def add_floats(values):
    offset = len(buffer)
    buffer.extend(struct.pack("<" + "f" * len(values), *values))
    return offset


position_offset = add_floats(positions)
normal_offset = add_floats(normals)
index_offset = len(buffer)
buffer.extend(struct.pack("<" + "H" * len(indices), *indices))
time_offset = add_floats(times)
quaternion_offset = add_floats(quaternions)

if len(buffer) % 4:
    buffer.extend(b"\0" * (4 - len(buffer) % 4))

gltf = {
    "asset": {
        "version": "2.0",
        "generator": "three4tea GLB fixture generator",
    },
    "scene": 0,
    "scenes": [{"nodes": [0]}],
    "nodes": [
        {"name": "Cube", "mesh": 0, "children": [1]},
        {
            "name": "Satellite",
            "mesh": 0,
            "translation": [1.45, 0.75, 0.0],
            "scale": [0.3, 0.3, 0.3],
        },
    ],
    "meshes": [
        {
            "name": "CubeMesh",
            "primitives": [
                {
                    "attributes": {"POSITION": 0, "NORMAL": 1},
                    "indices": 2,
                    "material": 0,
                }
            ],
        }
    ],
    "materials": [
        {
            "name": "Teal",
            "pbrMetallicRoughness": {
                "baseColorFactor": [0.345, 0.8, 0.706, 1.0],
                "metallicFactor": 0.15,
                "roughnessFactor": 0.35,
            },
        }
    ],
    "accessors": [
        {
            "bufferView": 0,
            "componentType": 5126,
            "count": 24,
            "type": "VEC3",
            "min": [-1.0, -1.0, -1.0],
            "max": [1.0, 1.0, 1.0],
        },
        {"bufferView": 1, "componentType": 5126, "count": 24, "type": "VEC3"},
        {"bufferView": 2, "componentType": 5123, "count": 36, "type": "SCALAR"},
        {
            "bufferView": 3,
            "componentType": 5126,
            "count": len(times),
            "type": "SCALAR",
            "min": [min(times)],
            "max": [max(times)],
        },
        {
            "bufferView": 4,
            "componentType": 5126,
            "count": len(times),
            "type": "VEC4",
        },
    ],
    "bufferViews": [
        {"buffer": 0, "byteOffset": position_offset, "byteLength": 24 * 3 * 4, "target": 34962},
        {"buffer": 0, "byteOffset": normal_offset, "byteLength": 24 * 3 * 4, "target": 34962},
        {"buffer": 0, "byteOffset": index_offset, "byteLength": 36 * 2, "target": 34963},
        {"buffer": 0, "byteOffset": time_offset, "byteLength": len(times) * 4},
        {"buffer": 0, "byteOffset": quaternion_offset, "byteLength": len(times) * 4 * 4},
    ],
    "buffers": [{"byteLength": len(buffer)}],
    "animations": [
        {
            "name": "Spin",
            "samplers": [{"input": 3, "output": 4, "interpolation": "LINEAR"}],
            "channels": [{"sampler": 0, "target": {"node": 0, "path": "rotation"}}],
        }
    ],
}

json_chunk = json.dumps(gltf, separators=(",", ":")).encode("utf-8")
json_chunk += b" " * ((4 - len(json_chunk) % 4) % 4)

total = 12 + 8 + len(json_chunk) + 8 + len(buffer)
glb = bytearray()
glb.extend(struct.pack("<III", 0x46546C67, 2, total))
glb.extend(struct.pack("<II", len(json_chunk), 0x4E4F534A))
glb.extend(json_chunk)
glb.extend(struct.pack("<II", len(buffer), 0x004E4942))
glb.extend(buffer)

OUT.parent.mkdir(parents=True, exist_ok=True)
OUT.write_bytes(glb)
print(f"wrote {OUT} ({len(glb)} bytes)")
