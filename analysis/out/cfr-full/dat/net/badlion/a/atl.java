/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.WC;
import net.badlion.a.Xv;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.ej;
import net.badlion.a.fT;
import net.badlion.a.fp;
import net.badlion.a.fr;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class atl
extends Ys {
    private static final int bYR = 171;
    private static long bYS;
    private transient boolean bYT = false;
    private transient Xv.a alF = null;

    public atl() {
        super("afk", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.MOUSE_EVENT);
        this.registerEvent(a.KEY_PRESS);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        dE dE2 = db.getInstance().fu();
        if (dE2.ic().isFalse() || !db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            bYS = System.currentTimeMillis();
            return;
        }
        double d2 = dE2.ie().doubleValue() * 60.0 * 1000.0;
        if (event instanceof fT && this.gameInstance.kA() != null && (double)(System.currentTimeMillis() - bYS) >= d2 && !this.bYT) {
            this.bYT = true;
            UP uP2 = db.minecraft.UP();
            if (uP2 == null) {
                return;
            }
            object = atl.bci();
            if (object == null) {
                return;
            }
            uP2.a((Emote)object, null);
            ej.d(171, false);
        }
        boolean bl2 = db.jG.k(this.alF);
        if (event instanceof fr || event instanceof fp || bl2 || db.minecraft.getGameSettings().agR().ahW() || db.minecraft.getGameSettings().agH().ahW()) {
            if (event instanceof fp) {
                object = (fp)event;
                Xv.a a2 = db.jG.dL(((fp)object).kO());
                if (((fp)object).isPressed() && this.alF == null) {
                    this.alF = a2;
                } else if (!((fp)object).isPressed() && this.alF != null && this.alF == a2 || !bl2) {
                    this.alF = null;
                }
            }
            bYS = System.currentTimeMillis();
            if (this.bYT && this.bck()) {
                this.bYT = false;
                object = db.minecraft.UP();
                if (object == null) {
                    return;
                }
                object.YZ();
            }
        }
    }

    private static Emote bci() {
        return db.getInstance().fk().Z(171);
    }

    public boolean bcj() {
        return this.bYT;
    }

    private boolean bck() {
        WC wC2 = db.minecraft.getGameSettings();
        return wC2.agG().ahW() || wC2.agI().ahW() || wC2.agH().ahW() || wC2.agJ().ahW() || wC2.agK().ahW() || wC2.agL().ahW() || wC2.agM().ahW() || wC2.agR().ahW() || wC2.agP().ahW();
    }
}

