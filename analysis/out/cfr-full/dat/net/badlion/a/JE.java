/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.Bj;
import net.badlion.a.Bu;
import net.badlion.a.LC;
import net.badlion.a.aCU;
import net.badlion.a.aCX;
import net.badlion.a.aDt;
import net.badlion.a.aDu;
import net.badlion.a.db;
import net.badlion.a.jf;
import net.badlion.a.jg;
import net.badlion.a.jh;
import net.badlion.a.jj;
import net.badlion.a.jk;
import net.badlion.a.jl;
import net.badlion.a.qH;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class je
extends qH {
    protected final List<Bu> BB = new ArrayList<Bu>();
    protected aDt BC;

    public je() {
        this.pO();
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    protected void pO() {
        this.BB.clear();
        Ab ab2 = (Ab)((Ab)new Ab().bT("cosmetics-outfit-menu-container")).d(new zu[]{((Ab)new Ab().bT("cosmetics-outfit-menu-header-container")).d(new zu[]{new Ah(LC.b("Outfits", new Object[0])).bT("cosmetics-outfit-menu-title"), new AB("cosmetics-outfit-menu").f(new jf(this))}), ((zt)new zt().bT("cosmetics-outfit-menu-outfits-anchor")).d(new zu[]{((Ab)((Ab)new Ab().bT("cosmetics-outfit-menu-outfits-container")).l(this.pP())).y(this.pR())}), ((Ab)new Ab().bT("cosmetics-outfit-menu-footer-container")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).bT("cosmetics-outfit-menu-footer-cancel-btn")).f(new jg(this)), ((AO)new AO(LC.b("Apply", new Object[0])).bT("cosmetics-outfit-menu-footer-apply-btn")).f(new jh(this))})});
        this.p(ab2);
    }

    protected Collection<zu<?>> pP() {
        aDu aDu2 = db.getInstance().eY().bsF();
        ArrayList arrayList = new ArrayList();
        for (aDt aDt2 : aDu2.buM()) {
            zu<?> zu2 = this.a(aDt2, new jj(this, aDu2, aDt2), new jk(this, aDu2, aDt2));
            arrayList.add(zu2);
        }
        return arrayList;
    }

    protected zu<?> a(aDt aDt2, cx<String> cx2, cx<Boolean> cx3) {
        Bu bu2 = new Bu(aDt2, cx2, cx3);
        bu2.k(new jl(this, aDt2, bu2));
        this.BB.add(bu2);
        return bu2;
    }

    protected cx<Boolean> pQ() {
        return bl2 -> {
            aCX aCX2 = db.getInstance().eY();
            String string = this.az(LC.b("Outfit {0}", aCX2.bsF().buM().size() + 1));
            aDt aDt2 = new aDt(string);
            List<aCU> list = aCX2.bsc().bwP().buE();
            block3: for (aCU aCU2 : list) {
                switch (aCU2.brv()) {
                    case INSIDER_NAMETAG_BORDER: 
                    case INSIDER_NAMETAG_ICON: 
                    case INSIDER_NAMETAG_MESSAGE: 
                    case BLC_NAMETAG_ICON: 
                    case HD_SKIN: 
                    case SUPPORTER_PASS_ICON: {
                        continue block3;
                    }
                }
                aDt2.buK().add(aCU2);
            }
            aCX2.bsF().a(aDt2);
            aCX2.bsF().buM().add(aDt2);
            yM yM2 = db.getInstance().fI().j(this.getClass());
            if (yM2 != null) {
                yM2.focus();
            }
        };
    }

    protected Ay<?> pR() {
        return new Bj().j(this.pQ());
    }

    protected String az(String string) {
        for (aDt aDt2 : db.getInstance().eY().bsF().buM()) {
            if (!aDt2.getName().equalsIgnoreCase(string)) continue;
            string = string + " (1)";
            return this.az(string);
        }
        return string;
    }
}

