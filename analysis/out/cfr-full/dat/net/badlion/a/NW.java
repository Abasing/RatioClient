/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.Fm;
import net.badlion.a.Fu;
import net.badlion.a.Yq;
import net.badlion.a.Yv;
import net.badlion.a.mR;
import net.badlion.a.nc;
import net.badlion.a.ns;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bo;

public class nw
extends ns {
    private final Yq GR;
    private final bo GS;
    private final boolean GT;
    private final boolean GY;

    public nw(Yq yq2, bo bo2) {
        this(yq2, bo2, false);
    }

    public nw(Yq yq2, bo bo2, boolean bl2) {
        this(yq2, bo2, bl2, bl2);
    }

    public nw(Yq yq2, bo bo2, boolean bl2, boolean bl3) {
        this.GR = yq2;
        this.GS = bo2;
        this.GT = bl2;
        this.GY = bl3;
    }

    @Override
    public String getDisplayName() {
        return this.GR.getDisplayName();
    }

    @Override
    public Collection<Yv> sx() {
        return this.GR.getModFilters();
    }

    @Override
    public String getDescription() {
        return this.GR.getDescription();
    }

    @Override
    public boolean isFavorite() {
        return this.GR.isFavorite();
    }

    @Override
    public boolean isEnabled() {
        return this.GR.isEnabled();
    }

    public Fu e(nc nc2) {
        return new Fu(this.GT, nc2, this.GR, this.GS, "side-lite", this.GY);
    }

    public Fm d(mR mR2) {
        return new Fm(this.GR);
    }

    public Yq sy() {
        return this.GR;
    }

    public bo getCategory() {
        return this.GS;
    }

    public /* synthetic */ zu b(mR mR2) {
        return this.d(mR2);
    }

    public /* synthetic */ zu b(nc nc2) {
        return this.e(nc2);
    }
}

