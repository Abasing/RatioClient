/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.Fo;
import net.badlion.a.Fz;
import net.badlion.a.Yv;
import net.badlion.a.ayS;
import net.badlion.a.mR;
import net.badlion.a.nc;
import net.badlion.a.ns;
import net.badlion.a.zu;

public class nx
extends ns {
    private final ayS section;
    private final boolean GY;

    public nx(ayS ayS2) {
        this(ayS2, true);
    }

    public nx(ayS ayS2, boolean bl2) {
        this.section = ayS2;
        this.GY = bl2;
    }

    @Override
    public String getDisplayName() {
        return this.section.getName();
    }

    @Override
    public Collection<Yv> sx() {
        return this.section.getFilters();
    }

    @Override
    public String getDescription() {
        return this.section.getDescription();
    }

    @Override
    public boolean isFavorite() {
        return this.section.isFavorite();
    }

    @Override
    public boolean isEnabled() {
        return false;
    }

    public Fz f(nc nc2) {
        return new Fz(nc2, this.section, "side-lite", this.GY);
    }

    public Fo c(mR mR2) {
        return new Fo(this.section);
    }

    public /* synthetic */ zu b(mR mR2) {
        return this.c(mR2);
    }

    public /* synthetic */ zu b(nc nc2) {
        return this.f(nc2);
    }
}

