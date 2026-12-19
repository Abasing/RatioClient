/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.request;

import java.util.List;
import java.util.UUID;
import net.badlion.a.aBN;

@aBN
public class f {
    private Boolean fullUpdate;
    private List<a> players;

    public void Y(Boolean bl2) {
        this.fullUpdate = bl2;
    }

    public void aC(List<a> list) {
        this.players = list;
    }

    @aBN
    public static class a {
        private int t;
        private UUID u;

        public a(UUID uUID, int n2) {
            this.u = uUID;
            this.t = n2;
        }

        public int getType() {
            return this.t;
        }

        public UUID getUuid() {
            return this.u;
        }
    }
}

