/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Ah;
import net.badlion.a.IR;
import net.badlion.a.Ij;
import net.badlion.a.Kc;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class Ii
extends zu<Ii> {
    private final int count;
    private final Function<Integer, String> akt;
    private final List<zu<?>> elements;
    private final List<List<zu<?>>> aku;
    private final b akv;
    private final b akw;
    private final zu<?> akx;
    private final Ah<?> aco;
    private int page;

    public Ii(a a2, String string, int n2) {
        this(a2, string, n2, "");
    }

    public Ii(a a2, String string, int n2, String string2) {
        this(a2, string, n2, string2, null);
    }

    public Ii(a a2, String string, int n2, String string2, Function<Integer, String> function) {
        this.count = n2;
        this.akt = function;
        this.elements = new ArrayList();
        this.aku = new ArrayList();
        this.page = 0;
        zt zt2 = (zt)new zt().bT("sba-profile-viewer-page-header" + string2);
        this.akv = (b)new b(gP.vg, -1, null).bT("sba-profile-viewer-page-arrow");
        zt2.y(this.akv);
        if (string != null) {
            this.aco = (Ah)new Ah(string).bT("sba-profile-viewer-page-title");
            zt2.y(this.aco);
        } else {
            this.aco = null;
        }
        this.akw = (b)new b(gP.vh, 1, null).bT("sba-profile-viewer-page-arrow");
        zt2.y(this.akw);
        this.akx = new zt().bT("sba-profile-viewer-page-container" + string2);
        if (a2 == a.ABOVE) {
            this.d(zt2, this.akx);
        } else {
            this.d(this.akx, zt2);
        }
        this.a(new Kc[]{Kc.RENDER});
    }

    @Override
    public void init() {
        this.refresh();
        super.init();
    }

    @Override
    public void Bl() {
        this.refresh();
        super.Bl();
    }

    public void p(zu<?> zu2) {
        this.elements.add(zu2);
    }

    public void r(List<zu<?>> list) {
        this.aku.add(list);
    }

    private void refresh() {
        if (!this.aku.isEmpty()) {
            this.Gk();
            return;
        }
        int n2 = this.Gl();
        if (this.page < 0) {
            this.page = 0;
        }
        if (this.page >= n2) {
            this.page = n2 - 1;
        }
        this.akv.akz = this.page > 0;
        this.akw.akz = this.page < n2 - 1;
        int n3 = this.page * this.count;
        int n4 = (this.page + 1) * this.count;
        for (zu<?> iterator : this.akx.getChildren()) {
            iterator.rE();
        }
        this.akx.Bi();
        if (this.aco != null && this.akt != null) {
            this.aco.ca((String)this.akt.apply((Object)this.page));
        }
        int n5 = 0;
        for (zu<?> zu2 : this.elements) {
            if (n5 >= n3) {
                if (n5 >= n4) break;
                this.akx.y(zu2);
            }
            ++n5;
        }
        for (zu<?> zu2 : this.akx.getChildren()) {
            this.Hv.o(zu2);
        }
    }

    private void Gk() {
        int n2 = this.aku.size();
        if (this.page < 0) {
            this.page = 0;
        }
        if (this.page >= n2) {
            this.page = n2 - 1;
        }
        this.akv.akz = this.page > 0;
        this.akw.akz = this.page < n2 - 1;
        List<zu<?>> list = this.aku.get(this.page);
        for (zu<?> zu2 : this.akx.getChildren()) {
            zu2.rE();
        }
        this.akx.Bi();
        if (this.aco != null && this.akt != null) {
            this.aco.ca((String)this.akt.apply((Object)this.page));
        }
        for (zu<?> zu2 : list) {
            this.akx.y(zu2);
        }
        for (zu<?> zu2 : this.akx.getChildren()) {
            this.Hv.o(zu2);
        }
    }

    public void bq(int n2) {
        this.page = n2;
    }

    public int Gl() {
        return Math.max(0, this.elements.size() - 1) / this.count + 1;
    }

    public static enum a {
        ABOVE,
        BELOW;

    }

    private class b
    extends zu<b> {
        private final String resource;
        private final int aky;
        private boolean akz;

        private b(String string, int n2) {
            this.resource = string;
            this.aky = n2;
            this.akz = false;
            this.a(Kc.RENDER, Kc.MOUSE_CLICK);
        }

        private b(gN gN2, int n2) {
            this(gN2.nz(), n2);
        }

        @Override
        public void a(IR iR2) {
            if (this.akz && db.jl.lZ(this.resource)) {
                gI.b(this.x, this.y, 0.0f, 0.0f, this.width, this.height);
            }
        }

        @Override
        public boolean m(int n2, int n3, int n4) {
            if (this.akz && this.H(n2, n3)) {
                Ii ii2 = Ii.this;
                ii2.page = ii2.page + this.aky;
                Ii.this.refresh();
                Ii.this.akx.Bl();
                return true;
            }
            return super.m(n2, n3, n4);
        }

        /* synthetic */ b(gN gN2, int n2, Ij ij2) {
            this(gN2, n2);
        }
    }
}

