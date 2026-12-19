/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alz
 *  bgy
 */
import java.util.IdentityHashMap;
import java.util.Map;

public class bgv {
    private Map<alz, bov> locationMap;

    public void a(afh afh2, bgy bgy2) {
        afh2.stateMapper = bgy2;
    }

    public void a(afh ... afhArray) {
        for (afh afh2 : afhArray) {
            afh2.isBuiltin = true;
        }
    }

    public synchronized Map<alz, bov> a() {
        Map<alz, bov> map = this.locationMap;
        if (map == null) {
            map = new IdentityHashMap<alz, bov>();
            bgw bgw2 = new bgw();
            for (afh afh2 : afh.c) {
                if (afh2.isBuiltin) continue;
                bgy bgy2 = afh2.stateMapper;
                if (bgy2 == null) {
                    bgy2 = bgw2;
                }
                if (bgy2 instanceof bgu) {
                    ((bgu)bgy2).putStateModelLocations(map, afh2);
                    continue;
                }
                map.putAll(bgy2.a(afh2));
            }
            this.locationMap = map;
        }
        return map;
    }
}

