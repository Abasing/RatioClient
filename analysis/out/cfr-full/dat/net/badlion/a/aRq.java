/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.WJ;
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
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class arq
extends ait {
    private static final WJ bSU = db.jd.n("skyblockaddons", "icons/jerry.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public arq() {
        super("JerryBoxCooldownTimer", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_RIGHT, 0.5f, 0.6f, 180.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        ais ais2;
        if (event instanceof fC && (ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && ais2.jerrySpawnCooldown.isTrue() && asw.isOnSkyblock() && "Jerry".equals(ais.bhL.aNh())) {
            this.aDY();
            long l2 = ais.bhq.aFe().lastJerryBoxTime;
            long l3 = System.currentTimeMillis() - l2;
            StringBuilder stringBuilder = new StringBuilder();
            if (l3 > 360000L) {
                stringBuilder.append("Box available");
            } else {
                l3 /= 1000L;
                l3 = 360L - l3;
                long l4 = l3 / 60L % 60L;
                long l5 = l3 % 60L;
                stringBuilder.append("0");
                stringBuilder.append(l4).append(":");
                if (l5 < 10L) {
                    stringBuilder.append("0");
                }
                stringBuilder.append(l5);
            }
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            db.jl.a(bSU);
            db.iY.b(0, 0, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            aF.glPopMatrix();
            String string = stringBuilder.toString();
            this.b(18, 0, ais2.fancyFont.isTrue(), new cq(this.stringRenderId, string, 1.0f, aCN.afV));
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.jerrySpawnCooldown.isTrue() && asw.isOnSkyblock() && "Jerry".equals(ais.bhL.aNh());
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.jerrySpawnCooldown.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Jerry Mayor", new Object[0]);
    }
}

