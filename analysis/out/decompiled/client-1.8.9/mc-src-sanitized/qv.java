import java.util.List;
import java.util.Random;

public class qv extends rd {
   private tm d;
   adm a;
   private tm e;
   int b;
   double c;

   public qv(tm var1, double var2) {
      this.d = snowman;
      this.a = snowman.o;
      this.c = snowman;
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
      float snowman = 8.0F;
      List<tm> snowmanx = this.a.a((Class<? extends tm>)this.d.getClass(), this.d.aR().b(snowman, snowman, snowman));
      double snowmanxx = Double.MAX_VALUE;
      tm snowmanxxx = null;

      for (tm snowmanxxxx : snowmanx) {
         if (this.d.a(snowmanxxxx) && this.d.h(snowmanxxxx) < snowmanxx) {
            snowmanxxx = snowmanxxxx;
            snowmanxx = this.d.h(snowmanxxxx);
         }
      }

      return snowmanxxx;
   }

   private void g() {
      ph snowman = this.d.a((ph)this.e);
      if (snowman != null) {
         wn snowmanx = this.d.cq();
         if (snowmanx == null && this.e.cq() != null) {
            snowmanx = this.e.cq();
         }

         if (snowmanx != null) {
            snowmanx.b(na.A);
            if (this.d instanceof to) {
               snowmanx.b(mr.H);
            }
         }

         this.d.b(6000);
         this.e.b(6000);
         this.d.cs();
         this.e.cs();
         snowman.b(-24000);
         snowman.b(this.d.s, this.d.t, this.d.u, 0.0F, 0.0F);
         this.a.d(snowman);
         Random snowmanxx = this.d.bc();

         for (int snowmanxxx = 0; snowmanxxx < 7; snowmanxxx++) {
            double snowmanxxxx = snowmanxx.nextGaussian() * 0.02;
            double snowmanxxxxx = snowmanxx.nextGaussian() * 0.02;
            double snowmanxxxxxx = snowmanxx.nextGaussian() * 0.02;
            double snowmanxxxxxxx = snowmanxx.nextDouble() * this.d.J * 2.0 - this.d.J;
            double snowmanxxxxxxxx = 0.5 + snowmanxx.nextDouble() * this.d.K;
            double snowmanxxxxxxxxx = snowmanxx.nextDouble() * this.d.J * 2.0 - this.d.J;
            this.a.a(cy.I, this.d.s + snowmanxxxxxxx, this.d.t + snowmanxxxxxxxx, this.d.u + snowmanxxxxxxxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
         }

         if (this.a.Q().b("doMobLoot")) {
            this.a.d(new pp(this.a, this.d.s, this.d.t, this.d.u, snowmanxx.nextInt(7) + 1));
         }
      }
   }
}
