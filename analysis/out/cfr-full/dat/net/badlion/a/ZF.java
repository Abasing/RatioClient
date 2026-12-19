/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.Wf;
import net.badlion.a.db;
import net.badlion.a.ze;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;

public class zf {
    private final List<U> Vj = Arrays.asList(new U(255, 0, 0), new U(0, 255, 0), new U(0, 0, 255), new U(255, 255, 0), new U(0, 255, 255), new U(255, 0, 255));
    private final List<ze> Vk = new ArrayList<ze>();
    private float x = 0.0f;
    private float y = 0.0f;
    private float width = 1.0f;
    private float height = -0.1f;
    private long Vl = System.nanoTime();
    private int Vm;
    private float Vn;
    private float Vo = 0.98f;
    private float Vp = 0.0f;
    private float Vq = 30.0f;
    private boolean Vr = false;

    public void tick() {
        if (this.Vr) {
            this.Vm = 0;
            this.Vk.clear();
            this.Vr = false;
            return;
        }
        float f2 = db.minecraft.UH();
        float f3 = db.minecraft.UI();
        float f4 = this.x * f2;
        float f5 = this.y * f3;
        float f6 = this.width * f2;
        float f7 = this.height * f3;
        Iterator<ze> iterator = this.Vk.iterator();
        while (iterator.hasNext()) {
            ze ze2 = iterator.next();
            if (ze2.getY() - ze2.Aw() - ze2.Av() > f3) {
                iterator.remove();
            }
            ze2.ag(ze2.At() * this.Vo);
            ze2.ah(ze2.Au() + this.Vp);
        }
        int n2 = 0;
        while ((double)n2 < Math.random() * (double)this.Vn && this.Vm != 0) {
            U u2 = this.Vj.get((int)Math.round(Math.random() * (double)(this.Vj.size() - 1)));
            this.Vk.add(new ze(f4 + (float)Math.random() * f6, f5 + (float)Math.random() * f7, this.Vq, u2));
            --this.Vm;
            ++n2;
        }
    }

    public void render() {
        long l2 = System.nanoTime();
        long l3 = l2 - this.Vl;
        float f2 = (float)l3 / 1.0E9f;
        for (ze ze2 : this.Vk) {
            ze2.setX(ze2.getX() + ze2.At() * f2);
            ze2.setY(ze2.getY() + ze2.Au() * f2);
            ze2.ai(ze2.getRotation() + ze2.Ax() * f2);
            db.iW.aes();
            db.iW.s(ze2.getX() + ze2.Av() / 2.0f, ze2.getY() + ze2.Aw() / 2.0f, 0.0f);
            db.iW.A(ze2.getRotation(), 0.0f, 0.0f, 1.0f);
            W.a(ze2.Ay());
            float f3 = -ze2.Av() / 2.0f;
            float f4 = -ze2.Aw() / 2.0f;
            float f5 = ze2.Av();
            float f6 = ze2.Aw();
            db.ja.a(7, Wf.a.POSITION);
            db.ja.A(f3, f4, 0.0).endVertex();
            db.ja.A(f3, f4 + f6, 0.0).endVertex();
            db.ja.A(f3 + f5, f4 + f6, 0.0).endVertex();
            db.ja.A(f3 + f5, f4, 0.0).endVertex();
            db.ja.RH();
            db.iW.aet();
        }
        this.Vl = l2;
    }

    public void no() {
    }

    public void c(int n2, float f2) {
        this.Vm = n2;
        this.Vn = f2;
    }

    public void aj(float f2) {
        this.Vq = f2;
    }

    public void ak(float f2) {
        this.Vo = f2;
    }

    public void al(float f2) {
        this.Vp = f2;
    }

    public void l(float f2, float f3, float f4, float f5) {
        this.x = f2;
        this.y = f3;
        this.width = f4;
        this.height = f5;
    }

    public List<U> Az() {
        return this.Vj;
    }

    public void AA() {
        this.Vr = true;
    }
}

