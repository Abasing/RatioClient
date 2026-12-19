/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Function;
import net.badlion.a.LC;
import net.badlion.a.avJ;
import net.badlion.a.avK;
import net.badlion.clientcommon.mods.render.keystrokes.animations.f;

public enum avI {
    HALF(LC.cW("Half"), avK::new),
    FULL(LC.cW("Complete"), avJ::new);

    private final String name;
    private final Function<Double, f> factory;

    private avI(String string2, Function<Double, f> function) {
        this.name = string2;
        this.factory = function;
    }

    public String getName() {
        return LC.translate(this.name, new Object[0]);
    }

    public f create(double d2) {
        return this.factory.apply(d2);
    }
}

