/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VZ;
import net.badlion.a.XH;
import net.badlion.a.Xk;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yc;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aBu;
import net.badlion.a.aCN;
import net.badlion.a.avN;
import net.badlion.a.avO;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fg;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class avM
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(avM.class);
    @aBP
    private final MutableDouble lightSensitivity = new MutableDouble(db.getInstance().fr().is1_18AndUp() ? 0.0 : 7.0);
    @aBP
    private final MutableDouble reach = new MutableDouble(3.0);
    @aBP
    private final MutableDouble lineWidth = new MutableDouble(1.0);
    @aBP
    private aCN redColor = new aCN(-65536);
    @aBP
    private aCN yellowColor = new aCN(-256);
    @aBP
    private final MutableBoolean checkWater = new MutableBoolean(false);
    @aBP
    private final MutableBoolean checkSkylight = new MutableBoolean(true);
    @aBP
    private final MutableBoolean checkBiome = new MutableBoolean(false);
    @aBP
    private final Xv.a renderKey = Xv.a.KEY_UNKNOWN;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private final gm renderKeybind = new gm();
    private final transient AtomicBoolean ciP = new AtomicBoolean(false);
    private final transient AtomicReference<ArrayList<b>> ciQ = new AtomicReference(new ArrayList());
    private final transient ExecutorService ciR = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Light Overlay").setDaemon(true).build());
    private transient boolean bBj = false;

    public avM() {
        super(LC.cW("Light Overlay"), LC.cW("Display Potential Mob Spawn Positions"), false, new Yv[0]);
        this.iconDimension = new aU(88, 78);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.HIGHLIGHT_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        super.init();
    }

    @Override
    public void reset() {
        this.reach.setValue((Number)this.reach);
        this.lightSensitivity.setValue(7.0);
        this.lineWidth.setValue(1.0);
        this.reach.setValue(3.0);
        this.redColor = new aCN(-65536);
        this.yellowColor = new aCN(-256);
        this.checkWater.setValue(false);
        this.checkSkylight.setValue(true);
        this.checkBiome.setValue(false);
        this.renderKeybind.reset();
        super.reset();
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.renderKeybind.b(this.renderKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.cW("Light Overlay"), LC.cW("Enable Light Overlay"), this.renderKeybind, new avN(this)));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        String string = db.getInstance().fr().is1_18AndUp() ? LC.b("Since 1.18 mobs only spawn on block light level 0!", new Object[0]) : null;
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Check Water", new Object[0]), this.checkWater), new Zh(LC.b("Sky-level Check", new Object[0]), this.checkSkylight), new Zh(LC.b("Check Biome", new Object[0]), LC.b("Only displays the overlay if the biome can spawn hostile mobs.", new Object[0]), this.checkBiome), new Zp(LC.b("Render Keybind", new Object[0]), this.renderKeybind), new Zl(LC.b("Light Sensitivity", new Object[0]), string, this.lightSensitivity, 0.0f, 12.0f, 1.0f), new Zl(LC.b("Cross Thickness", new Object[0]), this.lineWidth, 1.0f, 10.0f, 0.5f), new Zl(LC.b("Cross Reach", new Object[0]), this.reach, 1.0f, 10.0f, 1.0f));
        yO2.a(YJ.COLOR).a(new Zj(LC.b("Ceiling Cross Color", new Object[0]), this.redColor), new Zj(LC.b("Sky Cross Color", new Object[0]), this.yellowColor));
        this.yellowColor.init();
        this.redColor.init();
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled() || !this.bBj) {
            return;
        }
        if (event instanceof fC) {
            this.redColor.awq();
            this.yellowColor.awq();
        } else if (event instanceof fT) {
            if (this.ciP.compareAndSet(false, true)) {
                this.ciR.submit(new avO(this));
            }
        } else if (event instanceof fg) {
            this.render();
        }
        super.onEvent(event);
    }

    public void render() {
        VZ vZ2 = db.jb;
        GL11.glEnable((int)2848);
        vZ2.p(this.lineWidth.doubleValue());
        vZ2.m(1, true);
        for (b b2 : this.ciQ.get()) {
            this.a(vZ2, b2.x, b2.y, b2.z, b2.ciT == a.BLOCK_LIGHT ? this.redColor : this.yellowColor);
        }
        vZ2.RH();
        GL11.glDisable((int)2848);
    }

    private void a(VZ vZ2, int n2, int n3, int n4, aCN aCN2) {
        int n5 = aCN2.Z(n2 * 10, n3 * 10);
        int n6 = n5 >> 16 & 0xFF;
        int n7 = n5 >> 8 & 0xFF;
        int n8 = n5 & 0xFF;
        float f2 = aCN2.getAlpha();
        Vector3dc vector3dc = db.ja.afe();
        float f3 = (float)vector3dc.x();
        float f4 = (float)(vector3dc.y() - (double)0.005f);
        float f5 = (float)vector3dc.z();
        vZ2.a((float)n2 - f3, (float)n3 - f4, (float)n4 - f5, (float)(n2 + 1) - f3, (float)n3 - f4, (float)(n4 + 1) - f5, (float)n6 / 255.0f, (float)n7 / 255.0f, (float)n8 / 255.0f, f2);
        vZ2.a((float)(n2 + 1) - f3, (float)n3 - f4, (float)n4 - f5, (float)n2 - f3, (float)n3 - f4, (float)(n4 + 1) - f5, (float)n6 / 255.0f, (float)n7 / 255.0f, (float)n8 / 255.0f, f2);
    }

    private void bjx() {
        Yc yc2 = db.minecraft.kA();
        UP uP2 = db.minecraft.UP();
        if (yc2 == null || uP2 == null) {
            return;
        }
        ArrayList<b> arrayList = new ArrayList<b>(this.ciQ.get().size());
        int n2 = this.reach.intValue();
        XH xH2 = new XH();
        int n3 = (int)Math.floor(uP2.lO());
        int n4 = (int)Math.floor(uP2.lP());
        int n5 = (int)Math.floor(uP2.lQ());
        for (int i2 = n3 - n2; i2 <= n3 + n2; ++i2) {
            for (int i3 = n4 - n2; i3 <= n4 + n2; ++i3) {
                for (int i4 = n5 - n2; i4 <= n5 + n2; ++i4) {
                    xH2.Q(i2, i3, i4);
                    a a2 = yc2.a(xH2, this.checkWater.booleanValue(), this.checkSkylight.getValue(), this.checkBiome.booleanValue(), this.lightSensitivity.intValue());
                    if (a2 == a.NONE) continue;
                    arrayList.add(new b(xH2, a2));
                }
            }
        }
        this.ciQ.set(arrayList);
    }

    private boolean bjy() {
        if (this.isEnabled()) {
            this.bBj = !this.bBj;
            return true;
        }
        return false;
    }

    static /* synthetic */ boolean a(avM avM2) {
        return avM2.bjy();
    }

    static /* synthetic */ void b(avM avM2) {
        avM2.bjx();
    }

    static /* synthetic */ Logger LC() {
        return LOGGER;
    }

    static /* synthetic */ AtomicBoolean c(avM avM2) {
        return avM2.ciP;
    }

    private static class b {
        public final int x;
        public final int y;
        public final int z;
        public final a ciT;

        public b(Xk xk2, a a2) {
            this.x = xk2.getX();
            this.y = xk2.getY();
            this.z = xk2.getZ();
            this.ciT = a2;
        }
    }

    public static enum a {
        SKY_LIGHT,
        BLOCK_LIGHT,
        NONE;

    }
}

