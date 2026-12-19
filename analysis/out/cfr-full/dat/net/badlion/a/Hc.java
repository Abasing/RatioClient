/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.Collection;
import net.badlion.a.AC;
import net.badlion.a.AM;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Kc;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.Yl;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aNy;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qK;
import net.badlion.a.qW;
import net.badlion.a.qk;
import net.badlion.a.rq;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class Hc<T extends Hc<?>>
extends AM<T> {
    protected final YB Mi;
    private final Ae<?> Mj;
    private boolean insider = false;

    public Hc(YB yB2) {
        this(yB2, "profile-menu-profile");
    }

    public Hc(YB yB2, String string) {
        this.Mi = yB2;
        zu[] zuArray = new zu[3];
        zuArray[0] = this.Fn();
        this.Mj = (Ae)new Ae(yB2.kr()).bT("profile-menu-profile-icon");
        zuArray[1] = this.Mj;
        zuArray[2] = ((zt)new zt().bT("profile-menu-profile-line")).l(this.Fs());
        ((Hc)((Hc)((Hc)this.bT(string)).j(() -> db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo().getName().equals(this.Mi.getName()))).f(() -> {
            if (db.getInstance().fu().hN().equals(this.Mi.getName())) {
                db.getInstance().fJ().a(new aHI().a(aHH.a.INFO).lM(LC.b("Mod Profile", new Object[0])).lN(LC.b("This profile is already active", new Object[0])).byS());
                return;
            }
            boolean bl2 = db.getInstance().getWrapper().getModProfileManager().j(this.Mi);
            if (bl2) {
                this.Hv.close();
                yM yM2 = db.getInstance().fI().k(qW.rb());
                yM2.b(this.Hv.zH());
            } else {
                db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Mod Profile", new Object[0])).lN(LC.b("Failed to load or activate this profile", new Object[0])).byS());
            }
            db.getInstance().fI().bb(false);
        })).d(zuArray);
        this.c(Kc.MOUSE_CLICK);
    }

    protected Ah<?> Fn() {
        return (Ah)new Ah(this.Mi.getName()).bT("profile-menu-profile-text");
    }

    protected Collection<zu<?>> Fs() {
        return Lists.newArrayList((Object[])new zu[]{((zu)((AC)new AC("profile-menu-profile", gP.wJ).f(() -> {
            yM yM2 = db.getInstance().fI().d(new rq(this, this.Mi), true);
            yM2.b(this.Hv);
        })).b(Ae.a.BOTH)).d(new zu[]{new II(LC.b("Edit", new Object[0]), new String[0]).a(IJ.a.UP)}), ((zu)((AC)new AC("profile-menu-profile", gP.wF).f(() -> {
            db.getInstance().getWrapper().getModProfileManager().b(this.Mi, (Yl)null);
            yM yM2 = db.getInstance().fI().j(qW.rb());
            yM2.b(this.Hv.zH());
        })).b(Ae.a.BOTH)).d(new zu[]{new II(LC.b("Clone", new Object[0]), new String[0]).a(IJ.a.UP)}), ((zu)((AC)new AC("profile-menu-profile", gP.vk).f(() -> {
            qk qk2 = new qk(LC.b("Delete Mod Profile", new Object[0]), LC.b("Are you sure you want to delete {0}", this.Mi.getName()), LC.b("Delete", new Object[0]), LC.b("Cancel", new Object[0]), qk.a.DELETE, bl2 -> {
                if (bl2.booleanValue()) {
                    db.getInstance().getWrapper().getModProfileManager().l(this.Mi);
                    yM yM2 = db.getInstance().fI().j(qW.rb());
                    yM2.b(this.Hv.zH());
                }
            });
            db.getInstance().fI().a((yM)qk2, true);
        })).b(Ae.a.BOTH)).d(new zu[]{new II(LC.b("Delete", new Object[0]), new String[0]).a(IJ.a.UP)}), ((AC)((Ay)new AC("profile-menu-profile", gP.wG).b(Ae.a.BOTH)).f(() -> {
            if (!this.insider) {
                if (db.getInstance().fe().a(aNy.INSIDER)) {
                    this.insider = true;
                }
                if (!this.insider) {
                    yM yM2 = db.getInstance().fI().f(new qK());
                    if (yM2 != null) {
                        yM2.focus();
                    }
                    return;
                }
            }
            db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profile Upload", new Object[0])).lN(LC.b("Uploading mod profile...", new Object[0])).a(aHH.a.INFO).byS());
            db.getInstance().fU().p(this.Mi);
        })).d(new zu[]{new II(LC.b("Share", new Object[0]), new String[0]).a(IJ.a.UP)})});
    }

    public Ae<?> Ft() {
        return this.Mj;
    }
}

