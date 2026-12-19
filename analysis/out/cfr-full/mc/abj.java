/*
 * Decompiled with CFR 0.152.
 */
public class abj {
    void a(abt abt22) {
        abt abt22;
        for (zd zd2 : zd.values()) {
            abt22.a(new zx(zy.cE, 1, zd2.b()), "###", "###", " | ", Character.valueOf('#'), new zx(afi.L, 1, zd2.a()), Character.valueOf('|'), zy.y);
        }
        abt22.a(new b());
        abt22.a(new a());
    }

    static class a
    implements abs {
        private a() {
        }

        @Override
        public boolean a(xp xp2, adm adm2) {
            boolean cfr_renamed_0 = false;
            for (int i2 = 0; i2 < xp2.o_(); ++i2) {
                zx zx2 = xp2.a(i2);
                if (zx2 == null || zx2.b() != zy.cE) continue;
                if (cfr_renamed_0) {
                    return false;
                }
                if (aku.c(zx2) >= 6) {
                    return false;
                }
                cfr_renamed_0 = true;
            }
            if (!cfr_renamed_0) {
                return false;
            }
            return this.c(xp2) != null;
        }

        @Override
        public zx a(xp xp2) {
            aku.a a2;
            zx zx2 = null;
            for (int i2 = 0; i2 < xp2.o_(); ++i2) {
                zx zx3 = xp2.a(i2);
                if (zx3 == null || zx3.b() != zy.cE) continue;
                zx2 = zx3.k();
                zx2.b = 1;
                break;
            }
            if ((a2 = this.c(xp2)) != null) {
                Object cfr_renamed_2;
                int cfr_renamed_0 = 0;
                for (cfr_renamed_1 = 0; cfr_renamed_1 < xp2.o_(); ++cfr_renamed_1) {
                    cfr_renamed_2 = xp2.a(cfr_renamed_1);
                    if (cfr_renamed_2 == null || ((zx)cfr_renamed_2).b() != zy.aW) continue;
                    cfr_renamed_0 = ((zx)cfr_renamed_2).i();
                    break;
                }
                dn dn2 = zx2.a("BlockEntityTag", true);
                cfr_renamed_2 = null;
                if (dn2.b("Patterns", 9)) {
                    cfr_renamed_2 = dn2.c("Patterns", 10);
                } else {
                    cfr_renamed_2 = new du();
                    dn2.a("Patterns", (eb)cfr_renamed_2);
                }
                cfr_renamed_1 = new dn();
                cfr_renamed_1.a("Pattern", a2.b());
                cfr_renamed_1.a("Color", cfr_renamed_0);
                ((du)cfr_renamed_2).a(cfr_renamed_1);
            }
            return zx2;
        }

        @Override
        public int a() {
            return 10;
        }

        @Override
        public zx b() {
            return null;
        }

        @Override
        public zx[] b(xp xp2) {
            zx[] zxArray = new zx[xp2.o_()];
            for (int i2 = 0; i2 < zxArray.length; ++i2) {
                zx zx2 = xp2.a(i2);
                if (zx2 == null || !zx2.b().r()) continue;
                zxArray[i2] = new zx(zx2.b().q());
            }
            return zxArray;
        }

        private aku.a c(xp xp2) {
            for (aku.a a2 : aku.a.values()) {
                if (!a2.d()) continue;
                boolean cfr_renamed_0 = true;
                if (a2.e()) {
                    int n2 = 0;
                    n3 = 0;
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < xp2.o_() && cfr_renamed_0; ++cfr_renamed_1) {
                        zx zx2 = xp2.a(cfr_renamed_1);
                        if (zx2 == null || zx2.b() == zy.cE) continue;
                        if (zx2.b() == zy.aW) {
                            if (n3 != 0) {
                                cfr_renamed_0 = false;
                                break;
                            }
                            int n3 = 1;
                            continue;
                        }
                        if (n2 == 0 && zx2.a(a2.f())) {
                            n2 = 1;
                            continue;
                        }
                        cfr_renamed_0 = false;
                        break;
                    }
                    if (n2 == 0) {
                        cfr_renamed_0 = false;
                    }
                } else if (xp2.o_() == a2.c().length * a2.c()[0].length()) {
                    n2 = -1;
                    for (n3 = 0; n3 < xp2.o_() && cfr_renamed_0; ++n3) {
                        cfr_renamed_1 = n3 / 3;
                        cfr_renamed_1 = n3 % 3;
                        zx cfr_renamed_2 = xp2.a(n3);
                        if (cfr_renamed_2 == null || cfr_renamed_2.b() == zy.cE) {
                            if (a2.c()[cfr_renamed_1].charAt(cfr_renamed_1) == ' ') continue;
                            cfr_renamed_0 = false;
                            break;
                        }
                        if (cfr_renamed_2.b() != zy.aW) {
                            cfr_renamed_0 = false;
                            break;
                        }
                        if (n2 != -1 && n2 != cfr_renamed_2.i()) {
                            cfr_renamed_0 = false;
                            break;
                        }
                        if (a2.c()[cfr_renamed_1].charAt(cfr_renamed_1) == ' ') {
                            cfr_renamed_0 = false;
                            break;
                        }
                        n2 = cfr_renamed_2.i();
                    }
                } else {
                    cfr_renamed_0 = false;
                }
                if (!cfr_renamed_0) continue;
                return a2;
            }
            return null;
        }
    }

    static class b
    implements abs {
        private b() {
        }

        @Override
        public boolean a(xp xp2, adm adm2) {
            zx zx2 = null;
            cfr_renamed_1 = null;
            for (int i2 = 0; i2 < xp2.o_(); ++i2) {
                zx zx3 = xp2.a(i2);
                if (zx3 == null) continue;
                if (zx3.b() != zy.cE) {
                    return false;
                }
                if (zx2 != null && cfr_renamed_1 != null) {
                    return false;
                }
                int cfr_renamed_0 = aku.b(zx3);
                boolean bl2 = cfr_renamed_1 = aku.c(zx3) > 0;
                if (zx2 != null) {
                    if (cfr_renamed_1) {
                        return false;
                    }
                    if (cfr_renamed_0 != aku.b(zx2)) {
                        return false;
                    }
                    cfr_renamed_1 = zx3;
                    continue;
                }
                if (cfr_renamed_1 != null) {
                    if (!cfr_renamed_1) {
                        return false;
                    }
                    if (cfr_renamed_0 != aku.b(cfr_renamed_1)) {
                        return false;
                    }
                    zx2 = zx3;
                    continue;
                }
                if (cfr_renamed_1) {
                    zx2 = zx3;
                    continue;
                }
                cfr_renamed_1 = zx3;
            }
            return zx2 != null && cfr_renamed_1 != null;
        }

        @Override
        public zx a(xp xp2) {
            for (int i2 = 0; i2 < xp2.o_(); ++i2) {
                zx zx2 = xp2.a(i2);
                if (zx2 == null || aku.c(zx2) <= 0) continue;
                cfr_renamed_1 = zx2.k();
                cfr_renamed_1.b = 1;
                return cfr_renamed_1;
            }
            return null;
        }

        @Override
        public int a() {
            return 2;
        }

        @Override
        public zx b() {
            return null;
        }

        @Override
        public zx[] b(xp xp2) {
            zx[] zxArray = new zx[xp2.o_()];
            for (int i2 = 0; i2 < zxArray.length; ++i2) {
                zx zx2 = xp2.a(i2);
                if (zx2 == null) continue;
                if (zx2.b().r()) {
                    zxArray[i2] = new zx(zx2.b().q());
                    continue;
                }
                if (!zx2.n() || aku.c(zx2) <= 0) continue;
                zxArray[i2] = zx2.k();
                zxArray[i2].b = 1;
            }
            return zxArray;
        }
    }
}

