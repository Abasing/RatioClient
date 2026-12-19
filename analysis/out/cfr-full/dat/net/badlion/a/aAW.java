/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zn;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aaX;
import net.badlion.a.aaY;
import net.badlion.a.aaZ;
import net.badlion.a.aba;
import net.badlion.a.abb;
import net.badlion.a.abc;
import net.badlion.a.abd;
import net.badlion.a.ais;
import net.badlion.a.aqe;
import net.badlion.a.db;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.F;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cb;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

@aBX(bpW="3.7")
public class aaW
extends Ys {
    private static final boolean aUw = db.getInstance().fr().is1_17AndUp();
    private static final b aUx = new b();
    public static c aUy = null;
    public static a aUz;
    @aBP
    private final MutableInt hotbarScale = new MutableInt(0);
    @aBP
    private final MutableDouble hotbarBonusScaling = new MutableDouble(0.0);
    @aBP
    private final MutableInt crosshairScale = new MutableInt(0);
    @aBP
    private final MutableDouble crosshairBonusScaling = new MutableDouble(0.0);
    @aBP
    private final MutableInt inventoryScale = new MutableInt(0);
    @aBP
    private final MutableDouble inventoryBonusScaling = new MutableDouble(0.0);
    @aBP
    @aBX(bpW="3.9")
    private final MutableInt miscInventoryScale = new MutableInt(0);
    @aBP
    @aBX(bpW="3.9")
    private final MutableDouble miscInventoryBonusScaling = new MutableDouble(0.0);
    @aBP
    private final MutableInt chestScale = new MutableInt(0);
    @aBP
    private final MutableDouble chestBonusScaling = new MutableDouble(0.0);
    @aBP
    @aBX(bpW="3.9")
    private final MutableInt craftingTableScale = new MutableInt(0);
    @aBP
    @aBX(bpW="3.9")
    private final MutableDouble craftingTableBonusScaling = new MutableDouble(0.0);
    @aBP
    @aBX(bpW="3.9")
    private final MutableInt miscContainerScale = new MutableInt(0);
    @aBP
    @aBX(bpW="3.9")
    private final MutableDouble miscContainerBonusScaling = new MutableDouble(0.0);
    @aBP
    @Deprecated
    private final boolean migrated = false;
    @aBP
    private boolean firstTime = true;

    public aaW() {
        super(LC.cW("GUI"), LC.cW("Allows you to change scale of GUI components"), false, new Yv[0]);
        this.iconDimension = new aU(96, 95);
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        super.init();
        if (this.firstTime) {
            this.setDefaultValues();
            this.firstTime = false;
        }
    }

    @Override
    public void reset() {
        this.hotbarBonusScaling.setValue(0.0);
        this.crosshairBonusScaling.setValue(0.0);
        this.inventoryBonusScaling.setValue(0.0);
        this.chestBonusScaling.setValue(0.0);
        this.craftingTableBonusScaling.setValue(0.0);
        this.miscInventoryBonusScaling.setValue(0.0);
        this.miscContainerBonusScaling.setValue(0.0);
        this.setDefaultValues();
        super.reset();
    }

    private void setDefaultValues() {
        int n2 = db.minecraft.getGameSettings().aho();
        if (n2 < 0 || n2 > 3) {
            n2 = 3;
        }
        this.hotbarScale.setValue(n2);
        this.crosshairScale.setValue(n2);
        this.inventoryScale.setValue(n2);
        this.chestScale.setValue(n2);
        this.miscInventoryScale.setValue(n2);
        this.miscContainerScale.setValue(n2);
        this.craftingTableScale.setValue(n2);
    }

    private net.badlion.clientcommon.mods.render.crosshair.b ed(int n2) {
        return net.badlion.clientcommon.mods.render.crosshair.b.values()[n2];
    }

    private int c(net.badlion.clientcommon.mods.render.crosshair.b b2) {
        return b2.ordinal();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        yO2.a(YJ.GENERAL).a(new Zn(LC.b("Hotbar Scale", new Object[0]), this.hotbarBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.hotbarScale.getValue())).N(new aaX(this)), new Zn(LC.b("Vanilla Crosshair Scale", new Object[0]), this.crosshairBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.crosshairScale.getValue())).N(new aaY(this)), new Zn(LC.b("Inventory Scale", new Object[0]), this.inventoryBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.inventoryScale.getValue())).N(new aaZ(this)), new Zn(LC.b("Misc. Inventory Scale", new Object[0]), this.miscInventoryBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.miscInventoryScale.getValue())).N(new aba(this)), new Zn(LC.b("Chest Scale", new Object[0]), this.chestBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.chestScale.getValue())).N(new abb(this)), new Zn(LC.b("Crafting Table Scale", new Object[0]), this.craftingTableBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.craftingTableScale.getValue())).N(new abc(this)), new Zn(LC.b("Misc. Container Scale", new Object[0]), this.miscContainerBonusScaling, -0.5f, 0.5f, 0.01f).a(this.ed(this.miscContainerScale.getValue())).N(new abd(this)));
        return yO2.r(this);
    }

    public int aqe() {
        return this.hotbarScale.intValue();
    }

    public double aqf() {
        return this.hotbarBonusScaling.doubleValue();
    }

    public int aqg() {
        return this.crosshairScale.intValue();
    }

    public double aqh() {
        return this.crosshairBonusScaling.doubleValue();
    }

    public int aqi() {
        return this.inventoryScale.intValue();
    }

    public double aqj() {
        return this.inventoryBonusScaling.doubleValue();
    }

    public int aqk() {
        return this.chestScale.intValue();
    }

    public double aql() {
        return this.chestBonusScaling.doubleValue();
    }

    public int aqm() {
        return this.craftingTableScale.intValue();
    }

    public double aqn() {
        return this.craftingTableBonusScaling.doubleValue();
    }

    public int aqo() {
        return this.miscInventoryScale.intValue();
    }

    public double aqp() {
        return this.miscInventoryBonusScaling.doubleValue();
    }

    public int aqq() {
        return this.miscContainerScale.intValue();
    }

    public double aqr() {
        return this.miscContainerBonusScaling.doubleValue();
    }

    public void bf(int n2, int n3) {
        int n4 = F.ig(this.aqo());
        float f2 = (float)db.minecraft.UH() / (float)n2;
        int n5 = (n2 - 320) / 2 * n4;
        int n6 = (n3 - 240) / 2 * n4;
        int n7 = 320 * n4;
        int n8 = 240 * n4;
        n5 = (int)((float)n5 * f2);
        n6 = (int)((float)n6 * f2);
        n7 = (int)((float)n7 * f2);
        n8 = (int)((float)n8 * f2);
        db.iW.viewport(n5 /= n4, n6 /= n4, n7 /= n4, n8 /= n4);
    }

    public static boolean a(c c2) {
        b b2 = aaW.d(c2);
        boolean bl2 = aaW.b(b2);
        if (!bl2) {
            return false;
        }
        aUy = c2;
        aaW.a(b2);
        return true;
    }

    public static void a(b b2) {
        if (aUw) {
            aUz.c(b2);
        } else {
            F f2 = new F(b2.aUC, b2.scale);
            db.iW.matrixMode(5889);
            db.iW.aer();
            db.iW.c(0.0, (int)f2.bAG(), (int)f2.bAF(), 0.0, 1000.0, 3000.0);
            db.iW.matrixMode(5888);
            db.iW.aer();
            db.iW.s(0.0f, 0.0f, -2000.0f);
        }
    }

    public static void eG(boolean bl2) {
        if (!bl2) {
            return;
        }
        aUy = null;
        if (aUw) {
            aUz.adJ();
        } else {
            db.iW.matrixMode(5889);
            db.iW.aer();
            db.iW.c(0.0, cb.bCV(), cb.bCX(), 0.0, 1000.0, 3000.0);
            db.iW.matrixMode(5888);
            db.iW.aer();
            db.iW.s(0.0f, 0.0f, -2000.0f);
        }
    }

    public static int b(c c2) {
        int n2;
        int n3;
        b b2 = aaW.d(c2);
        double d2 = b2.aUC;
        int n4 = b2.scale;
        if (n4 == 0) {
            n4 = F.ig(n4);
        }
        double d3 = (double)(n3 = db.minecraft.UH()) / (double)n4 > (double)(n2 = (int)((double)n3 / (double)n4)) ? (double)(n2 + 1) : (double)n2;
        return (int)(d3 - (double)((int)(d3 * d2)));
    }

    public static int c(c c2) {
        int n2;
        int n3;
        b b2 = aaW.d(c2);
        double d2 = b2.aUC;
        int n4 = b2.scale;
        if (n4 == 0) {
            n4 = F.ig(n4);
        }
        double d3 = (double)(n3 = db.minecraft.UI()) / (double)n4 > (double)(n2 = (int)((double)n3 / (double)n4)) ? (double)(n2 + 1) : (double)n2;
        return (int)(d3 - (double)((int)(d3 * d2)));
    }

    public static b d(c c2) {
        int n2;
        aaW aaW2 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
        double d2 = 0.0;
        int n3 = n2 = db.minecraft.getGameSettings().aho();
        b b2 = aUx;
        if (!aaW2.isEnabled() || !aqe.bNv && ais.bia.aVU() && c2 != c.HOTBAR && c2 != c.CROSSHAIR) {
            b2.aUC = d2;
            b2.scale = n2;
            return b2;
        }
        switch (c2) {
            case CHEST: {
                d2 = aaW2.aql();
                n3 = aaW2.aqk();
                break;
            }
            case CROSSHAIR: {
                d2 = aaW2.aqh();
                n3 = aaW2.aqg();
                break;
            }
            case INVENTORY: {
                d2 = aaW2.aqj();
                n3 = aaW2.aqi();
                break;
            }
            case CRAFTING_TABLE: {
                d2 = aaW2.aqn();
                n3 = aaW2.aqm();
                break;
            }
            case HOTBAR: {
                d2 = aaW2.aqf();
                n3 = aaW2.aqe();
                break;
            }
            case MISC_INVENTORY: {
                d2 = aaW2.aqp();
                n3 = aaW2.aqo();
                break;
            }
            case MISC_CONTAINER: {
                d2 = aaW2.aqr();
                n3 = aaW2.aqq();
            }
        }
        b2.aUC = d2;
        b2.scale = n3;
        return b2;
    }

    public static int ee(int n2) {
        aaW aaW2 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
        if (!aaW2.isEnabled() || aUy == null) {
            return n2;
        }
        return aaW.b(aUy);
    }

    public static int ef(int n2) {
        aaW aaW2 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
        if (!aaW2.isEnabled() || aUy == null) {
            return n2;
        }
        return aaW.c(aUy);
    }

    public static boolean e(c c2) {
        return aaW.b(aaW.d(c2));
    }

    public static boolean b(b b2) {
        return b2.aUC != 0.0 || b2.scale != db.minecraft.getGameSettings().aho();
    }

    static /* synthetic */ int a(aaW aaW2, net.badlion.clientcommon.mods.render.crosshair.b b2) {
        return aaW2.c(b2);
    }

    static /* synthetic */ MutableInt a(aaW aaW2) {
        return aaW2.hotbarScale;
    }

    static /* synthetic */ MutableInt b(aaW aaW2) {
        return aaW2.crosshairScale;
    }

    static /* synthetic */ MutableInt c(aaW aaW2) {
        return aaW2.inventoryScale;
    }

    static /* synthetic */ MutableInt d(aaW aaW2) {
        return aaW2.miscInventoryScale;
    }

    static /* synthetic */ MutableInt e(aaW aaW2) {
        return aaW2.chestScale;
    }

    static /* synthetic */ MutableInt f(aaW aaW2) {
        return aaW2.craftingTableScale;
    }

    static /* synthetic */ MutableInt g(aaW aaW2) {
        return aaW2.miscContainerScale;
    }

    public static final class b {
        public double aUC;
        public int scale;
    }

    public static interface a {
        public void c(b var1);

        public void adJ();
    }

    public static enum c {
        CHEST,
        CROSSHAIR,
        CRAFTING_TABLE,
        INVENTORY,
        MISC_INVENTORY,
        MISC_CONTAINER,
        HOTBAR;

    }
}

