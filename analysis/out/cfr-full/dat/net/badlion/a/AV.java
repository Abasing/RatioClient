/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.PO;
import net.badlion.a.PW;
import net.badlion.a.PX;
import net.badlion.a.PY;
import net.badlion.a.Qa;
import net.badlion.a.Qd;
import net.badlion.a.Qe;
import net.badlion.a.Qf;
import net.badlion.a.Qg;
import net.badlion.a.Uk;
import net.badlion.a.Ul;
import net.badlion.a.Un;
import net.badlion.a.Uo;
import net.badlion.a.Wr;
import net.badlion.a.aA;
import net.badlion.a.aB;
import net.badlion.a.aPS;
import net.badlion.a.au;
import net.badlion.a.aw;
import net.badlion.a.ax;
import net.badlion.a.ay;
import net.badlion.a.az;
import net.badlion.a.db;
import org.jetbrains.annotations.Nullable;

public class av
extends axu
implements PO {
    private boolean eK;
    private String title;
    private Uk eL;
    private final PX eM = new PX();
    private final Uo eN = new Uo(this.dd(), this.eM);
    private final Un eO = new Un();
    private boolean eP;
    private String id = null;

    @Override
    public void b() {
        this.n.clear();
        this.o.clear();
        this.eP = false;
        for (PY pY2 : this.eM) {
            PY pY3;
            Qa qa2 = pY2.Tu();
            qa2.TI().cA(0);
            int n2 = qa2.aL(pY2.getWidth(), this.l);
            int n3 = qa2.aM(pY2.getHeight(), this.m);
            if (pY2 instanceof Qd) {
                pY3 = (Qd)pY2;
                ((Qd)pY3).t(((Qd)pY3).TK());
                this.n.add(new avs(pY3.getId(), n2, n3, pY3.getWidth(), pY3.getHeight(), ((Qd)pY3).getText()));
            }
            if (!(pY2 instanceof Qg)) continue;
            pY3 = (Qg)pY2;
            ((Qg)pY3).t(((Qg)pY3).TP());
            this.n.add(new aB((Qg<?>)pY3, n2, n3));
        }
        this.db();
        this.eM.d(new aw(this));
        super.b();
    }

    @Override
    public void e() {
        super.e();
        this.db();
    }

    @Override
    public void a(int n2, int n3, float f2) {
        if (this.eK || db.minecraft.UP() == null) {
            this.c();
        }
        if (this.title != null) {
            this.a(this.q, this.title, this.l / 2, 15, 0xFFFFFF);
        }
        this.eM.a(Qf.class, new ax(this));
        super.a(n2, n3, f2);
        this.eM.a(Qe.class, new ay(this));
        this.eM.d(new az(this, n2, n3));
        this.eN.aO(n2, n3);
        this.eO.a(this, this.l, this.m);
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        super.a(n2, n3, n4);
        if (n4 == 1) {
            this.eM.a(Qd.class, new aA(this));
        }
        this.eP = true;
    }

    @Override
    protected void b(int n2, int n3, int n4) {
        super.b(n2, n3, n4);
        this.eP = false;
    }

    @Override
    protected void a(avs avs2) {
        super.a(avs2);
        PY pY2 = this.eM.a(avs2.k, PY.class);
        if (pY2 instanceof Qd) {
            Qd qd2 = (Qd)pY2;
            qd2.TN();
            avs2.j = qd2.getText();
        }
    }

    private void db() {
        for (avs avs2 : this.n) {
            PY pY2 = this.eM.cy(avs2.k);
            avs2.l = !pY2.Tw();
        }
    }

    @Override
    public void setTitle(String string) {
        this.title = string;
    }

    @Override
    public void a(PY pY2) {
        this.eM.b(pY2);
    }

    @Override
    public PY dc() {
        return this.eM.Tt();
    }

    @Override
    public void m(boolean bl2) {
        this.eK = bl2;
    }

    @Override
    public PY B(int n2) {
        return this.eM.a(n2, PY.class);
    }

    @Override
    public Wr dd() {
        return new aPS(this);
    }

    @Override
    public void m() {
        super.m();
        if (this.eL != null) {
            this.eL.c(this);
        }
    }

    @Override
    public void a(Uk uk2) {
        this.eL = uk2;
    }

    @Override
    public Uk de() {
        return this.eL;
    }

    @Override
    public void a(Ul ul2) {
        this.eO.a(ul2);
    }

    @Override
    public PW C(int n2) {
        au au2 = new au(n2, this);
        this.eM.b(au2);
        return au2;
    }

    @Override
    public int getWidth() {
        return this.l;
    }

    @Override
    public int getHeight() {
        return this.m;
    }

    @Override
    public PX df() {
        return this.eM;
    }

    @Override
    public void setId(String string) {
        this.id = string;
    }

    @Override
    @Nullable
    public String getId() {
        return this.id;
    }

    public avs D(int n2) {
        for (avs avs2 : this.n) {
            if (avs2.k != n2) continue;
            return avs2;
        }
        return null;
    }

    public PX dg() {
        return this.eM;
    }

    static /* synthetic */ boolean a(av av2) {
        return av2.eP;
    }
}

