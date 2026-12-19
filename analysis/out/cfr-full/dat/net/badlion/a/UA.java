/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.Ah;
import net.badlion.a.Hf;
import net.badlion.a.Hr;
import net.badlion.a.LC;
import net.badlion.a.ahC;
import net.badlion.a.ub;
import net.badlion.a.ug;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ua
extends ug<ahC> {
    private final float Ow;
    private Hr Ox;
    private Hr Oy;
    private String Oz = "";

    public ua(float f2, ahC ahC2) {
        super(LC.b("Edit Jump Frame", new Object[0]), ahC2);
        this.Ow = f2;
        this.Oz = ahC2.getTarget();
    }

    @Override
    public Collection<zu<?>> wI() {
        zu[] zuArray = new zu[3];
        this.Ox = ((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Minutes", new Object[0]), null).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, (float)((int)this.Ow) / 60.0f)).aN((int)(((ahC)this.value).getTime() / 60000L))).a(new DecimalFormat("0"));
        zuArray[0] = this.Ox;
        this.Oy = ((Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Seconds", new Object[0]), null).bT("replay-edit-popup-entry")).aM(0.1f)).D(0.0f, 60.0f)).aN((float)((ahC)this.value).getTime() / 1000.0f % 60.0f)).a(new DecimalFormat("0.0"));
        zuArray[1] = this.Oy;
        zuArray[2] = ((zt)new zt().bT("replay-edit-popup-entry")).d(new zu[]{new Ah(LC.b("Target timeline", new Object[0])).bT("replay-edit-popup-entry-text"), new Hf(((ahC)this.value).getTarget(), false, new ub(this)).bT("replay-edit-popup-entry-partial")});
        return Arrays.asList(zuArray);
    }

    @Override
    public void save() {
        ((ahC)this.value).setTime((int)this.Ox.getValue() * 60000 + (int)(this.Oy.getValue() * 1000.0f));
        ((ahC)this.value).setTarget(this.Oz);
    }

    static /* synthetic */ String a(ua ua2, String string) {
        ua2.Oz = string;
        return ua2.Oz;
    }
}

