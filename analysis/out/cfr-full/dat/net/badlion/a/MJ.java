/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import net.badlion.a.Mq;
import org.joml.Vector3fc;

public class Mj {
    private final c ava = new c(null, 0);
    private final c avb = new c(null, 0);
    private final c avc = new c(null, 0);
    public final Map<a, List<Mq>> avd = new HashMap<a, List<Mq>>();
    public final Set<Mq> ave = new LinkedHashSet<Mq>();
    public Mj avf;

    public void a(Mq mq2) {
        c c2 = this.ava;
        c c3 = this.avb;
        Map<a, List<Mq>> map = this.avd;
        c2.a(mq2, 0);
        List<Mq> list = map.get(c2);
        if (list != null) {
            c3.a(mq2, 2);
            switch (this.a(c2, list, mq2, c3)) {
                case MERGED: {
                    return;
                }
                case OVERLAY: {
                    this.b(mq2);
                    return;
                }
            }
        }
        c2.a(mq2, 1);
        list = map.get(c2);
        if (list != null) {
            c3.a(mq2, 3);
            switch (this.a(c2, list, mq2, c3)) {
                case MERGED: {
                    return;
                }
                case OVERLAY: {
                    this.b(mq2);
                    return;
                }
            }
        }
        c2.a(mq2, 2);
        list = map.get(c2);
        if (list != null) {
            c3.a(mq2, 0);
            switch (this.a(c2, list, mq2, c3)) {
                case MERGED: {
                    return;
                }
                case OVERLAY: {
                    this.b(mq2);
                    return;
                }
            }
        }
        c2.a(mq2, 3);
        list = map.get(c2);
        if (list != null) {
            c3.a(mq2, 1);
            switch (this.a(c2, list, mq2, c3)) {
                case MERGED: {
                    return;
                }
                case OVERLAY: {
                    this.b(mq2);
                    return;
                }
            }
        }
        BiFunction<? super a, ? super List<Mq>, ? extends List<Mq>> biFunction = Mj.c(mq2);
        map.compute(c2.a(mq2, 0).NG(), biFunction);
        map.compute(c2.a(mq2, 1).NG(), biFunction);
        map.compute(c2.a(mq2, 2).NG(), biFunction);
        map.compute(c2.a(mq2, 3).NG(), biFunction);
        this.ave.add(mq2);
    }

    private d a(a a2, List<Mq> list, Mq mq2, a a3) {
        int f2;
        Mq object2 = null;
        for (Mq object3 : list) {
            f2 = object3.NR().dot((Vector3fc)mq2.NR()) > 0.999f ? 1 : 0;
            boolean f3 = Mj.a(object3, mq2);
            if (f2 == 0 || !f3) continue;
            object2 = object3;
            break;
        }
        if (object2 == null) {
            return d.FAILED;
        }
        int n3 = -1;
        c c2 = this.avc;
        for (f2 = 0; f2 < 4; ++f2) {
            c2.a(object2, f2);
            if (!c2.equals(a2)) continue;
            n3 = f2;
            break;
        }
        if (n3 == -1) {
            throw new RuntimeException("Failed to get edge index");
        }
        float f3 = Math.min(a2.x(), a2.ND());
        float f4 = Math.min(a2.y(), a2.NE());
        float f5 = Math.min(a2.z(), a2.NF());
        float f6 = Math.min(a3.x(), a3.ND()) - f3;
        float f7 = Math.min(a3.y(), a3.NE()) - f4;
        float f8 = Math.min(a3.z(), a3.NF()) - f5;
        float f9 = f6 * f6 + f7 * f7 + f8 * f8;
        c c3 = c2.a(object2, (n3 + 2) % 4);
        float f10 = Math.min(c3.x(), c3.ND()) - f3;
        float f11 = Math.min(c3.y(), c3.NE()) - f4;
        float f12 = Math.min(c3.z(), c3.NF()) - f5;
        float f13 = f10 * f10 + f11 * f11 + f12 * f12;
        float f14 = f6 * f10 + f7 * f11 + f8 * f12;
        if (f13 >= f9 && f14 > 0.0f) {
            return d.OVERLAY;
        }
        this.ave.remove(object2);
        for (int a4 = 0; a4 < 4; ++a4) {
            this.a(c2.a(object2, a4), object2);
        }
        c3 = c2.a(object2, (n3 + 2) % 4);
        Mq.a a4 = !(object2 instanceof Mq.a) ? new Mq.a(object2) : (Mq.a)object2;
        a4.e(mq2);
        float[] fArray = a4.amn;
        switch (c3.avj) {
            case 0: {
                fArray[0] = c3.x();
                fArray[1] = c3.y();
                fArray[2] = c3.z();
                fArray[3] = c3.ND();
                fArray[4] = c3.NE();
                fArray[5] = c3.NF();
                fArray[6] = a3.x();
                fArray[7] = a3.y();
                fArray[8] = a3.z();
                fArray[9] = a3.ND();
                fArray[10] = a3.NE();
                fArray[11] = a3.NF();
                break;
            }
            case 1: {
                fArray[0] = a3.ND();
                fArray[1] = a3.NE();
                fArray[2] = a3.NF();
                fArray[3] = c3.x();
                fArray[4] = c3.y();
                fArray[5] = c3.z();
                fArray[6] = c3.ND();
                fArray[7] = c3.NE();
                fArray[8] = c3.NF();
                fArray[9] = a3.x();
                fArray[10] = a3.y();
                fArray[11] = a3.z();
                break;
            }
            case 2: {
                fArray[0] = a3.x();
                fArray[1] = a3.y();
                fArray[2] = a3.z();
                fArray[3] = a3.ND();
                fArray[4] = a3.NE();
                fArray[5] = a3.NF();
                fArray[6] = c3.x();
                fArray[7] = c3.y();
                fArray[8] = c3.z();
                fArray[9] = c3.ND();
                fArray[10] = c3.NE();
                fArray[11] = c3.NF();
                break;
            }
            case 3: {
                fArray[0] = c3.ND();
                fArray[1] = c3.NE();
                fArray[2] = c3.NF();
                fArray[3] = a3.x();
                fArray[4] = a3.y();
                fArray[5] = a3.z();
                fArray[6] = a3.ND();
                fArray[7] = a3.NE();
                fArray[8] = a3.NF();
                fArray[9] = c3.x();
                fArray[10] = c3.y();
                fArray[11] = c3.z();
            }
        }
        this.a(a4);
        return d.MERGED;
    }

