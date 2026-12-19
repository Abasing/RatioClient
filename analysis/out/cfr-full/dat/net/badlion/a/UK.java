/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.Hr;
import net.badlion.a.LC;
import net.badlion.a.agC;
import net.badlion.a.agD;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.uh;
import net.badlion.a.zu;

public class uk
extends uh {
    private Hr OQ;
    private Hr OS;

    public uk(float f2, agC agC2, ahE ahE2, ahD ahD2) {
        super(LC.b("Edit Time Keyframe", new Object[0]), f2, agC2, ahE2, ahD2);
    }

    @Override
    public Collection<zu<?>> wI() {
        Collection<zu<?>> collection = super.wI();
        int n2 = ((ahD)this.value).d(agD.bdX).get();
        this.OQ = ((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Timeline Minutes", new Object[0]), null).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, (float)((int)this.Ow) / 60.0f)).aN((float)n2 / 60000.0f)).a(new DecimalFormat("0"));
        collection.addAll(Arrays.asList(this.OQ, this.OS = ((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Timeline Seconds", new Object[0]), null).bT("replay-edit-popup-entry")).aM(0.1f)).D(0.0f, 60.0f)).aN((float)n2 / 1000.0f % 60.0f)).a(new DecimalFormat("0.0"))));
        return collection;
    }

    @Override
    public void save() {
        ((ahD)this.value).b(agD.bdX, (int)this.OQ.getValue() * 60000 + (int)(this.OS.getValue() * 1000.0f));
        super.save();
    }
}

