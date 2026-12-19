public class ang {
   public static ang.a a(dn var0) {
      int ☃ = ☃.f("xPos");
      int ☃x = ☃.f("zPos");
      ang.a ☃xx = new ang.a(☃, ☃x);
      ☃xx.g = ☃.k("Blocks");
      ☃xx.f = new ana(☃.k("Data"), 7);
      ☃xx.e = new ana(☃.k("SkyLight"), 7);
      ☃xx.d = new ana(☃.k("BlockLight"), 7);
      ☃xx.c = ☃.k("HeightMap");
      ☃xx.b = ☃.n("TerrainPopulated");
      ☃xx.h = ☃.c("Entities", 10);
      ☃xx.i = ☃.c("TileEntities", 10);
      ☃xx.j = ☃.c("TileTicks", 10);

      try {
         ☃xx.a = ☃.g("LastUpdate");
      } catch (ClassCastException var5) {
         ☃xx.a = ☃.f("LastUpdate");
      }

      return ☃xx;
   }

   public static void a(ang.a var0, dn var1, aec var2) {
      ☃.a("xPos", ☃.k);
      ☃.a("zPos", ☃.l);
      ☃.a("LastUpdate", ☃.a);
      int[] ☃ = new int[☃.c.length];

      for (int ☃x = 0; ☃x < ☃.c.length; ☃x++) {
         ☃[☃x] = ☃.c[☃x];
      }

      ☃.a("HeightMap", ☃);
      ☃.a("TerrainPopulated", ☃.b);
      du ☃x = new du();

      for (int ☃xx = 0; ☃xx < 8; ☃xx++) {
         boolean ☃xxx = true;

         for (int ☃xxxx = 0; ☃xxxx < 16 && ☃xxx; ☃xxxx++) {
            for (int ☃xxxxx = 0; ☃xxxxx < 16 && ☃xxx; ☃xxxxx++) {
               for (int ☃xxxxxx = 0; ☃xxxxxx < 16; ☃xxxxxx++) {
                  int ☃xxxxxxx = ☃xxxx << 11 | ☃xxxxxx << 7 | ☃xxxxx + (☃xx << 4);
                  int ☃xxxxxxxx = ☃.g[☃xxxxxxx];
                  if (☃xxxxxxxx != 0) {
                     ☃xxx = false;
                     break;
                  }
               }
            }
         }

         if (!☃xxx) {
            byte[] ☃xxxx = new byte[4096];
            amw ☃xxxxx = new amw();
            amw ☃xxxxxxx = new amw();
            amw ☃xxxxxxxx = new amw();

            for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 16; ☃xxxxxxxxx++) {
               for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx < 16; ☃xxxxxxxxxx++) {
                  for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < 16; ☃xxxxxxxxxxx++) {
                     int ☃xxxxxxxxxxxx = ☃xxxxxxxxx << 11 | ☃xxxxxxxxxxx << 7 | ☃xxxxxxxxxx + (☃xx << 4);
                     int ☃xxxxxxxxxxxxx = ☃.g[☃xxxxxxxxxxxx];
                     ☃xxxx[☃xxxxxxxxxx << 8 | ☃xxxxxxxxxxx << 4 | ☃xxxxxxxxx] = (byte)(☃xxxxxxxxxxxxx & 0xFF);
                     ☃xxxxx.a(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃.f.a(☃xxxxxxxxx, ☃xxxxxxxxxx + (☃xx << 4), ☃xxxxxxxxxxx));
                     ☃xxxxxxx.a(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃.e.a(☃xxxxxxxxx, ☃xxxxxxxxxx + (☃xx << 4), ☃xxxxxxxxxxx));
                     ☃xxxxxxxx.a(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃.d.a(☃xxxxxxxxx, ☃xxxxxxxxxx + (☃xx << 4), ☃xxxxxxxxxxx));
                  }
               }
            }

            dn ☃xxxxxxxxx = new dn();
            ☃xxxxxxxxx.a("Y", (byte)(☃xx & 0xFF));
            ☃xxxxxxxxx.a("Blocks", ☃xxxx);
            ☃xxxxxxxxx.a("Data", ☃xxxxx.a());
            ☃xxxxxxxxx.a("SkyLight", ☃xxxxxxx.a());
            ☃xxxxxxxxx.a("BlockLight", ☃xxxxxxxx.a());
            ☃x.a(☃xxxxxxxxx);
         }
      }

      ☃.a("Sections", ☃x);
      byte[] ☃xx = new byte[256];
      cj.a ☃xxx = new cj.a();

      for (int ☃xxxx = 0; ☃xxxx < 16; ☃xxxx++) {
         for (int ☃xxxxx = 0; ☃xxxxx < 16; ☃xxxxx++) {
            ☃xxx.c(☃.k << 4 | ☃xxxx, 0, ☃.l << 4 | ☃xxxxx);
            ☃xx[☃xxxxx << 4 | ☃xxxx] = (byte)(☃.a(☃xxx, ady.ad).az & 0xFF);
         }
      }

      ☃.a("Biomes", ☃xx);
      ☃.a("Entities", ☃.h);
      ☃.a("TileEntities", ☃.i);
      if (☃.j != null) {
         ☃.a("TileTicks", ☃.j);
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

      public a(int var1, int var2) {
         this.k = ☃;
         this.l = ☃;
      }
   }
}
