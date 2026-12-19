/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ah;
import net.badlion.a.DE;
import net.badlion.a.Db;
import net.badlion.a.Hg;
import net.badlion.a.Hh;
import net.badlion.a.Hi;
import net.badlion.a.Kj;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class Hf
extends Db<String, Hf> {
    private final boolean aiT;

    public Hf(String string, boolean bl2, cx<String> cx2) {
        super(string, string.isEmpty() ? LC.b("Default", new Object[0]) : string, cx2, new Hg());
        this.aiT = bl2;
    }

    @Override
    public void init() {
        this.Dv();
        this.nk().a(this.Bd(), this.Bg(), this, Kj.a.WIDTH);
        this.nl().a(this.Bd(), this.Bh(), this, Kj.a.HEIGHT);
        int n2 = db.getInstance().fC().ayj().azj().size();
        int n3 = 0;
        for (String string : db.getInstance().fC().ayj().azj().keySet()) {
            DE dE2 = (DE)new DE<String>(string, new Hh(this)).s(this.nk().Ky(), this.nl().Ky());
            dE2.y((zu<?>)((Ah)((Ah)new Ah((String)this.YJ.apply((Object)string)).bT("dropdown-segment-text")).b(this.nl())).aH(6));
            if (n3 == 1) {
                dE2.bT("dropdown-segment-top");
            } else if (n3 == n2) {
                dE2.bT("dropdown-segment-bottom");
            }
            this.a(dE2);
            ++n3;
        }
        if (this.aiT) {
            DE dE3 = (DE)new DE<String>("", new Hi(this)).s(this.nk().Ky(), this.nl().Ky());
            dE3.d(new zu[]{((Ah)((Ah)new Ah(LC.b("Manage layers", new Object[0])).bT("dropdown-segment-text-highlight")).b(this.nl())).aH(6)});
            this.a(dE3);
        }
        super.init();
    }

    @Override
    public void bX(boolean bl2) {
        if (bl2) {
            this.Bl();
        }
        super.bX(bl2);
    }
}

