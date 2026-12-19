/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aaQ;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.gb;
import net.badlion.a.l;
import net.badlion.a.nc;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class aaP
extends bF {
    @aBP
    private final MutableBoolean showBossBar = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showBossText = new MutableBoolean(true);
    @aBP
    MutableBoolean customBar = new MutableBoolean(false);
    @aBP
    private aCN barColor = new aCN(-9633582);
    @aBP
    private aCN backgroundColor = new aCN(-13041620);
    @aBP
    private aCN barOutlineColor = new aCN(-14811079);
    @aBP
    private aCN textColor = new aCN(-1);
    @aBP
    private MutableDouble textPos = new MutableDouble(0.5);
    private transient int aTN = 182;
    private transient List<Pair<Xl, Float>> aTO = null;
    private transient boolean aTP;
    private final transient cx<MutableBoolean> aTQ = new aaQ(this);

    public aaP() {
        super(LC.cW("Boss Bar"), LC.cW("Custom Ender Dragon/Wither boss bar"), true, Yv.POPULAR, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991599-BossBar-Mod");
        this.iconDimension = new aU(111, 78);
        this.names.addAll(Arrays.asList("Ender Dragon bar", "Countdown", "Timer"));
        this.h(new b(l.TOP_CENTER, 0.5f, 0.0f, 364.0f, 38.0f, 1920, 1080));
        this.a(gb.GRAPHICS);
        this.forceAddMod = true;
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Boss Bar", new Object[0]), this.showBossBar, this.aTQ), new Zh(LC.b("Boss Text", new Object[0]), this.showBossText, this.aTQ));
        yO2.fg(LC.b("Custom", new Object[0])).a(new YN[]{new Zh(LC.b("Custom Bar", new Object[0]), this.customBar, this.aTQ)});
        if (this.customBar.isTrue()) {
            yO2.fg(LC.b("Custom", new Object[0])).a(new Zs(LC.b("Text", new Object[0]), this.textColor), new Zj(LC.b("Background", new Object[0]), this.backgroundColor).aoK(), new Zj(LC.b("Outline", new Object[0]), this.barOutlineColor).aoK(), new Zj(LC.b("Bar", new Object[0]), this.barColor).aoK(), new Zl(LC.b("Text Position", new Object[0]), this.textPos, 0.0f, 1.0f, 0.1f));
        }
        return yO2.r(this);
    }

    @Override
    protected void eF(boolean bl2) {
        if (this.apJ() && db.getInstance().fD().isOpen()) {
            this.apF();
        }
    }

    private void apF() {
        this.barOutlineColor.awq();
        this.barColor.awq();
        this.backgroundColor.awq();
        if (this.textColor.isEnabled()) {
            this.textColor.awq();
        }
        this.aDY();
        aF.glScaled(2.0, 2.0, 1.0);
        int n2 = 0;
        int n3 = 0;
        if (db.getInstance().fD().isOpen()) {
            ArrayList<Pair<Xl, Float>> arrayList = new ArrayList<Pair<Xl, Float>>();
            arrayList.add(new Pair<Xl, Float>(ab.mp("Wither"), Float.valueOf(0.5f)));
            this.aTO = arrayList;
            if (this.apL()) {
                Xl xl2 = ab.mp("Wither");
                int n4 = (int)((double)(this.aTN + 3 - db.minecraft.UO().g(xl2)) * 0.5);
                db.minecraft.UO().a(xl2, n2 + n4, n3 + 2, null, true);
                n3 += 10;
            }
            if (this.apK()) {
                aP.a(n2, n3 + 1, n2 + this.aTN, n3 + 3 + 3, 2.0f, -14286818);
                aP.a(n2 + 1, n3 + 2, this.aTN - 1, n3 + 3 + 2, 2.0f, -11993031);
                aP.a(n2 + 1, n3 + 2, (int)((float)n2 + (float)this.aTN * 0.5f) - 1, n3 + 3 + 2, 2.0f, -11992948);
            }
        } else {
            Object object;
            if (this.aTO == null) {
                this.aTO = this.dr();
            }
            int n5 = this.aTO.size();
            this.aTO = this.dr();
            if (this.aTO.size() != n5 && ((object = db.getInstance().fI().r(nc.rb())) == null || nc.Gl == this)) {
                this.aTQ.update(null);
            }
            for (Pair pair : this.aTO) {
                if (db.getInstance().getActiveModProfile().getSkyblockAddons().aDb().isEnabled() && asw.getCurrentLocation() != null && (asw.getCurrentLocation().isDwarvenMines() || asw.getCurrentLocation() == asw.GLACITE_MINESHAFT)) {
                    db.getInstance().getActiveModProfile().getSkyblockAddons().aDb().jI(((Xl)pair.getA()).ajq());
                }
                if (this.apL()) {
                    Xl xl3 = (Xl)pair.getA();
                    if (this.textColor.isEnabled()) {
                        Xl xl4 = WY.getTextOnlyWithFormatting(xl3);
                        int n6 = (int)((double)(this.aTN - db.minecraft.UO().g(xl3)) * this.textPos.getValue());
                        db.minecraft.UO().a(xl4, n2 + n6, n3 + 2, this.textColor, true);
                    } else {
                        int n7 = (int)((double)(this.aTN - db.minecraft.UO().g(xl3)) * this.textPos.getValue());
                        db.minecraft.UO().a(xl3, n2 + n7, n3 + 2, this.textColor, true);
                    }
                    n3 += db.minecraft.UO().h(xl3) + 1 + 2;
                }
                if (this.apK()) {
                    aP.a(n2, n3 + 2, n2 + this.aTN, n3 + 3 + 4, 2.0f, this.barOutlineColor.brc());
                    aP.a(n2 + 1, n3 + 3, n2 + this.aTN - 1, n3 + 3 + 3, 2.0f, this.backgroundColor.brc());
                    if (((Float)pair.getB()).floatValue() != 0.0f) {
                        aP.a(n2 + 1, n3 + 3, (int)((float)n2 + (float)this.aTN * ((Float)pair.getB()).floatValue()) - 1, n3 + 3 + 3, 2.0f, this.barColor.brc());
                    }
                    n3 += 5;
                }
                n3 += 2;
            }
        }
        this.aDZ();
    }

    private int apG() {
        int n2;
        int n3 = 0;
        int n4 = n2 = this.aTO == null ? 0 : this.aTO.size();
        if (this.showBossText.isTrue()) {
            n3 += 22 * n2;
        }
        if (this.showBossBar.isTrue()) {
            n3 += 14 * n2;
        }
        return n3 == 0 ? 38 : n3;
    }

    @Override
    public void reset() {
        this.setEnabled(true);
        this.showBossBar.setValue(true);
        this.showBossText.setValue(true);
        this.customBar.setValue(false);
        this.barColor = new aCN(-9633582);
        this.backgroundColor = new aCN(-13041620);
        this.barOutlineColor = new aCN(-14811079);
        this.textColor = new aCN(-1);
        this.textPos = new MutableDouble(0.5);
        this.aTO = null;
        this.defaultBox.setSize(364.0f, 38.0f);
        this.apM();
        super.reset();
        this.aTQ.update(null);
    }

    @Override
    public void init() {
        this.offsetX = -2;
        if (!this.customBar.getValue().booleanValue()) {
            this.bfr();
        }
        super.init();
        this.aTP = false;
        this.aTQ.update(new MutableBoolean(true));
    }

    @Override
    public boolean apH() {
        return this.customBar.booleanValue();
    }

    @Override
    public boolean apI() {
        return false;
    }

    public List<Pair<Xl, Float>> dr() {
        return db.getInstance().fF().dr();
    }

    public boolean apJ() {
        return this.customBar.isTrue();
    }

    public boolean apK() {
        return this.showBossBar.isTrue() && this.isEnabled();
    }

    public boolean apL() {
        return this.showBossText.isTrue() && this.isEnabled();
    }

    private void apM() {
        if (this.isEnabled()) {
            Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
            if (this.apH() && !yl2.isBoxRegistered(this.box)) {
                yl2.registerBox(this.box);
            } else if (!this.apH() && yl2.isBoxRegistered(this.box)) {
                yl2.unregisterBox(this.box);
            }
        }
    }

    public static boolean apN() {
        if (db.getInstance().fD().isOpen()) {
            return true;
        }
        Yl yl2 = db.getInstance().getActiveModProfile();
        if (yl2 == null) {
            return false;
        }
        aaP aaP2 = yl2.getBossBar();
        if (!aaP2.apJ()) {
            return false;
        }
        aaP2.apF();
        return true;
    }

    static /* synthetic */ void a(aaP aaP2) {
        aaP2.apM();
    }

    static /* synthetic */ int b(aaP aaP2) {
        return aaP2.apG();
    }
}

