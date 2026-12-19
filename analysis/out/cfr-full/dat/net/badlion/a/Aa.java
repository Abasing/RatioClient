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
import net.badlion.a.zt;
import net.badlion.a.zu;

public class Aa<T extends Aa<?>>
extends Ab<T> {
    private final AB<?> GM;
    private final zu<?> GN;
    private boolean GO = false;

    public Aa() {
        this(null, new zu[0]);
    }

    public Aa(String string, zu<?> ... zuArray) {
        this(true, "", string, zuArray);
    }

    public Aa(String string, String string2, zu<?> ... zuArray) {
        this(true, string, string2, zuArray);
    }

    public Aa(boolean bl2, String string, String string2, zu<?> ... zuArray) {
        ((Aa)((Aa)this.bT("center-menu-container-title")).bT(string + "-center-menu-container-title")).d(new zu[]{bl2 ? new Fl("center-menu").bT(string + "-center-menu") : null});
        if (string2 != null) {
            this.d(new zu[]{bl2 ? ((CX)new CX().bT("center-menu-header-divider")).bT(string + "-center-menu-header-divider") : null, ((Ah)new Ah(string2).bT("center-menu-header-title")).bT(string + "-center-menu-header-title")});
        }
        this.GN = ((zt)new zt().bT("center-menu-right-container")).bT(string + "-center-menu-right-container");
        if (zuArray != null) {
            for (zu<?> zu2 : zuArray) {
                this.GN.y(zu2);
            }
        }
        this.GM = (AB)new AB("center-menu").f(() -> this.Hv.close(this.GO));
        this.GN.y(this.GM);
        this.y(this.GN);
    }

    public T d(At.a a2) {
        this.GM.f(a2);
        return (T)this;
    }

    public T BU() {
        this.GO = true;
        return (T)this;
    }

    public zu<?> sq() {
        return this.GN;
    }
}

