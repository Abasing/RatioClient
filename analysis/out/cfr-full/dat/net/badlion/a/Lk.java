/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.IntBuffer;
import net.badlion.a.Ll;
import net.badlion.a.Lm;
import net.badlion.a.Ln;
import net.badlion.a.Nd;
import net.badlion.a.Nf;
import net.badlion.a.PB;
import net.badlion.a.Pz;
import net.badlion.a.WF;
import net.badlion.a.aCN;
import net.badlion.a.db;
import org.joml.Vector2f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class Lk {
    public static final aCN ard = new aCN(0);
    private static IntBuffer are = BufferUtils.createIntBuffer((int)2);
    private final float arf;
    private Nd arg;
    private Nd arh;
    private Nd ari;
    private Pz arj;
    private Pz ark;
    private PB arl;
    private boolean arm = false;
    private boolean arn = false;
    private boolean aro = false;

    public Lk(float f2) {
        this.arf = f2;
        if (!Nf.isSupported()) {
            return;
        }
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        this.arg = db.jm.a(n2, n3, new Ll(this));
        this.arh = db.jm.a(n2, n3, new Lm(this));
        this.ari = db.jm.a(n2, n3, new Ln(this));
        this.arj = new Pz(this.arf, new Vector2f(1.0f, 0.0f));
        this.ark = new Pz(this.arf, new Vector2f(0.0f, 1.0f));
        this.arl = new PB();
    }

    private void resize(int n2, int n3) {
        if (!this.isSupported()) {
            return;
        }
        this.arg.as(n2, n3);
        this.arh.as((int)((float)n2 / this.arf), (int)((float)n3 / this.arf));
        this.ari.as(n2, n3);
    }

    public void LK() {
        if (!this.isSupported() || this.arm) {
            return;
        }
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        this.resize(n2, n3);
        Nf.at(Nf.GL_READ_FRAMEBUFFER, db.minecraft.Vv().getId());
        Nf.at(Nf.GL_DRAW_FRAMEBUFFER, this.arg.getId());
        GL11.glDrawBuffer((int)Nf.GL_COLOR_ATTACHMENT0);
        GL11.glClear((int)16640);
        Nf.b(0, 0, n2, n3, 0, 0, n2, n3, 16640, 9728);
        Nf.at(Nf.GL_FRAMEBUFFER, this.arg.getId());
        db.minecraft.Va().adK();
        this.arm = true;
    }

    public void LL() {
        this.cZ(false);
    }

    public void cZ(boolean bl2) {
        if (!this.isSupported() || this.aro) {
            return;
        }
        if (bl2) {
            GL11.glDrawBuffer((int)Nf.GL_COLOR_ATTACHMENT1);
        } else {
            GL20.glDrawBuffers((IntBuffer)are);
        }
        this.aro = true;
        this.arn = true;
    }

    public void LM() {
        if (!this.isSupported() || !this.aro) {
            return;
        }
        GL11.glDrawBuffer((int)Nf.GL_COLOR_ATTACHMENT0);
        this.aro = false;
    }

    public void LN() {
        if (!this.isSupported() || !this.arm) {
            return;
        }
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        this.LM();
        Nf.at(Nf.GL_READ_FRAMEBUFFER, this.arg.getId());
        Nf.at(Nf.GL_DRAW_FRAMEBUFFER, db.minecraft.Vv().getId());
        Nf.b(0, 0, n2, n3, 0, 0, n2, n3, 16640, 9728);
        Nf.at(Nf.GL_FRAMEBUFFER, db.minecraft.Vv().getId());
        this.aro = false;
        this.arm = false;
    }

    public void G(float f2, float f3) {
        this.a(db.minecraft.Vv().getId(), f2, f3, ard);
    }

    public void a(float f2, float f3, aCN aCN2) {
        this.a(db.minecraft.Vv().getId(), f2, f3, aCN2);
    }

    public void a(int n2, float f2, float f3, aCN aCN2) {
        if (!this.isSupported() || !this.arn) {
            return;
        }
        int n3 = db.minecraft.UH();
        int n4 = db.minecraft.UI();
        db.iW.i(516, 0.0f);
        db.iW.adX();
        db.iW.adZ();
        db.iW.dM(false);
        GL11.glClearColor((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f);
        int n5 = (int)((float)n3 / this.arf);
        int n6 = (int)((float)n4 / this.arf);
        Nf.at(Nf.GL_READ_FRAMEBUFFER, this.arg.getId());
        Nf.at(Nf.GL_DRAW_FRAMEBUFFER, this.arh.getId());
        GL11.glReadBuffer((int)Nf.GL_COLOR_ATTACHMENT1);
        Nf.b(0, 0, n3, n4, 0, 0, n5, n6, 16384, 9729);
        GL11.glReadBuffer((int)Nf.GL_COLOR_ATTACHMENT0);
        this.arj.d(this.arh.cd(0).getId(), f2);
        this.ark.d(this.arj.SI(), f2);
        GL11.glViewport((int)0, (int)0, (int)n3, (int)n4);
        Nf.at(Nf.GL_READ_FRAMEBUFFER, n2);
        Nf.at(Nf.GL_DRAW_FRAMEBUFFER, this.ari.getId());
        GL11.glClear((int)16384);
        Nf.b(0, 0, n3, n4, 0, 0, n3, n4, 16384, 9728);
        Nf.at(Nf.GL_FRAMEBUFFER, n2);
        this.arl.a(this.ari.cd(0).getId(), this.ark.SI(), f3, aCN2);
        Nf.at(Nf.GL_DRAW_FRAMEBUFFER, this.arg.getId());
        GL20.glDrawBuffers((IntBuffer)are);
        GL11.glClearColor((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f);
        GL11.glClear((int)16640);
        Nf.at(Nf.GL_FRAMEBUFFER, n2);
        db.iW.adY();
        db.iW.dM(true);
        db.minecraft.Va().adK();
        db.iW.i(516, 0.1f);
        this.arn = false;
    }

    public boolean isSupported() {
        return !WF.aic() && !WF.aif() && Nf.isSupported();
    }

    static {
        are.put(Nf.GL_COLOR_ATTACHMENT0);
        are.put(Nf.GL_COLOR_ATTACHMENT1);
        are.flip();
    }
}

