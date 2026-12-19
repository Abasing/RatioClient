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
      this.a(☃);
      if (!this.e.containsKey(adg.a(☃, ☃))) {
         this.b.nextInt();

         try {
            if (this.a(☃, ☃)) {
               aqu ☃ = this.b(☃, ☃);
               this.e.put(adg.a(☃, ☃), ☃);
               this.a(☃, ☃, ☃);
            }
         } catch (Throwable var10) {
            b ☃ = b.a(var10, "Exception preparing structure feature");
            c ☃x = ☃.a("Feature being prepared");
            ☃x.a("Is feature chunk", new Callable<String>() {
               public String a() throws Exception {
                  return aqq.this.a(☃, ☃) ? "True" : "False";
               }
            });
            ☃x.a("Chunk location", String.format("%d,%d", ☃, ☃));
            ☃x.a("Chunk pos hash", new Callable<String>() {
               public String a() throws Exception {
                  return String.valueOf(adg.a(☃, ☃));
               }
            });
            ☃x.a("Structure type", new Callable<String>() {
               public String a() throws Exception {
                  return aqq.this.getClass().getCanonicalName();
               }
            });
            throw new e(☃);
         }
      }
   }

   public boolean a(adm var1, Random var2, adg var3) {
      this.a(☃);
      int ☃ = (☃.a << 4) + 8;
      int ☃x = (☃.b << 4) + 8;
      boolean ☃xx = false;

      for (aqu ☃xxx : this.e.values()) {
         if (☃xxx.d() && ☃xxx.a(☃) && ☃xxx.a().a(☃, ☃x, ☃ + 15, ☃x + 15)) {
            ☃xxx.a(☃, ☃, new aqe(☃, ☃x, ☃ + 15, ☃x + 15));
            ☃xxx.b(☃);
            ☃xx = true;
            this.a(☃xxx.e(), ☃xxx.f(), ☃xxx);
         }
      }

      return ☃xx;
   }

   public boolean b(cj var1) {
      this.a(this.c);
      return this.c(☃) != null;
   }

   protected aqu c(cj var1) {
      for (aqu ☃ : this.e.values()) {
         if (☃.d() && ☃.a().b(☃)) {
            for (aqt ☃x : ☃.b()) {
               if (☃x.c().b(☃)) {
                  return ☃;
               }
            }
         }
      }

      return null;
   }

   public boolean a(adm var1, cj var2) {
      this.a(☃);

      for (aqu ☃ : this.e.values()) {
         if (☃.d() && ☃.a().b(☃)) {
            return true;
         }
      }

      return false;
   }

   public cj b(adm var1, cj var2) {
      this.c = ☃;
      this.a(☃);
      this.b.setSeed(☃.J());
      long ☃ = this.b.nextLong();
      long ☃x = this.b.nextLong();
      long ☃xx = (☃.n() >> 4) * ☃;
      long ☃xxx = (☃.p() >> 4) * ☃x;
      this.b.setSeed(☃xx ^ ☃xxx ^ ☃.J());
      this.a(☃, ☃.n() >> 4, ☃.p() >> 4, 0, 0, null);
      double ☃xxxx = Double.MAX_VALUE;
      cj ☃xxxxx = null;

      for (aqu ☃xxxxxx : this.e.values()) {
         if (☃xxxxxx.d()) {
            aqt ☃xxxxxxx = ☃xxxxxx.b().get(0);
            cj ☃xxxxxxxx = ☃xxxxxxx.a();
            double ☃xxxxxxxxx = ☃xxxxxxxx.i(☃);
            if (☃xxxxxxxxx < ☃xxxx) {
               ☃xxxx = ☃xxxxxxxxx;
               ☃xxxxx = ☃xxxxxxxx;
            }
         }
      }

      if (☃xxxxx != null) {
         return ☃xxxxx;
      } else {
         List<cj> ☃xxxxxxx = this.z_();
         if (☃xxxxxxx != null) {
            cj ☃xxxxxxxx = null;

            for (cj ☃xxxxxxxxx : ☃xxxxxxx) {
               double ☃xxxxxxxxxx = ☃xxxxxxxxx.i(☃);
               if (☃xxxxxxxxxx < ☃xxxx) {
                  ☃xxxx = ☃xxxxxxxxxx;
                  ☃xxxxxxxx = ☃xxxxxxxxx;
               }
            }

            return ☃xxxxxxxx;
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
         this.d = (aqs)☃.a(aqs.class, this.a());
         if (this.d == null) {
            this.d = new aqs(this.a());
            ☃.a(this.a(), this.d);
         } else {
            dn ☃ = this.d.a();

            for (String ☃x : ☃.c()) {
               eb ☃xx = ☃.a(☃x);
               if (☃xx.a() == 10) {
                  dn ☃xxx = (dn)☃xx;
                  if (☃xxx.c("ChunkX") && ☃xxx.c("ChunkZ")) {
                     int ☃xxxx = ☃xxx.f("ChunkX");
                     int ☃xxxxx = ☃xxx.f("ChunkZ");
                     aqu ☃xxxxxx = aqr.a(☃xxx, ☃);
                     if (☃xxxxxx != null) {
                        this.e.put(adg.a(☃xxxx, ☃xxxxx), ☃xxxxxx);
                     }
                  }
               }
            }
         }
      }
   }

   private void a(int var1, int var2, aqu var3) {
      this.d.a(☃.a(☃, ☃), ☃, ☃);
      this.d.c();
   }

   protected abstract boolean a(int var1, int var2);

   protected abstract aqu b(int var1, int var2);
}
