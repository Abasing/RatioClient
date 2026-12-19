/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.UP;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xw;
import net.badlion.a.Yc;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.fR;
import net.badlion.a.fY;
import net.badlion.a.fo;
import net.badlion.clientcommon.util.ci;

public class aob
extends aiP {
    private final Map<Xk, Integer> bDe = new HashMap<Xk, Integer>();
    private int count = 0;

    @aiG
    public void c(fY fY2) {
        Integer n2;
        UP uP2 = db.minecraft.UP();
        Yc yc2 = db.minecraft.kA();
        if (uP2 == null || yc2 == null || this.count == 0) {
            this.count = 0;
            return;
        }
        float f2 = db.minecraft.UR().ake();
        Xw xw2 = db.minecraft.UU();
        if (xw2 == null || xw2.ajU() != Xw.a.BLOCK) {
            this.count = 0;
            return;
        }
        Xk xk2 = xw2.kx();
        XX xX2 = yc2.k(xk2);
        if (xX2 == null || xX2.akK() || xX2.alW() == null || !xX2.alW().ali()) {
            this.count = 0;
            return;
        }
        if (xX2.alW().alj() && this.count < 200) {
            this.bDe.put(xk2, this.count);
        }
        if ((n2 = this.bDe.get(xk2)) == null) {
            return;
        }
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (ais2.mushroomCollectHelperEnabled.isFalse()) {
            return;
        }
        int n3 = n2 - this.count;
        if (xX2.alW().alj()) {
            n3 = 0;
        }
        while (n3 < 0) {
            n3 += n2 + 12;
        }
        ci.a((double)xk2.getX() + 0.5, (double)(xk2.getY() + 1), (double)xk2.getZ() + 0.5, String.format("%.1f", (double)n3 / 20.0) + "s", false, true, false, f2);
    }

    @aiG
    private void b(fR fR2) {
        if (("step.ladder".equals(fR2.lM()) || "block.step.ladder".equals(fR2.lM()) || "block.ladder.step".equals(fR2.lM())) && fR2.lR() == 0.3f) {
            ++this.count;
        }
    }

    @aiG
    public void e(fo fo2) {
        if (!fo2.lb()) {
            return;
        }
        this.bDe.clear();
    }
}

