/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL33
 *  org.lwjgl.opengl.GL42
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.LF;
import net.badlion.a.LG;
import net.badlion.a.OP;
import net.badlion.a.VQ;
import net.badlion.a.WF;
import net.badlion.a.WN;
import net.badlion.a.Yl;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.manager.buffer.e;
import net.badlion.clientcommon.manager.buffer.h;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aJ;
import net.badlion.clientcommon.util.bi;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL42;

public final class LE {
    private static boolean lF;
    private OP dS;
    private net.badlion.clientcommon.manager.buffer.c asg;
    private final Map<Object, c> ash = new IdentityHashMap<Object, c>();
    private final List<a> asi = new ArrayList<a>();
    private final List<a> asj = new ArrayList<a>();
    private aJ ask = new aJ();
    private aJ asl = new aJ();
    private aJ asm = new aJ();
    private int asn;
    private int aso = -1;
    private int asp;
    private int asq = -1;

    public LE() {
        if (!db.iW.aeF()) {
            lF = false;
            return;
        }
        this.asg = new net.badlion.clientcommon.manager.buffer.c("item-batch-manager", true, 128000, new b(null));
        this.asg.bind();
        this.asp = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.asp);
        GL20.glEnableVertexAttribArray((int)3);
        GL20.glVertexAttribPointer((int)3, (int)4, (int)5121, (boolean)false, (int)16, (long)0L);
        GL33.glVertexAttribDivisor((int)3, (int)1);
        GL20.glEnableVertexAttribArray((int)4);
        GL30.glVertexAttribIPointer((int)4, (int)1, (int)5125, (int)16, (long)4L);
        GL33.glVertexAttribDivisor((int)4, (int)1);
        GL20.glEnableVertexAttribArray((int)5);
        GL30.glVertexAttribIPointer((int)5, (int)1, (int)5125, (int)16, (long)8L);
        GL33.glVertexAttribDivisor((int)5, (int)1);
        GL20.glEnableVertexAttribArray((int)6);
        GL30.glVertexAttribIPointer((int)6, (int)1, (int)5125, (int)16, (long)12L);
        GL33.glVertexAttribDivisor((int)6, (int)1);
        this.asn = GL15.glGenBuffers();
        GL15.glBindBuffer((int)37074, (int)this.asn);
        GL30.glBindBufferBase((int)37074, (int)7, (int)this.asn);
        GL30.glBindVertexArray((int)db.iW.aeI());
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        GL15.glBindBuffer((int)37074, (int)0);
        this.Mj();
    }

    private void Mj() {
        this.dS = new OP(LG.getVertexShader(), LG.getFragmentShader(), false, false);
        if (this.dS.getProgram() == -1) {
            return;
        }
        this.dS.RE();
        lF = true;
        this.dS.enable();
        this.dS.dp("viewMatrix");
        this.dS.dp("modelMatrix");
        this.dS.dp("defaultSampler");
        this.dS.dp("lightmapSampler");
        this.dS.dp("glintTexture");
        this.dS.dp("glintMatrixFirst");
        this.dS.dp("glintMatrixSecond");
        this.dS.dp("fogStart");
        this.dS.dp("fogEnd");
        this.dS.dp("fogColor");
        this.dS.dp("fogDensity");
        this.dS.dp("fogType");
        this.dS.dp("projectionMatrix");
        GL20.glUniform1i((int)this.dS.dq("defaultSampler"), (int)0);
        GL20.glUniform1i((int)this.dS.dq("lightmapSampler"), (int)1);
        GL20.glUniform1i((int)this.dS.dq("glintTexture"), (int)2);
        this.dS.disable();
    }

    public void render() {
        Object object;
        int n2;
        if (this.asi.isEmpty()) {
            return;
        }
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        db.iW.dM(true);
        db.iW.adY();
        db.iW.dh(33986);
        db.iW.aem();
        db.minecraft.UM().q(WN.aMz);
        db.iW.dh(33984);
        this.dS.enable();
        this.gt();
        this.asg.bind();
        this.updateUniforms();
        aF.glPushMatrix(false);
        Matrix4f matrix4f = aF.getMatrix(5888);
        FloatBuffer floatBuffer = aF.getMatrixBuffer(5888);
        int n3 = this.dS.dq("modelMatrix");
        int n4 = this.asi.size();
        for (n2 = 0; n2 < n4; ++n2) {
            a a2 = this.asi.get(n2);
            object = a2.asu.asw.asU;
            matrix4f.set((Matrix4fc)a2.ast);
            aF.matrixToBuffer(5888);
            db.jh.glUniformMatrix4(n3, false, floatBuffer);
            GL42.glDrawArraysInstancedBaseInstance((int)7, (int)(((h)object).start / 24), (int)(((h)object).length / 24), (int)1, (int)n2);
        }
        int n5 = this.asj.size();
        for (n2 = 0; n2 < n5; ++n2) {
            object = this.asj.get(n2);
            h h2 = ((a)object).asu.asw.asU;
            matrix4f.set((Matrix4fc)((a)object).ast);
            aF.matrixToBuffer(5888);
            db.jh.glUniformMatrix4(n3, false, floatBuffer);
            GL42.glDrawArraysInstancedBaseInstance((int)7, (int)(h2.start / 24), (int)(h2.length / 24), (int)1, (int)(n2 + n4));
        }
        aF.glPopMatrix(false);
        GL30.glBindVertexArray((int)db.iW.aeI());
        this.dS.disable();
        db.iW.aea();
        db.iW.dh(33986);
        db.iW.aen();
        db.iW.dh(33984);
        this.asi.clear();
        this.asj.clear();
        this.asm.clear();
    }

    private void gt() {
        try {
            this.asl.clear();
            this.v(this.asi);
            this.v(this.asj);
            this.asl.flip();
            GL15.glBindBuffer((int)34962, (int)this.asp);
            int n2 = this.asl.getByteBuffer().remaining();
            if (this.asq == -1 || n2 > this.asq || n2 < this.asq / 2) {
                GL15.glBufferData((int)34962, (ByteBuffer)this.asl.getByteBuffer(), (int)35048);
                this.asq = n2;
            } else {
                GL15.glBufferSubData((int)34962, (long)0L, (ByteBuffer)this.asl.getByteBuffer());
            }
            GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
            this.asm.flip();
            GL15.glBindBuffer((int)37074, (int)this.asn);
            n2 = this.asm.getByteBuffer().remaining();
            if (this.aso == -1 || n2 > this.aso || n2 < this.aso / 2) {
                GL15.glBufferData((int)37074, (ByteBuffer)this.asm.getByteBuffer(), (int)35048);
                this.aso = n2;
            } else {
                GL15.glBufferSubData((int)37074, (long)0L, (ByteBuffer)this.asm.getByteBuffer());
            }
            GL15.glBindBuffer((int)37074, (int)0);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public void v(List<a> list) {
        for (a a2 : list) {
            int n2 = (a2.asu.asx ? 1 : 0) << 24 | (a2.ass ? 1 : 0) << 16 | a2.asr;
            int n3 = a2.color;
            int n4 = n3 >> 16 & 0xFF;
            int n5 = n3 >> 8 & 0xFF;
            int n6 = n3 & 0xFF;
            n3 = 0xFF000000 | n6 << 16 | n5 << 8 | n4;
            this.asl.putInt(n2);
            this.asl.putInt(a2.asu.asx ? a2.asv : n3);
            this.asl.putInt(a2.asu.asw.asU.start / 24);
            U u2 = a2.glintColor.Ay();
            this.asl.putInt(u2.getAlpha() | u2.getBlue() << 16 | u2.getGreen() << 8 | u2.getRed());
        }
    }

    public c m(Object object) {
        return this.ash.get(object);
    }

    public c b(Object object, boolean bl2) {
        this.ask.flip();
        e e2 = this.asg.b(this.ask.getByteBuffer());
        this.ask.clear();
        c c2 = new c(e2, bl2);
        this.ash.put(object, c2);
        return c2;
    }

    public void a(int n2, int n3, boolean bl2, aCN aCN2, boolean bl3, c c2, Matrix4f matrix4f, int n4) {
        if (bl3) {
            this.asi.add(new a(n2, n3, bl2, aCN2, matrix4f, c2, n4));
        } else {
            this.asj.add(new a(n2, n3, bl2, aCN2, matrix4f, c2, n4));
        }
    }

    private void updateUniforms() {
        aF.matrixToBuffer(5888);
        db.jh.glUniformMatrix4(this.dS.dq("viewMatrix"), false, aF.getMatrixBuffer(5888));
        aF.matrixToBuffer(5889);
        db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, aF.getMatrixBuffer(5889));
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        f f2 = yl2.getAnimations();
        boolean bl2 = f2.isEnabled() && f2.bcW().isTrue();
        long l2 = bl2 ? 2000L : 3000L;
        long l3 = System.currentTimeMillis();
        float f3 = (float)(l3 % 4873L) / 4873.0f / 4.0f;
        float f4 = bl2 ? f3 : -f3;
        Matrix4f matrix4f = bi.bBW();
        matrix4f.scale(8.0f);
        matrix4f.translate((float)(l3 % l2) / (float)l2 / 8.0f, 0.0f, 0.0f);
        matrix4f.rotate((float)Math.toRadians(bl2 ? -120.0 : -50.0), 0.0f, 0.0f, 1.0f);
        Matrix4f matrix4f2 = bi.bBW();
        matrix4f2.scale(bl2 ? 4.0f : 8.0f);
        matrix4f2.translate(f4, 0.0f, 0.0f);
        matrix4f2.rotate((float)Math.toRadians(10.0), 0.0f, 0.0f, 1.0f);
        aF.glPushMatrix(false);
        aF.getMatrix(5888).set((Matrix4fc)matrix4f);
        aF.matrixToBuffer(5888);
        db.jh.glUniformMatrix4(this.dS.dq("glintMatrixFirst"), false, aF.getMatrixBuffer(5888));
        aF.getMatrix(5888).set((Matrix4fc)matrix4f2);
        aF.matrixToBuffer(5888);
        db.jh.glUniformMatrix4(this.dS.dq("glintMatrixSecond"), false, aF.getMatrixBuffer(5888));
        aF.glPopMatrix(false);
        GL20.glUniform1f((int)this.dS.dq("fogStart"), (float)db.iW.aee());
        GL20.glUniform1f((int)this.dS.dq("fogEnd"), (float)db.iW.aef());
        GL20.glUniform4f((int)this.dS.dq("fogColor"), (float)VQ.adD(), (float)VQ.adE(), (float)VQ.adF(), (float)VQ.adG());
        GL20.glUniform1f((int)this.dS.dq("fogDensity"), (float)db.iW.aeg());
        GL20.glUniform1i((int)this.dS.dq("fogType"), (int)(!VQ.adC() ? 0 : db.iW.aed().ordinal()));
    }

    public void reload() {
        this.dS.delete();
        this.Mj();
    }

    public aJ Mk() {
        return this.ask;
    }

    public aJ Ml() {
        return this.asm;
    }

    public static boolean Mm() {
        return lF && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue() && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().booleanValue() && !WF.aif() && (db.minecraft.US() == null || db.minecraft.US() != null && !db.minecraft.US().afJ().isInventoryType());
    }

    private static class b
    implements Runnable {
        private b() {
        }

        @Override
        public void run() {
            int n2 = 24;
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)n2, (long)0L);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)n2, (long)12L);
            GL20.glEnableVertexAttribArray((int)2);
            GL20.glVertexAttribPointer((int)2, (int)4, (int)5120, (boolean)true, (int)n2, (long)20L);
        }

        /* synthetic */ b(LF lF2) {
            this();
        }
    }

    private static class a {
        int color;
        int asr;
        boolean ass;
        aCN glintColor;
        Matrix4f ast;
        c asu;
        int asv;

        public a(int n2, int n3, boolean bl2, aCN aCN2, Matrix4f matrix4f, c c2, int n4) {
            this.color = n2;
            this.asr = n3;
            this.ass = bl2;
            this.glintColor = aCN2;
            this.ast = matrix4f;
            this.asu = c2;
            this.asv = n4;
        }
    }

    public static class c {
        e asw;
        boolean asx;

        public c(e e2, boolean bl2) {
            this.asw = e2;
            this.asx = bl2;
        }

        public boolean Mn() {
            return this.asx;
        }
    }
}

