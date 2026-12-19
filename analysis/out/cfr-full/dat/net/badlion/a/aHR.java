/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.ahD;
import net.badlion.a.ahG;
import net.badlion.a.ahy;

public class ahr
implements ahG {
    private final ahD bfu;
    private final ahD bfv;
    private ahy bff;

    @Override
    public ahD aBb() {
        return this.bfu;
    }

    @Override
    public ahD aBc() {
        return this.bfv;
    }

    @Override
    public ahy aBd() {
        return this.bff;
    }

    public ahr(ahD ahD2, ahD ahD3) {
        this.bfu = ahD2;
        this.bfv = ahD3;
    }

    public ahr(ahD ahD2, ahD ahD3, ahy ahy2) {
        this(ahD2, ahD3);
        this.b(ahy2);
    }

    @Override
    public void b(ahy ahy2) {
        if (this.bff != null) {
            this.bff.d(this);
        }
        this.bff = ahy2;
        if (this.bff != null) {
            this.bff.c(this);
        }
    }
}

