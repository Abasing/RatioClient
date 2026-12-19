/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import net.badlion.a.Nd;
import net.badlion.a.Nf;
import net.badlion.a.OP;
import net.badlion.a.OQ;
import net.badlion.a.WF;
import net.badlion.a.Wf;
import net.badlion.a.aKq;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class zh {
    private Integer Vw;
    private Nd lC;
    private OP Vx;
    private int resolution;
    private int Vy;
    private int direction;
    private boolean Vz = false;
    private boolean VA = false;
    private int VB = -1;
    private int VC = -1;
    private int VD = -1;
    private OQ VE;

    public zh() {
        this(null);
    }

    public zh(Integer n2) {
        this.Vw = n2;
        if (aKq.bDS() || aKq.bDT()) {
            this.Vx = this.AF();
            if (this.Vx.getProgram() == -1) {
                return;
            }
            this.Vz = true;
            this.resolution = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"resolution");
            int n3 = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"image");
            this.Vy = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"radius");
            this.direction = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"direction");
            this.Vx.enable();
            GL20.glUniform1i((int)n3, (int)0);
            this.Vx.disable();
            boolean bl2 = this.VA = db.iW.aeA() || db.iW.aeH();
            if (this.VA) {
                this.lC = db.jm.ax(db.minecraft.UH(), db.minecraft.UI());
                if (db.getInstance().fr().is1_17AndUp()) {
                    this.VE = new OQ();
                }
            }
        }
    }

    public void an(float f2) {
        if (!this.Vz || !this.VA) {
            return;
        }
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        if (this.lC.getWidth() != n2 || this.lC.getHeight() != n3) {
            this.lC.as(n2, n3);
        }
        this.Vx.enable();
        db.iW.aej();
        db.iW.adZ();
        db.iW.o(770, 771, 770, 771);
        db.iW.adT();
        GL20.glUniform2f((int)this.resolution, (float)n2, (float)n3);
        GL20.glUniform2f((int)this.resolution, (float)n2, (float)n3);
        GL20.glUniform1f((int)this.Vy, (float)f2);
        for (int i2 = 0; i2 < 2; ++i2) {
            this.aF(Nf.GL_READ_FRAMEBUFFER);
            db.jm.aA(Nf.GL_DRAW_FRAMEBUFFER, this.lC.getId());
            GL11.glClear((int)16640);
            db.jm.b(0, 0, n2, n3, 0, 0, n2, n3, 16384, 9728);
            this.aF(Nf.GL_DRAW_FRAMEBUFFER);
            GL20.glUniform2f((int)this.direction, (float)(1 - i2), (float)i2);
            db.iW.aes();
            db.iW.cw(this.lC.cd(0).getId());
            this.AE();
            db.iW.aet();
        }
        this.Vx.disable();
    }

    public void a(float f2, int n2, int n3, int n4, int n5) {
        if (!this.Vz) {
            return;
        }
        int n6 = db.minecraft.UH();
        int n7 = db.minecraft.UI();
        if (this.VC != n6 || this.VD != n7 || this.VB == -1) {
            if (this.VB != -1) {
                GL11.glDeleteTextures((int)this.VB);
            }
            this.VB = GL11.glGenTextures();
            this.VC = n6;
            this.VD = n7;
            db.iW.cw(this.VB);
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n6, (int)n7, (int)0, (int)6408, (int)5121, (ByteBuffer)null);
            GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
            GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
            GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
            GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
        } else {
            db.iW.cw(this.VB);
        }
        db.iW.aej();
        db.iW.adZ();
        db.iW.o(770, 771, 770, 771);
        db.iW.adT();
        GL11.glCopyTexImage2D((int)3553, (int)0, (int)6408, (int)0, (int)0, (int)n6, (int)n7, (int)0);
        GL11.glClear((int)256);
        cc.V(n2, n3, n4, n5);
        this.Vx.enable();
        GL20.glUniform2f((int)this.resolution, (float)n6, (float)n7);
        GL20.glUniform1f((int)this.Vy, (float)f2);
        for (int i2 = 0; i2 < 2; ++i2) {
            GL20.glUniform2f((int)this.direction, (float)(1 - i2), (float)i2);
            db.iW.cw(this.VB);
            this.AE();
            GL11.glCopyTexImage2D((int)3553, (int)0, (int)6408, (int)0, (int)0, (int)n6, (int)n7, (int)0);
        }
        this.Vx.disable();
        cc.bCY();
        db.iW.cw(0);
    }

    private void aF(int n2) {
        int n3 = db.minecraft.Vv().getId();
        if (WF.aic() && db.getInstance().fr().is1_8AndUp() && !db.getInstance().fr().is1_14AndUp()) {
            n3 = 0;
        }
        db.jm.aA(n2, this.Vw == null ? n3 : this.Vw);
    }

    public void b(int n2, int n3, int n4, int n5, int n6) {
        if (!this.Vz || n2 == -1 || WF.aic()) {
            return;
        }
        db.jm.aA(Nf.GL_READ_FRAMEBUFFER, n2);
        this.aF(Nf.GL_DRAW_FRAMEBUFFER);
        GL11.glClear((int)16640);
        db.jm.b(n3, n4, n3 + n5, n4 + n6, n3, n4, n3 + n5, n4 + n6, 16384, 9728);
        db.jm.aA(Nf.GL_FRAMEBUFFER, n2);
    }

    public void c(int n2, int n3, int n4, int n5, int n6) {
        if (!this.Vz || n2 == -1 || WF.aic()) {
            return;
        }
        this.aF(Nf.GL_READ_FRAMEBUFFER);
        db.jm.aA(Nf.GL_DRAW_FRAMEBUFFER, n2);
        db.jm.b(n3, n4, n3 + n5, n4 + n6, n3, n4, n3 + n5, n4 + n6, 16384, 9728);
        db.jm.aA(Nf.GL_FRAMEBUFFER, n2);
    }

    public void j(int n2, int n3) {
        this.lC.as(n2, n3);
    }

    public boolean AD() {
        return this.Vz && this.VA;
    }

    public void f(Integer n2) {
        this.Vw = n2;
    }

    private void AE() {
        if (this.VE != null) {
            this.VE.RH();
        } else {
            Wf wf2 = db.ja;
            wf2.a(7, Wf.a.POSITION);
            wf2.A(-1.0, 1.0, 0.0).endVertex();
            wf2.A(1.0, 1.0, 0.0).endVertex();
            wf2.A(1.0, -1.0, 0.0).endVertex();
            wf2.A(-1.0, -1.0, 0.0).endVertex();
            wf2.RH();
        }
    }

    private OP AF() {
        if (aKq.bDU()) {
            return new OP("#version 120\n\nattribute vec3 position;\n\nvarying vec2 blurTextureCoords[11];\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n    vec2 centerTextureCoords = position.xy * 0.5 + 0.5;\n\n    float pixelSizeX = (1.0 / resolution.x) * direction.x;\n    float pixelSizeY = (1.0 / resolution.y) * direction.y;\n\n    for (int i=-5; i<=5; i++){\n        vec2 texCoord = centerTextureCoords + vec2(pixelSizeX * i * radius, pixelSizeY * i * radius);\n        blurTextureCoords[i+5] = texCoord;\n    }\n}", "#version 120\n\nvarying vec2 blurTextureCoords[11];\n\nuniform sampler2D image;\n\nvoid main() {\n    vec4 color = vec4(0.0);\n    color += texture2D(image, blurTextureCoords[0]) * 0.0093;\n    color += texture2D(image, blurTextureCoords[1]) * 0.028002;\n    color += texture2D(image, blurTextureCoords[2]) * 0.065984;\n    color += texture2D(image, blurTextureCoords[3]) * 0.121703;\n    color += texture2D(image, blurTextureCoords[4]) * 0.175713;\n    color += texture2D(image, blurTextureCoords[5]) * 0.198596;\n    color += texture2D(image, blurTextureCoords[6]) * 0.175713;\n    color += texture2D(image, blurTextureCoords[7]) * 0.121703;\n    color += texture2D(image, blurTextureCoords[8]) * 0.065984;\n    color += texture2D(image, blurTextureCoords[9]) * 0.028002;\n    color += texture2D(image, blurTextureCoords[10]) * 0.0093;\n    gl_FragColor = vec4(color.rgb, 1.0);\n}", false);
        }
        return new OP("#version 150\n\nin vec3 position;\n\nout vec2 blurTextureCoords[11];\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n    vec2 centerTextureCoords = position.xy * 0.5 + 0.5;\n\n    float pixelSizeX = (1.0 / resolution.x) * direction.x;\n    float pixelSizeY = (1.0 / resolution.y) * direction.y;\n\n    for (int i=-5; i<=5; i++){\n        vec2 texCoord = centerTextureCoords + vec2(pixelSizeX * i * radius, pixelSizeY * i * radius);\n        blurTextureCoords[i+5] = texCoord;\n    }\n}", "#version 150\n\nin vec2 blurTextureCoords[11];\n\nout vec4 FragColor;\n\nuniform sampler2D image;\n\nvoid main() {\n    vec4 color = vec4(0.0);\n    color += texture(image, blurTextureCoords[0]) * 0.0093;\n    color += texture(image, blurTextureCoords[1]) * 0.028002;\n    color += texture(image, blurTextureCoords[2]) * 0.065984;\n    color += texture(image, blurTextureCoords[3]) * 0.121703;\n    color += texture(image, blurTextureCoords[4]) * 0.175713;\n    color += texture(image, blurTextureCoords[5]) * 0.198596;\n    color += texture(image, blurTextureCoords[6]) * 0.175713;\n    color += texture(image, blurTextureCoords[7]) * 0.121703;\n    color += texture(image, blurTextureCoords[8]) * 0.065984;\n    color += texture(image, blurTextureCoords[9]) * 0.028002;\n    color += texture(image, blurTextureCoords[10]) * 0.0093;\n    FragColor = vec4(color.rgb, 1.0);\n}", false);
    }
}

