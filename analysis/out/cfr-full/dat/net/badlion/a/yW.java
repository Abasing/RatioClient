/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.azC;
import net.badlion.a.aza;
import net.badlion.a.db;
import net.badlion.a.yJ;
import net.badlion.a.yM;

public class yw {
    private final azC Tc;

    public yw(azC azC2) {
        this.Tc = azC2;
    }

    public void zg() {
        this.aD(false);
    }

    public void aD(boolean bl2) {
        if (this.Tc.boC() && !bl2) {
            db.getInstance().fI().a((yM)new yJ(LC.b("Join", new Object[0]), string -> {
                aza.bny().a(this.Tc, (String)string);
                this.zh();
            }), true);
        } else {
            aza.bny().a(this.Tc, (String)null);
            this.zh();
        }
    }

    private void zh() {
        aza.bnA().a(aHH.a.INFO, LC.b("Joining {0}, please wait...", this.Tc.aLL()));
    }
}

