import java.util.Random;

public class aee extends ady {
   private aot aD = new apj(afi.be.Q().a(ahz.a, ahz.a.a), 9);
   private aps aE = new aps(false);
   private int aF = 0;
   private int aG = 1;
   private int aH = 2;
   private int aI = this.aF;

   protected aee(int var1, boolean var2) {
      super(☃);
      if (☃) {
         this.as.A = 3;
         this.aI = this.aG;
      }
   }

   @Override
   public aoh a(Random var1) {
      return (aoh)(☃.nextInt(3) > 0 ? this.aE : super.a(☃));
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      super.a(☃, ☃, ☃);
      int ☃ = 3 + ☃.nextInt(6);

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         int ☃xx = ☃.nextInt(16);
         int ☃xxx = ☃.nextInt(28) + 4;
         int ☃xxxx = ☃.nextInt(16);
         cj ☃xxxxx = ☃.a(☃xx, ☃xxx, ☃xxxx);
         if (☃.p(☃xxxxx).c() == afi.b) {
            ☃.a(☃xxxxx, afi.bP.Q(), 2);
         }
      }

      for (int ☃xx = 0; ☃xx < 7; ☃xx++) {
         int ☃xxx = ☃.nextInt(16);
         int ☃xxxx = ☃.nextInt(64);
         int ☃xxxxx = ☃.nextInt(16);
         this.aD.b(☃, ☃, ☃.a(☃xxx, ☃xxxx, ☃xxxxx));
      }
   }

   @Override
   public void a(adm var1, Random var2, ans var3, int var4, int var5, double var6) {
      this.ak = afi.c.Q();
      this.al = afi.d.Q();
      if ((☃ < -1.0 || ☃ > 2.0) && this.aI == this.aH) {
         this.ak = afi.n.Q();
         this.al = afi.n.Q();
      } else if (☃ > 1.0 && this.aI != this.aG) {
         this.ak = afi.b.Q();
         this.al = afi.b.Q();
      }

      this.b(☃, ☃, ☃, ☃, ☃, ☃);
   }

   private aee b(ady var1) {
      this.aI = this.aH;
      this.a(☃.ai, true);
      this.a(☃.ah + " M");
      this.a(new ady.a(☃.an, ☃.ao));
      this.a(☃.ap, ☃.aq);
      return this;
   }

   @Override
   protected ady d(int var1) {
      return new aee(☃, false).b(this);
   }
}
