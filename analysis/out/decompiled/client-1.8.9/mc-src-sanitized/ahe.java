import java.util.Random;

public class ahe extends afh implements afj {
   public static final amk a = amk.a("snowy");

   protected ahe() {
      super(arm.b);
      this.j(this.M.b().a(a, false));
      this.a(true);
      this.a(yz.b);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      afh snowman = snowman.p(snowman.a()).c();
      return snowman.a(a, snowman == afi.aJ || snowman == afi.aH);
   }

   @Override
   public int H() {
      return adl.a(0.5, 1.0);
   }

   @Override
   public int h(alz var1) {
      return this.H();
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return aea.a(snowman, snowman);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         if (snowman.l(snowman.a()) < 4 && snowman.p(snowman.a()).c().p() > 2) {
            snowman.a(snowman, afi.d.Q());
         } else {
            if (snowman.l(snowman.a()) >= 9) {
               for (int snowman = 0; snowman < 4; snowman++) {
                  cj snowmanx = snowman.a(snowman.nextInt(3) - 1, snowman.nextInt(5) - 3, snowman.nextInt(3) - 1);
                  afh snowmanxx = snowman.p(snowmanx.a()).c();
                  alz snowmanxxx = snowman.p(snowmanx);
                  if (snowmanxxx.c() == afi.d && snowmanxxx.b(agf.a) == agf.a.a && snowman.l(snowmanx.a()) >= 4 && snowmanxx.p() <= 2) {
                     snowman.a(snowmanx, afi.c.Q());
                  }
               }
            }
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return afi.d.a(afi.d.Q().a(agf.a, agf.a.a), snowman, snowman);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return true;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      cj snowman = snowman.a();

      label38:
      for (int snowmanx = 0; snowmanx < 128; snowmanx++) {
         cj snowmanxx = snowman;

         for (int snowmanxxx = 0; snowmanxxx < snowmanx / 16; snowmanxxx++) {
            snowmanxx = snowmanxx.a(snowman.nextInt(3) - 1, (snowman.nextInt(3) - 1) * snowman.nextInt(3) / 2, snowman.nextInt(3) - 1);
            if (snowman.p(snowmanxx.b()).c() != afi.c || snowman.p(snowmanxx).c().v()) {
               continue label38;
            }
         }

         if (snowman.p(snowmanxx).c().J == arm.a) {
            if (snowman.nextInt(8) == 0) {
               agw.a snowmanxxxx = snowman.b(snowmanxx).a(snowman, snowmanxx);
               agw snowmanxxxxx = snowmanxxxx.a().a();
               alz snowmanxxxxxx = snowmanxxxxx.Q().a(snowmanxxxxx.n(), snowmanxxxx);
               if (snowmanxxxxx.f(snowman, snowmanxx, snowmanxxxxxx)) {
                  snowman.a(snowmanxx, snowmanxxxxxx, 3);
               }
            } else {
               alz snowmanxxxx = afi.H.Q().a(akc.a, akc.a.b);
               if (afi.H.f(snowman, snowmanxx, snowmanxxxx)) {
                  snowman.a(snowmanxx, snowmanxxxx, 3);
               }
            }
         }
      }
   }

   @Override
   public adf m() {
      return adf.b;
   }

   @Override
   public int c(alz var1) {
      return 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
