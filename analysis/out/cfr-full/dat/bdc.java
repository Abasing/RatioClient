/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adp$a
 *  bmz
 *  com.google.common.base.Objects
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 *  jy
 *  org.apache.commons.lang3.mutable.MutableInt
 */
import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.util.UUID;
import net.badlion.a.R;
import net.badlion.a.afn;
import net.badlion.a.cK;
import net.badlion.a.db;
import net.badlion.clientcommon.util.an;
import net.badlion.clientcommon.util.ao;
import org.apache.commons.lang3.mutable.MutableInt;

public class bdc {
    private final GameProfile a;
    private adp.a b;
    private int c;
    private boolean d = false;
    private jy e;
    private jy f;
    private String g;
    private eu h;
    private int i = 0;
    private int j = 0;
    private long k = 0L;
    private long l = 0L;
    private long m = 0L;
    public final MutableInt renderStringId = new MutableInt(-1);
    public final MutableInt renderStringIdPing = new MutableInt(-1);
    private final an displayNameCache = new an();
    private final ao<eu> cache = cK.eP();
    private String rawName;

    public bdc(GameProfile gameProfile) {
        this.a = gameProfile;
    }

    public bdc(gz.b b2) {
        this.a = b2.a();
        this.b = b2.c();
        this.c = b2.b();
        this.h = b2.d();
        this.cache.set(this.h);
    }

    public GameProfile a() {
        return this.a;
    }

    public adp.a b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    protected void a(adp.a a2) {
        this.b = a2;
    }

    protected void a(int n2) {
        this.c = n2;
    }

    public boolean e() {
        return this.e != null;
    }

    public String f() {
        String string = R.getPlayerSkinType(this.a.getId());
        if (string != null) {
            return string;
        }
        return this.g == null ? bmz.b((UUID)this.a.getId()) : this.g;
    }

    public jy g() {
        this.j();
        jy jy2 = R.getPlayerSkin(this.a.getId());
        if (jy2 != null) {
            return jy2;
        }
        return (jy)Objects.firstNonNull((Object)this.e, (Object)bmz.a((UUID)this.a.getId()));
    }

    public jy h() {
        jy jy2 = R.getPlayerLocationCape(this.a.getId());
        if (jy2 != null) {
            return jy2;
        }
        if (this.f == null) {
            this.j();
        }
        return this.f;
    }

    public aul i() {
        return ave.A().f.Z().h(this.a().getName());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void j() {
        bdc bdc2 = this;
        synchronized (bdc2) {
            if (!this.d) {
                this.d = true;
                db.getInstance().eY().J(this.a.getId());
                ave.A().ab().a(this.a, new bnp.a(){

                    @Override
                    public void a(MinecraftProfileTexture.Type type, jy jy2, MinecraftProfileTexture minecraftProfileTexture) {
                        switch (type) {
                            case SKIN: {
                                bdc.this.e = jy2;
                                bdc.this.g = minecraftProfileTexture.getMetadata("model");
                                if (bdc.this.g != null) break;
                                bdc.this.g = "default";
                                break;
                            }
                            case CAPE: {
                                bdc.this.f = jy2;
                            }
                        }
                    }
                }, true);
            }
        }
    }

    public void a(eu eu2) {
        this.h = eu2;
        this.cache.set(eu2);
    }

    public eu k() {
        return this.h;
    }

    public int l() {
        return this.i;
    }

    public void b(int n2) {
        this.i = n2;
    }

    public int m() {
        return this.j;
    }

    public void c(int n2) {
        this.j = n2;
    }

    public long n() {
        return this.k;
    }

    public void a(long l2) {
        this.k = l2;
    }

    public long o() {
        return this.l;
    }

    public void b(long l2) {
        this.l = l2;
    }

    public long p() {
        return this.m;
    }

    public void c(long l2) {
        this.m = l2;
    }

    public String getPlayerName() {
        String string;
        String string2;
        eu eu2;
        ao<eu> ao2 = this.cache;
        if (ao2.bBi()) {
            this.displayNameCache.invalidate();
        }
        if ((eu2 = ao2.bBg()) != null) {
            return ao2.bBk();
        }
        an an2 = this.displayNameCache;
        aul aul2 = this.i();
        if (aul2 == null) {
            string2 = null;
            string = null;
        } else {
            string2 = aul2.e();
            string = aul2.f();
        }
        if (an2.a((Object)aul2, string2, string)) {
            this.rawName = afn.nickManager.apply(aul.a(aul2, this.a().getName()));
        }
        return this.rawName;
    }
}

