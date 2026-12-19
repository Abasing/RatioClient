/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.Yv;
import net.badlion.a.mR;
import net.badlion.a.nc;
import net.badlion.a.zu;

public interface nt
extends Comparable<nt> {
    public String getDisplayName();

    public String getDescription();

    public Collection<Yv> sx();

    public boolean isFavorite();

    public boolean isEnabled();

    public zu<?> b(nc var1);

    public zu<?> b(mR var1);
}

