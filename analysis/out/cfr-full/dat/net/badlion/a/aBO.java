/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UH;
import net.badlion.a.UI;
import net.badlion.a.UN;
import net.badlion.a.UP;
import net.badlion.a.UQ;
import net.badlion.a.UR;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xy;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.abp;
import net.badlion.a.afD;
import net.badlion.a.afG;
import net.badlion.a.alo;
import net.badlion.a.auh;
import net.badlion.a.dO;
import net.badlion.a.db;
import net.badlion.a.eK;
import net.badlion.a.f;
import net.badlion.a.fI;
import net.badlion.a.fT;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.gy;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.nd;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.U;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBX(bpW="3.8")
public class abo
extends bF {
    private static final Logger LOGGER = LogManager.getLogger(abo.class);
    @aBP
    private final Map<afG, afD> pvpStatistics = new LinkedHashMap<afG, afD>();
    @aBP
    private MutableBoolean migrated = new MutableBoolean(false);
    @aBP
    private gm resetKeybinding = new gm();
    @aBP
    private MutableBoolean showArrow = new MutableBoolean(true);
    @aBP
    private MutableBoolean showRod = new MutableBoolean(true);
    @aBP
    private MutableBoolean showPotion = new MutableBoolean(true);
    @aBP
    private MutableBoolean showWtap = new MutableBoolean(true);
    @aBP
    private MutableBoolean showHealth = new MutableBoolean(true);
    @aBP
    private MutableBoolean usePercentages = new MutableBoolean(true);
    @aBP
    private MutableBoolean showPercentageSymbol = new MutableBoolean(true);
    @aBP
    private MutableDouble decimalAmount = new MutableDouble();
    @aBP
    private aCN prefixColor = new aCN(-1);
    @aBP
    private aCN valueColor = new aCN(-1);
    @aBP
    private aCN percentageColor = new aCN(-1);
    @aBP
    private aCN separatorColor = new aCN(-1);
    @aBP
    private MutableBoolean showTitle = new MutableBoolean(true);
    @aBP
    private aCN titleColor = new aCN(-1);
    @aBP
    private MutableBoolean showPercentualColors = new MutableBoolean(false);
    @aBP
    private aCN eightyColor = new aCN(-10032640);
    @aBP
    private aCN sixtyColor = new aCN(-256);
    @aBP
    private aCN fortyColor = new aCN(-26368);
    @aBP
    private aCN twentyColor = new aCN(-65536);
    private transient float aUK = Float.NaN;
    private transient float aUL;
    private transient UP aUM;
    private transient b aUN;
    private final transient auh aUF = new auh(this);
    private transient MutableInt aUO = new MutableInt(-1);
    private transient List<MutableInt> XI = new ArrayList<MutableInt>();
    private transient int aUP = 0;

    public abo() {
        super(LC.cW("PvP Info"), LC.cW("Shows your PvP stats"), false, Yv.PVP);
        this.a(gb.GRAPHICS);
        this.cda = false;
    }

    @Override
    public void init() {
        this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.9953125f, 0.56666666f, 300.0f, 142.0f, 1920, 1080));
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
        this.registerEvent(net.badlion.clientcommon.event.a.ATTACK_ENTITY);
        super.init();
        this.aqS();
        if (!this.migrated.isTrue()) {
            this.aqT();
        }
        this.eg(this.decimalAmount.intValue());
    }

    private void aqS() {
        aBS aBS2 = db.getInstance().fr();
        Arrays.stream(afG.values()).filter(afG2 -> afG2.shouldShow(aBS2)).forEach(afG2 -> {
            afD afD2 = this.pvpStatistics.get(afG2);
            if (afD2 == null) {
                try {
                    afD2 = afG2.createNew();
                    this.pvpStatistics.put((afG)((Object)afG2), afD2);
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to register pvp statistic of type {}", (Object)afG2, (Object)exception);
                }
            }
        });
    }

    private void aqT() {
        this.a(afG.ARROW, this.showArrow.booleanValue());
        this.a(afG.ROD, this.showRod.booleanValue());
        this.a(afG.WTAP, this.showWtap.booleanValue());
        this.a(afG.POTION, this.showPotion.booleanValue());
        this.a(afG.HEALTH_REGEN, this.showHealth.booleanValue());
        this.aqX();
        this.migrated.setTrue();
    }

    private void a(afG afG2, boolean bl2) {
        afD afD2 = this.pvpStatistics.get((Object)afG2);
        if (afD2 != null && bl2 != afD2.isEnabled()) {
            afD2.setEnabled(bl2);
        }
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        YO yO2 = new YO(this, f3);
        yO2.a(YJ.GENERAL).a(new alo(LC.b("Display", new Object[0]), "pvp_info_display", this::refreshSettingsPage).b(new alo((YN)new Zh(LC.b("Show As Percentages", new Object[0]), this.usePercentages, this.refreshSettingsPageCallback()), "pvp_info_display_showpercent", this::refreshSettingsPage).b(this.usePercentages.isTrue(), new Zh(LC.b("Show % Symbol", new Object[0]), this.showPercentageSymbol), new Zl(LC.b("Decimal Amount", new Object[0]), (iq2, f2) -> {
            this.decimalAmount.setValue((double)f2);
            this.eg((int)f2);
        }, this.decimalAmount.floatValue(), 0.0f, 3.0f, 1.0f)).b(this.usePercentages.isTrue() && this.showPercentualColors.isFalse(), new Zj(LC.b("Percentage Color", new Object[0]), this.percentageColor)), new alo((YN)new Zj(LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).a(true, this.refreshSettingsPageCallback()).aoL(), "pvp_info_display_bg", this::refreshSettingsPage).b(this.graphicModeSettings.jg().isEnabled(), new Zj(LC.b("Border Color", new Object[0]), this.graphicModeSettings.jh()).eA(true).aoL(), new Zh(LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo())), new alo((YN)new Zh(LC.b("Show Title", new Object[0]), this.showTitle, mutableBoolean -> {
            this.aqX();
            this.refreshSettingsPageCallback();
        }), "pvp_info_display_showtitle", this::refreshSettingsPage).b(this.showTitle.isTrue(), new Zj(LC.b("Title Color", new Object[0]), this.titleColor)), new alo((YN)new Zh(LC.b("Accuracy Color Mode", new Object[0]), this.showPercentualColors, this.refreshSettingsPageCallback()), "pvp_info_display_percentcolor", this::refreshSettingsPage).b(this.showPercentualColors.isTrue(), new Zj(LC.b("100% - 80% Accuracy", new Object[0]), this.valueColor), new Zj(LC.b("80% - 60% Accuracy", new Object[0]), this.eightyColor), new Zj(LC.b("60% - 40% Accuracy", new Object[0]), this.sixtyColor), new Zj(LC.b("40% - 20% Accuracy", new Object[0]), this.fortyColor), new Zj(LC.b("20% - 0% Accuracy", new Object[0]), this.twentyColor))).b(this.showPercentualColors.isFalse(), new Zj(LC.b("Value Color", new Object[0]), this.valueColor)).b(new Zj(LC.b("Prefix Color", new Object[0]), this.prefixColor), new Zj(LC.b("Separator Color", new Object[0]), this.separatorColor)), new alo(LC.b("Enabled Stats", new Object[0]), (MutableBoolean)null, null).L(new FC(this, f3 - (float)(db.getInstance().fu().hl() == nd.CENTER ? 20 : 16), new ArrayList<afD>(this.pvpStatistics.values()), null, null)), new alo(LC.b("Keybinds", new Object[0]), (MutableBoolean)null, null).b(new YN[]{new Zp(LC.b("Reset Keybind", new Object[0]), this.resetKeybinding)}));
        return yO2.r(this);
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("PvP Info", new Object[0]), LC.b("Reset Session", new Object[0]), this.resetKeybinding, (Function<Boolean, Boolean>)((Function)bl2 -> {
            this.aqV();
            return false;
        })));
    }

    @Override
    public void reset() {
        this.resetKeybinding.reset();
        this.decimalAmount.setValue(0.0);
        this.usePercentages.setValue(true);
        this.showPercentageSymbol.setValue(true);
        this.prefixColor.b(U.cEf);
        this.valueColor.b(U.cEf);
        this.percentageColor.b(U.cEf);
        this.separatorColor.b(U.cEf);
        this.showTitle.setTrue();
        this.titleColor.b(U.cEf);
        this.showPercentualColors.setFalse();
        this.eightyColor.setColor(-10032640);
        this.sixtyColor.setColor(-256);
        this.fortyColor.setColor(-26368);
        this.twentyColor.setColor(-65536);
        this.pvpStatistics.clear();
        this.aqS();
        this.eg(0);
        this.aUL = Float.NaN;
        this.aqX();
        super.reset();
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        dO dO2 = this.graphicModeSettings;
        boolean bl3 = dO2.iG().getValue();
        boolean bl4 = bl3 || !db.jn.Mm();
        this.fd(bl4);
        this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), dO2.jg());
        boolean bl5 = this.showTitle.isTrue();
        float f2 = 2.0f;
        float f3 = 148.0f;
        float f4 = 2.0f;
        float f5 = 2.0f;
        float f6 = 148.0f;
        float f7 = 2.0f;
        int n2 = bl3 ? 12 : 11;
        this.aUP = 0;
        if (bl5) {
            String string = LC.b("{0}PVP Info:", new Object[]{WY.BOLD});
            this.a(f5, f7, string, bl3, this.titleColor);
            f7 += (float)(n2 + (bl3 ? 4 : 3));
        }
        int n3 = 0;
        for (afD afD2 : this.pvpStatistics.values()) {
            if (!afD2.isEnabled()) continue;
            f5 += this.a(f5, f7, LC.translate(afD2.getName(), new Object[0]), bl3, this.prefixColor);
            this.a(f5, f7, ": ", bl3, this.separatorColor);
            boolean bl6 = afD2.axK() && this.usePercentages.isTrue() && this.showPercentageSymbol.isTrue();
            String string = afD2.a(this.aUN, this.usePercentages.isTrue());
            if (afD2.axL() == afG.HEALTH_REGEN && Float.isNaN(this.aUL)) {
                string = this.aUN.cL(0.0f);
            }
            f6 -= (float)db.minecraft.UO().cq(string + (bl6 ? "%" : ""));
            f6 -= bl6 && bl3 ? 5.0f : 0.0f;
            f6 += this.a(f6, f7, string, bl3, this.a(afD2));
            if (bl6) {
                this.a(f6, f7, "%", bl3, this.a(afD2));
            }
            f7 += (float)n2;
            f5 = 2.0f;
            f6 = 148.0f;
            ++n3;
        }
        if (n3 == 0) {
            String string = LC.b("{0}No displayable statistics", (Object)((Object)WY.GRAY) + " ");
            this.a(this.aUO, f5 += 5.0f, f7, string, bl3, true, aCN.afV);
        }
        this.fe(bl4);
    }

    private float a(float f2, float f3, String string, boolean bl2, aCN aCN2) {
        MutableInt mutableInt;
        if (this.aUP >= this.XI.size()) {
            mutableInt = new MutableInt(-1);
            this.XI.add(mutableInt);
        } else {
            mutableInt = this.XI.get(this.aUP);
        }
        ++this.aUP;
        return this.a(mutableInt, f2, f3, string, bl2, aCN2);
    }

    private aCN a(afD afD2) {
        if (afD2.axK() && this.showPercentualColors.isTrue()) {
            float f2 = afD2.axJ() / 100.0f;
            if (f2 > 0.8f) {
                return this.valueColor;
            }
            if (f2 <= 0.8f && f2 > 0.6f) {
                return this.eightyColor;
            }
            if (f2 <= 0.6f && f2 > 0.4f) {
                return this.sixtyColor;
            }
            if (f2 <= 0.4f && f2 > 0.2f) {
                return this.fortyColor;
            }
            if (f2 < 0.2f) {
                return this.twentyColor;
            }
        }
        return this.valueColor;
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fT) {
            this.KO();
        } else if (event instanceof fI) {
            this.anD();
        } else if (event instanceof eK) {
            this.aqU();
        }
        super.onEvent(event);
    }

    private void KO() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            this.aUM = null;
            return;
        }
        this.e(uP2);
        this.aUM = uP2;
    }

    private void e(UP uP2) {
        float f2;
        float f3 = uP2.Xs();
        if (uP2 != this.aUM) {
            this.aUK = f3;
            return;
        }
        float f4 = this.aUK;
        if (!Float.isNaN(f4) && (f2 = f3 - f4) > 0.0f) {
            this.aUL += f2;
        }
        this.aUK = f3;
    }

    private void anD() {
        this.aUK = Float.NaN;
        this.aUL = 0.0f;
    }

    private void aqU() {
        UP uP2 = db.minecraft.UP();
        if (uP2.YK()) {
            this.a(afG.WTAP);
        } else {
            this.a(afG.WTAP, 1, 1.0f);
        }
    }

    public void a(UQ uQ2) {
        if (!this.isEnabled()) {
            return;
        }
        Vg vg2 = uQ2.la();
        Ve ve2 = vg2.kC();
        if (ve2 != null && ve2.aab()) {
            double d2 = uQ2.f(db.minecraft.UP());
            if (d2 > 16.0) {
                return;
            }
            List<Xy> list = ve2.f(vg2);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                Xy xy2 = list.get(i2);
                if (xy2.ajY() != 6) continue;
                int n2 = xy2.ajZ();
                double d3 = 1.0 - Math.sqrt(d2) * 0.25;
                int n3 = abo.c(d3, n2);
                int n4 = abo.c(1.0, n2);
                this.a(afG.POTION, n3, (float)n3);
                this.a(afG.POTION, n4 - n3);
            }
        }
    }

    public void a(UR uR2) {
        if (!this.isEnabled()) {
            return;
        }
        if (uR2 instanceof UH) {
            this.a(afG.ARROW);
        } else if (uR2 instanceof UN) {
            this.a(afG.ROD);
        }
    }

    public void a(UR uR2, UI uI2) {
        if (!this.isEnabled()) {
            return;
        }
        if (db.minecraft.UP() == uR2.Zz()) {
            if (uR2 instanceof UH) {
                this.a(afG.ARROW, 1, 1.0f);
            } else if (uR2 instanceof UN) {
                this.a(afG.ROD, 1, 1.0f);
            }
        }
    }

    public void a(UN uN2) {
        if (!this.isEnabled()) {
            return;
        }
        this.a(afG.ROD, 1, -1.0f);
    }

    private void eg(int n2) {
        if (n2 == 0) {
            this.aUN = new c(null);
            return;
        }
        char[] cArray = new char[n2 + 2];
        Arrays.fill(cArray, '#');
        cArray[1] = 46;
        this.aUN = new a(new String(cArray));
    }

    private void aqV() {
        this.pvpStatistics.values().forEach(afD::reset);
        this.aUL = Float.NaN;
    }

    private void a(afG afG2) {
        this.a(afG2, 1, -1.0f);
    }

    private void a(afG afG2, int n2) {
        this.a(afG2, n2, -1.0f);
    }

    private void a(afG afG2, int n2, float f2) {
        afD afD2 = this.pvpStatistics.get((Object)afG2);
        if (afD2 != null) {
            afD2.l(n2, f2);
        }
    }

    @Override
    public void aqW() {
        this.aqX();
    }

    private void aqX() {
        int n2 = 112 + (this.showTitle.isTrue() ? 30 : 0);
        int n3 = db.getInstance().getActiveModProfile().getBetterframesConfig().getLiteFancyFont().booleanValue() ? 20 : 0;
        double d2 = this.getScaleX();
        this.aDS().setSize(300.0f, n2 += n3);
        f f2 = this.mz();
        if (f2 == null) {
            return;
        }
        if (f2 instanceof i) {
            gy.a((i)f2);
            f2 = this.mz();
        }
        f2.setSize((float)(300.0 * d2), (float)((double)n2 * d2));
    }

    private static int c(double d2, int n2) {
        return (int)(d2 * (double)(4 << n2) + 0.5);
    }

    private static final class a
    implements b {
        private final DecimalFormat ajj;

        a(String string) {
            this.ajj = new DecimalFormat(string);
        }

        @Override
        public String cL(float f2) {
            return this.ajj.format(f2);
        }
    }

    private static final class c
    implements b {
        private c() {
        }

        @Override
        public String cL(float f2) {
            return Integer.toString((int)f2);
        }

        /* synthetic */ c(abp abp2) {
            this();
        }
    }

    public static interface b {
        public String cL(float var1);
    }
}

