/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.zu;

public class Kf {
    private final List<zu<?>> Jw;
    private final float aoi;
    private final float aoj;
    private final float yPosition;

    public Kf(List<zu<?>> list, float f2, float f3, float f4) {
        this.Jw = new ArrayList(list);
        this.aoi = f2;
        this.aoj = f3;
        this.yPosition = f4;
    }

    public List<zu<?>> getItems() {
        return this.Jw;
    }

    public float Kv() {
        return this.aoi;
    }

    public float Kw() {
        return this.aoj;
    }

    public float Kx() {
        return this.yPosition;
    }
}

