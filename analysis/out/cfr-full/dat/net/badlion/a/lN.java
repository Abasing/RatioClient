/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class lN
extends yM {
    public lN() {
        Object t2 = ((zt)new zt().bT("lite-editing-popup")).d(new zu[]{((zt)new zt().bT("lite-editing-tutorial-anchor")).d(new zu[]{((Ab)new Ab().bT("lite-editing-tutorial")).d(new zu[]{new Ah(LC.b("Gui Editing Explained", new Object[0])).bT("lite-editing-tutorial-title"), new Ah(LC.b("Mouse 1 - Hold | drag mod(s) or select multiple mods", new Object[0])).bT("lite-editing-tutorial-info"), new Ah(LC.b("Mouse 1 - Click | select mod", new Object[0])).bT("lite-editing-tutorial-info"), new Ah(LC.b("CTRL + Mouse 1 - Click | select multiple mods", new Object[0])).bT("lite-editing-tutorial-info"), new Ah(LC.b("Arrow keys to move selected mod(s) with precision", new Object[0])).bT("lite-editing-tutorial-info"), new Ah(LC.b("Select multiple mods to lock them together", new Object[0])).bT("lite-editing-tutorial-info"), new Ah(LC.b("Click anywhere to close", new Object[0])).bT("lite-editing-tutorial-info-bottom")})})});
        this.zy().be(true).bf(true);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        boolean bl2 = super.p(n2, n3, n4);
        if (!bl2) {
            this.close();
        }
        return bl2;
    }
}

