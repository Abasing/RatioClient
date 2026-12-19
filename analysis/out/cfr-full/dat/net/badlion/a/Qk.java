/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qH;
import net.badlion.a.ql;
import net.badlion.a.qm;
import net.badlion.a.qn;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class qk
extends qH {
    private cx<Boolean> Ln;
    private boolean Lo = false;

    public qk(String string, String string2, String string3, String string4, cx<Boolean> cx2) {
        this(string, string2, string3, string4, a.CONFIRM, cx2);
    }

    public qk(String string, String string2, String string3, String string4, a a2, cx<Boolean> cx2) {
        this.Ln = cx2;
        String string5 = "";
        if (db.eX()) {
            string5 = "lite";
        }
        Ay ay2 = null;
        Object t2 = ((Ab)((Ab)new Ab().bT("popup-menu")).bT(string5 + "-popup-menu")).d(new zu[]{((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(string5 + "-popup-menu-header")).d(new zu[]{a2 == a.INSIDER ? new Ae(gP.wo).bT("popup-menu-header-icon") : null, ((Ah)new Ah(string).bT("popup-menu-header-title")).bT(string5 + "-popup-menu-header-title"), new AB(string5.isEmpty() ? "popup-menu" : string5 + "-popup-menu").f(new ql(this))}), ((zt)((zt)new zt().bT("popup-menu-anchor")).bT(string5 + "-popup-menu-anchor")).l(this.h(string5, string2)), ((Ab)((Ab)new Ab().bT("popup-menu-footer")).bT(string5 + "-popup-menu-footer")).d(string3 != null ? (ay2 = (Ay)((AO)new AO(LC.translate(string3, new Object[0])).f(new qm(this))).c("popup-menu-btn", string5 + "-popup-menu-btn")) : null, string4 != null ? ((AO)new AO(LC.translate(string4, new Object[0])).f(new qn(this))).c("popup-menu-btn", string5 + "-popup-menu-btn") : null)});
        if (ay2 != null) {
            switch (a2) {
                case CONFIRM: 
                case INSIDER: {
                    ay2.c("popup-confirm", string5 + "-popup-menu-confirm");
                    break;
                }
                case DELETE: {
                    ay2.c("popup-delete", string5 + "-popup-menu-delete");
                }
            }
        }
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        if (this.Ln != null) {
            this.Ln.update(this.Lo);
        }
    }

    protected List<zu<?>> h(String string, String string2) {
        return Collections.singletonList(((Ah)new Ah(string2).bT("popup-menu-label")).bT(string + "-popup-menu-label"));
    }

    public void c(cx<Boolean> cx2) {
        this.Ln = cx2;
    }

    static /* synthetic */ boolean a(qk qk2, boolean bl2) {
        qk2.Lo = bl2;
        return qk2.Lo;
    }

    public static enum a {
        CONFIRM,
        DELETE,
        INSIDER;

    }
}

