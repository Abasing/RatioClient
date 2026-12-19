/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.aIR;
import net.badlion.a.oZ;
import net.badlion.a.ph;
import net.badlion.a.zu;

public class pd
extends ph {
    public pd(oZ oZ2) {
        super(oZ2);
    }

    @Override
    public List<zu<?>> a(aIR aIR2) {
        return Collections.singletonList(new Ah(LC.b("No Data Found!", new Object[0])).bT("sba-profile-viewer-loading-text"));
    }
}

