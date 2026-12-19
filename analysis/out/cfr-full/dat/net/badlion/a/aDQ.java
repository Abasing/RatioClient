/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.aBP;
import org.jetbrains.annotations.NotNull;

public class adQ
implements Comparable<adQ> {
    @aBP
    private final String version;

    public adQ(String string) {
        if (string == null) {
            throw new IllegalArgumentException("Version can not be null");
        }
        if (!string.matches("[0-9]+(\\.[0-9]+)*")) {
            throw new IllegalArgumentException("Invalid version format");
        }
        this.version = string;
    }

    public final String get() {
        return this.version;
    }

    public int d(@NotNull adQ adQ2) {
        String[] stringArray = this.get().split("\\.");
        String[] stringArray2 = adQ2.get().split("\\.");
        int n2 = Math.max(stringArray.length, stringArray2.length);
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            int n4 = i2 < stringArray.length ? Integer.parseInt(stringArray[i2]) : 0;
            int n5 = n3 = i2 < stringArray2.length ? Integer.parseInt(stringArray2[i2]) : 0;
            if (n4 < n3) {
                return -1;
            }
            if (n4 <= n3) continue;
            return 1;
        }
        return 0;
    }

    public boolean equals(Object object) {
        return this == object || object != null && this.getClass() == object.getClass() && this.d((adQ)object) == 0;
    }

    public String toString() {
        return this.get();
    }

    @Override
    public /* synthetic */ int compareTo(@NotNull Object object) {
        return this.d((adQ)object);
    }
}

