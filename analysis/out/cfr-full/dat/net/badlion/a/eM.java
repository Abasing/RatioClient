/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.OP;
import net.badlion.a.UI;
import net.badlion.a.WF;
import net.badlion.a.aJv;
import net.badlion.a.aKt;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eF;
import net.badlion.a.en;
import net.badlion.a.eo;
import net.badlion.a.ep;
import net.badlion.a.eq;
import net.badlion.a.er;
import net.badlion.clientcommon.hooks.k;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bi;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class em {
    private static er pa;
    public String name;
    private final eF.c pb;
    public eA pc;
    private FloatBuffer pd;
    private FloatBuffer pe;
    private FloatBuffer pf;
    protected FloatBuffer pg;
    private IntBuffer ph;
    private FloatBuffer pi;
    private int lG;
    private int pj;
    private long pk;
    private int pl;
    private final int pm;

    public em(String string, eF.c c2) {
        this.name = string;
        this.pb = c2;
        this.pc = this.pb.kp();
        this.pc.kf();
        this.pm = this.pb.ko().length;
    }

    private void jW() {
        if (pa == null) {
            pa = new er();
        }
        this.pd = BufferUtils.createFloatBuffer((int)this.pb.kj().length);
        this.pd.put(this.pb.kj()).flip();
        this.pe = BufferUtils.createFloatBuffer((int)this.pb.kl().length);
        this.pe.put(this.pb.kl()).flip();
        this.pf = BufferUtils.createFloatBuffer((int)this.pb.kk().length);
        this.pf.put(this.pb.kk()).flip();
        IntBuffer intBuffer = BufferUtils.createIntBuffer((int)this.pb.ko().length);
        intBuffer.put(this.pb.ko()).flip();
        this.pg = BufferUtils.createFloatBuffer((int)320);
        this.ph = BufferUtils.createIntBuffer((int)this.pb.kn().length);
        this.ph.put(this.pb.kn()).flip();
        this.pi = BufferUtils.createFloatBuffer((int)this.pb.km().length);
        this.pi.put(this.pb.km()).flip();
        this.lG = aKt.bDY();
        aKt.iO(this.lG);
        this.pj = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.pj);
        GL15.glBufferData((int)34962, (long)((long)this.pd.remaining() * 4L + (long)this.pe.remaining() * 4L + (long)this.pf.remaining() * 4L + (long)this.ph.remaining() * 4L + (long)this.pi.remaining() * 4L), (int)35044);
        long l2 = 0L;
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)4, (int)5126, (boolean)false, (int)16, (long)0L);
        GL15.glBufferSubData((int)34962, (long)l2, (FloatBuffer)this.pd);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glVertexAttribPointer((int)1, (int)3, (int)5126, (boolean)false, (int)12, (long)(l2 += (long)this.pd.remaining() * 4L));
        GL15.glBufferSubData((int)34962, (long)l2, (FloatBuffer)this.pe);
        GL20.glEnableVertexAttribArray((int)2);
        GL20.glVertexAttribPointer((int)2, (int)2, (int)5126, (boolean)false, (int)8, (long)(l2 += (long)this.pe.remaining() * 4L));
        this.pk = l2;
        GL15.glBufferSubData((int)34962, (long)this.pk, (FloatBuffer)this.pf);
        GL20.glEnableVertexAttribArray((int)3);
        GL20.glVertexAttribPointer((int)3, (int)4, (int)5124, (boolean)false, (int)16, (long)(l2 += (long)this.pf.remaining() * 4L));
        GL15.glBufferSubData((int)34962, (long)l2, (IntBuffer)this.ph);
        GL20.glEnableVertexAttribArray((int)4);
        GL20.glVertexAttribPointer((int)4, (int)4, (int)5126, (boolean)false, (int)16, (long)(l2 += (long)this.ph.remaining() * 4L));
        GL15.glBufferSubData((int)34962, (long)l2, (FloatBuffer)this.pi);
        this.pl = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34963, (int)this.pl);
        GL15.glBufferData((int)34963, (IntBuffer)intBuffer, (int)35044);
        aKt.iO(db.iW.aeI());
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        GL15.glBindBuffer((int)34963, (int)db.iW.aeK());
        this.pb.free();
    }

    public void delete() {
        GL15.glDeleteBuffers((int)this.pj);
        GL15.glDeleteBuffers((int)this.pl);
        this.pd = null;
        this.pe = null;
        this.pf = null;
        this.ph = null;
        this.pi = null;
        aKt.iO(db.iW.aeI());
        aKt.iP(this.lG);
    }

    public void jX() {
        if (db.getInstance().fr().legacyGL() ? !WF.aif() : k.KV() <= 0) {
            return;
        }
        if (this.pd == null) {
            this.jW();
        }
        Vector4f vector4f = bi.bBT();
        Vector4f vector4f2 = bi.G(0.0f, 0.0f, 0.0f, 0.0f);
        Vector3f vector3f = bi.bBQ();
        Vector3f vector3f2 = bi.N(0.0f, 0.0f, 0.0f);
        float[] fArray = this.pb.kj();
        float[] fArray2 = new float[fArray.length];
        float[] fArray3 = this.pb.kl();
        float[] fArray4 = new float[fArray3.length];
        Matrix4f[] matrix4fArray = this.pc.pH;
        int n2 = fArray2.length / 4;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = 0;
            for (int i3 = 0; i3 < 4; ++i3) {
                float f2 = this.pi.get(i2 * 4 + i3);
                if (!(f2 > 0.0f)) continue;
                int n4 = this.ph.get(i2 * 4 + i3);
                vector4f.set(fArray[i2 * 4], fArray[i2 * 4 + 1], fArray[i2 * 4 + 2], 1.0f);
                matrix4fArray[n4].transform(vector4f);
                vector4f2.add((Vector4fc)vector4f.mul(f2));
                vector3f.set(fArray3[i2 * 3], fArray3[i2 * 3 + 1], fArray3[i2 * 3 + 2]);
                matrix4fArray[n4].transformDirection(vector3f);
                vector3f2.add((Vector3fc)vector3f.mul(f2));
                ++n3;
            }
            if (n3 == 0) {
                vector4f2.set(fArray[i2 * 4], fArray[i2 * 4 + 1], fArray[i2 * 4 + 2], 1.0f);
                vector3f2.set(fArray3[i2 * 3], fArray3[i2 * 3 + 1], fArray3[i2 * 3 + 2]);
            }
            fArray2[i2 * 4] = vector4f2.x;
            fArray2[i2 * 4 + 1] = vector4f2.y;
            fArray2[i2 * 4 + 2] = vector4f2.z;
            fArray2[i2 * 4 + 3] = vector4f2.w;
            fArray4[i2 * 3] = vector3f2.x;
            fArray4[i2 * 3 + 1] = vector3f2.y;
            fArray4[i2 * 3 + 2] = vector3f2.z;
            vector4f2.set(0.0f, 0.0f, 0.0f, 0.0f);
            vector3f2.set(0.0f, 0.0f, 0.0f);
        }
        this.b(fArray2);
        this.c(fArray4);
    }

    private void b(float[] fArray) {
        this.pd.clear();
        this.pd.put(fArray).flip();
    }

    private void c(float[] fArray) {
        this.pe.clear();
        this.pe.put(fArray).flip();
    }

    public void a(eq eq2) {
        this.a(eq2, null, null);
    }

    public void a(eq eq2, String string, UI uI2) {
        if (eq2 == null || !eq2.visible) {
            return;
        }
        if (this.pd == null) {
            this.jW();
        }
        if (db.getInstance().fr().legacyGL() && WF.aif()) {
            this.b(eq2);
            return;
        }
        eq2.ka();
        if (k.KV() > 0) {
            this.b(eq2, string, uI2);
            return;
        }
        this.e(eq2);
    }

    private void b(eq eq2, String string, UI uI2) {
        Runnable runnable = () -> {
            GL15.glBindBuffer((int)34963, (int)this.pl);
            GL11.glDrawElements((int)4, (int)this.pm, (int)5125, (long)0L);
            GL15.glBindBuffer((int)34963, (int)db.iW.aeK());
        };
        Object object = eq2.po == null || string == null || uI2 == null ? null : eq2.po.getResourceLocation();
        k.b<Vector4f> b2 = new k.b<Vector4f>(new en(this, this.pm, 4, 0, this.pd), new eo(this, this.pm, 2, 0, this.pf), new ep(this, this.pm, 3, 0, this.pe), runnable, true, null);
        b2.apa = object;
        b2.apb = string;
        b2.qw = uI2;
        k.aoS.renderAsEntity(b2);
    }

    private void b(eq eq2) {
        if (eq2 == null) {
            this.jY();
            return;
        }
        this.c(eq2);
        this.jY();
        if (eq2.po != null) {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.minecraft.UM().q(eq2.po);
            this.jY();
        }
        this.d(eq2);
    }

    private void jY() {
        GL11.glVertexPointer((int)4, (int)5126, (int)16, (long)aJv.getAddress(this.pd));
        GL11.glNormalPointer((int)5126, (int)12, (long)aJv.getAddress(this.pe));
        GL15.glBindBuffer((int)34962, (int)this.pj);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)8, (long)this.pk);
        GL11.glEnableClientState((int)32884);
        GL11.glEnableClientState((int)32885);
        GL11.glEnableClientState((int)32888);
        GL15.glBindBuffer((int)34963, (int)this.pl);
        GL11.glDrawElements((int)4, (int)this.pm, (int)5125, (long)0L);
        GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        GL15.glBindBuffer((int)34963, (int)db.iW.aeK());
        GL11.glDisableClientState((int)32884);
        GL11.glDisableClientState((int)32885);
        GL11.glDisableClientState((int)32888);
    }

    private void c(eq eq2) {
        if (eq2 == null || !eq2.visible) {
            return;
        }
        eq2.ka();
        int n2 = eq2.color;
        float f2 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n2 & 0xFF) / 255.0f;
        db.iW.color(f2, f3, f4, eq2.alpha);
        if (eq2.smooth) {
            db.iW.dg(7425);
        }
    }

    private void d(eq eq2) {
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (eq2 == null) {
            return;
        }
        if (eq2.smooth) {
            db.iW.dg(7424);
        }
    }

    private void e(eq eq2) {
        db.iW.dh(33985);
        aF.bindLightmap();
        eq2.kb();
        db.iW.dh(33984);
        OP oP2 = pa.getShaderProgram();
        oP2.enable();
        pa.a(eq2, this);
        db.iW.adZ();
        db.iW.adY();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        aKt.iO(this.lG);
        GL11.glDrawElements((int)4, (int)this.pm, (int)5125, (long)0L);
        aKt.iO(db.iW.aeI());
        oP2.disable();
    }
}

