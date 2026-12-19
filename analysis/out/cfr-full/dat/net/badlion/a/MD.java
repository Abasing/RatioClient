/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.Ay;
import net.badlion.a.EZ;
import net.badlion.a.Fc;
import net.badlion.a.JM;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.Kg;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.XR;
import net.badlion.a.aCN;
import net.badlion.a.dI;
import net.badlion.a.db;
import net.badlion.a.ek;
import net.badlion.a.gP;
import net.badlion.a.gm;
import net.badlion.a.yM;
import net.badlion.a.yX;
import net.badlion.a.yZ;
import net.badlion.a.zA;
import net.badlion.a.zD;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.emotes.emotes.a;

public class md
extends yM {
    private final Fc EQ;
    private final List<Ay<?>> ER = new ArrayList();
    private Ay<?> ES;
    private boolean cx = false;

    public md(yM yM2, List<Integer> list) {
        this.aO(false);
        this.g(yM2.getClass());
        this.aV(true);
        boolean bl2 = db.getInstance().getWrapper().getPermissions().contains("insider");
        gm gm2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().iR();
        String string = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getDisplayName(2, 2, Locale.ENGLISH);
        String string2 = (Object)((Object)WY.GOLD) + db.minecraft.lT().getUsername() + (Object)((Object)WY.RESET);
        String string3 = bl2 ? LC.b("Hey {0}! You have unlocked a new set of emotes!", string2) : LC.b("Hey {0}! for {1} you can earn a set of 5 emotes every month!", string2, "$3.99");
        String string4 = bl2 ? LC.b("Use them in-game via the emote menu (press {0} in-game to open)", (Object)((Object)WY.GOLD) + gm2.getName() + (Object)((Object)WY.RESET)) : LC.b("Purchase our Premium rank to earn these rewards and much more!", new Object[0]);
        String string5 = bl2 ? LC.b("CLAIM ALL", new Object[0]) : LC.b("BUY NOW", new Object[0]);
        Emote emote = db.getInstance().fk().Z(list.get(0));
        this.EQ = new Fc(emote);
        this.ER.addAll(this.i(list));
        aCN aCN2 = new aCN(-16777216);
        aCN aCN3 = new aCN(0);
        At.a a2 = () -> {
            if (bl2) {
                this.close(true);
            } else {
                try {
                    db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "monthly-emote-upsell"));
                }
                catch (URISyntaxException uRISyntaxException) {
                    db.minecraft.dI("https://store.badlion.net/category/premium");
                }
            }
        };
        Object t2 = ((Ab)((Ab)new Ab().a(aCN2)).bT("full-screen-menu-container")).d(new zu[]{((Ab)new Ab().a(JM.anm).bT("insider-full-screen-menu-container")).d(new zu[]{((Ab)new Ab().bT("insider-emote-menu-main-container")).d(new zu[]{((zA)new EZ(gP.zJ, aCN2, aCN3, aCN2, aCN3).bT("insider-emote-menu-main-container-text-content")).d(new zu[]{((Ab)new Ab().bT("insider-emote-menu-main-container-text-content-icon")).d(new zu[]{new Ah(string).bT("insider-emote-menu-title-container-month"), new zD(gP.zK.nz()).bT("insider-emote-menu-title-container-subtitle-prem"), ((zt)new zt().bT("insider-emote-menu-text-container")).d(new zu[]{((Ah)new Ah(string3).N(true)).bT("insider-emote-menu-text-content")}), ((zt)new zt().bT("insider-emote-menu-text-container")).d(new zu[]{((Ah)new Ah(string4).N(true)).bT("insider-emote-menu-text-content")}), ((zt)new zt().bT("insider-emote-menu-text-container")).d(new zu[]{((AO)((AO)new AO(string5).a(new Jc().a(Jd.INFINITE))).bT("insider-emote-menu-text-button")).f(a2)})})}), (zu)this.EQ.o(0.33f, 1.0f), ((Ab)new Ab().bT("insider-emote-menu-bottom-container")).d(new zu[]{((zt)new zt().bT("insider-emote-menu-exit-btn-container")).d(new zu[]{((AC)new AC("premium-menu-pause-play", gP.xh).f(() -> {
            this.cx = !this.cx;
            JM.anm.cT(this.cx);
        })).i(() -> !this.cx ? gP.xh : gP.xg), new AB("premium-menu-search").f(() -> this.close(true))}), bl2 ? ((zt)new zt().c("insider-emote-menu-thank-you-container", "thank-you-padding-emote")).d(new zu[]{((Ah)new Ah(LC.b("THANK YOU!", new Object[0])).c(new yZ(1000L, 300L))).bT("insider-emote-menu-thank-you-text")}) : null})}), ((Ab)new Ab().bT("insider-emote-menu-stripes")).d((zu)((Ab)((Ab)new Ab().L(1.0f)).K(0.15f)).a(new aCN(-14826497)), (zu)((Ab)((Ab)new Ab().L(1.0f)).K(0.26f)).a(aCN.afV), (zu)((Ab)((Ab)new Ab().L(1.0f)).K(0.59f)).a(new aCN(-741078))), ((Ab)((Ab)new Ab().K(1.0f)).b(new Kg())).a(JM.ann).d(new zu[]{((Ab)((Ab)new Ab().a(new aCN(0x66000000))).bT("insider-emote-menu-emote-selection-container")).l(this.ER)})})});
        this.a(new yX(zc.CENTER, 400L));
        this.p((zu<?>)t2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    protected void open() {
        super.open();
        for (Ay<?> ay2 : this.ER) {
            ay2.AY();
        }
    }

    private void a(Emote emote, Ay<?> ay2) {
        this.EQ.e(emote);
        if (this.ES != null) {
            this.ES.bU("insider-emote-menu-emote-selected");
        }
        this.ES = ay2;
        if (this.ES != null) {
            this.ES.bT("insider-emote-menu-emote-selected");
        }
    }

    private List<Ay<?>> i(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        ek ek2 = db.getInstance().fk();
        dI dI2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        long l2 = 250L;
        long l3 = 500L;
        Emote emote = ek2.Z(list.get(0));
        for (int n2 : list) {
            Emote emote2 = ek2.Z(n2);
            if (emote2 == null) continue;
            a a2 = dI2.U(emote2.getKey());
            Ay ay2 = (Ay)((Ay)((Ay)((zu)new Ay().bE(true)).c(new yZ(l2, l3))).bT("insider-emote-menu-icon-btn-container")).d(new zu[]{new Ae(a2.kr()).bT("insider-emote-menu-icon-btn-icon"), new Ah(emote2.getTitle()).bT("insider-emote-menu-icon-btn-text")});
            ay2.f(() -> this.a(emote2, ay2));
            arrayList.add(ay2);
        }
        this.ES = arrayList.isEmpty() ? null : (Ay)arrayList.get(0);
        this.a(emote, this.ES);
        return arrayList;
    }

    @Override
    public void close(boolean bl2) {
        JM.anm.cT(false);
        super.close(bl2);
    }
}

