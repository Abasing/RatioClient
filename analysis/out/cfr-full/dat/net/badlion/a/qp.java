/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.qq;
import net.badlion.a.qr;
import net.badlion.a.qs;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class qp
extends qH {
    private final EI<?> Lr;
    private String text;

    public qp(String string, String string2, String string3, String string4, cx<String> cx2, cx<String> cx3) {
        this("", string, string2, string3, string4, cx2, cx3);
    }

    public qp(String string, String string2, String string3, String string4, cx<String> cx2) {
        this("", string, string2, string3, string4, null, cx2);
    }

    public qp(String string, String string2, String string3, String string4, String string5, cx<String> cx2, cx<String> cx3) {
        this.text = string;
        qq qq2 = new qq(this, cx2);
        qr qr2 = new qr(this, cx3);
        zu[] zuArray = new zu[3];
        zuArray[0] = ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.translate(string2, new Object[0])).bT("popup-menu-header-title"), new AB("popup-menu").f(qq2)});
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = string3 != null ? new Ah(LC.translate(string3, new Object[0])).bT("popup-menu-label") : null;
        this.Lr = ((EI)new EI(new qs(this)).bT("popup-menu-input-field")).ck(string);
        zuArray2[1] = this.Lr;
        zuArray[1] = ((zt)new zt().bT("popup-menu-anchor")).d(zuArray2);
        zuArray[2] = ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.translate(string4, new Object[0])).f(qq2)).bT("popup-menu-btn"), ((AO)new AO(LC.translate(string5, new Object[0])).f(qr2)).bT("popup-menu-btn popup-confirm")});
        Object t2 = ((Ab)new Ab().bT("popup-menu")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public qp ay(int n2) {
        this.Lr.bk(n2);
        this.Lr.Eg().cf(true);
        return this;
    }

    @Override
    public void open() {
        super.open();
        this.Lr.Eg().cb(true);
    }

    static /* synthetic */ String a(qp qp2) {
        return qp2.text;
    }

    static /* synthetic */ String a(qp qp2, String string) {
        qp2.text = string;
        return qp2.text;
    }
}

