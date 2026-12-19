/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes.halloween;

import net.badlion.a.aBP;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import net.badlion.clientcommon.emotes.emotes.emoticons.LightningEmote;

@aBP
public class FrankensteinEmote
extends PropEmote {
    public FrankensteinEmote() {
        this.props("prop_table", "prop_frankenstein_bolts");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 > 5 && n2 < 25) {
            LightningEmote.renderLightning(-1.3f, 0.0, -0.5);
        }
    }
}

