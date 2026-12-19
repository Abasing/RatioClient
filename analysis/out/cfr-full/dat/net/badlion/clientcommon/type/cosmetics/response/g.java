/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.type.cosmetics.response;

import com.google.gson.JsonObject;
import java.util.UUID;
import net.badlion.a.aBN;
import net.badlion.a.aNH;

@aBN
public class g {
    private UUID uuid;
    private aNH cosmeticType;
    private Integer cosmeticId;
    private JsonObject extraData;
    private Boolean resendAllPlayers;
    private Float tickOffset;

    public g(UUID uUID, aNH aNH2, int n2) {
        this.cosmeticType = aNH2;
        this.uuid = uUID;
        this.cosmeticId = n2;
    }

    public g(boolean bl2) {
        this.resendAllPlayers = bl2;
    }

    public Boolean bwV() {
        return this.resendAllPlayers;
    }

    public aNH brv() {
        return this.cosmeticType;
    }

    public Integer bwW() {
        return this.cosmeticId;
    }

    public JsonObject bwX() {
        return this.extraData;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public Float bwY() {
        return this.tickOffset;
    }

    public g f(Float f2) {
        this.tickOffset = f2;
        return this;
    }

    public g r(JsonObject jsonObject) {
        this.extraData = jsonObject;
        return this;
    }

    public boolean isInfinite() {
        if (this.cosmeticType != aNH.EMOTE) {
            return false;
        }
        if (this.extraData == null || !this.extraData.has("infinite")) {
            return false;
        }
        return this.extraData.get("infinite").getAsBoolean();
    }

    public boolean isRunning() {
        if (this.cosmeticType != aNH.EMOTE) {
            return false;
        }
        if (this.extraData == null || !this.extraData.has("running")) {
            return false;
        }
        return this.extraData.get("running").getAsBoolean();
    }

    public int bwZ() {
        if (this.extraData == null || !this.extraData.has("keepAlive")) {
            return 0;
        }
        return this.extraData.get("keepAlive").getAsInt();
    }
}

