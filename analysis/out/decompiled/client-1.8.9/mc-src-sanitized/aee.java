import java.util.Random;

public class aee extends ady {
   private aot aD = new apj(afi.be.Q().a(ahz.a, ahz.a.a), 9);
   private aps aE = new aps(false);
   private int aF = 0;
   private int aG = 1;
   private int aH = 2;
   private int aI = this.aF;

   protected aee(int var1, boolean var2) {
      super(snowman);
      if (snowman) {
         this.as.A = 3;
         this.aI = this.aG;
      }
   }

   @Override
   public aoh a(Random var1) {
      return (aoh)(snowman.nextInt(3) > 0 ? this.aE : super.a(snowman));
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      super.a(snowman, snowman, snowman);
      int snowman = 3 + snowman.nextInt(6);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         int snowmanxx = snowman.nextInt(16);
         int snowmanxxx = snowman.nextInt(28) + 4;
         int snowmanxxxx = snowman.nextInt(16);
         cj snowmanxxxxx = snowman.a(snowmanxx, snowmanxxx, snowmanxxxx);
         if (snowman.p(snowmanxxxxx).c() == afi.b) {
            snowman.a(snowmanxxxxx, afi.bP.Q(), 2);
         }
      }

      for (int snowmanxx = 0; snowmanxx < 7; snowmanxx++) {
         int snowmanxxx = snowman.nextInt(16);
         int snowmanxxxx = snowman.nextInt(64);
         int snowmanxxxxx = snowman.nextInt(16);
         this.aD.b(snowman, snowman, snowman.a(snowmanxxx, snowmanxxxx, snowmanxxxxx));
      }
   }

   @Override
   public void a(adm var1, Random var2, ans var3, int var4, int var5, double var6) {
      this.ak = afi.c.Q();
      this.al = afi.d.Q();
      if ((snowman < -1.0 || snowman > 2.0) && this.aI == this.aH) {
         this.ak = afi.n.Q();
         this.al = afi.n.Q();
      } else if (snowman > 1.0 && this.aI != this.aG) {
         this.ak = afi.b.Q();
         this.al = afi.b.Q();
      }

      this.b(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   private aee b(ady var1) {
      this.aI = this.aH;
      this.a(snowman.ai, true);
      this.a(snowman.ah + " M");
      this.a(new ady.a(snowman.an, snowman.ao));
      this.a(snowman.ap, snowman.aq);
      return this;
   }

   @Override
   protected ady d(int var1) {
      return new aee(snowman, false).b(this);
   }
}
