import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.client.ClientBrandRetriever;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class avv extends avp {
   private final ave a;
   private final avn f;

   public avv(ave var1) {
      this.a = ☃;
      this.f = ☃.k;
   }

   public void a(avr var1) {
      this.a.A.a("debug");
      bfl.E();
      this.a();
      this.b(☃);
      bfl.F();
      if (this.a.t.aE) {
         this.e();
      }

      this.a.A.b();
   }

   private boolean d() {
      return this.a.h.cq() || this.a.t.w;
   }

   protected void a() {
      List<String> ☃ = this.b();

      for (int ☃x = 0; ☃x < ☃.size(); ☃x++) {
         String ☃xx = ☃.get(☃x);
         if (!Strings.isNullOrEmpty(☃xx)) {
            int ☃xxx = this.f.a;
            int ☃xxxx = this.f.a(☃xx);
            int ☃xxxxx = 2;
            int ☃xxxxxx = 2 + ☃xxx * ☃x;
            a(1, ☃xxxxxx - 1, 2 + ☃xxxx + 1, ☃xxxxxx + ☃xxx - 1, -1873784752);
            this.f.a(☃xx, 2, ☃xxxxxx, 14737632);
         }
      }
   }

   protected void b(avr var1) {
      List<String> ☃ = this.c();

      for (int ☃x = 0; ☃x < ☃.size(); ☃x++) {
         String ☃xx = ☃.get(☃x);
         if (!Strings.isNullOrEmpty(☃xx)) {
            int ☃xxx = this.f.a;
            int ☃xxxx = this.f.a(☃xx);
            int ☃xxxxx = ☃.a() - 2 - ☃xxxx;
            int ☃xxxxxx = 2 + ☃xxx * ☃x;
            a(☃xxxxx - 1, ☃xxxxxx - 1, ☃xxxxx + ☃xxxx + 1, ☃xxxxxx + ☃xxx - 1, -1873784752);
            this.f.a(☃xx, ☃xxxxx, ☃xxxxxx, 14737632);
         }
      }
   }

   protected List<String> b() {
      cj ☃ = new cj(this.a.ac().s, this.a.ac().aR().b, this.a.ac().u);
      if (this.d()) {
         return Lists.newArrayList(
            new String[]{
               "Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")",
               this.a.C,
               this.a.g.f(),
               this.a.g.g(),
               "P: " + this.a.j.b() + ". T: " + this.a.f.z(),
               this.a.f.A(),
               "",
               String.format("Chunk-relative: %d %d %d", ☃.n() & 15, ☃.o() & 15, ☃.p() & 15)
            }
         );
      } else {
         pk ☃x = this.a.ac();
         cq ☃xx = ☃x.aP();
         String ☃xxx = "Invalid";
         switch (☃xx) {
            case c:
               ☃xxx = "Towards negative Z";
               break;
            case d:
               ☃xxx = "Towards positive Z";
               break;
            case e:
               ☃xxx = "Towards negative X";
               break;
            case f:
               ☃xxx = "Towards positive X";
         }

         List<String> ☃x = Lists.newArrayList(
            new String[]{
               "Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")",
               this.a.C,
               this.a.g.f(),
               this.a.g.g(),
               "P: " + this.a.j.b() + ". T: " + this.a.f.z(),
               this.a.f.A(),
               "",
               String.format("XYZ: %.3f / %.5f / %.3f", this.a.ac().s, this.a.ac().aR().b, this.a.ac().u),
               String.format("Block: %d %d %d", ☃.n(), ☃.o(), ☃.p()),
               String.format("Chunk: %d %d %d in %d %d %d", ☃.n() & 15, ☃.o() & 15, ☃.p() & 15, ☃.n() >> 4, ☃.o() >> 4, ☃.p() >> 4),
               String.format("Facing: %s (%s) (%.1f / %.1f)", ☃xx, ☃xxx, ns.g(☃x.y), ns.g(☃x.z))
            }
         );
         if (this.a.f != null && this.a.f.e(☃)) {
            amy ☃xx = this.a.f.f(☃);
            ☃x.add("Biome: " + ☃xx.a(☃, this.a.f.v()).ah);
            ☃x.add("Light: " + ☃xx.a(☃, 0) + " (" + ☃xx.a(ads.a, ☃) + " sky, " + ☃xx.a(ads.b, ☃) + " block)");
            ok ☃xxx = this.a.f.E(☃);
            if (this.a.E() && this.a.G() != null) {
               lf ☃xxxx = this.a.G().ap().a(this.a.h.aK());
               if (☃xxxx != null) {
                  ☃xxx = ☃xxxx.o.E(new cj(☃xxxx));
               }
            }

            ☃x.add(String.format("Local Difficulty: %.2f (Day %d)", ☃xxx.b(), this.a.f.L() / 24000L));
         }

         if (this.a.o != null && this.a.o.a()) {
            ☃x.add("Shader: " + this.a.o.f().b());
         }

         if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            cj ☃xx = this.a.s.a();
            ☃x.add(String.format("Looking at: %d %d %d", ☃xx.n(), ☃xx.o(), ☃xx.p()));
         }

         return ☃x;
      }
   }

   protected List<String> c() {
      long ☃ = Runtime.getRuntime().maxMemory();
      long ☃x = Runtime.getRuntime().totalMemory();
      long ☃xx = Runtime.getRuntime().freeMemory();
      long ☃xxx = ☃x - ☃xx;
      List<String> ☃xxxx = Lists.newArrayList(
         new String[]{
            String.format("Java: %s %dbit", System.getProperty("java.version"), this.a.U() ? 64 : 32),
            String.format("Mem: % 2d%% %03d/%03dMB", ☃xxx * 100L / ☃, a(☃xxx), a(☃)),
            String.format("Allocated: % 2d%% %03dMB", ☃x * 100L / ☃, a(☃x)),
            "",
            String.format("CPU: %s", bqs.j()),
            "",
            String.format("Display: %dx%d (%s)", Display.getWidth(), Display.getHeight(), GL11.glGetString(7936)),
            GL11.glGetString(7937),
            GL11.glGetString(7938)
         }
      );
      if (this.d()) {
         return ☃xxxx;
      } else {
         if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            cj ☃xxxxx = this.a.s.a();
            alz ☃xxxxxx = this.a.f.p(☃xxxxx);
            if (this.a.f.G() != adr.g) {
               ☃xxxxxx = ☃xxxxxx.c().a(☃xxxxxx, this.a.f, ☃xxxxx);
            }

            ☃xxxx.add("");
            ☃xxxx.add(String.valueOf(afh.c.c(☃xxxxxx.c())));

            for (Entry<amo, Comparable> ☃xxxxxxx : ☃xxxxxx.b().entrySet()) {
               String ☃xxxxxxxx = ☃xxxxxxx.getValue().toString();
               if (☃xxxxxxx.getValue() == Boolean.TRUE) {
                  ☃xxxxxxxx = a.k + ☃xxxxxxxx;
               } else if (☃xxxxxxx.getValue() == Boolean.FALSE) {
                  ☃xxxxxxxx = a.m + ☃xxxxxxxx;
               }

               ☃xxxx.add(☃xxxxxxx.getKey().a() + ": " + ☃xxxxxxxx);
            }
         }

         return ☃xxxx;
      }
   }

   private void e() {
      bfl.i();
      nh ☃ = this.a.aj();
      int ☃x = ☃.a();
      int ☃xx = ☃.b();
      long[] ☃xxx = ☃.c();
      avr ☃xxxx = new avr(this.a);
      int ☃xxxxx = ☃x;
      int ☃xxxxxx = 0;
      a(0, ☃xxxx.b() - 60, 240, ☃xxxx.b(), -1873784752);

      while (☃xxxxx != ☃xx) {
         int ☃xxxxxxx = ☃.a(☃xxx[☃xxxxx], 30);
         int ☃xxxxxxxx = this.c(ns.a(☃xxxxxxx, 0, 60), 0, 30, 60);
         this.b(☃xxxxxx, ☃xxxx.b(), ☃xxxx.b() - ☃xxxxxxx, ☃xxxxxxxx);
         ☃xxxxxx++;
         ☃xxxxx = ☃.b(☃xxxxx + 1);
      }

      a(1, ☃xxxx.b() - 30 + 1, 14, ☃xxxx.b() - 30 + 10, -1873784752);
      this.f.a("60", 2, ☃xxxx.b() - 30 + 2, 14737632);
      this.a(0, 239, ☃xxxx.b() - 30, -1);
      a(1, ☃xxxx.b() - 60 + 1, 14, ☃xxxx.b() - 60 + 10, -1873784752);
      this.f.a("30", 2, ☃xxxx.b() - 60 + 2, 14737632);
      this.a(0, 239, ☃xxxx.b() - 60, -1);
      this.a(0, 239, ☃xxxx.b() - 1, -1);
      this.b(0, ☃xxxx.b() - 60, ☃xxxx.b(), -1);
      this.b(239, ☃xxxx.b() - 60, ☃xxxx.b(), -1);
      if (this.a.t.g <= 120) {
         this.a(0, 239, ☃xxxx.b() - 60 + this.a.t.g / 2, -16711681);
      }

      bfl.j();
   }

   private int c(int var1, int var2, int var3, int var4) {
      return ☃ < ☃ ? this.a(-16711936, -256, (float)☃ / ☃) : this.a(-256, -65536, (float)(☃ - ☃) / (☃ - ☃));
   }

   private int a(int var1, int var2, float var3) {
      int ☃ = ☃ >> 24 & 0xFF;
      int ☃x = ☃ >> 16 & 0xFF;
      int ☃xx = ☃ >> 8 & 0xFF;
      int ☃xxx = ☃ & 0xFF;
      int ☃xxxx = ☃ >> 24 & 0xFF;
      int ☃xxxxx = ☃ >> 16 & 0xFF;
      int ☃xxxxxx = ☃ >> 8 & 0xFF;
      int ☃xxxxxxx = ☃ & 0xFF;
      int ☃xxxxxxxx = ns.a((int)(☃ + (☃xxxx - ☃) * ☃), 0, 255);
      int ☃xxxxxxxxx = ns.a((int)(☃x + (☃xxxxx - ☃x) * ☃), 0, 255);
      int ☃xxxxxxxxxx = ns.a((int)(☃xx + (☃xxxxxx - ☃xx) * ☃), 0, 255);
      int ☃xxxxxxxxxxx = ns.a((int)(☃xxx + (☃xxxxxxx - ☃xxx) * ☃), 0, 255);
      return ☃xxxxxxxx << 24 | ☃xxxxxxxxx << 16 | ☃xxxxxxxxxx << 8 | ☃xxxxxxxxxxx;
   }

   private static long a(long var0) {
      return ☃ / 1024L / 1024L;
   }
}
