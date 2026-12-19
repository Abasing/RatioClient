/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Xl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fs;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableInt;

public class are
extends ait {
    private final transient MutableInt bIW = new MutableInt(-1);
    private final transient auh aUF = new auh(this);
    private final transient Xl bSa = ab.mp("Warning! Mouse Lock Active");
    private final transient Xl bSb = ab.mp("Mouse Lock Warning Text");
    private transient boolean acx = false;
    private transient boolean bSc = false;

    public are() {
        super("SkyblockFarmingMouseLock", "", false, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.5f, 0.5f, 320.0f, 30.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.MOUSE_MOVE_POLL);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event.getEventType() == a.MOUSE_MOVE_POLL) {
            fs fs2 = (fs)event;
            if (this.aYo()) {
                if (!this.acx && Math.abs(fs2.li()) <= 1.0 && Math.abs(fs2.lj()) <= 1.0) {
                    this.acx = true;
                }
                if (this.acx) {
                    event.setCancelled(true);
                }
            } else {
                this.acx = false;
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl2 = ais2.mouseLock.isTrue();
        boolean bl3 = ais2.mouseLockScatha.isTrue();
        asw asw2 = asw.getCurrentLocation();
        boolean bl4 = db.minecraft.UP() != null && asw2 != null && ais2.isEnabled() && asw.isOnSkyblock();
        bl4 = bl4 && !this.bSc;
        boolean bl5 = bl4 = bl4 && (bl2 && asw2 == asw.THE_GARDEN || bl3 && asw2.isInCrystalHollows());
        if (!bl4) {
            this.acx = false;
        }
        return bl4;
    }

    @Override
    protected void eF(boolean bl2) {
        aCN aCN2;
        if ((db.getInstance().fD().isOpen() || this.aYo()) && (aCN2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().mouseLockWarningColor).isEnabled()) {
            this.aDY();
            this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.getGraphicModeSettings().jg());
            this.a(this.bIW, bl2 ? this.bSb : this.bSa, aCN2);
            this.aDZ();
        }
    }

    private boolean aYo() {
        asw asw2 = asw.getCurrentLocation();
        if (asw2 == null) {
            return false;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return false;
        }
        Vg vg2 = uP2.YD();
        if (vg2.isEmpty()) {
            return false;
        }
        Ve ve2 = vg2.kC();
        if (ve2 == null) {
            return false;
        }
        if (asw2 == asw.THE_GARDEN && (ve2.aai() || ve2.aaf())) {
            return true;
        }
        if (asw2.isInCrystalHollows()) {
            String string = asp.ad(vg2);
            if (string != null && string.contains("DRILL")) {
                return true;
            }
            return ve2.aah();
        }
        return false;
    }

    public void aYp() {
        this.bSc = !this.bSc;
    }

    @Override
    public Ys getParentMod() {
        return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public void setDisabled() {
        db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().mouseLock.setFalse();
    }

    @Override
    public String aDP() {
        return LC.b("Mouse Lock", new Object[0]);
    }
}

