/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.aBN;
import net.badlion.a.aJe;
import net.badlion.a.azl;
import net.badlion.a.azm;

@aBN
@aJe(value="KICK_NOTIFICATION")
public class azv
extends azm {
    private UUID kicked;
    private azl reason;

    public UUID box() {
        return this.kicked;
    }

    public azl boy() {
        return this.reason;
    }
}

