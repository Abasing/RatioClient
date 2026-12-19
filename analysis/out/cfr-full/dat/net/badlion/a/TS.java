/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.Collection;
import net.badlion.a.AO;
import net.badlion.a.LC;
import net.badlion.a.sA;
import net.badlion.a.tq;
import net.badlion.a.tt;
import net.badlion.a.tu;
import net.badlion.a.zu;

public class ts
extends tq {
    private final sA Oc;

    public ts(sA sA2) {
        this.Oc = sA2;
        this.setup();
    }

    @Override
    protected Collection<zu<?>> wE() {
        return Lists.newArrayList((Object[])new zu[]{((AO)new AO(LC.b("Presets", new Object[0])).bT("replay-common-menu-content-container-entry")).f(new tt(this)), ((AO)new AO(LC.b("Path Smoothing", new Object[0])).bT("replay-common-menu-content-container-entry")).f(new tu(this))});
    }

    static /* synthetic */ sA a(ts ts2) {
        return ts2.Oc;
    }
}

