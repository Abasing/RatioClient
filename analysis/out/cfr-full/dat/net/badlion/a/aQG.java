/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import net.badlion.a.Vg;
import net.badlion.a.Vk;
import net.badlion.a.Wr;
import net.badlion.a.aqh;
import net.badlion.a.aqi;
import net.badlion.a.aqj;
import net.badlion.a.aqm;
import net.badlion.a.aqn;
import net.badlion.a.aqo;
import net.badlion.a.aqp;
import net.badlion.a.aqq;
import net.badlion.a.aqr;
import net.badlion.a.aqs;
import net.badlion.a.aqt;
import net.badlion.a.aqu;
import net.badlion.a.aqv;
import net.badlion.a.aqw;
import net.badlion.a.aqz;
import net.badlion.a.db;

public class aqg {
    private final Deque<aqi> bNC = new ArrayDeque<aqi>();
    private final aqw bND = new aqw(this);
    private final aqz bNE = new aqz(this);
    private final aqv bNF = new aqv(this);
    private final aqt bNG = new aqt(this);
    private final aqu bNH = new aqu(this);
    private final aqr bNI = new aqr(this);
    private final aqq bNJ = new aqq(this);
    private final aqs bNK = new aqs(this);
    private final aqp bNL = new aqp(this);
    private final aqn bNM = new aqn(this);
    private final aqm bNN = new aqm(this);
    private final List<aqh> bNO = new ArrayList<aqh>();
    private aqj bNP = aqj.DEFAULT_LIGHT;
    private Wr bNQ = null;
    private String bNR = "";

    public aqg() {
        this.bNO.add(this.bND);
        this.bNO.add(this.bNE);
        this.bNO.add(this.bNF);
        this.bNO.add(this.bNG);
        this.bNO.add(this.bNH);
        this.bNO.add(this.bNI);
        this.bNO.add(this.bNJ);
        this.bNO.add(this.bNK);
        this.bNO.add(this.bNL);
        this.bNO.add(this.bNM);
        this.bNO.add(this.bNN);
    }

    public void a(String string, Wr wr2, int n2, int n3) {
        if (this.bNQ != null) {
            throw new IllegalStateException("Called start twice before calling end!");
        }
        this.bNQ = wr2;
        this.bNR = string;
        this.bNM.bx(n2, n3);
        this.bNC.clear();
        this.bNC.add(new aqi());
        db.iW.aej();
        for (aqh aqh2 : this.bNO) {
            aqh2.start();
        }
    }

    public void end(String string) {
        if (this.bNQ == null) {
            throw new IllegalStateException("Called end without calling start!");
        }
        for (aqh aqh2 : this.bNO) {
            aqh2.end();
        }
        this.bNQ = null;
        this.bNR = "";
        this.bNC.clear();
        db.iW.aei();
    }

    aqi aWd() {
        return this.bNC.peek();
    }

    public void pushState() {
        this.bNC.push(this.aWd().aWv());
    }

    public void aWe() {
        this.bNC.pop();
        this.bNE.update();
    }

    public void ji(String string) {
        this.bNH.ji(string);
    }

    public void jj(String string) {
        this.bND.jp(string);
    }

    public void R(String string, String string2) {
        this.bND.R(string, string2);
    }

    public boolean S(String string, String string2) {
        return this.bNH.S(string, string2);
    }

    public void T(String string, String string2) {
        this.bNH.T(string, string2);
    }

    public void fV(boolean bl2) {
        this.aWd().bNT = bl2;
    }

    public void fW(boolean bl2) {
        this.aWd().bNY = bl2;
    }

    public void fX(boolean bl2) {
        this.aWd().bNZ = bl2;
    }

    public void jk(String string) {
        if (string == null) {
            this.aWd().bNX = null;
            return;
        }
        this.aWd().bNX = string.toLowerCase(Locale.ROOT);
    }

    public void fY(boolean bl2) {
        this.aWd().bNU = bl2;
    }

    public void fZ(boolean bl2) {
        this.aWd().bNV = bl2;
    }

    public void w(int n2, int n3, int n4, int n5) {
        this.bNE.w(n2, n3, n4, n5);
    }

    public void x(int n2, int n3, int n4, int n5) {
        this.bNE.x(n2, n3, n4, n5);
    }

    public void y(double d2, double d3, double d4) {
        this.aWd().bOa *= d2;
        this.aWd().bOb *= d3;
        this.aWd().bOc *= d4;
    }

    public int d(Vg vg2, int n2, int n3) {
        return this.bNI.a(vg2, n2, n3, false);
    }

    public int a(Vg vg2, int n2, int n3, boolean bl2) {
        return this.bNI.a(vg2, n2, n3, bl2);
    }

    public void a(String string, int n2, int n3, boolean bl2, float f2) {
        this.bNG.a(string, n2, n3, bl2, f2);
    }

