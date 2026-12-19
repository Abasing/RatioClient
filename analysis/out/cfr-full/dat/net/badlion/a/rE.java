/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Collections;
import net.badlion.a.AY;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.Aw;
import net.badlion.a.Dg;
import net.badlion.a.LC;
import net.badlion.a.Yl;
import net.badlion.a.aBV;
import net.badlion.a.dO;
import net.badlion.a.eh;
import net.badlion.a.gc;
import net.badlion.a.rD;
import net.badlion.a.rF;
import net.badlion.a.rG;
import net.badlion.a.rH;
import net.badlion.a.rI;
import net.badlion.a.rJ;
import net.badlion.a.rK;
import net.badlion.a.rL;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class rE
extends rD {
    @aBV
    public static final String Mt = LC.b("Profile Settings", new Object[0]);
    private final Yl Mu;

    public rE(Yl yl2) {
        this.Mu = yl2;
        this.bp(Mt);
    }

    @Override
    public Collection<zu<?>> vR() {
        eh eh2 = this.Mu.getTextModeSettings();
        dO dO2 = this.Mu.getGraphicModeSettings();
        return Collections.singleton(((zt)new zt().bT("profile-menu-settings-container")).d(new zu[]{((Ab)((Ab)new Ab().c("profile-menu-settings-sub-container", "profile-center-menu-sub-container")).bT("profile-menu-settings-sub-container-first")).d(new zu[]{((Ab)new Ab().bT("profile-menu-settings-sub-container-header")).d(new zu[]{new Ah(LC.b("Text Mode", new Object[0])).c("profile-menu-text", "profile-center-menu-label")}), ((zt)new zt().bT("profile-menu-settings-sub-container-main")).d(new zu[]{((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new Aw(eh2.jp(), new rF(this)).bT("lite-profile-menu-toggle"), new Ah(LC.b("Text Shadow", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new Aw(eh2.iG()).bT("lite-profile-menu-toggle"), new Ah(LC.b("Badlion Font", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new AY(eh2.jK(), true, true, false).bT("lite-profile-menu-color-picker"), new Ah(LC.b("Value", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new AY(eh2.jJ(), true, true, false).bT("lite-profile-menu-color-picker"), new Ah(LC.b("Prefix", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new Ar(new rG(this, eh2), eh2.jQ().isEnabled()).bT("lite-profile-menu-checkbox"), new AY(eh2.jQ(), true, true, false).bT("lite-profile-menu-color-picker"), new Ah(LC.b("Brackets", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new Ar(new rH(this, eh2), eh2.jj().isEnabled()).bT("lite-profile-menu-checkbox"), new AY(eh2.jj(), true, true, false).bT("lite-profile-menu-color-picker"), new Ah(LC.b("Prefix Brackets", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new Dg<gc>(eh2.jO().getValue(), gc.values(), new rI(this, eh2), new rJ(this)).bT("lite-profile-menu-dropdown"), new Ah(LC.b("Bracket Format", new Object[0])).bT("lite-profile-menu-text")})})}), ((Ab)new Ab().c("profile-menu-settings-sub-container", "profile-center-menu-sub-container")).d(new zu[]{((Ab)new Ab().bT("profile-menu-settings-sub-container-header")).d(new zu[]{new Ah(LC.b("Graphics", new Object[0])).c("profile-menu-text", "profile-center-menu-label")}), ((zt)new zt().bT("profile-menu-settings-sub-container-main")).d(new zu[]{((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new Aw(dO2.jp(), new rK(this)).bT("lite-profile-menu-toggle"), new Ah(LC.b("Text Shadow", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new Aw(dO2.iG()).bT("lite-profile-menu-toggle"), new Ah(LC.b("Badlion Font", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new AY(dO2.jg(), true, true, true).bT("lite-profile-menu-color-picker"), new Ah(LC.b("Background", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new AY(dO2.ji(), true, true, false).bT("lite-profile-menu-color-picker"), new Ah(LC.b("Text", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new Ar(new rL(this, dO2), dO2.jj().isEnabled()).bT("lite-profile-menu-checkbox"), new AY(dO2.jj(), true, true, false).bT("lite-profile-menu-color-picker"), new Ah(LC.b("Brackets", new Object[0])).bT("lite-profile-menu-text")}), ((zt)new zt().bT("lite-profile-menu-settings-line")).d(new zu[]{new Aw(dO2.jo()).bT("lite-profile-menu-toggle"), new Ah(LC.b("Rounded Corners", new Object[0])).bT("lite-profile-menu-text")})})})}));
    }
}

