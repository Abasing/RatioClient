/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Math
 *  org.joml.Matrix4f
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.Queue;
import net.badlion.a.Me;
import net.badlion.a.OP;
import net.badlion.a.UA;
import net.badlion.a.UO;
import net.badlion.a.UP;
import net.badlion.a.VQ;
import net.badlion.a.WF;
import net.badlion.a.Wb;
import net.badlion.a.XG;
import net.badlion.a.aAE;
import net.badlion.a.aAH;
import net.badlion.a.aAI;
import net.badlion.a.aAw;
import net.badlion.a.aBb;
import net.badlion.a.aBf;
import net.badlion.a.aBg;
import net.badlion.a.aKl;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.manager.buffer.c;
import net.badlion.clientcommon.manager.buffer.e;
import net.badlion.clientcommon.manager.buffer.h;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.aF;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class aBa {
    private static final Logger LOGGER = LogManager.getLogger(aBa.class);
    private final Queue<aBf> cqZ = new ArrayDeque<aBf>();
    private c cra;
    private boolean crb;
    private OP awR;
    private int amQ;
    private int crd;
    private int cre;
    private int crf;
    private int crg;
    private int axY;
    private boolean lF = aKl.cKt;

    public aBa() {
        if (!this.lF) {
            LOGGER.error("User does not support glCopySubBufferData");
            return;
        }
        boolean bl2 = !SystemUtils.IS_OS_MAC_OSX || db.getInstance().fr().is1_17AndUp();
        this.crb = db.iW.aeC() && bl2;
        this.awR = new OP(aBg.C(this.crb), aBg.D(this.crb), false, false);
        c c2 = this.cra = this.crb ? new c("skin-overlay", new a(null)) : new c("skin-overlay", false);
        if (this.awR.getProgram() == -1) {
            LOGGER.error("Quad Renderer Failed to create program");
            return;
        }
        if (this.crb) {
            GL20.glBindAttribLocation((int)this.awR.getProgram(), (int)0, (CharSequence)"position");
            GL20.glBindAttribLocation((int)this.awR.getProgram(), (int)1, (CharSequence)"color");
            GL20.glBindAttribLocation((int)this.awR.getProgram(), (int)2, (CharSequence)"normal");
        }
        this.awR.RE();
        this.awR.enable();
        this.amQ = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"projectionMatrix");
        this.crd = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"modelViewMatrix");
        this.cre = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"lightCoords");
        this.crf = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"lightDirection0");
        this.crg = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"lightDirection1");
        this.axY = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"colorModulator");
        this.awR.dp("fogStart");
        this.awR.dp("fogEnd");
        this.awR.dp("fogColor");
        if (!db.getInstance().fr().is1_17AndUp()) {
            this.awR.dp("fogDensity");
            this.awR.dp("fogType");
        }
        int n2 = GL20.glGetUniformLocation((int)this.awR.getProgram(), (CharSequence)"lightTexture");
        GL20.glUniform1i((int)n2, (int)1);
        this.awR.disable();
        this.lF = true;
    }

    public void JM() {
        aBf aBf2;
        db.iW.n(770, 771, 1, 0);
        db.iW.adZ();
        db.iW.aei();
        db.iW.dM(true);
        db.iW.adY();
        db.iW.aeq();
        boolean bl2 = db.iW.adU();
        if (!bl2) {
            db.iW.adV();
        }
        db.iW.aeo();
        db.iW.aen();
        db.iW.dh(33985);
        aF.bindLightmap();
        db.iW.dh(33984);
        this.awR.enable();
        Pair<Integer, Integer> pair = Pair.of(0, 0);
        if (this.crb) {
            this.cra.bind();
            if (db.getInstance().fr().is1_17AndUp()) {
                pair = db.jh.dc(this.cra.asJ / 4 * 6);
                GL15.glBindBuffer((int)34963, (int)pair.getA());
            }
        } else {
            GL15.glBindBuffer((int)34962, (int)this.cra.Mx());
            GL11.glEnableClientState((int)32884);
            GL11.glEnableClientState((int)32886);
            GL11.glEnableClientState((int)32885);
            GL11.glVertexPointer((int)3, (int)5126, (int)20, (long)0L);
            GL11.glColorPointer((int)4, (int)5121, (int)20, (long)12L);
            GL11.glNormalPointer((int)5120, (int)20, (long)16L);
        }
        db.jh.glUniformMatrix4(this.amQ, false, aF.getMatrixBuffer(5889));
        GL20.glUniform3f((int)this.crf, (float)aF.cFZ.x, (float)aF.cFZ.y, (float)aF.cFZ.z);
        GL20.glUniform3f((int)this.crg, (float)aF.cGa.x, (float)aF.cGa.y, (float)aF.cGa.z);
        GL20.glUniform1f((int)this.awR.dq("fogStart"), (float)db.iW.aee());
        GL20.glUniform1f((int)this.awR.dq("fogEnd"), (float)db.iW.aef());
        GL20.glUniform4f((int)this.awR.dq("fogColor"), (float)VQ.adD(), (float)VQ.adE(), (float)VQ.adF(), (float)VQ.adG());
        if (!db.getInstance().fr().is1_17AndUp()) {
            GL20.glUniform1f((int)this.awR.dq("fogDensity"), (float)db.iW.aeg());
            GL20.glUniform1i((int)this.awR.dq("fogType"), (int)(!VQ.adC() ? 0 : db.iW.aed().ordinal()));
        }
        while ((aBf2 = this.cqZ.poll()) != null) {
            aF.glPushMatrix(!this.crb);
            aF.multMatrix(aBf2.bpH(), !this.crb);
            aF.matrixToBuffer(5888);
            db.jh.glUniformMatrix4(this.crd, false, aF.getMatrixBuffer(5888));
            GL20.glUniform2f((int)this.cre, (float)(aBf2.bpG() & 0xFF), (float)(aBf2.bpG() >> 16 & 0xFF));
            if (aBf2.ls().YR() > 0 || aBf2.ls().Yo() > 0) {
                U u2 = db.getInstance().getWrapper().getActiveModProfile().getHitColor().beS();
                GL20.glUniform4f((int)this.axY, (float)((float)u2.getRed() / 255.0f), (float)((float)u2.getGreen() / 255.0f), (float)((float)u2.getBlue() / 255.0f), (float)((float)u2.getAlpha() / 255.0f));
            } else {
                GL20.glUniform4f((int)this.axY, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f);
            }
            for (aAE aAE2 : aAE.types()) {
                aAI aAI2 = aBf2.bpF().b(aAE2);
                e e2 = aAI2.bpz();
                if (e2 == null) continue;
                h h2 = e2.asU;
                if (db.getInstance().fr().is1_17AndUp()) {
                    int n2 = Me.bH(pair.getB());
                    int n3 = h2.start / 20 * 6 / 4 * n2;
                    int n4 = h2.length / 20 * 6 / 4;
                    GL11.glDrawElements((int)4, (int)n4, (int)pair.getB(), (long)n3);
                    continue;
                }
                GL11.glDrawArrays((int)7, (int)(h2.start / 20), (int)(h2.length / 20));
            }
            aF.glPopMatrix(!this.crb);
        }
        if (this.crb) {
            this.cra.My();
            if (db.getInstance().fr().is1_17AndUp()) {
                GL15.glBindBuffer((int)34963, (int)db.iW.aeK());
            }
        } else {
            GL11.glDisableClientState((int)32884);
            GL11.glDisableClientState((int)32886);
            GL11.glDisableClientState((int)32885);
            GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        }
        this.awR.disable();
        if (!bl2) {
            db.iW.adW();
        }
        db.iW.aem();
        db.iW.dh(33985);
        db.iW.cw(0);
        db.iW.dh(33984);
    }

    public boolean isSupported() {
        return this.lF && !WF.aif();
    }

    public void bpD() {
        if (!this.lF) {
            return;
        }
        this.cqZ.clear();
        this.cra.reset();
    }

    public void a(aBf aBf2) {
        aAH aAH2 = aBf2.bpF();
        if (aAH2 == null || !aAH2.isCompleted()) {
            return;
        }
        this.b(aBf2);
        this.cqZ.add(aBf2);
        aAH2.a(this.cra);
    }

    private void b(aBf aBf2) {
        float f2;
        float f3;
        Object object;
        float f4;
        boolean bl2;
        float f5 = db.minecraft.Vs() || db.getInstance().fC().ayv() && db.getInstance().fC().ayt().isPaused() ? db.minecraft.VT() : db.minecraft.UR().ake();
        UP uP2 = aBf2.ls();
        aAw aAw2 = aBf2.bpi();
        float f6 = 0.0625f;
        Matrix4f matrix4f = aBf2.bpH();
        matrix4f.identity();
        float f7 = (float)db.minecraft.getRenderManager().acs();
        float f8 = (float)db.minecraft.getRenderManager().act();
        float f9 = (float)db.minecraft.getRenderManager().acu();
        float f10 = (float)(uP2.WD() + (uP2.lO() - uP2.WD()) * (double)f5);
        float f11 = (float)(uP2.WE() + (uP2.lP() - uP2.WE()) * (double)f5);
        float f12 = (float)(uP2.WF() + (uP2.lQ() - uP2.WF()) * (double)f5);
        matrix4f.translate(f10 - f7, f11 - f8, f12 - f9);
        boolean bl3 = bl2 = db.minecraft.UP() != uP2;
        if ((db.getInstance().fr().is1_12AndUp() || bl2) && uP2.lL()) {
            f4 = -0.125f;
            matrix4f.translate(0.0f, f4, 0.0f);
        }
        f4 = XG.y(f5, uP2.Yn(), uP2.Ym());
        float f13 = XG.y(f5, uP2.Yy(), uP2.Yz());
        if (uP2.XM() && (object = uP2.Xe()) != null && object.WA()) {
            f4 = XG.y(f5, ((UO)object).Yn(), ((UO)object).Ym());
            f3 = f13 - f4;
            f2 = XG.cz(f3);
            if (f2 < -85.0f) {
                f2 = -85.0f;
            }
            if (f2 >= 85.0f) {
                f2 = 85.0f;
            }
            f4 = f13 - f2;
            if (f2 * f2 > 2500.0f) {
                f4 += f2 * 0.2f;
            }
        }
        if (uP2.YA() && uP2.Yu() && !db.getInstance().fr().is1_19AndUp()) {
            matrix4f.translate(uP2.Zj(), uP2.Zk(), uP2.Zl());
        }
        if (uP2.Yu() && db.getInstance().fr().is1_17AndUp() && (object = uP2.Yv()) != null) {
            f3 = uP2.Yw() - 0.1f;
            matrix4f.translate((float)(-((UA)((Object)object)).getStepX()) * f3, 0.0f, (float)(-((UA)((Object)object)).getStepZ()) * f3);
        }
        if (uP2.Yx()) {
            f4 += (float)(XG.cos((double)uP2.WZ() * 3.25) * java.lang.Math.PI * (double)0.4f);
        }
        if (db.getInstance().fr().is1_16AndUp()) {
            if (!uP2.Yu()) {
                matrix4f.rotate(Math.toRadians((float)(180.0f - f4)), 0.0f, 1.0f, 0.0f);
            }
        } else if (uP2.YA() && uP2.Yu()) {
            object = uP2.Yv();
            matrix4f.rotate(Math.toRadians((float)UA.sleepDirectionToRotation((UA)((Object)object))), 0.0f, 1.0f, 0.0f);
            matrix4f.rotate(Math.toRadians((float)90.0f), 0.0f, 0.0f, 1.0f);
            matrix4f.rotate(Math.toRadians((float)270.0f), 0.0f, 1.0f, 0.0f);
        } else {
            matrix4f.rotate(Math.toRadians((float)(180.0f - f4)), 0.0f, 1.0f, 0.0f);
        }
        if (uP2.Yo() > 0) {
            float f14 = ((float)uP2.Yo() + f5 - 1.0f) / 20.0f * 1.6f;
            if ((f14 = Math.sqrt((float)f14)) > 1.0f) {
                f14 = 1.0f;
            }
            matrix4f.rotate(Math.toRadians((float)(f14 * 90.0f)), 0.0f, 0.0f, 1.0f);
        } else if (uP2.Yt()) {
            matrix4f.rotateX(Math.toRadians((float)(-90.0f - uP2.WH())));
            matrix4f.rotateY(Math.toRadians((float)(((float)uP2.WZ() + f5) * -75.0f)));
        } else if (uP2.Yu() && db.getInstance().fr().is1_16AndUp()) {
            object = uP2.Yv();
            f3 = object != null ? UA.sleepDirectionToRotation((UA)((Object)object)) : f4;
            matrix4f.rotateY(Math.toRadians((float)f3));
            matrix4f.rotateZ(Math.toRadians((float)uP2.ca(f5)));
            matrix4f.rotateY(Math.toRadians((float)270.0f));
        }
        float f15 = uP2.bZ(f5);
        if (uP2.Yq()) {
            f3 = uP2.Yr() + f5;
            f2 = Math.clamp((float)0.0f, (float)1.0f, (float)(f3 * f3 / 100.0f));
            if (!uP2.Yt()) {
                matrix4f.rotateX(Math.toRadians((float)(f2 * (-90.0f - uP2.WH()))));
            }
            Vector3dc vector3dc = uP2.bY(f5);
            Vector3dc vector3dc2 = uP2.Yp();
            double d2 = aBa.k(vector3dc2);
            double d3 = aBa.k(vector3dc);
            if (d2 > 0.0 && d3 > 0.0) {
                double d4 = (vector3dc2.x() * vector3dc.x() + vector3dc2.z() * vector3dc.z()) / Math.sqrt((double)(d2 * d3));
                double d5 = vector3dc2.x() * vector3dc.z() - vector3dc2.z() * vector3dc.x();
                matrix4f.rotateY((float)(XG.signum(d5) * Math.acos((double)Math.max((double)-1.0, (double)Math.min((double)1.0, (double)d4)))));
            }
        } else if (f15 > 0.0f) {
            f3 = uP2.Xg() ? -90.0f - uP2.WH() : -90.0f;
            f2 = XG.e(f15, 0.0f, f3);
            matrix4f.rotateX(Math.toRadians((float)f2));
            if (uP2.Ys()) {
                matrix4f.translate(0.0f, -1.0f, 0.3f);
            }
        }
        matrix4f.scale(-1.0f, -1.0f, 1.0f);
        matrix4f.scale(0.9375f, 0.9375f, 0.9375f);
        if (ais.s(uP2)) {
            f3 = ais.t(uP2);
            matrix4f.scale(f3);
        }
        f3 = -1.5078125f;
        if (db.getInstance().fr().is1_15AndUp()) {
            f3 = -1.501f;
        }
        matrix4f.translate(0.0f, f3, 0.0f);
        if (!db.getInstance().fr().is1_15AndUp() && uP2.lL()) {
            matrix4f.translate(0.0f, 0.2f, 0.0f);
        }
        Wb wb2 = uP2.Zw().a(aAw2.bps());
        float f16 = wb2.aeZ();
        float f17 = wb2.afa();
        float f18 = wb2.afb();
        float f19 = wb2.aeW();
        float f20 = wb2.aeX();
        float f21 = wb2.aeY();
        matrix4f.translate(f16 * f6, f17 * f6, f18 * f6);
        if (f21 != 0.0f) {
            matrix4f.rotate(f21, 0.0f, 0.0f, 1.0f);
        }
        if (f20 != 0.0f) {
            matrix4f.rotate(f20, 0.0f, 1.0f, 0.0f);
        }
        if (f19 != 0.0f) {
            matrix4f.rotate(f19, 1.0f, 0.0f, 0.0f);
        }
        matrix4f.scale(f6);
        matrix4f.translate(aAw2.bpo(), aAw2.bpp(), aAw2.bpq());
        matrix4f.scale(aAw2.bil(), aAw2.bim(), aAw2.bpr());
    }

    private static double k(Vector3dc vector3dc) {
        return vector3dc.x() * vector3dc.x() + vector3dc.z() * vector3dc.z();
    }

    private static class a
    implements Runnable {
        private a() {
        }

        @Override
        public void run() {
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)20, (long)0L);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)4, (int)5121, (boolean)true, (int)20, (long)12L);
            GL20.glEnableVertexAttribArray((int)2);
            GL20.glVertexAttribPointer((int)2, (int)4, (int)5120, (boolean)true, (int)20, (long)16L);
        }

        /* synthetic */ a(aBb aBb2) {
            this();
        }
    }
}

