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

public class aot
extends aoq {
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient long blY;

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Twinclaws Alert", new Object[0]), this.enabled);
    }

    @aiK(aDT=5)
    private void update() {
        if (System.currentTimeMillis() - this.blY < 5000L) {
            return;
        }
        this.aRr().forEach(string -> {
            String string2 = WY.getTextWithoutFormattingCodes(string);
            if (string2.contains("TWINCLAWS")) {
                ais.bha.a(u.b.TWINCLAWS, System.currentTimeMillis());
                ais.bha.gV("Use Holy Ice!");
                ais.bha.F(WY.AQUA.getModColor());
                this.blY = System.currentTimeMillis();
            }
        });
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

