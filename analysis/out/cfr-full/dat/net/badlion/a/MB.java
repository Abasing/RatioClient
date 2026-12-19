/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.AY;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.CX;
import net.badlion.a.Dz;
import net.badlion.a.Fd;
import net.badlion.a.Iw;
import net.badlion.a.LC;
import net.badlion.a.aCL;
import net.badlion.a.aCN;
import net.badlion.a.aCU;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.type.cosmetics.response.f;

public class mb
extends yM {
    private final Ah<?> EI;
    private final Ah<?> EJ;
    private final Ab<?> EK;
    private static final String EL = "https://support.badlion.net/hc/en-us/articles/4404197112978-Insider-Nametag-Border";
    private final aCU oK;
    private final aCL borderStyle;

    public mb(aCU aCU2) {
        this.aM(true);
        this.oK = aCU2;
        this.borderStyle = new aCL(aCU2.brz());
        zu[] zuArray = new zu[3];
        zuArray[0] = new Aa(LC.b("Nametag Border", new Object[0]), new zu[]{new AC("hd-skin-menu-help", gP.vD).f(() -> db.minecraft.dI(EL))}).BU();
        zu[] zuArray2 = new zu[6];
        zuArray2[0] = ((zt)new zt().bT("nametag-border-menu-preview-container")).d(new zu[]{((Fd)((Fd)new Fd(this.borderStyle).bT("nametag-border-menu-preview-element")).aH(1)).y((zu<?>)new Ah(Launch.BADLION_USERNAME).bT("nametag-border-menu-preview-username"))});
        zu[] zuArray3 = new zu[4];
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = new Ah(LC.b("Color Mode", new Object[0])).bT("nametag-border-menu-option-label");
        zuArray4[1] = new Dz<aCL.a>(this.borderStyle.bqO(), aCL.a.values(), this.borderStyle::a, aCL.a::getName).bT("nametag-border-menu-option-dropdown");
        zuArray3[0] = ((zt)new zt().bT("nametag-border-menu-option-row")).d(zuArray4);
        zu[] zuArray5 = new zu[3];
        zuArray5[0] = new Ah(LC.b("Animation Speed", new Object[0])).bT("nametag-border-menu-option-label");
        this.EI = (Ah)new Ah(String.valueOf(this.borderStyle.bqM())).bT("nametag-border-menu-option-slider-value");
        zuArray5[1] = this.EI;
        zuArray5[2] = ((Iw)((Iw)((Iw)new Iw((iq2, f2) -> {
            if (iq2.Gr()) {
                return;
            }
            this.borderStyle.hJ((int)f2);
            this.EI.ca(String.valueOf((int)f2));
        }).bT("nametag-border-menu-option-slider")).D(1.0f, 50.0f)).aM(1.0f)).aN(this.borderStyle.bqM());
        zuArray3[1] = ((zt)new zt().bT("nametag-border-menu-option-row")).d(zuArray5);
        zu[] zuArray6 = new zu[2];
        zuArray6[0] = new Ah(LC.b("Direction", new Object[0])).bT("nametag-border-menu-option-label");
        zuArray6[1] = new Dz<aCL.b>(this.borderStyle.bqR(), aCL.b.values(), this.borderStyle::a, aCL.b::getName).bT("nametag-border-menu-option-dropdown");
        zuArray3[2] = ((zt)new zt().bT("nametag-border-menu-option-row")).d(zuArray6);
        zu[] zuArray7 = new zu[3];
        zuArray7[0] = new Ah(LC.b("Segment Size", new Object[0])).bT("nametag-border-menu-option-label");
        this.EJ = (Ah)new Ah(String.valueOf(Math.round((float)this.borderStyle.bqN() / 100.0f * 32.0f))).bT("nametag-border-menu-option-slider-value");
        zuArray7[1] = this.EJ;
        zuArray7[2] = this.rj();
        zuArray3[3] = ((zt)new zt().bT("nametag-border-menu-option-row")).d(zuArray7);
        zuArray2[1] = ((zt)new zt().bT("nametag-border-menu-options-container")).d(zuArray3);
        zuArray2[2] = new CX().bT("nametag-border-menu-divider");
        zuArray2[3] = ((zt)new zt().bT("nametag-border-menu-colors-title-container")).d(new zu[]{new Ah(LC.b("Nametag Border Colors", new Object[0])).bT("nametag-border-menu-colors-title")});
        this.EK = (Ab)new Ab().bT("nametag-border-menu-colors-container");
        zuArray2[4] = this.EK;
        zuArray2[5] = ((zt)new zt().bT("nametag-border-menu-colors-add-container")).d(new zu[]{new AO("nametag-border-menu-colors-add", LC.b("Add Color", new Object[0])).f(() -> {
            this.borderStyle.bqQ().add(new aCN());
            this.rl();
        })});
        zuArray[1] = ((zt)new zt().bT("nametag-border-menu-main-container")).d(zuArray2);
        zuArray[2] = ((Ab)new Ab().bT("nametag-border-menu-footer-container")).d(new zu[]{new AO("nametag-border-menu-footer-button", LC.b("Cancel", new Object[0])).f(() -> this.close(true)), ((AO)new AO("nametag-border-menu-footer-button", LC.b("Save", new Object[0])).bT("nametag-border-menu-save-button")).f(() -> {
            if (!this.oK.a(this.borderStyle)) {
                db.getInstance().fJ().a(new aHI().lM(LC.b("Updating Border", new Object[0])).lN(LC.b("Something went wrong trying to save your border!", new Object[0])).a(aHH.a.ERROR).byS());
                return;
            }
            db.getInstance().eY().c(this.oK, (f f2) -> {
                if (f2.isSuccess()) {
                    db.getInstance().fJ().a(new aHI().lM(LC.b("Updating Border", new Object[0])).lN(LC.b("Successfully updated your nametag border", new Object[0])).a(aHH.a.SUCCESS).byS());
                } else {
                    db.getInstance().fJ().a(new aHI().lM(LC.b("Updating Border", new Object[0])).lN(LC.b("Failed to update your nametag border", new Object[0])).a(aHH.a.ERROR).byS());
                }
            });
            this.close(true);
        })});
        Ab ab2 = (Ab)((Ab)new Ab().bT("nametag-border-menu-container")).d(zuArray);
        this.rk();
        this.p(ab2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.aL(true);
    }

    private Iw rj() {
        return (Iw)((Iw)((Iw)((Iw)new Iw((iq2, f2) -> {
            this.EJ.ca(String.valueOf((int)f2));
            if (iq2.Gr()) {
                return;
            }
            this.borderStyle.hI(Math.round(f2 / 32.0f * 100.0f));
        }).bT("nametag-border-menu-option-slider")).D(1.0f, 32.0f)).aM(1.0f)).aN(Math.round((float)this.borderStyle.bqN() / 100.0f * 32.0f));
    }

    private void rk() {
        List<aCN> list = this.borderStyle.bqQ();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            aCN aCN2 = list.get(i2);
            int n2 = i2;
            this.EK.y((zu<?>)((zt)new zt().bT("nametag-border-menu-color-row")).d(new zu[]{new Ah(LC.b("Color", new Object[0])).bT("nametag-border-menu-color-label"), new AY(aCN2).bT("nametag-border-menu-color-picker"), list.size() > 1 ? ((AC)((AC)new AC(gP.vk).bT("nametag-border-menu-delete-btn")).f(() -> {
                qk qk2 = new qk(LC.b("Delete Color", new Object[0]), LC.b("Are you sure you want to delete this color?", new Object[0]), LC.b("Delete", new Object[0]), LC.b("Cancel", new Object[0]), qk.a.DELETE, bl2 -> {
                    if (bl2.booleanValue()) {
                        this.borderStyle.bqQ().remove(n2);
                        this.rl();
                    }
                });
                db.getInstance().fI().a((yM)qk2, true);
            })).b(Ae.a.BOTH) : null}));
        }
    }

    private void rl() {
        for (zu<?> zu2 : this.EK.getChildren()) {
            zu2.rE();
        }
        this.EK.getChildren().clear();
        this.rk();
        for (zu<?> zu2 : this.EK.getChildren()) {
            zu2.k(this);
        }
        this.EK.Bl();
    }
}

