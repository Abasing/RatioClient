/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.VC;
import net.badlion.a.WJ;
import net.badlion.a.XH;
import net.badlion.a.XX;
import net.badlion.a.XY;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Xz;
import net.badlion.a.aLC;
import org.jetbrains.annotations.Nullable;

public interface Xj {
    public XX d(Xk var1);

    public XX a(XH var1);

    public Object a(XY var1, Xk var2, Xe var3, @Nullable Xz var4);

    public VC a(WJ var1, int var2);

    public VC a(b var1);

    public void a(aLC var1, int var2, int var3, int var4);

    @Nullable
    public a u(WJ var1);

    @Nullable
    public Object B(Object var1);

    public void a(XY var1, XH var2);

    public static class a {
        public final float ayN;
        public final float aNE;
        public final float ayO;
        public final float aNF;
        public final float width;
        public final float height;

        public a(float f2, float f3, float f4, float f5, float f6, float f7) {
            this.ayN = f2;
            this.aNE = f3;
            this.ayO = f4;
            this.aNF = f5;
            this.width = f6;
            this.height = f7;
        }

        public float u(double d2) {
            float f2 = this.aNE - this.ayN;
            return this.ayN + f2 * (float)d2 / 16.0f;
        }

        public float v(double d2) {
            float f2 = this.aNF - this.ayO;
            return this.ayO + f2 * (float)d2 / 16.0f;
        }

        public float cu(float f2) {
            float f3 = this.aNE - this.ayN;
            return (f2 - this.ayN) / f3 * 16.0f;
        }

        public float cv(float f2) {
            float f3 = this.aNF - this.ayO;
            return (f2 - this.ayO) / f3 * 16.0f;
        }
    }

    public static interface b {
        public WJ c(@Nullable Xe var1);

        public int d(@Nullable Xe var1);
    }
}

