/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IR;
import net.badlion.a.Kc;
import net.badlion.a.WJ;
import net.badlion.a.Wa;
import net.badlion.a.db;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class zS
extends zu<zS> {
    private final Wa Xf;
    private final WJ resourceLocation;
    private final cx<Wa> Xg;

    public zS(Wa wa2, WJ wJ2, cx<Wa> cx2) {
        this.Xf = wa2;
        this.resourceLocation = wJ2;
        this.Xg = cx2;
        this.c(Kc.RENDER);
    }

    @Override
    public void a(IR iR2) {
        db.iW.aes();
        db.iW.s(this.width / 2.0f, this.height / 2.0f, 0.0f);
        db.iW.aev();
        db.iW.adY();
        db.iW.dM(true);
        db.iW.dd(514);
        db.iW.aei();
        db.minecraft.UM().q(this.resourceLocation);
        this.Xg.update(this.Xf);
        db.iW.aew();
        db.iW.aet();
    }
}

