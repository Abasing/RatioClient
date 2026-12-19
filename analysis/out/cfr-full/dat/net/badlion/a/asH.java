/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wr;
import net.badlion.a.XG;
import net.badlion.a.aBN;
import net.badlion.a.aiC;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajX;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.ake;
import net.badlion.a.asi;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fO;
import net.badlion.a.fT;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.bZ;
import org.jetbrains.annotations.NotNull;

public class ash
extends aiP {
    private static final float[] bWe = new float[]{0.0f, 50.0f, 175.0f, 375.0f, 675.0f, 1175.0f, 1925.0f, 2925.0f, 4425.0f, 6425.0f, 9925.0f, 14925.0f, 22425.0f, 32425.0f, 47425.0f, 67425.0f, 97425.0f, 147425.0f, 222425.0f, 322425.0f, 522425.0f, 822425.0f, 1222425.0f, 1722425.0f, 2322425.0f, 3022425.0f, 3822425.0f, 4722425.0f, 5722425.0f, 6822425.0f, 8022425.0f, 9322425.0f, 1.0722425E7f, 1.2222425E7f, 1.3822425E7f, 1.5522425E7f, 1.7322424E7f, 1.9222424E7f, 2.1222424E7f, 2.3322424E7f, 2.5522424E7f, 2.7822424E7f, 3.0222424E7f, 3.2722424E7f, 3.5322424E7f, 3.8072424E7f, 4.0972424E7f, 4.4072424E7f, 4.7472424E7f, 5.1172424E7f, 5.5172424E7f, 5.9472424E7f, 6.4072424E7f, 6.8972424E7f, 7.4172424E7f, 7.9672424E7f, 8.5472424E7f, 9.1572424E7f, 9.7972424E7f, 1.04672424E8f, 1.11672424E8f};
    private static final Pattern bWf = Pattern.compile(" (?<skill>[\\w ]+) (?<level>\\d+): (?<percent>\\d+(?:.\\d+)?%|MAX)");
    private static final Pattern bWg = Pattern.compile(" (?<skill>[\\w ]+) (?<level>\\d+): (?<exp>[\\d,]+)/[\\d.,]+[kMBT]?");
    private static final Pattern bWh = Pattern.compile(".* (?<initialExp>(\u00a7e([0-9.,]+))\u00a76/\u00a7e([0-9.,]+)([kMBT])?)");
    private static final Pattern bWi = Pattern.compile(".* (?<initialExp>(\u00a76([0-9.,]+))) XP");
    private static final Pattern bWj = Pattern.compile("\\s*SKILL LEVEL UP (?<skill>\\w+) [^\u279c]+\u279c(?<level>.+)");
    private static final Pattern bWk = Pattern.compile("\\s*SKILL LEVEL UP (?<skill>\\w+) [I1]]");
    private b bWl = null;
    private double bWm = 0.0;
    private int bWn = 0;
    private long bWo = 0L;
    @aiG
    private final ajZ.a bWp = new ajZ.a().aHW().a(ake.CONTAINS, "SKILL LEVEL UP").a((aka aka2, Matcher matcher) -> {
        String string = WY.getTextWithoutFormattingCodes(aka2.bqz);
        Matcher matcher2 = bWj.matcher(string);
        Matcher matcher3 = bWk.matcher(string);
        if (matcher2.matches() || matcher3.matches()) {
            String string2 = matcher2.matches() ? matcher2.group("skill") : matcher3.group("skill");
            String string3 = matcher2.matches() ? matcher2.group("level") : "1";
            ajX ajX2 = ajX.getFromString(string2);
            if (ajX2 != null) {
                int n2;
                try {
                    n2 = Integer.parseInt(string3);
                }
                catch (NumberFormatException numberFormatException) {
                    n2 = bZ.mF(string3);
                }
                if (n2 != -1) {
                    ais.bhf.g(ajX2).a(ash.gM(n2), (double)ash.gM(n2 + 1) - 0.1, c.CHAT_LEVELUP);
                }
            }
        }
    });

    @aiG
    private void e(fT fT2) {
        Object object;
        Object object2;
        Vg vg2;
        Object object3;
        if (asw.getProfileName() == null) {
            return;
        }
        Wr wr2 = db.minecraft.US();
        if (wr2 != null && wr2.afN() && wr2.afP().ZQ().equals("Your Skills")) {
            object3 = wr2.afP().cJ(19);
            Vg vg3 = wr2.afP().cJ(20);
            Vg vg4 = wr2.afP().cJ(21);
            Vg vg5 = wr2.afP().cJ(22);
            Vg vg6 = wr2.afP().cJ(23);
            vg2 = wr2.afP().cJ(24);
            object2 = wr2.afP().cJ(25);
            object = wr2.afP().cJ(29);
            Vg vg7 = wr2.afP().cJ(30);
            Vg vg8 = wr2.afP().cJ(31);
            Vg vg9 = wr2.afP().cJ(32);
            this.g(ajX.TAMING).a(this.ab(vg8), c.SKILLS_GUI);
            this.g(ajX.FARMING).a(this.ab(vg3), c.SKILLS_GUI);
            this.g(ajX.MINING).a(this.ab(vg5), c.SKILLS_GUI);
            this.g(ajX.COMBAT).a(this.ab((Vg)object3), c.SKILLS_GUI);
            this.g(ajX.FORAGING).a(this.ab(vg6), c.SKILLS_GUI);
            this.g(ajX.FISHING).a(this.ab(vg4), c.SKILLS_GUI);
            this.g(ajX.ENCHANTING).a(this.ab(vg2), c.SKILLS_GUI);
            this.g(ajX.ALCHEMY).a(this.ab((Vg)object2), c.SKILLS_GUI);
            this.g(ajX.RUNECRAFTING).a(this.ab(vg7), c.SKILLS_GUI);
            this.g(ajX.CARPENTRY).a(this.ab((Vg)object), c.SKILLS_GUI);
            this.g(ajX.SOCIAL).a(this.ab(vg9), c.SKILLS_GUI);
        }
        ais.bhA.iA("Skills").ifPresent(apl2 -> {
            for (String string : apl2.aSK()) {
                double d2;
                double d3;
                int n2;
                ajX ajX2;
                String string2;
                String string3;
                String string4;
                Matcher matcher = bWf.matcher(string);
                if (matcher.matches()) {
                    string4 = matcher.group("skill");
                    string3 = matcher.group("level");
                    string2 = matcher.group("percent");
                    ajX2 = ajX.getFromString(string4);
                    if (ajX2 == null) continue;
                    try {
                        n2 = Integer.parseInt(string3);
                        if ("MAX".equals(string2)) {
                            d3 = ash.gM(n2);
                            this.g(ajX2).a(d3, Double.POSITIVE_INFINITY, c.TABLIST);
                        } else {
                            d3 = Double.parseDouble(string2.replace("%", "")) / 100.0;
                            d2 = ash.gM(n2);
                            double d4 = ash.gM(n2 + 1) - ash.gM(n2);
                            this.g(ajX2).a(d2 + d4 * (d3 - 5.0E-4), d2 + d4 * (d3 + 5.0E-4), c.TABLIST);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        // empty catch block
                    }
                }
                if (!(matcher = bWg.matcher(string)).matches()) continue;
                string4 = matcher.group("skill");
                string3 = matcher.group("level");
                string2 = matcher.group("exp");
                ajX2 = ajX.getFromString(string4);
                if (ajX2 == null) continue;
                try {
                    n2 = Integer.parseInt(string3);
                    d3 = Double.parseDouble(string2.replace(",", ""));
                    d2 = ash.gM(n2);
                    this.g(ajX2).a(d3 + d2, d3 + d2 + 1.0, c.TABLIST);
                }
                catch (NumberFormatException numberFormatException) {}
            }
        });
        if (db.minecraft == null || db.minecraft.UP() == null) {
            return;
        }
        object3 = db.minecraft.UP().YF().getContents();
        double d2 = 0.0;
        int n2 = 0;
        for (int i2 = 0; i2 < 9; ++i2) {
            vg2 = (Vg)object3.get(i2);
            if (vg2.isEmpty() || !((Optional)(object2 = vg2.aaO())).isPresent() || !(object = ((Optional)object2).get()).ej("champion_combat_xp")) continue;
            double d3 = object.getDouble("champion_combat_xp");
            d2 += d3;
            ++n2;
        }
        if (n2 != this.bWn) {
            this.bWn = n2;
        } else if (d2 > this.bWm) {
            double d4 = d2 - this.bWm;
            this.bWo = System.currentTimeMillis();
            this.g(ajX.COMBAT).b(d4, c.CHAMPION);
        }
        this.bWm = d2;
    }

    public void a(aiC.a a2) {
        this.g(ajX.TAMING).a(a2.tamingExp, c.API);
        this.g(ajX.FARMING).a(a2.farmingExp, c.API);
        this.g(ajX.MINING).a(a2.miningExp, c.API);
        this.g(ajX.COMBAT).a(a2.combatExp, c.API);
        this.g(ajX.FORAGING).a(a2.foragingExp, c.API);
        this.g(ajX.FISHING).a(a2.fishingExp, c.API);
        this.g(ajX.ENCHANTING).a(a2.enchantingExp, c.API);
        this.g(ajX.ALCHEMY).a(a2.alchemyExp, c.API);
        this.g(ajX.RUNECRAFTING).a(a2.runeCraftingExp, c.API);
        this.g(ajX.CARPENTRY).a(a2.carpentryExp, c.API);
    }

    public a g(ajX ajX3) {
        return ais.bhq.aFe().aFf().aRC().computeIfAbsent(ajX3, ajX2 -> new a((ajX)((Object)ajX2), null));
    }

    private double ab(@NotNull Vg vg2) {
        int n2;
        double d2;
        block8: {
            d2 = 0.0;
            if (vg2.isEmpty() || vg2.aaN() == null) {
                return d2;
            }
            String[] stringArray = WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).split(" ");
            if (stringArray.length < 2) {
                return d2;
            }
            try {
                n2 = Integer.parseInt(stringArray[1]);
            }
            catch (NumberFormatException numberFormatException) {
                n2 = bZ.mF(stringArray[1]);
                if (n2 != -1) break block8;
                return d2;
            }
        }
        d2 += (double)ash.gM(n2);
        boolean bl2 = db.getInstance().fr().is1_14AndUp();
        for (int i2 = 0; i2 <= 5; ++i2) {
            Matcher matcher;
            String string = vg2.aaN().en("display").n("Lore", 8).cZ(i2);
            if (bl2) {
                string = db.jd.dW(string).ajo().replace("\u00a7r", "");
            }
            if (!string.isEmpty()) continue;
            String string2 = vg2.aaN().en("display").n("Lore", 8).cZ(i2 + 2);
            if (bl2) {
                string2 = db.jd.dW(string2).ajq().replace("\u00a7r", "");
            }
            if (!(matcher = bWh.matcher(string2)).matches()) {
                matcher = bWi.matcher(string2);
            }
            if (!matcher.matches()) break;
            d2 += Double.parseDouble(WY.getTextWithoutFormattingCodes(matcher.group("initialExp")).split("/")[0].replaceAll(",", ""));
            break;
        }
        return d2;
    }

    public static float gM(int n2) {
        if (n2 < 1) {
            return 0.0f;
        }
        int n3 = bWe.length - 1;
        if (n2 > n3) {
            n2 = n3;
        }
        return bWe[n2];
    }

    public static int an(double d2) {
        int n2 = bWe.length - 1;
        for (int i2 = 1; i2 <= n2; ++i2) {
            float f2 = ash.gM(i2);
            if (!(d2 < (double)f2)) continue;
            return i2 - 1;
        }
        return n2;
    }

    public static int ao(double d2) {
        int n2 = bWe.length;
        for (int i2 = 1; i2 <= n2; ++i2) {
            float f2 = ash.gM(i2);
            float f3 = ash.gM(i2 + 1);
            if (!XG.F(d2, f3 - f2, 1.0)) continue;
            return i2 - 1;
        }
        return n2 - 1;
    }

    public Optional<b> bat() {
        return Optional.ofNullable(this.bWl);
    }

    public static class b {
        private final ajX type;
        private double amount;
        private final long timestamp;

        public b(ajX ajX2, double d2, long l2) {
            this.type = ajX2;
            this.amount = d2;
            this.timestamp = l2;
        }

        public ajX bau() {
            return this.type;
        }

        public double baC() {
            return this.amount;
        }

        public long getTimestamp() {
            return this.timestamp;
        }
    }

    public static enum c {
        SKILLS_GUI,
        TABLIST,
        CHAT_LEVELUP,
        ACTIONBAR,
        CHAMPION,
        TAMING,
        API;

    }

    @aBN
    public static class a {
        private final ajX type;
        private double minXp;
        private double maxXp;
        private double estimatedXp;
        private boolean dataKnown;
        private transient Deque<Pair<Long, Double>> expGainedPast5Minute = new ArrayDeque<Pair<Long, Double>>();
        private transient double expGainedPastMinuteTotal = 0.0;
        private transient boolean loadedYet = false;

        private a(ajX ajX2) {
            this.type = ajX2;
            this.minXp = 0.0;
            this.maxXp = Double.POSITIVE_INFINITY;
            this.estimatedXp = 0.0;
            this.dataKnown = false;
        }

        public ajX bau() {
            return this.type;
        }

        public int getLevel() {
            return Math.min(this.bau().getMaxLevelCap(), ash.an(this.bax()));
        }

        public double bav() {
            return this.minXp;
        }

        public double baw() {
            return this.maxXp;
        }

        public double bax() {
            return this.estimatedXp;
        }

        public boolean isKnown() {
            return this.dataKnown;
        }

        public void a(double d2, c c2) {
            this.a(d2, d2, c2);
        }

        public void a(double d2, double d3, c c2) {
            double d4 = this.minXp;
            double d5 = this.maxXp;
            if (!this.loadedYet) {
                boolean bl2;
                boolean bl3 = bl2 = ash.an(d2) == ash.an(d3);
                if (bl2) {
                    this.loadedYet = true;
                }
            }
            this.minXp = Math.max(this.minXp, d2);
            this.minXp = Math.min(this.minXp, d3);
            double d6 = 0.0;
            double d7 = this.estimatedXp;
            this.estimatedXp = Math.max(this.estimatedXp, this.minXp);
            if (this.isKnown() && this.estimatedXp > d7 && c2 != c.API && this.loadedYet) {
                this.maxXp += this.estimatedXp - d7;
                this.maxXp = Math.min(this.maxXp, (double)ash.gM(ash.an(this.minXp) + 1) - 0.1);
                d6 = this.estimatedXp - d7;
            }
            this.maxXp = Math.min(this.maxXp, d3);
            this.maxXp = Math.max(this.maxXp, this.minXp);
            if (this.minXp == d4 && this.maxXp == d5) {
                return;
            }
            this.dataKnown = this.dataKnown || ash.an(d2) == ash.an(d3);
            this.ap(d6);
            db.getInstance().getActiveModProfile().passEvent(new fO(this, d6));
        }

        public void b(double d2, c c2) {
            if (c2 == c.ACTIONBAR || c2 == c.CHAMPION) {
                ais.bhf.bWl = new b(this.type, d2, System.currentTimeMillis());
            }
            if (c2 == c.ACTIONBAR && this.bau() == ajX.COMBAT && System.currentTimeMillis() - ais.bhf.bWo < 500L) {
                return;
            }
            double d3 = this.estimatedXp;
            this.estimatedXp += d2;
            this.maxXp += d2;
            int n2 = this.getLevel();
            if (n2 < this.bau().getDefaultLevelCap()) {
                this.maxXp = Math.min(this.maxXp, (double)ash.gM(n2 + 1));
            }
            this.estimatedXp = XG.E(this.estimatedXp, this.minXp, this.maxXp);
            double d4 = this.estimatedXp - d3;
            this.ap(d4);
            db.getInstance().getActiveModProfile().passEvent(new fO(this, d4));
        }

        public double bay() {
            int n2 = this.getLevel();
            return this.bax() - (double)ash.gM(n2);
        }

        public double baz() {
            int n2 = this.getLevel();
            return ash.gM(n2 + 1) - ash.gM(n2);
        }

        public double baA() {
            this.baB();
            if (this.expGainedPast5Minute.isEmpty()) {
                return 0.0;
            }
            int n2 = (int)((System.currentTimeMillis() - this.expGainedPast5Minute.getLast().getA()) / 1000L);
            if (n2 > 290) {
                n2 = 300;
            } else if (n2 > 280) {
                n2 += n2 - 280;
            }
            return Math.max(0.0, this.expGainedPastMinuteTotal / (double)n2);
        }

        private void baB() {
            if (this.expGainedPast5Minute == null) {
                this.expGainedPast5Minute = new ArrayDeque<Pair<Long, Double>>();
            }
            long l2 = System.currentTimeMillis();
            boolean bl2 = true;
            while (!this.expGainedPast5Minute.isEmpty() && bl2) {
                long l3 = this.expGainedPast5Minute.getLast().getA();
                if (l2 - l3 > 300000L) {
                    this.expGainedPastMinuteTotal -= this.expGainedPast5Minute.removeLast().getB().doubleValue();
                    continue;
                }
                bl2 = false;
            }
        }

        private void ap(double d2) {
            this.baB();
            long l2 = System.currentTimeMillis();
            this.expGainedPast5Minute.addFirst(Pair.of(l2, d2));
            this.expGainedPastMinuteTotal += d2;
        }

        /* synthetic */ a(ajX ajX2, asi asi2) {
            this(ajX2);
        }
    }
}