    public int NB() {
        return this.ave.size() + (this.avf != null ? this.avf.NB() : 0);
    }

    public int NC() {
        return this.ave.stream().mapToInt(mq2 -> {
            if (mq2 instanceof Mq.a) {
                return ((Mq.a)mq2).awn.size();
            }
            return 1;
        }).sum() + (this.avf != null ? this.avf.NC() : 0);
    }

    private void b(Mq mq2) {
        if (this.avf == null) {
            this.avf = new Mj();
        }
        this.avf.a(mq2);
    }

    private void a(a a2, Mq mq2) {
        List<Mq> list = this.avd.get(a2);
        list.remove(mq2);
        if (list.isEmpty()) {
            this.avd.remove(a2);
        }
    }

    private static BiFunction<? super a, ? super List<Mq>, ? extends List<Mq>> c(Mq mq2) {
        return (a2, list) -> {
            if (list == null) {
                LinkedList<Mq> linkedList = new LinkedList<Mq>();
                linkedList.add(mq2);
                return linkedList;
            }
            list.add(mq2);
            return list;
        };
    }

    private static boolean a(Mq mq2, Mq mq3) {
        if (mq2 instanceof Mq.a) {
            mq2 = ((Mq.a)mq2).awn.get(0);
        }
        if (mq3 instanceof Mq.a) {
            mq3 = ((Mq.a)mq3).awn.get(0);
        }
        float[] fArray = mq2.amn;
        float f2 = Math.min(Math.min(fArray[0], fArray[3]), Math.min(fArray[6], fArray[9]));
        float f3 = Math.min(Math.min(fArray[1], fArray[4]), Math.min(fArray[7], fArray[10]));
        float f4 = Math.min(Math.min(fArray[2], fArray[5]), Math.min(fArray[8], fArray[11]));
        float f5 = Math.max(Math.max(fArray[0], fArray[3]), Math.max(fArray[6], fArray[9]));
        float f6 = Math.max(Math.max(fArray[1], fArray[4]), Math.max(fArray[7], fArray[10]));
        float f7 = Math.max(Math.max(fArray[2], fArray[5]), Math.max(fArray[8], fArray[11]));
        float f8 = f5 - f2;
        float f9 = f6 - f3;
        float f10 = f7 - f4;
        float[] fArray2 = mq3.amn;
        float f11 = Math.min(Math.min(fArray2[0], fArray2[3]), Math.min(fArray2[6], fArray2[9]));
        float f12 = Math.min(Math.min(fArray2[1], fArray2[4]), Math.min(fArray2[7], fArray2[10]));
        float f13 = Math.min(Math.min(fArray2[2], fArray2[5]), Math.min(fArray2[8], fArray2[11]));
        float f14 = Math.max(Math.max(fArray2[0], fArray2[3]), Math.max(fArray2[6], fArray2[9]));
        float f15 = Math.max(Math.max(fArray2[1], fArray2[4]), Math.max(fArray2[7], fArray2[10]));
        float f16 = Math.max(Math.max(fArray2[2], fArray2[5]), Math.max(fArray2[8], fArray2[11]));
        float f17 = f14 - f11;
        float f18 = f15 - f12;
        float f19 = f16 - f13;
        return f8 == f17 && f9 == f18 && f10 == f19;
    }

