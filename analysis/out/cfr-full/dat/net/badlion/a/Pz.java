/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.Nd;
import net.badlion.a.Nf;
import net.badlion.a.OP;
import net.badlion.a.OQ;
import net.badlion.a.PA;
import net.badlion.a.aKq;
import net.badlion.a.db;
import org.joml.Vector2f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class Pz {
    private Nd aFI;
    private OP Vx = this.SH();
    private int resolution;
    private int alI;
    private int Vy;
    private int direction;
    private float aFJ;
    private OQ VE;

    public Pz(float f2, Vector2f vector2f) {
        if (this.Vx.getProgram() == -1) {
            return;
        }
        this.resolution = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"resolution");
        this.alI = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"image");
        this.Vy = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"radius");
        this.direction = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"direction");
        int n2 = (int)((float)db.minecraft.UH() / f2);
        int n3 = (int)((float)db.minecraft.UI() / f2);
        this.aFI = db.jm.a(n2, n3, new PA(this));
        Nf.at(Nf.GL_FRAMEBUFFER, 0);
        this.Vx.enable();
        GL20.glUniform2f((int)this.resolution, (float)n2, (float)n3);
        GL20.glUniform1i((int)this.alI, (int)0);
        GL20.glUniform1f((int)this.Vy, (float)1.0f);
        GL20.glUniform2f((int)this.direction, (float)vector2f.x, (float)vector2f.y);
        this.Vx.disable();
        this.aFJ = f2;
        this.VE = new OQ();
    }

    public void d(int n2, float f2) {
        this.Vx.enable();
        int n3 = (int)((float)db.minecraft.UH() / this.aFJ);
        int n4 = (int)((float)db.minecraft.UI() / this.aFJ);
        if (this.aFI.getWidth() != n3 || this.aFI.getHeight() != n4) {
            this.aFI.as(n3, n4);
            GL20.glUniform2f((int)this.resolution, (float)n3, (float)n4);
        }
        db.iW.aej();
        db.iW.adZ();
        db.iW.o(770, 771, 770, 771);
        db.iW.adT();
        Nf.at(Nf.GL_FRAMEBUFFER, this.aFI.getId());
        GL11.glViewport((int)0, (int)0, (int)this.aFI.getWidth(), (int)this.aFI.getHeight());
        GL11.glClear((int)16384);
        db.iW.cw(n2);
        GL20.glUniform1f((int)this.Vy, (float)f2);
        this.VE.RH();
        this.Vx.disable();
    }

    public void bR(float f2) {
        this.aFJ = f2;
    }

    public int SI() {
        return this.aFI.cd(0).getId();
    }

    private OP SH() {
        if (aKq.bDU()) {
            return new OP("#version 120\n\nattribute vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}", "#version 120\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\nuniform sampler2D image;\n\nfloat gaussian(float x, float sigma) {\n    return 0.39894 * exp(-0.5 * x * x / (sigma * sigma)) / sigma;\n}\n\nvoid main() {\n    vec2 uv = gl_FragCoord.xy / resolution;\n    vec2 pixelSize = direction / resolution;\n    float sigma = radius * 0.5;\n    vec3 sum = vec3(0.0);\n    vec3 accumulation = vec3(0.0);\n    for (float i = -radius; i <= radius; i++){\n        float weight = gaussian(i, sigma);\n        accumulation += texture2D(image, uv + pixelSize * i).xyz * weight;\n        sum += weight;\n    }\n    vec3 color = accumulation / sum;\n    gl_FragColor = vec4(color, 1.0);\n}", false);
        }
        return new OP("#version 150\n\nin vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}", "#version 150\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\nuniform sampler2D image;\n\nout vec4 FragColor;\n\nfloat gaussian(float x, float sigma) {\n    return 0.39894 * exp(-0.5 * x * x / (sigma * sigma)) / sigma;\n}\n\nvoid main() {\n    vec2 uv = gl_FragCoord.xy / resolution;\n    vec2 pixelSize = direction / resolution;\n    float sigma = radius * 0.5;\n    vec3 sum = vec3(0.0);\n    vec3 accumulation = vec3(0.0);\n    for (float i = -radius; i <= radius; i++){\n        float weight = gaussian(i, sigma);\n        accumulation += texture(image, uv + pixelSize * i).xyz * weight;\n        sum += weight;\n    }\n    vec3 color = accumulation / sum;\n    FragColor = vec4(color, 1.0);\n}", false);
    }
}

