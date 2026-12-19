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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import net.badlion.a.UY;
import net.badlion.a.Vg;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xx;
import net.badlion.a.Xy;
import net.badlion.a.Yc;
import net.badlion.a.ais;
import net.badlion.a.alH;
import net.badlion.a.amb;
import net.badlion.a.amh;
import net.badlion.a.aml;
import net.badlion.a.amv;
import net.badlion.a.amw;
import net.badlion.a.amx;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;

public class ams {
    private final Cache<amb, Boolean> bxu = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.SECONDS).build();
    private final List<amw> bxv = new ArrayList<amw>();

    public ams() {
        this.bxv.add(new amw());
    }

    public void O(Vg vg2) {
        if (vg2.kC() == null) {
            return;
        }
        amx amx2 = amx.of(vg2.kC()).orElse(null);
        amv amv2 = amv.of(vg2.kC()).orElse(null);
        if (amx2 == null || amv2 == null) {
            return;
        }
        int n2 = vg2.b(UY.EFFICIENCY);
        int n3 = db.minecraft.UP().YJ().stream().filter(xy2 -> xy2.ajY() == 3).findFirst().map(Xy::ajZ).orElse(0);
        this.bxv.add(new amw(n3, n2, amv2, amx2));
    }

    public boolean h(XX xX2, Yc yc2, Xk xk2) {
        for (amw amw2 : this.bxv) {
            if (!amw2.h(xX2, yc2, xk2)) continue;
            return true;
        }
        return false;
    }

    public boolean i(XX xX2, Yc yc2, Xk xk2) {
        for (amw amw2 : this.bxv) {
            if (!amw2.i(xX2, yc2, xk2)) continue;
            return true;
        }
        return false;
    }

    public boolean h(amb amb2) {
        if (!ais.bhD.aJA().isPresent()) {
            return false;
        }
        return Boolean.TRUE.equals(this.bxu.get((Object)amb2, amb3 -> {
            for (amh amh2 : amb2.aMh()) {
                if (this.j(amh2)) continue;
                return false;
            }
            return true;
        }));
    }

    public boolean a(amb amb2, amh amh2) {
        if (!ais.bhD.aJA().isPresent()) {
            return false;
        }
        boolean bl2 = false;
        for (amh amh3 : amb2.aMh()) {
            if (amh3 != amh2 && !bl2) continue;
            bl2 = true;
            if (this.j(amh3)) continue;
            return false;
        }
        return true;
    }

    private boolean j(amh amh2) {
        Object object;
        Pair<aml, int[]> pair2;
        HashSet<String> hashSet = new HashSet<String>();
        for (Pair<aml, int[]> pair2 : amh2.aMV()) {
            if (pair2.getA() != aml.BREAK_BLOCK) continue;
            object = pair2.getB();
            hashSet.add(object[0] + "," + object[1] + "," + object[2]);
        }
        Xx xx2 = db.minecraft.Vr().U(0, 0, 0);
        pair2 = db.minecraft.kA();
        object = ais.bhD.aJA().get().aKV().aLk();
        for (Pair<aml, int[]> pair3 : amh2.aMV()) {
            if (pair3.getA() != aml.BREAK_BLOCK) continue;
            int[] nArray = pair3.getB();
            int[] nArray2 = ((alH)object).h(nArray);
            xx2.N(nArray2[0], nArray2[1], nArray2[2]);
            XX xX2 = pair2.k(xx2);
            boolean bl2 = this.h(xX2, (Yc)((Object)pair2), xx2);
            if (bl2) continue;
            boolean bl3 = this.i(xX2, (Yc)((Object)pair2), xx2);
            if (!bl3) {
                return false;
            }
            if (!hashSet.contains(nArray[0] + 1 + "," + nArray[1] + "," + nArray[2]) && !hashSet.contains(nArray[0] - 1 + "," + nArray[1] + "," + nArray[2]) && !hashSet.contains(nArray[0] + "," + (nArray[1] + 1) + "," + nArray[2]) && !hashSet.contains(nArray[0] + "," + (nArray[1] - 1) + "," + nArray[2]) && !hashSet.contains(nArray[0] + "," + nArray[1] + "," + (nArray[2] + 1)) && !hashSet.contains(nArray[0] + "," + nArray[1] + "," + (nArray[2] - 1))) continue;
            return false;
        }
        return true;
    }
}

