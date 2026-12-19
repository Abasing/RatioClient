import java.util.Random;

public class aei extends ady {
   private boolean aD;
   private apb aE = new apb();
   private apa aF = new apa(4);

   public aei(int var1, boolean var2) {
      super(☃);
      this.aD = ☃;
      if (☃) {
         this.ak = afi.aJ.Q();
      }

      this.au.clear();
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      if (this.aD) {
         for (int ☃ = 0; ☃ < 3; ☃++) {
            int ☃x = ☃.nextInt(16) + 8;
            int ☃xx = ☃.nextInt(16) + 8;
            this.aE.b(☃, ☃, ☃.m(☃.a(☃x, 0, ☃xx)));
         }

         for (int ☃ = 0; ☃ < 2; ☃++) {
            int ☃x = ☃.nextInt(16) + 8;
            int ☃xx = ☃.nextInt(16) + 8;
            this.aF.b(☃, ☃, ☃.m(☃.a(☃x, 0, ☃xx)));
         }
      }

      super.a(☃, ☃, ☃);
   }

   @Override
   public aoh a(Random var1) {
      return new aps(false);
   }

   @Override
   protected ady d(int var1) {
      ady ☃ = new aei(☃, true).a(13828095, true).a(this.ah + " Spikes").c().a(0.0F, 0.5F).a(new ady.a(this.an + 0.1F, this.ao + 0.1F));
      ☃.an = this.an + 0.3F;
      ☃.ao = this.ao + 0.4F;
      return ☃;
   }
}
