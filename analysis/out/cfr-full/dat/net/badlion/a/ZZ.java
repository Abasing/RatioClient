/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IR;
import net.badlion.a.Ji;
import net.badlion.a.Kc;
import net.badlion.a.aCN;
import net.badlion.a.gI;
import net.badlion.a.gM;
import net.badlion.a.zu;

public class zz
extends zu<zz> {
    private static final aCN Wu = new aCN(0x10000000);
    private static final aCN Wv = new aCN(-587202560);

    public zz() {
        this.c(Kc.RENDER);
    }

    @Override
    public void a(IR iR2) {
        gM<?> gM2 = this.nv();
        Ji ji2 = gM2.oe();
        gI.a(this.x, this.y, this.width, this.height, ji2.IG(), ji2.II(), ji2.IH(), ji2.IJ(), Wu, Wv, Wv, Wu, false, false, null, null, 0.0f, 0.0f, 1.0f, 1.0f);
    }
}

