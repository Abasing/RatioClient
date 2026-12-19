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
      this.a = snowman;
      this.b = snowman.length;
      if (this.b > 0) {
         this.c = snowman[0].length;
         if (this.c > 0) {
            this.d = snowman[0][0].length;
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
      for (int snowman = 0; snowman < this.d; snowman++) {
         for (int snowmanx = 0; snowmanx < this.c; snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < this.b; snowmanxx++) {
               if (!this.a[snowmanxx][snowmanx][snowman].apply(snowman.getUnchecked(a(snowman, snowman, snowman, snowman, snowmanx, snowmanxx)))) {
                  return null;
               }
            }
         }
      }

      return new amd.b(snowman, snowman, snowman, snowman, this.d, this.c, this.b);
   }

   public amd.b a(adm var1, cj var2) {
      LoadingCache<cj, amc> snowman = a(snowman, false);
      int snowmanx = Math.max(Math.max(this.d, this.c), this.b);

      for (cj snowmanxx : cj.a(snowman, snowman.a(snowmanx - 1, snowmanx - 1, snowmanx - 1))) {
         for (cq snowmanxxx : cq.values()) {
            for (cq snowmanxxxx : cq.values()) {
               if (snowmanxxxx != snowmanxxx && snowmanxxxx != snowmanxxx.d()) {
                  amd.b snowmanxxxxx = this.a(snowmanxx, snowmanxxx, snowmanxxxx, snowman);
                  if (snowmanxxxxx != null) {
                     return snowmanxxxxx;
                  }
               }
            }
         }
      }

      return null;
   }

   public static LoadingCache<cj, amc> a(adm var0, boolean var1) {
      return CacheBuilder.newBuilder().build(new amd.a(snowman, snowman));
   }

   protected static cj a(cj var0, cq var1, cq var2, int var3, int var4, int var5) {
      if (snowman != snowman && snowman != snowman.d()) {
         df snowman = new df(snowman.g(), snowman.h(), snowman.i());
         df snowmanx = new df(snowman.g(), snowman.h(), snowman.i());
         df snowmanxx = snowman.d(snowmanx);
         return snowman.a(snowmanx.n() * -snowman + snowmanxx.n() * snowman + snowman.n() * snowman, snowmanx.o() * -snowman + snowmanxx.o() * snowman + snowman.o() * snowman, snowmanx.p() * -snowman + snowmanxx.p() * snowman + snowman.p() * snowman);
      } else {
         throw new IllegalArgumentException("Invalid forwards & up combination");
      }
   }

   static class a extends CacheLoader<cj, amc> {
      private final adm a;
      private final boolean b;

      public a(adm var1, boolean var2) {
         this.a = snowman;
         this.b = snowman;
      }

      public amc a(cj var1) throws Exception {
         return new amc(this.a, snowman, this.b);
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
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
         this.e = snowman;
         this.f = snowman;
         this.g = snowman;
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
         return (amc)this.d.getUnchecked(amd.a(this.a, this.b(), this.c(), snowman, snowman, snowman));
      }

      @Override
      public String toString() {
         return Objects.toStringHelper(this).add("up", this.c).add("forwards", this.b).add("frontTopLeft", this.a).toString();
      }
   }
}
