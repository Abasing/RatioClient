import java.util.Random;

public class aej extends ady {
   private boolean aD;
   private static final alz aE = afi.r.Q().a(ail.b, aio.a.d);
   private static final alz aF = afi.t.Q().a(aik.Q, aio.a.d).a(ahs.b, false);
   private static final alz aG = afi.t.Q().a(aik.Q, aio.a.a).a(ahs.b, false);

   public aej(int var1, boolean var2) {
      super(☃);
      this.aD = ☃;
      if (☃) {
         this.as.A = 2;
      } else {
         this.as.A = 50;
      }

      this.as.C = 25;
      this.as.B = 4;
      if (!☃) {
         this.at.add(new ady.c(ts.class, 2, 1, 1));
      }

      this.au.add(new ady.c(tn.class, 10, 4, 4));
   }

   @Override
   public aoh a(Random var1) {
      if (☃.nextInt(10) == 0) {
         return this.aB;
      } else if (☃.nextInt(2) == 0) {
         return new aov(aE, aG);
      } else {
         return (aoh)(!this.aD && ☃.nextInt(3) == 0 ? new ape(false, 10, 20, aE, aF) : new apv(false, 4 + ☃.nextInt(7), aE, aF, true));
      }
   }

   @Override
   public aot b(Random var1) {
      return ☃.nextInt(4) == 0 ? new apu(akc.a.c) : new apu(akc.a.b);
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      super.a(☃, ☃, ☃);
      int ☃ = ☃.nextInt(16) + 8;
      int ☃x = ☃.nextInt(16) + 8;
      int ☃xx = ☃.nextInt(☃.m(☃.a(☃, 0, ☃x)).o() * 2);
      new aph().b(☃, ☃, ☃.a(☃, ☃xx, ☃x));
      apw ☃xxx = new apw();

      for (int ☃xxxx = 0; ☃xxxx < 50; ☃xxxx++) {
         ☃xx = ☃.nextInt(16) + 8;
         int ☃xxxxx = 128;
         int ☃xxxxxx = ☃.nextInt(16) + 8;
         ☃xxx.b(☃, ☃, ☃.a(☃xx, 128, ☃xxxxxx));
      }
   }
}
