import java.util.Random;

public class aet extends ady {
   protected aet(int var1) {
      super(☃);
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
      double ☃ = af.a(☃.n() * 0.0225, ☃.p() * 0.0225);
      return ☃ < -0.1 ? 5011004 : 6975545;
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
      double ☃ = af.a(☃ * 0.25, ☃ * 0.25);
      if (☃ > 0.0) {
         int ☃x = ☃ & 15;
         int ☃xx = ☃ & 15;

         for (int ☃xxx = 255; ☃xxx >= 0; ☃xxx--) {
            if (☃.a(☃xx, ☃xxx, ☃x).c().t() != arm.a) {
               if (☃xxx == 62 && ☃.a(☃xx, ☃xxx, ☃x).c() != afi.j) {
                  ☃.a(☃xx, ☃xxx, ☃x, afi.j.Q());
                  if (☃ < 0.12) {
                     ☃.a(☃xx, ☃xxx + 1, ☃x, afi.bx.Q());
                  }
               }
               break;
            }
         }
      }

      this.b(☃, ☃, ☃, ☃, ☃, ☃);
   }
}
