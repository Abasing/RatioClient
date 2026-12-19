/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.MT;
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
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.m;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C
extends ait {
    private static final WJ bHF = db.jd.n("skyblockaddons", "icons/irongolem.png");
    private static final WJ bHG = db.jd.n("skyblockaddons", "icons/endermangroup.png");
    private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1)};

    public C() {
        super("EndstoneProtectorDisplay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.0f, 171.0f, 32.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            boolean bl2 = db.getInstance().fD().isOpen();
            if (!(asw.getCurrentLocation() != null && asw.getCurrentLocation().isInEnd() && ais.bhu.aER() != null || bl2)) {
                return;
            }
            this.aDY();
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            m.a a2 = ais.bhu.aER();
            if (bl2 && a2 == null) {
                a2 = m.a.STAGE_3;
            }
            int n2 = Math.min(a2.ordinal(), 5);
            String string = String.format(Locale.ROOT, "Stage %s", n2);
            int n3 = 20 + this.cq(string) + 2;
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            db.jl.a(bHF);
            db.iY.b(0, 0, 0.0f, 16.0f, 16, 16, 16.0f, 16.0f);
            db.jl.a(bHG);
            db.iY.b(n3, 0, 0.0f, 16.0f, 16, 16, 16.0f, 16.0f);
            aF.glPopMatrix();
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            this.b(18, 0, ais2.fancyFont.isTrue(), new cq(this.bFY[0], string, 1.0f, ais2.endstoneProtectorDisplayColor));
            String string2 = String.valueOf(ais.bhu.aES());
            this.b(n3 + 16 + 2, 0, ais2.fancyFont.isTrue(), new cq(this.bFY[1], string2, 1.0f, ais2.endstoneProtectorDisplayColor));
            this.aDZ();
        }
        super.onEvent(event);
    }

    private int cq(String string) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.fancyFont.isTrue()) {
            float f2 = 2.0f * (float)this.getScaleY();
            return (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2);
        }
        return db.minecraft.UO().cq(string);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showEndstoneProtectorDisplay.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showEndstoneProtectorDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Endstone Protector Display", new Object[0]);
    }
}

