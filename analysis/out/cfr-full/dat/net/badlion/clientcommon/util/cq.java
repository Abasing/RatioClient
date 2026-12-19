/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import net.badlion.a.Xl;
import net.badlion.a.aCN;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableInt;

public class cq {
    private final MutableInt cJn;
    private final Xl cJo;
    private final float size;
    private final aCN color;

    public cq(MutableInt mutableInt, Xl xl2) {
        this(mutableInt, xl2, 1.0f);
    }

    public cq(MutableInt mutableInt, Xl xl2, aCN aCN2) {
        this(mutableInt, xl2, 1.0f, aCN2);
    }

    public cq(MutableInt mutableInt, Xl xl2, float f2) {
        this(mutableInt, xl2, f2, null);
    }

    public cq(MutableInt mutableInt, Xl xl2, float f2, aCN aCN2) {
        this.cJn = mutableInt;
        this.cJo = xl2;
        this.size = f2;
        this.color = aCN2;
    }

    public cq(MutableInt mutableInt, String string) {
        this(mutableInt, string, 1.0f);
    }

    public cq(MutableInt mutableInt, String string, aCN aCN2) {
        this(mutableInt, string, 1.0f, aCN2);
    }

    public cq(MutableInt mutableInt, String string, float f2) {
        this(mutableInt, string, f2, null);
    }

    public cq(MutableInt mutableInt, String string, float f2, aCN aCN2) {
        this.cJn = mutableInt;
        this.cJo = ab.mp(string);
        this.size = f2;
        this.color = aCN2;
    }

    public float getSize() {
        return this.size;
    }

    public MutableInt bDi() {
        return this.cJn;
    }

    public Xl bDj() {
        return this.cJo;
    }

    public aCN getColor() {
        return this.color;
    }
}

