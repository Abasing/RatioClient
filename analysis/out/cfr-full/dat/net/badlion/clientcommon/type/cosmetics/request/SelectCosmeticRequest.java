/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.request;

import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aNH;

@aBP
@aBN
public class SelectCosmeticRequest {
    private final aNH type;
    private final int cosmeticId;

    public SelectCosmeticRequest(aNH aNH2, int n2) {
        this.type = aNH2;
        this.cosmeticId = n2;
    }
}

