/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.zu;

public class Ke {
    private final List<zu<?>> Jw;
    private final float aog;
    private final float aoh;
    private final float xPosition;

    public Ke(List<zu<?>> list, float f2, float f3, float f4) {
        this.Jw = new ArrayList(list);
        this.aog = f2;
        this.aoh = f3;
        this.xPosition = f4;
    }

    public List<zu<?>> getItems() {
        return this.Jw;
    }

    public float Ks() {
        return this.aog;
    }

    public float Kt() {
        return this.aoh;
    }

    public float Ku() {
        return this.xPosition;
    }
}

