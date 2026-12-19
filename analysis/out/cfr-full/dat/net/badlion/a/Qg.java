/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.PY;
import net.badlion.a.Qa;
import net.badlion.a.Ui;
import net.badlion.a.Um;

public abstract class Qg<V>
extends PY {
    private final Um<V> aHp;
    private final Ui<V> aHq;
    private Ui<V> aHu;
    private String text;
    private float aHv;

    public Qg(Qa qa2, int n2, int n3, Um<V> um2, Ui<V> ui2) {
        super(qa2, n2, n3);
        this.aHp = um2;
        this.aHq = ui2;
    }

    public abstract void u(V var1);

    public abstract V TP();

    protected abstract void bS(float var1);

    public void bT(float f2) {
        this.aHv = f2;
        this.t(this.TP());
    }

    public void TQ() {
        V v2 = this.TP();
        this.bS(this.aHv);
        V v3 = this.TP();
        if (!Objects.equals(v2, v3)) {
            this.t(v3);
            if (this.aHq != null) {
                this.aHq.onChange(v3);
            }
        }
    }

    public void TR() {
        if (this.aHu != null) {
            this.aHu.onChange(this.TP());
        }
    }

    public void t(Object object) {
        Um<Object> um2 = this.aHp;
        this.text = um2 != null ? um2.format(object) : String.valueOf(object);
    }

    public String getText() {
        if (this.text == null) {
            this.t(this.TP());
        }
        return this.text;
    }

    public void e(Ui<V> ui2) {
        this.aHu = ui2;
    }

    public float TS() {
        return this.aHv;
    }
}

