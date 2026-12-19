/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class arr
extends ait {
    private final transient MutableInt[] bzG = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public arr() {
        super("JerryBoxTracker", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_RIGHT, 0.5f, 0.5f, 250.0f, 90.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        ais ais2;
        if (event instanceof fC && (ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && ais2.jerrySpawnTracker.isTrue() && asw.isOnSkyblock() && "Jerry".equals(ais.bhL.aNh())) {
            this.aDY();
            PersistentValuesManager.a a2 = ais.bhq.aFe();
            this.b(0, 0, ais2.fancyFont.isTrue(), new cq(this.bzG[0], LC.b("{0}Green Jerry Boxes: {1}", new Object[]{WY.GREEN, a2.greenJerryBoxes}), 1.0f, aCN.afV), new cq(this.bzG[1], LC.b("{0}Blue Jerry Boxes: {1}", new Object[]{WY.BLUE, a2.blueJerryBoxes}), 1.0f, aCN.afV), new cq(this.bzG[2], LC.b("{0}Purple Jerry Boxes: {1}", new Object[]{WY.DARK_PURPLE, a2.purpleJerryBoxes}), 1.0f, aCN.afV), new cq(this.bzG[3], LC.b("{0}Golden Jerry Boxes: {1}", new Object[]{WY.GOLD, a2.goldenJerryBoxes}), 1.0f, aCN.afV));
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.jerrySpawnTracker.isTrue() && asw.isOnSkyblock() && "Jerry".equals(ais.bhL.aNh());
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.jerrySpawnTracker.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Jerry Mayor - Jerry Spawn Tracker", new Object[0]);
    }
}

