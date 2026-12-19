/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 *  org.joml.Vector2i
 *  org.joml.Vector2ic
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.XT;
import net.badlion.a.aCN;
import net.badlion.a.aND;
import net.badlion.a.avQ;
import net.badlion.a.awg;
import net.badlion.a.awj;
import net.badlion.a.awl;
import net.badlion.a.awn;
import net.badlion.a.db;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.cc;
import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.joml.Vector2i;
import org.joml.Vector2ic;

public class awk {
    private static final float cka = 2.0f;
    private final awl ckb;
    private final avQ ckc;
    private final awg ckd;
    private final Vector2f cke = new Vector2f();
    private final aND ckf = new aND(2.0f, 10.0f);
    private XT cjX;

    public awk(avQ avQ2) {
        this.ckb = new awl(this);
        this.ckc = avQ2;
        this.ckd = new awg(avQ2.bjF());
    }

    public void render(int n2, int n3, int n4, int n5) {
        this.ckf.update();
        Vector2f vector2f = this.bI(n4, n5);
        Vector2f vector2f2 = this.bJ(n4, n5);
        int n6 = (int)Math.floor(vector2f.x / 16.0f / 16.0f);
        int n7 = (int)Math.floor(vector2f.y / 16.0f / 16.0f);
        int n8 = (int)Math.ceil(vector2f2.x / 16.0f / 16.0f);
        int n9 = (int)Math.ceil(vector2f2.y / 16.0f / 16.0f);
        this.ckd.a(n6, n7, n8, n9, this.cjX);
        cc.V(n2, n3, n4, n5);
        db.iW.adZ();
        db.iW.aes();
        awj awj2 = new awj();
        for (int i2 = n6; i2 < n8; ++i2) {
            for (int i3 = n7; i3 < n9; ++i3) {
                awn awn2 = this.ckd.a(awj2.bG(i2, i3));
                if (awn2 == null || awn2.isEmpty()) continue;
                Vector2f vector2f3 = new Vector2f((float)awj2.bjU(), (float)awj2.bjV());
                this.a(awn2, vector2f3, n2, n3, n4, n5);
            }
        }
        this.K(n2, n3, n4, n5);
        this.ckb.L(n2, n3, n4, n5);
        db.iW.aet();
        cc.bCY();
    }

