/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.a.IH;
import net.badlion.a.MG;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.Ws;
import net.badlion.a.aNF;
import net.badlion.a.ayV;
import net.badlion.a.aza;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.iE;
import net.badlion.a.sg;
import net.badlion.a.wO;
import net.badlion.a.wZ;
import net.badlion.a.xG;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.yc;
import net.badlion.a.yf;
import net.badlion.a.yq;
import net.badlion.a.yr;
import net.badlion.a.zu;
import net.badlion.clientcommon.cef.b;

public class ys
extends wO {
    @Override
    protected Collection<zu<?>> xJ() {
        Ws ws2 = db.jd.abP().u(yQ.Aj());
        zu[] zuArray = new zu[11];
        zuArray[0] = new IH("side-settings-tab", gP.uL, "Replays").f(() -> {
            db.getInstance().fI().l(sg.class);
            db.getInstance().fI().o(yQ.Aj());
        });
        zuArray[1] = new IH("side-settings-tab", gP.uM, "Skin Changer").f(() -> {
            db.getInstance().fI().l(wZ.class);
            db.getInstance().fI().o(yQ.Aj());
        });
        zuArray[2] = new IH("side-settings-tab", gP.LANGUAGE, "Language").f(() -> {
            db.getInstance().fI().zW();
            db.minecraft.k(db.jd.abP().l(ws2));
        });
        zuArray[3] = new IH("side-settings-tab", gP.vO, "News").f(() -> db.getInstance().fI().l(yQ.Al()));
        zuArray[4] = new IH("side-settings-tab", gP.uK, "Patch Notes").f(() -> {
            if (!db.getInstance().fI().p(yr.class) && db.getInstance().fv().bpS() != null) {
                db.getInstance().fI().d(new yr(this));
            }
        });
        zuArray[5] = new IH("side-settings-tab", gP.yC, "Badlion Chat").f(() -> {
            yM yM2 = db.getInstance().fI().l(iE.class);
            if (yM2 != null) {
                yM2.g(yQ.Aj());
            }
            db.getInstance().fI().o(yQ.Aj());
        });
        zuArray[6] = new IH("side-settings-tab", gP.uO, "Themes").f(() -> {
            db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Themes").Qr());
            db.getInstance().fI().zW();
            new xG().yl();
            db.getInstance().fI().o(yQ.Aj());
        });
        zuArray[7] = new IH("side-settings-tab", gP.wf, "Voice").f(() -> {
            if (aza.bnA().bng()) {
                this.close(false);
            }
        });
        zuArray[8] = new IH("side-settings-tab", gP.vv, "Optimize FPS").f(() -> db.getInstance().fI().f(new yq(this)));
        zuArray[9] = new IH("side-settings-tab", gP.vt, "Servers").f(() -> {
            if (MG.dh("ShowPixelhostButton") || !b.gE()) {
                db.getInstance().fn().a(No.POCKETHOST_BROWSER, new JsonObject());
                db.minecraft.dI("https://badlion.pockethost.app/");
            } else {
                db.getInstance().fn().a(No.POCKETHOST_SERVERMOD, new JsonObject());
                db.getInstance().fI().c(new ayV(null, "https://badlion.pockethost.app/"), true);
            }
        });
        zuArray[10] = !aNF.isAvailable() ? null : new IH("side-settings-tab", gP.vw, "Join Hosted World").f(aNF.bHw()::bHr);
        List<zu<?>> list = Arrays.asList(zuArray);
        return list;
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        Class clazz = db.eX() ? yf.class : yc.class;
        yc yc2 = db.getInstance().fI().r(clazz);
        if (yc2 != null) {
            yc2.X(false);
        }
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Advanced Settings").Qr());
    }
}

