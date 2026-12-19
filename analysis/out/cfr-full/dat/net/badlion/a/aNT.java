/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2d
 */
package net.badlion.a;

import net.badlion.a.XG;
import net.badlion.a.Xk;
import net.badlion.a.ais;
import net.badlion.a.anu;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.ft;
import net.badlion.clientcommon.util.U;
import org.joml.Vector2d;

public class ant
extends anu {
    public ant() {
        super(new Vector2d(0.4, 0.4), true);
    }

    @Override
    protected U aPR() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.glowingMushroomColor.Ay();
    }

    @Override
    protected boolean aPS() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.highlightGlowingMushrooms.isTrue();
    }

    @Override
    protected void b(ft ft2) {
        if (!ft2.lq().XT()) {
            return;
        }
        if (!XG.F(Math.abs(ft2.lk() % 1.0), 0.5, 0.01)) {
            return;
        }
        if (!XG.F(Math.abs(ft2.lm() % 1.0), 0.5, 0.01)) {
            return;
        }
        if (!XG.F(Math.abs(ft2.ll() % 1.0), 0.0999, 0.01)) {
            return;
        }
        if (asw.getCurrentLocation() != asw.GLOWING_MUSHROOM_CAVE) {
            return;
        }
        Xk xk2 = db.minecraft.Vr().T((int)Math.floor(ft2.lk()), (int)Math.floor(ft2.ll()), (int)Math.floor(ft2.lm()));
        if (!db.minecraft.kA().k(xk2).alW().ali()) {
            return;
        }
        this.A(xk2);
    }

    @Override
    protected boolean z(Xk xk2) {
        if (asw.getCurrentLocation() != asw.GLOWING_MUSHROOM_CAVE) {
            return false;
        }
        if (db.minecraft.UP().a(xk2) > 2500.0) {
            return false;
        }
        return db.minecraft.kA().k(xk2).alW().ali();
    }
}

