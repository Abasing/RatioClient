/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Collections;
import net.badlion.a.LC;
import net.badlion.a.agT;
import net.badlion.a.ug;
import net.badlion.a.zu;

public class tZ
extends ug<agT> {
    public tZ(agT agT2) {
        super(LC.b("Edit Effect", new Object[0]), agT2);
    }

    @Override
    public Collection<zu<?>> wI() {
        return Collections.singletonList(((agT)this.value).aAB().getSettings(true));
    }

    @Override
    public void save() {
    }
}

