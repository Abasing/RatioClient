import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class anj implements and, aud {
   private static final Logger a = LogManager.getLogger();
   private Map<adg, dn> b = new ConcurrentHashMap<>();
   private Set<adg> c = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private final File d;
   private boolean e = false;

   public anj(File var1) {
      this.d = snowman;
   }

   @Override
   public amy a(adm var1, int var2, int var3) throws IOException {
      adg snowman = new adg(snowman, snowman);
      dn snowmanx = this.b.get(snowman);
      if (snowmanx == null) {
         DataInputStream snowmanxx = ani.c(this.d, snowman, snowman);
         if (snowmanxx == null) {
            return null;
         }

         snowmanx = dx.a(snowmanxx);
      }

      return this.a(snowman, snowman, snowman, snowmanx);
   }

   protected amy a(adm var1, int var2, int var3, dn var4) {
      if (!snowman.b("Level", 10)) {
         a.error("Chunk file at " + snowman + "," + snowman + " is missing level data, skipping");
         return null;
      } else {
         dn snowman = snowman.m("Level");
         if (!snowman.b("Sections", 9)) {
            a.error("Chunk file at " + snowman + "," + snowman + " is missing block data, skipping");
            return null;
         } else {
            amy snowmanx = this.a(snowman, snowman);
            if (!snowmanx.a(snowman, snowman)) {
               a.error(
                  "Chunk file at " + snowman + "," + snowman + " is in the wrong location; relocating. (Expected " + snowman + ", " + snowman + ", got " + snowmanx.a + ", " + snowmanx.b + ")"
               );
               snowman.a("xPos", snowman);
               snowman.a("zPos", snowman);
               snowmanx = this.a(snowman, snowman);
            }

            return snowmanx;
         }
      }
   }

   @Override
   public void a(adm var1, amy var2) throws IOException, adn {
      snowman.I();

      try {
         dn snowman = new dn();
         dn snowmanx = new dn();
         snowman.a("Level", snowmanx);
         this.a(snowman, snowman, snowmanx);
         this.a(snowman.j(), snowman);
      } catch (Exception var5) {
         a.error("Failed to save chunk", var5);
      }
   }

   protected void a(adg var1, dn var2) {
      if (!this.c.contains(snowman)) {
         this.b.put(snowman, snowman);
      }

      auc.a().a(this);
   }

   @Override
   public boolean c() {
      if (this.b.isEmpty()) {
         if (this.e) {
            a.info("ThreadedAnvilChunkStorage ({}): All chunks are saved", new Object[]{this.d.getName()});
         }

         return false;
      } else {
         adg snowman = this.b.keySet().iterator().next();

         boolean var3;
         try {
            this.c.add(snowman);
            dn snowmanx = this.b.remove(snowman);
            if (snowmanx != null) {
               try {
                  this.b(snowman, snowmanx);
               } catch (Exception var7) {
                  a.error("Failed to save chunk", var7);
               }
            }

            var3 = true;
         } finally {
            this.c.remove(snowman);
         }

         return var3;
      }
   }

   private void b(adg var1, dn var2) throws IOException {
      DataOutputStream snowman = ani.d(this.d, snowman.a, snowman.b);
      dx.a(snowman, (DataOutput)snowman);
      snowman.close();
   }

   @Override
   public void b(adm var1, amy var2) throws IOException {
   }

   @Override
   public void a() {
   }

   @Override
   public void b() {
      try {
         this.e = true;

         while (this.c()) {
         }
      } finally {
         this.e = false;
      }
   }

   private void a(amy var1, adm var2, dn var3) {
      snowman.a("V", (byte)1);
      snowman.a("xPos", snowman.a);
      snowman.a("zPos", snowman.b);
      snowman.a("LastUpdate", snowman.K());
      snowman.a("HeightMap", snowman.q());
      snowman.a("TerrainPopulated", snowman.t());
      snowman.a("LightPopulated", snowman.u());
      snowman.a("InhabitedTime", snowman.w());
      amz[] snowman = snowman.h();
      du snowmanx = new du();
      boolean snowmanxx = !snowman.t.o();

      for (amz snowmanxxx : snowman) {
         if (snowmanxxx != null) {
            dn snowmanxxxx = new dn();
            snowmanxxxx.a("Y", (byte)(snowmanxxx.d() >> 4 & 0xFF));
            byte[] snowmanxxxxx = new byte[snowmanxxx.g().length];
            amw snowmanxxxxxx = new amw();
            amw snowmanxxxxxxx = null;

            for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowmanxxx.g().length; snowmanxxxxxxxx++) {
               char snowmanxxxxxxxxx = snowmanxxx.g()[snowmanxxxxxxxx];
               int snowmanxxxxxxxxxx = snowmanxxxxxxxx & 15;
               int snowmanxxxxxxxxxxx = snowmanxxxxxxxx >> 8 & 15;
               int snowmanxxxxxxxxxxxx = snowmanxxxxxxxx >> 4 & 15;
               if (snowmanxxxxxxxxx >> '\f' != 0) {
                  if (snowmanxxxxxxx == null) {
                     snowmanxxxxxxx = new amw();
                  }

                  snowmanxxxxxxx.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxx >> '\f');
               }

               snowmanxxxxx[snowmanxxxxxxxx] = (byte)(snowmanxxxxxxxxx >> 4 & 0xFF);
               snowmanxxxxxx.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxx & 15);
            }

            snowmanxxxx.a("Blocks", snowmanxxxxx);
            snowmanxxxx.a("Data", snowmanxxxxxx.a());
            if (snowmanxxxxxxx != null) {
               snowmanxxxx.a("Add", snowmanxxxxxxx.a());
            }

            snowmanxxxx.a("BlockLight", snowmanxxx.h().a());
            if (snowmanxx) {
               snowmanxxxx.a("SkyLight", snowmanxxx.i().a());
            } else {
               snowmanxxxx.a("SkyLight", new byte[snowmanxxx.h().a().length]);
            }

            snowmanx.a(snowmanxxxx);
         }
      }

      snowman.a("Sections", snowmanx);
      snowman.a("Biomes", snowman.k());
      snowman.g(false);
      du snowmanxxxx = new du();

      for (int snowmanxxxxx = 0; snowmanxxxxx < snowman.s().length; snowmanxxxxx++) {
         for (pk snowmanxxxxxx : snowman.s()[snowmanxxxxx]) {
            dn snowmanxxxxxxx = new dn();
            if (snowmanxxxxxx.d(snowmanxxxxxxx)) {
               snowman.g(true);
               snowmanxxxx.a(snowmanxxxxxxx);
            }
         }
      }

      snowman.a("Entities", snowmanxxxx);
      du snowmanxxxxx = new du();

      for (akw snowmanxxxxxxx : snowman.r().values()) {
         dn snowmanxxxxxxxx = new dn();
         snowmanxxxxxxx.b(snowmanxxxxxxxx);
         snowmanxxxxx.a(snowmanxxxxxxxx);
      }

      snowman.a("TileEntities", snowmanxxxxx);
      List<adw> snowmanxxxxxxx = snowman.a(snowman, false);
      if (snowmanxxxxxxx != null) {
         long snowmanxxxxxxxx = snowman.K();
         du snowmanxxxxxxxxx = new du();

         for (adw snowmanxxxxxxxxxx : snowmanxxxxxxx) {
            dn snowmanxxxxxxxxxxx = new dn();
            jy snowmanxxxxxxxxxxxx = afh.c.c(snowmanxxxxxxxxxx.a());
            snowmanxxxxxxxxxxx.a("i", snowmanxxxxxxxxxxxx == null ? "" : snowmanxxxxxxxxxxxx.toString());
            snowmanxxxxxxxxxxx.a("x", snowmanxxxxxxxxxx.a.n());
            snowmanxxxxxxxxxxx.a("y", snowmanxxxxxxxxxx.a.o());
            snowmanxxxxxxxxxxx.a("z", snowmanxxxxxxxxxx.a.p());
            snowmanxxxxxxxxxxx.a("t", (int)(snowmanxxxxxxxxxx.b - snowmanxxxxxxxx));
            snowmanxxxxxxxxxxx.a("p", snowmanxxxxxxxxxx.c);
            snowmanxxxxxxxxx.a(snowmanxxxxxxxxxxx);
         }

         snowman.a("TileTicks", snowmanxxxxxxxxx);
      }
   }

   private amy a(adm var1, dn var2) {
      int snowman = snowman.f("xPos");
      int snowmanx = snowman.f("zPos");
      amy snowmanxx = new amy(snowman, snowman, snowmanx);
      snowmanxx.a(snowman.l("HeightMap"));
      snowmanxx.d(snowman.n("TerrainPopulated"));
      snowmanxx.e(snowman.n("LightPopulated"));
      snowmanxx.c(snowman.g("InhabitedTime"));
      du snowmanxxx = snowman.c("Sections", 10);
      int snowmanxxxx = 16;
      amz[] snowmanxxxxx = new amz[snowmanxxxx];
      boolean snowmanxxxxxx = !snowman.t.o();

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowmanxxx.c(); snowmanxxxxxxx++) {
         dn snowmanxxxxxxxx = snowmanxxx.b(snowmanxxxxxxx);
         int snowmanxxxxxxxxx = snowmanxxxxxxxx.d("Y");
         amz snowmanxxxxxxxxxx = new amz(snowmanxxxxxxxxx << 4, snowmanxxxxxx);
         byte[] snowmanxxxxxxxxxxx = snowmanxxxxxxxx.k("Blocks");
         amw snowmanxxxxxxxxxxxx = new amw(snowmanxxxxxxxx.k("Data"));
         amw snowmanxxxxxxxxxxxxx = snowmanxxxxxxxx.b("Add", 7) ? new amw(snowmanxxxxxxxx.k("Add")) : null;
         char[] snowmanxxxxxxxxxxxxxx = new char[snowmanxxxxxxxxxxx.length];

         for (int snowmanxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxx.length; snowmanxxxxxxxxxxxxxxx++) {
            int snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx & 15;
            int snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx >> 8 & 15;
            int snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx >> 4 & 15;
            int snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx != null ? snowmanxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx) : 0;
            snowmanxxxxxxxxxxxxxx[snowmanxxxxxxxxxxxxxxx] = (char)(
               snowmanxxxxxxxxxxxxxxxxxxx << 12
                  | (snowmanxxxxxxxxxxx[snowmanxxxxxxxxxxxxxxx] & 255) << 4
                  | snowmanxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx)
            );
         }

         snowmanxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxx);
         snowmanxxxxxxxxxx.a(new amw(snowmanxxxxxxxx.k("BlockLight")));
         if (snowmanxxxxxx) {
            snowmanxxxxxxxxxx.b(new amw(snowmanxxxxxxxx.k("SkyLight")));
         }

         snowmanxxxxxxxxxx.e();
         snowmanxxxxx[snowmanxxxxxxxxx] = snowmanxxxxxxxxxx;
      }

      snowmanxx.a(snowmanxxxxx);
      if (snowman.b("Biomes", 7)) {
         snowmanxx.a(snowman.k("Biomes"));
      }

      du snowmanxxxxxxx = snowman.c("Entities", 10);
      if (snowmanxxxxxxx != null) {
         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowmanxxxxxxx.c(); snowmanxxxxxxxx++) {
            dn snowmanxxxxxxxxx = snowmanxxxxxxx.b(snowmanxxxxxxxx);
            pk snowmanxxxxxxxxxx = pm.a(snowmanxxxxxxxxx, snowman);
            snowmanxx.g(true);
            if (snowmanxxxxxxxxxx != null) {
               snowmanxx.a(snowmanxxxxxxxxxx);
               pk snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx;

               for (dn snowmanxxxxxxxxxxxx = snowmanxxxxxxxxx; snowmanxxxxxxxxxxxx.b("Riding", 10); snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.m("Riding")) {
                  pk snowmanxxxxxxxxxxxxx = pm.a(snowmanxxxxxxxxxxxx.m("Riding"), snowman);
                  if (snowmanxxxxxxxxxxxxx != null) {
                     snowmanxx.a(snowmanxxxxxxxxxxxxx);
                     snowmanxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxx);
                  }

                  snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxxxx;
               }
            }
         }
      }

      du snowmanxxxxxxxxx = snowman.c("TileEntities", 10);
      if (snowmanxxxxxxxxx != null) {
         for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx < snowmanxxxxxxxxx.c(); snowmanxxxxxxxxxx++) {
            dn snowmanxxxxxxxxxxx = snowmanxxxxxxxxx.b(snowmanxxxxxxxxxx);
            akw snowmanxxxxxxxxxxxx = akw.c(snowmanxxxxxxxxxxx);
            if (snowmanxxxxxxxxxxxx != null) {
               snowmanxx.a(snowmanxxxxxxxxxxxx);
            }
         }
      }

      if (snowman.b("TileTicks", 9)) {
         du snowmanxxxxxxxxxxx = snowman.c("TileTicks", 10);
         if (snowmanxxxxxxxxxxx != null) {
            for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx < snowmanxxxxxxxxxxx.c(); snowmanxxxxxxxxxxxx++) {
               dn snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(snowmanxxxxxxxxxxxx);
               afh snowmanxxxxxxxxxxxxxx;
               if (snowmanxxxxxxxxxxxxx.b("i", 8)) {
                  snowmanxxxxxxxxxxxxxx = afh.b(snowmanxxxxxxxxxxxxx.j("i"));
               } else {
                  snowmanxxxxxxxxxxxxxx = afh.c(snowmanxxxxxxxxxxxxx.f("i"));
               }

               snowman.b(new cj(snowmanxxxxxxxxxxxxx.f("x"), snowmanxxxxxxxxxxxxx.f("y"), snowmanxxxxxxxxxxxxx.f("z")), snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx.f("t"), snowmanxxxxxxxxxxxxx.f("p"));
            }
         }
      }

      return snowmanxx;
   }
}
