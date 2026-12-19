/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.UY;
import net.badlion.a.Vg;
import net.badlion.a.Vj;
import net.badlion.a.WJ;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cb;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class cM
extends Ys {
    private final transient WJ cex = db.jd.dY("blc/textures/gui/armourprotection.png");
    @aBP
    private aCN labelColor = new aCN(-1);
    @aBX(bpW="4.4.1")
    @aBP
    private aCN toughnessColor = new aCN(-1);
    @aBP
    private MutableBoolean fancyFont = new MutableBoolean(false);
    @aBP
    private a selected = a.BOTTOM_LEFT;
    @aBX(bpW="4.4.1")
    @aBP
    private final MutableBoolean showToughness = new MutableBoolean(false);
    private final transient MutableInt renderStringId = new MutableInt(-1);

    public cM() {
        super(LC.cW("Protection"), LC.cW("Display amount of protection your armor provides"), false, new Yv[0]);
        this.iconDimension = new aU(74, 82);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931060-Protection-Mod");
    }

    @Override
    public void reset() {
        this.selected = a.BOTTOM_LEFT;
        this.labelColor = new aCN(-1);
        this.toughnessColor = new aCN(-1);
        this.fancyFont.setValue(false);
        this.showToughness.setFalse();
        super.reset();
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.offsetX = -2;
        super.init();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Ze<a>(LC.b("Location", new Object[0]), this.selected, a.values(), a2 -> {
            this.selected = a2;
        }, a::getDisplay), db.eX() ? null : new Zh(LC.b("Badlion Font", new Object[0]), this.fancyFont), new Zh(LC.b("Show Armor Toughness", new Object[0]), this.showToughness));
        yO2.a(YJ.COLOR).a(new Zj(LC.b("Text", new Object[0]), this.labelColor), new Zj(LC.b("Toughness", new Object[0]), this.toughnessColor));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.labelColor.awq();
            this.toughnessColor.awq();
        }
        super.onEvent(event);
    }

    public void render(int n2, int n3) {
        boolean bl2;
        if (!this.isEnabled()) {
            return;
        }
        if (this.gameInstance.US() == null || !this.gameInstance.US().afJ().isInventoryType()) {
            return;
        }
        int n4 = this.selected == a.BOTTOM_RIGHT ? n2 - 75 : 15;
        int n5 = n3 - 60;
        db.iW.adZ();
        db.jl.a(this.cex);
        db.iY.c(n4, n5, 0.0f, 0.0f, 19, 21, 19.5f, 21.5f);
        String string = this.bgp() + "%";
        float f2 = this.Zy();
        String string2 = "+" + f2;
        boolean bl3 = bl2 = db.eX() ? db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getLiteFancyFont().isTrue() : this.fancyFont.isTrue();
        if (!bl2) {
            this.gameInstance.UO().a(string, n4 + 23, n5 + 5, this.labelColor, false, false);
            if (this.showToughness.isTrue() && f2 > 0.0f) {
                this.gameInstance.UO().a(string2, n4 + 23, n5 + 15, this.toughnessColor, false, false);
            }
        } else {
            float f3 = 2.0f * (float)new cb().getScaleFactor();
            aF.glPushMatrix();
            aF.glScalef(1.0f / f3, 1.0f / f3, 1.0f);
            int n6 = this.labelColor.Ay().getRed();
            int n7 = this.labelColor.Ay().getGreen();
            int n8 = this.labelColor.Ay().getBlue();
            int n9 = this.labelColor.Ay().getAlpha();
            db.customFontManager.a(null, MT.OPEN_SANS_SEMIBOLD, (float)(n4 + 23) * f3, (float)(n5 + 5) * f3, 11.0f * f3, string, n6, n7, n8, n9);
            if (this.showToughness.isTrue() && f2 > 0.0f) {
                n6 = this.toughnessColor.Ay().getRed();
                n7 = this.toughnessColor.Ay().getGreen();
                n8 = this.toughnessColor.Ay().getBlue();
                n9 = this.toughnessColor.Ay().getAlpha();
                db.customFontManager.a(null, MT.OPEN_SANS_SEMIBOLD, (float)(n4 + 23) * f3, (float)(n5 + 15) * f3, 9.0f * f3, string2, n6, n7, n8, n9);
            }
            aF.glPopMatrix();
        }
        db.iW.aea();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private float Zy() {
        UP uP2 = this.gameInstance.UP();
        if (uP2 == null) {
            return 0.0f;
        }
        return uP2.Zy();
    }

    private double bgp() {
        UP uP2 = this.gameInstance.UP();
        if (uP2 == null) {
            return 0.0;
        }
        int n2 = uP2.YI() * 4;
        int n3 = 0;
        Vj vj2 = this.gameInstance.Ve().acm();
        if (uP2.a(vj2)) {
            n3 = Math.min(5, uP2.b(vj2).ajZ() + 1) * 5;
        }
        double d2 = (100.0 - (double)n2) * ((double)n3 / 25.0);
        int n4 = 0;
        for (int i2 = 0; i2 < 4; ++i2) {
            Vg vg2 = uP2.YF().cS(i2);
            if (vg2.isEmpty()) continue;
            n4 += vg2.b(UY.PROTECTION);
        }
        double d3 = (100.0 - (double)n2 - d2) * ((double)n4 / 25.0);
        return (double)Math.round(((double)n2 + d3 + d2) * 100.0) / 100.0;
    }

    private static enum a {
        BOTTOM_LEFT(LC.cW("Bottom Left")),
        BOTTOM_RIGHT(LC.cW("Bottom Right"));

        private final String display;

        private a(String string2) {
            this.display = string2;
        }

        public String getDisplay() {
            return LC.translate(this.display, new Object[0]);
        }
    }
}

