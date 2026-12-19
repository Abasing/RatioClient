/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.aok;
import net.badlion.a.aol;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aoj {
    private static final Logger LOGGER = LogManager.getLogger(aoj.class);
    private static final int[] bDI = new int[]{3, 2, 4, 1, 5, 0, 6};
    private static final Map<Long, Integer> bDJ = aoj.aRg();
    private static final int bDK = 7;
    private final int[][] bDL = aoj.ge(86);
    private int bDM;
    private final aok[] bDN = aoj.gf(43);
    private int bDO;
    private final aol bDP = new aol(10000000);

    public int b(aok aok2) {
        for (int i2 = 0; i2 < 7; ++i2) {
            if (!aok2.gi(i2)) continue;
            return i2;
        }
        aok aok3 = new aok();
        aok3.e(aok2);
        aok3.aRh();
        for (int i3 = 0; i3 < 7; ++i3) {
            if (!aok3.gi(i3)) continue;
            return i3;
        }
        return this.c(aok2);
    }

    private int c(aok aok2) {
        int n2 = 0;
        int n3 = Integer.MIN_VALUE;
        aok aok3 = new aok();
        for (int i2 = 0; i2 < 7; ++i2) {
            if (!aok2.gg(i2)) continue;
            aok3.e(aok2);
            aok3.gh(i2);
            int n4 = -this.d(aok3);
            if (n4 <= n3) continue;
            n3 = n4;
            n2 = i2;
        }
        return n2;
    }

    public int d(aok aok2) {
        return this.a(aok2, Integer.MAX_VALUE);
    }

    public int a(aok aok2, int n2) {
        if (aok2.aRl()) {
            return (43 - aok2.aRj()) / 2;
        }
        int n3 = -(42 - aok2.aRj()) / 2;
        int n4 = (43 - aok2.aRj()) / 2;
        while (n3 < n4) {
            int n5 = n3 + (n4 - n3) / 2;
            if (n5 <= 0 && n3 / 2 < n5) {
                n5 = n3 / 2;
            } else if (n5 >= 0 && n4 / 2 > n5) {
                n5 = n4 / 2;
            }
            int n6 = this.a(aok2, n5, n5 + 1, n2);
            if (n6 <= n5) {
                n4 = n6;
                continue;
            }
            n3 = n6;
        }
        return n3;
    }

    private int a(aok aok2, int n2, int n3, int n4) {
        int n5;
        Integer n6;
        if (n4 == 0 || aok2.aRk()) {
            return 0;
        }
        long l2 = aok2.aRn();
        if (l2 == 0L) {
            return -(42 - aok2.aRj()) / 2;
        }
        if (aok2.aRj() == 7 && (n6 = bDJ.get(aok2.aRi())) != null) {
            return n6;
        }
        int n7 = (41 - aok2.aRj()) / 2;
        int n8 = this.bDP.get(aok2.aRi());
        if (n8 != Integer.MIN_VALUE) {
            n7 = n8 - 19;
        }
        if (n3 > n7) {
            n3 = n7;
            if (n2 >= n7) {
                return n7;
            }
        }
        int n9 = 0;
        int[] nArray = this.bDL[this.bDM++];
        int[] nArray2 = this.bDL[this.bDM++];
        for (int i2 = bDI.length - 1; i2 >= 0; --i2) {
            long l3 = l2 & aok.gl(bDI[i2]);
            if (l3 == 0L) continue;
            n5 = bDI[i2];
            nArray[n9] = 0;
            nArray2[n9] = 0;
            ++n9;
            int n10 = aok2.S(l3);
            for (int i3 = 0; i3 < n9; ++i3) {
                if (n10 < nArray2[i3]) continue;
                int n11 = nArray2[i3];
                nArray2[i3] = n10;
                n10 = n11;
                n11 = nArray[i3];
                nArray[i3] = n5;
                n5 = n11;
            }
        }
        aok aok3 = this.bDN[this.bDO++];
        for (int i4 = 0; i4 < n9; ++i4) {
            int n12 = nArray[i4];
            aok3.e(aok2);
            aok3.gh(n12);
            n5 = -this.a(aok3, -n3, -n2, n4 - 1);
            if (n5 >= n3) {
                this.bDM -= 2;
                --this.bDO;
                return n5;
            }
            if (n5 <= n2) continue;
            n2 = n5;
        }
        this.bDM -= 2;
        --this.bDO;
        this.bDP.d(aok2.aRi(), n2 + 19);
        return n2;
    }

    private static int[][] ge(int n2) {
        int[][] nArrayArray = new int[n2][];
        for (int i2 = 0; i2 < n2; ++i2) {
            nArrayArray[i2] = new int[bDI.length];
        }
        return nArrayArray;
    }

    private static aok[] gf(int n2) {
        aok[] aokArray = new aok[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            aokArray[i2] = new aok();
        }
        return aokArray;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Map<Long, Integer> aRg() {
        try (InputStream inputStream = x.getResourceAsStream("blc/skyblock/fourinarowEval7.dat");){
            if (inputStream != null) {
                DataInputStream dataInputStream = new DataInputStream(inputStream);
                HashMap<Long, Integer> hashMap = new HashMap<Long, Integer>();
                try {
                    while (true) {
                        long l2 = dataInputStream.readLong();
                        int n2 = dataInputStream.readInt();
                        hashMap.put(l2, n2);
                    }
                }
                catch (EOFException eOFException) {
                    HashMap<Long, Integer> hashMap2 = hashMap;
                    if (inputStream == null) return hashMap2;
                    if (var1_2 == null) {
                        inputStream.close();
                        return hashMap2;
                    }
                    try {
                        inputStream.close();
                        return hashMap2;
                    }
                    catch (Throwable throwable) {
                        var1_2.addSuppressed(throwable);
                        return hashMap2;
                    }
                }
            }
            LOGGER.error("Failed to load precomputed four in a row solver data");
            return new HashMap<Long, Integer>();
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load precomputed four in a row solver data: " + exception.getMessage(), (Throwable)exception);
        }
        return new HashMap<Long, Integer>();
    }
}

