/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Qb;
import net.badlion.a.Uj;

public class Qa {
    private final b aHg;
    private boolean aHh = false;
    private boolean aHi = false;
    private boolean aHj = false;
    private boolean aHk = false;
    private boolean aHl = false;
    private boolean aHm = false;

    public Qa(int n2, int n3) {
        this(new a(n2, n3, null));
    }

    public Qa(Uj uj2) {
        this.aHg = uj2 instanceof b ? (b)uj2 : new b(uj2);
    }

    public Qa Ty() {
        Qa qa2 = new Qa(this.aHg);
        qa2.aHh = this.aHh;
        qa2.aHi = this.aHi;
        qa2.aHj = this.aHj;
        qa2.aHk = this.aHk;
        qa2.aHl = this.aHl;
        qa2.aHm = this.aHm;
        return qa2;
    }

    public int aL(int n2, int n3) {
        int n4 = this.aHg.aL(n2, n3);
        if (this.aHj) {
            n4 -= n2 / 2;
        }
        if (this.aHh) {
            n4 += n3 / 2;
        } else if (this.aHl) {
            n4 += n3;
        }
        return n4;
    }

    public int aM(int n2, int n3) {
        int n4 = this.aHg.aM(n2, n3);
        if (this.aHk) {
            n4 -= n2 / 2;
        }
        if (this.aHi) {
            n4 += n3 / 2;
        } else if (this.aHm) {
            n4 += n3;
        }
        return n4;
    }

    public Qa Tz() {
        this.aHj = true;
        return this;
    }

    public Qa TA() {
        this.aHk = true;
        return this;
    }

    public Qa TB() {
        this.Tz();
        this.TA();
        return this;
    }

    public Qa TC() {
        this.aHh = true;
        this.aHl = false;
        return this;
    }

    public Qa TD() {
        this.aHi = true;
        this.aHm = false;
        return this;
    }

    public Qa TE() {
        this.TC();
        this.TD();
        return this;
    }

    public Qa TF() {
        this.aHl = true;
        this.aHh = false;
        return this;
    }

    public Qa TG() {
        this.aHm = true;
        this.aHi = false;
        return this;
    }

    public void TH() {
        this.aHg.cA(0);
    }

    public b TI() {
        return this.aHg;
    }

    public static class b
    implements Uj {
        private final Uj aHn;
        private int aHo = 0;

        public b(Uj uj2) {
            this.aHn = uj2;
        }

        @Override
        public int aL(int n2, int n3) {
            return this.aHn.aL(n2, n3);
        }

        @Override
        public int aM(int n2, int n3) {
            return this.aHn.aM(n2, n3) + this.TJ();
        }

        public int TJ() {
            return this.aHo;
        }

        public void cA(int n2) {
            this.aHo = n2;
        }
    }

    private static class a
    implements Uj {
        private final int x;
        private final int y;

        private a(int n2, int n3) {
            this.x = n2;
            this.y = n3;
        }

        @Override
        public int aL(int n2, int n3) {
            return this.x;
        }

        @Override
        public int aM(int n2, int n3) {
            return this.y;
        }

        /* synthetic */ a(int n2, int n3, Qb qb2) {
            this(n2, n3);
        }
    }
}

