/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.IR;
import net.badlion.a.Il;
import net.badlion.a.Kc;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class Ik
extends zu<Ik> {
    private final List<List<zu<?>>> elements;
    private final cx<Integer> aiu;
    private final b akB;
    private final b akC;
    private final zu<?> akx;
    private int page;

    public Ik(List<List<zu<?>>> list, cx<Integer> cx2) {
        this(list, cx2, "");
    }

    public Ik(List<List<zu<?>>> list, cx<Integer> cx2, String string) {
        this.aiu = cx2;
        this.elements = list;
        this.page = 0;
        this.akB = (b)new b(gP.vg, -1, null).bT("sba-profile-viewer-page-navigator-arrow");
        this.y(this.akB);
        this.akx = new zt().bT("sba-profile-viewer-page-navigator-container" + string);
        this.y(this.akx);
        this.akC = (b)new b(gP.vh, 1, null).bT("sba-profile-viewer-page-navigator-arrow");
        this.y(this.akC);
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

    private void refresh() {
        int n2 = this.elements.size();
        if (this.page < 0) {
            this.page = 0;
        }
        if (this.page >= n2) {
            this.page = n2 - 1;
        }
        this.akB.akz = this.page > 0;
        this.akC.akz = this.page < n2 - 1;
        for (zu<?> zu2 : this.akx.getChildren()) {
            zu2.rE();
        }
        this.akx.Bi();
        for (zu<?> zu2 : this.elements.get(this.page)) {
            this.akx.y(zu2);
        }
        for (zu<?> zu2 : this.akx.getChildren()) {
            zu2.k(this.Hv);
        }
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
                Ik ik2 = Ik.this;
                ik2.page = ik2.page + this.aky;
                Ik.this.Bl();
                Ik.this.aiu.update(Ik.this.page);
                return true;
            }
            return super.m(n2, n3, n4);
        }

        /* synthetic */ b(gN gN2, int n2, Il il2) {
            this(gN2, n2);
        }
    }
}

