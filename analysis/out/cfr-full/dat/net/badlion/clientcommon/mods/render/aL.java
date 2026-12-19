/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WG;
import net.badlion.a.WJ;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.db;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.hooks.o;
import net.badlion.clientcommon.mods.render.aM;
import net.badlion.clientcommon.mods.render.aN;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableDouble;

public class aL
extends Ys {
    private static WG cbz;
    @aBP
    @aBX(bpW="3.9")
    private final gm toggleKeybinding = new gm();
    @aBP
    @aBX(bpW="3.13")
    private final MutableDouble brightness = new MutableDouble(100.0);
    @aBP
    private boolean toggled;
    private transient WJ cbA;

    public aL() {
        super(LC.cW("Fullbright"), LC.cW("Make game brighter by raising gamma value"), false, Yv.VISUAL);
        this.iconDimension = new aU(71, 81);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931780-Fullbright-Mod");
        this.names.add("Light");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        if (cbz == null) {
            cbz = db.minecraft.UM().aS(16, 16);
        }
        this.bex();
        this.cbA = db.minecraft.UM().a("fullbrightLightMap", cbz);
        this.offsetX = 1;
        super.init();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zp(LC.b("Toggle Key", new Object[0]), this.toggleKeybinding), new Zl(LC.b("Brightness", new Object[0]), new aM(this), this.brightness.floatValue(), 50.0f, 100.0f, 1.0f).ff("brightness")});
        return yO2.r(this);
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Fullbright", new Object[0]), LC.b("Toggle", new Object[0]), this.toggleKeybinding, new aN(this)));
    }

    @Override
    public void reset() {
        this.toggleKeybinding.reset();
        this.brightness.setValue(100.0);
        super.reset();
        this.toggled = this.isEnabled();
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        this.toggled = bl2;
    }

    @aBP
    public WJ getFullbrightLightmapTexture() {
        return this.cbA;
    }

    @aBP
    public boolean useFullbright() {
        return this.isEnabled() && this.toggled;
    }

    private void bex() {
        double d2 = this.brightness.doubleValue() / 100.0;
        Color color = Color.WHITE;
        color = new Color(Math.max((int)((double)color.getRed() * d2), 0), Math.max((int)((double)color.getGreen() * d2), 0), Math.max((int)((double)color.getBlue() * d2), 0), color.getAlpha());
        BufferedImage bufferedImage = new BufferedImage(16, 16, 1);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        graphics2D.setColor(Color.WHITE);
        graphics2D.fillRect(0, 0, 16, 16);
        GradientPaint gradientPaint = new GradientPaint(0.0f, 0.0f, color, 16.0f, 16.0f, Color.WHITE);
        graphics2D.setPaint(gradientPaint);
        graphics2D.fillRect(0, 0, 13, 15);
        graphics2D.setPaint(Color.WHITE);
        graphics2D.fillRect(11, 12, 5, 5);
        int[] nArray = cbz.aio();
        System.arraycopy(o.getPixelData(bufferedImage), 0, nArray, 0, 256);
        cbz.aip();
    }

    static /* synthetic */ MutableDouble a(aL aL2) {
        return aL2.brightness;
    }

    static /* synthetic */ void b(aL aL2) {
        aL2.bex();
    }

    static /* synthetic */ boolean c(aL aL2) {
        return aL2.toggled;
    }

    static /* synthetic */ boolean a(aL aL2, boolean bl2) {
        aL2.toggled = bl2;
        return aL2.toggled;
    }
}

