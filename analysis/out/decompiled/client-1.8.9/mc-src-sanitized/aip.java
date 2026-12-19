import com.google.common.cache.LoadingCache;
import java.util.Random;

public class aip extends ahj {
   public static final amm<cq.a> a = amm.a("axis", cq.a.class, cq.a.a, cq.a.c);

   public aip() {
      super(arm.E, false);
      this.j(this.M.b().a(a, cq.a.a));
      this.a(true);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      super.b(snowman, snowman, snowman, snowman);
      if (snowman.t.d() && snowman.Q().b("doMobSpawning") && snowman.nextInt(2000) < snowman.aa().a()) {
         int snowman = snowman.o();
         cj snowmanx = snowman;

         while (!adm.a(snowman, snowmanx) && snowmanx.o() > 0) {
            snowmanx = snowmanx.b();
         }

         if (snowman > 0 && !snowman.p(snowmanx.a()).c().v()) {
            pk snowmanxx = aax.a(snowman, 57, snowmanx.n() + 0.5, snowmanx.o() + 1.1, snowmanx.p() + 0.5);
            if (snowmanxx != null) {
               snowmanxx.aj = snowmanxx.aq();
            }
         }
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public void a(adq var1, cj var2) {
      cq.a snowman = snowman.p(snowman).b(a);
      float snowmanx = 0.125F;
      float snowmanxx = 0.125F;
      if (snowman == cq.a.a) {
         snowmanx = 0.5F;
      }

      if (snowman == cq.a.c) {
         snowmanxx = 0.5F;
      }

      this.a(0.5F - snowmanx, 0.0F, 0.5F - snowmanxx, 0.5F + snowmanx, 1.0F, 0.5F + snowmanxx);
   }

   public static int a(cq.a var0) {
      if (snowman == cq.a.a) {
         return 1;
      } else {
         return snowman == cq.a.c ? 2 : 0;
      }
   }

   @Override
   public boolean d() {
      return false;
   }

   public boolean e(adm var1, cj var2) {
      aip.a snowman = new aip.a(snowman, snowman, cq.a.a);
      if (snowman.d() && snowman.e == 0) {
         snowman.e();
         return true;
      } else {
         aip.a snowmanx = new aip.a(snowman, snowman, cq.a.c);
         if (snowmanx.d() && snowmanx.e == 0) {
            snowmanx.e();
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      cq.a snowman = snowman.b(a);
      if (snowman == cq.a.a) {
         aip.a snowmanx = new aip.a(snowman, snowman, cq.a.a);
         if (!snowmanx.d() || snowmanx.e < snowmanx.h * snowmanx.g) {
            snowman.a(snowman, afi.a.Q());
         }
      } else if (snowman == cq.a.c) {
         aip.a snowmanx = new aip.a(snowman, snowman, cq.a.c);
         if (!snowmanx.d() || snowmanx.e < snowmanx.h * snowmanx.g) {
            snowman.a(snowman, afi.a.Q());
         }
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      cq.a snowman = null;
      alz snowmanx = snowman.p(snowman);
      if (snowman.p(snowman).c() == this) {
         snowman = snowmanx.b(a);
         if (snowman == null) {
            return false;
         }

         if (snowman == cq.a.c && snowman != cq.f && snowman != cq.e) {
            return false;
         }

         if (snowman == cq.a.a && snowman != cq.d && snowman != cq.c) {
            return false;
         }
      }

      boolean snowmanxx = snowman.p(snowman.e()).c() == this && snowman.p(snowman.f(2)).c() != this;
      boolean snowmanxxx = snowman.p(snowman.f()).c() == this && snowman.p(snowman.g(2)).c() != this;
      boolean snowmanxxxx = snowman.p(snowman.c()).c() == this && snowman.p(snowman.d(2)).c() != this;
      boolean snowmanxxxxx = snowman.p(snowman.d()).c() == this && snowman.p(snowman.e(2)).c() != this;
      boolean snowmanxxxxxx = snowmanxx || snowmanxxx || snowman == cq.a.a;
      boolean snowmanxxxxxxx = snowmanxxxx || snowmanxxxxx || snowman == cq.a.c;
      if (snowmanxxxxxx && snowman == cq.e) {
         return true;
      } else if (snowmanxxxxxx && snowman == cq.f) {
         return true;
      } else {
         return snowmanxxxxxxx && snowman == cq.c ? true : snowmanxxxxxxx && snowman == cq.d;
      }
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public adf m() {
      return adf.d;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (snowman.m == null && snowman.l == null) {
         snowman.d(snowman);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.nextInt(100) == 0) {
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "portal.portal", 0.5F, snowman.nextFloat() * 0.4F + 0.8F, false);
      }

      for (int snowman = 0; snowman < 4; snowman++) {
         double snowmanx = snowman.n() + snowman.nextFloat();
         double snowmanxx = snowman.o() + snowman.nextFloat();
         double snowmanxxx = snowman.p() + snowman.nextFloat();
         double snowmanxxxx = (snowman.nextFloat() - 0.5) * 0.5;
         double snowmanxxxxx = (snowman.nextFloat() - 0.5) * 0.5;
         double snowmanxxxxxx = (snowman.nextFloat() - 0.5) * 0.5;
         int snowmanxxxxxxx = snowman.nextInt(2) * 2 - 1;
         if (snowman.p(snowman.e()).c() != this && snowman.p(snowman.f()).c() != this) {
            snowmanx = snowman.n() + 0.5 + 0.25 * snowmanxxxxxxx;
            snowmanxxxx = snowman.nextFloat() * 2.0F * snowmanxxxxxxx;
         } else {
            snowmanxxx = snowman.p() + 0.5 + 0.25 * snowmanxxxxxxx;
            snowmanxxxxxx = snowman.nextFloat() * 2.0F * snowmanxxxxxxx;
         }

         snowman.a(cy.y, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
      }
   }

   @Override
   public zw c(adm var1, cj var2) {
      return null;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (snowman & 3) == 2 ? cq.a.c : cq.a.a);
   }

   @Override
   public int c(alz var1) {
      return a(snowman.b(a));
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   public amd.b f(adm var1, cj var2) {
      cq.a snowman = cq.a.c;
      aip.a snowmanx = new aip.a(snowman, snowman, cq.a.a);
      LoadingCache<cj, amc> snowmanxx = amd.a(snowman, true);
      if (!snowmanx.d()) {
         snowman = cq.a.a;
         snowmanx = new aip.a(snowman, snowman, cq.a.c);
      }

      if (!snowmanx.d()) {
         return new amd.b(snowman, cq.c, cq.b, snowmanxx, 1, 1, 1);
      } else {
         int[] snowmanxxx = new int[cq.b.values().length];
         cq snowmanxxxx = snowmanx.c.f();
         cj snowmanxxxxx = snowmanx.f.b(snowmanx.a() - 1);

         for (cq.b snowmanxxxxxx : cq.b.values()) {
            amd.b snowmanxxxxxxx = new amd.b(snowmanxxxx.c() == snowmanxxxxxx ? snowmanxxxxx : snowmanxxxxx.a(snowmanx.c, snowmanx.b() - 1), cq.a(snowmanxxxxxx, snowman), cq.b, snowmanxx, snowmanx.b(), snowmanx.a(), 1);

            for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowmanx.b(); snowmanxxxxxxxx++) {
               for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < snowmanx.a(); snowmanxxxxxxxxx++) {
                  amc snowmanxxxxxxxxxx = snowmanxxxxxxx.a(snowmanxxxxxxxx, snowmanxxxxxxxxx, 1);
                  if (snowmanxxxxxxxxxx.a() != null && snowmanxxxxxxxxxx.a().c().t() != arm.a) {
                     snowmanxxx[snowmanxxxxxx.ordinal()]++;
                  }
               }
            }
         }

         cq.b snowmanxxxxxx = cq.b.a;

         for (cq.b snowmanxxxxxxx : cq.b.values()) {
            if (snowmanxxx[snowmanxxxxxxx.ordinal()] < snowmanxxx[snowmanxxxxxx.ordinal()]) {
               snowmanxxxxxx = snowmanxxxxxxx;
            }
         }

         return new amd.b(snowmanxxxx.c() == snowmanxxxxxx ? snowmanxxxxx : snowmanxxxxx.a(snowmanx.c, snowmanx.b() - 1), cq.a(snowmanxxxxxx, snowman), cq.b, snowmanxx, snowmanx.b(), snowmanx.a(), 1);
      }
   }

   public static class a {
      private final adm a;
      private final cq.a b;
      private final cq c;
      private final cq d;
      private int e = 0;
      private cj f;
      private int g;
      private int h;

      public a(adm var1, cj var2, cq.a var3) {
         this.a = snowman;
         this.b = snowman;
         if (snowman == cq.a.a) {
            this.d = cq.f;
            this.c = cq.e;
         } else {
            this.d = cq.c;
            this.c = cq.d;
         }

         cj snowman = snowman;

         while (snowman.o() > snowman.o() - 21 && snowman.o() > 0 && this.a(snowman.p(snowman.b()).c())) {
            snowman = snowman.b();
         }

         int snowmanx = this.a(snowman, this.d) - 1;
         if (snowmanx >= 0) {
            this.f = snowman.a(this.d, snowmanx);
            this.h = this.a(this.f, this.c);
            if (this.h < 2 || this.h > 21) {
               this.f = null;
               this.h = 0;
            }
         }

         if (this.f != null) {
            this.g = this.c();
         }
      }

      protected int a(cj var1, cq var2) {
         int snowman;
         for (snowman = 0; snowman < 22; snowman++) {
            cj snowmanx = snowman.a(snowman, snowman);
            if (!this.a(this.a.p(snowmanx).c()) || this.a.p(snowmanx.b()).c() != afi.Z) {
               break;
            }
         }

         afh snowmanx = this.a.p(snowman.a(snowman, snowman)).c();
         return snowmanx == afi.Z ? snowman : 0;
      }

      public int a() {
         return this.g;
      }

      public int b() {
         return this.h;
      }

      protected int c() {
         label56:
         for (this.g = 0; this.g < 21; this.g++) {
            for (int snowman = 0; snowman < this.h; snowman++) {
               cj snowmanx = this.f.a(this.c, snowman).b(this.g);
               afh snowmanxx = this.a.p(snowmanx).c();
               if (!this.a(snowmanxx)) {
                  break label56;
               }

               if (snowmanxx == afi.aY) {
                  this.e++;
               }

               if (snowman == 0) {
                  snowmanxx = this.a.p(snowmanx.a(this.d)).c();
                  if (snowmanxx != afi.Z) {
                     break label56;
                  }
               } else if (snowman == this.h - 1) {
                  snowmanxx = this.a.p(snowmanx.a(this.c)).c();
                  if (snowmanxx != afi.Z) {
                     break label56;
                  }
               }
            }
         }

         for (int snowman = 0; snowman < this.h; snowman++) {
            if (this.a.p(this.f.a(this.c, snowman).b(this.g)).c() != afi.Z) {
               this.g = 0;
               break;
            }
         }

         if (this.g <= 21 && this.g >= 3) {
            return this.g;
         } else {
            this.f = null;
            this.h = 0;
            this.g = 0;
            return 0;
         }
      }

      protected boolean a(afh var1) {
         return snowman.J == arm.a || snowman == afi.ab || snowman == afi.aY;
      }

      public boolean d() {
         return this.f != null && this.h >= 2 && this.h <= 21 && this.g >= 3 && this.g <= 21;
      }

      public void e() {
         for (int snowman = 0; snowman < this.h; snowman++) {
            cj snowmanx = this.f.a(this.c, snowman);

            for (int snowmanxx = 0; snowmanxx < this.g; snowmanxx++) {
               this.a.a(snowmanx.b(snowmanxx), afi.aY.Q().a(aip.a, this.b), 2);
            }
         }
      }
   }
}
