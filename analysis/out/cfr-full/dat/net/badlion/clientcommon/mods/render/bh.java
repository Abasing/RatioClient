/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.bi;
import net.badlion.clientcommon.mods.render.bj;
import net.badlion.clientcommon.mods.render.bk;
import net.badlion.clientcommon.mods.render.bl;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class bh
extends bF {
    @aBP
    private a displayType = a.PERCENT;
    private final transient auh aUF;
    private final transient gp bYX = new gp(LC.cW("Memory"), true);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    @aBP
    private boolean useNewSize = false;

    public bh() {
        super(LC.cW("Memory"), LC.cW("Shows the current memory usage"), false, new Yv[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931180-Memory-Mod");
        this.iconDimension = new aU(100, 50);
        this.names.addAll(Arrays.asList("PC", "Specs"));
        this.h(new b(l.TOP_RIGHT, 0.9953125f, 0.86944443f, 130.0f, 30.0f, 1920, 1080));
        this.a(gb.GRAPHICS, gb.TEXT);
        this.bC(140, 1);
        this.aUF = new auh(this);
        this.ccW = true;
        this.ccY = true;
        this.cdb = true;
    }

    @Override
    public void init() {
        boolean bl2;
        this.customModText.b(this);
        auf.registerCallback(this, auf.MEMORY_PERCENTAGE, new bi(this));
        auf.registerCallback(this, auf.MEMORY_USED, new bj(this));
        auf.registerCallback(this, auf.MEMORY_TOTAL, new bk(this));
        boolean bl3 = bl2 = db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl2) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            this.defaultBox.setSize(130.0f, this.defaultBox.getHeight());
        } else {
            this.defaultBox.setSize(230.0f, this.defaultBox.getHeight());
        }
        super.init();
        this.a(a.PERCENT, false);
    }

    @Override
    public void reset() {
        this.a(a.PERCENT, true);
        this.customModText.bhU();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.useNewSize = true;
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.customModText.bhQ();
        }
        super.onEvent(event);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Ze<a>(LC.b("Display Type", new Object[0]), this.displayType, a.values(), new bl(this))});
        super.a(yO2, f2);
        return yO2.r(this);
    }

    public void a(a a2, boolean bl2) {
        this.displayType = a2;
        if (this.customModText.bic() != null) {
            this.customModText.bic().clear();
        }
        if (a2 == a.PERCENT) {
            this.customModText.bhM().d("Mem: ", this.graphicModeSettings.ji().bBe()).a(auf.MEMORY_PERCENTAGE, this.graphicModeSettings.ji().bBe()).d("%", this.graphicModeSettings.ji().bBe());
        } else {
            this.customModText.bhM().a(auf.MEMORY_USED, this.graphicModeSettings.ji().bBe()).d(" / ", this.graphicModeSettings.ji().bBe()).a(auf.MEMORY_TOTAL, this.graphicModeSettings.ji().bBe()).d(" MB", this.graphicModeSettings.ji().bBe());
        }
        if (bl2) {
            this.customModText.aE(null);
        }
    }

    @Override
    protected void eF(boolean bl2) {
        String string;
        if (!this.isEnabled()) {
            return;
        }
        long l2 = Runtime.getRuntime().maxMemory();
        long l3 = Runtime.getRuntime().totalMemory();
        long l4 = Runtime.getRuntime().freeMemory();
        long l5 = l3 - l4;
        switch (this.displayType) {
            case PERCENT: {
                string = l5 * 100L / l2 + "%";
                if (this.ccT != gb.GRAPHICS) break;
                string = "Mem: " + string;
                break;
            }
            default: {
                string = l5 / 1000000L + " / " + l3 / 1000000L + " MB";
            }
        }
        switch (this.ccT) {
            case TEXT: {
                this.bYX.setValue(string);
                this.a(bl2, this.bYX);
                break;
            }
            case GRAPHICS: {
                boolean bl3;
                boolean bl4 = bl3 = this.graphicModeSettings.iG().getValue() != false || !db.jn.Mm() || bl2;
                if (this.customModText.bia()) {
                    this.customModText.bhR();
                    this.c(this.customModText.bhT(), this.customModText.bhS(), bl3);
                    this.customModText.a(this.aUF, bl2);
                    this.fe(bl3);
                    break;
                }
                boolean bl5 = db.getInstance().fD().isOpen();
                int n2 = this.ayg();
                int n3 = this.ayf();
                if (!bl5) {
                    float f2 = this.graphicModeSettings.js().getValue().floatValue();
                    if (f2 > 1.0f) {
                        float f3 = (float)Math.pow(f2 * 2.0f, 2.0);
                        n2 = (int)((float)n2 + 10.0f * f3);
                    }
                    if (this.displayType == a.TOTAL) {
                        n2 += 50;
                    }
                    if (this.getGraphicModeSettings().iG().booleanValue()) {
                        n2 += 30;
                    }
                } else {
                    string = "Memory";
                }
                this.bn(n2, n3);
                this.aUF.c(0.0f, 0.0f, n2, n3, this.graphicModeSettings.jg());
                this.a(0, 0, (int)((double)n2 * this.getScaleX()), (int)((double)n3 * this.getScaleY()), this.getGraphicModeSettings().iG().isTrue(), this.getGraphicModeSettings().jp().isTrue(), new cq(this.renderStringId, ab.mp(string)));
                this.aDZ();
                break;
            }
        }
    }

    static /* synthetic */ a a(bh bh2, a a2) {
        bh2.displayType = a2;
        return bh2.displayType;
    }

    private static enum a {
        PERCENT(LC.cW("Percent")),
        TOTAL(LC.cW("Total"));

        private final String niceName;

        private a(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return LC.translate(this.niceName, new Object[0]);
        }
    }
}

