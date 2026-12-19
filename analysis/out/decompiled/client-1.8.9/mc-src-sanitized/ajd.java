import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ajd extends akf {
   private static Map<adm, List<ajd.a>> b = Maps.newHashMap();
   private final boolean N;

   private boolean a(adm var1, cj var2, boolean var3) {
      if (!b.containsKey(snowman)) {
         b.put(snowman, Lists.newArrayList());
      }

      List<ajd.a> snowman = b.get(snowman);
      if (snowman) {
         snowman.add(new ajd.a(snowman, snowman.K()));
      }

      int snowmanx = 0;

      for (int snowmanxx = 0; snowmanxx < snowman.size(); snowmanxx++) {
         ajd.a snowmanxxx = snowman.get(snowmanxx);
         if (snowmanxxx.a.equals(snowman)) {
            if (++snowmanx >= 8) {
               return true;
            }
         }
      }

      return false;
   }

   protected ajd(boolean var1) {
      this.N = snowman;
      this.a(true);
      this.a(null);
   }

   @Override
   public int a(adm var1) {
      return 2;
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (this.N) {
         for (cq snowman : cq.values()) {
            snowman.c(snowman.a(snowman), this);
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (this.N) {
         for (cq snowman : cq.values()) {
            snowman.c(snowman.a(snowman), this);
         }
      }
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return this.N && snowman.b(a) != snowman ? 15 : 0;
   }

   private boolean g(adm var1, cj var2, alz var3) {
      cq snowman = snowman.b(a).d();
      return snowman.b(snowman.a(snowman), snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      boolean snowman = this.g(snowman, snowman, snowman);
      List<ajd.a> snowmanx = b.get(snowman);

      while (snowmanx != null && !snowmanx.isEmpty() && snowman.K() - snowmanx.get(0).b > 60L) {
         snowmanx.remove(0);
      }

      if (this.N) {
         if (snowman) {
            snowman.a(snowman, afi.aE.Q().a(a, snowman.b(a)), 3);
            if (this.a(snowman, snowman, true)) {
               snowman.a(snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F, "random.fizz", 0.5F, 2.6F + (snowman.s.nextFloat() - snowman.s.nextFloat()) * 0.8F);

               for (int snowmanxx = 0; snowmanxx < 5; snowmanxx++) {
                  double snowmanxxx = snowman.n() + snowman.nextDouble() * 0.6 + 0.2;
                  double snowmanxxxx = snowman.o() + snowman.nextDouble() * 0.6 + 0.2;
                  double snowmanxxxxx = snowman.p() + snowman.nextDouble() * 0.6 + 0.2;
                  snowman.a(cy.l, snowmanxxx, snowmanxxxx, snowmanxxxxx, 0.0, 0.0, 0.0);
               }

               snowman.a(snowman, snowman.p(snowman).c(), 160);
            }
         }
      } else if (!snowman && !this.a(snowman, snowman, false)) {
         snowman.a(snowman, afi.aF.Q().a(a, snowman.b(a)), 3);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(snowman, snowman, snowman)) {
         if (this.N == this.g(snowman, snowman, snowman)) {
            snowman.a(snowman, this, this.a(snowman));
         }
      }
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return snowman == cq.a ? this.a(snowman, snowman, snowman, snowman) : 0;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.aF);
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (this.N) {
         double snowman = snowman.n() + 0.5 + (snowman.nextDouble() - 0.5) * 0.2;
         double snowmanx = snowman.o() + 0.7 + (snowman.nextDouble() - 0.5) * 0.2;
         double snowmanxx = snowman.p() + 0.5 + (snowman.nextDouble() - 0.5) * 0.2;
         cq snowmanxxx = snowman.b(a);
         if (snowmanxxx.k().c()) {
            cq snowmanxxxx = snowmanxxx.d();
            double snowmanxxxxx = 0.27;
            snowman += 0.27 * snowmanxxxx.g();
            snowmanx += 0.22;
            snowmanxx += 0.27 * snowmanxxxx.i();
         }

         snowman.a(cy.E, snowman, snowmanx, snowmanxx, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.aF);
   }

   @Override
   public boolean b(afh var1) {
      return snowman == afi.aE || snowman == afi.aF;
   }

   static class a {
      cj a;
      long b;

      public a(cj var1, long var2) {
         this.a = snowman;
         this.b = snowman;
      }
   }
}
