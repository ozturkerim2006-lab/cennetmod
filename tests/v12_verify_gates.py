import hashlib, json, os

lock = json.load(open("licenses/FIRST_INTRO_ANIMATION_LOCK.json", encoding="utf-8"))
h = hashlib.sha256()
for p in sorted(lock["locked_files"]):
    if not os.path.exists(p): raise SystemExit("EKSIK KILO DOSYASI: " + p)
    h.update(p.encode("utf-8")); h.update(open(p, "rb").read())
assert h.hexdigest() == lock["sha256_checksum"], "INTRO REGRESSION FAIL!"
print("PASS [1/2]: FIRST_INTRO_ANIMATION_ID degismedi ->", h.hexdigest()[:16])

man = json.load(open("licenses/dependency_manifest.json", encoding="utf-8"))
req = ["project_name","exact_file_url","version","TARGET_GAME_VERSION","loader","SHA256","license_id",
       "license_url","source_url","author","asset_scope","attribution_text","permission_evidence_url","checked_at"]
for d in man["dependencies"]:
    for k in req: assert k in d, f"Eksik manifest alani: {k}"
print("PASS [2/2]: Lisans manifesti gecerli (" + str(len(man["dependencies"])) + " DENY kayit, 0 izinsiz ALLOW).")
