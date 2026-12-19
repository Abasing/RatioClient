/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.tuple.Pair
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.Ab;
import net.badlion.a.Av;
import net.badlion.a.CX;
import net.badlion.a.FH;
import net.badlion.a.Kc;
import net.badlion.a.aCN;
import net.badlion.a.gM;
import net.badlion.a.zV;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class aln<T extends aln<?>>
extends Ab<T>
implements zV.b {
    private static final aCN bro = new aCN(-65536);
    private final Av acq;
    private final FH buM;
    private final MutableBoolean buN;
    private final List<Pair<String, zu<?>>> buO;
    private final StringBuilder agL = new StringBuilder();
    private final Runnable buP;
    private boolean buQ = true;
    private boolean buR = false;

    public aln(float f2, FH fH2, MutableBoolean mutableBoolean, Runnable runnable, List<Pair<String, zu<?>>> list) {
        this.buN = mutableBoolean;
        this.buM = fH2;
        this.buP = runnable;
        this.y(fH2);
        this.agL.append(zV.Xn).append(fH2.ED());
        ArrayList arrayList = new ArrayList();
        if (this.buN != null) {
            this.acq = (Av)new Av(-180.0f, this.isOpen(), () -> {
                this.bX(!this.isOpen());
                this.buP.run();
            }).bT("dropdown-icon");
            this.y(this.acq);
        } else {
            this.acq = null;
        }
        if (!list.isEmpty()) {
            arrayList.add(Pair.of((Object)"", new CX().bT("bettermap-settings-nested-dropdown-divider")));
            arrayList.addAll(list);
            for (Pair<String, zu<?>> pair : list) {
                if (pair.getRight() instanceof FH) {
                    this.agL.append(zV.Xn).append(((FH)pair.getRight()).ED());
                }
                if (!(pair.getRight() instanceof zV.b)) continue;
                this.agL.append(zV.Xn).append(((zV.b)pair.getRight()).BS());
            }
        } else if (this.acq != null) {
            this.acq.bT("red-color");
        }
        this.bT("bettermap-settings-nested-dropdown");
        this.h(f2, 0.0f, f2, Float.MAX_VALUE);
        this.buO = arrayList;
        if (this.buN == null || this.isOpen()) {
            for (Pair<String, zu<?>> pair : this.buO) {
                this.y((zu)pair.getRight());
            }
        }
        this.a(new Kc[]{Kc.MOUSE_CLICK});
    }

    protected boolean isOpen() {
        return this.buN.getValue();
    }

    private void bX(boolean bl2) {
        if (this.buN == null) {
            if (this.acq != null) {
                this.acq.ar(-180.0f);
            }
            return;
        }
        this.buN.setValue(bl2);
        this.acq.ar(this.isOpen() ? -180.0f : 0.0f);
    }

    @Override
    public void aK(String string) {
        Object object;
        if (string == null || string.isEmpty()) {
            this.reset();
            return;
        }
        string = string.toLowerCase(Locale.ROOT);
        ArrayList<Object> arrayList = new ArrayList<Object>();
        boolean bl2 = this.buM.ED().toLowerCase(Locale.ROOT).contains(string);
        for (Pair<String, zu<?>> object2 : this.buO) {
            object = (String)object2.getLeft();
            if (object2.getRight() instanceof zV.b) {
                object = ((zV.b)object2.getRight()).BS();
            }
            if (!bl2 && !((String)object).toLowerCase(Locale.ROOT).contains(string) && !((String)object2.getLeft()).equals("")) continue;
            arrayList.add(object2.getRight());
        }
        for (zu zu2 : arrayList) {
            if (!(zu2 instanceof zV.b)) continue;
            object = (zV.b)((Object)zu2);
            if (bl2) {
                object.reset();
                continue;
            }
            object.aK(string);
        }
        for (Pair pair : this.buO) {
            this.x((zu)pair.getRight());
            ((zu)pair.getRight()).rE();
        }
        for (zu zu3 : arrayList) {
            this.y(zu3);
        }
        this.aKH();
    }

    @Override
    public String BS() {
        return this.agL.toString();
    }

    @Override
    public void reset() {
        for (Pair<String, zu<?>> pair : this.buO) {
            if (!(pair.getRight() instanceof zV.b)) continue;
            ((zV.b)pair.getRight()).reset();
        }
        for (Pair<String, zu<?>> pair : this.buO) {
            if (((zu)pair.getRight()).Bd() == null) continue;
            ((zu)pair.getRight()).Bd().x((zu)pair.getRight());
            ((zu)pair.getRight()).rE();
        }
        if (this.buN == null || this.isOpen()) {
            for (Pair<String, zu<?>> pair : this.buO) {
                if (((zu)pair.getRight()).Bd() != null) {
                    ((zu)pair.getRight()).Bd().x((zu)pair.getRight());
                    ((zu)pair.getRight()).rE();
                }
                this.y((zu)pair.getRight());
            }
        }
        this.buQ = true;
        if (this.acq != null) {
            this.acq.a(gM.DEFAULT_COLOR);
        }
    }

    @Override
    public boolean m(int n2, int n3, int n4) {
        if (this.buN != null && n4 == 0 && this.H(n2, n3)) {
            if (this.isOpen() && this.buO.size() > 0) {
                zu zu2 = (zu)this.buO.get(0).getRight();
                if (zu2.y < (float)n3) {
                    return false;
                }
            }
            if (!this.buQ) {
                return true;
            }
            this.bX(!this.isOpen());
            this.buP.run();
            return true;
        }
        return false;
    }

    public void aKH() {
        this.buQ = false;
        if (this.acq != null) {
            this.acq.a(bro);
        }
    }

    public void aKI() {
        this.buR = true;
        if (this.acq != null) {
            this.acq.a(bro);
        }
        if (this.isOpen()) {
            for (Pair<String, zu<?>> pair : this.buO) {
                this.x((zu)pair.getRight());
                ((zu)pair.getRight()).rE();
            }
        }
    }

    public void aKJ() {
        this.buR = false;
        if (this.acq != null && this.buQ) {
            this.acq.a(aCN.afV);
        }
        if (this.isOpen()) {
            for (Pair<String, zu<?>> pair : this.buO) {
                this.y((zu)pair.getRight());
            }
        }
    }
}

