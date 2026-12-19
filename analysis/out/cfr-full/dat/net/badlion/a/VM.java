/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Arrays;
import net.badlion.a.Vg;
import net.badlion.a.db;
import org.jetbrains.annotations.NotNull;

public final class Vm {
    public static final Vg aLl = db.minecraft.UW().aaD();

    private Vm() {
        throw new IllegalStateException();
    }

    @NotNull
    public static Vg[] cT(int n2) {
        Object[] objectArray = new Vg[n2];
        Arrays.fill(objectArray, aLl);
        return objectArray;
    }
}

