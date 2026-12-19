/*
 * Decompiled with CFR 0.152.
 */
public class ang {
    public static a a(dn dn2) {
        int n2 = dn2.f("xPos");
        cfr_renamed_1 = dn2.f("zPos");
        a cfr_renamed_0 = new a(n2, cfr_renamed_1);
        cfr_renamed_0.g = dn2.k("Blocks");
        cfr_renamed_0.f = new ana(dn2.k("Data"), 7);
        cfr_renamed_0.e = new ana(dn2.k("SkyLight"), 7);
        cfr_renamed_0.d = new ana(dn2.k("BlockLight"), 7);
        cfr_renamed_0.c = dn2.k("HeightMap");
        cfr_renamed_0.b = dn2.n("TerrainPopulated");
        cfr_renamed_0.h = dn2.c("Entities", 10);
        cfr_renamed_0.i = dn2.c("TileEntities", 10);
        cfr_renamed_0.j = dn2.c("TileTicks", 10);
        try {
            cfr_renamed_0.a = dn2.g("LastUpdate");
        }
        catch (ClassCastException cfr_renamed_2) {
            cfr_renamed_0.a = dn2.f("LastUpdate");
        }
        return cfr_renamed_0;
    }

    public static void a(a a2, dn dn22, aec aec2) {
        int n2;
        dn dn22;
        dn22.a("xPos", a2.k);
        dn22.a("zPos", a2.l);
        dn22.a("LastUpdate", a2.a);
        int[] nArray = new int[a2.c.length];
        for (int i2 = 0; i2 < a2.c.length; ++i2) {
            nArray[i2] = a2.c[i2];
        }
        dn22.a("HeightMap", nArray);
        dn22.a("TerrainPopulated", a2.b);
        du cfr_renamed_0 = new du();
        for (int i3 = 0; i3 < 8; ++i3) {
            boolean bl2 = true;
            for (n2 = 0; n2 < 16 && bl2; ++n2) {
                block3: for (cfr_renamed_1 = 0; cfr_renamed_1 < 16 && bl2; ++cfr_renamed_1) {
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                        cfr_renamed_1 = n2 << 11 | cfr_renamed_1 << 7 | cfr_renamed_1 + (i3 << 4);
                        i4 = a2.g[cfr_renamed_1];
                        if (i4 == 0) continue;
                        bl2 = false;
                        continue block3;
                    }
                }
            }
            if (bl2) continue;
            byte[] cfr_renamed_2 = new byte[4096];
            amw cfr_renamed_4 = new amw();
            amw cfr_renamed_5 = new amw();
            amw cfr_renamed_6 = new amw();
            for (int i4 = 0; i4 < 16; ++i4) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                        cfr_renamed_1 = i4 << 11 | cfr_renamed_1 << 7 | cfr_renamed_1 + (i3 << 4);
                        byte by = a2.g[cfr_renamed_1];
                        cfr_renamed_2[cfr_renamed_1 << 8 | cfr_renamed_1 << 4 | i4] = (byte)(by & 0xFF);
                        cfr_renamed_4.a(i4, cfr_renamed_1, cfr_renamed_1, a2.f.a(i4, cfr_renamed_1 + (i3 << 4), cfr_renamed_1));
                        cfr_renamed_5.a(i4, cfr_renamed_1, cfr_renamed_1, a2.e.a(i4, cfr_renamed_1 + (i3 << 4), cfr_renamed_1));
                        cfr_renamed_6.a(i4, cfr_renamed_1, cfr_renamed_1, a2.d.a(i4, cfr_renamed_1 + (i3 << 4), cfr_renamed_1));
                    }
                }
            }
            dn dn3 = new dn();
            dn3.a("Y", (byte)(i3 & 0xFF));
            dn3.a("Blocks", cfr_renamed_2);
            dn3.a("Data", cfr_renamed_4.a());
            dn3.a("SkyLight", cfr_renamed_5.a());
            dn3.a("BlockLight", cfr_renamed_6.a());
            cfr_renamed_0.a(dn3);
        }
        dn22.a("Sections", cfr_renamed_0);
        byte[] cfr_renamed_7 = new byte[256];
        cj.a cfr_renamed_8 = new cj.a();
        for (n2 = 0; n2 < 16; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                cfr_renamed_8.c(a2.k << 4 | n2, 0, a2.l << 4 | cfr_renamed_1);
                cfr_renamed_7[cfr_renamed_1 << 4 | n2] = (byte)(aec2.a((cj)cfr_renamed_8, (ady)ady.ad).az & 0xFF);
            }
        }
        dn22.a("Biomes", cfr_renamed_7);
        dn22.a("Entities", a2.h);
        dn22.a("TileEntities", a2.i);
        if (a2.j != null) {
            dn22.a("TileTicks", a2.j);
        }
    }

    public static class a {
        public long a;
        public boolean b;
        public byte[] c;
        public ana d;
        public ana e;
        public ana f;
        public byte[] g;
        public du h;
        public du i;
        public du j;
        public final int k;
        public final int l;

        public a(int n2, int n3) {
            this.k = n2;
            this.l = n3;
        }
    }
}

