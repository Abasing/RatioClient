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
      this.d = ☃;
   }

   @Override
   public amy a(adm var1, int var2, int var3) throws IOException {
      adg ☃ = new adg(☃, ☃);
      dn ☃x = this.b.get(☃);
      if (☃x == null) {
         DataInputStream ☃xx = ani.c(this.d, ☃, ☃);
         if (☃xx == null) {
            return null;
         }

         ☃x = dx.a(☃xx);
      }

      return this.a(☃, ☃, ☃, ☃x);
   }

   protected amy a(adm var1, int var2, int var3, dn var4) {
      if (!☃.b("Level", 10)) {
         a.error("Chunk file at " + ☃ + "," + ☃ + " is missing level data, skipping");
         return null;
      } else {
         dn ☃ = ☃.m("Level");
         if (!☃.b("Sections", 9)) {
            a.error("Chunk file at " + ☃ + "," + ☃ + " is missing block data, skipping");
            return null;
         } else {
            amy ☃x = this.a(☃, ☃);
            if (!☃x.a(☃, ☃)) {
               a.error(
                  "Chunk file at " + ☃ + "," + ☃ + " is in the wrong location; relocating. (Expected " + ☃ + ", " + ☃ + ", got " + ☃x.a + ", " + ☃x.b + ")"
               );
               ☃.a("xPos", ☃);
               ☃.a("zPos", ☃);
               ☃x = this.a(☃, ☃);
            }

            return ☃x;
         }
      }
   }

   @Override
   public void a(adm var1, amy var2) throws IOException, adn {
      ☃.I();

      try {
         dn ☃ = new dn();
         dn ☃x = new dn();
         ☃.a("Level", ☃x);
         this.a(☃, ☃, ☃x);
         this.a(☃.j(), ☃);
      } catch (Exception var5) {
         a.error("Failed to save chunk", var5);
      }
   }

   protected void a(adg var1, dn var2) {
      if (!this.c.contains(☃)) {
         this.b.put(☃, ☃);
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
         adg ☃ = this.b.keySet().iterator().next();

         boolean var3;
         try {
            this.c.add(☃);
            dn ☃x = this.b.remove(☃);
            if (☃x != null) {
               try {
                  this.b(☃, ☃x);
               } catch (Exception var7) {
                  a.error("Failed to save chunk", var7);
               }
            }

            var3 = true;
         } finally {
            this.c.remove(☃);
         }

         return var3;
      }
   }

   private void b(adg var1, dn var2) throws IOException {
      DataOutputStream ☃ = ani.d(this.d, ☃.a, ☃.b);
      dx.a(☃, (DataOutput)☃);
      ☃.close();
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
      ☃.a("V", (byte)1);
      ☃.a("xPos", ☃.a);
      ☃.a("zPos", ☃.b);
      ☃.a("LastUpdate", ☃.K());
      ☃.a("HeightMap", ☃.q());
      ☃.a("TerrainPopulated", ☃.t());
      ☃.a("LightPopulated", ☃.u());
      ☃.a("InhabitedTime", ☃.w());
      amz[] ☃ = ☃.h();
      du ☃x = new du();
      boolean ☃xx = !☃.t.o();

      for (amz ☃xxx : ☃) {
         if (☃xxx != null) {
            dn ☃xxxx = new dn();
            ☃xxxx.a("Y", (byte)(☃xxx.d() >> 4 & 0xFF));
            byte[] ☃xxxxx = new byte[☃xxx.g().length];
            amw ☃xxxxxx = new amw();
            amw ☃xxxxxxx = null;

            for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃xxx.g().length; ☃xxxxxxxx++) {
               char ☃xxxxxxxxx = ☃xxx.g()[☃xxxxxxxx];
               int ☃xxxxxxxxxx = ☃xxxxxxxx & 15;
               int ☃xxxxxxxxxxx = ☃xxxxxxxx >> 8 & 15;
               int ☃xxxxxxxxxxxx = ☃xxxxxxxx >> 4 & 15;
               if (☃xxxxxxxxx >> '\f' != 0) {
                  if (☃xxxxxxx == null) {
                     ☃xxxxxxx = new amw();
                  }

                  ☃xxxxxxx.a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxx >> '\f');
               }

               ☃xxxxx[☃xxxxxxxx] = (byte)(☃xxxxxxxxx >> 4 & 0xFF);
               ☃xxxxxx.a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxx & 15);
            }

            ☃xxxx.a("Blocks", ☃xxxxx);
            ☃xxxx.a("Data", ☃xxxxxx.a());
            if (☃xxxxxxx != null) {
               ☃xxxx.a("Add", ☃xxxxxxx.a());
            }

            ☃xxxx.a("BlockLight", ☃xxx.h().a());
            if (☃xx) {
               ☃xxxx.a("SkyLight", ☃xxx.i().a());
            } else {
               ☃xxxx.a("SkyLight", new byte[☃xxx.h().a().length]);
            }

            ☃x.a(☃xxxx);
         }
      }

      ☃.a("Sections", ☃x);
      ☃.a("Biomes", ☃.k());
      ☃.g(false);
      du ☃xxxx = new du();

      for (int ☃xxxxx = 0; ☃xxxxx < ☃.s().length; ☃xxxxx++) {
         for (pk ☃xxxxxx : ☃.s()[☃xxxxx]) {
            dn ☃xxxxxxx = new dn();
            if (☃xxxxxx.d(☃xxxxxxx)) {
               ☃.g(true);
               ☃xxxx.a(☃xxxxxxx);
            }
         }
      }

      ☃.a("Entities", ☃xxxx);
      du ☃xxxxx = new du();

      for (akw ☃xxxxxxx : ☃.r().values()) {
         dn ☃xxxxxxxx = new dn();
         ☃xxxxxxx.b(☃xxxxxxxx);
         ☃xxxxx.a(☃xxxxxxxx);
      }

      ☃.a("TileEntities", ☃xxxxx);
      List<adw> ☃xxxxxxx = ☃.a(☃, false);
      if (☃xxxxxxx != null) {
         long ☃xxxxxxxx = ☃.K();
         du ☃xxxxxxxxx = new du();

         for (adw ☃xxxxxxxxxx : ☃xxxxxxx) {
            dn ☃xxxxxxxxxxx = new dn();
            jy ☃xxxxxxxxxxxx = afh.c.c(☃xxxxxxxxxx.a());
            ☃xxxxxxxxxxx.a("i", ☃xxxxxxxxxxxx == null ? "" : ☃xxxxxxxxxxxx.toString());
            ☃xxxxxxxxxxx.a("x", ☃xxxxxxxxxx.a.n());
            ☃xxxxxxxxxxx.a("y", ☃xxxxxxxxxx.a.o());
            ☃xxxxxxxxxxx.a("z", ☃xxxxxxxxxx.a.p());
            ☃xxxxxxxxxxx.a("t", (int)(☃xxxxxxxxxx.b - ☃xxxxxxxx));
            ☃xxxxxxxxxxx.a("p", ☃xxxxxxxxxx.c);
            ☃xxxxxxxxx.a(☃xxxxxxxxxxx);
         }

         ☃.a("TileTicks", ☃xxxxxxxxx);
      }
   }

   private amy a(adm var1, dn var2) {
      int ☃ = ☃.f("xPos");
      int ☃x = ☃.f("zPos");
      amy ☃xx = new amy(☃, ☃, ☃x);
      ☃xx.a(☃.l("HeightMap"));
      ☃xx.d(☃.n("TerrainPopulated"));
      ☃xx.e(☃.n("LightPopulated"));
      ☃xx.c(☃.g("InhabitedTime"));
      du ☃xxx = ☃.c("Sections", 10);
      int ☃xxxx = 16;
      amz[] ☃xxxxx = new amz[☃xxxx];
      boolean ☃xxxxxx = !☃.t.o();

      for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃xxx.c(); ☃xxxxxxx++) {
         dn ☃xxxxxxxx = ☃xxx.b(☃xxxxxxx);
         int ☃xxxxxxxxx = ☃xxxxxxxx.d("Y");
         amz ☃xxxxxxxxxx = new amz(☃xxxxxxxxx << 4, ☃xxxxxx);
         byte[] ☃xxxxxxxxxxx = ☃xxxxxxxx.k("Blocks");
         amw ☃xxxxxxxxxxxx = new amw(☃xxxxxxxx.k("Data"));
         amw ☃xxxxxxxxxxxxx = ☃xxxxxxxx.b("Add", 7) ? new amw(☃xxxxxxxx.k("Add")) : null;
         char[] ☃xxxxxxxxxxxxxx = new char[☃xxxxxxxxxxx.length];

         for (int ☃xxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxx.length; ☃xxxxxxxxxxxxxxx++) {
            int ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx & 15;
            int ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx >> 8 & 15;
            int ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx >> 4 & 15;
            int ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx != null ? ☃xxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx) : 0;
            ☃xxxxxxxxxxxxxx[☃xxxxxxxxxxxxxxx] = (char)(
               ☃xxxxxxxxxxxxxxxxxxx << 12
                  | (☃xxxxxxxxxxx[☃xxxxxxxxxxxxxxx] & 255) << 4
                  | ☃xxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx)
            );
         }

         ☃xxxxxxxxxx.a(☃xxxxxxxxxxxxxx);
         ☃xxxxxxxxxx.a(new amw(☃xxxxxxxx.k("BlockLight")));
         if (☃xxxxxx) {
            ☃xxxxxxxxxx.b(new amw(☃xxxxxxxx.k("SkyLight")));
         }

         ☃xxxxxxxxxx.e();
         ☃xxxxx[☃xxxxxxxxx] = ☃xxxxxxxxxx;
      }

      ☃xx.a(☃xxxxx);
      if (☃.b("Biomes", 7)) {
         ☃xx.a(☃.k("Biomes"));
      }

      du ☃xxxxxxx = ☃.c("Entities", 10);
      if (☃xxxxxxx != null) {
         for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃xxxxxxx.c(); ☃xxxxxxxx++) {
            dn ☃xxxxxxxxx = ☃xxxxxxx.b(☃xxxxxxxx);
            pk ☃xxxxxxxxxx = pm.a(☃xxxxxxxxx, ☃);
            ☃xx.g(true);
            if (☃xxxxxxxxxx != null) {
               ☃xx.a(☃xxxxxxxxxx);
               pk ☃xxxxxxxxxxx = ☃xxxxxxxxxx;

               for (dn ☃xxxxxxxxxxxx = ☃xxxxxxxxx; ☃xxxxxxxxxxxx.b("Riding", 10); ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxx.m("Riding")) {
                  pk ☃xxxxxxxxxxxxx = pm.a(☃xxxxxxxxxxxx.m("Riding"), ☃);
                  if (☃xxxxxxxxxxxxx != null) {
                     ☃xx.a(☃xxxxxxxxxxxxx);
                     ☃xxxxxxxxxxx.a(☃xxxxxxxxxxxxx);
                  }

                  ☃xxxxxxxxxxx = ☃xxxxxxxxxxxxx;
               }
            }
         }
      }

      du ☃xxxxxxxxx = ☃.c("TileEntities", 10);
      if (☃xxxxxxxxx != null) {
         for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx < ☃xxxxxxxxx.c(); ☃xxxxxxxxxx++) {
            dn ☃xxxxxxxxxxx = ☃xxxxxxxxx.b(☃xxxxxxxxxx);
            akw ☃xxxxxxxxxxxx = akw.c(☃xxxxxxxxxxx);
            if (☃xxxxxxxxxxxx != null) {
               ☃xx.a(☃xxxxxxxxxxxx);
            }
         }
      }

      if (☃.b("TileTicks", 9)) {
         du ☃xxxxxxxxxxx = ☃.c("TileTicks", 10);
         if (☃xxxxxxxxxxx != null) {
            for (int ☃xxxxxxxxxxxx = 0; ☃xxxxxxxxxxxx < ☃xxxxxxxxxxx.c(); ☃xxxxxxxxxxxx++) {
               dn ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b(☃xxxxxxxxxxxx);
               afh ☃xxxxxxxxxxxxxx;
               if (☃xxxxxxxxxxxxx.b("i", 8)) {
                  ☃xxxxxxxxxxxxxx = afh.b(☃xxxxxxxxxxxxx.j("i"));
               } else {
                  ☃xxxxxxxxxxxxxx = afh.c(☃xxxxxxxxxxxxx.f("i"));
               }

               ☃.b(new cj(☃xxxxxxxxxxxxx.f("x"), ☃xxxxxxxxxxxxx.f("y"), ☃xxxxxxxxxxxxx.f("z")), ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx.f("t"), ☃xxxxxxxxxxxxx.f("p"));
            }
         }
      }

      return ☃xx;
   }
}
