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
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.aoH;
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

public class ax
extends ait {
    private final transient MutableInt renderStringId = new MutableInt(-1);

    public ax() {
        super("ToxicArrowPoisonCounter", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_RIGHT, 0.8594f, 0.375f, 201.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            boolean bl2 = db.getInstance().fD().isOpen();
            int n2 = this.aUW();
            if (n2 == 0) {
                if (bl2) {
                    n2 = 13;
                } else {
                    return;
                }
            }
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            this.aDY();
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.aUV();
            aF.glPopMatrix();
            if (ais2.toxicArrowPoisonMode == a.FULL) {
                this.b(17, 0, ais2.fancyFont.isTrue(), new cq(this.renderStringId, String.format("Arrow Poison: %,d", n2), 1.0f, new aCN(-1)));
            } else {
                String string = String.format("%,d", n2);
                int n3 = db.minecraft.UO().cq(string);
                this.b(16 - n3, 3, ais2.fancyFont.isTrue(), new cq(this.renderStringId, String.format("%,d", n2), 1.0f, new aCN(-1)));
            }
            this.aDZ();
        }
        super.onEvent(event);
    }

    private void aUV() {
        aoH aoH2 = ais.bhx.aFK().get("TOXIC_ARROW_POISON");
        if (aoH2 != null) {
            this.a(aoH2.BB(), 0, -1);
        }
    }

    public int aUW() {
        if (db.minecraft.UP() == null) {
            return 0;
        }
        int n2 = 0;
        for (Vg vg2 : db.minecraft.UP().YF().getContents()) {
            String string;
            if (vg2 == null || vg2.isEmpty() || !"TOXIC_ARROW_POISON".equals(string = asA.ad(vg2))) continue;
            n2 += vg2.getStackSize();
        }
        return n2;
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.toxicArrowPoisonHud.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.toxicArrowPoisonHud.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Toxic Arrow Poison Hud Element", new Object[0]);
    }

    public static enum a {
        FULL(LC.cW("Full")),
        COMPACT(LC.cW("Compact"));

        private final String prettyName;

        private a(String string2) {
            this.prettyName = string2;
        }

        public String getPrettyName() {
            return LC.translate(this.prettyName, new Object[0]);
        }
    }
}

