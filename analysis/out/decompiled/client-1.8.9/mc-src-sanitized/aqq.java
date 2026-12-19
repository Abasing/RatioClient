import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;

public abstract class aqq extends any {
   private aqs d;
   protected Map<Long, aqu> e = Maps.newHashMap();

   public abstract String a();

   @Override
   protected final void a(adm var1, final int var2, final int var3, int var4, int var5, ans var6) {
      this.a(snowman);
      if (!this.e.containsKey(adg.a(snowman, snowman))) {
         this.b.nextInt();

         try {
            if (this.a(snowman, snowman)) {
               aqu snowman = this.b(snowman, snowman);
               this.e.put(adg.a(snowman, snowman), snowman);
               this.a(snowman, snowman, snowman);
            }
         } catch (Throwable var10) {
            b snowman = b.a(var10, "Exception preparing structure feature");
            c snowmanx = snowman.a("Feature being prepared");
            snowmanx.a("Is feature chunk", new Callable<String>() {
               public String a() throws Exception {
                  return aqq.this.a(snowman, snowman) ? "True" : "False";
               }
            });
            snowmanx.a("Chunk location", String.format("%d,%d", snowman, snowman));
            snowmanx.a("Chunk pos hash", new Callable<String>() {
               public String a() throws Exception {
                  return String.valueOf(adg.a(snowman, snowman));
               }
            });
            snowmanx.a("Structure type", new Callable<String>() {
               public String a() throws Exception {
                  return aqq.this.getClass().getCanonicalName();
               }
            });
            throw new e(snowman);
         }
      }
   }

   public boolean a(adm var1, Random var2, adg var3) {
      this.a(snowman);
      int snowman = (snowman.a << 4) + 8;
      int snowmanx = (snowman.b << 4) + 8;
      boolean snowmanxx = false;

      for (aqu snowmanxxx : this.e.values()) {
         if (snowmanxxx.d() && snowmanxxx.a(snowman) && snowmanxxx.a().a(snowman, snowmanx, snowman + 15, snowmanx + 15)) {
            snowmanxxx.a(snowman, snowman, new aqe(snowman, snowmanx, snowman + 15, snowmanx + 15));
            snowmanxxx.b(snowman);
            snowmanxx = true;
            this.a(snowmanxxx.e(), snowmanxxx.f(), snowmanxxx);
         }
      }

      return snowmanxx;
   }

   public boolean b(cj var1) {
      this.a(this.c);
      return this.c(snowman) != null;
   }

   protected aqu c(cj var1) {
      for (aqu snowman : this.e.values()) {
         if (snowman.d() && snowman.a().b(snowman)) {
            for (aqt snowmanx : snowman.b()) {
               if (snowmanx.c().b(snowman)) {
                  return snowman;
               }
            }
         }
      }

      return null;
   }

   public boolean a(adm var1, cj var2) {
      this.a(snowman);

      for (aqu snowman : this.e.values()) {
         if (snowman.d() && snowman.a().b(snowman)) {
            return true;
         }
      }

      return false;
   }

   public cj b(adm var1, cj var2) {
      this.c = snowman;
      this.a(snowman);
      this.b.setSeed(snowman.J());
      long snowman = this.b.nextLong();
      long snowmanx = this.b.nextLong();
      long snowmanxx = (snowman.n() >> 4) * snowman;
      long snowmanxxx = (snowman.p() >> 4) * snowmanx;
      this.b.setSeed(snowmanxx ^ snowmanxxx ^ snowman.J());
      this.a(snowman, snowman.n() >> 4, snowman.p() >> 4, 0, 0, null);
      double snowmanxxxx = Double.MAX_VALUE;
      cj snowmanxxxxx = null;

      for (aqu snowmanxxxxxx : this.e.values()) {
         if (snowmanxxxxxx.d()) {
            aqt snowmanxxxxxxx = snowmanxxxxxx.b().get(0);
            cj snowmanxxxxxxxx = snowmanxxxxxxx.a();
            double snowmanxxxxxxxxx = snowmanxxxxxxxx.i(snowman);
            if (snowmanxxxxxxxxx < snowmanxxxx) {
               snowmanxxxx = snowmanxxxxxxxxx;
               snowmanxxxxx = snowmanxxxxxxxx;
            }
         }
      }

      if (snowmanxxxxx != null) {
         return snowmanxxxxx;
      } else {
         List<cj> snowmanxxxxxxx = this.z_();
         if (snowmanxxxxxxx != null) {
            cj snowmanxxxxxxxx = null;

            for (cj snowmanxxxxxxxxx : snowmanxxxxxxx) {
               double snowmanxxxxxxxxxx = snowmanxxxxxxxxx.i(snowman);
               if (snowmanxxxxxxxxxx < snowmanxxxx) {
                  snowmanxxxx = snowmanxxxxxxxxxx;
                  snowmanxxxxxxxx = snowmanxxxxxxxxx;
               }
            }

            return snowmanxxxxxxxx;
         } else {
            return null;
         }
      }
   }

   protected List<cj> z_() {
      return null;
   }

   private void a(adm var1) {
      if (this.d == null) {
         this.d = (aqs)snowman.a(aqs.class, this.a());
         if (this.d == null) {
            this.d = new aqs(this.a());
            snowman.a(this.a(), this.d);
         } else {
            dn snowman = this.d.a();

            for (String snowmanx : snowman.c()) {
               eb snowmanxx = snowman.a(snowmanx);
               if (snowmanxx.a() == 10) {
                  dn snowmanxxx = (dn)snowmanxx;
                  if (snowmanxxx.c("ChunkX") && snowmanxxx.c("ChunkZ")) {
                     int snowmanxxxx = snowmanxxx.f("ChunkX");
                     int snowmanxxxxx = snowmanxxx.f("ChunkZ");
                     aqu snowmanxxxxxx = aqr.a(snowmanxxx, snowman);
                     if (snowmanxxxxxx != null) {
                        this.e.put(adg.a(snowmanxxxx, snowmanxxxxx), snowmanxxxxxx);
                     }
                  }
               }
            }
         }
      }
   }

   private void a(int var1, int var2, aqu var3) {
      this.d.a(snowman.a(snowman, snowman), snowman, snowman);
      this.d.c();
   }

   protected abstract boolean a(int var1, int var2);

   protected abstract aqu b(int var1, int var2);
}
