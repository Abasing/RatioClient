/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.acB;
import net.badlion.a.acw;
import net.badlion.a.adM;

public class acx {
    private final acB aVZ;
    private final String aWa;

    acx(acB acB2, String string) {
        this.aVZ = acB2;
        this.aWa = string;
    }

    public acw k(String string, Object ... objectArray) {
        return this.aVZ.k(this.ab(string), objectArray);
    }

    public acx asX() {
        this.aVZ.asZ();
        return this;
    }

    public acx fs(String string) {
        this.aVZ.n(string, new Object[0]);
        return this;
    }

    public acx l(String string, Object ... objectArray) {
        this.aVZ.m(this.ft(string), objectArray);
        return this;
    }

    public acx a(String string, adM<a> adM2) {
        adM2.accept(new a(this, string));
        return this;
    }

    public String ab(String string) {
        return this.aVZ.ab(this.ft(string));
    }

    private String ft(String string) {
        return this.aWa + "." + string;
    }

    public static class a {
        private final acx aWb;
        private final String aWc;

        a(acx acx2, String string) {
            this.aWb = acx2;
            this.aWc = string;
        }

        public acw h(Object ... objectArray) {
            return this.aWb.k(this.aWc, objectArray);
        }

        public a i(Object ... objectArray) {
            this.aWb.l(this.aWc, objectArray);
            return this;
        }

        public String ab(String string) {
            return this.aWb.ab(string);
        }
    }
}

