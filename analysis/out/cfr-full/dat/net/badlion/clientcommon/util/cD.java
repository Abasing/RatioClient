/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.util;

import java.nio.FloatBuffer;
import net.badlion.a.OP;
import net.badlion.a.XH;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aK;
import net.badlion.clientcommon.util.bi;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class cD {
    private final FloatBuffer cBu = aF.createDirectFloatBuffer(16);
    private Boolean cJC;
    private OP dS;
    private int amQ;
    private int cBd;
    private aK aqg;
    private aK cJD;
    private int amN = -1;
    private int cJE = -1;
    private int aqh = 0;

    public void bDl() {
        if (this.cJC == null) {
            this.cJC = db.iW.aeC();
            if (this.cJC.booleanValue()) {
                this.dS = new OP("blc/shaders/a/pcv.glsl", "blc/shaders/a/pcf.glsl", true, false);
                if (this.dS.getProgram() == 0) {
                    return;
                }
                GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)0, (CharSequence)"position");
                GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)1, (CharSequence)"color");
                this.dS.RE();
                if (this.dS.getProgram() == -1) {
                    this.cJC = false;
                }
            }
        }
        if (this.aqg != null) {
            this.aqg.clear();
        } else {
            this.aqg = new aK(49152);
            this.aqg.flip();
            if (this.cJC.booleanValue()) {
                this.cBd = GL30.glGenVertexArrays();
                GL30.glBindVertexArray((int)this.cBd);
            }
            this.amN = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34962, (int)this.amN);
            GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBz(), (int)35048);
            if (this.cJC.booleanValue()) {
                GL20.glEnableVertexAttribArray((int)0);
                GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)0, (long)0L);
            }
            GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
            this.aqg.clear();
        }
        if (this.cJD != null) {
            this.cJD.clear();
        } else {
            this.cJD = new aK(65536);
            this.cJD.flip();
            this.cJE = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34962, (int)this.cJE);
            GL15.glBufferData((int)34962, (FloatBuffer)this.cJD.bBz(), (int)35044);
            if (this.cJC.booleanValue()) {
                GL20.glEnableVertexAttribArray((int)1);
                GL20.glVertexAttribPointer((int)1, (int)4, (int)5126, (boolean)false, (int)0, (long)0L);
                GL30.glBindVertexArray((int)db.iW.aeI());
                this.dS.enable();
                this.amQ = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"projectionMatrix");
                this.dS.disable();
            }
            GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
            this.cJD.clear();
        }
        this.aqh = 0;
    }

    public void bDm() {
        this.aqg.flip();
        this.cJD.flip();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBz(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)this.cJE);
        GL15.glBufferData((int)34962, (FloatBuffer)this.cJD.bBz(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
    }

    public void ee(float f2) {
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        double d2 = db.minecraft.getRenderManager().acs();
        double d3 = db.minecraft.getRenderManager().act();
        double d4 = db.minecraft.getRenderManager().acu();
        aF.glPushMatrix();
        aF.glTranslated(-d2, -d3, -d4);
        db.iW.aen();
        db.iW.adX();
        db.iW.adZ();
        if (this.cJC != null && this.cJC.booleanValue()) {
            this.dS.enable();
            Matrix4f matrix4f = bi.a((Matrix4fc)aF.getMatrix(5889));
            matrix4f.mul((Matrix4fc)aF.getMatrix(5888));
            matrix4f.get(this.cBu);
            db.jh.glUniformMatrix4(this.amQ, false, this.cBu);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            GL30.glBindVertexArray((int)this.cBd);
            GL11.glLineWidth((float)f2);
            GL15.glBindBuffer((int)34963, (int)db.iW.aeK());
            GL11.glDrawArrays((int)1, (int)0, (int)this.aqh);
            GL30.glBindVertexArray((int)db.iW.aeI());
            GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
            GL15.glBindBuffer((int)34963, (int)db.iW.aeK());
            this.dS.disable();
        } else {
            GL15.glBindBuffer((int)34962, (int)this.amN);
            GL11.glVertexPointer((int)3, (int)5126, (int)0, (long)0L);
            GL15.glBindBuffer((int)34962, (int)this.cJE);
            GL11.glColorPointer((int)4, (int)5126, (int)0, (long)0L);
            GL11.glLineWidth((float)f2);
            GL11.glEnableClientState((int)32884);
            GL11.glEnableClientState((int)32886);
            GL11.glDrawArrays((int)1, (int)0, (int)this.aqh);
            GL11.glDisableClientState((int)32886);
            GL11.glDisableClientState((int)32884);
            GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        }
        db.iW.aea();
        db.iW.adY();
        db.iW.aem();
        aF.glPopMatrix();
        GL11.glLineWidth((float)1.0f);
    }

    public void a(XH xH2, XH xH3, aCN aCN2) {
        float f2;
        float f3 = Math.min(xH2.getX(), xH3.getX());
        float f4 = Math.min(xH2.getY(), xH3.getY());
        float f5 = Math.min(xH2.getZ(), xH3.getZ());
        float f6 = Math.max(xH2.getX() + 1, xH3.getX() + 1);
        float f7 = Math.max(xH2.getY() + 1, xH3.getY() + 1);
        float f8 = Math.max(xH2.getZ() + 1, xH3.getZ() + 1);
        this.f(f3, f4, f5, f6, f7, f8, aCN2);
        for (f2 = f3 + 1.0f; f2 < f6; f2 += 1.0f) {
            this.f(f2, f4, f5, f2, f7, f5, aCN2);
            this.f(f2, f4, f8, f2, f7, f8, aCN2);
            this.f(f2, f4, f5, f2, f4, f8, aCN2);
            this.f(f2, f7, f5, f2, f7, f8, aCN2);
        }
        for (f2 = f5 + 1.0f; f2 < f8; f2 += 1.0f) {
            this.f(f3, f4, f2, f3, f7, f2, aCN2);
            this.f(f6, f4, f2, f6, f7, f2, aCN2);
            this.f(f3, f4, f2, f6, f4, f2, aCN2);
            this.f(f3, f7, f2, f6, f7, f2, aCN2);
        }
        for (f2 = f4 + 1.0f; f2 < f7; f2 += 1.0f) {
            this.f(f3, f2, f5, f6, f2, f5, aCN2);
            this.f(f3, f2, f8, f6, f2, f8, aCN2);
            this.f(f3, f2, f5, f3, f2, f8, aCN2);
            this.f(f6, f2, f5, f6, f2, f8, aCN2);
        }
    }

    public void a(XH xH2, aCN aCN2) {
        this.f(xH2.getX(), xH2.getY(), xH2.getZ(), xH2.getX() + 1, xH2.getY() + 1, xH2.getZ() + 1, aCN2);
    }

    public void f(float f2, float f3, float f4, float f5, float f6, float f7, aCN aCN2) {
        this.f(f2, f5, f4, f7, f3, aCN2);
        this.f(f2, f5, f4, f7, f6, aCN2);
        this.g(f2, f3, f4, f5, f6, f7, aCN2);
    }

    public void g(float f2, float f3, float f4, float f5, float f6, float f7, aCN aCN2) {
        this.h(f2, f3, f4, f2, f6, f4, aCN2);
        this.h(f2, f3, f7, f2, f6, f7, aCN2);
        this.h(f5, f3, f4, f5, f6, f4, aCN2);
        this.h(f5, f3, f7, f5, f6, f7, aCN2);
    }

    public void f(float f2, float f3, float f4, float f5, float f6, aCN aCN2) {
        this.h(f2, f6, f4, f3, f6, f4, aCN2);
        this.h(f2, f6, f4, f2, f6, f5, aCN2);
        this.h(f3, f6, f4, f3, f6, f5, aCN2);
        this.h(f2, f6, f5, f3, f6, f5, aCN2);
    }

    public void h(float f2, float f3, float f4, float f5, float f6, float f7, aCN aCN2) {
        this.aqg.ed(f2);
        this.aqg.ed(f3);
        this.aqg.ed(f4);
        this.aqg.ed(f5);
        this.aqg.ed(f6);
        this.aqg.ed(f7);
        this.aqh += 2;
        this.R(aCN2);
    }

    private void R(aCN aCN2) {
        U u2 = aCN2.Ay();
        this.cJD.ed((float)u2.getRed() / 255.0f);
        this.cJD.ed((float)u2.getGreen() / 255.0f);
        this.cJD.ed((float)u2.getBlue() / 255.0f);
        this.cJD.ed((float)u2.getAlpha() / 255.0f);
        this.cJD.ed((float)u2.getRed() / 255.0f);
        this.cJD.ed((float)u2.getGreen() / 255.0f);
        this.cJD.ed((float)u2.getBlue() / 255.0f);
        this.cJD.ed((float)u2.getAlpha() / 255.0f);
    }
}

