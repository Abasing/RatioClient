/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.Nc;
import net.badlion.a.Nd;
import net.badlion.a.OP;
import net.badlion.a.Wf;
import net.badlion.a.Wj;
import net.badlion.a.XG;
import net.badlion.a.awr;
import net.badlion.a.aws;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class awq {
    private final Nd ckl;
    private final Nd ckm;
    private final Nd ckn;
    private final Nd cko;
    private final Wj ckp;
    private final int lG;
    private long ckq = -1L;

    public awq() {
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        this.ckl = db.jm.aw(n2, n3);
        this.ckm = db.jm.aw(n2, n3);
        this.ckn = this.bK(n2, n3);
        this.cko = this.bK(n2, n3);
        this.lG = GL30.glGenVertexArrays();
        int n4 = GL15.glGenBuffers();
        float[] fArray = new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f};
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)fArray.length);
        floatBuffer.put(fArray);
        floatBuffer.flip();
        GL30.glBindVertexArray((int)this.lG);
        GL15.glBindBuffer((int)34962, (int)n4);
        GL15.glBufferData((int)34962, (FloatBuffer)floatBuffer, (int)35044);
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)2, (int)5126, (boolean)false, (int)0, (long)0L);
        GL30.glBindVertexArray((int)db.iW.aeI());
        GL15.glBindBuffer((int)34962, (int)0);
        this.ckp = new Wj().dR(false).dQ(false).dP(false).dO(false).dN(false).q(770, 771, 770, 771);
    }

    private Nd bK(int n2, int n3) {
        return db.jm.a(n2, n3, nd2 -> db.jm.a((Nd)nd2, Nc.b.TEXTURE, Nc.c.COLOR_FLOAT, new Nc.a(), 0));
    }

    public void bkc() {
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        if (this.ckl.getWidth() != n2 || this.ckl.getHeight() != n3) {
            this.ckl.as(n2, n3);
            this.ckm.as(n2, n3);
            this.ckn.as(n2, n3);
            this.cko.as(n2, n3);
        }
        int n4 = this.bkf();
        GL30.glBindFramebuffer((int)36008, (int)n4);
        GL30.glBindFramebuffer((int)36009, (int)this.ckl.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n2, (int)n3, (int)0, (int)0, (int)n2, (int)n3, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)db.minecraft.VY());
        GL30.glBindFramebuffer((int)36009, (int)n4);
    }

    public void dA(float f2) {
        int n2 = db.iW.aeN();
        int n3 = db.minecraft.UH();
        int n4 = db.minecraft.UI();
        int n5 = this.bkf();
        this.bkd();
        this.ckp.setup();
        this.bke();
        GL30.glBindFramebuffer((int)36008, (int)n5);
        GL30.glBindFramebuffer((int)36009, (int)this.ckm.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n3, (int)n4, (int)0, (int)0, (int)n3, (int)n4, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)db.minecraft.VY());
        long l2 = System.nanoTime() / 1000L;
        long l3 = this.ckq == -1L ? 33L : l2 - this.ckq;
        this.ckq = l2;
        GL30.glBindFramebuffer((int)36009, (int)this.cko.getId());
        this.dB((float)this.ap((long)((float)l3 * XG.e(f2, 40.0f, 5.0f))));
        GL30.glBindFramebuffer((int)36008, (int)this.cko.getId());
        GL30.glBindFramebuffer((int)36009, (int)this.ckn.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n3, (int)n4, (int)0, (int)0, (int)n3, (int)n4, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)db.minecraft.VY());
        GL30.glBindFramebuffer((int)36009, (int)this.ckl.getId());
        aF.matrixMode(5889);
        aF.glPushMatrix();
        aF.identity();
        aF.matrixMode(5888);
        aF.glPushMatrix();
        aF.identity();
        db.iW.adT();
        db.iW.adZ();
        db.iW.aW(770, 771);
        db.iW.cw(this.ckn.cd(0).getId());
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_TEX_COLOR);
        wf2.A(-1.0, 1.0, 0.0).b(0.0, 1.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        wf2.A(-1.0, -1.0, 0.0).b(0.0, 0.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        wf2.A(1.0, -1.0, 0.0).b(1.0, 0.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        wf2.A(1.0, 1.0, 0.0).b(1.0, 1.0).B(1.0f, 1.0f, 1.0f, 1.0f).endVertex();
        wf2.RH();
        aF.glPopMatrix();
        aF.matrixMode(5889);
        aF.glPopMatrix();
        aF.matrixMode(5888);
        GL30.glBindFramebuffer((int)36008, (int)this.ckl.getId());
        GL30.glBindFramebuffer((int)36009, (int)n5);
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n3, (int)n4, (int)0, (int)0, (int)n3, (int)n4, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)n2);
        db.iW.cw(0);
        this.ckp.clear();
    }

    private void bkd() {
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        int n4 = this.bkf();
        GL30.glBindFramebuffer((int)36008, (int)n4);
        GL30.glBindFramebuffer((int)36009, (int)this.ckm.getId());
        GL30.glBlitFramebuffer((int)0, (int)0, (int)n2, (int)n3, (int)0, (int)0, (int)n2, (int)n3, (int)16384, (int)9728);
        GL30.glBindFramebuffer((int)36008, (int)db.minecraft.VY());
        GL30.glBindFramebuffer((int)36009, (int)n4);
    }

    private void bke() {
        OP oP2 = aws.bki();
        oP2.enable();
        db.iW.dh(33989);
        db.iW.cw(this.ckl.cd(0).getId());
        db.iW.dh(33990);
        db.iW.cw(this.ckm.cd(0).getId());
        GL30.glBindVertexArray((int)this.lG);
        GL11.glDrawArrays((int)4, (int)0, (int)6);
        GL30.glBindVertexArray((int)db.iW.aeI());
        oP2.disable();
        db.iW.cw(0);
        db.iW.dh(33989);
        db.iW.cw(0);
        db.iW.dh(33984);
    }

    private void dB(float f2) {
        OP oP2 = awr.bki();
        oP2.enable();
        GL20.glUniform1f((int)oP2.dq("dim"), (float)f2);
        db.iW.dh(33989);
        db.iW.cw(this.ckn.cd(0).getId());
        db.iW.dh(33990);
        db.iW.cw(this.ckm.cd(0).getId());
        GL30.glBindVertexArray((int)this.lG);
        GL11.glDrawArrays((int)4, (int)0, (int)6);
        GL30.glBindVertexArray((int)db.iW.aeI());
        oP2.disable();
        db.iW.cw(0);
        db.iW.dh(33989);
        db.iW.cw(0);
        db.iW.dh(33984);
    }

    private double ap(long l2) {
        double d2 = 0.1;
        int n2 = Math.round(1000000.0f / (float)l2);
        return Math.max(Math.pow(d2, 1.0 / (double)n2), 0.1);
    }

    public int bkf() {
        int n2 = db.minecraft.Vv().getId();
        if (n2 == -1) {
            return 0;
        }
        return n2;
    }
}

