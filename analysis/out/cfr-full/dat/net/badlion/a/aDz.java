/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.aBN;
import net.badlion.a.aaN;
import net.badlion.a.acB;
import net.badlion.a.acH;
import net.badlion.a.adA;
import net.badlion.a.adB;
import net.badlion.a.adC;
import net.badlion.a.adD;
import net.badlion.a.adE;
import net.badlion.a.adF;
import net.badlion.a.adG;
import net.badlion.a.adL;
import net.badlion.a.ady;

@aBN
public abstract class adz {
    static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat("dd/MM/yyyy");
    private static final DecimalFormat FORMAT = (DecimalFormat)NumberFormat.getInstance(Locale.US);
    protected final transient acH settings;
    protected int tipsSent = 0;
    protected int tipsReceived = 0;
    protected int xpSent = 0;
    protected int xpReceived = 0;
    Map<String, ady> gameStatistics = new ConcurrentHashMap<String, ady>();

    public adz() {
        this.settings = aaN.aTJ;
    }

    public String atW() {
        return FORMAT.format(this.atX());
    }

    public int atX() {
        return this.tipsSent + this.tipsReceived;
    }

    public String atY() {
        return FORMAT.format(this.atZ());
    }

    public int atZ() {
        return this.tipsSent;
    }

    public void em(int n2) {
        this.tipsSent += n2;
    }

    public void en(int n2) {
        this.eq(n2);
        this.em(n2 / this.settings.atl());
    }

    public String aua() {
        return FORMAT.format(this.aub());
    }

    public int aub() {
        return this.tipsReceived;
    }

    public void eo(int n2) {
        this.tipsReceived += n2;
    }

    public void ep(int n2) {
        this.er(n2);
        this.eo(n2 / this.settings.atm());
    }

    public String auc() {
        return FORMAT.format(this.aud());
    }

    public int aud() {
        return this.xpSent + this.xpReceived;
    }

    public String aue() {
        return FORMAT.format(this.auf());
    }

    public int auf() {
        return this.xpSent;
    }

    public void eq(int n2) {
        this.xpSent += n2;
    }

    public String aug() {
        return FORMAT.format(this.auh());
    }

    public int auh() {
        return this.xpReceived;
    }

    public void er(int n2) {
        this.xpReceived += n2;
    }

    public Map<String, ady> aui() {
        return this.gameStatistics;
    }

    public void v(String string, int n2) {
        this.e(string, n2, 0);
    }

    public void w(String string, int n2) {
        this.e(string, 0, n2);
    }

    public void e(String string, int n2, int n3) {
        this.a(string, new ady(n2, n3));
    }

    protected void a(String string, ady ady2) {
        ady2 = new ady(ady2);
        for (acH.b object : this.settings.ato()) {
            if (!string.equals(object.getName())) continue;
            for (String string2 : object.atu()) {
                this.a(string2, ady2);
            }
            return;
        }
        for (acH.a a2 : this.settings.atp()) {
            for (String string3 : a2.ats()) {
                if (!string.equals(string3)) continue;
                for (String string4 : a2.att()) {
                    this.a(string4, ady2);
                }
                return;
            }
        }
        this.a(this.gameStatistics, string, ady2, new adA(this));
    }

    private <K, V> void a(Map<K, V> map, K k2, V v2, adL<? super V, ? super V, ? extends V> adL2) {
        V v3;
        Objects.requireNonNull(adL2);
        Objects.requireNonNull(v2);
        V v4 = map.get(k2);
        V v5 = v3 = v4 == null ? v2 : adL2.apply(v4, v2);
        if (v3 == null) {
            map.remove(k2);
        } else {
            map.put(k2, v3);
        }
    }

    public adz a(adz adz2) {
        this.tipsSent += adz2.tipsSent;
        this.tipsReceived += adz2.tipsReceived;
        this.xpSent += adz2.xpSent;
        this.xpReceived += adz2.xpReceived;
        for (Map.Entry<String, ady> entry : adz2.gameStatistics.entrySet()) {
            this.a(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public void print() {
        acB acB2 = aaN.aTz;
        acB2.asZ();
        ArrayList<Map.Entry<String, ady>> arrayList = new ArrayList<Map.Entry<String, ady>>(this.gameStatistics.entrySet());
        Collections.sort(arrayList, new adB(this));
        for (Map.Entry entry : arrayList) {
            String string = (String)entry.getKey();
            ady ady2 = (ady)entry.getValue();
            acB2.fv("command.stats").a("coins", new adC(this, string, ady2));
        }
        acB2.fv("command.stats").a("tips", new adE(this)).a("xp", new adD(this));
        if (this instanceof adF) {
            acB2.m("command.stats.date", ((adF)this).auj());
        } else if (this instanceof adG) {
            adG adG2 = (adG)this;
            acB2.m("command.stats.dateRange", adG2.aun(), adG2.auo());
        }
        acB2.asZ();
    }
}

