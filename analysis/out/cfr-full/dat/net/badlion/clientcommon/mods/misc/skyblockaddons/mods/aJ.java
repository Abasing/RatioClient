/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class aJ
extends ait {
    private static final WJ bFV = db.jd.n("skyblockaddons", "icons/enderman.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private final transient Set<UUID> bLZ = new HashSet<UUID>();

    public aJ() {
        super("ZealotCounter", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_RIGHT, 0.2938f, 0.1639f, 146.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!(!asw.getCurrentLocation().isInEnd() && ais2.zealotCounterEndOnly.isTrue() || asw.getCurrentLocation() != asw.DRAGONS_NEST && ais2.zealotCounterNestOnly.isTrue())) {
                boolean bl2;
                this.aDY();
                aF.glPushMatrix();
                aF.glScaled(2.0, 2.0, 1.0);
                PersistentValuesManager.a a2 = ais.bhq.aFe();
                UUID uUID = db.getInstance().getActiveModProfile().getModProfileInfo().anH();
                PersistentValuesManager.b b2 = a2.z(uUID);
                if (b2 == null) {
                    if (a2.kills > 0 || a2.totalKills > 0 || a2.summoningEyeCount > 0) {
                        b2 = new PersistentValuesManager.b(a2.kills, a2.totalKills, a2.summoningEyeCount);
                        a2.kills = 0;
                        a2.totalKills = 0;
                        a2.summoningEyeCount = 0;
                    } else {
                        b2 = new PersistentValuesManager.b();
                    }
                    a2.a(b2);
                }
                String string = (bl2 = db.getInstance().fD().isOpen()) ? "123" : String.valueOf(b2.kills);
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                db.iW.adZ();
                db.jl.a(bFV);
                db.iY.b(0, 0, 0.0f, 16.0f, 16, 16, 16.0f, 16.0f);
                aF.glPopMatrix();
                this.b(18, 0, ais2.fancyFont.isTrue(), new cq(this.stringRenderId, string, 1.0f, ais2.zealotCounterModColor));
                this.aDZ();
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.zealotCounter.isTrue() && asw.isOnSkyblock() && asw.getCurrentLocation() != null;
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.zealotCounter.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Zealot Counter", new Object[0]);
    }
}

