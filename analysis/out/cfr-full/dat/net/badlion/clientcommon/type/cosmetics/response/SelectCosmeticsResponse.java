/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.response;

import net.badlion.a.LC;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aNH;

@aBP
@aBN
public class SelectCosmeticsResponse {
    private final boolean success;
    private final String errorMessage;
    private final aNH cosmeticType;
    private final int cosmeticId;

    public SelectCosmeticsResponse(boolean bl2, String string, aNH aNH2, int n2) {
        this.success = bl2;
        this.errorMessage = string;
        this.cosmeticType = aNH2;
        this.cosmeticId = n2;
    }

    public boolean success() {
        return this.success;
    }

    public String errorMessage() {
        return this.errorMessage;
    }

    public String userFacingError() {
        switch (this.errorMessage) {
            case "NO_USER_COSMETICS": {
                return LC.b("Failed to retrieve your Cosmetics", new Object[0]);
            }
            case "ALREADY_SELECTED": {
                return LC.b("A cloak has already been selected for this month", new Object[0]);
            }
            case "INVALID_COSMETIC_TYPE": {
                return LC.b("Tried to select anything other than a cloak (type CAPE)", new Object[0]);
            }
            case "NOT_ROTATION_COSMETIC": {
                return LC.b("Tried to select a cosmetic which is not a part of the rotation cosmetics", new Object[0]);
            }
            case "LOCKED_CLOAK_MISSING": {
                return LC.b("The cosmetic selected does not exist in their cached cosmetics", new Object[0]);
            }
            case "FAILED_SELECT_CLOAK": {
                return LC.b("Failed to select the cloak, database error", new Object[0]);
            }
            case "FAILED_INVALIDATE_CACHE": {
                return LC.b("Failed to invalidate the user's cosmetic cache", new Object[0]);
            }
        }
        return LC.b("Unknown error", new Object[0]);
    }

    public aNH cosmeticType() {
        return this.cosmeticType;
    }

    public int cosmeticId() {
        return this.cosmeticId;
    }
}

