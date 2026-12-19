/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  amo
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.cH;

public class cG {
    private static final Function<amo, Iterable<Comparable>> ik = new cH();

    public static List<Iterable<Comparable>> c(List<amo> list) {
        return Lists.transform(list, ik);
    }
}

