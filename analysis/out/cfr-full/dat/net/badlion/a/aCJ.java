/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.ace;
import net.badlion.a.acf;
import net.badlion.a.acg;

@aBN
public class acj
extends acg {
    private acf sessionKey;
    private long keepAliveRate;
    private long tipWaveRate;
    private long tipCycleRate;

    public acj() {
    }

    public acj(boolean bl2) {
        super(bl2);
    }

    public acf asF() {
        return this.sessionKey;
    }

    public long asG() {
        return this.keepAliveRate;
    }

    public long asH() {
        return this.tipWaveRate;
    }

    public long asI() {
        return this.tipCycleRate;
    }

    @Override
    public ace asD() {
        return ace.LOGIN;
    }
}

