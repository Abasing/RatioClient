/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.amR;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;

public class W
extends ait {
    public static final aCN baT = new aCN();
    private static final List<amR> bJb = new ArrayList<amR>(Arrays.asList(new amR((Object)((Object)WY.DARK_PURPLE) + "Forceful Ember Chestplate", null, 1), new amR("Boat", null, -1), new amR((Object)((Object)WY.BLUE) + "Aspect of the End", null, 1)));

    public W() {
        super("ItemPickupLog", LC.cW("Item Pickup Log"), true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.0f, 338.0f, 60.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            Collection<amR> collection;
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!ais2.isEnabled() || ais2.itemPickupLog.isFalse() || !asw.isOnSkyblock()) {
                return;
            }
            Collection<amR> collection2 = collection = db.getInstance().fD().isOpen() ? bJb : ais.bhb.aFU();
            if (collection.isEmpty()) {
                return;
            }
            this.aDY();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            int n2 = 0;
            for (amR amR2 : collection) {
                String string = (amR2.aOy() > 0 ? (Object)((Object)WY.GREEN) + "+" : (Object)((Object)WY.RED) + "-") + " " + Math.abs(amR2.aOy()) + "x " + (Object)((Object)WY.RESET) + amR2.getDisplayName();
                this.a(amR2.getRenderStringId(), 1.0f, (float)n2, string, ais2.fancyFont.isTrue(), baT);
                n2 += 10;
            }
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.itemPickupLog.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.itemPickupLog.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.cW("Item Pickup Log");
    }
}

