import java.util.List;
import java.util.Random;

public class ajj extends afm implements afj {
   public static final amm<aio.a> a = amm.a("type", aio.a.class);
   public static final amn b = amn.a("stage", 0, 1);

   protected ajj() {
      this.j(this.M.b().a(a, aio.a.a).a(b, 0));
      float snowman = 0.4F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, snowman * 2.0F, 0.5F + snowman);
      this.a(yz.c);
   }

   @Override
   public String f() {
      return di.a(this.a() + "." + aio.a.a.d() + ".name");
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         super.b(snowman, snowman, snowman, snowman);
         if (snowman.l(snowman.a()) >= 9 && snowman.nextInt(7) == 0) {
            this.d(snowman, snowman, snowman, snowman);
         }
      }
   }

   public void d(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.b(b) == 0) {
         snowman.a(snowman, snowman.a(b), 4);
      } else {
         this.e(snowman, snowman, snowman, snowman);
      }
   }

   public void e(adm var1, cj var2, alz var3, Random var4) {
      aot snowman = (aot)(snowman.nextInt(10) == 0 ? new aoi(true) : new apv(true));
      int snowmanx = 0;
      int snowmanxx = 0;
      boolean snowmanxxx = false;
      switch ((aio.a)snowman.b(a)) {
         case b:
            label68:
            for (snowmanx = 0; snowmanx >= -1; snowmanx--) {
               for (snowmanxx = 0; snowmanxx >= -1; snowmanxx--) {
                  if (this.a(snowman, snowman, snowmanx, snowmanxx, aio.a.b)) {
                     snowman = new apf(false, snowman.nextBoolean());
                     snowmanxxx = true;
                     break label68;
                  }
               }
            }

            if (!snowmanxxx) {
               snowmanxx = 0;
               snowmanx = 0;
               snowman = new aps(true);
            }
            break;
         case c:
            snowman = new aoj(true, false);
            break;
         case d:
            alz snowmanxxxx = afi.r.Q().a(ail.b, aio.a.d);
            alz snowmanxxxxx = afi.t.Q().a(aik.Q, aio.a.d).a(ahs.b, false);

            label82:
            for (snowmanx = 0; snowmanx >= -1; snowmanx--) {
               for (snowmanxx = 0; snowmanxx >= -1; snowmanxx--) {
                  if (this.a(snowman, snowman, snowmanx, snowmanxx, aio.a.d)) {
                     snowman = new ape(true, 10, 20, snowmanxxxx, snowmanxxxxx);
                     snowmanxxx = true;
                     break label82;
                  }
               }
            }

            if (!snowmanxxx) {
               snowmanxx = 0;
               snowmanx = 0;
               snowman = new apv(true, 4 + snowman.nextInt(7), snowmanxxxx, snowmanxxxxx, false);
            }
            break;
         case e:
            snowman = new app(true);
            break;
         case f:
            label96:
            for (snowmanx = 0; snowmanx >= -1; snowmanx--) {
               for (snowmanxx = 0; snowmanxx >= -1; snowmanxx--) {
                  if (this.a(snowman, snowman, snowmanx, snowmanxx, aio.a.f)) {
                     snowman = new apn(true);
                     snowmanxxx = true;
                     break label96;
                  }
               }
            }

            if (!snowmanxxx) {
               return;
            }
         case a:
      }

      alz snowman = afi.a.Q();
      if (snowmanxxx) {
         snowman.a(snowman.a(snowmanx, 0, snowmanxx), snowman, 4);
         snowman.a(snowman.a(snowmanx + 1, 0, snowmanxx), snowman, 4);
         snowman.a(snowman.a(snowmanx, 0, snowmanxx + 1), snowman, 4);
         snowman.a(snowman.a(snowmanx + 1, 0, snowmanxx + 1), snowman, 4);
      } else {
         snowman.a(snowman, snowman, 4);
      }

      if (!snowman.b(snowman, snowman, snowman.a(snowmanx, 0, snowmanxx))) {
         if (snowmanxxx) {
            snowman.a(snowman.a(snowmanx, 0, snowmanxx), snowman, 4);
            snowman.a(snowman.a(snowmanx + 1, 0, snowmanxx), snowman, 4);
            snowman.a(snowman.a(snowmanx, 0, snowmanxx + 1), snowman, 4);
            snowman.a(snowman.a(snowmanx + 1, 0, snowmanxx + 1), snowman, 4);
         } else {
            snowman.a(snowman, snowman, 4);
         }
      }
   }

   private boolean a(adm var1, cj var2, int var3, int var4, aio.a var5) {
      return this.a(snowman, snowman.a(snowman, 0, snowman), snowman) && this.a(snowman, snowman.a(snowman + 1, 0, snowman), snowman) && this.a(snowman, snowman.a(snowman, 0, snowman + 1), snowman) && this.a(snowman, snowman.a(snowman + 1, 0, snowman + 1), snowman);
   }

   public boolean a(adm var1, cj var2, aio.a var3) {
      alz snowman = snowman.p(snowman);
      return snowman.c() == this && snowman.b(a) == snowman;
   }

   @Override
   public int a(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (aio.a snowman : aio.a.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return true;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return snowman.s.nextFloat() < 0.45;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      this.d(snowman, snowman, snowman, snowman);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, aio.a.a(snowman & 7)).a(b, (snowman & 8) >> 3);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).a();
      return snowman | snowman.b(b) << 3;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
