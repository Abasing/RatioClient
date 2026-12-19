import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;

public class aqk extends aqq {
   private int f = 32;
   private int g = 5;
   public static final List<ady> d = Arrays.asList(ady.p, ady.N, ady.w, ady.z, ady.A);
   private static final List<ady.c> h = Lists.newArrayList();

   public aqk() {
   }

   public aqk(Map<String, String> var1) {
      this();

      for (Entry<String, String> snowman : snowman.entrySet()) {
         if (snowman.getKey().equals("spacing")) {
            this.f = ns.a(snowman.getValue(), this.f, 1);
         } else if (snowman.getKey().equals("separation")) {
            this.g = ns.a(snowman.getValue(), this.g, 1);
         }
      }
   }

   @Override
   public String a() {
      return "Monument";
   }

   @Override
   protected boolean a(int var1, int var2) {
      int snowman = snowman;
      int snowmanx = snowman;
      if (snowman < 0) {
         snowman -= this.f - 1;
      }

      if (snowman < 0) {
         snowman -= this.f - 1;
      }

      int snowmanxx = snowman / this.f;
      int snowmanxxx = snowman / this.f;
      Random snowmanxxxx = this.c.a(snowmanxx, snowmanxxx, 10387313);
      snowmanxx *= this.f;
      snowmanxxx *= this.f;
      snowmanxx += (snowmanxxxx.nextInt(this.f - this.g) + snowmanxxxx.nextInt(this.f - this.g)) / 2;
      snowmanxxx += (snowmanxxxx.nextInt(this.f - this.g) + snowmanxxxx.nextInt(this.f - this.g)) / 2;
      if (snowman == snowmanxx && snowmanx == snowmanxxx) {
         if (this.c.v().a(new cj(snowman * 16 + 8, 64, snowmanx * 16 + 8), null) != ady.N) {
            return false;
         }

         boolean snowmanxxxxx = this.c.v().a(snowman * 16 + 8, snowmanx * 16 + 8, 29, d);
         if (snowmanxxxxx) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected aqu b(int var1, int var2) {
      return new aqk.a(this.c, this.b, snowman, snowman);
   }

   public List<ady.c> b() {
      return h;
   }

   static {
      h.add(new ady.c(vt.class, 1, 2, 4));
   }

   public static class a extends aqu {
      private Set<adg> c = Sets.newHashSet();
      private boolean d;

      public a() {
      }

      public a(adm var1, Random var2, int var3, int var4) {
         super(snowman, snowman);
         this.b(snowman, snowman, snowman, snowman);
      }

      private void b(adm var1, Random var2, int var3, int var4) {
         snowman.setSeed(snowman.J());
         long snowman = snowman.nextLong();
         long snowmanx = snowman.nextLong();
         long snowmanxx = snowman * snowman;
         long snowmanxxx = snowman * snowmanx;
         snowman.setSeed(snowmanxx ^ snowmanxxx ^ snowman.J());
         int snowmanxxxx = snowman * 16 + 8 - 29;
         int snowmanxxxxx = snowman * 16 + 8 - 29;
         cq snowmanxxxxxx = cq.c.a.a(snowman);
         this.a.add(new aql.h(snowman, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx));
         this.c();
         this.d = true;
      }

      @Override
      public void a(adm var1, Random var2, aqe var3) {
         if (!this.d) {
            this.a.clear();
            this.b(snowman, snowman, this.e(), this.f());
         }

         super.a(snowman, snowman, snowman);
      }

      @Override
      public boolean a(adg var1) {
         return this.c.contains(snowman) ? false : super.a(snowman);
      }

      @Override
      public void b(adg var1) {
         super.b(snowman);
         this.c.add(snowman);
      }

      @Override
      public void a(dn var1) {
         super.a(snowman);
         du snowman = new du();

         for (adg snowmanx : this.c) {
            dn snowmanxx = new dn();
            snowmanxx.a("X", snowmanx.a);
            snowmanxx.a("Z", snowmanx.b);
            snowman.a(snowmanxx);
         }

         snowman.a("Processed", snowman);
      }

      @Override
      public void b(dn var1) {
         super.b(snowman);
         if (snowman.b("Processed", 9)) {
            du snowman = snowman.c("Processed", 10);

            for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
               dn snowmanxx = snowman.b(snowmanx);
               this.c.add(new adg(snowmanxx.f("X"), snowmanxx.f("Z")));
            }
         }
      }
   }
}
