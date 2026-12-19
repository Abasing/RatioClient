/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;

@aBP
public class RockPaperScissorsEmote
extends Emote {
    @aBP
    public String suffix = "";

    @Override
    public void startAnimation(eH eH2) {
        super.startAnimation(eH2);
        int n2 = Emote.rand.nextInt(3);
        Vg vg2 = n2 == 0 ? db.minecraft.UW().b(UX.STONE) : (n2 == 1 ? db.minecraft.UW().b(Vl.PAPER) : db.minecraft.UW().b(Vl.SHEARS));
        eH2.a(vg2);
        eH2.o(0.0f);
    }

    @Override
    public void stopAnimation(eH eH2) {
        super.stopAnimation(eH2);
        eH2.a((Vg)null);
        eH2.o(0.0f);
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        eH2.o(agv.f((float)n2 + f2, 25.0f, 30.0f, 50.0f, 55.0f));
    }
}

