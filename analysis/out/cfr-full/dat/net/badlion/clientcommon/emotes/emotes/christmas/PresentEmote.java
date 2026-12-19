/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;

@aBP
public class PresentEmote
extends PropEmote {
    @aBP
    public int item = -1;

    public PresentEmote() {
        this.props("prop_present");
    }

    public PresentEmote(int n2) {
        this.item = n2;
    }

    @Override
    public String getActionName() {
        return super.getActionName() + (this.item <= 3 ? ":bad" : ":good");
    }

    @Override
    public void startAnimation(eH eH2) {
        super.startAnimation(eH2);
        Vl vl2 = Vl.COAL;
        if (this.item == 1) {
            vl2 = Vl.FISH;
        } else if (this.item == 2) {
            vl2 = Vl.STICK;
        } else if (this.item == 4) {
            vl2 = Vl.DIAMOND;
        } else if (this.item == 5) {
            vl2 = Vl.ENCHANTED_BOOK;
        } else if (this.item == 6) {
            vl2 = Vl.NETHER_STAR;
        }
        Vg vg2 = db.minecraft.UW().b(vl2);
        if (this.item == 1) {
            vg2 = db.minecraft.UW().j(this.version().is1_14AndUp() ? "cod" : "fish", false);
        }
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
        eH2.o(agv.f((float)n2 + f2, 105.0f, 110.0f, 134.0f, 139.0f));
    }
}

