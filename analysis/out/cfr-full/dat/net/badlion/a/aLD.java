/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Vg;
import net.badlion.a.WJ;
import net.badlion.a.Yk;
import net.badlion.a.akV;
import net.badlion.a.akX;
import net.badlion.a.alj;
import net.badlion.a.alw;
import net.badlion.a.db;

public class ald
extends akX {
    public ald(akV akV2) {
        super("Score", akV2);
    }

    @Override
    public void h(alj alj2, alw alw2, double d2, double d3, double d4, double d5) {
        if (db.minecraft.UP() == null) {
            return;
        }
        Vg vg2 = db.minecraft.UP().YF().cJ(8);
        if (vg2.isEmpty() || !vg2.kC().aau() || !vg2.aaG()) {
            return;
        }
        if (!alw2.aKX()) {
            return;
        }
        Yk yk2 = vg2.aba();
        if (yk2 == null) {
            return;
        }
        this.a(yk2, d2 + alj2.aKz(), d3 + alj2.aKz(), 100.0 - alj2.aKz() * 2.0, 100.0 - alj2.aKz() * 2.0);
    }

    @Override
    public void c(alj alj2, alw alw2, double d2, double d3, double d4, double d5) {
    }

    @Override
    public boolean b(alj alj2, alw alw2) {
        if (db.minecraft.UP() == null) {
            return false;
        }
        Vg vg2 = db.minecraft.UP().YF().cJ(8);
        if (vg2.isEmpty() || !vg2.kC().aau() || !vg2.aaG()) {
            return false;
        }
        if (this.bsC.aKp()) {
            return false;
        }
        return alw2.aKX();
    }

    private void a(Yk yk2, double d2, double d3, double d4, double d5) {
        WJ wJ2 = yk2.getResourceLocation();
        if (wJ2 == null) {
            return;
        }
        db.minecraft.UM().q(wJ2);
        this.bsC.a(d2, d3, (float)d4, (float)d5, 0.0f, 0.0f, (float)d4, (float)d5, (float)d4, (float)d5);
    }
}

