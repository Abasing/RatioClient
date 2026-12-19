/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.replay.effects.impl;

import net.badlion.a.aBP;
import net.badlion.a.agS;
import net.badlion.a.db;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.T;

@aBP
public class Saturation
extends agS {
    private transient boolean changedState = false;

    public Saturation(long l2, long l3) {
        super(l2, l3);
    }

    @Override
    public zu<?> getSettings(boolean bl2) {
        return new zt().bT("replay-effects-effect-entry");
    }

    @Override
    public void applyEffect(long l2) {
        T t2 = db.getInstance().getWrapper().getActiveModProfile().getColorSaturation();
        if (l2 < this.start.longValue()) {
            return;
        }
        if (l2 > this.end.longValue()) {
            t2.setEnabled(false);
            return;
        }
        if (!this.changedState) {
            this.changedState = true;
            t2.setEnabled(true);
        }
    }
}

