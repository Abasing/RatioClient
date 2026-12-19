/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix4f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.Map;
import net.badlion.a.FH;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Nc;
import net.badlion.a.Nd;
import net.badlion.a.OP;
import net.badlion.a.OQ;
import net.badlion.a.WF;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.awq;
import net.badlion.a.awu;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fZ;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.E;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.bi;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class awt
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(awt.class);
    public static final String caM = db.getInstance().fr().is1_21_6AndUp() ? "minecraft:blc_blur_v2.0-1.21.6/0" : (db.getInstance().fr().is1_21_5AndUp() ? "minecraft:blc_blur_v2.0-new/0" : (db.getInstance().fr().is1_21_2AndUp() ? "program/blc_motionblur-new" : "blc_motionblur"));
    private static float anz;
    private static float anA;
    private static float anB;
    @aBP
    private final MutableDouble blurS = new MutableDouble(0.7);
    @aBP
    @Deprecated
    private final MutableBoolean oldBlur = new MutableBoolean(false);
    @aBP
    private a blurType = a.NEW;
    private transient OP ckr;
    private transient OP cks;
    private transient Nd lC;
    private transient Nd ckt;
    private transient boolean cku = false;
    private transient FloatBuffer ckv;
    private transient FloatBuffer ckw;
    private transient FloatBuffer ckx;
    private transient FloatBuffer cky;
    private transient FloatBuffer ckz;
    private transient FloatBuffer ckA;
    private transient awq ckB;
    private transient boolean lF = true;
    private transient OQ VE;
    private transient boolean ckC;
    private transient int ckD;

    public awt() {
        super(LC.cW("Motion Blur"), LC.cW("Enable motion blur on your game"), false, Yv.VISUAL);
        this.iconDimension = new aU(70, 58);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360014273359-Motion-Blur-Mod");
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cou);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER_LAST);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_ENTITY_PRE);
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_ENTITY_POST);
        if (db.iW.aeC()) {
            this.ckr = new OP("blc/shaders/a/mv.glsl", "blc/shaders/a/mf.glsl");
            this.cks = new OP("blc/shaders/a/mbslv.glsl", "blc/shaders/a/mbslf.glsl");
            if (this.ckr.getProgram() == -1 || this.cks.getProgram() == -1) {
                this.lF = false;
            }
            if (this.lF) {
                this.VE = new OQ();
                this.ckr.dp("resolution");
                this.ckr.dp("framebufferTexture");
                this.ckr.dp("blur");
                this.cks.dp("gcolor");
                this.cks.dp("depthtex0");
                this.cks.dp("resolution");
                this.cks.dp("gbufferProjectionInverse");
                this.cks.dp("gbufferPreviousProjection");
                this.cks.dp("gbufferModelViewInverse");
                this.cks.dp("gbufferPreviousModelView");
                this.cks.dp("strength");
                this.ckC = db.getInstance().ft() && db.getInstance().fr().is1_17AndUp();
            }
        } else {
            this.lF = false;
        }
        super.init();
    }

    @Override
    public void reset() {
        this.blurS.setValue(0.7);
        this.oldBlur.setValue(false);
        this.a(a.NEW);
        E.bAE();
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        String string;
        YO yO2 = new YO(this, f3);
        yO2.a(YJ.GENERAL).a(new Ze<a>(LC.b("Blur Type", new Object[0]), this.bkq(), a.values(), a2 -> {
            if (!this.lF && ((a)a2).modernGL) {
                this.a((a)((Object)a2));
                this.refreshSettingsPage();
                return;
            }
            if (WF.aif() && !((a)a2).shaderCompatible) {
                this.refreshSettingsPage();
                db.getInstance().fJ().a(new aHI().lM(LC.b("Warning", new Object[0])).lN(LC.b("{0} does not support shaders!", ((a)a2).fancyName)).a(aHH.a.WARNING).aC(3000L).byS());
                return;
            }
            this.a((a)((Object)a2));
            this.gk(true);
            this.bkn();
            this.bko();
            this.cku = false;
            if (WF.aic()) {
                this.refreshSettingsPage();
            }
        }), new Zl(LC.b("Blur Amount (Percent)", new Object[0]), (iq2, f2) -> this.blurS.setValue((double)(f2 / 100.0f)), this.blurS.floatValue() * 100.0f, 0.0f, 100.0f, 1.0f));
        if (!this.lF && this.blurType.modernGL) {
            string = LC.b("This machine does not support {0}", new Object[]{this.blurType});
            yO2.a(YJ.GENERAL).b(string, new FH(f3, string, new zt()));
        }
        if (WF.aic() && this.blurType != a.ACCUMULATION) {
            string = LC.b("Fast Render option must be disabled for this feature to work.", new Object[0]);
            yO2.a(YJ.GENERAL).b(string, new FH(f3, string, new zt()));
        }
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT && this.bkr()) {
            E.bAB();
            if (this.isEnabled() && E.isRunning()) {
                this.gk(false);
            }
        }
        if (this.lF && event.getEventType() == net.badlion.clientcommon.event.a.RENDER_ENTITY_PRE && this.bkq() == a.ACCUMULATION && !WF.aif()) {
            this.bkj().bkc();
        }
        if (this.lF && event.getEventType() == net.badlion.clientcommon.event.a.RENDER_ENTITY_POST && this.bkq() == a.ACCUMULATION && !WF.aif()) {
            this.bkj().dA(this.blurS.getValue().floatValue());
        }
        if (db.minecraft.Vv().isEnabled()) {
            if (event instanceof fZ && this.bkq() == a.NEW && this.lF) {
                this.bkk();
            }
            if (event instanceof fY && this.bkq() == a.BSL && this.lF) {
                this.bkl();
            }
        }
        super.onEvent(event);
    }

    private awq bkj() {
        if (this.ckB == null) {
            this.ckB = new awq();
        }
        return this.ckB;
    }

    private void bkk() {
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        boolean bl2 = true;
        if (this.lC == null) {
            this.lC = db.jm.a(n2, n3, new awu(this));
        }
        if (this.lC.getWidth() != n2 || this.lC.getHeight() != n3) {
            this.lC.as(n2, n3);
            bl2 = false;
        }
        db.minecraft.Vv().dL(true);
        db.iW.aes();
        db.iW.aej();
        db.iW.adZ();
        db.iW.adT();
        db.iW.i(516, 0.0f);
        db.iW.o(770, 771, 770, 771);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl2) {
            this.ckr.enable();
            GL20.glUniform2f((int)this.ckr.dq("resolution"), (float)n2, (float)n3);
            GL20.glUniform1i((int)this.ckr.dq("framebufferTexture"), (int)0);
            GL20.glUniform1f((int)this.ckr.dq("blur"), (float)this.blurS.floatValue());
            db.iW.cw(this.lC.cd(0).getId());
            this.VE.RH();
            this.ckr.disable();
        }
        db.iW.b(true, true, true, true);
        GL30.glBindFramebuffer((int)36008, (int)db.minecraft.Vv().getId());
        GL30.glBindFramebuffer((int)36009, (int)this.lC.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n2, (int)n3, (int)0, (int)0, (int)n2, (int)n3, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36160, (int)db.minecraft.Vv().getId());
        db.iW.aet();
        db.iW.i(516, 0.1f);
        db.iW.aei();
        db.iW.o(770, 771, 1, 0);
    }

    private void bkl() {
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        boolean bl2 = true;
        int n4 = db.minecraft.getGameSettings().ahf();
        if (this.ckD != n4) {
            this.ckD = n4;
            bl2 = false;
        }
        if (!this.cku) {
            this.bkm();
            this.cku = true;
        }
        if (this.ckt == null) {
            this.ckt = db.jm.a(n2, n3, Nc.c.MC_DEPTH);
        }
        if (this.ckt.getWidth() != n2 || this.ckt.getHeight() != n3) {
            this.ckt.as(n2, n3);
            bl2 = false;
        }
        if (bl2) {
            GL30.glBindFramebuffer((int)36008, (int)db.minecraft.Vv().getId());
            GL30.glBindFramebuffer((int)36009, (int)this.ckt.getId());
            db.iW.clear(16640);
            GL30.glBlitFramebuffer((int)0, (int)0, (int)n2, (int)n3, (int)0, (int)0, (int)n2, (int)n3, (int)16640, (int)9728);
            GL30.glBindFramebuffer((int)36160, (int)db.minecraft.Vv().getId());
            db.iW.clear(16384);
        }
        this.ckv.clear();
        this.ckw.clear();
        this.ckx.clear();
        this.cky.clear();
        this.ckw.put(this.ckz).rewind();
        this.cky.put(this.ckA).rewind();
        this.ckz.clear();
        this.ckA.clear();
        aF.getMatrix(5889).get(this.ckz).rewind();
        aF.getMatrix(5888).get(this.ckA).rewind();
        Matrix4f matrix4f = bi.e(this.ckz).invert();
        Matrix4f matrix4f2 = bi.e(this.ckA).invert();
        matrix4f.get(this.ckv).rewind();
        matrix4f2.get(this.ckx).rewind();
        this.ckz.rewind();
        this.ckA.rewind();
        db.iW.aes();
        db.iW.aej();
        db.iW.adZ();
        db.iW.adT();
        db.iW.i(516, 0.0f);
        db.iW.adX();
        db.iW.dM(false);
        if (bl2) {
            this.cks.enable();
            db.iW.cw(this.ckt.cd(0).getId());
            db.iW.dh(33985);
            db.iW.cw(this.ckt.cd(1).getId());
            db.iW.dh(33984);
            GL20.glUniform1i((int)this.cks.dq("gcolor"), (int)0);
            GL20.glUniform1i((int)this.cks.dq("depthtex0"), (int)1);
            GL20.glUniform2f((int)this.cks.dq("resolution"), (float)n2, (float)n3);
            db.jh.glUniformMatrix4(this.cks.dq("gbufferProjectionInverse"), false, this.ckv);
            db.jh.glUniformMatrix4(this.cks.dq("gbufferPreviousProjection"), false, this.ckw);
            db.jh.glUniformMatrix4(this.cks.dq("gbufferModelViewInverse"), false, this.ckx);
            db.jh.glUniformMatrix4(this.cks.dq("gbufferPreviousModelView"), false, this.cky);
            GL20.glUniform1f((int)this.cks.dq("strength"), (float)this.blurS.floatValue());
            this.VE.RH();
            this.cks.disable();
        }
        db.iW.dh(33985);
        aF.bindLightmap();
        db.iW.dh(33984);
        db.iW.aei();
        db.iW.adY();
        db.iW.dM(true);
        db.iW.aet();
    }

    private void bkm() {
        this.ckv = BufferUtils.createFloatBuffer((int)16);
        this.ckw = BufferUtils.createFloatBuffer((int)16);
        this.ckx = BufferUtils.createFloatBuffer((int)16);
        this.cky = BufferUtils.createFloatBuffer((int)16);
        this.ckz = BufferUtils.createFloatBuffer((int)16);
        this.ckA = BufferUtils.createFloatBuffer((int)16);
    }

    private void bkn() {
        this.ckv = null;
        this.ckw = null;
        this.ckx = null;
        this.cky = null;
        this.ckz = null;
        this.ckA = null;
    }

    private void bko() {
        this.lC = null;
        this.ckt = null;
    }

    public MutableBoolean bkp() {
        return this.oldBlur;
    }

    public a bkq() {
        if (WF.aif() && !this.blurType.shaderCompatible) {
            this.a(a.NEW);
        }
        return this.blurType;
    }

    public void a(a a2) {
        this.blurType = a2;
    }

    public boolean bkr() {
        return this.bkq() == a.LEGACY || this.bkq() == a.OLD;
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (bl2 && !db.minecraft.Vv().isEnabled()) {
            db.getInstance().fI().a((yM)new qk(LC.b("Shader Mod", new Object[0]), LC.b("Fast Render and Anti Aliasing must be disabled for this feature to work.", new Object[0]), LC.b("Ok", new Object[0]), null, null), true);
            super.setEnabled(false);
        }
        this.gk(true);
    }

    public void bdS() {
        anB = -1.0f;
        anA = -1.0f;
        anz = -1.0f;
    }

    public void bdQ() {
        if (this.isEnabled() && this.oldBlur.isTrue()) {
            this.bdR();
        }
    }

    private void bdR() {
        E.bdQ();
        this.gk(true);
    }

    public void gk(boolean bl2) {
        float f2;
        boolean bl3;
        float f3 = this.blurS.floatValue();
        boolean bl4 = bl3 = this.bkq() == a.LEGACY;
        if (f3 >= 1.0f) {
            f3 -= 0.01f;
        }
        float f4 = bl3 ? f3 : 1.0f - f3;
        float f5 = bl3 ? 1.0f : 0.0f;
        float f6 = f2 = this.isEnabled() ? 1.0f : 0.0f;
        if (bl2 || anz != f4 || anA != f5 || anB != f2) {
            if (E.a(caM, "Phosphor", f4, f5, f2)) {
                anz = f4;
                anA = f5;
                anB = f2;
                LOGGER.info("[MotionBlur] Uniforms updated to : " + f4 + " " + f5 + " " + f2);
            }
            E.a(caM, "Enabled", this.bkr() && this.isEnabled() ? 1.0f : 0.0f);
        }
    }

    private static enum a {
        LEGACY(LC.cW("BLC 2.0 Blur"), false, false),
        OLD(LC.cW("BLC 3.0 Blur"), false, false),
        NEW(LC.cW("Badlion Blur"), false, true),
        BSL(LC.cW("BSL Blur"), true, true),
        ACCUMULATION(LC.cW("Accumulation Blur"), true, true);

        private final String fancyName;
        private final boolean shaderCompatible;
        private final boolean modernGL;

        private a(String string2, boolean bl2, boolean bl3) {
            this.fancyName = string2;
            this.shaderCompatible = bl2;
            this.modernGL = bl3;
        }

        public String toString() {
            return LC.translate(this.fancyName, new Object[0]);
        }
    }
}

