/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.MG;
import net.badlion.a.Vr;
import net.badlion.a.aBZ;
import net.badlion.a.db;
import net.badlion.a.iE;
import net.badlion.a.im;
import net.badlion.a.jn;
import net.badlion.a.kW;
import net.badlion.a.kw;
import net.badlion.a.ky;
import net.badlion.a.lV;
import net.badlion.a.nc;
import net.badlion.a.pJ;
import net.badlion.a.pL;
import net.badlion.a.wZ;
import net.badlion.a.wx;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.yc;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Vo
implements Vr {
    private static final Logger LOGGER = LogManager.getLogger(Vo.class);

    @Override
    public void abv() {
        this.t(kw.class);
    }

    @Override
    public void abw() {
        this.t(pJ.class);
    }

    @Override
    public void abx() {
        this.t(wx.rb());
    }

    @Override
    public void aby() {
        jn.a a2 = jn.a.YOUR_COSMETICS;
        if (MG.dh("cosmetics_landing_page_store")) {
            a2 = jn.a.STORE;
        }
        yM yM2 = yQ.a(yQ.Am(), a2);
        db.minecraft.k(db.jd.abP().acM());
        db.getInstance().fI().d(yM2, true);
        db.getInstance().eY().hh(false);
        yc.a(a2);
    }

    @Override
    public void abz() {
        db.minecraft.k(db.jd.abP().acM());
        yM yM2 = db.getInstance().fI().l(lV.rb());
        yM2.g(yQ.Am());
    }

    @Override
    public void abA() {
        this.t(nc.rb());
    }

    @Override
    public void abB() {
        this.t(im.class);
    }

    @Override
    public void abC() {
        this.t(pL.class);
    }

    @Override
    public void abD() {
        db.jF.b(aBZ.BLC_DM);
        this.t(iE.class);
    }

    @Override
    public void abE() {
        this.t(kW.class);
    }

    @Override
    public void abF() {
        this.t(wZ.class);
    }

    @Override
    public void abG() {
        this.t(ky.class);
    }

    @Override
    public void abH() {
        this.cT();
    }

    private void t(Class<? extends yM> clazz) {
        db.minecraft.k(db.jd.abP().acM());
        yM yM2 = db.getInstance().fI().l(clazz);
        if (yM2 != null) {
            yM2.g(yQ.Am());
        } else {
            LOGGER.error("Attempted to open new menu from escape menu which is null. Class used: {}", clazz);
        }
    }
}

