import json

REQUIRED = [
    "project_name", "exact_file_url", "version", "TARGET_GAME_VERSION",
    "loader", "SHA256", "license_id", "license_url", "source_url",
    "author", "asset_scope", "attribution_text", "permission_evidence_url", "checked_at"
]

def main():
    m = json.load(open("licenses/dependency_manifest.json", encoding="utf-8"))
    for idx, dep in enumerate(m.get("dependencies", [])):
        for k in REQUIRED:
            if k not in dep:
                raise SystemExit(f"LISANS KAPISI HATA: [{idx}] eksik alan -> {k}")
        if dep.get("decision") == "ALLOW" and dep.get("SHA256") in ("", "DOGRULANAMADI"):
            raise SystemExit(f"LISANS KAPISI HATA: ALLOW kaydinda SHA256 yok -> {dep['project_name']}")
    print(f"LISANS KAPISI PASS: {len(m.get('dependencies', []))} kayit dogrulandi (0 izinsiz ALLOW).")

if __name__ == "__main__":
    main()
