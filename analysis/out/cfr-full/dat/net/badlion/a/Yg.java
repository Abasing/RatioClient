/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Au;
import net.badlion.a.JV;
import net.badlion.a.Jm;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.aHH;
import net.badlion.a.aza;
import net.badlion.a.azb;
import net.badlion.a.azl;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.yH;
import net.badlion.a.yM;
import net.badlion.a.yv;
import net.badlion.a.yx;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class yG
extends yv {
    private static final Logger LOGGER = LogManager.getLogger(yG.class);
    private azl TC = null;

    public yG(azb azb2) {
        if (!azb2.bnE().isPresent()) {
            LOGGER.warn("No peer data for user {}", (Object)azb2.bnD());
            return;
        }
        int n2 = 355;
        int n3 = 355;
        Ab ab2 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(zw.b.COLUMN, zw.c.FLEX_START))).s(355.0f, 355.0f)).nx()).d(new zu[]{((zt)((zt)((zt)new zt().a(new JV(zw.b.COLUMN, zw.c.FLEX_START))).s(355.0f, 0.0f)).Q(12.0f)).d(new zu[]{((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_END))).s(355.0f, 0.0f)).v(8.0f, 8.0f)).y((zu)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()), ((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.CENTER))).s(355.0f, 0.0f)).y((zu)((Ah)((Ah)new Ah(LC.b("Ban {0} from your room", azb2.bnE().get().getUsername())).bT("voice-text-content-style")).R(16.0f)).P(16.0f))}), ((zt)((zt)((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.COLUMN, zw.c.FLEX_START))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).Q(16.0f)).y((zu)((Ah)((Ah)new Ah(LC.b("Choose a reason:", new Object[0])).a(new Jm(yx.Tp, MT.ROBOTO_REGULAR, 12))).Q(8.0f)).oA())).l(this.zn()), ((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.CENTER))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).d((zu)((AO)((AO)((AO)((AO)((AO)new AO(LC.b("Submit", new Object[0])).bT("voice-rounded-element-style")).f(() -> {
            if (this.TC == null) {
                aza.bnA().a(aHH.a.ERROR, LC.b("Please select a ban reason", new Object[0]));
                return;
            }
            aza.bny().a(azb2, this.TC);
            this.close();
            db.getInstance().fI().a((yM)new yH(LC.b("{0} has been banned{1}from your room", azb2.bnE().get().getUsername(), "\n")), true);
        })).p(149.0f, 33.0f)).b(yx.Tm)).a(yx.Tl)).nx())});
        this.p(ab2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private List<zt> zn() {
        ArrayList<zt> arrayList = new ArrayList<zt>();
        ArrayList<Au> arrayList2 = new ArrayList<Au>();
        for (azl azl2 : azl.values()) {
            Au au2 = new Au();
            ((Au)((Au)((Au)au2.p(22.0f, 22.0f)).a(yx.Tr)).P(8.0f)).f(mutableBoolean -> {
                this.TC = mutableBoolean.isTrue() ? azl2 : null;
                for (Au au3 : arrayList2) {
                    if (au2 == au3) continue;
                    au3.L(new MutableBoolean(false));
                }
            });
            arrayList2.add(au2);
            arrayList.add((zt)((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_START))).s(0.0f, 0.0f)).O(8.0f)).Q(8.0f)).d(new zu[]{au2, new Ah(azl2.getLocalizedName()).bT("voice-text-content-style")}));
        }
        return arrayList;
    }
}

