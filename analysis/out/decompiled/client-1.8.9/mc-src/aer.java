import java.util.Random;

public class aer extends ady {
   private static final app aD = new app(false);

   protected aer(int var1) {
      super(☃);
      this.au.add(new ady.c(tp.class, 1, 2, 6));
      this.as.A = 1;
      this.as.B = 4;
      this.as.C = 20;
   }

   @Override
   public aoh a(Random var1) {
      return (aoh)(☃.nextInt(5) > 0 ? aD : this.aA);
   }

   @Override
   protected ady d(int var1) {
      ady ☃ = new aer.a(☃, this);
      ☃.ap = (this.ap + 1.0F) * 0.5F;
      ☃.an = this.an * 0.5F + 0.3F;
      ☃.ao = this.ao * 0.5F + 1.2F;
      return ☃;
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      ag.a(agi.b.c);

      for (int ☃ = 0; ☃ < 7; ☃++) {
         int ☃x = ☃.nextInt(16) + 8;
         int ☃xx = ☃.nextInt(16) + 8;
         int ☃xxx = ☃.nextInt(☃.m(☃.a(☃x, 0, ☃xx)).o() + 32);
         ag.b(☃, ☃, ☃.a(☃x, ☃xxx, ☃xx));
      }

      super.a(☃, ☃, ☃);
   }

   public static class a extends aem {
      public a(int var1, ady var2) {
         super(☃, ☃);
         this.as.A = 2;
         this.as.B = 2;
         this.as.C = 5;
      }

      @Override
      public void a(adm var1, Random var2, ans var3, int var4, int var5, double var6) {
         this.ak = afi.c.Q();
         this.al = afi.d.Q();
         if (☃ > 1.75) {
            this.ak = afi.b.Q();
            this.al = afi.b.Q();
         } else if (☃ > -0.5) {
            this.ak = afi.d.Q().a(agf.a, agf.a.b);
         }

         this.b(☃, ☃, ☃, ☃, ☃, ☃);
      }

      @Override
      public void a(adm var1, Random var2, cj var3) {
         this.as.a(☃, ☃, this, ☃);
      }
   }
}
