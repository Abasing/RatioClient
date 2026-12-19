/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.yM;
import net.badlion.a.yp;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class yo
extends yM {
    public yo() {
        this.aI(false);
        this.aN(true);
        this.aM(true);
        this.c(new zu[]{((zt)new zt().bT("unsupported-menu")).d(new zu[]{((Ab)new Ab().bT("unsupported-menu-container")).d(new zu[]{new Ah(LC.b("Important Notice!", new Object[0])).bT("unsupported-menu-title"), new Ah(LC.b("This version of the launcher is no longer supported.", new Object[0])).bT("unsupported-menu-text"), new Ah(LC.b("Please download the launcher again from our website and install the client again.", new Object[0])).bT("unsupported-menu-text"), new Ah(LC.b("This process will not reset your settings and is required to continue playing!", new Object[0])).bT("unsupported-menu-text"), ((AO)new AO(LC.b("Download Launcher", new Object[0])).bT("unsupported-menu-button")).f(new yp(this))})})});
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

