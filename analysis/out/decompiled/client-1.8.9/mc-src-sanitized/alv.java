import java.util.Random;

public class alv extends afc {
   public static final aml a = alt.a;
   public static final amm<alt.a> b = alt.b;

   public alv() {
      super(arm.H);
      this.j(this.M.b().a(a, cq.c).a(b, alt.a.a));
      this.c(-1.0F);
   }

   @Override
   public akw a(adm var1, int var2) {
      return null;
   }

   public static akw a(alz var0, cq var1, boolean var2, boolean var3) {
      return new alu(snowman, snowman, snowman, snowman);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw snowman = snowman.s(snowman);
      if (snowman instanceof alu) {
         ((alu)snowman).h();
      } else {
         super.b(snowman, snowman, snowman);
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return false;
   }

   @Override
   public boolean b(adm var1, cj var2, cq var3) {
      return false;
   }

   @Override
   public void d(adm var1, cj var2, alz var3) {
      cj snowman = snowman.a(snowman.b(a).d());
      alz snowmanx = snowman.p(snowman);
      if (snowmanx.c() instanceof als && snowmanx.b(als.b)) {
         snowman.g(snowman);
      }
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (!snowman.D && snowman.s(snowman) == null) {
         snowman.g(snowman);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!snowman.D) {
         alu snowman = this.e(snowman, snowman);
         if (snowman != null) {
            alz snowmanx = snowman.b();
            snowmanx.c().b(snowman, snowman, snowmanx, 0);
         }
      }
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      return null;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!snowman.D) {
         snowman.s(snowman);
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      alu snowman = this.e(snowman, snowman);
      if (snowman == null) {
         return null;
      } else {
         float snowmanx = snowman.a(0.0F);
         if (snowman.d()) {
            snowmanx = 1.0F - snowmanx;
         }

         return this.a(snowman, snowman, snowman.b(), snowmanx, snowman.e());
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      alu snowman = this.e(snowman, snowman);
      if (snowman != null) {
         alz snowmanx = snowman.b();
         afh snowmanxx = snowmanx.c();
         if (snowmanxx == this || snowmanxx.t() == arm.a) {
            return;
         }

         float snowmanxxx = snowman.a(0.0F);
         if (snowman.d()) {
            snowmanxxx = 1.0F - snowmanxxx;
         }

         snowmanxx.a(snowman, snowman);
         if (snowmanxx == afi.J || snowmanxx == afi.F) {
            snowmanxxx = 0.0F;
         }

         cq snowmanxxxx = snowman.e();
         this.B = snowmanxx.B() - snowmanxxxx.g() * snowmanxxx;
         this.C = snowmanxx.D() - snowmanxxxx.h() * snowmanxxx;
         this.D = snowmanxx.F() - snowmanxxxx.i() * snowmanxxx;
         this.E = snowmanxx.C() - snowmanxxxx.g() * snowmanxxx;
         this.F = snowmanxx.E() - snowmanxxxx.h() * snowmanxxx;
         this.G = snowmanxx.G() - snowmanxxxx.i() * snowmanxxx;
      }
   }

   public aug a(adm var1, cj var2, alz var3, float var4, cq var5) {
      if (snowman.c() != this && snowman.c().t() != arm.a) {
         aug snowman = snowman.c().a(snowman, snowman, snowman);
         if (snowman == null) {
            return null;
         } else {
            double snowmanx = snowman.a;
            double snowmanxx = snowman.b;
            double snowmanxxx = snowman.c;
            double snowmanxxxx = snowman.d;
            double snowmanxxxxx = snowman.e;
            double snowmanxxxxxx = snowman.f;
            if (snowman.g() < 0) {
               snowmanx -= snowman.g() * snowman;
            } else {
               snowmanxxxx -= snowman.g() * snowman;
            }

            if (snowman.h() < 0) {
               snowmanxx -= snowman.h() * snowman;
            } else {
               snowmanxxxxx -= snowman.h() * snowman;
            }

            if (snowman.i() < 0) {
               snowmanxxx -= snowman.i() * snowman;
            } else {
               snowmanxxxxxx -= snowman.i() * snowman;
            }

            return new aug(snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
         }
      } else {
         return null;
      }
   }

   private alu e(adq var1, cj var2) {
      akw snowman = snowman.s(snowman);
      return snowman instanceof alu ? (alu)snowman : null;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return null;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, alt.b(snowman)).a(b, (snowman & 8) > 0 ? alt.a.b : alt.a.a);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).a();
      if (snowman.b(b) == alt.a.b) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
