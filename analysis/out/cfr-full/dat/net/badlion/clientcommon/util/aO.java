/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.clientcommon.util;

import com.google.common.base.Function;
import net.badlion.a.Xl;
import net.badlion.a.afn;
import net.badlion.a.afo;
import net.badlion.a.db;

public class ao<T> {
    private final Function<T, Xl> cEU;
    private T cEV;
    private Xl cEW;
    private boolean state;
    private int counter;
    private int width = -1;
    private String cEX;
    private String cEY;
    private boolean cEZ;

    public ao(Function<T, Xl> function) {
        this.cEU = function;
    }

    public void set(T t2) {
        if (this.cEV != t2) {
            this.cEV = t2;
            this.cEW = null;
        }
    }

    public boolean O(T t2) {
        this.set(t2);
        return this.bBi();
    }

    public T bBg() {
        Xl xl2 = this.cEW;
        return (T)(xl2 == null ? null : xl2.ajt());
    }

    public Xl bBh() {
        return this.cEW;
    }

    public boolean bBi() {
        T t2;
        boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().booleanValue();
        if (bl2 != this.cEZ) {
            this.width = -1;
            this.cEZ = bl2;
        }
        afo afo2 = afn.nickManager;
        boolean bl3 = afo2.isActive();
        boolean bl4 = false;
        if (this.state != bl3) {
            this.state = bl3;
            this.cEW = null;
            this.invalidate();
            bl4 = true;
        }
        if (!bl3) {
            if (this.cEW == null) {
                this.cEW = (Xl)this.cEU.apply(this.cEV);
                this.invalidate();
                bl4 = true;
            }
            return bl4;
        }
        int n2 = this.counter;
        int n3 = afo2.axo();
        if (n2 != n3) {
            this.counter = n3;
            this.cEW = null;
            this.invalidate();
            bl4 = true;
        }
        if ((t2 = this.cEV) == null) {
            if (this.cEW != null) {
                this.cEW = null;
                this.invalidate();
                bl4 = true;
            }
        } else if (this.cEW == null) {
            this.cEW = afo2.apply((Xl)this.cEU.apply(t2));
            this.invalidate();
            bl4 = true;
        }
        return bl4;
    }

    public String bBj() {
        String string = this.cEX;
        if (string == null) {
            Xl xl2 = this.cEW;
            this.cEX = xl2 == null ? "" : xl2.ajp();
            return this.cEX;
        }
        return string;
    }

    public String bBk() {
        String string = this.cEY;
        if (string == null) {
            Xl xl2 = this.cEW;
            this.cEY = xl2 == null ? "" : xl2.ajq();
            return this.cEY;
        }
        return string;
    }

    public int getWidth() {
        int n2 = this.width;
        if (n2 == -1) {
            this.width = db.minecraft.UO().cq(this.bBk());
            return this.width;
        }
        return n2;
    }

    private void invalidate() {
        this.cEX = null;
        this.cEY = null;
        this.width = -1;
    }
}

