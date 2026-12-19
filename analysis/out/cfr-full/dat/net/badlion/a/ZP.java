/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Kc;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.zu;

public class zp
extends Ab<zp> {
    private final Ah<?> CG;
    private final String ED;
    private a VN;
    private String url;

    public zp(String string, String string2, a a2) {
        this(string, string2, a2, null);
    }

    public zp(String string, String string2, a a2, String string3) {
        this.VN = a2;
        this.ED = string;
        this.url = string3;
        zu[] zuArray = new zu[1];
        this.CG = (Ah)new Ah(string2).bT("alert-message");
        zuArray[0] = this.CG;
        ((zp)this.bT("alert")).d(zuArray);
        if (string != null && !string.isEmpty()) {
            this.bT(string + "-alert");
            this.CG.bT(string + "-alert-message");
        }
        this.AL();
        this.a(Kc.CURSOR_TYPE, Kc.MOUSE_CLICK);
    }

    @Override
    public boolean m(int n2, int n3, int n4) {
        if (this.url != null && this.H(n2, n3)) {
            db.minecraft.dI(this.url);
            return true;
        }
        return super.m(n2, n3, n4);
    }

    @Override
    public gG.a B(int n2, int n3) {
        if (this.url != null && this.H(n2, n3)) {
            return gG.a.HAND;
        }
        return super.B(n2, n3);
    }

    public zp a(a a2) {
        this.AK();
        this.VN = a2;
        this.AL();
        this.AM();
        return this;
    }

    public zp bR(String string) {
        this.CG.ca(string);
        return this;
    }

    public zp bS(String string) {
        this.url = string;
        return this;
    }

    public zp ao(float f2) {
        this.CG.aa(f2);
        if (this.CG.isRegistered()) {
            this.CG.bm(true);
        }
        return this;
    }

    private void AK() {
        this.bU("alert-" + this.VN.classSuffix);
        this.CG.bU("alert-message-" + this.VN.classSuffix);
        if (this.ED != null && !this.ED.isEmpty()) {
            this.bU(this.ED + "-alert-" + this.VN.classSuffix);
            this.CG.bU(this.ED + "-alert-message-" + this.VN.classSuffix);
        }
    }

    private void AL() {
        this.bT("alert-" + this.VN.classSuffix);
        this.CG.bT("alert-message-" + this.VN.classSuffix);
        if (this.ED != null && !this.ED.isEmpty()) {
            this.bT(this.ED + "-alert-" + this.VN.classSuffix);
            this.CG.bT(this.ED + "-alert-message-" + this.VN.classSuffix);
        }
    }

    private void AM() {
        this.nx();
        this.CG.nx();
    }

    public static enum a {
        SUCCESS("success"),
        INFO("info"),
        ERROR("error"),
        WARNING("warning");

        private final String classSuffix;

        private a(String string2) {
            this.classSuffix = string2;
        }
    }
}

