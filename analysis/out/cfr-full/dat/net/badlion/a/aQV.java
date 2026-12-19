/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.ais;
import net.badlion.a.aqg;
import net.badlion.a.aqh;
import net.badlion.a.db;

public class aqv
extends aqh {
    private List<String> bOy = null;
    private boolean bOz = false;

    public aqv(aqg aqg2) {
        super(aqg2);
    }

    @Override
    public void end() {
        if (this.bOy != null) {
            db.iW.y(1.0 / this.aWd().bOa, 1.0 / this.aWd().bOb, 1.0 / this.aWd().bOc);
            this.bNS.aWf().a((int)((double)this.aWr().kY() * this.aWd().bOa), (int)((double)this.aWr().kZ() * this.aWd().bOb), this.bOy);
            db.iW.y(this.aWd().bOa, this.aWd().bOb, this.aWd().bOc);
            this.bOy = null;
            if (this.bOz) {
                this.bOz = false;
                ais.bhm.aHf();
            }
        }
    }

    public void au(List<String> list) {
        this.bOy = list;
    }

    public void c(List<String> list, boolean bl2) {
        this.bOy = list;
        this.bOz = bl2;
    }
}

