/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.badlion.a.axf;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public abstract class axp {
    private final axf clI;
    private final String name;
    private final Set<a> clJ;
    private long clK = -1L;

    public axp(axf axf2, String string, a ... aArray) {
        this.clI = axf2;
        this.name = string;
        this.clJ = new HashSet<a>(Arrays.asList(aArray));
    }

    protected abstract void f(Event var1);

    public final void onEvent(Event event) {
        if (!this.isCompleted()) {
            this.f(event);
        }
    }

    protected void complete() {
        this.clK = System.currentTimeMillis() - this.clI.blb();
    }

    public void reset() {
        this.clK = -1L;
    }

    public boolean isCompleted() {
        return this.clK != -1L;
    }

    public long bln() {
        return this.clK;
    }

    public String getName() {
        return this.name;
    }

    public Set<a> blo() {
        return this.clJ;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        axp axp2 = (axp)object;
        return Objects.equals(this.name, axp2.name);
    }

    public int hashCode() {
        return Objects.hash(this.name);
    }
}

