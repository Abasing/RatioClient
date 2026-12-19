public class ang {
   public static ang.a a(dn var0) {
      int snowman = snowman.f("xPos");
      int snowmanx = snowman.f("zPos");
      ang.a snowmanxx = new ang.a(snowman, snowmanx);
      snowmanxx.g = snowman.k("Blocks");
      snowmanxx.f = new ana(snowman.k("Data"), 7);
      snowmanxx.e = new ana(snowman.k("SkyLight"), 7);
      snowmanxx.d = new ana(snowman.k("BlockLight"), 7);
      snowmanxx.c = snowman.k("HeightMap");
      snowmanxx.b = snowman.n("TerrainPopulated");
      snowmanxx.h = snowman.c("Entities", 10);
      snowmanxx.i = snowman.c("TileEntities", 10);
      snowmanxx.j = snowman.c("TileTicks", 10);

      try {
         snowmanxx.a = snowman.g("LastUpdate");
      } catch (ClassCastException var5) {
         snowmanxx.a = snowman.f("LastUpdate");
      }

      return snowmanxx;
   }

   public static void a(ang.a var0, dn var1, aec var2) {
      snowman.a("xPos", snowman.k);
      snowman.a("zPos", snowman.l);
      snowman.a("LastUpdate", snowman.a);
      int[] snowman = new int[snowman.c.length];

      for (int snowmanx = 0; snowmanx < snowman.c.length; snowmanx++) {
         snowman[snowmanx] = snowman.c[snowmanx];
      }

      snowman.a("HeightMap", snowman);
      snowman.a("TerrainPopulated", snowman.b);
      du snowmanx = new du();

      for (int snowmanxx = 0; snowmanxx < 8; snowmanxx++) {
         boolean snowmanxxx = true;

         for (int snowmanxxxx = 0; snowmanxxxx < 16 && snowmanxxx; snowmanxxxx++) {
            for (int snowmanxxxxx = 0; snowmanxxxxx < 16 && snowmanxxx; snowmanxxxxx++) {
               for (int snowmanxxxxxx = 0; snowmanxxxxxx < 16; snowmanxxxxxx++) {
                  int snowmanxxxxxxx = snowmanxxxx << 11 | snowmanxxxxxx << 7 | snowmanxxxxx + (snowmanxx << 4);
                  int snowmanxxxxxxxx = snowman.g[snowmanxxxxxxx];
                  if (snowmanxxxxxxxx != 0) {
                     snowmanxxx = false;
                     break;
                  }
               }
            }
         }

         if (!snowmanxxx) {
            byte[] snowmanxxxx = new byte[4096];
            amw snowmanxxxxx = new amw();
            amw snowmanxxxxxxx = new amw();
            amw snowmanxxxxxxxx = new amw();

            for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 16; snowmanxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx < 16; snowmanxxxxxxxxxx++) {
                  for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < 16; snowmanxxxxxxxxxxx++) {
                     int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxx << 11 | snowmanxxxxxxxxxxx << 7 | snowmanxxxxxxxxxx + (snowmanxx << 4);
                     int snowmanxxxxxxxxxxxxx = snowman.g[snowmanxxxxxxxxxxxx];
                     snowmanxxxx[snowmanxxxxxxxxxx << 8 | snowmanxxxxxxxxxxx << 4 | snowmanxxxxxxxxx] = (byte)(snowmanxxxxxxxxxxxxx & 0xFF);
                     snowmanxxxxx.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowman.f.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx + (snowmanxx << 4), snowmanxxxxxxxxxxx));
                     snowmanxxxxxxx.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowman.e.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx + (snowmanxx << 4), snowmanxxxxxxxxxxx));
                     snowmanxxxxxxxx.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowman.d.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx + (snowmanxx << 4), snowmanxxxxxxxxxxx));
                  }
               }
            }

            dn snowmanxxxxxxxxx = new dn();
            snowmanxxxxxxxxx.a("Y", (byte)(snowmanxx & 0xFF));
            snowmanxxxxxxxxx.a("Blocks", snowmanxxxx);
            snowmanxxxxxxxxx.a("Data", snowmanxxxxx.a());
            snowmanxxxxxxxxx.a("SkyLight", snowmanxxxxxxx.a());
            snowmanxxxxxxxxx.a("BlockLight", snowmanxxxxxxxx.a());
            snowmanx.a(snowmanxxxxxxxxx);
         }
      }

      snowman.a("Sections", snowmanx);
      byte[] snowmanxx = new byte[256];
      cj.a snowmanxxx = new cj.a();

      for (int snowmanxxxx = 0; snowmanxxxx < 16; snowmanxxxx++) {
         for (int snowmanxxxxx = 0; snowmanxxxxx < 16; snowmanxxxxx++) {
            snowmanxxx.c(snowman.k << 4 | snowmanxxxx, 0, snowman.l << 4 | snowmanxxxxx);
            snowmanxx[snowmanxxxxx << 4 | snowmanxxxx] = (byte)(snowman.a(snowmanxxx, ady.ad).az & 0xFF);
         }
      }

      snowman.a("Biomes", snowmanxx);
      snowman.a("Entities", snowman.h);
      snowman.a("TileEntities", snowman.i);
      if (snowman.j != null) {
         snowman.a("TileTicks", snowman.j);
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
         this.k = snowman;
         this.l = snowman;
      }
   }
}
