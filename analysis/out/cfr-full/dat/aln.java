/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bz
 *  cj
 *  com.google.gson.JsonParseException
 *  et
 *  et$a
 *  ev
 *  ez
 *  ff
 *  hw
 *  m
 *  n
 *  n$a
 *  net.minecraft.server.MinecraftServer
 *  org.apache.commons.lang3.mutable.MutableInt
 */
import com.google.gson.JsonParseException;
import java.util.List;
import net.badlion.clientcommon.util.bQ;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.mutable.MutableInt;

public class aln
extends akw {
    public final eu[] a = new eu[]{new fa(""), new fa(""), new fa(""), new fa("")};
    public int f = -1;
    private boolean g = true;
    private wn h;
    private final n i = new n();
    public final List<MutableInt> renderIdList = bQ.iB(4);
    public final String[] formattedText = new String[4];
    public final String[] unformattedText = new String[4];

    @Override
    public void b(dn dn2) {
        super.b(dn2);
        for (int i2 = 0; i2 < 4; ++i2) {
            String string = eu.a.a(this.a[i2]);
            dn2.a("Text" + (i2 + 1), string);
        }
        this.i.b(dn2);
    }

    @Override
    public void a(dn dn2) {
        int n2;
        this.g = false;
        super.a(dn2);
        m m2 = new m(){

            public String e_() {
                return "Sign";
            }

            public eu f_() {
                return new fa(this.e_());
            }

            public void a(eu eu2) {
            }

            public boolean a(int n2, String string) {
                return true;
            }

            public cj c() {
                return aln.this.c;
            }

            public aui d() {
                return new aui((double)aln.this.c.n() + 0.5, (double)aln.this.c.o() + 0.5, (double)aln.this.c.p() + 0.5);
            }

            public adm e() {
                return aln.this.b;
            }

            public pk f() {
                return null;
            }

            public boolean u_() {
                return false;
            }

            public void a(n.a a2, int n2) {
            }
        };
        for (n2 = 0; n2 < 4; ++n2) {
            String string = dn2.j("Text" + (n2 + 1));
            try {
                eu eu2 = eu.a.a(string);
                try {
                    this.a[n2] = ev.a((m)m2, (eu)eu2, (pk)null);
                }
                catch (bz bz2) {
                    this.a[n2] = eu2;
                }
                continue;
            }
            catch (JsonParseException jsonParseException) {
                this.a[n2] = new fa(string);
            }
        }
        this.i.a(dn2);
        for (n2 = 0; n2 < 4; ++n2) {
            this.formattedText[n2] = null;
            this.unformattedText[n2] = null;
        }
    }

    @Override
    public ff y_() {
        eu[] euArray = new eu[4];
        System.arraycopy(this.a, 0, euArray, 0, 4);
        return new hw(this.b, this.c, euArray);
    }

    @Override
    public boolean F() {
        return true;
    }

    public boolean b() {
        return this.g;
    }

    public void a(boolean bl2) {
        this.g = bl2;
        if (!bl2) {
            this.h = null;
        }
    }

    public void a(wn wn2) {
        this.h = wn2;
    }

    public wn c() {
        return this.h;
    }

    public boolean b(final wn wn2) {
        m m2 = new m(){

            public String e_() {
                return wn2.e_();
            }

            public eu f_() {
                return wn2.f_();
            }

            public void a(eu eu2) {
            }

            public boolean a(int n2, String string) {
                return n2 <= 2;
            }

            public cj c() {
                return aln.this.c;
            }

            public aui d() {
                return new aui((double)aln.this.c.n() + 0.5, (double)aln.this.c.o() + 0.5, (double)aln.this.c.p() + 0.5);
            }

            public adm e() {
                return wn2.e();
            }

            public pk f() {
                return wn2;
            }

            public boolean u_() {
                return false;
            }

            public void a(n.a a2, int n2) {
                aln.this.i.a((m)this, a2, n2);
            }
        };
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            et et2;
            ez ez2;
            ez ez3 = ez2 = this.a[i2] == null ? null : this.a[i2].b();
            if (ez2 == null || ez2.h() == null || (et2 = ez2.h()).a() != et.a.c) continue;
            MinecraftServer.N().P().a(m2, et2.b());
        }
        return true;
    }

    public n d() {
        return this.i;
    }
}

