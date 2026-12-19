/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.CM;
import net.badlion.a.EC;
import net.badlion.a.EI;
import net.badlion.a.IR;
import net.badlion.a.Jm;
import net.badlion.a.Kc;
import net.badlion.a.LC;
import net.badlion.a.UD;
import net.badlion.a.UE;
import net.badlion.a.Xv;
import net.badlion.a.db;
import net.badlion.a.gH;
import net.badlion.a.gL;
import net.badlion.a.gP;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.aP;
import org.apache.commons.lang3.SystemUtils;

public class CL
extends Ab<CL> {
    private final Ah<?> abu;
    private final Ah<?> abv;
    private final zt abw;
    private final zt abx;
    private EI<?> RL;
    private EC Zq;
    private zt aby;
    private UD abz;
    private int abA = 1;

    public CL(UE uE2, UD uD2, Jm jm2) {
        this.abz = uD2;
        String string2 = "";
        String string3 = "";
        if (this.abz != null) {
            string3 = this.abz.getName();
            string2 = this.b(uE2);
        }
        this.c(Kc.KEY_PRESS);
        this.bT("data-pack-file-editor");
        zu[] zuArray = new zu[2];
        zu[] zuArray2 = new zu[2];
        this.abu = (Ah)((Ah)new Ah(string3).bT("data-pack-edit-menu-file-name")).a(jm2);
        zuArray2[0] = this.abu;
        zu[] zuArray3 = new zu[4];
        zuArray3[0] = (zu)((zt)((zt)new zt().nX()).R(8.0f)).p(24.0f, 24.0f);
        this.RL = (EI)((EI)((zu)((EI)new EI(LC.b("Search (case sensitive)", new Object[0])).A(string -> {
            this.RL.Eg().cb(true);
            this.Zq.a(EC.f.AHEAD);
            this.Dd();
        })).z((String string) -> {
            this.Zq.aK((String)string);
            this.Dd();
        })).bT("data-pack-search-field")).L(1.0f);
        zuArray3[1] = this.RL;
        zuArray3[2] = (zu)((gH)((AC)((AC)((AC)((AC)new AC(gP.vi).bT("data-pack-search-nav-icon")).f(() -> {
            this.Zq.a(EC.f.BEHIND);
            this.Dd();
        })).L(1.0f)).aJ(32)).at(1.0f)).nx();
        zuArray3[3] = (zu)((gH)((AC)((AC)((AC)((AC)new AC(gP.vj).f(() -> {
            this.Zq.a(EC.f.AHEAD);
            this.Dd();
        })).bT("data-pack-search-nav-icon")).L(1.0f)).aJ(32)).at(1.0f)).nx();
        zuArray2[1] = ((zt)new zt().bT("data-pack-top-row-right")).d(zuArray3);
        this.abx = (zt)((zt)new zt().bT("data-pack-top-row-container")).d(zuArray2);
        zuArray[0] = this.abx;
        zu[] zuArray4 = new zu[2];
        zu[] zuArray5 = new zu[1];
        this.abv = (Ah)((Ah)new Ah("1", 1.15f).bT("data-pack-file-editor-lines-text")).a(jm2);
        zuArray5[0] = this.abv;
        zuArray4[0] = ((Ab)new Ab().bT("data-pack-file-editor-lines")).d(zuArray5);
        this.Zq = ((EC)((EC)new EC.a().cg(true).v(new CM(this)).DX().bT("data-pack-file-editor-input")).a(jm2)).cf(string2);
        this.abw = (zt)((zt)new zt().bT("data-pack-file-editor-input-anchor")).y(this.Zq);
        zuArray4[1] = this.abw;
        this.aby = (zt)((zt)new zt().bT("data-pack-file-scroll")).d(zuArray4);
        zuArray[1] = this.aby;
        this.d(zuArray);
        this.abx.bj(this.abz == null);
    }

    @Override
    public void a(IR iR2) {
        super.a(iR2);
        if (this.Zq.getLineCount() != this.abA) {
            this.abA = this.Zq.getLineCount();
            StringBuilder stringBuilder = new StringBuilder();
            for (int i2 = 1; i2 <= this.abA; ++i2) {
                if (i2 != 1) {
                    stringBuilder.append("\n");
                }
                stringBuilder.append(i2);
            }
            this.abv.ca(stringBuilder.toString());
            this.bm(true);
        }
    }

    @Override
    public boolean d(char c2, int n2) {
        if (n2 == db.jG.j(Xv.a.KEY_F) && (SystemUtils.IS_OS_MAC_OSX ? aP.bBG() : aP.bBE())) {
            this.RL.Eg().cb(true);
            this.RL.Eg().selectAll();
            return true;
        }
        return super.d(c2, n2);
    }

    public void a(UE uE2, UD uD2) {
        if (this.abz != null && !this.abz.Wq()) {
            this.abz.dM(null);
            this.abz.dN(null);
        }
        this.abz = uD2;
        if (this.abz == null) {
            this.Zq.cf("");
            this.abu.ca("");
        } else {
            String string = this.b(uE2);
            this.Zq.cf(string);
            this.abu.ca(uD2.getName());
        }
        this.abx.bj(this.abz == null);
        this.bm(true);
    }

    private String b(UE uE2) {
        String string;
        if (this.abz.Wq()) {
            string = this.abz.Wr();
        } else {
            string = db.minecraft.VM().a(uE2, this.abz.getPath());
            string = string == null ? "" : string.replaceAll("\r", "");
            this.abz.dM(string);
        }
        return string;
    }

    private void Dd() {
        this.abw.Bj().By().y(this.Zq.DR());
        this.aby.Bj().Bz().y(this.Zq.DS());
    }

    public void d(Xv.a a2) {
        float f2 = this.Zq.DR() + 20.0f;
        float f3 = this.Zq.DS() + 20.0f;
        gL gL2 = this.abw.Bj().By();
        gL gL3 = this.aby.Bj().Bz();
        if (f2 - 10.0f < gL2.nC()) {
            if (a2 == Xv.a.KEY_LEFT) {
                gL2.y(gL2.nC() - 20.0f);
            } else if (a2 == Xv.a.KEY_UP || a2 == Xv.a.KEY_DOWN || a2 == Xv.a.KEY_RIGHT) {
                gL2.y(f2 - 50.0f);
            }
        } else if (f2 + 10.0f > gL2.nC() + (float)gL2.nH()) {
            if (a2 == Xv.a.KEY_RIGHT) {
                gL2.y(gL2.nC() + 20.0f);
            } else if (a2 == Xv.a.KEY_UP || a2 == Xv.a.KEY_DOWN || a2 == Xv.a.KEY_LEFT) {
                gL2.y(f2 - (float)gL2.nH() + 50.0f);
            }
        } else if (f3 - 10.0f < gL3.nC()) {
            if (a2 == Xv.a.KEY_UP && f3 - 10.0f < gL3.nC()) {
                gL3.y(gL3.nC() - 20.0f);
            }
        } else if (f3 + 10.0f > gL3.nC() + (float)gL3.nH() && a2 == Xv.a.KEY_DOWN && f3 - 10.0f < gL3.nC()) {
            gL3.y(gL3.nC() + 20.0f);
        }
    }

    static /* synthetic */ EC a(CL cL2) {
        return cL2.Zq;
    }

    static /* synthetic */ UD b(CL cL2) {
        return cL2.abz;
    }

    static /* synthetic */ zt c(CL cL2) {
        return cL2.abw;
    }
}

