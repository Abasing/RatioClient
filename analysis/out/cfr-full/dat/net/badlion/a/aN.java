/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.badlion.a.VL;
import net.badlion.a.aPv;
import net.badlion.a.ao;
import net.badlion.clientcommon.util.b;
import org.apache.logging.log4j.Logger;

public class an
extends b {
    @Override
    public void a(UUID uUID, String string) {
        GameProfile gameProfile = new GameProfile(uUID, string);
        ave.A().ab().loadProfileTextures(gameProfile, new ao(this, gameProfile, uUID), false, true);
    }

    @Override
    public VL a(b.b b2) {
        return new aPv(b2.getDisplayName(), b2.getUuid(), b2.getAccessToken(), b2.bzZ() ? "MOJANG" : "LEGACY", b2.getUserID());
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }
}

