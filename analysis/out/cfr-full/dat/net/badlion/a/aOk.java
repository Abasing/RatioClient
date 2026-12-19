/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class aok {
    public static final int WIDTH = 7;
    public static final int HEIGHT = 6;
    private static final long bDQ = aok.bw(7, 6);
    private static final long bDR = bDQ * 63L;
    public long bDS;
    public long bDT;
    public int bDU = 0;

    public void clear() {
        this.bDS = 0L;
        this.bDT = 0L;
        this.bDU = 0;
    }

    public void e(aok aok2) {
        this.bDS = aok2.bDS;
        this.bDT = aok2.bDT;
        this.bDU = aok2.bDU;
    }

    public boolean gg(int n2) {
        return (this.bDT & aok.gj(n2)) == 0L;
    }

    public void gh(int n2) {
        this.bDS ^= this.bDT;
        this.bDT |= this.bDT + aok.gk(n2);
        ++this.bDU;
    }

    public void aRh() {
        this.bDS ^= this.bDT;
    }

    public boolean gi(int n2) {
        return aok.T(this.bDS | this.bDT + aok.gk(n2) & aok.gl(n2));
    }

    public long aRi() {
        return this.bDS + this.bDT;
    }

    public int aRj() {
        return this.bDU;
    }

    public boolean aRk() {
        return this.bDU == 42;
    }

    public boolean aRl() {
        return (this.aRo() & this.aRm()) != 0L;
    }

    private long aRm() {
        return this.bDT + bDQ & bDR;
    }

    public long aRn() {
        long l2 = this.bDT + bDQ & bDR;
        long l3 = this.aRp();
        long l4 = l2 & l3;
        if (l4 != 0L) {
            if ((l4 & l4 - 1L) != 0L) {
                return 0L;
            }
            l2 = l4;
        }
        return l2 & (l3 >> 1 ^ 0xFFFFFFFFFFFFFFFFL);
    }

    private long aRo() {
        return aok.d(this.bDS, this.bDT);
    }

    private long aRp() {
        return aok.d(this.bDS ^ this.bDT, this.bDT);
    }

    public int S(long l2) {
        return Long.bitCount(aok.d(this.bDS | l2, this.bDT));
    }

    public static boolean T(long l2) {
        return aok.U(l2) || aok.V(l2) || aok.W(l2) || aok.X(l2);
    }

    private static boolean U(long l2) {
        long l3 = l2 & l2 >> 7;
        return (l3 & l3 >> 14) != 0L;
    }

    private static boolean V(long l2) {
        long l3 = l2 & l2 >> 1;
        return (l3 & l3 >> 2) != 0L;
    }

    private static boolean W(long l2) {
        long l3 = l2 & l2 >> 6;
        return (l3 & l3 >> 12) != 0L;
    }

    private static boolean X(long l2) {
        long l3 = l2 & l2 >> 8;
        return (l3 & l3 >> 16) != 0L;
    }

    private static long gj(int n2) {
        return 32L << n2 * 7;
    }

    private static long gk(int n2) {
        return 1L << n2 * 7;
    }

    public static long gl(int n2) {
        return 63L << n2 * 7;
    }

    private static long bw(int n2, int n3) {
        if (n2 == 0) {
            return 0L;
        }
        return aok.bw(n2 - 1, n3) | 1L << (n2 - 1) * (n3 + 1);
    }

    private static long d(long l2, long l3) {
        return (aok.Y(l2) | aok.Z(l2) | aok.aa(l2) | aok.ab(l2)) & (bDR ^ l3);
    }

    private static long Y(long l2) {
        long l3 = l2 << 7 & l2 << 14;
        long l4 = l3 & l2 << 21;
        l4 |= l3 & l2 >> 7;
        l3 = l2 >> 7 & l2 >> 14;
        l4 |= l3 & l2 << 7;
        return l4 |= l3 & l2 >> 21;
    }

    private static long Z(long l2) {
        return l2 << 1 & l2 << 2 & l2 << 3;
    }

    private static long aa(long l2) {
        long l3 = l2 << 8 & l2 << 16;
        long l4 = l3 & l2 << 24;
        l4 |= l3 & l2 >> 8;
        l3 = l2 >> 8 & l2 >> 16;
        l4 |= l3 & l2 << 8;
        return l4 |= l3 & l2 >> 24;
    }

    private static long ab(long l2) {
        long l3 = l2 << 6 & l2 << 12;
        long l4 = l3 & l2 << 18;
        l4 |= l3 & l2 >> 6;
        l3 = l2 >> 6 & l2 >> 12;
        l4 |= l3 & l2 << 6;
        return l4 |= l3 & l2 >> 18;
    }

    public static Set<aok> gm(int n2) {
        return aok.b(new aok(), n2);
    }

    private static Set<aok> b(aok aok2, int n2) {
        long l2 = aok2.aRn();
        if (l2 == 0L) {
            return null;
        }
        HashSet<aok> hashSet = new HashSet<aok>();
        aok aok3 = new aok();
        for (int i2 = 0; i2 < 7; ++i2) {
            Object object;
            if ((l2 & aok.gl(i2)) == 0L) continue;
            if (n2 == 1) {
                object = new aok();
                ((aok)object).e(aok2);
                ((aok)object).gh(i2);
                hashSet.add((aok)object);
                continue;
            }
            aok3.e(aok2);
            aok3.gh(i2);
            object = aok.b(aok3, n2 - 1);
            if (object == null) continue;
            hashSet.addAll((Collection<aok>)object);
        }
        return hashSet;
    }

    public boolean equals(Object object) {
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        aok aok2 = (aok)object;
        return this.bDS == aok2.bDS && this.bDT == aok2.bDT && this.bDU == aok2.bDU;
    }

    public int hashCode() {
        return Objects.hash(this.bDS, this.bDT, this.bDU);
    }
}

