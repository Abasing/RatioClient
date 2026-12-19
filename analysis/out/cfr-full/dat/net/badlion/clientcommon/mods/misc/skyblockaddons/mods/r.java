/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class r
extends ait {
    private static Vg bGK = db.getInstance().fr().is1_14AndUp() ? db.minecraft.UW().b(Vl.SKELETON_SKULL) : db.minecraft.UW().b(Vl.SKULL);
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public r() {
        super("DungeonDeathCounter", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.0f, 78.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            int n2 = ais.bhD.aIJ();
            boolean bl2 = db.getInstance().fD().isOpen();
            if (!bl2 && !asw.isInDungeon()) {
                return;
            }
            String string = Integer.toString(n2);
            this.aDY();
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            this.b(18, 0, ais2.fancyFont.isTrue(), new cq(this.stringRenderId, string, 1.0f, ais2.dungeonDeathCounterColor));
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.a(bGK, 0, -1);
            aF.glPopMatrix();
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showDungeonDeathCounter.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showDungeonDeathCounter.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Dungeon Death Counter", new Object[0]);
    }
}

