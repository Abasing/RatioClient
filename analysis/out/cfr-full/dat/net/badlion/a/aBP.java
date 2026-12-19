/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.OG;
import net.badlion.a.UP;
import net.badlion.a.Vw;
import net.badlion.a.Wx;
import net.badlion.a.Xw;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yc;
import net.badlion.a.Ys;
import net.badlion.a.Yt;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aEI;
import net.badlion.a.aHE;
import net.badlion.a.aHF;
import net.badlion.a.aHW;
import net.badlion.a.aHY;
import net.badlion.a.abQ;
import net.badlion.a.abR;
import net.badlion.a.db;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.bm;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;

@aBX(bpW="3.11.1")
public class abP
extends Ys
implements Yt {
    private static final Logger LOGGER = LogManager.getLogger(abP.class);
    private static final Map<UUID, b> aUZ = new ConcurrentHashMap<UUID, b>();
    private static final List<b> aqj = new ArrayList<b>();
    private static final Map<UUID, Long> aVa = new ConcurrentHashMap<UUID, Long>();
    private static final Map<UUID, Long> aVb = new ConcurrentHashMap<UUID, Long>();
    @aBP
    @aBX(bpW="3.11.1")
    private final MutableDouble iconSize = new MutableDouble(1.0);
    @aBP
    @aBX(bpW="3.11.1")
    private final MutableBoolean hideWhenNear = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.11.1")
    private final MutableBoolean showDistance = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.11.1")
    private final MutableBoolean showFadeAnimation = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.11.1")
    private final MutableDouble animationFadeSpeedSeconds = new MutableDouble(0.5);
    private transient String textureKey;
    private transient Yc aVc = null;
    private final transient Function<aHF, Float> aVd = new abQ(this);
    private final transient Runnable aVe = () -> {
        for (b b2 : aqj) {
            Vw vw2 = db.minecraft.getRenderManager();
            int n2 = (int)(255.0f * b2.getOpacity()) + 10;
            if (n2 <= 50) continue;
            aBS aBS2 = db.getInstance().fr();
            UP uP2 = this.r(b2.ase());
            n2 = Math.min(n2, 255);
            int n3 = W.S(n2, 255, 255, 255);
            double d2 = this.a(b2);
            String string = (int)d2 + "M";
            int n4 = db.minecraft.UO().cq(string);
            int n5 = n4 / 2;
            double d3 = b2.getX() - vw2.acs();
            double d4 = b2.getY() - vw2.act() - 3.0;
            double d5 = b2.lg() - vw2.acu();
            double d6 = 0.5 + aEI.a(d4, aBS2, uP2);
            db.iW.aes();
            aEI.a(d3, uP2 == null ? 0.0 : d6, d5, aBS2);
            db.minecraft.UO().dD(true);
            db.minecraft.UO().a(string, (float)(-n5), uP2 == null ? -2.0f : 0.0f, n3, true, 0);
            db.minecraft.UO().dD(false);
            db.iW.aea();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.aet();
        }
    };

    public abP() {
        super(LC.cW("Team Marker"), LC.cW("See where your BLC Party teammates are."), false, new Yv[0]);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER_LAST);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
    }

    @Override
    public void reset() {
        super.reset();
        this.iconSize.setValue(1.0);
        this.hideWhenNear.setValue(true);
        this.showDistance.setValue(true);
        this.showFadeAnimation.setValue(true);
        this.animationFadeSpeedSeconds.setValue(0.5);
        this.refreshSettingsPage();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        yQ2.a(new Zl(LC.b("Icon Size", new Object[0]), this.iconSize, 0.5f, 2.0f, 0.1f), new Zh(LC.b("Hide when in sight", new Object[0]), this.hideWhenNear), new Zh(LC.b("Show distance above team markers", new Object[0]), this.showDistance), new Zh(LC.b("Show marker fading animation", new Object[0]), this.showFadeAnimation, mutableBoolean -> this.refreshSettingsPage()));
        if (this.showFadeAnimation.booleanValue()) {
            yQ2.a((YN<?, ?>)new Zl(LC.b("Fading animation speed (seconds)", new Object[0]), this.animationFadeSpeedSeconds, 0.25f, 1.0f, 0.05f));
        }
        return yO2.r(this);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        if (event.getEventType() == net.badlion.clientcommon.event.a.WORLD_RENDER) {
            object2 = aUZ;
            synchronized (object2) {
                for (b b2 : aUZ.values()) {
                    b2.setOpacity(this.s(b2.ase()));
                    object = this.r(b2.ase());
                    if (object != null && (!this.hideWhenNear.booleanValue() || !this.h((UP)object))) continue;
                    aqj.remove(b2);
                }
                aHE.a(aqj, false, 1.0f, this.aVd, this.showDistance.booleanValue() ? this.aVe : null);
                aqj.clear();
            }
        }
        if (event.getEventType() == net.badlion.clientcommon.event.a.WORLD_RENDER_LAST) {
            object2 = aUZ;
            synchronized (object2) {
                for (b b2 : aUZ.values()) {
                    if (!b2.asf()) {
                        object = aVb.get(b2.ase());
                        if (object == null) {
                            aVb.put(b2.ase(), System.currentTimeMillis());
                        } else if ((Long)object == -1L) continue;
                    }
                    aqj.add(b2);
                }
            }
        }
        if (event.getEventType() == net.badlion.clientcommon.event.a.SERVER_DISCONNECT) {
            this.aqV();
        }
        if (event.getEventType() == net.badlion.clientcommon.event.a.TICK_EVENT && this.aVc != (object2 = db.minecraft.kA())) {
            this.aqV();
            this.aVc = object2;
        }
        if (event.getEventType() == net.badlion.clientcommon.event.a.WORLD_SWITCH) {
            abP.asd();
        }
    }

    private UP r(UUID uUID) {
        for (UP uP2 : db.minecraft.kA().ang()) {
            if (!uP2.WI().equals(uUID)) continue;
            return uP2;
        }
        return null;
    }

    private boolean h(UP uP2) {
        UP uP3 = db.minecraft.UP();
        Xw xw2 = db.minecraft.kA().a((Vector3dc)new Vector3d(uP3.lO(), uP3.lP() + (double)(uP3.getHeight() * 0.85f), uP3.lQ()), (Vector3dc)new Vector3d(uP2.lO(), uP2.lP() + (double)(uP2.getHeight() * 0.85f), uP2.lQ()));
        return xw2 == null || xw2.ajU() != Xw.a.BLOCK;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(UUID uUID, double d2, double d3, double d4) {
        Map<UUID, b> map = aUZ;
        synchronized (map) {
            b b2 = aUZ.get(uUID);
            if (b2 != null) {
                aBS aBS2 = db.getInstance().fr();
                UP uP2 = this.r(uUID);
                double d5 = aEI.a(d3, aBS2, uP2);
                b2.G(d2, d5, d4);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(UUID uUID, String string, aHW aHW2) {
        if (uUID.equals(Launch.BADLION_UUID)) {
            return;
        }
        Map<UUID, b> map = aUZ;
        synchronized (map) {
            a a2;
            try {
                a2 = (a)db.iR.fromJson(string, a.class);
            }
            catch (Exception exception) {
                LOGGER.info("Party member version mismatch!");
                LOGGER.catching((Throwable)exception);
                return;
            }
            uUID = a2.aVg;
            b b2 = aUZ.get(uUID);
            Vector3d vector3d = a2.aVh;
            if (b2 == null) {
                aUZ.put(uUID, new b(uUID, vector3d, new U(aHW2.getColor())));
                aVa.put(uUID, System.currentTimeMillis());
            } else {
                b2.b(vector3d);
            }
        }
    }

    public static void asd() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        OG oG2 = db.getInstance().fl();
        Vector3d vector3d = uP2.Zm();
        vector3d.add(0.0, 2.5, 0.0);
        a a2 = new a(uP2.WI(), vector3d);
        oG2.Rx().a(oG2.Rv(), new aHY("team-marker-position", db.iR.toJson((Object)a2)));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void h(JsonObject jsonObject) {
        JsonElement jsonElement = jsonObject.get("locations");
        if (jsonElement == null) {
            return;
        }
        List list = (List)db.iR.fromJson(jsonElement, new abR(this).getType());
        Map<UUID, b> map = aUZ;
        synchronized (map) {
            aUZ.clear();
            for (bm.b b2 : list) {
                aUZ.put(b2.getUuid(), new b(b2.getUuid(), b2.getX(), b2.getY(), b2.lg(), new U(b2.getColor())));
                aVa.put(b2.getUuid(), System.currentTimeMillis());
            }
        }
    }

    @Override
    public void anD() {
        this.aqV();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aqV() {
        Map<UUID, b> map = aUZ;
        synchronized (map) {
            aUZ.clear();
            aqj.clear();
            aVa.clear();
            aVb.clear();
        }
    }

    private double a(b b2) {
        Vw vw2 = db.minecraft.getRenderManager();
        double d2 = b2.getX() - vw2.acs();
        double d3 = b2.getY() - vw2.act();
        double d4 = b2.lg() - vw2.acu();
        return Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
    }

    private double b(b b2) {
        double d2;
        UP uP2 = this.r(b2.ase());
        if (uP2 == null) {
            return 0.0;
        }
        aBS aBS2 = db.getInstance().fr();
        Wx wx2 = uP2.YV().dr(2);
        if (wx2 != null && (d2 = aBS2.is1_14AndUp() ? db.minecraft.getRenderManager().g(uP2) : uP2.f(db.minecraft.Vj())) < 100.0) {
            return 0.27;
        }
        return 0.0;
    }

    public float s(UUID uUID) {
        float f2 = 1.0f;
        long l2 = (long)(this.animationFadeSpeedSeconds.doubleValue() * 1000.0);
        boolean bl2 = true;
        Long l3 = aVb.get(uUID);
        if (l3 != null) {
            bl2 = false;
            if (l3 == -1L) {
                f2 = 0.0f;
            }
        } else {
            l3 = aVa.get(uUID);
            if (l3 == null || l3 > l2) {
                aVa.remove(uUID);
                return f2;
            }
        }
        if (!this.showFadeAnimation.booleanValue()) {
            return !bl2 ? 0.0f : f2;
        }
        long l4 = System.currentTimeMillis();
        long l5 = l4 - l3;
        if (l5 < l2) {
            f2 = (float)l5 / (float)l2;
            if (!bl2) {
                f2 = 1.0f - f2;
            }
        } else if (!bl2) {
            aVb.remove(uUID);
            aUZ.remove(uUID);
        }
        return f2;
    }

    static /* synthetic */ double a(abP abP2, b b2) {
        return abP2.a(b2);
    }

    static /* synthetic */ MutableDouble a(abP abP2) {
        return abP2.iconSize;
    }

    private class b
    extends aHF {
        private final UUID aVi;
        private long tL;
        private float opacity;

        public b(UUID uUID, Vector3d vector3d, U u2) {
            this(uUID, vector3d.x, vector3d.y, vector3d.z, u2);
        }

        public b(UUID uUID, double d2, double d3, double d4, U u2) {
            super(d2, d3, d4, u2);
            this.tL = System.currentTimeMillis();
            this.opacity = 1.0f;
            this.aVi = uUID;
        }

        public UUID ase() {
            return this.aVi;
        }

        @Override
        public void cM(float f2) {
            super.cM(this.opacity);
        }

        @Override
        public String getTexture() {
            if (abP.this.textureKey == null) {
                abP.this.textureKey = db.jl.ad("team-view-icon", "blc/textures/mod/marker/teammate.png");
            }
            return abP.this.textureKey;
        }

        @Override
        public void b(Vector3d vector3d) {
            super.b(vector3d);
            this.tL = System.currentTimeMillis();
        }

        @Override
        public void G(double d2, double d3, double d4) {
            super.G(d2, d3, d4);
            this.tL = System.currentTimeMillis();
        }

        public boolean asf() {
            return System.currentTimeMillis() - this.tL < 5000L;
        }

        public void setOpacity(float f2) {
            this.opacity = f2;
        }

        public float getOpacity() {
            return this.opacity;
        }
    }

    private static class a {
        public final UUID aVg;
        public final Vector3d aVh;

        public a(UUID uUID, Vector3d vector3d) {
            this.aVg = uUID;
            this.aVh = vector3d;
        }
    }
}

