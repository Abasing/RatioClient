/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.stream.Collectors;
import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.EY;
import net.badlion.a.EZ;
import net.badlion.a.JM;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.XR;
import net.badlion.a.aCN;
import net.badlion.a.aCU;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.jJ;
import net.badlion.a.qI;
import net.badlion.a.qJ;
import net.badlion.a.yM;
import net.badlion.a.zA;
import net.badlion.a.zD;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.main.Launch;
import org.jetbrains.annotations.NotNull;

public class mc
extends yM {
    private final boolean EM;
    private boolean cx = false;
    private final Ay<?> EN;
    private EY EO;
    private final List<aCU> EP;

    public mc(yM yM2, List<aCU> list) {
        this.aO(false);
        this.g(yM2.getClass());
        this.aV(true);
        this.aW(true);
        this.EP = list;
        this.EM = db.getInstance().getWrapper().getPermissions().contains("premiumplus");
        String string = this.EM ? LC.b("CLAIM", new Object[0]) : LC.b("BUY NOW", new Object[0]);
        this.EN = (Ay)new AO(string).bT("insider-emote-menu-text-button");
        if (this.EM) {
            this.EN.bj(true);
        }
        List list2 = list.stream().map(aCU2 -> (EY)new EY((aCU)aCU2).bT("premium-cloak-selection-element")).map(eY2 -> (EY)eY2.f(() -> this.a((EY)eY2))).collect(Collectors.toList());
        String string2 = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getDisplayName(2, 2, Locale.ENGLISH);
        String string3 = (Object)((Object)WY.GOLD) + Launch.BADLION_USERNAME + (Object)((Object)WY.RESET);
        String string4 = "$7.99";
        String string5 = this.EM ? LC.b("Hey {0}! Thanks for being awesome and continuing your Premium+ subscription. It means a lot to our team that you are enjoying the product.", string3) : LC.b("Hey {0}! This cloak is awarded to Premium+ members for subscribing during the month of {1}.", string3, string2);
        String string6 = this.EM ? LC.b("You can access this new cloak now directly in the cosmetics menu either on the main menu, or in game.", new Object[0]) + "\n" + LC.b("Have an awesome day!", new Object[0]) : LC.b("Purchase our Premium+ membership for as little as {0}, to unlock this cloak and much more!", string4);
        aCN aCN2 = new aCN(-16777216);
        aCN aCN3 = new aCN(0);
        Object t2 = ((Ab)((Ab)new Ab().a(aCN2)).bT("full-screen-menu-container")).d(new zu[]{((Ab)new Ab().a(JM.anm).bT("insider-full-screen-menu-container")).d(new zu[]{((zA)new EZ(gP.zL, aCN2, aCN3, aCN2, aCN3).bT("insider-emote-menu-main-container-text-content")).d(new zu[]{((Ab)new Ab().bT("insider-emote-menu-main-container-text-content-icon")).d(new zu[]{new Ah(string2).bT("insider-emote-menu-title-container-month"), new zD(gP.zM.nz()).bT("insider-emote-menu-title-container-subtitle"), ((zt)new zt().bT("insider-emote-menu-text-container")).d(new zu[]{((Ah)new Ah(string5).N(true)).bT("insider-emote-menu-text-content")}), ((zt)new zt().bT("insider-emote-menu-text-container")).d(new zu[]{((Ah)new Ah(string6).N(true)).bT("insider-emote-menu-text-content")}), ((zt)new zt().bT("insider-emote-menu-text-container")).d(new zu[]{((Ah)new Ah(LC.b("{0}This cosmetic will only be usable if you have an active Premium+ rank.", WY.GOLD.toString() + (Object)((Object)WY.BOLD))).N(true)).bT("insider-emote-menu-text-content")}), ((zt)new zt().bT("insider-emote-menu-text-container")).d(new zu[]{((Ay)this.EN.a(new Jc().a(Jd.INFINITE))).f(() -> {
            if (this.EM) {
                if (this.EO != null) {
                    this.b(this.EO);
                }
            } else {
                try {
                    db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "monthly-cloak-upsell"));
                }
                catch (URISyntaxException uRISyntaxException) {
                    db.minecraft.dI("https://store.badlion.net/category/premium");
                }
            }
        })})})}), ((zt)new zt().bT("premium-cloak-menu-right-side")).d(new zu[]{((Ab)new Ab().bT("premium-cloak-menu-top-buttons")).d(new zu[]{((zt)new zt().bT("insider-emote-menu-exit-btn-container")).d(new zu[]{((AC)new AC("premium-menu-pause-play", gP.xh).f(() -> {
            this.cx = !this.cx;
            JM.anm.cT(this.cx);
        })).i(() -> !this.cx ? gP.xh : gP.xg), new AB("premium-menu-search").f(() -> this.close(true))})}), ((zt)((zt)new zt().bT("insider-cloak-menu-player-preview-container")).d(new zu[]{!this.EM ? new Ah(LC.b("{0}PURCHASE{1} PREMIUM AND GET ONE OF THESE CLOAKS", new Object[]{WY.GOLD, WY.RESET})).bT("premium-cloak-menu-upsell-text") : null})).l(list2)})})});
        this.p((zu<?>)t2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private void a(@NotNull EY eY2) {
        if (this.EO != null) {
            this.EO.Es();
        }
        if (!eY2.equals(this.EO)) {
            eY2.Er();
            this.EO = eY2;
            this.EN.bj(false);
        } else {
            this.b(eY2);
        }
    }

    private void b(@NotNull EY eY2) {
        aCU aCU2 = eY2.Eq();
        if (this.EM) {
            db.getInstance().fI().a((yM)new qI(aCU2, aCU2.getName(), LC.b("Are you sure? You can only claim 1 of the 3 cloaks.", new Object[0]), LC.b("No, not sure", new Object[0]), LC.b("Yes, claim cloak", new Object[0]), () -> {
                this.EO.Es();
                this.EO = null;
                this.EN.bj(true);
            }, () -> {
                db.getInstance().fh().aw(aCU2);
                List list = this.EP.stream().filter(aCU3 -> !Objects.equals(aCU3, aCU2)).map(aCU2 -> aCU2.getName()).collect(Collectors.toList());
                if (list.size() >= 2) {
                    db.getInstance().fI().a((yM)new qJ(LC.b("Exclusive Offer", new Object[0]), LC.b("The other two cloaks ({0} & {1}) are available to you at a Big Discount!{2}Head on over to the store to check the prices.", list.get(0), list.get(1), "\n"), LC.b("No thanks", new Object[0]), LC.b("Yes, take me there", new Object[0]), () -> this.close(true), () -> {
                        this.close(false);
                        db.getInstance().fI().d(new jJ(this.zI()));
                    }), true);
                } else {
                    this.close(true);
                }
            }), true);
        }
    }

    @Override
    public void close(boolean bl2) {
        JM.anm.cT(false);
        super.close(bl2);
    }
}

