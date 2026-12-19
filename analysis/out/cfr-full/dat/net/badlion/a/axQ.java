/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.XH;
import net.badlion.a.XW;
import net.badlion.a.axf;
import net.badlion.a.axp;
import net.badlion.a.db;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class axq
extends axp {
    private final XH bVL = new XH();

    public axq(axf axf2) {
        super(axf2, "Find Stronghold", a.TICK_EVENT);
    }

    @Override
    protected void f(Event event) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        this.bVL.Q((int)Math.floor(uP2.lO()), (int)Math.floor(uP2.lP() - 0.5), (int)Math.floor(uP2.lQ()));
        XW xW2 = uP2.kA().k(this.bVL).alW();
        if (xW2 == null) {
            return;
        }
        String string = xW2.akY().substring(10);
        if (string.equals("stonebrick") || string.equals("stone_brick_stairs") || string.equals("monster_egg") || string.equals("end_portal_frame")) {
            this.complete();
        }
    }
}

