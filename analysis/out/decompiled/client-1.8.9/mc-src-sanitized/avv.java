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
      this.a = snowman;
      this.f = snowman.k;
   }

   public void a(avr var1) {
      this.a.A.a("debug");
      bfl.E();
      this.a();
      this.b(snowman);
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
      List<String> snowman = this.b();

      for (int snowmanx = 0; snowmanx < snowman.size(); snowmanx++) {
         String snowmanxx = snowman.get(snowmanx);
         if (!Strings.isNullOrEmpty(snowmanxx)) {
            int snowmanxxx = this.f.a;
            int snowmanxxxx = this.f.a(snowmanxx);
            int snowmanxxxxx = 2;
            int snowmanxxxxxx = 2 + snowmanxxx * snowmanx;
            a(1, snowmanxxxxxx - 1, 2 + snowmanxxxx + 1, snowmanxxxxxx + snowmanxxx - 1, -1873784752);
            this.f.a(snowmanxx, 2, snowmanxxxxxx, 14737632);
         }
      }
   }

   protected void b(avr var1) {
      List<String> snowman = this.c();

      for (int snowmanx = 0; snowmanx < snowman.size(); snowmanx++) {
         String snowmanxx = snowman.get(snowmanx);
         if (!Strings.isNullOrEmpty(snowmanxx)) {
            int snowmanxxx = this.f.a;
            int snowmanxxxx = this.f.a(snowmanxx);
            int snowmanxxxxx = snowman.a() - 2 - snowmanxxxx;
            int snowmanxxxxxx = 2 + snowmanxxx * snowmanx;
            a(snowmanxxxxx - 1, snowmanxxxxxx - 1, snowmanxxxxx + snowmanxxxx + 1, snowmanxxxxxx + snowmanxxx - 1, -1873784752);
            this.f.a(snowmanxx, snowmanxxxxx, snowmanxxxxxx, 14737632);
         }
      }
   }

   protected List<String> b() {
      cj snowman = new cj(this.a.ac().s, this.a.ac().aR().b, this.a.ac().u);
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
               String.format("Chunk-relative: %d %d %d", snowman.n() & 15, snowman.o() & 15, snowman.p() & 15)
            }
         );
      } else {
         pk snowmanx = this.a.ac();
         cq snowmanxx = snowmanx.aP();
         String snowmanxxx = "Invalid";
         switch (snowmanxx) {
            case c:
               snowmanxxx = "Towards negative Z";
               break;
            case d:
               snowmanxxx = "Towards positive Z";
               break;
            case e:
               snowmanxxx = "Towards negative X";
               break;
            case f:
               snowmanxxx = "Towards positive X";
         }

         List<String> snowmanx = Lists.newArrayList(
            new String[]{
               "Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")",
               this.a.C,
               this.a.g.f(),
               this.a.g.g(),
               "P: " + this.a.j.b() + ". T: " + this.a.f.z(),
               this.a.f.A(),
               "",
               String.format("XYZ: %.3f / %.5f / %.3f", this.a.ac().s, this.a.ac().aR().b, this.a.ac().u),
               String.format("Block: %d %d %d", snowman.n(), snowman.o(), snowman.p()),
               String.format("Chunk: %d %d %d in %d %d %d", snowman.n() & 15, snowman.o() & 15, snowman.p() & 15, snowman.n() >> 4, snowman.o() >> 4, snowman.p() >> 4),
               String.format("Facing: %s (%s) (%.1f / %.1f)", snowmanxx, snowmanxxx, ns.g(snowmanx.y), ns.g(snowmanx.z))
            }
         );
         if (this.a.f != null && this.a.f.e(snowman)) {
            amy snowmanxx = this.a.f.f(snowman);
            snowmanx.add("Biome: " + snowmanxx.a(snowman, this.a.f.v()).ah);
            snowmanx.add("Light: " + snowmanxx.a(snowman, 0) + " (" + snowmanxx.a(ads.a, snowman) + " sky, " + snowmanxx.a(ads.b, snowman) + " block)");
            ok snowmanxxx = this.a.f.E(snowman);
            if (this.a.E() && this.a.G() != null) {
               lf snowmanxxxx = this.a.G().ap().a(this.a.h.aK());
               if (snowmanxxxx != null) {
                  snowmanxxx = snowmanxxxx.o.E(new cj(snowmanxxxx));
               }
            }

            snowmanx.add(String.format("Local Difficulty: %.2f (Day %d)", snowmanxxx.b(), this.a.f.L() / 24000L));
         }

         if (this.a.o != null && this.a.o.a()) {
            snowmanx.add("Shader: " + this.a.o.f().b());
         }

         if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            cj snowmanxx = this.a.s.a();
            snowmanx.add(String.format("Looking at: %d %d %d", snowmanxx.n(), snowmanxx.o(), snowmanxx.p()));
         }

         return snowmanx;
      }
   }

   protected List<String> c() {
      long snowman = Runtime.getRuntime().maxMemory();
      long snowmanx = Runtime.getRuntime().totalMemory();
      long snowmanxx = Runtime.getRuntime().freeMemory();
      long snowmanxxx = snowmanx - snowmanxx;
      List<String> snowmanxxxx = Lists.newArrayList(
         new String[]{
            String.format("Java: %s %dbit", System.getProperty("java.version"), this.a.U() ? 64 : 32),
            String.format("Mem: % 2d%% %03d/%03dMB", snowmanxxx * 100L / snowman, a(snowmanxxx), a(snowman)),
            String.format("Allocated: % 2d%% %03dMB", snowmanx * 100L / snowman, a(snowmanx)),
            "",
            String.format("CPU: %s", bqs.j()),
            "",
            String.format("Display: %dx%d (%s)", Display.getWidth(), Display.getHeight(), GL11.glGetString(7936)),
            GL11.glGetString(7937),
            GL11.glGetString(7938)
         }
      );
      if (this.d()) {
         return snowmanxxxx;
      } else {
         if (this.a.s != null && this.a.s.a == auh.a.b && this.a.s.a() != null) {
            cj snowmanxxxxx = this.a.s.a();
            alz snowmanxxxxxx = this.a.f.p(snowmanxxxxx);
            if (this.a.f.G() != adr.g) {
               snowmanxxxxxx = snowmanxxxxxx.c().a(snowmanxxxxxx, this.a.f, snowmanxxxxx);
            }

            snowmanxxxx.add("");
            snowmanxxxx.add(String.valueOf(afh.c.c(snowmanxxxxxx.c())));

            for (Entry<amo, Comparable> snowmanxxxxxxx : snowmanxxxxxx.b().entrySet()) {
               String snowmanxxxxxxxx = snowmanxxxxxxx.getValue().toString();
               if (snowmanxxxxxxx.getValue() == Boolean.TRUE) {
                  snowmanxxxxxxxx = a.k + snowmanxxxxxxxx;
               } else if (snowmanxxxxxxx.getValue() == Boolean.FALSE) {
                  snowmanxxxxxxxx = a.m + snowmanxxxxxxxx;
               }

               snowmanxxxx.add(snowmanxxxxxxx.getKey().a() + ": " + snowmanxxxxxxxx);
            }
         }

         return snowmanxxxx;
      }
   }

   private void e() {
      bfl.i();
      nh snowman = this.a.aj();
      int snowmanx = snowman.a();
      int snowmanxx = snowman.b();
      long[] snowmanxxx = snowman.c();
      avr snowmanxxxx = new avr(this.a);
      int snowmanxxxxx = snowmanx;
      int snowmanxxxxxx = 0;
      a(0, snowmanxxxx.b() - 60, 240, snowmanxxxx.b(), -1873784752);

      while (snowmanxxxxx != snowmanxx) {
         int snowmanxxxxxxx = snowman.a(snowmanxxx[snowmanxxxxx], 30);
         int snowmanxxxxxxxx = this.c(ns.a(snowmanxxxxxxx, 0, 60), 0, 30, 60);
         this.b(snowmanxxxxxx, snowmanxxxx.b(), snowmanxxxx.b() - snowmanxxxxxxx, snowmanxxxxxxxx);
         snowmanxxxxxx++;
         snowmanxxxxx = snowman.b(snowmanxxxxx + 1);
      }

      a(1, snowmanxxxx.b() - 30 + 1, 14, snowmanxxxx.b() - 30 + 10, -1873784752);
      this.f.a("60", 2, snowmanxxxx.b() - 30 + 2, 14737632);
      this.a(0, 239, snowmanxxxx.b() - 30, -1);
      a(1, snowmanxxxx.b() - 60 + 1, 14, snowmanxxxx.b() - 60 + 10, -1873784752);
      this.f.a("30", 2, snowmanxxxx.b() - 60 + 2, 14737632);
      this.a(0, 239, snowmanxxxx.b() - 60, -1);
      this.a(0, 239, snowmanxxxx.b() - 1, -1);
      this.b(0, snowmanxxxx.b() - 60, snowmanxxxx.b(), -1);
      this.b(239, snowmanxxxx.b() - 60, snowmanxxxx.b(), -1);
      if (this.a.t.g <= 120) {
         this.a(0, 239, snowmanxxxx.b() - 60 + this.a.t.g / 2, -16711681);
      }

      bfl.j();
   }

   private int c(int var1, int var2, int var3, int var4) {
      return snowman < snowman ? this.a(-16711936, -256, (float)snowman / snowman) : this.a(-256, -65536, (float)(snowman - snowman) / (snowman - snowman));
   }

   private int a(int var1, int var2, float var3) {
      int snowman = snowman >> 24 & 0xFF;
      int snowmanx = snowman >> 16 & 0xFF;
      int snowmanxx = snowman >> 8 & 0xFF;
      int snowmanxxx = snowman & 0xFF;
      int snowmanxxxx = snowman >> 24 & 0xFF;
      int snowmanxxxxx = snowman >> 16 & 0xFF;
      int snowmanxxxxxx = snowman >> 8 & 0xFF;
      int snowmanxxxxxxx = snowman & 0xFF;
      int snowmanxxxxxxxx = ns.a((int)(snowman + (snowmanxxxx - snowman) * snowman), 0, 255);
      int snowmanxxxxxxxxx = ns.a((int)(snowmanx + (snowmanxxxxx - snowmanx) * snowman), 0, 255);
      int snowmanxxxxxxxxxx = ns.a((int)(snowmanxx + (snowmanxxxxxx - snowmanxx) * snowman), 0, 255);
      int snowmanxxxxxxxxxxx = ns.a((int)(snowmanxxx + (snowmanxxxxxxx - snowmanxxx) * snowman), 0, 255);
      return snowmanxxxxxxxx << 24 | snowmanxxxxxxxxx << 16 | snowmanxxxxxxxxxx << 8 | snowmanxxxxxxxxxxx;
   }

   private static long a(long var0) {
      return snowman / 1024L / 1024L;
   }
}
