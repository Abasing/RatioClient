/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WJ;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.eY;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class j
extends ait {
    private static final Vg bGt = db.minecraft.UW().b(Vl.IRON_SWORD);
    private static final Vg bGu = db.minecraft.UW().b(Vl.NETHER_STAR);
    private static final WJ bFV = db.jd.n("skyblockaddons", "icons/warp.png");
    private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
    private transient long bGv = -1L;

    public j() {
        super("CombatTimerDisplay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_RIGHT, 0.7688f, 0.1083f, 162.0f, 62.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.ENTITY_HURT_EFFECT);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        UP uP2;
        UI uI2;
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fC) {
            boolean bl2 = db.getInstance().fD().isOpen();
            long l2 = this.bGv + 1000L;
            double d2 = (double)(l2 - System.currentTimeMillis()) / 1000.0;
            if (d2 <= 0.0) {
                if (bl2) {
                    d2 = 5.0;
                } else {
                    return;
                }
            }
            this.aDY();
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            int n2 = 15;
            int n3 = this.cq("IN COMBAT") + 16 + 2;
            String string = this.ad(d2) + "s";
            int n4 = this.cq(string);
            int n5 = 4;
            int n6 = 2;
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.a(bGt, 0, 0);
            this.a(bGu, n3 / 2 - n4 - n5 / 2 - 16 - 2, n2);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            db.jl.a(bFV);
            db.iY.b(n3 / 2 + n5 / 2, n2 + 2, 0.0f, 0.0f, 13, 13, 13.0f, 13.0f);
            aF.glPopMatrix();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.drawString("IN COMBAT", 18, 4, 0);
            this.drawString(string, n3 / 2 - n4 - n5 / 2, n2 + 4, 1);
            this.drawString(string, n3 / 2 + n5 / 2 + 13 + n6, n2 + 4, 2);
            this.aDZ();
        } else if (event instanceof eY && (uI2 = ((eY)event).kw()) == (uP2 = db.minecraft.UP())) {
            List<UI> list = db.minecraft.kA().e(uP2.lO() - 3.0, uP2.lP() - 2.0, uP2.lQ() - 3.0, uP2.lO() + 3.0, uP2.lP() + 2.0, uP2.lQ() + 3.0);
            boolean bl3 = false;
            for (UI uI3 : list) {
                if (!uI3.WC() && !uI3.Xl() && !uI3.Xo()) continue;
                bl3 = true;
                break;
            }
            if (bl3) {
                this.bGv = System.currentTimeMillis();
            }
        }
        super.onEvent(event);
    }

    private void drawString(String string, int n2, int n3, int n4) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.a(this.bFY[n4], (float)n2, (float)n3, string, ais2.fancyFont.isTrue(), true, ais2.combatTimerDisplayColor);
    }

    private int cq(String string) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.fancyFont.isTrue()) {
            float f2 = 2.0f * (float)this.getScaleY();
            return (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2);
        }
        return db.minecraft.UO().cq(string);
    }

    private String ad(double d2) {
        long l2 = (int)Math.round(d2 * 10.0);
        long l3 = l2 % 10L;
        if (l3 == 0L) {
            return l2 / 10L + ".0";
        }
        return l2 / 10L + "." + l3;
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showCombatTimerDisplay.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showCombatTimerDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Show Combat Timer Display", new Object[0]);
    }
}

