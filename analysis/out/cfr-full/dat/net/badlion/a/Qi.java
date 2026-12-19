/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.Bx;
import net.badlion.a.Fk;
import net.badlion.a.aCU;
import net.badlion.a.db;
import net.badlion.a.yM;
import net.badlion.a.yX;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.jetbrains.annotations.NotNull;

public class qI
extends yM {
    public qI(aCU aCU2, String string, String string2, String string3, String string4, @NotNull Runnable runnable, @NotNull Runnable runnable2) {
        this.aM(true);
        this.aO(false);
        this.aW(true);
        this.p((zu<?>)((Ab)new Ab().bT("confirm-modal-container")).d(new zu[]{((Ab)new Ab().bT("confirm-modal-header")).d(new zu[]{new Ah(string).bT("confirm-modal-header-title"), new AB("confirm-modal").f(this.d(runnable))}), new Fk().bT("confirm-modal-stripe"), ((zt)new zt().bT("confirm-modal-middle")).d(new zu[]{new Bx(aCU2).bM(true).bT("confirm-modal-middle-cosmetic"), new Ah(string2).bT("confirm-modal-middle-description")}), ((zt)new zt().bT("confirm-modal-bottom")).d(new zu[]{((AO)new AO(string3).f(this.d(runnable))).bT("confirm-modal-button"), ((AO)new AO(string4).f(this.d(runnable2))).bT("confirm-modal-button confirm-modal-accept-button")})}));
        this.a(new yX(zc.CENTER, 200L));
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @NotNull
    private At.a d(@NotNull Runnable runnable) {
        return () -> {
            this.close(false);
            runnable.run();
        };
    }
}

