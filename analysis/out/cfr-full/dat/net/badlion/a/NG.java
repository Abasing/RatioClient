/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.CX;
import net.badlion.a.Fl;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.oK;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ng<T extends ng<?>>
extends Ab<T> {
    private final AB<?> GM;
    private final zu<?> GN;
    private boolean GO = false;

    public ng() {
        this(null, new zu[0]);
    }

    public ng(String string, zu<?> ... zuArray) {
        this(true, "", string, zuArray);
    }

    public ng(String string, String string2, zu<?> ... zuArray) {
        this(true, string, string2, zuArray);
    }

    public ng(boolean bl2, String string, String string2, zu<?> ... zuArray) {
        boolean bl3;
        boolean bl4 = bl3 = db.minecraft.kA() != null;
        if (!bl3) {
            this.sp();
        }
        ((ng)((ng)this.bT("lite-center-menu-container-title")).bT(string + "-center-menu-container-title")).d(new zu[]{bl2 ? new Fl("center-menu").bT(string + "-center-menu") : null});
        if (string2 != null) {
            this.d(new zu[]{bl2 ? ((CX)new CX().bT("center-menu-header-divider")).bT(string + "-center-menu-header-divider") : null, ((Ah)new Ah(string2).bT("center-menu-header-title")).bT(string + "-center-menu-header-title")});
        }
        this.GN = ((zt)new zt().bT("center-menu-right-container")).bT(string + "-center-menu-right-container");
        if (zuArray != null) {
            for (zu<?> zu2 : zuArray) {
                this.GN.y(zu2);
            }
        }
        zu[] zuArray2 = new zu[1];
        this.GM = (AB)new AB("center-menu-search").f(() -> {
            if (db.getInstance().fu().hz().isTrue() && asw.isOnSkyblock()) {
                db.getInstance().fI().o(oK.class);
            }
            this.Hv.close(this.GO);
        });
        zuArray2[0] = this.GM;
        this.GN.d(zuArray2);
        this.y(this.GN);
    }

    public T a(At.a a2) {
        this.GM.f(a2);
        return (T)this;
    }

    public T sp() {
        this.GO = true;
        return (T)this;
    }

    public zu<?> sq() {
        return this.GN;
    }
}

