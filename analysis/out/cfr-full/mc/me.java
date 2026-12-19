/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.authlib.GameProfile
 */
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class me
extends mb<GameProfile, mf> {
    public me(File file) {
        super(file);
    }

    @Override
    protected ma<GameProfile> a(JsonObject jsonObject) {
        return new mf(jsonObject);
    }

    @Override
    public String[] a() {
        String[] stringArray = new String[this.e().size()];
        int cfr_renamed_0 = 0;
        for (mf mf2 : this.e().values()) {
            stringArray[cfr_renamed_0++] = ((GameProfile)mf2.f()).getName();
        }
        return stringArray;
    }

    @Override
    protected String b(GameProfile gameProfile) {
        return gameProfile.getId().toString();
    }

    public GameProfile a(String string) {
        for (mf mf2 : this.e().values()) {
            if (!string.equalsIgnoreCase(((GameProfile)mf2.f()).getName())) continue;
            return (GameProfile)mf2.f();
        }
        return null;
    }

    @Override
    protected /* synthetic */ String a(Object object) {
        return this.b((GameProfile)object);
    }
}

