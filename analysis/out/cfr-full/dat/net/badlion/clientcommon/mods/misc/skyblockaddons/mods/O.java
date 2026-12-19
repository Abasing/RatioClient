/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class o
extends ait {
    private static final Vg bGE = asA.b("\u00a7f\u00a7f\u00a77[Lvl 100] \u00a76Dolphin", null, "48f53ffe-a3f0-3280-aac0-11cc0d6121f4", "cefe7d803a45aa2af1993df2544a28df849a762663719bfefc58bf389ab7f5");
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public o() {
        super("DolphinPetCounter", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_CENTER, 0.5f, 0.2f, 102.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fC) {
            this.aDY();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.a(bGE, 0, -1);
            aF.glPopMatrix();
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            String string = String.valueOf(ais.bhq.aFe().seaCreaturesKilled);
            this.b(18, 0, ais2.fancyFont.isTrue(), new cq(this.stringRenderId, string, 1.0f));
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showDolphinPetCounter.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showDolphinPetCounter.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Dolphin Pet Counter", new Object[0]);
    }
}

