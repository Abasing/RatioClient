/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.aBN;
import net.badlion.a.asw;
import net.badlion.a.axP;
import net.badlion.a.axS;
import net.badlion.a.ayf;
import net.badlion.a.ayh;
import net.badlion.a.ayv;

@aBN
public class ayg {
    private static final Map<String, asw.b> SKYTILS_ISLAND_NAMES = new ayh();
    private String name;
    private List<ayf> waypoints;
    private String island;

    public axS bmJ() {
        axS axS2 = new axS();
        axS2.lc(this.name);
        axP axP2 = axS2.bmx();
        if (this.island != null) {
            Object object = SKYTILS_ISLAND_NAMES.get(this.island);
            if (object != null) {
                axP2.a((asw.b)((Object)object));
            } else {
                axP2.b(ayv.TYPE).setValue(false);
            }
        } else {
            axP2.b(ayv.TYPE).setValue(false);
        }
        for (ayf ayf2 : this.waypoints) {
            axS2.a(ayf2.bmH());
        }
        return axS2;
    }

    public void lg(String string) {
        this.island = string;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void a(ayf ayf2) {
        if (this.waypoints == null) {
            this.waypoints = new ArrayList<ayf>();
        }
        this.waypoints.add(ayf2);
    }
}

