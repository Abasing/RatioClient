/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aat
 *  bgr$b
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  jy
 *  org.joml.Matrix4f
 *  org.joml.Vector4f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  wo
 *  yj
 *  yo
 */
package net.badlion.a;

import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.WJ;
import net.badlion.a.aNH;
import net.badlion.a.aQl;
import net.badlion.a.ahX;
import net.badlion.a.ais;
import net.badlion.a.ap;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.ej;
import net.badlion.a.el;
import net.badlion.a.em;
import net.badlion.a.eq;
import net.badlion.a.ew;
import net.badlion.a.ex;
import net.badlion.a.ey;
import net.badlion.a.ez;
import net.badlion.a.fF;
import net.badlion.a.p;
import net.badlion.a.r;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.type.cosmetics.response.g;
import net.badlion.clientcommon.util.aF;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class o {
    public static final FloatBuffer cg = BufferUtils.createFloatBuffer((int)16);
    private static final Map<String, WJ> ch = Maps.newHashMap();
    private static final jy ci = new jy("textures/misc/enchanted_item_glint.png");
    private static final jy cj = new jy("blc/textures/enchanted_item_glint_colored.png");
    public static final float[] ck = new float[16];
    public static pr cl = null;
    public el cm;
    public ew cn;
    public Emote co;
    public int cp;
    public List<Runnable> cq = new ArrayList<Runnable>();
    public ex cr;
    public boolean cs = false;
    private final ave mc;
    private double ct;
    private double cu;
    private double cv;
    private int counter = 0;
    private boolean cw;
    private boolean cx = false;
    private long cy = -1L;
    private long cz = -1L;
    private final Vector4f cA = new Vector4f();
    private final Matrix4f cB = new Matrix4f();
    private final r cC;
    private final p cD;
    public zx cE = null;
    public float cF = 0.0f;
    public boolean cG = true;
    private float cH;
    private float cI;
    private float cJ;

    public o(el el2, ex ex2) {
        this.cm = el2;
        this.cr = new ex();
        this.cr.a(ex2);
        this.mc = ave.A();
        this.cC = new r(this);
        this.cD = new p(this);
    }

    public Vector4f a(pr pr2, eB eB2, float f2, float f3, float f4, float f5) {
        float f6 = (float)Math.PI;
        this.cA.set(f2, f3, f4, 1.0f);
        eB2.pM.transform(this.cA);
        this.cB.identity();
        this.cB.rotateY((180.0f - pr2.aI + 180.0f) / 180.0f * (float)Math.PI);
        this.cB.transform(this.cA);
        this.cA.mul(this.cr.scale);
        float f7 = (float)(pr2.P + (pr2.s - pr2.P) * (double)f5);
        float f8 = (float)(pr2.Q + (pr2.t - pr2.Q) * (double)f5);
        float f9 = (float)(pr2.R + (pr2.u - pr2.R) * (double)f5);
        this.cA.x += f7;
        this.cA.y += f8;
        this.cA.z += f9;
        return this.cA;
    }

    public boolean a(bet bet2, bln bln2, double d2, double d3, double d4, float f2, boolean bl2) {
        if (bet2.equals(cl)) {
            return false;
        }
        if (db.getInstance().fC().ayv() && bet2 instanceof ahX) {
            return true;
        }
        if (!db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
            return false;
        }
        if (this.cB()) {
            Object object;
            Wrapper.getInstance().getActiveModProfile().passEvent(new fF(bet2.getBadlionEntity(), d2, d3, d4));
            eq eq2 = this.cr.meshes.get("body");
            if (eq2 != null) {
                object = bet2.i();
                eq eq3 = this.cr.meshes.get("headwear");
                eq eq4 = this.cr.meshes.get("bodywear");
                eq eq5 = this.cr.meshes.get("left_armwear");
                eq eq6 = this.cr.meshes.get("left_legwear");
                eq eq7 = this.cr.meshes.get("right_armwear");
                eq eq8 = this.cr.meshes.get("right_legwear");
                if (eq2.texture == null || !object.b().equals(eq2.texture.ait()) || !object.a().equals(eq2.texture.ais())) {
                    eq3.texture = eq2.texture = db.jd.dY(object.toString());
                    eq4.texture = eq2.texture;
                    eq5.texture = eq2.texture;
                    eq6.texture = eq2.texture;
                    eq7.texture = eq2.texture;
                    eq8.texture = eq2.texture;
                }
                eq3.visible = bet2.a(wo.g);
                eq4.visible = bet2.a(wo.b);
                eq5.visible = bet2.a(wo.c);
                eq6.visible = bet2.a(wo.e);
                eq7.visible = bet2.a(wo.d);
                eq8.visible = bet2.a(wo.f);
                if (!bet2.ax()) {
                    eq8.alpha = 1.0f;
                    eq7.alpha = 1.0f;
                    eq6.alpha = 1.0f;
                    eq5.alpha = 1.0f;
                    eq4.alpha = 1.0f;
                    eq3.alpha = 1.0f;
                    eq2.alpha = 1.0f;
                    eq2.visible = true;
                } else if (!bet2.f(ave.A().h)) {
                    eq8.alpha = 0.15f;
                    eq7.alpha = 0.15f;
                    eq6.alpha = 0.15f;
                    eq5.alpha = 0.15f;
                    eq4.alpha = 0.15f;
                    eq3.alpha = 0.15f;
                    eq2.alpha = 0.15f;
                    eq2.visible = true;
                } else {
                    eq8.visible = false;
                    eq7.visible = false;
                    eq6.visible = false;
                    eq5.visible = false;
                    eq4.visible = false;
                    eq3.visible = false;
                    eq2.visible = false;
                }
                if (!this.cw && !bet2.l().equals("default")) {
                    this.cm = db.getInstance().fk().oQ;
                    this.cr.a(db.getInstance().fk().oS);
                    if (this.co != null) {
                        this.co.startAnimation(this.cC);
                    }
                    this.cw = true;
                }
            }
            object = this.cm.oY.qb.get("Armature");
            this.a(bet2, bln2, (eA)object, d2, d3, d4, f2);
            if (bl2) {
                bln2.b(bet2, d2, d3, d4);
            }
            if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().getValue().booleanValue()) {
                ap.d(bet2, f2);
            }
        }
        return this.cB();
    }

    public void a(bet bet2, bln bln2, eA eA2, double d2, double d3, double d4, float f2) {
        if (this.cm != null && this.cm.oZ.size() > 0) {
            float f3 = bet2.aJ + (bet2.aI - bet2.aJ) * f2;
            float f4 = this.cr.scale;
            aF.glPushMatrix();
            aF.glTranslated(d2, d3, d4);
            aF.glScalef(f4, f4, f4);
            aF.glRotatef(180.0f - (f3 - 180.0f), 0.0f, 1.0f, 0.0f);
            if (ais.s(bet2.getBadlionEntity())) {
                float f5 = ais.t(bet2.getBadlionEntity());
                aF.glScalef(f5, f5, f5);
            }
            this.a(bln2, bet2, eA2, f3, f2);
            if (this.co != null && !ave.A().V()) {
                int n2 = (int)this.cn.u(0.0f);
                this.co.progressAnimation(this.cC, eA2, n2, f2);
            }
            aF.glPopMatrix();
        }
    }

    private void a(bln bln2, bet bet2, eA eA2, float f2, float f3) {
        Object object;
        db.iW.adT();
        db.iW.adZ();
        db.iW.aW(770, 771);
        for (eA object2 : this.cm.oY.qb.values()) {
            if (!object2.enabled) continue;
            for (eB eB2 : object2.pG) {
                eB2.reset();
            }
            object = object2.pF.get(this.cr.head);
            if (object != null) {
                float f4 = bet2.aL + (bet2.aK - bet2.aL) * f3;
                float f5 = bet2.B + (bet2.z - bet2.B) * f3;
                f4 = (f2 - f4) / 180.0f * (float)Math.PI;
                ((eB)object).pA = f5 = f5 / 180.0f * (float)Math.PI;
                ((eB)object).pB = f4;
            }
            if (this.cn != null) {
                this.cn.a(object2, f3);
            }
            for (eB eB3 : object2.pG) {
                object2.pH[eB3.index] = eB3.kh();
            }
        }
        for (em em2 : this.cm.oZ) {
            if (!em2.pc.enabled || (object = this.cr.meshes.get(em2.name)) != null && !((eq)object).visible) continue;
            em2.jX();
        }
        GL11.glEnable((int)32826);
        this.e(bet2, f3);
        GL11.glDisable((int)32826);
        if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideHeldItemsInEmotes().booleanValue()) {
            this.a((pr)bet2, eA2);
        }
        this.a((pr)bet2, eA2.pF.get(this.cr.head));
        db.iW.aea();
        db.iW.adS();
        ap.renderCosmetic(bln2, bet2, 0.0f, 0.0f, f3, 0.0f, 0.0f, 0.0f, 0.0625f, this.cD);
    }

    private void e(pr pr2, float f2) {
        eq eq2 = this.cr.meshes.get("armor_helmet");
        eq eq3 = this.cr.meshes.get("armor_chest");
        eq eq4 = this.cr.meshes.get("armor_leggings");
        eq eq5 = this.cr.meshes.get("armor_feet");
        if (eq2 != null) {
            this.a(eq2, pr2, 4);
        }
        if (eq3 != null) {
            this.a(eq3, pr2, 3);
        }
        if (eq4 != null) {
            this.a(eq4, pr2, 2);
        }
        if (eq5 != null) {
            this.a(eq5, pr2, 1);
        }
        for (em em2 : this.cm.oZ) {
            if (!em2.pc.enabled) continue;
            em2.a(this.cr.meshes.get(em2.name));
        }
        for (em em2 : this.cm.oZ) {
            if (!em2.name.startsWith("armor_")) continue;
            zx zx2 = null;
            switch (em2.name) {
                case "armor_helmet": {
                    zx2 = pr2.p(4);
                    break;
                }
                case "armor_chest": {
                    zx2 = pr2.p(3);
                    break;
                }
                case "armor_leggings": {
                    zx2 = pr2.p(2);
                    break;
                }
                case "armor_feet": {
                    zx2 = pr2.p(1);
                }
            }
            if (zx2 == null || !(zx2.b() instanceof yj) || !zx2.w()) continue;
            this.a(em2, (float)pr2.W + f2);
        }
    }

    private void a(em em2, float f2) {
        eq eq2 = new eq();
        float f3 = f2 - this.cJ;
        float f4 = 0.05f;
        this.cH += f4 * f3 / 5.0f;
        this.cI += f4 * f3;
        if (this.cH > 5.0f) {
            this.cH = 0.0f;
        }
        if (this.cI > 5.0f) {
            this.cI = 0.0f;
        }
        this.cJ = f2;
        eq2.pq = true;
        eq2.texture = new aQl(cj);
        eq2.cH = this.cH;
        eq2.cI = this.cI;
        bfl.c(514);
        bfl.a(false);
        db.iW.adW();
        bfl.l();
        bfl.b(768, 769);
        em2.a(eq2);
        bfl.b(1, 0);
        bfl.k();
        db.iW.adV();
        bfl.a(true);
        bfl.c(515);
    }

    private void a(eq eq2, pr pr2, int n2) {
        zx zx2;
        boolean bl2 = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideArmorInEmotes().getValue();
        zx zx3 = zx2 = bl2 ? null : pr2.p(n2);
        if (zx2 != null && zx2.b() instanceof yj) {
            yj yj2 = (yj)zx2.b();
            eq2.visible = true;
            eq2.texture = this.b(yj2, this.t(n2));
            eq2.po = this.c(yj2, this.t(n2));
            eq2.color = yj2.b(zx2);
        } else {
            eq2.visible = false;
            eq2.color = -1;
        }
    }

    private boolean t(int n2) {
        return n2 == 2;
    }

    private WJ b(yj yj2, boolean bl2) {
        String string = String.format(Locale.ROOT, "textures/models/armor/%s_layer_%d.png", yj2.x_().c(), bl2 ? 2 : 1);
        WJ wJ2 = ch.get(string);
        if (wJ2 == null) {
            wJ2 = db.jd.dY(string);
            ch.put(string, wJ2);
        }
        return wJ2;
    }

    private WJ c(yj yj2, boolean bl2) {
        if (!yj2.x_().c().equals("leather")) {
            return null;
        }
        String string = String.format(Locale.ROOT, "textures/models/armor/leather_layer_%d_overlay.png", bl2 ? 2 : 1);
        WJ wJ2 = ch.get(string);
        if (wJ2 == null) {
            wJ2 = db.jd.dY(string);
            ch.put(string, wJ2);
        }
        return wJ2;
    }

    private void a(pr pr2, eB eB2) {
        zw zw2;
        zx zx2 = pr2.p(4);
        if (!(zx2 == null || eB2 == null || (zw2 = zx2.b()) instanceof yj && ((yj)zw2).b == 4)) {
            bfl.E();
            this.a(eB2);
            bfl.b(0.0f, 0.25f, 0.0f);
            if (!(zw2 instanceof aat)) {
                bfl.b(180.0f, 0.0f, 1.0f, 0.0f);
            } else {
                bfl.b(0.0f, 0.05f, 0.0f);
            }
            bfl.a(0.625f, 0.625f, 0.625f);
            this.mc.ah().a(pr2, zx2, bgr.b.d);
            bfl.F();
        }
    }

    private void a(pr pr2, eA eA2) {
        block5: {
            zx zx2;
            float f2;
            block4: {
                if (!this.cr.renderHeldItems || db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideHeldItemsInEmotes().getValue().booleanValue()) {
                    return;
                }
                f2 = this.cr.scaleItems;
                zx2 = pr2.bA();
                if (this.cE == null) break block4;
                if (!(this.cF > 0.0f)) break block5;
                Collection<ey> collection = this.cG ? this.cr.rightHands.values() : this.cr.leftHands.values();
                for (ey ey2 : collection) {
                    this.a(pr2, this.cE, eA2, ey2, ey2.pz, f2 * this.cF, this.cG);
                }
                break block5;
            }
            if (zx2 != null && this.cr.rightHands != null) {
                for (ey ey3 : this.cr.rightHands.values()) {
                    this.a(pr2, zx2, eA2, ey3, ey3.pz, f2, true);
                }
            }
        }
    }

    private void a(pr pr2, zx zx2, eA eA2, ey ey2, String string, float f2, boolean bl2) {
        zw zw2 = zx2.b();
        eB eB2 = eA2.pF.get(string);
        if (eB2 != null) {
            bfl.E();
            this.a(eB2);
            if (!bl2) {
                bfl.b(0.0625f * (2.0f - 3.0f * (1.0f - this.cF)), -0.125f, 0.1875f);
                bfl.b(90.0f, 0.0f, 0.0f, 1.0f);
                bfl.b(-45.0f, 0.0f, 1.0f, 0.0f);
            } else {
                bfl.b(0.0f, -0.0625f, 0.0625f);
            }
            bfl.a(f2 * ey2.dK, f2 * ey2.dL, f2 * ey2.dM);
            if (zw2 instanceof yo && afh.a(zw2).b() == 2) {
                bfl.b(0.0f, 0.1875f, -0.3125f);
                bfl.b(20.0f, 1.0f, 0.0f, 0.0f);
                bfl.b(45.0f, 0.0f, 1.0f, 0.0f);
                bfl.a(-0.375f, -0.375f, 0.375f);
            }
            this.mc.ah().a(pr2, zx2, bgr.b.b);
            bfl.F();
        }
    }

    public void d(pr pr2) {
        for (Runnable runnable : this.cq) {
            runnable.run();
        }
        this.cq.clear();
        if (this.cn != null && this.counter <= 0) {
            this.cn.update();
            double d2 = pr2.s - this.ct;
            double d3 = pr2.t - this.cu;
            double d4 = pr2.u - this.cv;
            boolean bl2 = d2 * d2 + d3 * d3 + d4 * d4 > 0.0025000000000000005;
            boolean bl3 = pr2.ar && pr2.az == 0.0f && !pr2.bJ();
            boolean bl4 = pr2.av() || bl3;
            boolean bl5 = pr2.equals(this.mc.h);
            long l2 = System.currentTimeMillis();
            if (bl2) {
                if (!(bl4 |= !this.cn.supportsRunning) && !bl5 && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSeeOthersRunningEmotes().isFalse()) {
                    this.cx = true;
                }
            } else if (!bl4 && this.cx) {
                if (this.cy == -1L) {
                    this.cy = l2;
                } else if (this.cy + 1000L < l2) {
                    this.cx = false;
                    this.cy = -1L;
                }
            }
            if (bl5) {
                if (this.cz + 5000L <= l2) {
                    ej.jU().execute(() -> ej.a(this.cp, false, 2));
                    this.cz = l2;
                }
            } else if (this.cz + 11000L < System.currentTimeMillis()) {
                this.v(0);
            }
            if (this.cn != null && this.cn.isFinished() || bl5 && bl4) {
                this.cC.cL = pr2;
                if (bl4) {
                    this.v(0);
                } else {
                    this.cA();
                }
            }
        }
        if (this.counter >= 0) {
            if (this.cs && this.cn == null && this.counter == 0) {
                this.cs = false;
                db.minecraft.getGameSettings().dv(0);
                db.minecraft.Vk();
            }
            --this.counter;
        }
        this.ct = pr2.s;
        this.cu = pr2.t;
        this.cv = pr2.u;
    }

    public void a(eB eB2) {
        Matrix4f matrix4f = eB2.pM;
        cg.clear();
        cg.put(matrix4f.get(ck));
        cg.flip();
        GL11.glMultMatrix((FloatBuffer)cg);
    }

    public void cA() {
        this.v(5);
    }

    public void v(int n2) {
        if (this.co != null) {
            this.co.stopAnimation(this.cC);
            bew bew2 = ave.A().h;
            if (bew2 != null && bew2.controller.equals(this)) {
                Object object;
                int n3 = this.cp;
                if (db.getInstance().fC().isRecording()) {
                    object = new JsonObject();
                    object.add("keepAlive", (JsonElement)new JsonPrimitive((Number)1));
                    db.getInstance().fC().ayk().a(new g(bew2.aK(), aNH.EMOTE, n3).r((JsonObject)object));
                }
                ej.jU().execute(() -> ej.a(n3, false, 1));
                object = this.co.nextId;
                if (object != null) {
                    Emote emote = db.getInstance().fk().ad((String)object);
                    this.a(bew2, emote, null);
                    this.counter = 0;
                    this.cx = false;
                    this.cy = -1L;
                    this.cz = -1L;
                    return;
                }
            }
        }
        this.co = null;
        this.cp = -1;
        this.cn = null;
        this.counter = n2;
        this.cx = false;
        this.cy = -1L;
        this.cz = -1L;
    }

    public void a(pr pr2, Emote emote, Float f2) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
            return;
        }
        if (emote == null) {
            return;
        }
        ez ez2 = this.cm.oY.qa.get(emote.getActionName());
        if (ez2 == null) {
            return;
        }
        ew ew2 = new ew(ez2);
        ew2.px = emote.getRepetitions();
        if (f2 != null) {
            ew2.pt = f2.floatValue();
        }
        dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (pr2.equals(this.mc.h)) {
            if (dF2.getAllowRunningInEmotes().isTrue()) {
                ew2.supportsRunning = true;
            }
        } else {
            ew2.supportsRunning = emote.supportsRunning;
        }
        if (ew2.px > 1) {
            ew2.pw = true;
        }
        if (!this.cB()) {
            this.counter = 5;
        }
        this.cC.cL = pr2;
        if (this.co != null) {
            this.co.stopAnimation(this.cC);
        }
        this.cn = ew2;
        this.co = emote;
        this.cp = db.getInstance().fk().ac(this.co.getId());
        this.co.startAnimation(this.cC);
        this.cz = System.currentTimeMillis();
        dF.d d2 = dF2.getEmotePerspective();
        if (db.getInstance().getActiveModProfile().getAFKDetector().bcj()) {
            d2 = dF.d.THIRD_PERSON;
        }
        if (pr2 == this.mc.h && db.minecraft.getGameSettings().ahf() != d2.getIndex()) {
            db.minecraft.getGameSettings().dv(d2.getIndex());
            db.minecraft.Vk();
            this.cs = true;
        }
    }

    public boolean cB() {
        return this.cn != null && this.counter <= 0 && !this.cx;
    }

    public void cC() {
        this.cz = System.currentTimeMillis();
    }
}

