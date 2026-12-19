import com.google.common.base.Predicate;
import java.util.Random;

public class ajx extends afm implements afj {
   public static final amn a = amn.a("age", 0, 7);
   public static final aml b = aml.a("facing", new Predicate<cq>() {
      public boolean a(cq var1) {
         return snowman != cq.a;
      }
   });
   private final afh N;

   protected ajx(afh var1) {
      this.j(this.M.b().a(a, 0).a(b, cq.b));
      this.N = snowman;
      this.a(true);
      float snowman = 0.125F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, 0.25F, 0.5F + snowman);
      this.a(null);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      snowman = snowman.a(b, cq.b);

      for (cq snowman : cq.c.a) {
         if (snowman.p(snowman.a(snowman)).c() == this.N) {
            snowman = snowman.a(b, snowman);
            break;
         }
      }

      return snowman;
   }

   @Override
   protected boolean c(afh var1) {
      return snowman == afi.ak;
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      super.b(snowman, snowman, snowman, snowman);
      if (snowman.l(snowman.a()) >= 9) {
         float snowman = afz.a(this, snowman, snowman);
         if (snowman.nextInt((int)(25.0F / snowman) + 1) == 0) {
            int snowmanx = snowman.b(a);
            if (snowmanx < 7) {
               snowman = snowman.a(a, snowmanx + 1);
               snowman.a(snowman, snowman, 2);
            } else {
               for (cq snowmanxx : cq.c.a) {
                  if (snowman.p(snowman.a(snowmanxx)).c() == this.N) {
                     return;
                  }
               }

               snowman = snowman.a(cq.c.a.a(snowman));
               afh snowmanxxx = snowman.p(snowman.b()).c();
               if (snowman.p(snowman).c().J == arm.a && (snowmanxxx == afi.ak || snowmanxxx == afi.d || snowmanxxx == afi.c)) {
                  snowman.a(snowman, this.N.Q());
               }
            }
         }
      }
   }

   public void g(adm var1, cj var2, alz var3) {
      int snowman = snowman.b(a) + ns.a(snowman.s, 2, 5);
      snowman.a(snowman, snowman.a(a, Math.min(7, snowman)), 2);
   }

   @Override
   public int h(alz var1) {
      if (snowman.c() != this) {
         return super.h(snowman);
      } else {
         int snowman = snowman.b(a);
         int snowmanx = snowman * 32;
         int snowmanxx = 255 - snowman * 8;
         int snowmanxxx = snowman * 4;
         return snowmanx << 16 | snowmanxx << 8 | snowmanxxx;
      }
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return this.h(snowman.p(snowman));
   }

   @Override
   public void j() {
      float snowman = 0.125F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, 0.25F, 0.5F + snowman);
   }

   @Override
   public void a(adq var1, cj var2) {
      this.F = (snowman.p(snowman).b(a) * 2 + 2) / 16.0F;
      float snowman = 0.125F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, (float)this.F, 0.5F + snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      super.a(snowman, snowman, snowman, snowman, snowman);
      if (!snowman.D) {
         zw snowman = this.l();
         if (snowman != null) {
            int snowmanx = snowman.b(a);

            for (int snowmanxx = 0; snowmanxx < 3; snowmanxx++) {
               if (snowman.s.nextInt(15) <= snowmanx) {
                  a(snowman, snowman, new zx(snowman));
               }
            }
         }
      }
   }

   protected zw l() {
      if (this.N == afi.aU) {
         return zy.bg;
      } else {
         return this.N == afi.bk ? zy.bh : null;
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public zw c(adm var1, cj var2) {
      zw snowman = this.l();
      return snowman != null ? snowman : null;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return snowman.b(a) != 7;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      this.g(snowman, snowman, snowman);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
