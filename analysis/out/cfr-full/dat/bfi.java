/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  aku
 *  aky
 *  alf
 *  alo
 *  bhk
 *  com.mojang.authlib.GameProfile
 *  zy
 */
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class bfi {
    public static bfi a = new bfi();
    private aky b = new aky(0);
    private aky c = new aky(1);
    private alf d = new alf();
    private aku e = new aku();
    private alo f = new alo();

    public void a(zx zx2) {
        if (zx2.b() == zy.cE) {
            this.e.a(zx2);
            bhc.a.a((akw)this.e, 0.0, 0.0, 0.0, 0.0f);
        } else if (zx2.b() == zy.bX) {
            GameProfile gameProfile = zx2.getGameProfileCache();
            if (gameProfile == null && zx2.n()) {
                dn dn2 = zx2.o();
                if (dn2.b("SkullOwner", 10)) {
                    gameProfile = dy.a(dn2.m("SkullOwner"));
                } else if (dn2.b("SkullOwner", 8) && dn2.j("SkullOwner").length() > 0) {
                    gameProfile = new GameProfile((UUID)null, dn2.j("SkullOwner"));
                    gameProfile = alo.b((GameProfile)gameProfile);
                    dn2.o("SkullOwner");
                    dn2.a("SkullOwner", dy.a(new dn(), gameProfile));
                }
                zx2.setGameProfileCache(gameProfile);
            }
            if (bhk.c != null) {
                bfl.E();
                bfl.b(-0.5f, 0.0f, -0.5f);
                bfl.a(2.0f, 2.0f, 2.0f);
                bfl.p();
                bhk.c.a(0.0f, 0.0f, 0.0f, cq.b, 0.0f, zx2.i(), gameProfile, -1);
                bfl.o();
                bfl.F();
            }
        } else {
            afh afh2 = afh.a(zx2.b());
            if (afh2 == afi.bQ) {
                bhc.a.a((akw)this.d, 0.0, 0.0, 0.0, 0.0f);
            } else if (afh2 == afi.cg) {
                bhc.a.a((akw)this.c, 0.0, 0.0, 0.0, 0.0f);
            } else {
                bhc.a.a((akw)this.b, 0.0, 0.0, 0.0, 0.0f);
            }
        }
    }
}

