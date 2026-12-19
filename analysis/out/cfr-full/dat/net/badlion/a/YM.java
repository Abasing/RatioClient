/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Fl;
import net.badlion.a.db;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ym
extends yM {
    public ym() {
        this.p((zu<?>)((zt)new zt().bT("full-screen-anchor-center-top")).y((zu<?>)((zt)new zt().bT("esc-menu-container")).y((zu<?>)((zt)new zt().bT("esc-overlay-menu-header")).y(new Fl("esc-menu")))));
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

