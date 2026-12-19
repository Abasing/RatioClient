/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.List;

public class be {
    public static <T> T d(List<T> list, int n2) {
        int n3 = list.size();
        T t2 = list.get(n2);
        list.set(n2, list.get(n3 - 1));
        list.remove(n3 - 1);
        return t2;
    }

    public static <T> void a(List<T> list, int n2, int n3, T t2) {
        if (n3 == 0) {
            list.set(n2, t2);
        } else {
            list.add(n2 + n3, t2);
        }
    }
}

