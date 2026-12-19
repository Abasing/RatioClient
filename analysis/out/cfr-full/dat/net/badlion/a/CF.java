/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adg
 *  ady$c
 *  amv
 *  cj
 *  nu
 *  pt
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.ce;
import net.badlion.a.cg;
import net.badlion.a.ch;

public class cf
extends bcz
implements amv {
    private final ce gi;
    private final amy gT;
    private final Map<Long, ch> gU = new ConcurrentHashMap<Long, ch>();

    public cf(ce ce2) {
        super(ce2);
        this.gi = ce2;
        this.gT = new cg(this, ce2, 0, 0);
    }

    @Override
    public boolean a(int n2, int n3) {
        return n2 >= 0 && n3 >= 0 && n2 < this.gi.eh().getWidth() && n3 < this.gi.eh().getLength();
    }

    @Override
    public amy d(int n2, int n3) {
        if (!this.a(n2, n3)) {
            return this.gT;
        }
        long l2 = adg.a((int)n2, (int)n3);
        ch ch2 = this.gU.get(l2);
        if (ch2 == null) {
            ch2 = new ch(this.gi, n2, n3);
            this.gU.put(l2, ch2);
        }
        return ch2;
    }

    @Override
    public amy a(cj cj2) {
        return this.d(cj2.n() >> 4, cj2.p() >> 4);
    }

    @Override
    public void a(amv amv2, int n2, int n3) {
    }

    @Override
    public boolean a(amv amv2, amy amy2, int n2, int n3) {
        return false;
    }

    @Override
    public boolean a(boolean bl2, nu nu2) {
        return true;
    }

    @Override
    public boolean d() {
        return false;
    }

    @Override
    public boolean e() {
        return false;
    }

    @Override
    public String f() {
        return "SchematicChunkCache";
    }

    @Override
    public List<ady.c> a(pt pt2, cj cj2) {
        return null;
    }

    @Override
    public cj a(adm adm2, String string, cj cj2) {
        return null;
    }

    @Override
    public int g() {
        return this.gi.eh().getWidth() * this.gi.eh().getLength();
    }

    @Override
    public void a(amy amy2, int n2, int n3) {
    }

    @Override
    public void c() {
    }
}

