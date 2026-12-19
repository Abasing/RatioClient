/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alz
 *  amo
 */
package net.badlion.a;

public class bY {
    private bY() {
    }

    public static <T extends Comparable<T>> amo<T> a(alz alz2, String string) {
        for (amo amo2 : alz2.a()) {
            if (!amo2.a().equals(string)) continue;
            return amo2;
        }
        return null;
    }

    public static <T> T b(alz alz2, String string) {
        amo<T> amo2 = bY.a(alz2, string);
        if (amo2 == null) {
            throw new IllegalArgumentException(string + " does not exist in " + alz2);
        }
        return (T)alz2.b(amo2);
    }

    public static boolean a(alz alz2, alz alz3) {
        afh afh2;
        if (alz2 == alz3) {
            return true;
        }
        afh afh3 = alz2.c();
        return afh3 == (afh2 = alz3.c()) && afh3.c(alz2) == afh2.c(alz3);
    }
}

