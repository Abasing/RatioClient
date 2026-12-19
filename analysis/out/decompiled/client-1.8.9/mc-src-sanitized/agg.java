import java.util.Random;

public class agg extends afc {
   public static final aml a = aml.a("facing");
   public static final amk b = amk.a("triggered");
   public static final cp<zw, cr> N = new cp<>(new cn());
   protected Random O = new Random();

   protected agg() {
      super(arm.e);
      this.j(this.M.b().a(a, cq.c).a(b, false));
      this.a(yz.d);
   }

   @Override
   public int a(adm var1) {
      return 4;
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      super.c(snowman, snowman, snowman);
      this.e(snowman, snowman, snowman);
   }

   private void e(adm var1, cj var2, alz var3) {
      if (!snowman.D) {
         cq snowman = snowman.b(a);
         boolean snowmanx = snowman.p(snowman.c()).c().o();
         boolean snowmanxx = snowman.p(snowman.d()).c().o();
         if (snowman == cq.c && snowmanx && !snowmanxx) {
            snowman = cq.d;
         } else if (snowman == cq.d && snowmanxx && !snowmanx) {
            snowman = cq.c;
         } else {
            boolean snowmanxxx = snowman.p(snowman.e()).c().o();
            boolean snowmanxxxx = snowman.p(snowman.f()).c().o();
            if (snowman == cq.e && snowmanxxx && !snowmanxxxx) {
               snowman = cq.f;
            } else if (snowman == cq.f && snowmanxxxx && !snowmanxxx) {
               snowman = cq.e;
            }
         }

         snowman.a(snowman, snowman.a(a, snowman).a(b, false), 2);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof alc) {
            snowman.a((og)((alc)snowman));
            if (snowman instanceof ald) {
               snowman.b(na.O);
            } else {
               snowman.b(na.Q);
            }
         }

         return true;
      }
   }

   protected void f(adm var1, cj var2) {
      cl snowman = new cl(snowman, snowman);
      alc snowmanx = snowman.h();
      if (snowmanx != null) {
         int snowmanxx = snowmanx.m();
         if (snowmanxx < 0) {
            snowman.b(1001, snowman, 0);
         } else {
            zx snowmanxxx = snowmanx.a(snowmanxx);
            cr snowmanxxxx = this.a(snowmanxxx);
            if (snowmanxxxx != cr.a) {
               zx snowmanxxxxx = snowmanxxxx.a(snowman, snowmanxxx);
               snowmanx.a(snowmanxx, snowmanxxxxx.b <= 0 ? null : snowmanxxxxx);
            }
         }
      }
   }

   protected cr a(zx var1) {
      return N.a(snowman == null ? null : snowman.b());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      boolean snowman = snowman.z(snowman) || snowman.z(snowman.a());
      boolean snowmanx = snowman.b(b);
      if (snowman && !snowmanx) {
         snowman.a(snowman, this, this.a(snowman));
         snowman.a(snowman, snowman.a(b, true), 4);
      } else if (!snowman && snowmanx) {
         snowman.a(snowman, snowman.a(b, false), 4);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         this.f(snowman, snowman);
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alc();
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, als.a(snowman, snowman, snowman)).a(b, false);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      snowman.a(snowman, snowman.a(a, als.a(snowman, snowman, snowman)), 2);
      if (snowman.s()) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof alc) {
            ((alc)snowman).a(snowman.q());
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw snowman = snowman.s(snowman);
      if (snowman instanceof alc) {
         oi.a(snowman, snowman, (alc)snowman);
         snowman.e(snowman, this);
      }

      super.b(snowman, snowman, snowman);
   }

   public static cz a(ck var0) {
      cq snowman = b(snowman.f());
      double snowmanx = snowman.a() + 0.7 * snowman.g();
      double snowmanxx = snowman.b() + 0.7 * snowman.h();
      double snowmanxxx = snowman.c() + 0.7 * snowman.i();
      return new da(snowmanx, snowmanxx, snowmanxxx);
   }

   public static cq b(int var0) {
      return cq.a(snowman & 7);
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      return xi.a(snowman.s(snowman));
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public alz b(alz var1) {
      return this.Q().a(a, cq.d);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, b(snowman)).a(b, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).a();
      if (snowman.b(b)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
