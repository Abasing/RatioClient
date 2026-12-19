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
import net.badlion.a.Yc;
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

public class f
extends ait {
    private static final Vg bFZ = db.minecraft.UW().b(Vl.WATER_BUCKET);
    private transient long bGa = -1L;
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private transient Yc aVc;

    public f() {
        super("BirchParkRainmakerTimer", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_CENTER, 0.05f, 0.07f, 168.0f, 31.0f, 1920, 1080));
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
            String string;
            Yc yc2 = db.minecraft.kA();
            if (this.aVc != yc2) {
                this.bGa = -1L;
                this.aVc = yc2;
            }
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl2 = db.getInstance().fD().isOpen();
            if (!(asw.getCurrentLocation() == asw.BIRCH_PARK && this.bGa != -1L || bl2)) {
                return;
            }
            int n2 = (int)(this.bGa - System.currentTimeMillis()) / 1000;
            if (this.bGa != -1L && n2 > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                int n3 = n2 / 3600;
                int n4 = n2 / 60 % 60;
                int n5 = n2 % 60;
                if (n3 > 0) {
                    stringBuilder.append(n3).append(":");
                }
                if (n4 < 10 && n3 > 0) {
                    stringBuilder.append("0");
                }
                stringBuilder.append(n4).append(":");
                if (n5 < 10) {
                    stringBuilder.append("0");
                }
                stringBuilder.append(n5);
                string = stringBuilder.toString();
            } else {
                if (!bl2) {
                    return;
                }
                string = "1:23";
            }
            this.aDY();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.a(bFZ, 0, -1);
            aF.glPopMatrix();
            this.b(18, 0, ais2.fancyFont.isTrue(), new cq(this.stringRenderId, string, 1.0f, ais2.birchParkRainmakerTimerColor));
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showBirchParkRainmakerTimer.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showBirchParkRainmakerTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Show Birch Park Rainmaker Timer", new Object[0]);
    }

    public void ac(long l2) {
        this.bGa = l2;
    }

    public long aSZ() {
        return this.bGa;
    }
}

