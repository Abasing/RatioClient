/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4dc
 */
package net.badlion.a;

import net.badlion.a.akU;
import net.badlion.a.akV;
import net.badlion.a.akX;
import net.badlion.a.alB;
import net.badlion.a.alG;
import net.badlion.a.alH;
import net.badlion.a.alb;
import net.badlion.a.alc;
import net.badlion.a.ale;
import net.badlion.a.alj;
import net.badlion.a.alw;
import net.badlion.a.db;
import org.joml.Vector4dc;

public class ala
extends akX {
    private final alc bul;
    private final alb bum;
    public akU bun = null;

    public ala(akV akV2) {
        super("Dungeon", akV2);
        this.bul = new alc(akV2, this);
        this.bum = new alb(akV2);
    }

    @Override
    public void h(alj alj2, alw alw2, double d2, double d3, double d4, double d5) {
        db.iW.aes();
        alB alB2 = alw2.aKV();
        if (alB2 != null) {
            double d6 = alB2.aLm().b(alj2) + alj2.aKz();
            double d7 = alB2.aLm().c(alj2) + alj2.aKz();
            Vector4dc vector4dc = this.a(alj2, alw2, d2, d3, d4, d5, d6, d7);
            d2 = vector4dc.x();
            d3 = vector4dc.y();
            d4 = vector4dc.z();
            d5 = vector4dc.w();
        }
        for (alH object : alw2.aKR()) {
            this.bul.a(alj2, alw2, object, d2, d3, d4, d5);
        }
        for (alG alG2 : alw2.aKS()) {
            this.bum.a(alj2, alw2, alG2, d2, d3, d4, d5);
        }
        this.i(alj2, alw2, d2, d3, d4, d5);
        if (this.bun != null) {
            this.bsC.ad(this.bun.aKl());
        }
        db.iW.aet();
    }

    @Override
    public void c(alj alj2, alw alw2, double d2, double d3, double d4, double d5) {
        if (alj2.centeredMap.isTrue() || alj2.spinnyMap.isTrue()) {
            ale.aKv();
            db.iW.aes();
            this.bsC.f(d2 + alj2.aKz(), d3 + alj2.aKz(), 100.0 - alj2.aKz() * 2.0, 100.0 - alj2.aKz() * 2.0);
            alB alB2 = alw2.aKV();
            if (alB2 != null) {
                double d6 = alB2.aLm().b(alj2) + alj2.aKz();
                double d7 = alB2.aLm().c(alj2) + alj2.aKz();
                Vector4dc vector4dc = this.a(alj2, alw2, d2, d3, d4, d5, d6, d7);
                d2 = vector4dc.x();
                d3 = vector4dc.y();
                d4 = vector4dc.z();
                d5 = vector4dc.w();
            }
            ale.aKu();
        }
        this.bun = null;
        for (alG alG2 : alw2.aKS()) {
            this.bum.b(alj2, alw2, alG2, d2, d3, d4, d5);
        }
        for (alH alH2 : alw2.aKR()) {
            this.bul.b(alj2, alw2, alH2, d2, d3, d4, d5);
        }
        if (alj2.centeredMap.isTrue() || alj2.spinnyMap.isTrue()) {
            ale.aKv();
            this.bsC.aKm();
            db.iW.aet();
            ale.aKu();
        }
    }

    private void i(alj alj2, alw alw2, double d2, double d3, double d4, double d5) {
        double d6;
        double d7;
        double d8;
        double d9 = Double.POSITIVE_INFINITY;
        this.bsC.a((alB)null);
        for (alB alB2 : alw2.aKO()) {
            if (alB2.lb()) continue;
            d8 = d2 + alB2.aLm().b(alj2) + alj2.aKz();
            d7 = d3 + alB2.aLm().c(alj2) + alj2.aKz();
            d6 = Math.pow(d8 - d4, 2.0) + Math.pow(d7 - d5, 2.0);
            if (!(d6 < d9) || !alj2.aKE()) continue;
            d9 = d6;
            this.bsC.a(alB2);
        }
        for (alB alB2 : alw2.aKO()) {
            d8 = d2 + alB2.aLm().b(alj2) + alj2.aKz();
            d7 = d3 + alB2.aLm().c(alj2) + alj2.aKz();
            alB2.a(alj2, d8, d7, this.bsC, d8 > d2 && d8 < d2 + 100.0 && d7 > d3 && d7 < d3 + 100.0);
            d6 = Math.pow(d8 - d4, 2.0) + Math.pow(d7 - d5, 2.0);
            if (!(d6 < alB2.aLr())) continue;
            this.bun = alB2;
        }
        alB alB3 = this.bsC.aKo();
        if (alB3 == null) {
            return;
        }
        double d10 = d2 + alB3.aLm().b(alj2) + alj2.aKz();
        double d11 = d3 + alB3.aLm().c(alj2) + alj2.aKz();
        alB3.a(alj2, d10, d11, this.bsC, d10 > d2 && d10 < d2 + 100.0 && d11 > d3 && d11 < d3 + 100.0, true);
    }

    @Override
    public boolean b(alj alj2, alw alw2) {
        return true;
    }
}

