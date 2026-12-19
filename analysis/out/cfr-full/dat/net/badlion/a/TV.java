/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Collections;
import net.badlion.a.AO;
import net.badlion.a.LC;
import net.badlion.a.tq;
import net.badlion.a.tw;
import net.badlion.a.zu;

public class tv
extends tq {
    private final long currentTime;
    private final long Oe;

    public tv(long l2, long l3) {
        this.currentTime = l2;
        this.Oe = l3;
        this.setup();
    }

    @Override
    protected Collection<zu<?>> wE() {
        return Collections.singletonList(((AO)new AO(LC.b("Circle Path", new Object[0])).bT("replay-common-menu-content-container-entry")).f(new tw(this)));
    }

    static /* synthetic */ long a(tv tv2) {
        return tv2.currentTime;
    }

    static /* synthetic */ long b(tv tv2) {
        return tv2.Oe;
    }
}

