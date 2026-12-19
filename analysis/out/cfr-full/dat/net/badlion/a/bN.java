/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.bS;

public abstract class bN
extends bfh {
    protected List<bS> gD = Lists.newArrayListWithCapacity((int)17424);

    @Override
    public void a(double d2, double d3, double d4) {
        super.a(d2, d3, d4);
        this.gD.clear();
    }

    public void a(bS bS2) {
        this.gD.add(bS2);
    }

    public abstract void ee();
}

