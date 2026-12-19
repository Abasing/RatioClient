/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class aoe
extends aiP {
    private static final a[] bDp = new a[]{new a(5, -62, 71, -83), new a(1, -44, 71, -62), new a(11, -66, 72, -119), new a(3, -33, 70, -134), new a(6, -110, 73, -107), new a(10, -89, 73, -115), new a(4, -39, 71, -95), new a(14, -69, 65, -63)};
    public static final String bDq = "Hacked Terminal Color Picker";
    public static final String bDr = "RETRO_ENCABULATING_VISOR";

    public void cZ(float f2) {
        ais ais2 = aiP.getSkyblockAddons();
        if (!asw.isInTheRift() || ais2.riftTerminalHelper.isFalse()) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        String string = asA.ad(uP2.cI(4));
        if (!bDr.equals(string)) {
            return;
        }
        for (a a2 : bDp) {
            a2.cM(f2);
        }
    }

    public void a(int n2, float f2, float f3, Vg vg2) {
        ais ais2 = aiP.getSkyblockAddons();
        if (!asw.isInTheRift() || ais2.riftTerminalHelper.isFalse()) {
            return;
        }
        if (vg2 == null || vg2.isEmpty() || vg2.kC() == null) {
            return;
        }
        if (db.minecraft.UP() == null || db.minecraft.UP().Zb() == null || !(db.minecraft.UP().Zb() instanceof UZ)) {
            return;
        }
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        String string = WY.getTextWithoutFormattingCodes(uZ2.ZQ());
        if (bDq.equals(string)) {
            if (!vg2.aaZ()) {
                return;
            }
            if (vg2.aaI() == this.aQX()) {
                gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new aCN(0.0f, 1.0f, 0.0f, 1.0f));
            }
            return;
        }
        if (n2 < 9 || !string.equals("Hacking") && !string.startsWith("Hacking ") || n2 > 53 || !vg2.kC().aad()) {
            return;
        }
        int n3 = n2 / 9 - 1;
        Vg vg3 = uZ2.cJ(2 + n3);
        if (vg3.isEmpty() || vg3.kC() == null || !vg3.kC().aad()) {
            return;
        }
        int n4 = vg3.getStackSize();
        if (n4 != vg2.getStackSize()) {
            return;
        }
        int n5 = n2 % 9 - 2;
        if (n5 == n3) {
            gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new aCN(0.0f, 1.0f, 0.0f, 1.0f));
        } else {
            gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new aCN(1.0f, 0.0f, 0.0f, 1.0f));
        }
    }

    private int aQX() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return -1;
        }
        int n2 = -1;
        double d2 = Double.POSITIVE_INFINITY;
        for (a a2 : bDp) {
            double d3 = a2.J(uP2);
            if (!(d3 < d2)) continue;
            d2 = d3;
            n2 = a2.getColor();
        }
        return n2;
    }

    private static class a {
        private final int color;
        private final Vector3ic bDs;

        public a(int n2, int n3, int n4, int n5) {
            this.color = n2;
            this.bDs = new Vector3i(n3, n4, n5);
        }

        public double J(UI uI2) {
            return this.bDs.distanceSquared((int)uI2.lO(), (int)uI2.lP(), (int)uI2.lQ());
        }

        public int getColor() {
            return this.color;
        }

        public void cM(float f2) {
            ci.a((double)this.bDs.x() + 0.5, this.bDs.y() + 1, (double)this.bDs.z() + 0.5, (Object)((Object)WY.LIGHT_PURPLE) + "TERMINAL!", false, true, false, true, f2);
        }
    }
}

