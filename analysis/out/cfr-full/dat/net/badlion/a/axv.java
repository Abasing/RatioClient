/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.axr;
import net.badlion.a.axu;
import net.badlion.a.axw;
import net.badlion.a.db;

public class axv {
    private axr music;
    private long cms;
    private long cmt;
    private long cmu;
    private boolean cmv;
    private boolean cmw;

    public axv(axr axr2) {
        this.music = axr2;
    }

    public void update() {
        this.blw();
        this.blx();
        this.bly();
    }

    private void blw() {
        if (!this.cmw) {
            this.cmw = true;
            db.jp.l(new axw(this));
        }
    }

    private void blx() {
        if (this.cmu + 500L < System.currentTimeMillis()) {
            axu axu2 = this.music.blq();
            if (axu2.name == null) {
                return;
            }
            if (!axu2.cmr) {
                this.cmu = System.currentTimeMillis();
                return;
            }
            long l2 = System.currentTimeMillis() - this.cmu;
            axu2.cmq = axu2.cmq + (double)l2 > axu2.cmp ? axu2.cmp : (axu2.cmq += (double)l2);
            this.cmu = System.currentTimeMillis();
        }
    }

    private void bly() {
        if (this.cmv || this.cms + 60000L < System.currentTimeMillis()) {
            this.cmv = false;
            this.cms = System.currentTimeMillis();
            this.music.blr().blA();
        }
    }

    static /* synthetic */ boolean a(axv axv2, boolean bl2) {
        axv2.cmw = bl2;
        return axv2.cmw;
    }

    static /* synthetic */ long a(axv axv2) {
        return axv2.cmt;
    }

    static /* synthetic */ axr b(axv axv2) {
        return axv2.music;
    }

    static /* synthetic */ long a(axv axv2, long l2) {
        axv2.cmt = l2;
        return axv2.cmt;
    }

    static /* synthetic */ long b(axv axv2, long l2) {
        axv2.cmu = l2;
        return axv2.cmu;
    }
}

