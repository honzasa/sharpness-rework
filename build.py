from pathlib import Path
import json
import math
import tomllib
import zipfile

ROOT = Path(__file__).resolve().parent
RES = ROOT / "src/main/resources"
meta = tomllib.loads((RES / "META-INF/neoforge.mods.toml").read_text(encoding="utf-8"))
sharp = json.loads((RES / "data/minecraft/enchantment/sharpness.json").read_text(encoding="utf-8"))
pack = json.loads((RES / "pack.mcmeta").read_text(encoding="utf-8"))
effect = sharp["effects"]["minecraft:damage"][0]["effect"]
assert meta["modLoader"] == "lowcodefml"
assert pack["pack"]["pack_format"] == 48
assert effect["type"] == "minecraft:multiply"
assert effect["factor"]["type"] == "minecraft:linear"
factor = effect["factor"]
assert math.isclose(factor["base"], 1 + factor["per_level_above_first"])
assert factor["per_level_above_first"] >= 0
version = meta["mods"][0]["version"]
out = ROOT / "dist" / f"SharpnessRework-1.21.1-{version}-neoforge.jar"
out.parent.mkdir(exist_ok=True)
with zipfile.ZipFile(out, "w", compression=zipfile.ZIP_DEFLATED) as jar:
    for path in sorted(RES.rglob("*")):
        if path.is_file():
            info = zipfile.ZipInfo(path.relative_to(RES).as_posix(), (2026, 1, 1, 0, 0, 0))
            info.compress_type = zipfile.ZIP_DEFLATED
            jar.writestr(info, path.read_bytes())
    info = zipfile.ZipInfo("LICENSE", (2026, 1, 1, 0, 0, 0))
    info.compress_type = zipfile.ZIP_DEFLATED
    jar.writestr(info, (ROOT / "LICENSE").read_bytes())
with zipfile.ZipFile(out) as jar:
    assert jar.testzip() is None
    assert "META-INF/neoforge.mods.toml" in jar.namelist()
    assert "data/minecraft/enchantment/sharpness.json" in jar.namelist()
print(f"BUILD_OK: {out}")
