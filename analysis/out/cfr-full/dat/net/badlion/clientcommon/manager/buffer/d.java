/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.manager.buffer;

public class d {
    private boolean Cj = false;
    private int asS = 0;
    private int asT = 0;

    public void ao(int n2, int n3) {
        if (this.Cj) {
            if (n2 < this.asS) {
                int n4 = this.asS - n2 + this.asT;
                this.asS = n2;
                this.asT = n4;
            } else if (n2 > this.asS) {
                this.asT = n2 + n3 - this.asS;
            }
        } else {
            this.Cj = true;
            this.asS = n2;
            this.asT = n3;
        }
    }

    public void reset() {
        this.asS = 0;
        this.asT = 0;
        this.Cj = false;
    }

    public int Mz() {
        return this.asS;
    }

    public int MA() {
        return this.asT;
    }

    public boolean isChanged() {
        return this.Cj;
    }
}

