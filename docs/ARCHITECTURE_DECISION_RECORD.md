# Mimari Karar Kaydi (ADR) - Zifiri Bataklik ve Savas Sistemi

- **ADR-001 (Katman Izolasyonu):** `core` (saf Java), `renderer` (istemci gorsellestirme/shader) ve `adapter` (loader koprusu) ayrildi.
- **ADR-002 (Sunucu Otoriteli Savas & Roll):** `IDLE -> UPSWING -> ACTIVE_HIT -> RECOVERY`, yalnizca `ACTIVE_HIT` penceresinde max 30 AABB adayi ile OBB/SAT sweep.
- **ADR-003 (Tek Animasyon Runtime):** Harici coklu runtime karistirilmaz; tek veri tabanli runtime hedeflenir.
- **ADR-004 (Ilk Gelis Kilidi):** `FIRST_INTRO_ANIMATION_ID` checksum'i `licenses/FIRST_INTRO_ANIMATION_LOCK.json` dosyasinda kilitlendi.
- **ADR-005 (3 Blok Mesale Kesimi):** Isik motorunda `maxPropagationDistance = 3` (`d=0..3 -> 14..11`, `d>=4 -> 0`) + shader cutoff.
- **ADR-006 (Pegasus Gercek Binek):** `startRiding` + `getControllingPassenger` + `travel` + `positionRider` kalibi ile sunucu otoriteli binek.
