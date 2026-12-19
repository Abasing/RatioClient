/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.annotations.SerializedName;
import net.badlion.a.aBN;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@aBN
public class aze {
    private final boolean muted;
    private final boolean deafen;
    @SerializedName(value="extra_data")
    private final String extraDataJsonString;
    private transient a parsedExtraDataObject;

    public aze(boolean bl2, boolean bl3, String string) {
        this.muted = bl2;
        this.deafen = bl3;
        this.extraDataJsonString = string;
        this.parsedExtraDataObject = null;
    }

    aze(a a2) {
        this.muted = false;
        this.deafen = false;
        this.extraDataJsonString = null;
        this.parsedExtraDataObject = a2;
    }

    public String getUsername() {
        return this.parsedExtraDataObject.username;
    }

    public String bnL() {
        return this.parsedExtraDataObject.playerHead;
    }

    boolean bnM() {
        return this.muted;
    }

    boolean bnN() {
        return this.deafen;
    }

    void a(@NotNull a a2) {
        this.parsedExtraDataObject = a2;
    }

    @Nullable
    String bnO() {
        return this.extraDataJsonString;
    }

    @aBN
    public static class a {
        private final String username;
        private final String playerHead;

        public a(String string, String string2) {
            this.username = string;
            this.playerHead = string2;
        }
    }
}

