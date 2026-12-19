/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.PW;
import net.badlion.a.PY;
import net.badlion.a.Qa;
import net.badlion.a.av;

public class au
extends PW {
    private final av eJ;

    public au(int n2, av av2) {
        super(n2);
        this.eJ = av2;
    }

    @Override
    protected void a(Set<Integer> set, int n2) {
        for (PY pY2 : this.eJ.dg()) {
            if (!set.contains(pY2.getId())) continue;
            Qa qa2 = pY2.Tu();
            Qa.b b2 = qa2.TI();
            b2.cA(n2);
            avs avs2 = this.eJ.D(pY2.getId());
            if (avs2 == null) continue;
            avs2.h = qa2.aL(pY2.getWidth(), this.eJ.l);
            avs2.i = qa2.aM(pY2.getHeight(), this.eJ.m);
        }
    }
}

