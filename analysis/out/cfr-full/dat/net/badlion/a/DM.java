/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBP;

public class dm {
    public static int lL = 1;
    public static int lM = 2;
    public static int lN = 4;
    public static int lO = 8;
    public static int lP = 16;
    public static int lQ = 32;
    public static int lR = 64;
    public static int lS = 128;
    public static int lT = 256;
    public static int lU = 512;
    public static int lV = 1024;
    public static int lW = 2048;
    public static int lX = 4096;
    public static int lY = 8192;
    public static int lZ = 16384;
    public static int ma = 32768;
    public static int mb = 65536;
    public static int md = 131072;
    public static int me = 262144;
    public static int mf = 524288;
    public static int mg = 0x100000;
    public static int mh = 0x200000;
    public static int mi = 0x400000;
    @aBP
    public String cpu = "UNKNOWN";
    @aBP
    public String cpuVendor = "UNKNOWN";
    @aBP
    public int gl = 0;
    @aBP
    public String glRenderer;
    @aBP
    public String glVer;
    @aBP
    public String glVendor;

    public void c(int n2, boolean bl2) {
        this.gl = bl2 ? (this.gl |= n2) : (this.gl &= ~n2);
    }

    public boolean O(int n2) {
        return (this.gl & n2) == n2;
    }
}

