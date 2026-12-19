/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.anB;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ci;

public class anw
extends aiP {
    private transient anB<?> bBp;

    public void a(anB<?> anB2) {
        this.bBp = anB2;
    }

    @aiG
    public void c(fY fY2) {
        HashSet hashSet = new HashSet();
        this.bBp.aPZ().limit(1000L).forEach(anA2 -> {
            ci.a((double)anA2.getX(), (double)anA2.getY(), (double)anA2.getZ(), 1.0, 1.0, 1.0, new aCN(-16711936), false, true, fY2.lY());
            anA2.aPY().forEach(anA3 -> {
                if (!hashSet.add(Pair.of(anA2, anA3))) {
                    return;
                }
                ci.a((double)anA2.getX() + 0.5, (double)anA2.getY() + 0.5, (double)anA2.getZ() + 0.5, (double)anA3.getX() + 0.5, (double)anA3.getY() + 0.5, (double)anA3.getZ() + 0.5, new aCN(0x55FF0000), 1.0f, false, fY2.lY());
            });
        });
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.bBp != null;
    }
}

