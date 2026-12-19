/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class pX
extends yM {
    public pX(String string) {
        Ab ab2 = (Ab)((Ab)new Ab().bT("poll-thank-you")).d(new zu[]{((zt)new zt().bT("poll-thank-you-texture-anchor")).d(new zu[]{new Ae(gP.wn).bT("poll-thank-you-texture")}), new Ah(string).bT("poll-thank-you-title"), new Ah(LC.b("We will use this to improve the experience on the client.", new Object[0])).bT("poll-thank-you-description"), ((AO)((AO)new AO(LC.b("Close", new Object[0])).p(100.0f, 30.0f)).nX()).f(this::close)});
        this.p(ab2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

