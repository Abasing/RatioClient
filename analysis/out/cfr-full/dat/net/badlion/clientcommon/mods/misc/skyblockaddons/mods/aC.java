/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.text.DecimalFormat;
import java.util.LinkedList;
import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.anP;
import net.badlion.a.anQ;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableInt;

public class ac
extends ait {
    public static final aCN baT = new aCN();
    private static final DecimalFormat bJk = new DecimalFormat("#,###.##");
    private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public ac() {
        super("PowerOrbStatus", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.1f, 0.1f, 196.0f, 75.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        anQ.a a2 = ais.bhr.aQI();
        if (event instanceof fC && this.isEnabled()) {
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl2 = db.getInstance().fD().isOpen();
            anP anP2 = null;
            int n2 = 0;
            if (bl2) {
                anP2 = anQ.bCy.aQJ();
                n2 = anQ.bCy.getSeconds();
            } else if (a2 != null) {
                anP2 = a2.aQJ();
                n2 = a2.getSeconds();
            }
            if (anP2 == null) {
                return;
            }
            String string = String.format(Locale.ROOT, "\u00a7e%ss", n2);
            int n3 = 1;
            int n4 = 9;
            int n5 = n4 * 3;
            int n6 = n5 + n4;
            int n7 = ais.bhe.aEx();
            double d2 = (double)n7 * anP2.getHealthRegen();
            this.aDY();
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            int n8 = 0;
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            db.jl.a(anP2.getResourceLocation());
            db.iY.b(0, 0, 0.0f, 0.0f, n5, n5, n5, n5);
            aF.glPopMatrix();
            if (ais2.powerOrbDetailedMode.isTrue()) {
                int n9;
                LinkedList<String> linkedList = new LinkedList<String>();
                if (d2 > 0.0) {
                    linkedList.add(String.format(Locale.ROOT, "\u00a7c+%s \u2764/s", ac.af(d2)));
                }
                if (anP2.getManaRegen() > 0.0) {
                    n9 = ais.bhe.aEv();
                    double d3 = (double)n9 / 50.0;
                    d3 += d3 * anP2.getManaRegen();
                    linkedList.add(String.format(Locale.ROOT, "\u00a7b+%s \u270e/s", ac.af(d3)));
                }
                linkedList.addAll(anP2.getDisplayLines());
                n9 = (n4 + n3) * linkedList.size();
                if (!anP2.isFlare()) {
                    this.drawString(string, Math.round((float)n5 / 2.0f - (float)this.cq(string) / 2.0f), n5, n8);
                }
                int n10 = Math.round((float)n6 / 2.0f - (float)n9 / 2.0f);
                for (int i2 = 0; i2 < linkedList.size(); ++i2) {
                    this.drawString((String)linkedList.get(i2), n5 + 3, n10 + i2 * (n4 + n3), ++n8);
                }
            } else if (!anP2.isFlare()) {
                this.drawString(string, n5, Math.round((float)n5 / 2.0f - (float)n4 / 2.0f), n8);
            }
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showPowerOrbStatus.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showPowerOrbStatus.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Show Power Orb Status", new Object[0]);
    }

    public static String af(double d2) {
        return bJk.format(d2);
    }

    private void drawString(String string, int n2, int n3, int n4) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.a(this.bFY[n4], (float)n2, (float)n3, string, ais2.fancyFont.isTrue(), baT);
    }

    private int cq(String string) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.fancyFont.isTrue()) {
            return db.badlionFontRenderer.a(string, 12.0f, h.a.TEXT);
        }
        return db.minecraft.UO().cq(string);
    }
}

