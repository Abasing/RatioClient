/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.Yq;
import net.badlion.a.qk;
import net.badlion.clientcommon.util.cx;

public class qS
extends qk {
    public qS(Yq yq2) {
        this(yq2, null);
    }

    public qS(Yq yq2, cx<Boolean> cx2) {
        super(LC.b("Reset Mod", new Object[0]), LC.b("Are you sure you want to reset {0}", yq2.getDisplayName()), LC.b("Reset", new Object[0]), LC.b("Cancel", new Object[0]), qk.a.DELETE, bl2 -> {
            if (bl2.booleanValue()) {
                yq2.reset();
            }
            if (cx2 != null) {
                cx2.update((Boolean)bl2);
            }
        });
    }
}

