/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.Vg;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aoq;
import net.badlion.a.asA;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ci;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aoo
extends aoq {
    private static final aCN bDY = new aCN(0x77FF0000);
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient UI bDZ;

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Blood Ichor Highlight", new Object[0]), this.enabled);
    }

    @aiK(aDT=5)
    private void update() {
        if (this.bDZ == null) {
            this.aRq();
            return;
        }
        if (this.bDZ.isDead()) {
            this.bDZ = null;
        }
    }

    private void aRq() {
        this.Q(4.0, 3.0, 1.0).forEach(uI2 -> {
            if (this.bDZ != null) {
                return;
            }
            if (!uI2.WL() || uI2.WM() || uI2.XB() == null || uI2.XB().isEmpty()) {
                return;
            }
            Vg vg2 = uI2.XB();
            String string = asA.ah(vg2).orElse(null);
            if (string == null) {
                return;
            }
            if (string.endsWith("/492f08c1294829d471a8e0109a06fb6ae717e5faf3e0808408a66d889227dac7")) {
                this.bDZ = uI2;
            }
        });
    }

    @aiG
    private void c(fY fY2) {
        if (this.bDZ == null) {
            return;
        }
        ci.a(this.bDZ.lO() - 0.5, this.bDZ.lP(), this.bDZ.lQ() - 0.5, bDY, true, fY2.lY());
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

