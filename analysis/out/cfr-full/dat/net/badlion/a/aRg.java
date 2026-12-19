/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import net.badlion.a.KD;
import net.badlion.a.KE;
import net.badlion.a.KF;
import net.badlion.a.KG;
import net.badlion.a.KI;
import net.badlion.a.KJ;
import net.badlion.a.KK;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.XS;
import net.badlion.a.XW;
import net.badlion.a.YN;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiQ;
import net.badlion.a.ais;
import net.badlion.a.alo;
import net.badlion.a.aoH;
import net.badlion.a.aoS;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.d;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.fP;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.a.nY;
import net.badlion.clientcommon.mods.render.bV;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class arg
extends aiQ {
    @aBP
    @aiM
    private MutableBoolean showTracker = new MutableBoolean(false);
    @aBP
    @aiM
    private b priceType = b.BAZAAR_SELL_OFFER;
    @aBP
    @aiM
    private MutableBoolean showProfit = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean showProfitPerHour = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean showBlocksPerSecond = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean showFortune = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean showYaw = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean showTime = new MutableBoolean(true);
    private transient Vg bSf;
    private final transient Ky apf = new KD(new KG().b(new KI(new KG(true).bw(2.0f).b(new KG().b(new KJ().r(() -> LC.b("{0}Farming Tracker!", new Object[]{WY.BOLD})).c(WY.GOLD)).b(new KK(new KE(new KJ().r(() -> LC.b(" [RESET]", new Object[0])).c(WY.RED)).h(() -> LC.b("Click to reset the tracker!", new Object[0])).h(this::axI)).v(bV::bfG))).b(new KK(new KE(new KG().b(new KJ().r(() -> LC.translate("Profit:", new Object[0])).c(WY.GRAY)).b(new KJ(" ")).b(new KK(new KJ().r(() -> String.format("$%,.0f", this.bSh)).c(WY.YELLOW)).v(() -> this.bSk)).b(new KK(new KE(new KJ("NO PROFIT INFO [HOVER]").c(WY.RED)).h(() -> LC.b("This needs to load the info from chat sack update messages or inventory changes!{0}Enable in Skyblock Menu > Settings > Personal > Chat Feedback > Sack Notifications", "\n"))).v(() -> !this.bSk))).h(this::aYu)).v(() -> this.showProfit.isFalse())).b(new KK(new KG().b(new KJ().r(() -> LC.translate("$/h:", new Object[0])).c(WY.GRAY)).b(new KJ(" ")).b(new KK(new KJ().r(() -> this.bSo).c(WY.YELLOW)).v(() -> this.bSk)).b(new KK(new KE(new KJ("NO PROFIT INFO [HOVER]").c(WY.RED)).h(() -> LC.b("This needs to load the info from chat sack update messages or inventory changes!{0}Enable in Skyblock Menu > Settings > Personal > Chat Feedback > Sack Notifications", "\n"))).v(() -> !this.bSk))).v(() -> this.showProfitPerHour.isFalse())).b(new KK(new KG().b(new KJ().r(() -> LC.translate("Blocks/s:", new Object[0])).c(WY.GRAY)).b(new KJ(" ")).b(new KJ().r(() -> this.bSp).c(WY.YELLOW))).v(() -> this.showBlocksPerSecond.isFalse())).b(new KK(new KG(KG.a.CENTER).b(new KJ().r(() -> LC.translate("Fortune:", new Object[0])).c(WY.GRAY)).b(new KJ(" ")).b(new KK(new KG(KG.a.CENTER).b(new KJ().r(() -> String.format("%,d", this.bSm)).c(WY.YELLOW)).b(new KJ("\u2618").c(WY.YELLOW)).b(new KJ(" + ").c(WY.GRAY)).b(new KJ().r(() -> String.format("%,d", this.bSn)).c(WY.YELLOW)).b(new KF().i(() -> this.bSf).j(1.3)).b(new KJ("\u2618").c(WY.YELLOW)).b(new KJ(" = ").c(WY.GRAY)).b(new KJ().r(() -> String.format("%,d", this.bSm + this.bSn)).c(WY.YELLOW)).b(new KJ("\u2618").c(WY.YELLOW))).v(() -> !this.bSl)).b(new KK(new KE(new KJ("NO INFO [HOVER]").c(WY.RED)).h(() -> LC.b("This needs to load the info from the Stats tablist widget!{0}Enable in Skyblock Menu > Settings > Tablist Widgets > Widgets in Garden > Left-click Stats Widget", "\n"))).v(() -> this.bSl))).v(() -> this.showFortune.isFalse())).b(new KK(new KG().b(new KJ().r(() -> LC.translate("Yaw:", new Object[0])).c(WY.GRAY)).b(new KJ(" ")).b(new KJ().r(() -> String.format("%.3f", Float.valueOf(XG.cz(db.minecraft.UP().WG())))).c(WY.YELLOW))).v(() -> this.showYaw.isFalse())).b(new KK(new KG().b(new KJ().r(() -> LC.translate("Time Tracked:", new Object[0])).c(WY.GRAY)).b(new KJ(" ")).b(new KJ().r(this::aYw).c(WY.AQUA))).v(() -> this.showTime.isFalse()))).bx(2.0f)).bv(170.0f));
    private transient long bJW;
    private transient long bSg;
    private transient double bSh;
    private final transient Map<String, Integer> bSi = new HashMap<String, Integer>();
    private final transient Map<String, a> bSj = new HashMap<String, a>();
    private transient int bya;
    private transient boolean bSk;
    private transient boolean bSl;
    private transient int bSm;
    private transient int bSn;
    private transient String bSo = "$0";
    private transient String bSp = this.aYv();

    private String aYu() {
        StringBuilder stringBuilder = new StringBuilder();
        this.bSj.forEach((string, a2) -> {
            if (!a2.c(this.priceType)) {
                return;
            }
            if (stringBuilder.length() > 0) {
                stringBuilder.append("\n");
            }
            stringBuilder.append((Object)WY.GRAY);
            stringBuilder.append("- ");
            stringBuilder.append((Object)WY.WHITE);
            stringBuilder.append(((a)a2).itemName);
            stringBuilder.append((Object)WY.GRAY);
            stringBuilder.append(" x");
            stringBuilder.append(String.format("%,d", a2.count));
            stringBuilder.append(": ");
            stringBuilder.append((Object)WY.GOLD);
            stringBuilder.append(String.format("$%,.0f", a2.b(this.priceType)));
        });
        if (stringBuilder.length() > 0) {
            stringBuilder.append("\n");
            stringBuilder.append((Object)WY.GRAY);
            stringBuilder.append("(");
            stringBuilder.append(this.priceType.getName());
            stringBuilder.append(")");
        }
        return stringBuilder.toString();
    }

    private String aYv() {
        if (this.bya == 0) {
            return (Object)((Object)WY.RED) + "N/A";
        }
        double d2 = Math.min(20.0, (double)this.bya / this.a(TimeUnit.SECONDS));
        return String.format("%.2f", d2);
    }

    private String aYw() {
        if (this.bJW == 0L) {
            return (Object)((Object)WY.RED) + "N/A";
        }
        return asA.an(this.b(TimeUnit.MILLISECONDS));
    }

    private double a(TimeUnit timeUnit) {
        if (this.bJW == 0L) {
            return 0.0;
        }
        return (double)(System.currentTimeMillis() - this.bJW) / (double)timeUnit.toMillis(1L);
    }

    private long b(TimeUnit timeUnit) {
        if (this.bJW == 0L) {
            return 0L;
        }
        return timeUnit.convert(System.currentTimeMillis() - this.bJW, TimeUnit.MILLISECONDS);
    }

    public arg() {
        super("FarmingTracker", aiO.FARMING);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new alo((YN)new Zh(LC.b("Farming Tracker", new Object[0]), this.showTracker, mutableBoolean -> runnable.run()), this.aDV(), runnable).b(this.showTracker.isTrue(), new Ze<b>(LC.b("Price Type", new Object[0]), this.priceType, b.values(), b2 -> {
            this.priceType = b2;
        }, b::getName), new Zh(LC.b("Show Profit", new Object[0]), this.showProfit), new Zh(LC.b("Show Profit Per Hour", new Object[0]), this.showProfitPerHour), new Zh(LC.b("Show Blocks Per Second", new Object[0]), this.showBlocksPerSecond), new Zh(LC.b("Show Fortune", new Object[0]), this.showFortune), new Zh(LC.b("Show Yaw", new Object[0]), this.showYaw), new Zh(LC.b("Show Time", new Object[0]), this.showTime));
    }

    @aiG
    private void a(fC fC2) {
        this.e(this.apf);
    }

    @aiG(aDR=true)
    private void e(fT fT2) {
        if (this.bJW == 0L) {
            return;
        }
        this.aYx();
        if (System.currentTimeMillis() - this.bSg > TimeUnit.MINUTES.toMillis(3L)) {
            this.axI();
        } else if (!this.isEnabled()) {
            this.axI();
        }
    }

    private void aYx() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (Vg object2 : uP2.YF().getContents()) {
            String string2 = asA.ad(object2);
            if (string2 == null) continue;
            hashMap.merge(string2, object2.getStackSize(), Integer::sum);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (Objects.equals(this.bSi.get(entry.getKey()), entry.getValue())) continue;
            int n2 = this.bSi.computeIfAbsent((String)entry.getKey(), string -> 0);
            this.bSi.put((String)entry.getKey(), (Integer)entry.getValue());
            this.z((String)entry.getKey(), (Integer)entry.getValue() - n2);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Integer> entry : this.bSi.entrySet()) {
            if (hashMap.containsKey(entry.getKey())) continue;
            this.z(entry.getKey(), -entry.getValue().intValue());
            arrayList.add(entry.getKey());
        }
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            String string3 = (String)iterator.next();
            this.bSi.remove(string3);
        }
    }

    @aiK(aDT=20)
    private void aNk() {
        this.bSl = false;
        ais.bhA.iA("Stats").ifPresent(apl2 -> {
            apl2.iF("Farming Fortune").ifPresent(string -> {
                try {
                    this.bSm = Integer.parseInt(string.replaceAll("\\D", ""));
                    this.bSl = true;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            });
            apl2.entrySet().forEach(entry -> {
                if (!((String)entry.getKey()).endsWith(" Fortune") || ((String)entry.getKey()).equals("Farming Fortune")) {
                    return;
                }
                try {
                    this.bSn = Integer.parseInt(((String)entry.getValue()).replaceAll("\\D", ""));
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
                String string = ((String)entry.getKey()).replace(" Fortune", "");
                XS xS2 = XS.getTypeByName(string);
                if (xS2 != null) {
                    this.bSf = xS2.getCropItem();
                }
            });
        });
        double d2 = this.bSh / Math.max(this.a(TimeUnit.HOURS), Double.MIN_VALUE);
        this.bSo = String.format("$%,.0f", d2);
        this.bSp = this.aYv();
        this.bSk = this.a(TimeUnit.MINUTES) >= 1.0 && this.bSh == 0.0;
    }

    @aiG
    private void a(fP fP2) {
        this.z(fP2.lK(), fP2.lG());
    }

    private void z(String string, int n2) {
        aoH aoH2 = ais.bhx.aFK().get(string);
        if (aoH2 == null || this.bJW == 0L) {
            return;
        }
        this.bSj.merge(string, new a(aoH2.BB().getDisplayName(), string, n2), a::a);
        this.bSh = this.bSj.values().stream().mapToDouble(a2 -> a2.b(this.priceType)).sum();
    }

    private void axI() {
        this.bJW = 0L;
        this.bSg = 0L;
        this.bSh = 0.0;
        this.bSj.clear();
        this.bSk = false;
        this.bya = 0;
        this.bSo = "$0";
        this.bSp = this.aYv();
    }

    public void d(XW xW2) {
        XS xS2 = xW2.alK();
        if (xS2 == XS.CACTUS) {
            this.f(xW2);
        }
    }

    public void f(XW xW2) {
        long l2;
        if (!this.isEnabled()) {
            return;
        }
        XS xS2 = xW2.alK();
        if (xS2 == XS.NONE) {
            return;
        }
        ++this.bya;
        this.bSg = l2 = System.currentTimeMillis();
        if (this.bJW == 0L) {
            this.aYx();
            this.bJW = l2;
        }
    }

    @Override
    protected f aDX() {
        return new d(l.TOP_LEFT, 0.7f, 0.2f, 2.0f);
    }

    @Override
    public String aDP() {
        return LC.b("Farming Tracker", new Object[0]);
    }

    @Override
    public void disable() {
        this.showTracker.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.showTracker.getValue() != false && (asw.getCurrentLocation() == asw.THE_GARDEN && !asw.isGuesting() || db.getInstance().fD().isOpen());
    }

    private static enum b {
        BAZAAR_INSTA_SELL(LC.cW("Bazaar Insta-Sell")),
        BAZAAR_SELL_OFFER(LC.cW("Bazaar Sell Offer")),
        NPC_SELL(LC.cW("Npc Sell"));

        private final String name;

        private b(String string2) {
            this.name = string2;
        }

        public String getName() {
            return LC.translate(this.name, new Object[0]);
        }
    }

    private static class a {
        private final String itemName;
        private final String rA;
        public final int count;

        public a(String string, String string2, int n2) {
            this.itemName = string;
            this.rA = string2;
            this.count = n2;
        }

        public static a a(a a2, a a3) {
            return new a(a2.itemName, a2.rA, a2.count + a3.count);
        }

        public double b(b b2) {
            switch (b2) {
                case BAZAAR_INSTA_SELL: 
                case BAZAAR_SELL_OFFER: {
                    aoH aoH2 = ais.bhx.aFK().get(this.rA);
                    if (aoH2 == null) {
                        return 0.0;
                    }
                    return aoH2.c(b2 == b.BAZAAR_INSTA_SELL ? nY.BAZAAR_SELL : nY.BAZAAR_BUY) * (double)this.count;
                }
                case NPC_SELL: {
                    aoS aoS2 = ais.bhx.aGj().get(this.rA);
                    if (aoS2 == null) {
                        return 0.0;
                    }
                    return aoS2.aSj() * (float)this.count;
                }
            }
            return 0.0;
        }

        public boolean c(b b2) {
            return this.b(b2) != 0.0;
        }

        public String toString() {
            return String.valueOf(this.count);
        }
    }
}

