/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.ais;
import net.badlion.a.aoq;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aos
extends aoq {
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Steak Stake Alert", new Object[0]), this.enabled);
    }

    @aiK(aDT=5)
    private void update() {
        this.aRr().forEach(string -> {
            String string2 = WY.getTextWithoutFormattingCodes(string);
            if (string2.contains("Bloodfiend") && string2.contains("\u0489")) {
                ais.bha.a(u.a.STEAK_STAKE, System.currentTimeMillis());
                ais.bha.E(WY.DARK_BLUE.getModColor());
            }
        });
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

