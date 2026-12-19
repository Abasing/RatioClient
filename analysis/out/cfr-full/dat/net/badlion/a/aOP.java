/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiM;
import net.badlion.a.aoq;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ci;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aop
extends aoq {
    private static final aCN bEa = new aCN(-65536);
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Box Around Boss", new Object[0]), this.enabled);
    }

    @aiG
    private void d(fY fY2) {
        this.aGR().ifPresent(uI2 -> ci.a(uI2, 0.75, 2.0, bEa, 3.0f, false, true, fY2.lY()));
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

