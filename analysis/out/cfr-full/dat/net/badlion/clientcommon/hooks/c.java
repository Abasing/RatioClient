/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.clientcommon.hooks;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.Xk;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.aQ;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class c {
    public static final Map<Vector3ic, Set<Xk>> aoz = new ConcurrentHashMap<Vector3ic, Set<Xk>>();

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int a(Xk xk2, String string, String string2) {
        aQ aQ2 = db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay();
        int n2 = aQ2.bez();
        if (n2 == -1) {
            return -1;
        }
        int n3 = aQ2.beB();
        int n4 = n2 - n3 - 2;
        if (xk2.getY() - 1 < n4) {
            return -1;
        }
        U u2 = new U();
        float f2 = (float)(xk2.getY() - n4) / ((float)n3 + 1.0f);
        if (xk2.getY() >= n2) {
            return -1;
        }
        float[] fArray = null;
        if (aQ2.beC()) {
            if (!string2.contains("clay") && !string2.contains("terracotta")) return -1;
            if (string.equals("red")) {
                fArray = aQ2.beG();
            } else {
                if (!string.equals("blue")) return -1;
                fArray = aQ2.beH();
            }
        } else if (aQ2.beD()) {
            if (!c.cG(string2)) {
                return -1;
            }
            fArray = aQ2.kz(string);
        } else if (aQ2.beF()) {
            if (!c.cG(string2)) {
                return -1;
            }
            fArray = aQ2.beI();
        } else if (aQ2.beR()) {
            if (!c.cG(string2)) {
                return -1;
            }
            fArray = aQ2.beJ();
        }
        if (xk2.getY() == n2 - 1) {
            void var11_13;
            Vector3i vector3i = new Vector3i(xk2.getX() >> 4, xk2.getY() / 16, xk2.getZ() >> 4);
            Set<Xk> set = aoz.get(vector3i);
            if (set == null) {
                Set set2 = Collections.newSetFromMap(new ConcurrentHashMap());
                aoz.put((Vector3ic)vector3i, set2);
            }
            var11_13.add(xk2);
        }
        if (fArray == null) return W.c(u2);
        u2.fromHSB(fArray[0], f2 * fArray[1], fArray[2]);
        return W.c(u2);
    }

    private static boolean cG(String string) {
        return string.contains("planks") || string.contains("log") || string.contains("end_stone") || string.contains("glass") || string.contains("obsidian") || string.contains("wool") || string.contains("ladders");
    }
}

