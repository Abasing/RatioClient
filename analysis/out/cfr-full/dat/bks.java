/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alo
 *  bgr$b
 *  bhk
 *  blb
 *  com.mojang.authlib.GameProfile
 *  nx
 *  we
 *  wi
 *  yo
 *  zy
 */
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class bks
implements blb<pr> {
    public final bct a;

    public bks(bct bct2) {
        this.a = bct2;
    }

    public void a(pr pr2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        zx zx2 = pr2.q(3);
        if (zx2 != null && zx2.b() != null) {
            float f9;
            boolean bl2;
            zw zw2 = zx2.b();
            ave ave2 = ave.A();
            bfl.E();
            if (pr2.av()) {
                bfl.b(0.0f, 0.2f, 0.0f);
            }
            boolean bl3 = bl2 = pr2 instanceof wi || pr2 instanceof we && ((we)pr2).co();
            if (!bl2 && pr2.j_()) {
                f9 = 2.0f;
                float f10 = 1.4f;
                bfl.a(f10 / f9, f10 / f9, f10 / f9);
                bfl.b(0.0f, 16.0f * f8, 0.0f);
            }
            this.a.c(0.0625f);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            if (zw2 instanceof yo) {
                f9 = 0.625f;
                bfl.b(0.0f, -0.25f, 0.0f);
                bfl.b(180.0f, 0.0f, 1.0f, 0.0f);
                bfl.a(f9, -f9, -f9);
                if (bl2) {
                    bfl.b(0.0f, 0.1875f, 0.0f);
                }
                ave2.ah().a(pr2, zx2, bgr.b.d);
            } else if (zw2 == zy.bX) {
                f9 = 1.1875f;
                bfl.a(f9, -f9, -f9);
                if (bl2) {
                    bfl.b(0.0f, 0.0625f, 0.0f);
                }
                GameProfile gameProfile = null;
                if (zx2.n()) {
                    String string;
                    dn dn2 = zx2.o();
                    if (dn2.b("SkullOwner", 10)) {
                        gameProfile = zx2.getGameProfileCache();
                        if (gameProfile == null) {
                            gameProfile = dy.a(dn2.m("SkullOwner"));
                            zx2.setGameProfileCache(gameProfile);
                        }
                    } else if (dn2.b("SkullOwner", 8) && !nx.b((String)(string = dn2.j("SkullOwner")))) {
                        gameProfile = alo.b((GameProfile)new GameProfile((UUID)null, string));
                        dn2.a("SkullOwner", dy.a(new dn(), gameProfile));
                    }
                }
                bhk.c.a(-0.5f, 0.0f, -0.5f, cq.b, 180.0f, zx2.i(), gameProfile, -1);
            }
            bfl.F();
        }
    }

    public boolean b() {
        return true;
    }
}

