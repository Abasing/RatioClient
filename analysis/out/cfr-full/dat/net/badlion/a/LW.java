/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.AM;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.BW;
import net.badlion.a.Bx;
import net.badlion.a.EA;
import net.badlion.a.Es;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.XR;
import net.badlion.a.aCU;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.ma;
import net.badlion.a.yM;
import net.badlion.a.zD;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zz;

public abstract class lW
extends yM {
    private BW BO;
    private aCU EG;

    public Ab<?> rd() {
        boolean bl2 = db.getInstance().fh().bxS();
        boolean bl3 = this instanceof ma;
        gN gN2 = bl2 ? (bl3 ? gP.zP : gP.zQ) : (bl3 ? gP.zN : gP.zO);
        String string = bl3 ? "lite-" : "";
        At.a a2 = () -> {
            try {
                db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "prem-menu-ad-normal"));
            }
            catch (URISyntaxException uRISyntaxException) {
                db.minecraft.dI("https://store.badlion.net/category/premium");
            }
        };
        At.a a3 = () -> {
            try {
                db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "prem-menu-ad-premplus"));
            }
            catch (URISyntaxException uRISyntaxException) {
                db.minecraft.dI("https://store.badlion.net/category/premium");
            }
        };
        return (Ab)((Ab)new Ab().bT("preview-insider-menu-container-search")).d(new zu[]{((zD)((zD)new zD(gN2.nz()).aH(1)).bT("preview-insider-player-wrapper")).d(new zu[]{((Ab)new Ab().bT("insider-button-container")).d(new zu[]{new zt().bT(string + "preview-insider-anchor"), ((AO)new AO(LC.b("GET PREMIUM", new Object[0])).f(a2)).bT(string + "preview-insider-buy-btn")}), ((Ab)new Ab().bT("insider-button-container")).d(new zu[]{new zt().bT(string + "preview-insider-anchor"), ((AO)new AO(LC.b("GET PREMIUM+", new Object[0])).f(a3)).bT(string + "preview-insider-buy-btn")})})});
    }

    private List<zu<?>> re() {
        List<aCU> list = db.getInstance().eY().bsc().buK();
        ArrayList<aCU> arrayList = new ArrayList<aCU>();
        for (aCU object : list) {
            if (object.brv() == aNH.EMOTE || !object.brM()) continue;
            arrayList.add(object);
        }
        ArrayList arrayList2 = new ArrayList();
        for (aCU aCU2 : arrayList) {
            arrayList2.add(((AM)((AM)((zu)((AM)new AM().f(() -> {
                this.BO.o(Collections.singletonList(aCU2));
                this.EG = aCU2;
            })).j(() -> aCU2.equals(this.EG))).aH(2)).bT("preview-insider-cosmetic-preview-container")).d(new zu[]{((Ab)new Ab().bT("preview-insider-cosmetic-preview-header")).d(new zu[]{((Ae)new Ae(gP.zL).bT("preview-insider-cosmetic-preview-header-icon")).d(new zu[]{new II(LC.b("Included with Premium+", new Object[0]), new String[0]).a(IJ.a.MOUSE_BOTTOM)})}), new Bx(aCU2).bT("preview-insider-cosmetic-preview"), ((zz)((zz)new zz().bT("preview-insider-cosmetic-preview-text-container")).aH(1)).d(new zu[]{((Ah)new Ah(aCU2.getName()).bT("preview-insider-cosmetic-preview-text")).aH(2)})}));
        }
        return arrayList2;
    }

    protected Es<?> rf() {
        return new EA();
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Premium Preview").Qr());
    }
}

