/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.Jg;
import net.badlion.a.aBN;
import net.badlion.a.aCN;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class Jb {
    protected aCN buttonColor;
    protected aCN backgroundColor;
    protected MutableBoolean highlight;
    protected aCN highlightColor;
    protected Jg outlineData;

    public Jb(aCN aCN2, aCN aCN3, MutableBoolean mutableBoolean, aCN aCN4, Jg jg2) {
        this.buttonColor = aCN2;
        this.backgroundColor = aCN3;
        this.highlight = mutableBoolean;
        this.highlightColor = aCN4;
        this.outlineData = jg2;
    }

    public void q(aCN aCN2) {
        this.buttonColor = aCN2;
    }

    public void r(aCN aCN2) {
        this.backgroundColor = aCN2;
    }

    public void M(MutableBoolean mutableBoolean) {
        this.highlight = mutableBoolean;
    }

    public void s(aCN aCN2) {
        this.highlightColor = aCN2;
    }

    public aCN Ib() {
        return this.buttonColor;
    }

    public aCN Ic() {
        return this.backgroundColor;
    }

    public MutableBoolean Id() {
        return this.highlight;
    }

    public aCN Ie() {
        return this.highlightColor;
    }

    public Jg op() {
        return this.outlineData;
    }
}

