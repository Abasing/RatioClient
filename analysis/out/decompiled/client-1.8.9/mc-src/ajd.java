import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ajd extends akf {
   private static Map<adm, List<ajd.a>> b = Maps.newHashMap();
   private final boolean N;

   private boolean a(adm var1, cj var2, boolean var3) {
      if (!b.containsKey(☃)) {
         b.put(☃, Lists.newArrayList());
      }

      List<ajd.a> ☃ = b.get(☃);
      if (☃) {
         ☃.add(new ajd.a(☃, ☃.K()));
      }

      int ☃x = 0;

      for (int ☃xx = 0; ☃xx < ☃.size(); ☃xx++) {
         ajd.a ☃xxx = ☃.get(☃xx);
         if (☃xxx.a.equals(☃)) {
            if (++☃x >= 8) {
               return true;
            }
         }
      }

      return false;
   }

   protected ajd(boolean var1) {
      this.N = ☃;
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
         for (cq ☃ : cq.values()) {
            ☃.c(☃.a(☃), this);
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (this.N) {
         for (cq ☃ : cq.values()) {
            ☃.c(☃.a(☃), this);
         }
      }
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return this.N && ☃.b(a) != ☃ ? 15 : 0;
   }

   private boolean g(adm var1, cj var2, alz var3) {
      cq ☃ = ☃.b(a).d();
      return ☃.b(☃.a(☃), ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      boolean ☃ = this.g(☃, ☃, ☃);
      List<ajd.a> ☃x = b.get(☃);

      while (☃x != null && !☃x.isEmpty() && ☃.K() - ☃x.get(0).b > 60L) {
         ☃x.remove(0);
      }

      if (this.N) {
         if (☃) {
            ☃.a(☃, afi.aE.Q().a(a, ☃.b(a)), 3);
            if (this.a(☃, ☃, true)) {
               ☃.a(☃.n() + 0.5F, ☃.o() + 0.5F, ☃.p() + 0.5F, "random.fizz", 0.5F, 2.6F + (☃.s.nextFloat() - ☃.s.nextFloat()) * 0.8F);

               for (int ☃xx = 0; ☃xx < 5; ☃xx++) {
                  double ☃xxx = ☃.n() + ☃.nextDouble() * 0.6 + 0.2;
                  double ☃xxxx = ☃.o() + ☃.nextDouble() * 0.6 + 0.2;
                  double ☃xxxxx = ☃.p() + ☃.nextDouble() * 0.6 + 0.2;
                  ☃.a(cy.l, ☃xxx, ☃xxxx, ☃xxxxx, 0.0, 0.0, 0.0);
               }

               ☃.a(☃, ☃.p(☃).c(), 160);
            }
         }
      } else if (!☃ && !this.a(☃, ☃, false)) {
         ☃.a(☃, afi.aF.Q().a(a, ☃.b(a)), 3);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(☃, ☃, ☃)) {
         if (this.N == this.g(☃, ☃, ☃)) {
            ☃.a(☃, this, this.a(☃));
         }
      }
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return ☃ == cq.a ? this.a(☃, ☃, ☃, ☃) : 0;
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
         double ☃ = ☃.n() + 0.5 + (☃.nextDouble() - 0.5) * 0.2;
         double ☃x = ☃.o() + 0.7 + (☃.nextDouble() - 0.5) * 0.2;
         double ☃xx = ☃.p() + 0.5 + (☃.nextDouble() - 0.5) * 0.2;
         cq ☃xxx = ☃.b(a);
         if (☃xxx.k().c()) {
            cq ☃xxxx = ☃xxx.d();
            double ☃xxxxx = 0.27;
            ☃ += 0.27 * ☃xxxx.g();
            ☃x += 0.22;
            ☃xx += 0.27 * ☃xxxx.i();
         }

         ☃.a(cy.E, ☃, ☃x, ☃xx, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.aF);
   }

   @Override
   public boolean b(afh var1) {
      return ☃ == afi.aE || ☃ == afi.aF;
   }

   static class a {
      cj a;
      long b;

      public a(cj var1, long var2) {
         this.a = ☃;
         this.b = ☃;
      }
   }
}
