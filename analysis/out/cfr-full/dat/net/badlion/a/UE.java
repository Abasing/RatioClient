/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WJ;
import net.badlion.a.Xl;

public class UE {
    private final String id;
    private final Xl aLj;
    private final Xl aLk;
    private final WJ qt;
    private final boolean readOnly;

    public UE(String string, Xl xl2, Xl xl3, WJ wJ2, boolean bl2) {
        this.id = string;
        this.aLj = xl2;
        this.aLk = xl3;
        this.qt = wJ2;
        this.readOnly = bl2;
    }

    public String getId() {
        return this.id;
    }

    public Xl Wt() {
        return this.aLj;
    }

    public Xl Wu() {
        return this.aLk;
    }

    public WJ Wv() {
        return this.qt;
    }

    public boolean isReadOnly() {
        return this.readOnly;
    }
}

