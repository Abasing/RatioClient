/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.concurrent.TimeUnit;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class af
extends ait {
    private static final Vg bJq = asA.b("\u00a7f\u00a7f\u00a77[Lvl 100] \u00a76Rock", null, "1ed7c993-8190-3055-a48c-f70f71b17284", "cb2b5d48e57577563aca31735519cb622219bc058b1f34648b67b8e71bc0fa");
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private final transient Cache<Xk, Boolean> bJr = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.SECONDS).build();

    public af() {
        super("RockPetDisplay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_CENTER, 0.5f, 0.0f, 102.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.BLOCK_CHANGE);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        if (!this.isEnabled()) {
            return;
        }
        PersistentValuesManager persistentValuesManager = ais.bhq;
        PersistentValuesManager.a a2 = persistentValuesManager.aFe();
        if (event instanceof eL && this.bJr.getIfPresent(object2 = ((eL)(object = (eL)event)).kx()) != null && (((eL)object).kz().alW().akK() || ((eL)object).kz().alW().alN())) {
            ++a2.oresMined;
            this.bJr.invalidate(object2);
        }
        if (event instanceof fC) {
            this.aDY();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.a(bJq, 0, -1);
            aF.glPopMatrix();
            object = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            object2 = String.valueOf(a2.oresMined);
            this.b(18, 0, ((ais)object).fancyFont.isTrue(), new cq(this.stringRenderId, (String)object2, 1.0f));
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showRockPetCounter.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showRockPetCounter.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Rock Pet Counter", new Object[0]);
    }

    public void d(XX xX2, Xk xk2) {
        if (!this.isEnabled() || !this.i(xX2)) {
            return;
        }
        this.bJr.put((Object)xk2, (Object)true);
    }

    public boolean i(XX xX2) {
        return xX2.alW().akm() || xX2.aml() || xX2.amm() || xX2.alW().alM();
    }
}

