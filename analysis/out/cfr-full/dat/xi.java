/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  ns
 *  og
 *  wm
 *  xn
 *  xy
 *  yj
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.badlion.a.Va;
import net.badlion.a.aOC;

public abstract class xi {
    public List<zx> b = Lists.newArrayList();
    public List<yg> c = Lists.newArrayList();
    public int d;
    private short a;
    private int f = -1;
    private int g;
    private final Set<yg> h = Sets.newHashSet();
    protected List<xn> e = Lists.newArrayList();
    private Set<wn> i = Sets.newHashSet();
    protected Va badlionContainer;

    protected yg a(yg yg2) {
        yg2.e = this.c.size();
        this.c.add(yg2);
        this.b.add(null);
        return yg2;
    }

    public void a(xn xn2) {
        if (this.e.contains(xn2)) {
            throw new IllegalArgumentException("Listener already listening");
        }
        this.e.add(xn2);
        xn2.a(this, this.a());
        this.b();
    }

    public void b(xn xn2) {
        this.e.remove(xn2);
    }

    public List<zx> a() {
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = 0; i2 < this.c.size(); ++i2) {
            arrayList.add(this.c.get(i2).d());
        }
        return arrayList;
    }

    public void b() {
        for (int i2 = 0; i2 < this.c.size(); ++i2) {
            zx zx2 = this.c.get(i2).d();
            zx zx3 = this.b.get(i2);
            if (zx.b(zx3, zx2)) continue;
            zx3 = zx2 == null ? null : zx2.k();
            this.b.set(i2, zx3);
            for (int i3 = 0; i3 < this.e.size(); ++i3) {
                this.e.get(i3).a(this, i2, zx3);
            }
        }
    }

    public boolean a(wn wn2, int n2) {
        return false;
    }

    public yg a(og og2, int n2) {
        for (int i2 = 0; i2 < this.c.size(); ++i2) {
            yg yg2 = this.c.get(i2);
            if (!yg2.a(og2, n2)) continue;
            return yg2;
        }
        return null;
    }

    public yg a(int n2) {
        return this.getSafeSlot(n2);
    }

    public zx b(wn wn2, int n2) {
        yg yg2 = this.getSafeSlot(n2);
        return yg2 != null ? yg2.d() : null;
    }

    public zx a(int n2, int n3, int n4, wn wn2) {
        zx zx2 = null;
        wm wm2 = wn2.bi;
        if (n4 == 5) {
            int n5 = this.g;
            this.g = xi.c(n3);
            if ((n5 != 1 || this.g != 2) && n5 != this.g) {
                this.d();
            } else if (wm2.p() == null) {
                this.d();
            } else if (this.g == 0) {
                this.f = xi.b(n3);
                if (xi.a(this.f, wn2)) {
                    this.g = 1;
                    this.h.clear();
                } else {
                    this.d();
                }
            } else if (this.g == 1) {
                yg yg2 = this.getSafeSlot(n2);
                if (yg2 != null && xi.a(yg2, wm2.p(), true) && yg2.a(wm2.p()) && wm2.p().b > this.h.size() && this.b(yg2)) {
                    this.h.add(yg2);
                }
            } else if (this.g == 2) {
                if (!this.h.isEmpty()) {
                    zx zx3 = wm2.p().k();
                    int n6 = wm2.p().b;
                    for (yg yg3 : this.h) {
                        if (yg3 == null || !xi.a(yg3, wm2.p(), true) || !yg3.a(wm2.p()) || wm2.p().b < this.h.size() || !this.b(yg3)) continue;
                        zx zx4 = zx3.k();
                        int n7 = yg3.e() ? yg3.d().b : 0;
                        xi.a(this.h, this.f, zx4, n7);
                        if (zx4.b > zx4.c()) {
                            zx4.b = zx4.c();
                        }
                        if (zx4.b > yg3.b(zx4)) {
                            zx4.b = yg3.b(zx4);
                        }
                        n6 -= zx4.b - n7;
                        yg3.d(zx4);
                    }
                    zx3.b = n6;
                    if (zx3.b <= 0) {
                        zx3 = null;
                    }
                    wm2.b(zx3);
                }
                this.d();
            } else {
                this.d();
            }
        } else if (this.g != 0) {
            this.d();
        } else if (!(n4 != 0 && n4 != 1 || n3 != 0 && n3 != 1)) {
            if (n2 == -999) {
                if (wm2.p() != null) {
                    if (n3 == 0) {
                        wn2.a(wm2.p(), true);
                        wm2.b((zx)null);
                    }
                    if (n3 == 1) {
                        wn2.a(wm2.p().a(1), true);
                        if (wm2.p().b == 0) {
                            wm2.b((zx)null);
                        }
                    }
                }
            } else if (n4 == 1) {
                zx zx5;
                if (n2 < 0) {
                    return null;
                }
                yg yg4 = this.getSafeSlot(n2);
                if (yg4 != null && yg4.a(wn2) && (zx5 = this.b(wn2, n2)) != null) {
                    zw zw2 = zx5.b();
                    zx2 = zx5.k();
                    if (yg4.d() != null && yg4.d().b() == zw2) {
                        this.a(n2, n3, true, wn2);
                    }
                }
            } else {
                if (n2 < 0) {
                    return null;
                }
                yg yg5 = this.getSafeSlot(n2);
                if (yg5 != null) {
                    zx zx6 = yg5.d();
                    zx zx7 = wm2.p();
                    if (zx6 != null) {
                        zx2 = zx6.k();
                    }
                    if (zx6 == null) {
                        if (zx7 != null && yg5.a(zx7)) {
                            int n8;
                            int n9 = n8 = n3 == 0 ? zx7.b : 1;
                            if (n8 > yg5.b(zx7)) {
                                n8 = yg5.b(zx7);
                            }
                            if (zx7.b >= n8) {
                                yg5.d(zx7.a(n8));
                            }
                            if (zx7.b == 0) {
                                wm2.b((zx)null);
                            }
                        }
                    } else if (yg5.a(wn2)) {
                        int n10;
                        if (zx7 == null) {
                            int n11 = n3 == 0 ? zx6.b : (zx6.b + 1) / 2;
                            zx zx8 = yg5.a(n11);
                            wm2.b(zx8);
                            if (zx6.b == 0) {
                                yg5.d(null);
                            }
                            yg5.a(wn2, wm2.p());
                        } else if (yg5.a(zx7)) {
                            if (zx6.b() == zx7.b() && zx6.i() == zx7.i() && zx.a(zx6, zx7)) {
                                int n12;
                                int n13 = n12 = n3 == 0 ? zx7.b : 1;
                                if (n12 > yg5.b(zx7) - zx6.b) {
                                    n12 = yg5.b(zx7) - zx6.b;
                                }
                                if (n12 > zx7.c() - zx6.b) {
                                    n12 = zx7.c() - zx6.b;
                                }
                                zx7.a(n12);
                                if (zx7.b == 0) {
                                    wm2.b((zx)null);
                                }
                                zx6.b += n12;
                            } else if (zx7.b <= yg5.b(zx7)) {
                                yg5.d(zx7);
                                wm2.b(zx6);
                            }
                        } else if (zx6.b() == zx7.b() && zx7.c() > 1 && (!zx6.f() || zx6.i() == zx7.i()) && zx.a(zx6, zx7) && (n10 = zx6.b) > 0 && n10 + zx7.b <= zx7.c()) {
                            zx7.b += n10;
                            zx6 = yg5.a(n10);
                            if (zx6.b == 0) {
                                yg5.d(null);
                            }
                            yg5.a(wn2, wm2.p());
                        }
                    }
                    yg5.f();
                }
            }
        } else if (n4 == 2 && n3 >= 0 && n3 < 9) {
            yg yg6 = this.getSafeSlot(n2);
            if (yg6 != null && yg6.a(wn2)) {
                zx zx9 = wm2.a(n3);
                boolean bl2 = zx9 == null || yg6.d == wm2 && yg6.a(zx9);
                int n14 = -1;
                if (!bl2) {
                    n14 = wm2.j();
                    bl2 |= n14 > -1;
                }
                if (yg6.e() && bl2) {
                    zx zx10 = yg6.d();
                    wm2.a(n3, zx10.k());
                    if (!(yg6.d == wm2 && yg6.a(zx9) || zx9 == null)) {
                        if (n14 > -1) {
                            wm2.a(zx9);
                            yg6.a(zx10.b);
                            yg6.d(null);
                            yg6.a(wn2, zx10);
                        }
                    } else {
                        yg6.a(zx10.b);
                        yg6.d(zx9);
                        yg6.a(wn2, zx10);
                    }
                } else if (!yg6.e() && zx9 != null && yg6.a(zx9)) {
                    wm2.a(n3, (zx)null);
                    yg6.d(zx9);
                }
            }
        } else if (n4 == 3 && wn2.bA.d && wm2.p() == null && n2 >= 0) {
            yg yg7 = this.getSafeSlot(n2);
            if (yg7 != null && yg7.e()) {
                zx zx11 = yg7.d().k();
                zx11.b = zx11.c();
                wm2.b(zx11);
            }
        } else if (n4 == 4 && wm2.p() == null && n2 >= 0) {
            yg yg8 = this.getSafeSlot(n2);
            if (yg8 != null && yg8.e() && yg8.a(wn2)) {
                zx zx12 = yg8.a(n3 == 0 ? 1 : yg8.d().b);
                yg8.a(wn2, zx12);
                wn2.a(zx12, true);
            }
        } else if (n4 == 6 && n2 >= 0) {
            yg yg9 = this.getSafeSlot(n2);
            zx zx13 = wm2.p();
            if (!(zx13 == null || yg9 != null && yg9.e() && yg9.a(wn2))) {
                int n15 = n3 == 0 ? 0 : this.c.size() - 1;
                int n16 = n3 == 0 ? 1 : -1;
                for (int i2 = 0; i2 < 2; ++i2) {
                    for (int i3 = n15; i3 >= 0 && i3 < this.c.size() && zx13.b < zx13.c(); i3 += n16) {
                        yg yg10 = this.c.get(i3);
                        if (!yg10.e() || !xi.a(yg10, zx13, true) || !yg10.a(wn2) || !this.a(zx13, yg10) || i2 == 0 && yg10.d().b == yg10.d().c()) continue;
                        int n17 = Math.min(zx13.c() - zx13.b, yg10.d().b);
                        zx zx14 = yg10.a(n17);
                        zx13.b += n17;
                        if (zx14.b <= 0) {
                            yg10.d(null);
                        }
                        yg10.a(wn2, zx14);
                    }
                }
            }
            this.b();
        }
        return zx2;
    }

    public boolean a(zx zx2, yg yg2) {
        return true;
    }

    protected void a(int n2, int n3, boolean bl2, wn wn2) {
        this.a(n2, n3, 1, wn2);
    }

    public void b(wn wn2) {
        wm wm2 = wn2.bi;
        if (wm2.p() != null) {
            wn2.a(wm2.p(), false);
            wm2.b((zx)null);
        }
    }

    public void a(og og2) {
        this.b();
    }

    public void a(int n2, zx zx2) {
        yg yg2 = this.a(n2);
        if (yg2 != null) {
            if (this instanceof xy && n2 >= 5 && n2 <= 8 && yg2.e() && yg2.d().b() instanceof yj && zx2 == null && yg2.d().h() >= yg2.d().j()) {
                bew bew2 = ave.A().h;
                if (!bew2.bA.d) {
                    ((wn)bew2).a("random.break", 0.8f, 0.8f + bew2.o.s.nextFloat() * 0.4f);
                }
            }
            yg2.d(zx2);
        }
    }

    public void a(zx[] zxArray) {
        for (int i2 = 0; i2 < zxArray.length; ++i2) {
            this.a(i2).d(zxArray[i2]);
        }
    }

    public void b(int n2, int n3) {
    }

    public short a(wm wm2) {
        this.a = (short)(this.a + 1);
        return this.a;
    }

    public boolean c(wn wn2) {
        return !this.i.contains(wn2);
    }

    public void a(wn wn2, boolean bl2) {
        if (bl2) {
            this.i.remove(wn2);
        } else {
            this.i.add(wn2);
        }
    }

    public abstract boolean a(wn var1);

    protected boolean a(zx zx2, int n2, int n3, boolean bl2) {
        zx zx3;
        yg yg2;
        boolean bl3 = false;
        int n4 = n2;
        if (bl2) {
            n4 = n3 - 1;
        }
        if (zx2.d()) {
            while (zx2.b > 0 && (!bl2 && n4 < n3 || bl2 && n4 >= n2)) {
                yg2 = this.c.get(n4);
                zx3 = yg2.d();
                if (zx3 != null && zx3.b() == zx2.b() && (!zx2.f() || zx2.i() == zx3.i()) && zx.a(zx2, zx3)) {
                    int n5 = zx3.b + zx2.b;
                    if (n5 <= zx2.c()) {
                        zx2.b = 0;
                        zx3.b = n5;
                        yg2.f();
                        bl3 = true;
                    } else if (zx3.b < zx2.c()) {
                        zx2.b -= zx2.c() - zx3.b;
                        zx3.b = zx2.c();
                        yg2.f();
                        bl3 = true;
                    }
                }
                if (bl2) {
                    --n4;
                    continue;
                }
                ++n4;
            }
        }
        if (zx2.b > 0) {
            n4 = bl2 ? n3 - 1 : n2;
            while (!bl2 && n4 < n3 || bl2 && n4 >= n2) {
                yg2 = this.c.get(n4);
                zx3 = yg2.d();
                if (zx3 == null) {
                    yg2.d(zx2.k());
                    yg2.f();
                    zx2.b = 0;
                    bl3 = true;
                    break;
                }
                if (bl2) {
                    --n4;
                    continue;
                }
                ++n4;
            }
        }
        return bl3;
    }

    public static int b(int n2) {
        return n2 >> 2 & 3;
    }

    public static int c(int n2) {
        return n2 & 3;
    }

    public static int d(int n2, int n3) {
        return n2 & 3 | (n3 & 3) << 2;
    }

    public static boolean a(int n2, wn wn2) {
        return n2 == 0 ? true : (n2 == 1 ? true : n2 == 2 && wn2.bA.d);
    }

    protected void d() {
        this.g = 0;
        this.h.clear();
    }

    public static boolean a(yg yg2, zx zx2, boolean bl2) {
        boolean bl3;
        boolean bl4 = bl3 = yg2 == null || !yg2.e();
        if (yg2 != null && yg2.e() && zx2 != null && zx2.a(yg2.d()) && zx.a(yg2.d(), zx2)) {
            bl3 |= yg2.d().b + (bl2 ? 0 : zx2.b) <= zx2.c();
        }
        return bl3;
    }

    public static void a(Set<yg> set, int n2, zx zx2, int n3) {
        switch (n2) {
            case 0: {
                zx2.b = ns.d((float)((float)zx2.b / (float)set.size()));
                break;
            }
            case 1: {
                zx2.b = 1;
                break;
            }
            case 2: {
                zx2.b = zx2.b().j();
            }
        }
        zx2.b += n3;
    }

    public boolean b(yg yg2) {
        return true;
    }

    public static int a(akw akw2) {
        return akw2 instanceof og ? xi.b((og)akw2) : 0;
    }

    public static int b(og og2) {
        if (og2 == null) {
            return 0;
        }
        int n2 = 0;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < og2.o_(); ++i2) {
            zx zx2 = og2.a(i2);
            if (zx2 == null) continue;
            f2 += (float)zx2.b / (float)Math.min(og2.q_(), zx2.c());
            ++n2;
        }
        return ns.d((float)((f2 /= (float)og2.o_()) * 14.0f)) + (n2 > 0 ? 1 : 0);
    }

    private yg getSafeSlot(int n2) {
        if (n2 < 0 || n2 >= this.c.size()) {
            return null;
        }
        return this.c.get(n2);
    }

    public Va getBadlionContainer() {
        if (this.badlionContainer == null) {
            this.badlionContainer = new aOC(this);
        }
        return this.badlionContainer;
    }
}

