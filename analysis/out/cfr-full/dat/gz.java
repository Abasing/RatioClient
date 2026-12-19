/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adp$a
 *  com.google.common.base.Objects
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.Property
 *  em
 *  ff
 *  fj
 *  lf
 */
import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.List;

public class gz
implements ff<fj> {
    public a a;
    public final List<b> b = Lists.newArrayList();

    public gz() {
    }

    public gz(a a2, lf ... lfArray) {
        this.a = a2;
        for (lf lf2 : lfArray) {
            this.b.add(new b(lf2.cd(), lf2.h, lf2.c.b(), lf2.E()));
        }
    }

    public gz(a a2, Iterable<lf> iterable) {
        this.a = a2;
        for (lf lf2 : iterable) {
            this.b.add(new b(lf2.cd(), lf2.h, lf2.c.b(), lf2.E()));
        }
    }

    public void a(em em2) {
        this.a = (a)em2.a(a.class);
        int n2 = em2.e();
        for (int i2 = 0; i2 < n2; ++i2) {
            GameProfile gameProfile = null;
            int n3 = 0;
            adp.a a2 = null;
            eu eu2 = null;
            switch (this.a) {
                case a: {
                    gameProfile = new GameProfile(em2.g(), em2.c(16));
                    int n4 = em2.e();
                    for (int i3 = 0; i3 < n4; ++i3) {
                        String string = em2.c(Short.MAX_VALUE);
                        String string2 = em2.c(Short.MAX_VALUE);
                        if (em2.readBoolean()) {
                            gameProfile.getProperties().put((Object)string, (Object)new Property(string, string2, em2.c(Short.MAX_VALUE)));
                            continue;
                        }
                        gameProfile.getProperties().put((Object)string, (Object)new Property(string, string2));
                    }
                    a2 = adp.a.a((int)em2.e());
                    n3 = em2.e();
                    if (!em2.readBoolean()) break;
                    eu2 = em2.d();
                    break;
                }
                case b: {
                    gameProfile = new GameProfile(em2.g(), (String)null);
                    a2 = adp.a.a((int)em2.e());
                    break;
                }
                case c: {
                    gameProfile = new GameProfile(em2.g(), (String)null);
                    n3 = em2.e();
                    break;
                }
                case d: {
                    gameProfile = new GameProfile(em2.g(), (String)null);
                    if (!em2.readBoolean()) break;
                    eu2 = em2.d();
                    break;
                }
                case e: {
                    gameProfile = new GameProfile(em2.g(), (String)null);
                }
            }
            this.b.add(new b(gameProfile, n3, a2, eu2));
        }
    }

    public void b(em em2) {
        em2.a((Enum)this.a);
        em2.b(this.b.size());
        for (b b2 : this.b) {
            switch (this.a) {
                case a: {
                    em2.a(b2.a().getId());
                    em2.a(b2.a().getName());
                    em2.b(b2.a().getProperties().size());
                    for (Property property : b2.a().getProperties().values()) {
                        em2.a(property.getName());
                        em2.a(property.getValue());
                        if (property.hasSignature()) {
                            em2.writeBoolean(true);
                            em2.a(property.getSignature());
                            continue;
                        }
                        em2.writeBoolean(false);
                    }
                    em2.b(b2.c().a());
                    em2.b(b2.b());
                    if (b2.d() == null) {
                        em2.writeBoolean(false);
                        break;
                    }
                    em2.writeBoolean(true);
                    em2.a(b2.d());
                    break;
                }
                case b: {
                    em2.a(b2.a().getId());
                    em2.b(b2.c().a());
                    break;
                }
                case c: {
                    em2.a(b2.a().getId());
                    em2.b(b2.b());
                    break;
                }
                case d: {
                    em2.a(b2.a().getId());
                    if (b2.d() == null) {
                        em2.writeBoolean(false);
                        break;
                    }
                    em2.writeBoolean(true);
                    em2.a(b2.d());
                    break;
                }
                case e: {
                    em2.a(b2.a().getId());
                }
            }
        }
    }

    public void a(fj fj2) {
        fj2.a(this);
    }

    public List<b> a() {
        return this.b;
    }

    public a b() {
        return this.a;
    }

    public String toString() {
        return Objects.toStringHelper((Object)this).add("action", (Object)this.a).add("entries", this.b).toString();
    }

    public static class b {
        private final int b;
        private final adp.a c;
        private final GameProfile d;
        private final eu e;

        public b(GameProfile gameProfile, int n2, adp.a a2, eu eu2) {
            this.d = gameProfile;
            this.b = n2;
            this.c = a2;
            this.e = eu2;
        }

        public GameProfile a() {
            return this.d;
        }

        public int b() {
            return this.b;
        }

        public adp.a c() {
            return this.c;
        }

        public eu d() {
            return this.e;
        }

        public String toString() {
            return Objects.toStringHelper((Object)this).add("latency", this.b).add("gameMode", (Object)this.c).add("profile", (Object)this.d).add("displayName", this.e == null ? null : eu.a.a(this.e)).toString();
        }
    }

    public static enum a {
        a,
        b,
        c,
        d,
        e;

    }
}

