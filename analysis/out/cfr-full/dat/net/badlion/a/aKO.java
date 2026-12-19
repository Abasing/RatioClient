/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UI;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.ake;
import net.badlion.a.akn;
import net.badlion.a.akp;
import net.badlion.a.akq;
import net.badlion.a.akr;
import net.badlion.a.akt;
import net.badlion.a.aku;
import net.badlion.a.akv;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.eV;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fo;
import net.badlion.a.ft;

public class ako
extends aiP {
    private static final Pattern bri = Pattern.compile(" {5,50}Test of (?<test>\\w+) OBJECTIVES");
    private final List<akn> brj = new ArrayList<akn>();
    private akp brk = null;
    @aiG
    private ajZ.a brl = new ajZ.a().b(bri).a((aka aka2, Matcher matcher) -> {
        if (this.brk != null) {
            for (akn akn2 : this.brj) {
                if (!akn2.a(this.brk)) continue;
                akn2.aIp();
            }
        }
        this.brk = akp.valueOf(matcher.group("test").toUpperCase(Locale.ROOT));
        for (akn akn2 : this.brj) {
            if (!akn2.a(this.brk)) continue;
            if (!akn2.isEnabled()) {
                this.brk = null;
                return;
            }
            akn2.aIo();
        }
    });
    @aiG
    private ajZ.a brm = new ajZ.a().aHZ().a(ake.EQUALS, "CHALLENGE COMPLETED").a((aka aka2, Matcher matcher) -> this.aIq());
    @aiG
    private ajZ.a brn = new ajZ.a().aHZ().a(ake.EQUALS, "CHALLENGE FAILED").a((aka aka2, Matcher matcher) -> this.aIq());

    public ako() {
        this.brj.add(new akr());
        this.brj.add(new akt());
        this.brj.add(new akv());
        this.brj.add(new akq());
        this.brj.add(new aku());
    }

    @aiG
    private void a(fo fo2) {
        if (!fo2.kw().lb()) {
            return;
        }
        this.aIq();
    }

    @aiG
    private void e(fT fT2) {
        if (this.brk == null) {
            return;
        }
        if (db.minecraft.kA() == null) {
            return;
        }
        for (akn akn2 : this.brj) {
            if (!akn2.a(this.brk)) continue;
            akn2.KO();
        }
    }

    @aiG
    private void b(ft ft2) {
        if (this.brk == null) {
            return;
        }
        for (akn akn2 : this.brj) {
            if (!akn2.a(this.brk)) continue;
            akn2.a(ft2);
        }
    }

    @aiG
    private void b(eV eV2) {
        if (this.brk == null) {
            return;
        }
        for (akn akn2 : this.brj) {
            if (!akn2.a(this.brk)) continue;
            akn2.b(eV2);
        }
    }

    @aiG
    private void a(eL eL2) {
        if (this.brk == null) {
            return;
        }
        for (akn akn2 : this.brj) {
            if (!akn2.a(this.brk)) continue;
            akn2.a(eL2);
        }
    }

    @aiG
    public void c(fY fY2) {
        if (this.brk == null) {
            return;
        }
        float f2 = db.minecraft.UR().ake();
        for (akn akn2 : this.brj) {
            if (!akn2.a(this.brk)) continue;
            akn2.cM(f2);
        }
    }

    private void aIq() {
        if (this.brk != null) {
            for (akn akn2 : this.brj) {
                if (!akn2.a(this.brk)) continue;
                akn2.aIp();
            }
        }
        this.brk = null;
    }

    public boolean x(UI uI2) {
        if (this.brk == null) {
            return false;
        }
        for (akn akn2 : this.brj) {
            if (!akn2.a(this.brk) || !akn2.x(uI2)) continue;
            return true;
        }
        return false;
    }
}

