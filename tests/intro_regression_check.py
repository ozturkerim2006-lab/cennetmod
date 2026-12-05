import hashlib, json, os, sys

LOCK_FILE = "licenses/FIRST_INTRO_ANIMATION_LOCK.json"

def main():
    lock = json.load(open(LOCK_FILE, encoding="utf-8"))
    h = hashlib.sha256()
    for p in sorted(lock["locked_source_entries"]):
        if not os.path.exists(p):
            raise SystemExit(f"HATA: Kilitli dosya eksik -> {p}")
        h.update(p.encode("utf-8"))
        h.update(open(p, "rb").read())
    current = h.hexdigest()
    if current != lock["sha256_checksum"]:
        raise SystemExit(f"REGRESSION FAIL: FIRST_INTRO_ANIMATION_ID degisti! Beklenen={lock['sha256_checksum']} Mevcut={current}")
    print("REGRESSION PASS: FIRST_INTRO_ANIMATION_ID korundu ->", current[:16])

if __name__ == "__main__":
    main()
