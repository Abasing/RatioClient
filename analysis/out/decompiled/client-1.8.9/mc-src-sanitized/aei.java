import java.util.Random;

public class aei extends ady {
   private boolean aD;
   private apb aE = new apb();
   private apa aF = new apa(4);

   public aei(int var1, boolean var2) {
      super(snowman);
      this.aD = snowman;
      if (snowman) {
         this.ak = afi.aJ.Q();
      }

      this.au.clear();
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      if (this.aD) {
         for (int snowman = 0; snowman < 3; snowman++) {
            int snowmanx = snowman.nextInt(16) + 8;
            int snowmanxx = snowman.nextInt(16) + 8;
            this.aE.b(snowman, snowman, snowman.m(snowman.a(snowmanx, 0, snowmanxx)));
         }

         for (int snowman = 0; snowman < 2; snowman++) {
            int snowmanx = snowman.nextInt(16) + 8;
            int snowmanxx = snowman.nextInt(16) + 8;
            this.aF.b(snowman, snowman, snowman.m(snowman.a(snowmanx, 0, snowmanxx)));
         }
      }

      super.a(snowman, snowman, snowman);
   }

   @Override
   public aoh a(Random var1) {
      return new aps(false);
   }

   @Override
   protected ady d(int var1) {
      ady snowman = new aei(snowman, true).a(13828095, true).a(this.ah + " Spikes").c().a(0.0F, 0.5F).a(new ady.a(this.an + 0.1F, this.ao + 0.1F));
      snowman.an = this.an + 0.3F;
      snowman.ao = this.ao + 0.4F;
      return snowman;
   }
}
