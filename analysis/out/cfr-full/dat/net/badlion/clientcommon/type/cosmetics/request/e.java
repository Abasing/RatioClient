/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.type.cosmetics.request;

import com.google.gson.JsonObject;
import net.badlion.a.aBN;
import net.badlion.a.aNH;

@aBN
public class e {
    private aNH cosmeticType;
    private int cosmeticId;
    private JsonObject extraData;

    public e(aNH aNH2, int n2) {
        this.cosmeticType = aNH2;
        this.cosmeticId = n2;
    }

    public e(aNH aNH2, int n2, JsonObject jsonObject) {
        this.cosmeticType = aNH2;
        this.cosmeticId = n2;
        this.extraData = jsonObject;
    }
}

