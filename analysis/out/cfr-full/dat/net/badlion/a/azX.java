/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import java.util.UUID;
import net.badlion.a.aBN;
import net.badlion.a.aJe;
import net.badlion.a.azo;

@aBN
@aJe(value="LIST_INVITES_RESPONSE")
public class azx
extends azo {
    private String roomId;
    private Set<UUID> invitedUsers;

    public String aLL() {
        return this.roomId;
    }

    public Set<UUID> boz() {
        return this.invitedUsers;
    }
}

