/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import net.badlion.a.UI;
import net.badlion.a.WY;
import net.badlion.a.Xk;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;

public class ars
extends Ys {
    private static Xk bSV;
    private transient int adj = 0;
    private transient Map<Integer, a> bSW = new HashMap<Integer, a>();
    private transient Queue<Long> bSX = new LinkedList<Long>();

    public ars() {
        super("Dropship Alert", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fT) {
            ++this.adj;
            if (this.adj >= 200) {
                this.adj = 0;
                this.aZi();
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, a> entry : this.bSW.entrySet()) {
                if (!entry.getValue().a(this)) continue;
                arrayList.add(entry.getKey());
            }
            for (Map.Entry<Integer, a> entry : arrayList) {
                this.bSW.remove(entry);
            }
            Long l2 = this.bSX.peek();
            if (l2 != null) {
                if (System.currentTimeMillis() > l2) {
                    this.bSX.remove();
                } else {
                    long l3 = (l2 - System.currentTimeMillis()) / 1000L;
                    ais.bha.a(u.b.DROPSHIP_ALERT, System.currentTimeMillis());
                    ais.bha.gV(WY.GOLD.toString() + l3 + "s");
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showKuudraDropshipAlert.isTrue() && asw.isOnSkyblock() && asw.getCurrentLocation() != null && asw.getCurrentLocation() == asw.KUUDRAS_HOLLOW;
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showKuudraDropshipAlert.setValue(false);
        super.setDisabled();
    }

    private void aZi() {
        if (db.minecraft.kA() == null) {
            return;
        }
        List<UI> list = db.minecraft.kA().getEntities();
        for (UI uI2 : list) {
            if (!uI2.Xq() || this.bSW.get(uI2.Wy()) != null) continue;
            this.bSW.put(uI2.Wy(), new a(uI2.Wy()));
        }
    }

    public void aZj() {
        this.bSX.add(System.currentTimeMillis() + 6000L);
    }

    private static Xk aZk() {
        if (bSV == null) {
            bSV = db.minecraft.Vr().T(-102, 100, -106);
        }
        return bSV;
    }

    private class a {
        private int boA;
        private b bSY;

        a(int n2) {
            this.boA = n2;
            this.bSY = b.WAITING_FOR_ALERT;
        }

        public boolean a(ars ars2) {
            UI uI2 = this.kw();
            if (uI2 == null || uI2.isDead()) {
                return true;
            }
            if (this.bSY == b.WAITING_FOR_ALERT && uI2.a(ars.aZk()) < 900.0) {
                this.bSY = b.ALERTED;
                ars2.aZj();
            }
            return false;
        }

        private UI kw() {
            if (db.minecraft.kA() == null) {
                return null;
            }
            return db.minecraft.kA().ea(this.boA);
        }
    }

    private static enum b {
        WAITING_FOR_ALERT,
        ALERTED;

    }
}

