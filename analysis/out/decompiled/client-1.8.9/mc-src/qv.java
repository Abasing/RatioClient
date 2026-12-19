import java.util.List;
import java.util.Random;

public class qv extends rd {
   private tm d;
   adm a;
   private tm e;
   int b;
   double c;

   public qv(tm var1, double var2) {
      this.d = ☃;
      this.a = ☃.o;
      this.c = ☃;
      this.a(3);
   }

   @Override
   public boolean a() {
      if (!this.d.cr()) {
         return false;
      } else {
         this.e = this.f();
         return this.e != null;
      }
   }

   @Override
   public boolean b() {
      return this.e.ai() && this.e.cr() && this.b < 60;
   }

   @Override
   public void d() {
      this.e = null;
      this.b = 0;
   }

   @Override
   public void e() {
      this.d.p().a(this.e, 10.0F, this.d.bQ());
      this.d.s().a(this.e, this.c);
      this.b++;
      if (this.b >= 60 && this.d.h(this.e) < 9.0) {
         this.g();
      }
   }

   private tm f() {
      float ☃ = 8.0F;
      List<tm> ☃x = this.a.a((Class<? extends tm>)this.d.getClass(), this.d.aR().b(☃, ☃, ☃));
      double ☃xx = Double.MAX_VALUE;
      tm ☃xxx = null;

      for (tm ☃xxxx : ☃x) {
         if (this.d.a(☃xxxx) && this.d.h(☃xxxx) < ☃xx) {
            ☃xxx = ☃xxxx;
            ☃xx = this.d.h(☃xxxx);
         }
      }

      return ☃xxx;
   }

   private void g() {
      ph ☃ = this.d.a((ph)this.e);
      if (☃ != null) {
         wn ☃x = this.d.cq();
         if (☃x == null && this.e.cq() != null) {
            ☃x = this.e.cq();
         }

         if (☃x != null) {
            ☃x.b(na.A);
            if (this.d instanceof to) {
               ☃x.b(mr.H);
            }
         }

         this.d.b(6000);
         this.e.b(6000);
         this.d.cs();
         this.e.cs();
         ☃.b(-24000);
         ☃.b(this.d.s, this.d.t, this.d.u, 0.0F, 0.0F);
         this.a.d(☃);
         Random ☃xx = this.d.bc();

         for (int ☃xxx = 0; ☃xxx < 7; ☃xxx++) {
            double ☃xxxx = ☃xx.nextGaussian() * 0.02;
            double ☃xxxxx = ☃xx.nextGaussian() * 0.02;
            double ☃xxxxxx = ☃xx.nextGaussian() * 0.02;
            double ☃xxxxxxx = ☃xx.nextDouble() * this.d.J * 2.0 - this.d.J;
            double ☃xxxxxxxx = 0.5 + ☃xx.nextDouble() * this.d.K;
            double ☃xxxxxxxxx = ☃xx.nextDouble() * this.d.J * 2.0 - this.d.J;
            this.a.a(cy.I, this.d.s + ☃xxxxxxx, this.d.t + ☃xxxxxxxx, this.d.u + ☃xxxxxxxxx, ☃xxxx, ☃xxxxx, ☃xxxxxx);
         }

         if (this.a.Q().b("doMobLoot")) {
            this.a.d(new pp(this.a, this.d.s, this.d.t, this.d.u, ☃xx.nextInt(7) + 1));
         }
      }
   }
}
