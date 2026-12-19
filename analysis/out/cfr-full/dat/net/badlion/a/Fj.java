/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.aKv;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import org.jetbrains.annotations.Nullable;

public class fj
extends Event {
    private final aKv.b qP;

    public fj(aKv.b b2) {
        super(a.HYPIXEL_CHANGE_LOCATION);
        this.qP = b2;
    }

    @Nullable
    public aKv.b kQ() {
        return this.qP;
    }
}