    public void a(String string, int n2, int n3, boolean bl2) {
        this.bNG.a(string, n2, n3, bl2, 1.0f);
    }

    public void b(String string, int n2, int n3, boolean bl2, float f2) {
        this.bNG.b(string, n2, n3, bl2, f2);
    }

    public void b(String string, int n2, int n3, boolean bl2) {
        this.bNG.b(string, n2, n3, bl2, 1.0f);
    }

    public int cq(String string) {
        return this.bNG.cq(string);
    }

    public void c(String string, int n2, int n3, int n4) {
        this.bNM.c(string, n2, n3, n4);
    }

    public void d(String string, int n2, int n3, int n4) {
        this.bNM.d(string, n2, n3, n4);
    }

    public boolean a(String string, int n2, char c2, boolean bl2) {
        return this.bNN.a(string, n2, c2, bl2);
    }

    public int b(int n2, int n3, List<Vg> list) {
        return this.a(null, n2, n3, list);
    }

    public int a(String string, int n2, int n3, List<Vg> list) {
        return this.bNJ.a(string, n2, n3, list);
    }

    public int a(String string, int n2, int n3, List<Vg> list, boolean bl2) {
        return this.bNJ.a(string, n2, n3, list, bl2);
    }

    public void a(String string, int n2, int n3, List<Vk> list, boolean bl2, boolean bl3) {
        this.bNJ.a(string, n2, n3, list, bl2, bl3);
    }

    public int y(int n2, int n3, int n4, int n5) {
        return this.bNL.b(null, n2, n3, n4, n5);
    }

    public int b(String string, int n2, int n3, int n4, int n5) {
        return this.bNL.b(string, n2, n3, n4, n5);
    }

    public int a(String string, int n2, int n3, int n4, int n5, int n6) {
        return this.bNL.a(string, n2, n3, n4, n5, n6);
    }

    public void z(int n2, int n3, int n4, int n5) {
        this.bNK.z(n2, n3, n4, n5);
    }

    public void A(int n2, int n3, int n4, int n5) {
        this.bNK.A(n2, n3, n4, n5);
    }

    public void aj(int n2, int n3, int n4) {
        this.bNK.aj(n2, n3, n4);
    }

    public aqo B(int n2, int n3, int n4, int n5) {
        return this.bNM.B(n2, n3, n4, n5);
    }

    public int C(int n2, int n3, int n4, int n5) {
        aqo aqo2 = this.B(n2, n3, n4, n5);
        if (aqo2 == null) {
            return -1;
        }
        return aqo2.getButton();
    }

    public boolean D(int n2, int n3, int n4, int n5) {
        return this.bNM.D(n2, n3, n4, n5);
    }

    public void f(int n2, int n3, int n4, int n5, int n6) {
        if (this.aWj().G(n2, n3, n4, n5)) {
            return;
        }
        if (this.aWd().bNY) {
            db.iY.f(n2, n3, n2 + n4, n3 + n5, n6);
        }
    }

    public Wr aWf() {
        return this.bNQ;
    }

    public String a(String string, int n2, int n3, int n4, int n5, String string2, boolean bl2) {
        return this.bNH.a(string, n2, n3, n4, n5, string2, bl2);
    }

    public void c(String string, int n2, int n3, int n4, int n5) {
        this.bND.c(string, n2, n3, n4, n5);
    }

    public void jl(String string) {
        this.bND.jl(string);
    }

    public void U(String string, String string2) {
        this.bND.U(string, string2);
    }

    public void jm(String string) {
        this.bND.jm(string);
    }

    public float f(String string, int n2, int n3) {
        return this.bNG.f(string, n2, n3);
    }

    public void jn(String string) {
        this.ji(string);
    }

    public void aWg() {
        this.bNI.aWg();
    }

    public void a(aqj aqj2) {
        this.bNP = aqj2;
    }

    public void au(List<String> list) {
        this.bNF.au(list);
    }

    public void c(List<String> list, boolean bl2) {
        this.bNF.c(list, bl2);
    }

    String aWh() {
        return this.bNR;
    }

    aqw aWi() {
        return this.bND;
    }

    aqz aWj() {
        return this.bNE;
    }

    aqv aWk() {
        return this.bNF;
    }

    aqt aWl() {
        return this.bNG;
    }

    aqu aWm() {
        return this.bNH;
    }

    aqr aWn() {
        return this.bNI;
    }

    aqq aWo() {
        return this.bNJ;
    }

    aqs aWp() {
        return this.bNK;
    }

    aqp aWq() {
        return this.bNL;
    }

    aqn aWr() {
        return this.bNM;
    }

    aqm aWs() {
        return this.bNN;
    }

    aqj aWt() {
        return this.bNP;
    }
}

