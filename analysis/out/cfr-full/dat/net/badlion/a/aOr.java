/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aoq;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ci;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aor
extends aoq {
    private static final aCN bEa = new aCN(-65536);
    private static final aCN bEb = new aCN(-1996554240);
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient UI bEc;

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Killer Spring Highlight", new Object[0]), this.enabled);
    }

    @aiK(aDT=5)
    private void update() {
        if (this.bEc != null) {
            return;
        }
        this.P(3.0, 3.0, 3.0).forEach(uI2 -> {
            String string = WY.getTextWithoutFormattingCodes(uI2.WN());
            if (string.startsWith("BOOM ")) {
                this.bEc = uI2;
            }
        });
    }

    @aiG
    private void c(fY fY2) {
        if (this.bEc == null || this.bEc.isDead()) {
            this.bEc = null;
            return;
        }
        ci.a(this.bEc, 1.0, -5.0, bEb, 3.0f, true, true, fY2.lY());
        ci.a(this.bEc, 1.0, -5.0, bEa, 3.0f, false, true, fY2.lY());
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

