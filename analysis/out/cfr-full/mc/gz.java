/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.Property
 */
import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.io.IOException;
import java.util.List;

public class gz
implements ff<fj> {
    private a a;
    private final List<b> b = Lists.newArrayList();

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

    @Override
    public void a(em em22) throws IOException {
        this.a = em22.a(a.class);
        int n2 = em22.e();
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
            GameProfile cfr_renamed_5 = null;
            int cfr_renamed_0 = 0;
            adp.a cfr_renamed_2 = null;
            eu cfr_renamed_4 = null;
            switch (this.a) {
                case a: {
                    em em22;
                    cfr_renamed_5 = new GameProfile(em22.g(), em22.c(16));
                    int n3 = em22.e();
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < n3; ++cfr_renamed_1) {
                        String string = em22.c(Short.MAX_VALUE);
                        cfr_renamed_1 = em22.c(Short.MAX_VALUE);
                        if (em22.readBoolean()) {
                            cfr_renamed_5.getProperties().put((Object)string, (Object)new Property(string, cfr_renamed_1, em22.c(Short.MAX_VALUE)));
                            continue;
                        }
                        cfr_renamed_5.getProperties().put((Object)string, (Object)new Property(string, cfr_renamed_1));
                    }
                    cfr_renamed_2 = adp.a.a(em22.e());
                    cfr_renamed_0 = em22.e();
                    if (!em22.readBoolean()) break;
                    cfr_renamed_4 = em22.d();
                    break;
                }
                case b: {
                    em em22;
                    cfr_renamed_5 = new GameProfile(em22.g(), null);
                    cfr_renamed_2 = adp.a.a(em22.e());
                    break;
                }
                case c: {
                    cfr_renamed_5 = new GameProfile(em22.g(), null);
                    cfr_renamed_0 = em22.e();
                    break;
                }
                case d: {
                    cfr_renamed_5 = new GameProfile(em22.g(), null);
                    if (!em22.readBoolean()) break;
                    cfr_renamed_4 = em22.d();
                    break;
                }
                case e: {
                    cfr_renamed_5 = new GameProfile(em22.g(), null);
                }
            }
            this.b.add(new b(cfr_renamed_5, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4));
        }
    }

    @Override
    public void b(em em22) throws IOException {
        em22.a(this.a);
        em22.b(this.b.size());
        for (b b2 : this.b) {
            switch (this.a) {
                case a: {
                    em em22;
                    em22.a(b2.a().getId());
                    em22.a(b2.a().getName());
                    em22.b(b2.a().getProperties().size());
                    for (Property property : b2.a().getProperties().values()) {
                        em22.a(property.getName());
                        em22.a(property.getValue());
                        if (property.hasSignature()) {
                            em22.writeBoolean(true);
                            em22.a(property.getSignature());
                            continue;
                        }
                        em22.writeBoolean(false);
                    }
                    em22.b(b2.c().a());
                    em22.b(b2.b());
                    if (b2.d() == null) {
                        em22.writeBoolean(false);
                        break;
                    }
                    em22.writeBoolean(true);
                    em22.a(b2.d());
                    break;
                }
                case b: {
                    em em22;
                    em22.a(b2.a().getId());
                    em22.b(b2.c().a());
                    break;
                }
                case c: {
                    em em22;
                    em22.a(b2.a().getId());
                    em22.b(b2.b());
                    break;
                }
                case d: {
                    em em22;
                    em22.a(b2.a().getId());
                    if (b2.d() == null) {
                        em22.writeBoolean(false);
                        break;
                    }
                    em22.writeBoolean(true);
                    em22.a(b2.d());
                    break;
                }
                case e: {
                    em em22;
                    em22.a(b2.a().getId());
                }
            }
        }
    }

    @Override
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

    public class b {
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

