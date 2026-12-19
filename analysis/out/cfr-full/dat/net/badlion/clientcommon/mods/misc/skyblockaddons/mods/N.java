/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.UI;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.eK;
import net.badlion.a.eU;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class n
extends Ys {
    private static final int bGC = 1;
    private transient int adj = 0;
    private transient boolean bGD = false;

    public n() {
        super("Disable Enderman Teleport", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableDisableEndermanTeleportation.isTrue();
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.ATTACK_ENTITY);
        this.registerEvent(a.ENDERMAN_TELEPORT);
    }

    @Override
    public void onEvent(Event event) {
        UI uI2;
        if (event instanceof eK && (uI2 = ((eK)event).kw()).Xk() && !uI2.isDead()) {
            this.bGD = true;
        }
        if (event instanceof fT && this.bGD && this.adj++ > 1) {
            this.adj = 0;
            this.bGD = false;
        }
        if (event instanceof eU && this.bGD) {
            event.setCancelled(true);
        }
    }
}

