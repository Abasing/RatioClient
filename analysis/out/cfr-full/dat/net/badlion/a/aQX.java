/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.Nc;
import net.badlion.a.Nd;
import net.badlion.a.aqw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cb;

public class aqx {
    private final Nd bOE;
    private final aqw bOF;
    public String bOG;
    public int w;
    public int h;
    private double bOH = 0.0;
    private int bOI = 0;
    private int bOJ = 0;
    public boolean bOK = true;

    public aqx(String string, int n2, int n3, aqw aqw2) {
        this.bOG = string;
        this.w = n2;
        this.h = n3;
        this.bOF = aqw2;
        this.bOE = db.jm.a((int)((double)n2 * this.getScaleX()), (int)((double)n3 * this.getScaleY()), (Function<Nd, Nd>)((Function)nd2 -> {
            db.jm.a((Nd)nd2, Nc.b.TEXTURE, Nc.c.COLOR, new Nc.a(), 0);
            db.jm.a((Nd)nd2, Nc.b.TEXTURE, Nc.c.DEPTH_16, new Nc.a(), 0);
            return nd2;
        }));
    }

    public void F(int n2, int n3, int n4, int n5) {
        this.bOI = n2;
        this.bOJ = n3;
        if (this.w != n4 || this.h != n5 || this.getScaleX() != this.bOH) {
            this.bOH = this.getScaleX();
            this.bOK = true;
        }
        this.w = n4;
        this.h = n5;
        this.bOE.as((int)((double)n4 * this.getScaleX()), (int)((double)n5 * this.getScaleY()));
    }

    public void aWD() {
        db.iW.aes();
        db.jm.b(this.bOE);
        aF.cGg = true;
        double d2 = (double)db.minecraft.UH() / this.getScaleX() / (double)this.w;
        double d3 = (double)db.minecraft.UI() / this.getScaleY() / (double)this.h;
        if (db.getInstance().fr().is1_17AndUp()) {
            db.iW.r(1.0f, -1.0f, 1.0f);
            db.iW.z(-this.bOI, (double)(-this.h) * d3 - (double)this.bOJ, 0.0);
        } else {
            db.iW.y(d2, -d3, 1.0);
            db.iW.s(-this.bOI, -this.h - this.bOJ, 0.0f);
        }
        db.iW.de(1028);
    }

    public void aWE() {
        db.iW.de(1029);
        aF.cGg = false;
        db.jm.dl(true);
        db.iW.aet();
    }

    public void render() {
        db.iW.cw(this.bOE.cd(0).getId());
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aW(1, 0);
        db.iY.c(this.bOI, this.bOJ, 0.0f, 0.0f, this.w, this.h, this.w, this.h);
    }

    public void delete() {
        db.jm.c(this.bOE);
        this.bOE.Qd();
    }

    private double getScaleX() {
        return (double)cb.bCS() * this.bOF.aWC().bOa;
    }

    private double getScaleY() {
        return (double)cb.bCS() * this.bOF.aWC().bOb;
    }
}

