import java.util.Random;

public class aet extends ady {
   protected aet(int var1) {
      super(snowman);
      this.as.A = 2;
      this.as.B = 1;
      this.as.D = 1;
      this.as.E = 8;
      this.as.F = 10;
      this.as.J = 1;
      this.as.z = 4;
      this.as.I = 0;
      this.as.H = 0;
      this.as.C = 5;
      this.ar = 14745518;
      this.at.add(new ady.c(wb.class, 1, 1, 1));
   }

   @Override
   public aoh a(Random var1) {
      return this.aC;
   }

   @Override
   public int b(cj var1) {
      double snowman = af.a(snowman.n() * 0.0225, snowman.p() * 0.0225);
      return snowman < -0.1 ? 5011004 : 6975545;
   }

   @Override
   public int c(cj var1) {
      return 6975545;
   }

   @Override
   public agw.a a(Random var1, cj var2) {
      return agw.a.c;
   }

   @Override
   public void a(adm var1, Random var2, ans var3, int var4, int var5, double var6) {
      double snowman = af.a(snowman * 0.25, snowman * 0.25);
      if (snowman > 0.0) {
         int snowmanx = snowman & 15;
         int snowmanxx = snowman & 15;

         for (int snowmanxxx = 255; snowmanxxx >= 0; snowmanxxx--) {
            if (snowman.a(snowmanxx, snowmanxxx, snowmanx).c().t() != arm.a) {
               if (snowmanxxx == 62 && snowman.a(snowmanxx, snowmanxxx, snowmanx).c() != afi.j) {
                  snowman.a(snowmanxx, snowmanxxx, snowmanx, afi.j.Q());
                  if (snowman < 0.12) {
                     snowman.a(snowmanxx, snowmanxxx + 1, snowmanx, afi.bx.Q());
                  }
               }
               break;
            }
         }
      }

      this.b(snowman, snowman, snowman, snowman, snowman, snowman);
   }
}
