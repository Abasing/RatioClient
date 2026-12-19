/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;

public final class s {
    public static Integer[] bU(int n2, int n3) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i2 = n2; i2 < n3; ++i2) {
            arrayList.add(i2);
        }
        return arrayList.toArray(new Integer[0]);
    }
}

