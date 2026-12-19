/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.dB;
import net.badlion.clientcommon.cef.o;

@aBN
public class dz
implements dB {
    private final String tutorialId;

    public dz(String string) {
        this.tutorialId = string;
    }

    @Override
    public o gN() {
        return o.INVOKE_TUTORIAL;
    }
}

