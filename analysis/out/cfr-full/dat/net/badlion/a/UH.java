/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.Hr;
import net.badlion.a.LC;
import net.badlion.a.agC;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ug;
import net.badlion.a.zu;

public class uh
extends ug<ahD> {
    protected float Ow;
    protected agC OL;
    protected ahE OM;
    protected Hr Ox;
    protected Hr Oy;

    public uh(String string, float f2, agC agC2, ahE ahE2, ahD ahD2) {
        super(string, ahD2);
        this.Ow = f2;
        this.OL = agC2;
        this.OM = ahE2;
    }

    @Override
    public Collection<zu<?>> wI() {
        this.Ox = ((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Minutes", new Object[0]), null).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, (float)((int)this.Ow) / 60.0f)).aN((int)(((ahD)this.value).getTime() / 60000L))).a(new DecimalFormat("0"));
        return new ArrayList(Arrays.asList(this.Ox, this.Oy = ((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Seconds", new Object[0]), null).bT("replay-edit-popup-entry")).aM(0.1f)).D(0.0f, 60.0f)).aN((float)((ahD)this.value).getTime() / 1000.0f % 60.0f)).a(new DecimalFormat("0.0"))));
    }

    @Override
    public void save() {
        long l2 = (int)this.Ox.getValue() * 60000 + (int)(this.Oy.getValue() * 1000.0f);
        this.OL.a(this.OM, (ahD)this.value, l2);
    }
}

