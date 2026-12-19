/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.EN;
import net.badlion.a.Gb;
import net.badlion.a.LC;
import net.badlion.a.UZ;
import net.badlion.a.WY;
import net.badlion.a.Wq;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.aoH;
import net.badlion.a.aqe;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.ab;

public class aqd
extends yM {
    private static final Pattern bNq = Pattern.compile("^(.{1,30}) (.{1,30})");
    private static final int bNr = 60;
    private final EN<?> BI;
    private final zu<?> bNs;
    private final Wq bNt;
    private final boolean bNu;

    public aqd(Wq wq2, boolean bl2) {
        this.bNt = wq2;
        this.bNu = bl2;
        this.bQ("skyblock-ahbz-customsearch");
        zu[] zuArray = new zu[5];
        zuArray[0] = new Ah(LC.b("Enter Query:", new Object[0])).bT("ahbz-customsearch-title");
        zu[] zuArray2 = new zu[2];
        this.BI = (EN)new EN(string -> this.aWa(), this::aK).bT("ahbz-customsearch-search-field");
        zuArray2[0] = this.BI;
        zuArray2[1] = ((AC)new AC("ahbz-customsearch-search", gP.vr).f(() -> this.aK(this.BI.Eg().DU()))).b(Ae.a.BOTH);
        zuArray[1] = ((zt)new zt().bT("ahbz-customsearch-searchbar")).d(zuArray2);
        this.bNs = new Ab().bT("ahbz-customsearch-autocompletions");
        zuArray[2] = this.bNs;
        zuArray[3] = new Ah(LC.b("Past Searches:", new Object[0])).bT("ahbz-customsearch-title");
        zuArray[4] = ((Ab)new Ab().bT("ahbz-customsearch-pastsearches")).l(this.aVZ());
        Object t2 = ((Ab)new Ab().bT("ahbz-customsearch")).d(zuArray);
        this.BI.Eg().bf(60);
        this.BI.Eg().cb(true);
        this.c(new zu[]{t2});
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void Y(boolean bl2) {
        this.aK("");
    }

    private void aK(String string) {
        Iterable<String> iterable;
        Xl[] xlArray;
        aqe.bNv = true;
        if (!(string = string.trim()).isEmpty()) {
            xlArray = db.getInstance().getActiveModProfile().getSkyblockAddons();
            iterable = this.bNu ? xlArray.pastAhSearches : xlArray.pastBzSearches;
            iterable.remove(string);
            if (iterable.size() == 5) {
                iterable.removeLast();
            }
            iterable.offerFirst((String)string);
        }
        if (!string.isEmpty() && (iterable = (xlArray = db.minecraft.UT().afv()).afB()) != null && !((Xl)iterable).ajo().contains("Cookie Buff\nNot active")) {
            String string2 = this.bNu ? "/ahsearch " : "/bz ";
            db.minecraft.UP().dP(string2 + string);
            return;
        }
        xlArray = this.bNt.afH();
        int n2 = 30;
        if (string.length() > n2) {
            Matcher matcher = bNq.matcher(string);
            if (matcher.matches()) {
                xlArray[0] = ab.mp(matcher.group(1));
                xlArray[1] = ab.mp(matcher.group(2));
            } else {
                xlArray[0] = ab.mp(string.substring(0, n2 - 1));
            }
        } else {
            xlArray[0] = ab.mp(string);
        }
        this.bNt.a(xlArray);
        this.bNt.close();
        if (!(db.minecraft.UP().Zb() instanceof UZ)) {
            db.minecraft.UP().Zi();
        }
    }

    private List<zu<?>> aVZ() {
        ArrayList arrayList = new ArrayList();
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        Deque<String> deque = this.bNu ? ais2.pastAhSearches : ais2.pastBzSearches;
        for (String string : deque) {
            arrayList.add((zu<?>)new AO("ahbz-customsearch-pastsearches-button", string).f(() -> this.aK(string)));
        }
        return arrayList;
    }

    private void aWa() {
        if (this.BI == null) {
            return;
        }
        String string = this.BI.Eg().DU();
        for (zu<?> object : this.bNs.getChildren()) {
            object.rE();
        }
        this.bNs.Bi();
        if (!string.isEmpty()) {
            for (aoH aoH2 : ais.bhx.m(string, this.bNu)) {
                List<String> list = aoH2.BB().dB(false);
                String string2 = list.size() >= 2 ? list.get(1) : aoH2.getInternalName();
                String string3 = aoH2.ix(string2);
                this.bNs.y((zu<?>)new Gb(aoH2.BB(), string3).f(() -> this.aK(WY.getTextWithoutFormattingCodes(string3))));
            }
        }
        this.bNs.Bl();
    }
}

