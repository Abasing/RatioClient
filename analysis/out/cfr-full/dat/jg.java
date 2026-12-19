/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  em
 *  ff
 *  jf
 */
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class jg
implements ff<jf> {
    private GameProfile a;
    private String payload;

    public jg() {
    }

    public jg(GameProfile gameProfile) {
        this.a = gameProfile;
    }

    public void a(em em2) {
        String string = em2.c(36);
        String string2 = em2.c(16);
        UUID uUID = UUID.fromString(string);
        this.a = new GameProfile(uUID, string2);
        if (em2.readableBytes() > 0) {
            this.payload = em2.c(2048);
        }
    }

    public void b(em em2) {
        UUID uUID = this.a.getId();
        em2.a(uUID == null ? "" : uUID.toString());
        em2.a(this.a.getName());
    }

    public void a(jf jf2) {
        jf2.a(this);
    }

    public GameProfile a() {
        return this.a;
    }

    public String getPayload() {
        return this.payload;
    }
}

