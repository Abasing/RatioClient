/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.AJ;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.HA;
import net.badlion.a.HC;
import net.badlion.a.HD;
import net.badlion.a.HI;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.WK;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.uT;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableInt;

public class HB
extends HA {
    private final WK ajv;

    public HB(uT uT2, WK wK2, int n2, MutableInt mutableInt) {
        this("", uT2, wK2, n2, mutableInt);
    }

    public HB(String string, uT uT2, WK wK2, int n2, MutableInt mutableInt) {
        super(uT2);
        this.ajv = wK2;
        zu[] zuArray = new zu[3];
        zuArray[0] = ((HI)new HI(new HD(this), n2, mutableInt, wK2).by(true)).bT("resource-pack-menu-column-resource-pack-image");
        zuArray[1] = ((zt)new zt().bT("resource-pack-menu-column-resource-pack-info")).d(new zu[]{((Ah)new Ah(this.ajv.aix()).bT("resource-pack-menu-column-resource-pack-title")).bT(string), ((Ah)new Ah(this.ajv.aiz()).bT("resource-pack-menu-column-resource-pack-description")).bT(string)});
        zt zt2 = (zt)((zt)new zt().bT("resource-pack-menu-column-resource-pack-right-container")).d(new zu[]{new AJ(gP.vy, gP.vx, db.getInstance().fu().M(this.ajv.aix()), (At.a)new HC(this, uT2)).bT("resource-pack-menu-column-resource-pack-favorite")});
        zuArray[2] = zt2;
        ((HA)this.bT("resource-pack-menu-column-resource-pack-container")).d(zuArray);
        if (this.ajv.aiy() != 1) {
            this.bT("resource-pack-menu-column-resource-pack-container-incompatible");
            zt2.d(new zu[]{((Ae)new Ae(gP.vl).bT("resource-pack-menu-column-resource-pack-warning")).y((zu<?>)new II(LC.b("This resource pack is not compatible with this version of Minecraft", new Object[0]), "resource-pack-menu-column-resource-pack-warning").a(IJ.a.DOWN))});
        }
    }

    public WK FT() {
        return this.ajv;
    }

    public boolean isFavorite() {
        String string = this.ajv.aix();
        return db.getInstance().fu().hf().contains(string);
    }

    static /* synthetic */ WK a(HB hB2) {
        return hB2.ajv;
    }
}

