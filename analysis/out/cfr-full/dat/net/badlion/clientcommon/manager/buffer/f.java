/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.manager.buffer;

import java.util.Iterator;

public class f<E>
implements Iterable<b<E>> {
    private b<E> asV = null;
    private b<E> asW = null;
    private int size = 0;

    public void a(b<E> b2) {
        ++this.size;
        if (this.asV == null) {
            this.asV = b2;
            this.asW = this.asV;
        } else {
            this.asW.d(b2);
            this.asW = b2;
        }
    }

    public void a(b<E> b2, b<E> b3) {
        ++this.size;
        b b4 = b2.atb;
        b3.ata = b2;
        b3.atb = b4;
        if (b2 == this.asW) {
            this.asW = b3;
            b2.atb = b3;
        } else {
            b2.atb = b3;
            b4.ata = b3;
        }
    }

    public void b(b<E> b2, b<E> b3) {
        b b4;
        ++this.size;
        b3.ata = b4 = b2.ata;
        b3.atb = b2;
        if (b2 == this.asV) {
            this.asV = b3;
            b2.ata = b3;
        } else {
            b2.ata = b3;
            b4.atb = b3;
        }
    }

    public void b(b<E> b2) {
        --this.size;
        if (this.asV == b2) {
            this.asV = b2.atb;
        }
        if (this.asW == b2) {
            this.asW = b2.ata;
        }
        b b3 = b2.ata;
        b b4 = b2.atb;
        if (b3 != null) {
            b3.atb = b4;
        }
        if (b4 != null) {
            b4.ata = b3;
        }
        this.c(b2);
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override
    public Iterator<b<E>> iterator() {
        return new a();
    }

    private void c(b<E> b2) {
        b2.ata = null;
        b2.atb = null;
    }

    class a
    implements Iterator<b<E>> {
        b<E> asX;
        b<E> asY;

        a() {
            this.asX = f.this.asV;
            this.asY = null;
        }

        @Override
        public boolean hasNext() {
            return this.asX != null;
        }

        public b<E> MB() {
            b b2 = this.asX;
            this.asY = b2;
            this.asX = this.asX.atb;
            return b2;
        }

        @Override
        public void remove() {
            if (this.asY != null) {
                f.this.b(this.asY);
            }
        }

        @Override
        public /* synthetic */ Object next() {
            return this.MB();
        }
    }

    public static class b<E> {
        b<E> ata = null;
        b<E> atb = null;
        E atc;

        public b(E e2) {
            this.atc = e2;
        }

        void d(b<E> b2) {
            this.atb = b2;
            b2.ata = this;
        }

        public E getItem() {
            return this.atc;
        }
    }
}

