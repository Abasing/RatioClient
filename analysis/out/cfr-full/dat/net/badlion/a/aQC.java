/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.a.Wk;
import net.badlion.a.Wr;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.akb;
import net.badlion.a.amK;
import net.badlion.a.amM;
import net.badlion.a.aqD;
import net.badlion.a.aqG;
import net.badlion.a.aqb;
import net.badlion.a.aqe;
import net.badlion.a.aqf;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fb;

public class aqc
extends aiP {
    public static final aqG bNj = new aqG();
    public static final aqD bNk = new aqD();
    private final List<aqb> bNl = new ArrayList<aqb>();
    private aqb bNm = null;
    private amM bNn = null;
    private amK bNo = null;
    @aiG
    private final ajZ.a bNp = new ajZ.a().aHU().a(akb.bqC).b(Pattern.compile("(\\w+) opened a (?:WITHER|BLOOD) door!")).a((aka2, matcher) -> bNk.js(matcher.group(1)));

    public aqc() {
        this.bNl.add(bNj);
        this.bNl.add(new aqe());
        this.bNl.add(bNk);
        this.bNl.add(new aqf());
    }

    private void aVT() {
        Wr wr2 = db.minecraft.US();
        if (this.bNm != null) {
            if (wr2 == null) {
                this.bNm.uY();
                this.bNm = null;
            } else {
                boolean bl2 = this.bNm.p(wr2);
                if (!bl2) {
                    this.bNm.uY();
                    this.bNm = null;
                }
            }
        } else {
            if (wr2 == null) {
                return;
            }
            for (aqb aqb2 : this.bNl) {
                if (!aqb2.p(wr2)) continue;
                this.bNm = aqb2;
                this.bNm.aVO();
                db.minecraft.VQ();
                return;
            }
        }
    }

    public boolean aVU() {
        return this.bNm != null && db.minecraft.US() != null;
    }

    public boolean C(Class<?> clazz) {
        if (!this.aVU()) {
            return true;
        }
        return this.bNm.C(clazz);
    }

    public boolean aVP() {
        if (!this.aVU()) {
            return true;
        }
        return this.bNm.aVP();
    }

    public aqb aVV() {
        return this.bNm;
    }

    @aiG
    private void e(fT fT2) {
        this.aVW();
        this.aVT();
        for (aqb aqb2 : this.bNl) {
            aqb2.aVN();
        }
        if (!this.aVU()) {
            return;
        }
        this.aVV().KO();
    }

    @aiG
    private void b(fb fb2) {
        if (this.bNo != null) {
            this.bNo.close();
            this.bNo = null;
        }
    }

    private void aVW() {
        boolean bl2;
        if (this.bNn == null) {
            return;
        }
        Wr wr2 = db.minecraft.US();
        boolean bl3 = bl2 = ais.bia.C(amM.class) && wr2 != null && wr2.afJ() == Wk.EDIT_SIGN;
        if (!bl2) {
            this.bNn.close();
            this.bNn = null;
        }
    }

    public amM aVX() {
        if (this.bNn == null) {
            this.bNn = new amM();
            db.getInstance().fI().d(this.bNn);
        }
        return this.bNn;
    }

    public amK aVY() {
        if (this.bNo == null) {
            this.bNo = new amK();
            db.getInstance().fI().d(this.bNo);
        }
        return this.bNo;
    }
}

