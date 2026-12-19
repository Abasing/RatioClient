/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Ah;
import net.badlion.a.BW;
import net.badlion.a.Ic;
import net.badlion.a.Id;
import net.badlion.a.LC;
import net.badlion.a.aAn;
import net.badlion.a.xa;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class Ib
extends Ic {
    public Ib(BW bW2, aAn aAn2, xa xa2) {
        super(bW2, aAn2, xa2);
    }

    @Override
    protected void Gf() {
        ((Id)this.bT("lite-skin-element-skin-container")).M(236.0f);
        zu[] zuArray = new zu[3];
        zuArray[0] = ((zt)new zt().bT("lite-skin-element-title-container")).d(new zu[]{new zt().bT("lite-skin-element-favorite-icon"), new Ah(LC.b("Current Skin", new Object[0])).bT("lite-skin-element-title"), new zt().bT("lite-skin-element-favorite-icon")});
        zuArray[1] = ((zt)new zt().bT("skin-element-skin-preview-container")).d(this.BO);
        this.akm = (zt)((zt)new zt().bT("skin-element-bottom-row")).d(new zu[]{((AO)new AO(LC.b("Save", new Object[0])).f(this.akl)).bT("lite-skin-element-skin-btn")});
        zuArray[2] = this.akm;
        this.d(zuArray);
    }
}

