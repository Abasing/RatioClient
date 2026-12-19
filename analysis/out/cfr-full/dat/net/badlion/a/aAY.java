/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aAu;
import net.badlion.a.aBo;

public class aAy {
    private final aAu cqN;
    private final boolean cqH;
    private final aBo cqO;

    public aAy(aAu aAu2, boolean bl2, aBo aBo2) {
        this.cqN = aAu2;
        this.cqH = bl2;
        this.cqO = aBo2;
    }

    public aAu bpw() {
        return this.cqN;
    }

    public boolean bpx() {
        return this.cqH;
    }

    public aBo bpy() {
        return this.cqO;
    }

    public void cleanUp() {
        this.cqO.cleanUp();
    }
}

