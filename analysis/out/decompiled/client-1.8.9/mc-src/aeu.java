import java.util.Random;

public class aeu extends ady {
   private static final apk aD = new apk();
   private static final aps aE = new aps(false);
   private static final apf aF = new apf(false, false);
   private static final apf aG = new apf(false, true);
   private static final aok aH = new aok(afi.Y, 0);
   private int aI;

   public aeu(int var1, int var2) {
      super(☃);
      this.aI = ☃;
      this.au.add(new ady.c(ua.class, 8, 4, 4));
      this.as.A = 10;
      if (☃ != 1 && ☃ != 2) {
         this.as.C = 1;
         this.as.E = 1;
      } else {
         this.as.C = 7;
         this.as.D = 1;
         this.as.E = 3;
      }
   }

   @Override
   public aoh a(Random var1) {
      if ((this.aI == 1 || this.aI == 2) && ☃.nextInt(3) == 0) {
         return this.aI != 2 && ☃.nextInt(13) != 0 ? aF : aG;
      } else {
         return (aoh)(☃.nextInt(3) == 0 ? aD : aE);
      }
   }

   @Override
   public aot b(Random var1) {
      return ☃.nextInt(5) > 0 ? new apu(akc.a.c) : new apu(akc.a.b);
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      if (this.aI == 1 || this.aI == 2) {
         int ☃ = ☃.nextInt(3);

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            int ☃xx = ☃.nextInt(16) + 8;
            int ☃xxx = ☃.nextInt(16) + 8;
            cj ☃xxxx = ☃.m(☃.a(☃xx, 0, ☃xxx));
            aH.b(☃, ☃, ☃xxxx);
         }
      }

      ag.a(agi.b.d);

      for (int ☃ = 0; ☃ < 7; ☃++) {
         int ☃x = ☃.nextInt(16) + 8;
         int ☃xx = ☃.nextInt(16) + 8;
         int ☃xxx = ☃.nextInt(☃.m(☃.a(☃x, 0, ☃xx)).o() + 32);
         ag.b(☃, ☃, ☃.a(☃x, ☃xxx, ☃xx));
      }

      super.a(☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, Random var2, ans var3, int var4, int var5, double var6) {
      if (this.aI == 1 || this.aI == 2) {
         this.ak = afi.c.Q();
         this.al = afi.d.Q();
         if (☃ > 1.75) {
            this.ak = afi.d.Q().a(agf.a, agf.a.b);
         } else if (☃ > -0.95) {
            this.ak = afi.d.Q().a(agf.a, agf.a.c);
         }
      }

      this.b(☃, ☃, ☃, ☃, ☃, ☃);
   }

   @Override
   protected ady d(int var1) {
      return this.az == ady.V.az ? new aeu(☃, 2).a(5858897, true).a("Mega Spruce Taiga").a(5159473).a(0.25F, 0.8F).a(new ady.a(this.an, this.ao)) : super.d(☃);
   }
}