    private void a(awn awn2, Vector2f vector2f, int n2, int n3, int n4, int n5) {
        Vector2f vector2f2 = new Vector2f(16.0f, 16.0f).mul(16.0f).mul(this.bjW());
        Vector2f vector2f3 = this.a((Vector2fc)vector2f, n4, n5);
        float f2 = vector2f3.x + (float)n2;
        float f3 = vector2f3.y + (float)n3;
        db.iW.aem();
        db.iW.cw(awn2.Da());
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_TEX);
        wf2.A(f2, f3 + vector2f2.y, 0.0).b(0.0, 1.0).endVertex();
        wf2.A(f2 + vector2f2.x, f3 + vector2f2.y, 0.0).b(1.0, 1.0).endVertex();
        wf2.A(f2 + vector2f2.x, f3, 0.0).b(1.0, 0.0).endVertex();
        wf2.A(f2, f3, 0.0).b(0.0, 0.0).endVertex();
        wf2.RH();
    }

    private void K(int n2, int n3, int n4, int n5) {
        aCN aCN2 = this.ckc.bjE().bjK();
        float f2 = this.ckc.bjE().bjL().floatValue();
        if (aCN2.isEnabled() && aCN2.getAlpha() > 0.0f) {
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            int n6;
            Vector2f vector2f = this.bI(n4, n5);
            Vector2f vector2f2 = this.bJ(n4, n5);
            Vector2i vector2i = new Vector2i((int)Math.floor(vector2f.x / 16.0f), (int)Math.floor(vector2f.y / 16.0f));
            Vector2i vector2i2 = new Vector2i((int)Math.ceil(vector2f2.x / 16.0f), (int)Math.ceil(vector2f2.y / 16.0f));
            U u2 = aCN2.Ay();
            int n7 = (int)Math.floor(f2 / 2.0f);
            int n8 = (int)Math.ceil(f2 / 2.0f);
            db.iW.aen();
            Wf wf2 = db.ja;
            wf2.a(7, Wf.a.POSITION_COLOR);
            for (n6 = vector2i.x; n6 <= vector2i2.x; ++n6) {
                f7 = ((float)(n6 * 16) - vector2f.x) * this.bjW();
                f6 = (float)n2 + f7 - (float)n7;
                f5 = (float)n2 + f7 + (float)n8;
                f4 = n3;
                f3 = n3 + n5;
                wf2.A(f6, f4, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
                wf2.A(f6, f3, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
                wf2.A(f5, f3, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
                wf2.A(f5, f4, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
            }
            for (n6 = vector2i.y; n6 <= vector2i2.y; ++n6) {
                f7 = ((float)(n6 * 16) - vector2f.y) * this.bjW();
                f6 = n2;
                f5 = n2 + n4;
                f4 = (float)n3 + f7 - (float)n7;
                f3 = (float)n3 + f7 + (float)n8;
                wf2.A(f6, f4, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
                wf2.A(f6, f3, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
                wf2.A(f5, f3, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
                wf2.A(f5, f4, 0.0).p(u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha()).endVertex();
            }
            wf2.RH();
        }
    }

    private Vector2f bI(int n2, int n3) {
        Vector2f vector2f = new Vector2f((float)n2 / this.bjW(), (float)n3 / this.bjW());
        return this.cke.sub((Vector2fc)vector2f.div(2.0f, new Vector2f()), new Vector2f());
    }

    private Vector2f bJ(int n2, int n3) {
        Vector2f vector2f = new Vector2f((float)n2 / this.bjW(), (float)n3 / this.bjW());
        return this.cke.add((Vector2fc)vector2f.div(2.0f, new Vector2f()), new Vector2f());
    }

    public Vector2f a(Vector2fc vector2fc, int n2, int n3) {
        Vector2f vector2f = this.bI(n2, n3);
        Vector2f vector2f2 = new Vector2f(vector2fc.x(), vector2fc.y()).sub((Vector2fc)vector2f);
        return vector2f2.mul(this.bjW());
    }

    public Vector2f b(Vector2fc vector2fc, int n2, int n3) {
        Vector2f vector2f = this.bI(n2, n3);
        vector2f.add(vector2fc.x() / this.bjW(), vector2fc.y() / this.bjW());
        return vector2f;
    }

    public void a(Vector2i vector2i) {
        this.cke.set((Vector2ic)vector2i);
    }

    public void move(int n2, int n3) {
        this.cke.add((float)(-n2) / this.bjW(), (float)n3 / this.bjW());
    }

    public void dz(float f2) {
        float f3 = this.ckf.bHp().floatValue();
        float f4 = XG.v(f2, 0.3f, 10.0f);
        if (f4 != f3) {
            this.ckf.g(Float.valueOf(f4));
        }
    }

    public void d(XT xT2) {
        if (this.cjX != xT2) {
            this.cjX = xT2;
            this.ckd.clear();
            UP uP2 = db.minecraft.UP();
            if (xT2 == uP2.kA().ani()) {
                this.cke.set((float)((int)uP2.lO()), (float)((int)uP2.lQ()));
            } else {
                this.cke.set(0.0f, 0.0f);
            }
        }
    }

    public void reset() {
        this.ckd.clear();
        this.ckf.h(Float.valueOf(2.0f));
        this.ckf.g(Float.valueOf(2.0f));
        UP uP2 = db.minecraft.UP();
        this.cke.set(uP2.lO(), uP2.lQ());
    }

    public float bjW() {
        return this.ckf.bHo().floatValue();
    }

    public float bjX() {
        return this.ckf.bHp().floatValue();
    }

    public awg bjY() {
        return this.ckd;
    }

    public avQ bjZ() {
        return this.ckc;
    }

    public XT bka() {
        return this.cjX;
    }
}

