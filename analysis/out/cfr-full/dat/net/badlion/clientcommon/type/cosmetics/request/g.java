/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.type.cosmetics.request;

import com.google.gson.JsonObject;
import net.badlion.a.aBN;
import net.badlion.a.aCU;
import net.badlion.a.aNH;

@aBN
public class g {
    private int cosmetic;
    private aNH type;
    private boolean delete;
    private JsonObject extra_data;

    public g(aCU aCU2) {
        this.cosmetic = aCU2.bru();
        this.type = aCU2.brv();
        this.delete = false;
        this.extra_data = aCU2.brw();
    }

    public g(aCU aCU2, boolean bl2) {
        this.cosmetic = aCU2.bru();
        this.type = aCU2.brv();
        this.delete = bl2;
        this.extra_data = aCU2.brw();
    }
}

