/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Nd;
import net.badlion.a.OP;
import net.badlion.a.OQ;
import net.badlion.a.WF;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fZ;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.U;
import net.badlion.clientcommon.mods.render.V;
import net.badlion.clientcommon.util.E;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class T
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(T.class);
    public static final String caM = db.getInstance().fr().is1_21_6AndUp() ? "minecraft:blc_blur_v2.0-1.21.6/3" : (db.getInstance().fr().is1_21_2AndUp() ? "program/blc_saturation-new" : "blc_saturation");
    @aBP
    private float saturation = 1.0f;
    private static float caN;
    @aBP
    private final MutableBoolean grayScale = new MutableBoolean(false);
    @aBP
    private final MutableBoolean oldColorSaturation = new MutableBoolean(false);
    private transient OP Vx;
    private transient int alI;
    private transient int resolution;
    private transient int caO;
    private transient int caP;
    private transient boolean lF = true;
    private transient Nd lC;
    private transient OQ VE;

    public T() {
        super(LC.cW("Color Saturation"), LC.cW("Change the saturation of your game"), false, Yv.VISUAL);
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cou);
    }

    @Override
    public void init() {
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.WORLD_RENDER_LAST);
        if (db.iW.aeC()) {
            this.Vx = new OP("blc/shaders/a/cs.glsl", "blc/shaders/a/csf.glsl");
            if (this.Vx.getProgram() == -1) {
                this.lF = false;
            } else {
                this.VE = new OQ();
                this.SJ();
                int n2 = db.minecraft.UH();
                int n3 = db.minecraft.UI();
                this.lC = db.jm.ax(n2, n3);
                GL30.glBindFramebuffer((int)36160, (int)db.minecraft.VY());
            }
        } else {
            this.lF = false;
            this.oldColorSaturation.setValue(this.isEnabled());
        }
        super.init();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        if (this.lF) {
            yQ2.a(new YN[]{new Zh(LC.b("Old Color Saturation", new Object[0]), LC.b("Use new for better FPS!", new Object[0]), this.oldColorSaturation, new U(this))});
        }
        if (!this.oldColorSaturation.isTrue()) {
            yQ2.a(new YN[]{new Zh(LC.b("Gray Scale", new Object[0]), this.grayScale)});
        }
        yQ2.a(new YN[]{new Zl(LC.b("Saturation", new Object[0]), new V(this), this.saturation, -1.0f, 5.0f, 0.02f)});
        if (WF.aic()) {
            yQ2.fh(LC.b("Fast Render option must be disabled for this feature to work.", new Object[0]));
        }
        return yO2.r(this);
    }

    @Override
    public void reset() {
        this.saturation = 1.0f;
        this.grayScale.setValue(false);
        if (this.lF) {
            this.oldColorSaturation.setValue(false);
        }
        super.reset();
    }

    private void SJ() {
        this.alI = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"image");
        this.resolution = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"resolution");
        this.caO = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"saturation");
        this.caP = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"grayScale");
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT && this.oldColorSaturation.isTrue() && E.isRunning()) {
            this.gk(false);
        }
        if (event instanceof fZ && this.oldColorSaturation.isFalse() && db.minecraft.Vv().isEnabled() && this.lF) {
            this.render();
        }
        super.onEvent(event);
    }

    public void render() {
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        if (this.lC.getWidth() != n2 || this.lC.getHeight() != n3) {
            db.jm.c(this.lC);
            db.iW.df(this.lC.cd(0).getId());
            this.lC = db.jm.ax(n2, n3);
        }
        GL30.glBindFramebuffer((int)36008, (int)db.minecraft.Vv().getId());
        GL30.glBindFramebuffer((int)36009, (int)this.lC.getId());
        GL11.glClear((int)16640);
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n2, (int)n3, (int)0, (int)0, (int)n2, (int)n3, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36160, (int)db.minecraft.Vv().getId());
        this.Vx.enable();
        GL20.glUniform1i((int)this.alI, (int)0);
        GL20.glUniform2f((int)this.resolution, (float)db.minecraft.UH(), (float)db.minecraft.UI());
        GL20.glUniform1f((int)this.caO, (float)this.saturation);
        GL20.glUniform1i((int)this.caP, (int)(this.grayScale.getValue() != false ? 1 : 0));
        db.iW.aes();
        db.iW.aej();
        db.iW.adZ();
        db.iW.adT();
        db.iW.cw(this.lC.cd(0).getId());
        this.VE.RH();
        db.iW.aei();
        db.iW.aet();
        this.Vx.disable();
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (!this.lF) {
            this.oldColorSaturation.setValue(bl2);
        }
        if (bl2 && !db.minecraft.Vv().isEnabled()) {
            db.getInstance().fI().a((yM)new qk(LC.b("Shader Mod", new Object[0]), LC.b("Fast Render and Anti Aliasing must be disabled for this feature to work.", new Object[0]), LC.b("Ok", new Object[0]), null, null), true);
            super.setEnabled(false);
        }
        this.gk(true);
    }

    public void bdQ() {
        if (this.isEnabled() && this.oldColorSaturation.isTrue()) {
            this.bdR();
        }
    }

    private void bdR() {
        E.bdQ();
        this.gk(true);
    }

    public void gk(boolean bl2) {
        if (bl2 || caN != this.saturation) {
            float f2;
            float f3 = f2 = this.isEnabled() && this.oldColorSaturation.isTrue() ? this.saturation : 1.0f;
            if (E.a(caM, "Saturation", f2)) {
                caN = f2;
                LOGGER.info("[GameSaturation] Uniforms updated to : " + f2);
            }
            E.a(caM, "Enabled", this.oldColorSaturation.isTrue() && this.isEnabled() ? 1.0f : 0.0f);
        }
    }

    public void bdS() {
        caN = -1.0f;
    }

    public MutableBoolean bdT() {
        return this.oldColorSaturation;
    }

    static /* synthetic */ float a(T t2, float f2) {
        t2.saturation = f2;
        return t2.saturation;
    }
}

