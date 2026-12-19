/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector2d
 *  org.joml.Vector2dc
 */
package net.badlion.a;

import java.nio.file.Path;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WF;
import net.badlion.a.XG;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.adT;
import net.badlion.a.aeC;
import net.badlion.a.aeG;
import net.badlion.a.aeI;
import net.badlion.a.aev;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.fI;
import net.badlion.a.fL;
import net.badlion.a.fT;
import net.badlion.a.fo;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.aK;
import net.badlion.clientcommon.util.p;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2d;
import org.joml.Vector2dc;

public class adU
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(adU.class);
    private transient aeG aXv;
    private transient aeC aXw;
    @aBP
    private a lodResolution = a.MEDIUM;
    @aBP
    private a cpuUtilization = a.MEDIUM;
    @aBP
    private MutableBoolean instancedRendering = new MutableBoolean(false);
    @aBP
    private MutableDouble renderDistance = new MutableDouble(64.0);
    @aBP
    private MutableBoolean smartFogDistance = new MutableBoolean(true);
    public transient Vector2dc aXx = new Vector2d();
    public final transient p aXy = new p(0.0, p.a.SIN_IN_OUT);

    public adU() {
        super(LC.cW("Better Chunks"), LC.cW("Allows Super High Render Distances"), false, Yv.VISUAL);
        this.names.add("Distant Horizons");
    }

    @Override
    protected String getIconPath() {
        return "blc/textures/mod/menu/icon/distanthorizons.png";
    }

    public static boolean aux() {
        adU adU2 = db.getInstance().getActiveModProfile().getDistantHorizons();
        return adU2.isEnabled() && adU2.auC();
    }

    public static boolean auy() {
        return adU.aux();
    }

    public static boolean auz() {
        return adU.aux();
    }

    public static float auA() {
        adU adU2 = db.getInstance().getActiveModProfile().getDistantHorizons();
        return adU2.auH() * 16 * 4;
    }

    public static float auB() {
        int n2 = db.minecraft.getGameSettings().agq();
        return n2 * 16 - Math.min(16, n2 * 2);
    }

    public static float aee() {
        return aK.bew().dq(adU.aef() * 4.0f / 5.0f);
    }

    public static float aef() {
        adU adU2 = db.getInstance().getActiveModProfile().getDistantHorizons();
        if (adU2.smartFogDistance.isFalse()) {
            return adU2.auH() * 16 - 16;
        }
        UP uP2 = db.minecraft.UP();
        float f2 = db.minecraft.UR().ake();
        Vector2d vector2d = new Vector2d(uP2.bV(f2), uP2.bX(f2));
        double d2 = vector2d.distance(adU2.aXx);
        return (float)Math.max(Math.max(0.0, adU2.aXy.getValue() - d2), (double)adU.auB());
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
        this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_DISCONNECT);
        adT.a(this.cpuUtilization);
        super.init();
    }

    @Override
    public void reset() {
        this.lodResolution = a.MEDIUM;
        this.cpuUtilization = a.MEDIUM;
        this.instancedRendering.setFalse();
        this.renderDistance.setValue(64.0);
        this.smartFogDistance.setTrue();
        adT.a(this.cpuUtilization);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Ze<a>(LC.b("LOD Resolution", new Object[0]), this.lodResolution, a.values(), a2 -> {
            this.lodResolution = a2;
        }, a::getName), new Ze<a>(LC.b("CPU Utilization", new Object[0]), this.cpuUtilization, a.values(), a2 -> {
            this.cpuUtilization = a2;
            adT.a(this.cpuUtilization);
        }, a::getName), new Zl(LC.b("Render Distance", new Object[0]), this.renderDistance, 16.0f, 512.0f, 16.0f));
        yO2.fg(LC.b("Fog", new Object[0])).a(new YN[]{new Zh(LC.b("Smart Fog Distance", new Object[0]), this.smartFogDistance)});
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.auC()) {
            if (this.aXw != null || this.aXv != null) {
                this.auD();
            }
            return;
        }
        if (event instanceof fT && this.aXv == null && this.aXw == null && this.auC()) {
            this.auF();
            this.auG();
        }
        if (event instanceof fT && this.aXw != null) {
            this.aXw.KO();
        }
        if (event instanceof eL && this.aXw != null) {
            this.aXw.a((eL)event);
        }
        if (event instanceof fo && ((fo)event).lb()) {
            this.auE();
            if (this.auC()) {
                this.auF();
                this.auG();
            }
        }
        if (event instanceof fI || event instanceof fL) {
            this.auE();
        }
        super.onEvent(event);
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (!bl2) {
            this.auD();
        }
    }

    private boolean auC() {
        return db.getInstance().fr().is1_20AndUp() && db.minecraft.Vt() && !WF.aif();
    }

    private void auD() {
        if (this.aXv != null) {
            try {
                this.aXv.close();
            }
            catch (Exception exception) {
                throw new RuntimeException(exception);
            }
            this.aXv = null;
        }
        this.auE();
    }

    private void auE() {
        this.aXy.d(0.0, 0L);
        if (this.aXw != null) {
            this.aXw.delete();
            this.aXw = null;
        }
    }

    private void auF() {
        if (db.minecraft.kA() == null) {
            return;
        }
        Path path = db.minecraft.kA().anm();
        if (this.aXv != null) {
            if (this.aXv.b(path)) {
                return;
            }
            this.auD();
        }
        try {
            this.aXv = new aeI(path);
        }
        catch (Exception exception) {
            LOGGER.throwing((Throwable)exception);
        }
    }

    private void auG() {
        if (this.aXw == null && this.aXv != null) {
            this.aXw = new aeC(this.aXv, this, this.auJ());
        }
    }

    public void a(aev aev2) {
        if (!this.auC()) {
            return;
        }
        if (!this.isEnabled()) {
            this.auD();
            return;
        }
        if (this.aXw != null) {
            this.aXw.b(aev2);
        }
    }

    public int auH() {
        return XG.O(this.renderDistance.getValue().intValue(), 0, 512);
    }

    public int auI() {
        return this.lodResolution.getQualityDropoff();
    }

    public boolean auJ() {
        return false;
    }

    public static boolean auK() {
        return false;
    }

    public static boolean auL() {
        return true;
    }

    public static enum a {
        POTATO(LC.cW("Potato"), 100, 0.0),
        LOW(LC.cW("Low"), 200, 0.25),
        MEDIUM(LC.cW("Medium"), 400, 0.5),
        HIGH(LC.cW("High"), 800, 0.8),
        CRAZY(LC.cW("Crazy"), 1400, 1.25);

        private final String name;
        private final int qualityDropoff;
        private final int concurrency;

        private a(String string2, int n3, double d2) {
            this.name = string2;
            this.qualityDropoff = n3;
            this.concurrency = (int)Math.max(1.0, (double)Runtime.getRuntime().availableProcessors() * d2);
        }

        public String getName() {
            return LC.translate(this.name, new Object[0]);
        }

        public int getQualityDropoff() {
            return this.qualityDropoff;
        }

        public int getConcurrency() {
            return this.concurrency;
        }
    }
}

