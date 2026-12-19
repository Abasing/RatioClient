/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.request;

import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aNH;

@aBN
public class c {
    private List<a> cosmetics;

    public c(List<a> list) {
        this.cosmetics = list;
    }

    public static class a {
        private int cosmeticId;
        private aNH type;

        public a(int n2, aNH aNH2) {
            this.cosmeticId = n2;
            this.type = aNH2;
        }
    }
}

