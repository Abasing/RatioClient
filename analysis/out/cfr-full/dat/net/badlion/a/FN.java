/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.Vg;
import net.badlion.a.Vm;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import org.jetbrains.annotations.NotNull;

public class fn
extends Event {
    private final int qT;
    private final int hn;
    private final int ho;
    @NotNull
    private final Vg stack;

    public fn(int n2, int n3, int n4, @NotNull Vg vg2) {
        super(a.ITEM_TOOLTIP_RENDER);
        this.qT = n2;
        this.hn = n3;
        this.ho = n4;
        this.stack = vg2;
    }

    public fn(int n2) {
        this(n2, 0, 0, Vm.aLl);
    }

    public int kX() {
        return this.qT;
    }

    public int kY() {
        return this.hn;
    }

    public int kZ() {
        return this.ho;
    }

    @NotNull
    public Vg la() {
        return this.stack;
    }
}

