# Test ve Kabul Kriterleri Plani

1. **Lisans Kapisi:** `python3 tests/license_gate_check.py` hatasiz gecmelidir.
2. **Ilk Gelis Kilidi:** `python3 tests/intro_regression_check.py` checksum degismedigini dogrulamalidir.
3. **Savas Motoru:** Hasar yalnizca `ACTIVE_HIT` (3 tick) icinde, 3.0 blok / 100 derece koni, max 30 AABB adayi, istemci tek basina hasar veremez.
4. **Roll:** 3.0 blok, 4.0 sn cooldown, 1 charge, varsayilan `iframe=false` (test profili max 0.15 sn).
5. **Mesale 3 Blok Isik:** Duz koridorda Manhattan d=0,1,2,3 -> 14,13,12,11; d>=4 -> 0.
6. **Gunduz Shader:** Beyaz yuzeylerde clipping yok; LOW profilde opsiyonel efektler kapali.
7. **Pegasus Regresyon:** Binme, inme, ileri, geri (`z*0.25`), durma, donus (`+-12` derece), carpisma, koltuk hizasi `(0,-0.1,0)`, kayit/yukleme, chunk siniri, kopma ve reconciliation.
8. **Zifiri Bataklik & Performans:** `tests/performance_report_template.csv` profiler verileriyle doldurulmadan performans iddiasi yapilmaz.
