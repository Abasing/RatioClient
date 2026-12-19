/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.Ab;
import net.badlion.a.EN;
import net.badlion.a.JD;
import net.badlion.a.Xv;
import net.badlion.a.aeN;
import net.badlion.a.aeO;
import net.badlion.a.db;
import net.badlion.a.nA;
import net.badlion.a.yM;
import net.badlion.a.zJ;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class nz
extends yM {
    private final zu<?> ET;
    private final EN<?> EU;

    public nz() {
        zu[] zuArray = new zu[2];
        this.ET = ((zV)((zV)new zV().bT("jei-items-list")).bn(false)).l(this.rt());
        zuArray[0] = this.ET;
        this.EU = ((EN)new EN().bT("jei-search-field")).B(new nA(this));
        zuArray[1] = this.EU;
        Object t2 = ((Ab)new Ab().bT("jei-main-container")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.aG(false);
    }

    @Override
    public boolean a(char c2, int n2, boolean bl2, boolean bl3) {
        block1: {
            if (this.sR().awe().mh() == Xv.a.KEY_UNKNOWN || !this.sR().awe().aa(n2)) break block1;
            JD jD2 = db.getInstance().fI().Ae();
            for (zu<?> zu2 : this.ET.getChildren()) {
                if (((zJ)zu2).Q(jD2.getX(), jD2.getY())) break;
            }
        }
        return super.a(c2, n2, bl2, bl3);
    }

    public boolean rr() {
        return this.EU.Eg().isFocused();
    }

    public boolean rs() {
        float f2 = db.minecraft.UH();
        float f3 = db.minecraft.UI();
        JD jD2 = db.getInstance().fI().Ae();
        float f4 = jD2.getX() + 10;
        float f5 = jD2.getY() + 20;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 + this.EU.width > f2) {
            f4 = f2 - this.EU.width;
        }
        if (f5 < 0.0f) {
            f5 = 0.0f;
        } else if (f5 + this.EU.height > f3) {
            f5 = f3 - this.EU.height;
        }
        return this.ET.H((int)f4, (int)f5);
    }

    private Collection<zu<?>> rt() {
        return this.aO("");
    }

    private Collection<zu<?>> aO(String string) {
        ArrayList arrayList = new ArrayList();
        List<aeN> list = string.isEmpty() ? this.sR().awc() : this.sR().fH(string);
        for (aeN aeN2 : list) {
            arrayList.add((zu<?>)((zt)new zJ(aeN2).O(10.0f)).R(5.0f));
        }
        return arrayList;
    }

    private void ru() {
        for (zu<?> zu2 : this.ET.getChildren()) {
            zu2.rE();
        }
        this.ET.getChildren().clear();
    }

    private aeO sR() {
        return db.getInstance().getWrapper().getActiveModProfile().getJustEnoughItems();
    }

    static /* synthetic */ zu a(nz nz2) {
        return nz2.ET;
    }

    static /* synthetic */ void b(nz nz2) {
        nz2.ru();
    }

    static /* synthetic */ Collection a(nz nz2, String string) {
        return nz2.aO(string);
    }
}

