/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgh
 *  bgq
 *  bgr
 *  bgr$b
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cq
extends bgl {
    private static final Logger f = LogManager.getLogger();
    private final bgl hh;
    private final int packPos;
    private cq hi;

    public cq(bgl bgl2, int n2) {
        super((jy)null, null, false, bgl2.c(), null);
        this.hh = bgl2;
        this.packPos = n2;
    }

    public void a(cq cq2) {
        this.hi = cq2;
    }

    public int eq() {
        return this.packPos;
    }

    @Override
    public List<bgh> a() {
        return this.hi != null ? this.hi.a() : this.hh.g;
    }

    @Override
    public boolean b() {
        return this.hi != null ? this.hi.b() : this.hh.i;
    }

    @Override
    public String a(String string, bgl.a a2) {
        if (this.d(string)) {
            if (this == a2.b) {
                f.warn("Unable to resolve texture due to upward reference: " + string + " in " + this.hh.b);
                return "missingno";
            }
            String string2 = this.hh.c.get(string.substring(1));
            if (string2 == null && this.hi != null) {
                string2 = this.hi.a(string, a2);
            }
            a2.b = this;
            if (string2 != null && this.d(string2)) {
                string2 = a2.a.a(string2, a2);
            }
            return string2 != null && !this.d(string2) ? string2 : "missingno";
        }
        return string;
    }

    private boolean d(String string) {
        return string.charAt(0) == '#';
    }

    @Override
    public jy e() {
        return this.hh.e();
    }

    @Override
    public bgl f() {
        return this.hi != null ? this.hi.f() : this.hh;
    }

    @Override
    public bgr g() {
        return new bgr(this.a(bgr.b.b), this.a(bgr.b.c), this.a(bgr.b.d), this.a(bgr.b.e), this.a(bgr.b.f), this.a(bgr.b.g));
    }

    private bgq a(bgr.b b2) {
        bgr bgr2 = this.hh.j;
        if (this.hi != null && !bgr2.c(b2)) {
            return this.hi.a(b2);
        }
        return bgr2.b(b2);
    }
}

