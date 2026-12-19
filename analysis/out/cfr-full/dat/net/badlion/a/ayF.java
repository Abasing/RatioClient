/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.axR;

@aBN
public class ayf {
    private boolean enabled = true;
    private String island;
    private String name;
    private Integer x;
    private Integer y;
    private Integer z;

    public axR bmH() {
        axR axR2 = new axR();
        axR2.setName(this.name);
        axR2.setEnabled(this.enabled);
        axR2.B(this.x.intValue());
        axR2.C(this.y.intValue());
        axR2.D(this.z.intValue());
        return axR2;
    }

    public String bmI() {
        return this.island;
    }
}

