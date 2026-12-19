/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.gm;

public class gn {
    private final String category;
    private final String name;
    private final gm rU;
    private final Function<Boolean, Boolean> rV;
    private boolean rW;
    private boolean rX;
    private boolean rY = true;

    public gn(String string, String string2, gm gm2, Function<Boolean, Boolean> function) {
        this(string, string2, gm2, function, true, false);
    }

    public gn(String string, String string2, gm gm2, Function<Boolean, Boolean> function, boolean bl2) {
        this(string, string2, gm2, function, bl2, false);
    }

    public gn(String string, String string2, gm gm2, Function<Boolean, Boolean> function, boolean bl2, boolean bl3) {
        this.category = string;
        this.name = string2;
        this.rU = gm2;
        this.rV = function;
        this.rW = bl2;
        this.rX = bl3;
    }

    public String mq() {
        return this.category;
    }

    public String getName() {
        return this.name;
    }

    public gm mr() {
        return this.rU;
    }

    public Function<Boolean, Boolean> ms() {
        return this.rV;
    }

    public boolean mt() {
        return this.rW;
    }

    public boolean mu() {
        return this.rX;
    }

    public boolean mv() {
        return this.rY;
    }

    public void I(boolean bl2) {
        this.rY = bl2;
    }
}

