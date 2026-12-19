/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.joml.Vector3i
 */
package net.badlion.a;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

public class Ms<T>
implements Iterable<T> {
    private int aws;
    private int awt;
    private int awu;
    private int awv = 1;
    private boolean init = false;
    private Object[] aww = new Object[1];

    public void clear() {
        this.init = false;
        if (this.aww != null) {
            Object[] objectArray = this.aww;
            int n2 = objectArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                objectArray[i2] = null;
            }
        }
    }

    public T F(int n2, int n3, int n4) {
        if (!this.init || this.aww == null) {
            return null;
        }
        int n5 = n2 - this.aws;
        int n6 = n3 - this.awt;
        int n7 = n4 - this.awu;
        int n8 = this.awv;
        if (n5 < 0 || n6 < 0 || n7 < 0 || n5 > n8 - 1 || n6 > n8 - 1 || n7 > n8 - 1) {
            return null;
        }
        int n9 = this.awv;
        int n10 = n6 * (n9 * n9) + n7 * n9 + n5;
        return (T)this.aww[n10];
    }

    public void a(int n2, int n3, int n4, T t2) {
        if (!this.init) {
            this.init = true;
            this.aws = n2;
            this.awt = n3;
            this.awu = n4;
        }
        int n5 = this.aws;
        int n6 = this.awt;
        int n7 = this.awu;
        int n8 = n2 - n5;
        int n9 = n3 - n6;
        int n10 = n4 - n7;
        int n11 = this.awv;
        boolean bl2 = n8 < 0 || n9 < 0 || n10 < 0 || n8 > n11 - 1 || n9 > n11 - 1 || n10 > n11 - 1;
        int n12 = n11 * n11;
        int n13 = n9 * n12 + n10 * n11 + n8;
        Object[] objectArray = this.aww;
        if (bl2 || n13 >= objectArray.length) {
            int n14 = n8 < 0 ? -n8 : n8 - (n11 - 1);
            int n15 = n9 < 0 ? -n9 : n9 - (n11 - 1);
            int n16 = n10 < 0 ? -n10 : n10 - (n11 - 1);
            int n17 = Math.max(n14, Math.max(n15, n16));
            int n18 = n17 + n11;
            Object[] objectArray2 = new Object[n18 * n18 * n18];
            int n19 = Math.min(n2, n5);
            int n20 = Math.min(n3, n6);
            int n21 = Math.min(n4, n7);
            n8 = n2 - n19;
            n9 = n3 - n20;
            n10 = n4 - n21;
            n13 = n9 * (n18 * n18) + n10 * n18 + n8;
            objectArray2[n13] = t2;
            int n22 = objectArray.length;
            for (int i2 = 0; i2 < n22; ++i2) {
                int n23 = i2 % n11;
                int n24 = i2 / n12;
                int n25 = i2 % n12 / n11;
                int n26 = n5 + n23;
                int n27 = n6 + n24;
                int n28 = n7 + n25;
                n8 = n26 - n19;
                n9 = n27 - n20;
                n10 = n28 - n21;
                n13 = n9 * (n18 * n18) + n10 * n18 + n8;
                objectArray2[n13] = objectArray[i2];
            }
            this.aww = objectArray2;
            this.awv = n18;
            this.aws = n19;
            this.awt = n20;
            this.awu = n21;
        } else {
            objectArray[n13] = t2;
        }
    }

    public T[] NV() {
        return this.aww;
    }

    @NotNull
    public a NW() {
        return new a();
    }

    @Override
    @NotNull
    public /* synthetic */ Iterator iterator() {
        return this.NW();
    }

    public class a
    implements Iterator<T> {
        private int index = 0;
        private int currentIndex = 0;
        private final Vector3i awx = new Vector3i();

        @Override
        public boolean hasNext() {
            int n2 = Ms.this.aww.length;
            Object[] objectArray = Ms.this.aww;
            for (int i2 = this.index; i2 < n2; ++i2) {
                if (objectArray[i2] == null) continue;
                this.currentIndex = i2;
                this.index = i2 + 1;
                return true;
            }
            return false;
        }

        @Override
        public T next() {
            return Ms.this.aww[this.currentIndex];
        }

        public Vector3i NX() {
            int n2 = this.currentIndex;
            int n3 = Ms.this.awv;
            int n4 = n3 * n3;
            int n5 = n2 % n3;
            int n6 = n2 / n4;
            int n7 = n2 % n4 / n3;
            return this.awx.set(n5 + Ms.this.aws, n6 + Ms.this.awt, n7 + Ms.this.awu);
        }
    }
}

