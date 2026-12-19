/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.anA;
import org.jetbrains.annotations.Nullable;

public class any<Point extends anA<Point>> {
    @Nullable
    private final List<Point> bBq;

    private any(@Nullable List<Point> list) {
        this.bBq = list;
    }

    public static <Point extends anA<Point>> any<Point> am(List<Point> list) {
        return new any<Point>(list);
    }

    public static <Point extends anA<Point>> any<Point> aPU() {
        return new any<Point>(null);
    }

    public boolean isSuccess() {
        return this.bBq != null;
    }

    public boolean aPV() {
        return this.bBq == null;
    }

    public List<Point> getPath() {
        if (this.bBq == null) {
            throw new IllegalStateException();
        }
        return this.bBq;
    }

    public double length() {
        if (this.aPV()) {
            return 0.0;
        }
        double d2 = 0.0;
        anA anA2 = null;
        for (anA anA3 : this.getPath()) {
            if (anA2 != null) {
                d2 += anA2.a(anA3);
            }
            anA2 = anA3;
        }
        return d2;
    }
}

