/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.aBP;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public abstract class a {
    @aBP
    protected MutableDouble opacity = new MutableDouble(0.0);
    @aBP
    protected MutableBoolean enabled = new MutableBoolean(false);

    public boolean isEnabled() {
        boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().isEnabled();
        return bl2 && this.enabled.getValue() != false;
    }

    public void reset() {
        this.enabled.setValue(false);
        this.opacity.setValue(0.0);
    }

    @aBP
    public abstract void setupWaterFog(Object var1);

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public MutableDouble getOpacity() {
        return this.opacity;
    }
}

