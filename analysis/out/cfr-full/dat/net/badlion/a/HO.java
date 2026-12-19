/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IR;
import net.badlion.a.Kc;
import net.badlion.a.agB;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.zu;

public class Ho
extends zu<Ho> {
    private final agB Np;
    private boolean ajb = true;

    public Ho(agB agB2) {
        this.Np = agB2;
        this.c(Kc.RENDER);
    }

    @Override
    public void a(IR iR2) {
        if (this.ajb) {
            db.iW.adS();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.cw(this.Np.azo().aCd());
            gI.a((float)((int)this.x + 4), (float)((int)this.y + 4), 0.0f, (float)(-((int)this.height - 8)), (float)((int)this.width - 8), (float)((int)this.height - 8), this.width - 8.0f, -(this.height - 8.0f));
            db.iW.cw(0);
            this.Np.azo().clean();
        }
    }

    public void cu(boolean bl2) {
        this.ajb = bl2;
        this.Np.azo().fb(bl2);
    }

    public boolean isShowing() {
        return this.ajb;
    }
}

