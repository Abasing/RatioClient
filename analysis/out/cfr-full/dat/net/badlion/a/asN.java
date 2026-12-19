/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import net.badlion.a.VN;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vm;
import net.badlion.a.Vn;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.d;

public class asN {
    private static final int bXK = 27;
    private static final Vg[] bXL = Vm.cT(27);
    private final Cache<VN, Vg[]> bXM = Caffeine.newBuilder().maximumSize(46L).initialCapacity(8).expireAfterAccess(15L, TimeUnit.SECONDS).build();
    private Vg[] bXN = bXL;

    public void al(Vg vg2) {
        Vg[] vgArray;
        Ve ve2 = vg2.kC();
        if (ve2.a(Vn.ENDER_CHEST)) {
            vgArray = this.bXN;
        } else if (ve2.a(Vn.SHULKER_BOX) && vg2.aaM()) {
            if (db.getInstance().fr().is1_20_6AndUp()) {
                vgArray = new Vg[27];
                List<Vg> list = vg2.abe();
                for (int i2 = 0; i2 < 27; ++i2) {
                    vgArray[i2] = list.size() > i2 ? list.get(i2) : bXL[i2];
                }
            } else if (vg2.aaM()) {
                VN vN2 = vg2.aaN();
                VN vN3 = vN2.ej("BlockEntityTag") ? vN2.en("BlockEntityTag") : null;
                vgArray = (Vg[])this.bXM.getIfPresent((Object)vN2);
                if (vgArray == null) {
                    vgArray = vN3 != null && vN3.ej("Items") ? db.minecraft.Vp().a(vN3.n("Items", 10), 27) : bXL;
                    this.bXM.put((Object)vN2, (Object)vgArray);
                }
            } else {
                vgArray = bXL;
            }
        } else {
            vgArray = bXL;
        }
        d.a(vg2.getDisplayName(), vgArray, 0, 0, 0, 0);
    }

    public void u(VN vN2) {
        this.bXN = db.minecraft.Vp().a(vN2.n("EnderChest", 10), 27);
    }

    public void aA(List<Vg> list) {
        this.bXN = list.toArray(new Vg[0]);
    }

    static {
        Arrays.fill(bXL, Vm.aLl);
    }
}