    public static enum d {
        FAILED,
        MERGED,
        OVERLAY;

    }

    public static class c
    extends a {
        private Mq avi;
        private int avj;

        public c(Mq mq2, int n2) {
            this.avi = mq2;
            this.avj = n2;
        }

        public c a(Mq mq2, int n2) {
            this.avi = mq2;
            this.avj = n2;
            return this;
        }

        @Override
        public final float x() {
            return this.avi.amn[this.avj * 3];
        }

        @Override
        public final float y() {
            return this.avi.amn[this.avj * 3 + 1];
        }

        @Override
        public final float z() {
            return this.avi.amn[this.avj * 3 + 2];
        }

        @Override
        public final float ND() {
            return this.avi.amn[(this.avj + 1) % 4 * 3];
        }

        @Override
        public final float NE() {
            return this.avi.amn[(this.avj + 1) % 4 * 3 + 1];
        }

        @Override
        public final float NF() {
            return this.avi.amn[(this.avj + 1) % 4 * 3 + 2];
        }

        public b NG() {
            return new b(this.x(), this.y(), this.z(), this.ND(), this.NE(), this.NF());
        }
    }

    public static class b
    extends a {
        public float x;
        public float y;
        public float z;
        public float x1;
        public float y1;
        public float avh;

        public b(float f2, float f3, float f4, float f5, float f6, float f7) {
            this.x = f2;
            this.y = f3;
            this.z = f4;
            this.x1 = f5;
            this.y1 = f6;
            this.avh = f7;
        }

        @Override
        public final float x() {
            return this.x;
        }

        @Override
        public final float y() {
            return this.y;
        }

        @Override
        public final float z() {
            return this.z;
        }

        @Override
        public final float ND() {
            return this.x1;
        }

        @Override
        public final float NE() {
            return this.y1;
        }

        @Override
        public final float NF() {
            return this.avh;
        }
    }

    public static abstract class a {
        public abstract float x();

        public abstract float y();

        public abstract float z();

        public abstract float ND();

        public abstract float NE();

        public abstract float NF();

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            return Float.compare(this.x(), a2.x()) == 0 && Float.compare(this.y(), a2.y()) == 0 && Float.compare(this.z(), a2.z()) == 0 && Float.compare(this.ND(), a2.ND()) == 0 && Float.compare(this.NE(), a2.NE()) == 0 && Float.compare(this.NF(), a2.NF()) == 0 || Float.compare(this.x(), a2.ND()) == 0 && Float.compare(this.y(), a2.NE()) == 0 && Float.compare(this.z(), a2.NF()) == 0 && Float.compare(this.ND(), a2.x()) == 0 && Float.compare(this.NE(), a2.y()) == 0 && Float.compare(this.NF(), a2.z()) == 0;
        }

        public int hashCode() {
            int n2 = Float.hashCode(Math.min(this.x(), this.ND()));
            n2 = 31 * n2 + Float.hashCode(Math.min(this.y(), this.NE()));
            n2 = 31 * n2 + Float.hashCode(Math.min(this.z(), this.NF()));
            n2 = 31 * n2 + Float.hashCode(Math.max(this.ND(), this.x()));
            n2 = 31 * n2 + Float.hashCode(Math.max(this.NE(), this.y()));
            n2 = 31 * n2 + Float.hashCode(Math.max(this.NF(), this.z()));
            return n2;
        }

        public String toString() {
            return String.format("x=%.2f, y=%.2f, z=%.2f, x1=%.2f, y1=%.2f, z1=%.2f", Float.valueOf(this.x()), Float.valueOf(this.y()), Float.valueOf(this.z()), Float.valueOf(this.ND()), Float.valueOf(this.NE()), Float.valueOf(this.NF()));
        }
    }
}

