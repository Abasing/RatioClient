/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.IndexColorModel;
import net.badlion.a.WY;

public class Xd {
    private static final IndexColorModel aNB;

    public static byte dH(int n2) {
        return ((byte[])aNB.getDataElements(n2, null))[0];
    }

    static {
        int[] nArray = new int[16];
        int n2 = 0;
        for (WY wY2 : WY.values) {
            if (!wY2.isColor()) continue;
            nArray[n2++] = wY2.getColor();
        }
        int n3 = (int)Math.ceil(Math.log(nArray.length) / Math.log(2.0));
        aNB = new IndexColorModel(n3, nArray.length, nArray, 0, false, -1, 0);
    }
}

