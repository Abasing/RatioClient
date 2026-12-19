/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.BitSet;
import net.badlion.a.XG;
import net.badlion.a.XX;
import net.badlion.a.Xx;
import net.badlion.a.Yh;
import net.badlion.a.adT;
import net.badlion.a.adV;
import net.badlion.a.db;

public class aet {
    public static final byte aYQ = -16;
    private final Yh[] aYR;
    private final adV aXz;
    private final BitSet aYS = new BitSet();
    private final byte[] aYT;
    private final Xx aYU = db.minecraft.Vr().U(0, 0, 0);

    public aet(Yh[] yhArray, adV adV2) {
        this.aYR = yhArray;
        this.aXz = adV2;
        this.aYT = new byte[yhArray.length * 16 * 16 * 382 - -68];
    }

    public void avc() {
        this.avd();
        this.ave();
    }

    private void avd() {
        for (int i2 = 382; i2 > -68; --i2) {
            for (int i3 = 0; i3 < 64; ++i3) {
                for (int i4 = 0; i4 < 64; ++i4) {
                    XX xX2 = this.X(i3, i2, i4);
                    if (!xX2.ams()) continue;
                    int n2 = this.u(i3, i2, i4);
                    this.aYS.set(n2);
                }
            }
        }
    }

    private void ave() {
        for (int i2 = 382; i2 > -68; --i2) {
            for (int i3 = 0; i3 < 64; ++i3) {
                for (int i4 = 0; i4 < 64; ++i4) {
                    int n2 = this.Y(i3, i2, i4);
                    if (n2 <= 0) continue;
                    this.b(i3, i2, i4, n2, true);
                }
            }
        }
    }

    private void b(int n2, int n3, int n4, int n5, boolean bl2) {
        int n6 = this.u(n2, n3, n4);
        boolean bl3 = this.aYS.get(n6);
        if (bl3 && !bl2) {
            return;
        }
        if (!bl3) {
            byte by2 = this.aYT[n6];
            byte by3 = (byte)(by2 & 0xF);
            if (n5 <= by3) {
                return;
            }
            this.aYT[n6] = (byte)(by2 & 0xF0 | n5);
        }
        if (n5 == 1) {
            return;
        }
        if (n2 < 63) {
            this.b(n2 + 1, n3, n4, n5 - 1, false);
        }
        if (n2 > 0) {
            this.b(n2 - 1, n3, n4, n5 - 1, false);
        }
        if (n3 < 381) {
            this.b(n2, n3 + 1, n4, n5 - 1, false);
        }
        if (n3 > -68) {
            this.b(n2, n3 - 1, n4, n5 - 1, false);
        }
        if (n4 < 63) {
            this.b(n2, n3, n4 + 1, n5 - 1, false);
        }
        if (n4 > 0) {
            this.b(n2, n3, n4 - 1, n5 - 1, false);
        }
    }

    private XX X(int n2, int n3, int n4) {
        int n5 = n2 / 16;
        int n6 = n4 / 16;
        int n7 = n5 * 4 + n6;
        Yh yh2 = this.aYR[n7];
        return yh2.k(this.aYU.N(n2 % 16, n3, n4 % 16));
    }

    private int Y(int n2, int n3, int n4) {
        int n5 = n2 / 16;
        int n6 = n4 / 16;
        int n7 = n5 * 4 + n6;
        Yh yh2 = this.aYR[n7];
        return yh2.r(this.aYU.N(n2 % 16, n3, n4 % 16));
    }

    public byte Z(int n2, int n3, int n4) {
        int n5 = this.u(n2 -= this.aXz.auO(), n3, n4 -= this.aXz.auP());
        if (this.aYS.get(n5)) {
            return -16;
        }
        return (byte)(this.aYT[n5] | 0xFFFFFFF0);
    }

    private int u(int n2, int n3, int n4) {
        int n5 = n2 & (1 << 4 + adT.aXg) - 1;
        int n6 = XG.O(n3, -68, 382);
        int n7 = n4 & (1 << 4 + adT.aXg) - 1;
        return (n6 - -68 << 8 + (adT.aXg << 1)) + (n5 << 4 + adT.aXg) + n7;
    }
}

