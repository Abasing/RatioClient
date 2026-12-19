/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Fj;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.aIR;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bv;

public class Ig<T extends Ig<?>>
extends Fj<T> {
    public Ig(aIR.w w2) {
        this(null, w2);
    }

    public Ig(aIR aIR2, aIR.w w2) {
        this.aG((float)w2.expPercent);
        if (aIR2 == null || !aIR2.missingData.contains("SKILLS")) {
            this.y((zu<?>)new II(LC.b("Progress: {0}", w2.maxed ? LC.b("Maxed", new Object[0]) : bv.ax(w2.currentExperience) + " / " + bv.ax(w2.requiredExperience)) + "\n" + LC.b("Total XP: {0}", bv.ax(w2.totalExperience)), "sba-profile-viewer").a(IJ.a.UP));
        } else {
            this.y((zu<?>)new II((Object)((Object)WY.RED) + LC.b("Missing data.", new Object[0]), "sba-profile-viewer").a(IJ.a.UP));
        }
    }

    public Ig(aIR.o o2) {
        boolean bl2 = o2.totalLevel == 500L;
        long l2 = o2.totalExperience;
        long l3 = l2 % 100L;
        float f2 = bl2 ? 1.0f : (float)l3 / 100.0f;
        this.aG(f2);
        String string = LC.b("Total Experience: {0}", String.valueOf(o2.totalExperience));
        String string2 = LC.b("Progress: {0}", bl2 ? LC.b("Maxed", new Object[0]) : bv.ax(l3) + " / 100");
        this.d(new zu[]{new II(string + "\n\n" + string2, "sba-profile-viewer").a(IJ.a.UP)});
    }

    public Ig(aIR.a a2) {
        this.aG((float)a2.progress);
        this.y((zu<?>)new II(LC.b("Total Kills: {0}", bv.aJ(a2.totalKills)) + "\n" + LC.b("Kills until next level: {0}", bv.aJ(a2.killsToNextLevel)), "sba-profile-viewer").a(IJ.a.UP));
    }

    public Ig(double d2, double d3, double d4, boolean bl2) {
        this.aG((float)d2);
        this.d(new zu[]{new II(LC.b("Progress: {0}", bl2 ? LC.b("Maxed", new Object[0]) : bv.ax(d3) + " / " + bv.ax(d4)), "sba-profile-viewer").a(IJ.a.UP)});
    }

    public Ig(double d2, int n2, boolean bl2) {
        this.aG((float)d2);
        this.d(new zu[]{new II(LC.b("Level: {0}", bl2 ? LC.b("Maxed", new Object[0]) : Integer.valueOf(n2)), "sba-profile-viewer").a(IJ.a.UP)});
    }
}

