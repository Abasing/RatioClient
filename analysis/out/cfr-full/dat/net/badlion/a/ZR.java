/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.CX;
import net.badlion.a.EN;
import net.badlion.a.Fl;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class zR<T extends zR<?>>
extends Ab<T> {
    private final EN<?> BI;
    private final AB<?> GM;
    private final zu<?> GN;
    private boolean GO = false;

    public zR() {
        this(null, new zu[0]);
    }

    public zR(String string, zu<?> ... zuArray) {
        this(true, "", string, zuArray);
    }

    public zR(String string, String string2, zu<?> ... zuArray) {
        this(true, string, string2, zuArray);
    }

    public zR(boolean bl2, String string, String string2, zu<?> ... zuArray) {
        ((zR)((zR)this.bT("lite-center-menu-container-title")).bT(string + "-center-menu-container-title")).d(new zu[]{bl2 ? new Fl("center-menu").bT(string + "-center-menu") : null});
        if (string2 != null) {
            this.d(new zu[]{bl2 ? ((CX)new CX().bT("center-menu-header-divider")).bT(string + "-center-menu-header-divider") : null, ((Ah)new Ah(string2).bT("center-menu-header-title")).bT(string + "-center-menu-header-title")});
        }
        this.GN = ((zt)new zt().bT("center-menu-right-container")).bT(string + "-center-menu-right-container");
        if (zuArray != null) {
            for (zu<?> zu2 : zuArray) {
                this.GN.y(zu2);
            }
        }
        zu[] zuArray2 = new zu[2];
        this.BI = (EN)((EN)new EN().bT("center-igm-search")).bT(string + "-center-igm-search");
        zuArray2[0] = this.BI;
        this.GM = (AB)new AB("center-menu-search").f(() -> this.Hv.close(this.GO));
        zuArray2[1] = this.GM;
        this.GN.d(zuArray2);
        this.y(this.GN);
    }

    public T c(At.a a2) {
        this.GM.f(a2);
        return (T)this;
    }

    public T BI() {
        this.GO = true;
        return (T)this;
    }

    public EN<?> sk() {
        return this.BI;
    }

    public zu<?> sq() {
        return this.GN;
    }
}

