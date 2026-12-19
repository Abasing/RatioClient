/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.Recycler
 *  io.netty.util.Recycler$Handle
 */
package net.badlion.a;

import io.netty.util.Recycler;
import net.badlion.a.cl;
import net.badlion.clientcommon.util.bM;

public class ck
extends pz.a
implements bM {
    private static final Recycler<ck> gX = new cl();
    private final Recycler.Handle gY;

    public ck(Recycler.Handle handle) {
        super(-1, -1, null);
        this.gY = handle;
    }

    @Override
    public void recycle() {
        gX.recycle((Object)this, this.gY);
    }

    public static ck a(int n2, int n3, Object object) {
        ck ck2 = (ck)gX.get();
        ck2.a = n2;
        ck2.b = n3;
        ck2.c = object;
        ck2.d = true;
        return ck2;
    }
}

