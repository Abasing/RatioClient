/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.a;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import net.badlion.a.AC;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.DZ;
import net.badlion.a.EN;
import net.badlion.a.JV;
import net.badlion.a.Jg;
import net.badlion.a.Ji;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.aza;
import net.badlion.a.azh;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.yM;
import net.badlion.a.yu;
import net.badlion.a.yx;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;
import org.apache.commons.lang3.StringUtils;

public class yD
extends yu {
    private String KH;

    public yD(yM yM2, String string2, Set<azh> set) {
        this.b(yM2);
        this.KH = string2;
        int n2 = 658;
        int n3 = 555;
        int n4 = 45;
        int n5 = 510;
        EN eN2 = (EN)((EN)((EN)((EN)new EN(LC.b("Search...", new Object[0]), string -> {
            this.KH = string;
            this.b(set);
        }, true).bT("voice-rounded-element-dark-style")).p(270.0f, 33.0f)).P(12.0f)).oc();
        eN2.Eg().a(this.KH, true, false).cb(this.KH != null);
        Ab ab2 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(zw.b.COLUMN, zw.c.FLEX_START))).s(658.0f, 555.0f)).nx()).d(new zu[]{((Ab)((Ab)new Ab().bT("voice-header-style")).p(658.0f, 45.0f)).y((zu<?>)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.SPACE_BETWEEN))).s(658.0f, 45.0f)).W(1.0f)).d(new zu[]{((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_START, zw.d.VISIBLE, zw.d.VISIBLE))).s(0.0f, 45.0f)).Z(4.0f)).d((zu)((Ah)((Ah)new Ah(LC.b("Manage Bans", new Object[0])).bT("voice-text-title-style")).R(12.0f)).O(10.0f)), ((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_END, zw.d.VISIBLE, zw.d.VISIBLE))).s(0.0f, 45.0f)).d(eN2, (zu)((AC)((AC)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-style")).f(() -> this.close(true))).R(4.0f)).P(8.0f)).O(8.0f)).nx())})), (zu)((zt)((zt)((zt)((zt)((zt)((zt)((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.COLUMN, zw.c.FLEX_START, zw.d.HIDDEN, zw.d.SCROLL))).v(4.0f, 4.0f)).h(658.0f, 510.0f, 658.0f, 510.0f)).l(set.stream().filter(azh2 -> this.KH.isEmpty() || StringUtils.containsIgnoreCase((CharSequence)azh2.getUsername(), (CharSequence)this.KH)).map(this::a).collect(Collectors.toList()))).a(yx.Tq)).D(0.0f)).B(4.0f)).E(4.0f)).ak(6)).L(true)).K(false)});
        this.aM(true);
        this.p(ab2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private zu<?> a(azh azh2) {
        AtomicReference atomicReference = new AtomicReference();
        Ay<?> ay2 = yx.a(LC.b("Unban", new Object[0]), 80, () -> {
            aza.bny().c(azh2);
            ((Ay)atomicReference.get()).bj(true);
        });
        atomicReference.set(ay2);
        zt zt2 = (zt)((zt)((zt)((zt)((zt)new zt().a(new Jg(5.0f))).a(new JV(zw.b.ROW, zw.c.SPACE_BETWEEN))).h(618.0f, 80.0f, 618.0f, 80.0f)).t(5.0f, 10.0f)).d(new zu[]{((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_START, zw.d.VISIBLE, zw.d.VISIBLE))).s(0.0f, 80.0f)).Z(4.0f)).d(new zu[]{(zu)((DZ)((DZ)((DZ)new DZ(azh2.getUuid(), aCN.csq).a(new Ji(4.0f))).a(new Jg(2.0f, yx.Tp))).oc()).p(54.0f, 54.0f), ((Ah)((Ah)new Ah(azh2.getUsername()).oc()).R(13.0f)).bT("voice-text-content-style")}), ((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_END))).s(0.0f, 80.0f)).d(new zu[]{((zt)((zt)((zt)new zt().N(40.0f)).M(90.0f)).oc()).d(ay2)})});
        zt2.nx();
        return zt2;
    }

    public void b(Set<azh> set) {
        db.getInstance().fI().o(yD.class);
        yD yD2 = new yD(this.zH(), this.KH, set);
        db.getInstance().fI().d(yD2);
    }
}

