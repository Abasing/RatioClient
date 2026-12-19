import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;

public class amd {
   private final Predicate<amc>[][][] a;
   private final int b;
   private final int c;
   private final int d;

   public amd(Predicate<amc>[][][] var1) {
      this.a = ☃;
      this.b = ☃.length;
      if (this.b > 0) {
         this.c = ☃[0].length;
         if (this.c > 0) {
            this.d = ☃[0][0].length;
         } else {
            this.d = 0;
         }
      } else {
         this.c = 0;
         this.d = 0;
      }
   }

   public int b() {
      return this.c;
   }

   public int c() {
      return this.d;
   }

   private amd.b a(cj var1, cq var2, cq var3, LoadingCache<cj, amc> var4) {
      for (int ☃ = 0; ☃ < this.d; ☃++) {
         for (int ☃x = 0; ☃x < this.c; ☃x++) {
            for (int ☃xx = 0; ☃xx < this.b; ☃xx++) {
               if (!this.a[☃xx][☃x][☃].apply(☃.getUnchecked(a(☃, ☃, ☃, ☃, ☃x, ☃xx)))) {
                  return null;
               }
            }
         }
      }

      return new amd.b(☃, ☃, ☃, ☃, this.d, this.c, this.b);
   }

   public amd.b a(adm var1, cj var2) {
      LoadingCache<cj, amc> ☃ = a(☃, false);
      int ☃x = Math.max(Math.max(this.d, this.c), this.b);

      for (cj ☃xx : cj.a(☃, ☃.a(☃x - 1, ☃x - 1, ☃x - 1))) {
         for (cq ☃xxx : cq.values()) {
            for (cq ☃xxxx : cq.values()) {
               if (☃xxxx != ☃xxx && ☃xxxx != ☃xxx.d()) {
                  amd.b ☃xxxxx = this.a(☃xx, ☃xxx, ☃xxxx, ☃);
                  if (☃xxxxx != null) {
                     return ☃xxxxx;
                  }
               }
            }
         }
      }

      return null;
   }

   public static LoadingCache<cj, amc> a(adm var0, boolean var1) {
      return CacheBuilder.newBuilder().build(new amd.a(☃, ☃));
   }

   protected static cj a(cj var0, cq var1, cq var2, int var3, int var4, int var5) {
      if (☃ != ☃ && ☃ != ☃.d()) {
         df ☃ = new df(☃.g(), ☃.h(), ☃.i());
         df ☃x = new df(☃.g(), ☃.h(), ☃.i());
         df ☃xx = ☃.d(☃x);
         return ☃.a(☃x.n() * -☃ + ☃xx.n() * ☃ + ☃.n() * ☃, ☃x.o() * -☃ + ☃xx.o() * ☃ + ☃.o() * ☃, ☃x.p() * -☃ + ☃xx.p() * ☃ + ☃.p() * ☃);
      } else {
         throw new IllegalArgumentException("Invalid forwards & up combination");
      }
   }

   static class a extends CacheLoader<cj, amc> {
      private final adm a;
      private final boolean b;

      public a(adm var1, boolean var2) {
         this.a = ☃;
         this.b = ☃;
      }

      public amc a(cj var1) throws Exception {
         return new amc(this.a, ☃, this.b);
      }
   }

   public static class b {
      private final cj a;
      private final cq b;
      private final cq c;
      private final LoadingCache<cj, amc> d;
      private final int e;
      private final int f;
      private final int g;

      public b(cj var1, cq var2, cq var3, LoadingCache<cj, amc> var4, int var5, int var6, int var7) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
         this.e = ☃;
         this.f = ☃;
         this.g = ☃;
      }

      public cj a() {
         return this.a;
      }

      public cq b() {
         return this.b;
      }

      public cq c() {
         return this.c;
      }

      public int d() {
         return this.e;
      }

      public int e() {
         return this.f;
      }

      public amc a(int var1, int var2, int var3) {
         return (amc)this.d.getUnchecked(amd.a(this.a, this.b(), this.c(), ☃, ☃, ☃));
      }

      @Override
      public String toString() {
         return Objects.toStringHelper(this).add("up", this.c).add("forwards", this.b).add("frontTopLeft", this.a).toString();
      }
   }
}
