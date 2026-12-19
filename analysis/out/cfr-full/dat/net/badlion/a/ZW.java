/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.AS;
import net.badlion.a.IJ;
import net.badlion.a.IR;
import net.badlion.a.JV;
import net.badlion.a.JX;
import net.badlion.a.JY;
import net.badlion.a.JZ;
import net.badlion.a.Jj;
import net.badlion.a.Kc;
import net.badlion.a.Kd;
import net.badlion.a.Ke;
import net.badlion.a.Kf;
import net.badlion.a.Kg;
import net.badlion.a.Ki;
import net.badlion.a.Kj;
import net.badlion.a.Kl;
import net.badlion.a.Km;
import net.badlion.a.Kn;
import net.badlion.a.Ko;
import net.badlion.a.Xv;
import net.badlion.a.db;
import net.badlion.a.gH;
import net.badlion.a.gL;
import net.badlion.a.gM;
import net.badlion.a.yM;
import net.badlion.a.zu;

public class zw
extends zu<zw> {
    private JV tU;
    private final gL Wm;
    private final gL Wn;
    private float Wo;
    private float Wp;
    private final List<zu<?>> Wq;
    private boolean Wr = false;

    public zw(b b2, c c2, d d2, d d3) {
        this(new JV(b2, c2, d2, d3));
    }

    public zw(JV jV2) {
        this.tU = jV2;
        this.Wm = new gL(this, jV2.Kc() ? gL.b.HORIZONTAL_BAR : gL.b.HORIZONTAL);
        this.Wn = new gL(this, gL.b.VERTICAL);
        this.Wq = new ArrayList();
        if (this.tU.Bw() == d.SCROLL || this.tU.Bx() == d.SCROLL) {
            this.a(Kc.RENDER, Kc.MOUSE_ACTION, Kc.MOUSE_SCROLL, Kc.MOUSE_MOVE, Kc.KEY_PRESS);
        } else if (this.tU.Bw() == d.HIDDEN || this.tU.Bx() == d.HIDDEN) {
            this.c(Kc.RENDER);
        }
    }

    @Override
    public void AR() {
        super.AR();
        if (this.Wr && this.VV.ns() != JZ.DONE) {
            this.Wr = false;
        }
    }

    private void updateSize() {
        float f2;
        float f3;
        Kj kj2;
        Kj kj3;
        if (this.Bg() instanceof Kn && ((Kn)(kj3 = (Kn)this.Bg())).KH() instanceof Km) {
            kj2 = (Km)((Kn)kj3).KH();
            f3 = (float)db.minecraft.UH() - this.x - 20.0f;
            f2 = ((Kn)kj3).KG().Ky() * ((Km)kj2).KE();
            ((Km)kj2).bo(Math.max(f3, f2));
        }
        if (this.Bh() instanceof Kn && ((Kn)(kj3 = (Kn)this.Bh())).KH() instanceof Km) {
            kj2 = (Km)((Kn)kj3).KH();
            f3 = (float)db.minecraft.UI() - this.y - 20.0f;
            f2 = ((Kn)kj3).KG().Ky() * ((Km)kj2).KE();
            ((Km)kj2).bo(Math.max(f3, f2));
        }
        kj3 = this.nk();
        kj2 = this.nl();
        if (!kj3.isInitialized()) {
            kj3.a(null, new Ki(this.VV.nk().Ky()), this, Kj.a.WIDTH);
        }
        if (!kj2.isInitialized()) {
            kj2.a(null, new Ki(this.VV.nl().Ky()), this, Kj.a.HEIGHT);
        }
    }

    @Override
    public void no() {
    }

    public boolean AO() {
        this.Br();
        if (this.sW != JZ.DONE) {
            gM<?> gM2;
            Object object;
            float f2;
            float f3;
            float f4;
            float f5;
            Object object2;
            this.updateSize();
            Kj kj2 = this.Bg();
            Kj kj3 = this.Bh();
            for (zu zu2 : this.children) {
                Kj kj4 = zu2.nk();
                Kj kj5 = zu2.nl();
                if (!kj4.isInitialized()) {
                    if (kj4.Kz() == Kl.FLEX || kj4.Kz() == Kl.PARENT && kj2.Kz() == Kl.CHILDREN) continue;
                    return false;
                }
                if (kj5.isInitialized() || kj5.Kz() == Kl.FLEX || kj5.Kz() == Kl.PARENT && kj3.Kz() == Kl.CHILDREN) continue;
                return false;
            }
            if (kj2 instanceof Kn) {
                object2 = (Kn)kj2;
                f5 = ((Kn)object2).KG().Ky();
                f4 = ((Kn)object2).KH().Ky();
            } else {
                if (!kj2.isInitialized()) {
                    return false;
                }
                f5 = f4 = kj2.Ky();
            }
            if (kj3 instanceof Kn) {
                object2 = (Kn)kj3;
                f3 = ((Kn)object2).KG().Ky();
                f2 = ((Kn)object2).KH().Ky();
            } else {
                if (!kj3.isInitialized()) {
                    return false;
                }
                f3 = f2 = kj3.Ky();
            }
            object2 = this.nn();
            if (object2 != null) {
                f5 -= ((JY)object2).Kp() + ((JY)object2).Kq();
                f4 -= ((JY)object2).Kp() + ((JY)object2).Kq();
                f3 -= ((JY)object2).Ko() + ((JY)object2).Kn();
                f2 -= ((JY)object2).Ko() + ((JY)object2).Kn();
            }
            if (this.tU.Bx() == d.SCROLL && (object = (gM2 = this.Bd().nv()).nV().nm()) != null) {
                f5 -= ((JX)object).Kh() + ((JX)object).Kg() + 9.0f;
                f4 -= ((JX)object).Kh() + ((JX)object).Kg() + 9.0f;
            }
            if (this.tU.Bw() == d.SCROLL && this.Wm.nN() == gL.b.HORIZONTAL_BAR && (object = (gM2 = this.Bd().nv()).nV().nm()) != null) {
                f3 -= ((JX)object).Kh() + ((JX)object).Kg() + 9.0f;
                f2 -= ((JX)object).Kh() + ((JX)object).Kg() + 9.0f;
            }
            if (this.tU.Ka().equals((Object)b.ROW)) {
                this.m(f5, f3, f4, f2);
            } else if (this.tU.Ka().equals((Object)b.COLUMN)) {
                this.n(f5, f3, f4, f2);
            }
            boolean bl2 = false;
            for (zu zu3 : this.children) {
                boolean bl3 = false;
                Kj kj6 = zu3.nk();
                float f6 = kj6.Ky();
                if (kj6 instanceof Ko) {
                    kj6.a(this.Bd(), this.Bg(), zu3, Kj.a.WIDTH);
                }
                if (f6 != kj6.Ky()) {
                    bl3 = true;
                }
                Kj kj7 = zu3.nl();
                f6 = kj7.Ky();
                if (kj7 instanceof Ko) {
                    kj7.a(this.Bd(), this.Bh(), zu3, Kj.a.HEIGHT);
                }
                if (f6 != kj7.Ky()) {
                    bl3 = true;
                }
                if (!bl3) continue;
                zu3.nr();
                bl2 = true;
            }
            if (!bl2) {
                this.a(JZ.DONE);
                boolean bl4 = this.Wr = this.sW == JZ.DONE;
                if (this.VV.ns() == JZ.CHILD) {
                    this.VV.a(JZ.READY);
                }
            }
        }
        return true;
    }

    @Override
    public void e(yM yM2, boolean bl2) {
        if (this.VW) {
            return;
        }
        super.e(yM2, bl2);
        if (this.tU.Bw() == d.SCROLL) {
            this.Hv.a(this.Wf + 2, Kc.RENDER, this.Wm);
        }
        if (this.tU.Bx() == d.SCROLL) {
            this.Hv.a(this.Wf + 2, Kc.RENDER, this.Wn);
        }
    }

    @Override
    public void an(boolean bl2) {
        if (!this.VW) {
            return;
        }
        if (this.tU.Bw() == d.SCROLL) {
            this.Hv.b(this.Wf + 2, Kc.RENDER, this.Wm);
        }
        if (this.tU.Bx() == d.SCROLL) {
            this.Hv.b(this.Wf + 2, Kc.RENDER, this.Wn);
        }
        super.an(bl2);
    }

    private void m(float f2, float f3, float f4, float f5) {
        Jj jj2;
        float f6;
        gM<?> gM22;
        ArrayList<Kf> arrayList = new ArrayList<Kf>();
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        JY jY2 = this.nn();
        if (jY2 != null) {
            f7 += jY2.Kn();
            f8 = jY2.Kn() + jY2.Ko();
            f9 = jY2.Ko();
            f10 = jY2.Kq() + jY2.Kp();
        }
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = f3;
        ArrayList arrayList2 = new ArrayList();
        for (gM<?> gM22 : this.children) {
            a a2;
            float f16;
            float f17;
            JX jX2;
            Kj kj2 = ((gH)gM22).nk();
            Kj kj3 = ((gH)gM22).nl();
            if (kj2 instanceof Kg && !kj2.isInitialized()) {
                kj2.a(((zu)gM22).Bd(), null, (zu<?>)gM22, Kj.a.WIDTH);
            }
            if (kj3 instanceof Kg && !kj3.isInitialized()) {
                kj3.a(((zu)gM22).Bd(), null, (zu<?>)gM22, Kj.a.HEIGHT);
            }
            ((gH)gM22).setWidth(kj2.Ky());
            ((gH)gM22).x(kj3.Ky());
            if (gM22 instanceof IJ || gM22 instanceof AS) {
                arrayList2.add((zu<?>)gM22);
                continue;
            }
            float f18 = ((zu)gM22).width;
            float f19 = ((zu)gM22).height;
            if (kj2 instanceof Kg) {
                f18 = 0.0f;
            }
            if (kj3 instanceof Kg) {
                f19 = 0.0f;
            }
            if ((jX2 = ((gH)gM22).nm()) != null) {
                float f20 = jX2.Kh();
                float f21 = jX2.Kg();
                float f22 = jX2.Ke();
                float f23 = jX2.Kf();
                f17 = f20 + f21;
                f16 = f22 + f23;
            } else {
                f16 = 0.0f;
                f17 = 0.0f;
            }
            gM<?> gM3 = ((gH)gM22).nv();
            a a3 = a2 = gM3.nU() != null ? gM3.nU() : a.INLINE;
            if (a2.equals((Object)a.INLINE)) {
                d d2 = this.tU.Bw();
                if (d2 != d.SCROLL && d2 != d.FORCE && Math.round(f12 + f18 + f17) > Math.round(f4) && arrayList2.size() != 0) {
                    arrayList.add(new Kf(arrayList2, f12, f13, f7));
                    arrayList2.clear();
                    if (f12 > f14) {
                        f14 = f12;
                    }
                    f15 -= f13;
                    f12 = 0.0f;
                    f13 = 0.0f;
                    f7 += f11;
                    f11 = f19 + f16;
                } else {
                    f11 = Math.max(f11, f19 + f16);
                }
                arrayList2.add((zu<?>)gM22);
                f12 += f18 + f17;
                f13 = Math.max(f13, f11);
                continue;
            }
            if (!a2.equals((Object)a.BLOCK)) continue;
            if (arrayList2.size() > 0) {
                arrayList.add(new Kf(arrayList2, f12, f13, f7));
                arrayList2.clear();
                if (f12 > f14) {
                    f14 = f12;
                }
                f7 += f11;
                f15 -= f13;
            }
            arrayList2.add((zu<?>)gM22);
            f12 = f18 + f17;
            f13 = f19 + f16;
            arrayList.add(new Kf(arrayList2, f12, f13, f7));
            arrayList2.clear();
            if (f12 > f14) {
                f14 = f12;
            }
            f7 += f13;
            f15 -= f13;
            f12 = 0.0f;
            f13 = 0.0f;
            f11 = 0.0f;
        }
        if (!arrayList2.isEmpty()) {
            if (f12 > f14) {
                f14 = f12;
            }
            f11 = Math.max(f11, f15);
            arrayList.add(new Kf(arrayList2, f12, f11, f7));
        }
        if ((f6 = f2) < f12) {
            f6 = f12;
        }
        if (f6 < f14) {
            f6 = f14;
        }
        if (f6 > f4) {
            f6 = f4;
        }
        gM22 = arrayList.iterator();
        while (gM22.hasNext()) {
            Kf kf2 = (Kf)gM22.next();
            this.a(kf2.getItems(), f6, kf2.Kv(), kf2.Kw(), kf2.Kx());
        }
        f7 += f11 + f9;
        f7 = Math.max(f7, f3);
        f5 += f8;
        f6 += f10;
        f4 += f10;
        f14 += f10;
        if (this.tU.Bx() == d.SCROLL) {
            gM22 = this.Bd().nv();
            JX jX3 = gM22.nV().nm();
            f4 += 9.0f;
            f6 += 9.0f;
            if (jX3 != null) {
                f4 += jX3.Kh() + jX3.Kg();
                f6 += jX3.Kh() + jX3.Kg();
            }
        }
        if (this.tU.Bw() == d.SCROLL && ((jj2 = (gM22 = this.Bd().nv()).nV()).IQ() || f14 > f4)) {
            JX jX4 = jj2.nm();
            f3 += 9.0f;
            f5 += 9.0f;
            f7 += 9.0f;
            if (jX4 != null) {
                f3 += jX4.Kh() + jX4.Kg();
                f5 += jX4.Kh() + jX4.Kg();
                f7 += jX4.Kh() + jX4.Kg();
            }
        }
        this.Wo = f14;
        this.Wp = f7;
        f7 = Math.min(Math.max(f7, f3), f5);
        this.o(f6, f4, f7, f5);
    }

    private void a(List<zu<?>> list, float f2, float f3, float f4, float f5) {
        float f6 = 0.0f;
        JY jY2 = this.nn();
        if (jY2 != null) {
            f6 += jY2.Kq();
        }
        int n2 = list.size();
        float f7 = f2 - f3;
        float f8 = 0.0f;
        switch (this.tU.Kb()) {
            case FLEX_START: {
                break;
            }
            case FLEX_END: {
                f6 += f7;
                break;
            }
            case CENTER: {
                f6 += f7 / 2.0f;
                break;
            }
            case SPACE_BETWEEN: {
                if (n2 <= 1) break;
                f8 = f7 / (float)(n2 - 1);
                break;
            }
            case SPACE_AROUND: {
                f8 = f7 / (float)n2;
                break;
            }
            case SPACE_EVENLY: {
                f8 = f7 / (float)(n2 + 1);
            }
        }
        int n3 = 0;
        int n4 = 0;
        for (zu<?> zu2 : list) {
            JX jX2 = zu2.nm();
            Kj kj2 = zu2.nl();
            if (kj2 instanceof Kg) {
                float f9 = f4;
                if (jX2 != null) {
                    f9 = f4 - jX2.Ke() - jX2.Kf();
                }
                if (kj2.Ky() != f9) {
                    ((Kg)kj2).bo(f9);
                    zu2.x(kj2.Ky());
                    if (zu2.VZ != null) {
                        zu2.VZ.nl().a(zu2, kj2, zu2.VZ, Kj.a.HEIGHT);
                        zu2.VZ.x(zu2.VZ.nl().Ky());
                    }
                }
            }
            if (zu2.nk() instanceof Kg) {
                ++n3;
            }
            if (jX2 == null) continue;
            n4 += jX2.Kl() instanceof Kg || jX2.Kk() instanceof Kg ? 1 : 0;
        }
        float f10 = 0.0f;
        float f11 = 0.0f;
        if (n3 > 0) {
            f10 = f7 / (float)n3;
        } else if (n4 > 0) {
            f11 = f7 / (float)n4;
        }
        int n5 = 0;
        for (zu zu3 : list) {
            float f9;
            float f13 = 0.0f;
            float f14 = 0.0f;
            Kj kj3 = zu3.nk();
            if (kj3 instanceof Kg && kj3.Ky() != f10) {
                ((Kg)kj3).bo(f10);
                zu3.setWidth(kj3.Ky());
                if (zu3.VZ != null) {
                    zu3.VZ.nk().a(zu3, kj3, zu3.VZ, Kj.a.WIDTH);
                    zu3.VZ.setWidth(zu3.VZ.nk().Ky());
                    for (zu<?> zu2 : zu3.VZ.getChildren()) {
                        if (!(zu2.nk() instanceof Ko)) continue;
                        zu2.nk().a(zu3.VZ, zu3.VZ.nk(), zu2, Kj.a.WIDTH);
                        zu2.setWidth(zu2.nk().Ky());
                    }
                }
            }
            if (kj3 instanceof Kg || zu3.nl() instanceof Kg) {
                zu3.a(JZ.READY);
            }
            float f15 = zu3.getWidth();
            JX cloneable2 = zu3.nm();
            if (cloneable2 != null) {
                f13 = cloneable2.Kh();
                float f16 = cloneable2.Kg();
                f14 = cloneable2.Ke();
                if (cloneable2.Ki() instanceof Kg) {
                    f9 = f4 - zu3.height;
                    f14 = cloneable2.Kj() instanceof Kg ? f9 / 2.0f : f9 - cloneable2.Kf();
                }
                if (cloneable2.Kl() instanceof Kg) {
                    f13 = cloneable2.Kk() instanceof Kg ? (f16 = f11 / 2.0f) : f11;
                } else if (cloneable2.Kk() instanceof Kg) {
                    f16 = f11;
                }
                f15 = f13 + zu3.width + f16;
            }
            zu3.a(this);
            f9 = 0.0f;
            if (n5 == 0) {
                if (this.tU.Kb() == c.SPACE_AROUND) {
                    f9 = f8 / 2.0f;
                }
            } else if (this.tU.Kb() == c.SPACE_AROUND || this.tU.Kb() == c.SPACE_BETWEEN) {
                f9 = f8;
            }
            if (this.tU.Kb() == c.SPACE_EVENLY) {
                f9 = f8;
            }
            zu3.m(f6 + f13 + f9, f5 + f14);
            zu3.nx();
            if (zu3.ns() == JZ.PARENT) {
                zu3.a(JZ.READY);
            }
            f6 += f15 + f9;
            ++n5;
        }
        list.clear();
    }

    private void n(float f2, float f3, float f4, float f5) {
        Jj jj2;
        float f6;
        gM<?> gM22;
        ArrayList<Ke> arrayList = new ArrayList<Ke>();
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        JY jY2 = this.nn();
        if (jY2 != null) {
            f7 += jY2.Kq();
            f8 = jY2.Kq() + jY2.Kp();
            f9 = jY2.Kp();
            f10 = jY2.Kn() + jY2.Ko();
        }
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = f2;
        ArrayList arrayList2 = new ArrayList();
        for (gM<?> gM22 : this.children) {
            a a2;
            float f16;
            float f17;
            JX jX2;
            Kj kj2 = ((gH)gM22).nk();
            Kj kj3 = ((gH)gM22).nl();
            if (kj2 instanceof Kg && !kj2.isInitialized()) {
                kj2.a(((zu)gM22).Bd(), null, (zu<?>)gM22, Kj.a.WIDTH);
            }
            if (kj3 instanceof Kg && !kj3.isInitialized()) {
                kj3.a(((zu)gM22).Bd(), null, (zu<?>)gM22, Kj.a.HEIGHT);
            }
            ((gH)gM22).setWidth(kj2.Ky());
            ((gH)gM22).x(kj3.Ky());
            if (gM22 instanceof IJ || gM22 instanceof AS) {
                arrayList2.add((zu<?>)gM22);
                continue;
            }
            float f18 = ((zu)gM22).width;
            float f19 = ((zu)gM22).height;
            if (kj2 instanceof Kg) {
                f18 = 0.0f;
            }
            if (kj3 instanceof Kg) {
                f19 = 0.0f;
            }
            if ((jX2 = ((gH)gM22).nm()) != null) {
                float f20 = jX2.Kh();
                float f21 = jX2.Kg();
                float f22 = jX2.Ke();
                float f23 = jX2.Kf();
                f17 = f20 + f21;
                f16 = f22 + f23;
            } else {
                f16 = 0.0f;
                f17 = 0.0f;
            }
            gM<?> gM3 = ((gH)gM22).nv();
            a a3 = a2 = gM3.nU() != null ? gM3.nU() : a.INLINE;
            if (a2.equals((Object)a.INLINE)) {
                d d2 = this.tU.Bx();
                if (d2 != d.SCROLL && d2 != d.FORCE && Math.round(f13 + f19 + f16) > Math.round(f5) && arrayList2.size() != 0) {
                    arrayList.add(new Ke(arrayList2, f12, f13, f7));
                    arrayList2.clear();
                    if (f13 > f14) {
                        f14 = f13;
                    }
                    f15 -= f12;
                    f13 = 0.0f;
                    f12 = 0.0f;
                    f7 += f11;
                    f11 = f18 + f17;
                } else {
                    f11 = Math.max(f11, f18 + f17);
                }
                arrayList2.add((zu<?>)gM22);
                f13 += f19 + f16;
                f12 = Math.max(f12, f11);
                continue;
            }
            if (!a2.equals((Object)a.BLOCK)) continue;
            if (arrayList2.size() > 0) {
                arrayList.add(new Ke(arrayList2, f12, f13, f7));
                arrayList2.clear();
                if (f13 > f14) {
                    f14 = f13;
                }
                f7 += f11;
                f15 -= f12;
            }
            arrayList2.add((zu<?>)gM22);
            f13 = f19 + f16;
            f12 = f18 + f17;
            arrayList.add(new Ke(arrayList2, f12, f13, f7));
            arrayList2.clear();
            if (f13 > f14) {
                f14 = f13;
            }
            f7 += f12;
            f15 -= f12;
            f12 = 0.0f;
            f13 = 0.0f;
            f11 = 0.0f;
        }
        if (!arrayList2.isEmpty()) {
            if (f13 > f14) {
                f14 = f13;
            }
            f11 = Math.max(f11, f15);
            arrayList.add(new Ke(arrayList2, f11, f13, f7));
        }
        if ((f6 = f3) < f13) {
            f6 = f13;
        }
        if (f6 < f14) {
            f6 = f14;
        }
        if (f6 > f5) {
            f6 = f5;
        }
        gM22 = arrayList.iterator();
        while (gM22.hasNext()) {
            Ke ke2 = (Ke)gM22.next();
            this.b(ke2.getItems(), f6, ke2.Ks(), ke2.Kt(), ke2.Ku());
        }
        f7 += f11 + f9;
        f7 = Math.max(f7, f2);
        f4 += f8;
        f6 += f10;
        f5 += f10;
        f14 += f10;
        if (this.tU.Bx() == d.SCROLL && ((jj2 = (gM22 = this.Bd().nv()).nV()).IQ() || f14 > f5)) {
            JX jX3 = jj2.nm();
            f2 += 9.0f;
            f4 += 9.0f;
            f7 += 9.0f;
            if (jX3 != null) {
                f2 += jX3.Kh() + jX3.Kg();
                f4 += jX3.Kh() + jX3.Kg();
                f7 += jX3.Kh() + jX3.Kg();
            }
        }
        if (this.tU.Bw() == d.SCROLL) {
            gM22 = this.Bd().nv();
            JX jX4 = gM22.nV().nm();
            f6 += 9.0f;
            f5 += 9.0f;
            if (jX4 != null) {
                f6 += jX4.Kh() + jX4.Kg();
                f5 += jX4.Kh() + jX4.Kg();
            }
        }
        this.Wo = f7;
        this.Wp = f14;
        f7 = Math.min(Math.max(f7, f2), f4);
        this.o(f7, f4, f6, f5);
    }

    private void b(List<zu<?>> list, float f2, float f3, float f4, float f5) {
        float f6 = 0.0f;
        JY jY2 = this.nn();
        if (jY2 != null) {
            f6 += jY2.Kn();
        }
        int n2 = list.size();
        float f7 = f2 - f4;
        float f8 = 0.0f;
        switch (this.tU.Kb()) {
            case FLEX_START: {
                break;
            }
            case FLEX_END: {
                f6 += f7;
                break;
            }
            case CENTER: {
                f6 += f7 / 2.0f;
                break;
            }
            case SPACE_BETWEEN: {
                if (n2 <= 1) break;
                f8 = f7 / (float)(n2 - 1);
                break;
            }
            case SPACE_AROUND: {
                f8 = f7 / (float)n2;
                break;
            }
            case SPACE_EVENLY: {
                f8 = f7 / (float)(n2 + 1);
            }
        }
        int n3 = 0;
        int n4 = 0;
        for (zu<?> zu2 : list) {
            JX jX2 = zu2.nm();
            if (zu2.nk() instanceof Kg) {
                float f9 = f3;
                if (jX2 != null) {
                    f9 = f3 - jX2.Kh() - jX2.Kg();
                }
                ((Kg)zu2.nk()).bo(f9);
                zu2.setWidth(zu2.nk().Ky());
                if (zu2.VZ != null) {
                    zu2.VZ.nk().a(zu2, zu2.nk(), zu2.VZ, Kj.a.WIDTH);
                    zu2.VZ.setWidth(zu2.VZ.nk().Ky());
                }
            }
            if (zu2.nl() instanceof Kg) {
                ++n3;
            }
            if (jX2 == null) continue;
            n4 += jX2.Ki() instanceof Kg || jX2.Kj() instanceof Kg ? 1 : 0;
        }
        float f10 = 0.0f;
        float f11 = 0.0f;
        if (n3 > 0) {
            f10 = f7 / (float)n3;
        } else if (n4 > 0) {
            f11 = f7 / (float)n4;
        }
        int n5 = 0;
        for (zu<zw> zu3 : list) {
            float f9;
            float f13 = 0.0f;
            float f14 = 0.0f;
            Kj kj2 = zu3.nl();
            if (kj2 instanceof Kg) {
                ((Kg)kj2).bo(f10);
                zu3.x(kj2.Ky());
                if (zu3.VZ != null) {
                    zu3.VZ.nl().a(zu3, zu3.nl(), zu3.VZ, Kj.a.HEIGHT);
                    zu3.VZ.x(zu3.VZ.nl().Ky());
                    for (zu<?> zu2 : zu3.VZ.getChildren()) {
                        if (!(zu2.nl() instanceof Ko)) continue;
                        zu2.nl().a(zu3.VZ, zu3.VZ.nl(), zu2, Kj.a.HEIGHT);
                        zu2.x(zu2.nl().Ky());
                    }
                }
            }
            if (zu3.nk() instanceof Kg || zu3.nl() instanceof Kg) {
                zu3.a(JZ.READY);
            }
            float f15 = zu3.getHeight();
            JX cloneable2 = zu3.nm();
            if (cloneable2 != null) {
                f13 = cloneable2.Ke();
                float f16 = cloneable2.Kf();
                f14 = cloneable2.Kh();
                if (cloneable2.Kl() instanceof Kg) {
                    f9 = f3 - zu3.width;
                    f14 = cloneable2.Kk() instanceof Kg ? f9 / 2.0f : f9 - cloneable2.Kg();
                }
                if (cloneable2.Ki() instanceof Kg) {
                    f13 = cloneable2.Kj() instanceof Kg ? (f16 = f11 / 2.0f) : f11;
                } else if (cloneable2.Kj() instanceof Kg) {
                    f16 = f11;
                }
                f15 = f13 + zu3.height + f16;
            }
            zu3.a(this);
            f9 = 0.0f;
            if (n5 == 0) {
                if (this.tU.Kb() == c.SPACE_AROUND) {
                    f9 = f8 / 2.0f;
                }
            } else if (this.tU.Kb() == c.SPACE_AROUND || this.tU.Kb() == c.SPACE_BETWEEN) {
                f9 = f8;
            }
            if (this.tU.Kb() == c.SPACE_EVENLY) {
                f9 = f8;
            }
            zu3.m(f5 + f14, f6 + f13 + f9);
            zu3.nx();
            if (zu3.ns() == JZ.PARENT) {
                zu3.a(JZ.READY);
            }
            f6 += f15 + f9;
            ++n5;
        }
        list.clear();
    }

    private void o(float f2, float f3, float f4, float f5) {
        gM gM2;
        zu<?> zu2;
        Kj kj2 = this.Bg();
        Kj kj3 = this.Bh();
        float f6 = kj2.Ky();
        float f7 = kj3.Ky();
        if (!(kj2 instanceof Kg)) {
            this.setWidth(Math.min(f2, f3));
            if (this.nk() instanceof Ko) {
                this.nk().a(null, new Ki(this.getWidth()), this, Kj.a.WIDTH);
            }
            this.VV.setWidth(this.getWidth());
            if (kj2 instanceof Kn) {
                ((Kn)kj2).bp(this.width);
            }
        }
        if (!(kj3 instanceof Kg)) {
            this.x(Math.min(f4, f5));
            if (this.nl() instanceof Ko) {
                this.nl().a(null, new Ki(this.getHeight()), this, Kj.a.HEIGHT);
            }
            this.VV.x(this.getHeight());
            if (kj3 instanceof Kn) {
                ((Kn)kj3).bp(this.height);
            }
        }
        if (this.VV.ns() == JZ.CHILD) {
            this.VV.a(JZ.READY);
        } else if (this.VV.ns() == JZ.PARENT) {
            zu2 = this.children.iterator();
            while (zu2.hasNext()) {
                gM2 = (zu)zu2.next();
                ((zu)gM2).AR();
            }
        }
        if ((f6 != kj2.Ky() || f7 != kj3.Ky()) && (zu2 = this.VV.Bd()) != null) {
            if (zu2 instanceof zw) {
                zu2 = zu2.Bd();
            }
            gM2 = zu2.nv();
            if (zu2.ns() == JZ.DONE && (zu2.nk().Kz() == Kl.CHILDREN || zu2.nl().Kz() == Kl.CHILDREN || gM2.nT() != null && (gM2.nT().Bw() == d.SCROLL || gM2.nT().Bx() == d.SCROLL))) {
                zu2.a(JZ.READY);
                if (zu2.Bj() != null) {
                    zu2.Bj().a(JZ.READY);
                }
            }
        }
    }

    @Override
    public void setPositions() {
        this.Br();
        this.x = this.VV.x;
        this.y = this.VV.y;
        this.sU = this.x;
        this.sV = this.y;
        if (this.Wr) {
            this.a(JZ.DONE);
            for (zu zu2 : this.children) {
                zu2.setPositions();
            }
        }
    }

    @Override
    public void a(IR iR2) {
        this.Bu();
        this.Wq.clear();
        if (this.children != null) {
            for (zu zu2 : this.children) {
                if (this.tU.Bx() == d.HIDDEN && (zu2.getY() >= this.y + this.height || zu2.getY() + zu2.getHeight() <= this.y) || this.tU.Bw() == d.HIDDEN && (zu2.getX() >= this.x + this.width || zu2.getX() + zu2.getWidth() <= this.x)) {
                    this.Wq.add(zu2);
                }
                if (this.tU.Bw() != d.SCROLL && this.tU.Bx() != d.SCROLL) continue;
                int n2 = (int)this.Wm.nC();
                int n3 = (int)this.Wn.nC();
                this.a(zu2, (float)n2, n3);
            }
        }
        this.Bt();
        super.a(iR2);
    }

    @Override
    public boolean a(int n2, int n3, int n4, Kd.a a2) {
        if (a2 == Kd.a.PRESS) {
            if (this.Wn.l(n2, n3, n4)) {
                return true;
            }
            if (this.Wm.l(n2, n3, n4)) {
                return true;
            }
        }
        return super.a(n2, n3, n4, a2);
    }

    @Override
    public boolean aj(int n2) {
        int n3;
        if (super.aj(n2)) {
            return true;
        }
        int n4 = this.Bm();
        if (this.H(n4, n3 = this.Bn())) {
            if (this.tU.Bw() == d.SCROLL && (this.tU.Bx() != d.SCROLL || db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_LSHIFT)) && this.Wm != null) {
                float f2 = this.Wm.nB();
                this.Wm.a(false, true, n2);
                return f2 != this.Wm.nB();
            }
            if (this.tU.Bx() == d.SCROLL) {
                float f3 = this.Wn.nB();
                this.Wn.a(false, true, n2);
                return f3 != this.Wn.nB();
            }
        }
        return false;
    }

    @Override
    public boolean d(char c2, int n2) {
        boolean bl2 = false;
        if ((this.tU.Bx() != d.SCROLL || db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_LSHIFT)) && this.Wm != null) {
            this.Wm.af(n2);
            bl2 = true;
        }
        if (!bl2 && this.Wn != null) {
            this.Wn.af(n2);
        }
        return super.d(c2, n2);
    }

    @Override
    public void G(int n2, int n3) {
        this.Wm.a(true, false, db.getInstance().fI().Ae().getDX());
        this.Wn.a(true, false, db.getInstance().fI().Ae().getDY());
    }

    public zw g(boolean bl2, boolean bl3) {
        this.Wm.setHidden(bl2);
        this.Wn.setHidden(bl2);
        return (zw)super.f(bl2, bl3);
    }

    public void Bt() {
        this.Br();
        if ((this.tU.Bw() == d.SCROLL || this.tU.Bx() == d.SCROLL || this.tU.Bw() == d.HIDDEN || this.tU.Bx() == d.HIDDEN) && this.children != null) {
            for (zu zu2 : this.children) {
                if (this.Hv != null && this.Hv.zG().Dl() != null && this.Hv.zG().Dl().BP() == zu2 || !zu2.Bo()) continue;
                this.A(zu2);
            }
        }
    }

    private void A(zu<?> zu2) {
        gM<?> gM2 = this.VV.nv();
        Jj jj2 = gM2.nV();
        float f2 = 0.0f;
        float f3 = 0.0f;
        if (gM2.nT().Bx() == d.SCROLL && (this.Wn.nM() || jj2.IP())) {
            f2 = 9.0f + jj2.nm().Kg() + jj2.nm().Kh();
        }
        if (gM2.nT().Bw() == d.SCROLL && this.Wm.nN() == gL.b.HORIZONTAL_BAR && (this.Wm.nM() || jj2.IP())) {
            f3 = 9.0f + jj2.nm().Kg() + jj2.nm().Kh();
        }
        float f4 = Math.round(this.x);
        float f5 = Math.round(this.y);
        float f6 = Math.round(this.x + this.width - f2);
        float f7 = Math.round(this.y + this.height - f3);
        if (this.Wd != null) {
            f4 = Math.max(f4, this.Wd.x1);
            f6 = Math.min(f6, this.Wd.x2);
            f5 = Math.max(f5, this.Wd.y1);
            f7 = Math.min(f7, this.Wd.y2);
        }
        float f8 = f4;
        float f9 = f5;
        float f10 = f6;
        float f11 = f7;
        zu2.f(f8, f9, f10, f11);
        if (!zu2.AW().contains((Object)Kc.RENDER)) {
            zu2.Wd = null;
        }
        if (this.Hv != null && !zu2.isRegistered()) {
            zu2.k(this.Hv);
        }
    }

    public void a(zu<?> zu2, float f2, float f3) {
        float f4 = f2 + (this.sU - this.x);
        float f5 = f3 + (this.sV - this.y);
        zu2.w(-f4, -f5);
    }

    public void Bu() {
        float f2;
        Jj jj2 = this.nv().nV();
        JX jX2 = null;
        if (jj2 != null) {
            jX2 = jj2.nm();
        }
        if (this.tU.Bw() == d.SCROLL) {
            f2 = 0.0f;
            if (this.Wm.nN() == gL.b.HORIZONTAL_BAR && this.width < this.Wo) {
                f2 += 9.0f;
                if (jX2 != null) {
                    f2 += jX2.Kh() + jX2.Kg();
                }
            }
            this.Wm.ag((int)this.width);
            this.Wm.ah((int)(this.Wo + f2));
            this.Wm.k(0.0f, this.width);
            this.Wm.tu = this.y + this.height;
        }
        if (this.tU.Bx() == d.SCROLL) {
            f2 = 0.0f;
            if (this.height < this.Wp) {
                f2 += 9.0f;
                if (jX2 != null) {
                    f2 += jX2.Kh() + jX2.Kg();
                }
            }
            this.Wn.ag((int)this.height);
            this.Wn.ah((int)(this.Wp + f2));
            this.Wn.k(this.y, this.y + this.height);
            this.Wn.tu = this.x + this.width;
        }
    }

    @Override
    public JY nn() {
        if (this.VV != null) {
            return this.VV.nn();
        }
        return super.nn();
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
        this.Wm.f(f2, f3, f4, f5);
        this.Wn.f(f2, f3, f4, f5);
        super.f(f2, f3, f4, f5);
    }

    @Override
    public void nL() {
        this.Wm.nL();
        this.Wn.nL();
        super.nL();
    }

    @Override
    protected void nR() {
        this.Wm.nR();
        this.Wn.nR();
        super.nR();
    }

    public void b(JV jV2) {
        this.tU = jV2;
        if (this.tU.Bw() == d.SCROLL || this.tU.Bx() == d.SCROLL) {
            this.a(Kc.RENDER, Kc.MOUSE_ACTION, Kc.MOUSE_SCROLL, Kc.MOUSE_MOVE, Kc.KEY_PRESS);
        } else if (this.tU.Bw() == d.HIDDEN || this.tU.Bx() == d.HIDDEN) {
            this.c(Kc.RENDER);
        }
    }

    public boolean Bv() {
        return this.Wr;
    }

    public d Bw() {
        return this.tU.Bw();
    }

    public d Bx() {
        return this.tU.Bx();
    }

    public gL By() {
        return this.Wm;
    }

    public gL Bz() {
        return this.Wn;
    }

    public Collection<zu<?>> BA() {
        return this.Wq;
    }

    @Override
    public /* synthetic */ zu f(boolean bl2, boolean bl3) {
        return this.g(bl2, bl3);
    }

    public static enum b {
        ROW,
        COLUMN;

    }

    public static enum d {
        VISIBLE,
        HIDDEN,
        SCROLL,
        FORCE;

    }

    public static enum a {
        INLINE,
        BLOCK;

    }

    public static enum c {
        FLEX_START,
        FLEX_END,
        CENTER,
        SPACE_BETWEEN,
        SPACE_AROUND,
        SPACE_EVENLY;

    }
}

