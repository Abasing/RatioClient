/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.aBN;
import net.badlion.a.aJe;
import net.badlion.a.azm;

@aBN
@aJe(value="INVITATION_NOTIFICATION")
public class azs
extends azm {
    private UUID invitedBy;
    private String roomId;

    public UUID bov() {
        return this.invitedBy;
    }

    public String aLL() {
        return this.roomId;
    }
}

