import java.util.Random;

public class aer extends ady {
   private static final app aD = new app(false);

   protected aer(int var1) {
      super(snowman);
      this.au.add(new ady.c(tp.class, 1, 2, 6));
      this.as.A = 1;
      this.as.B = 4;
      this.as.C = 20;
   }

   @Override
   public aoh a(Random var1) {
      return (aoh)(snowman.nextInt(5) > 0 ? aD : this.aA);
   }

   @Override
   protected ady d(int var1) {
      ady snowman = new aer.a(snowman, this);
      snowman.ap = (this.ap + 1.0F) * 0.5F;
      snowman.an = this.an * 0.5F + 0.3F;
      snowman.ao = this.ao * 0.5F + 1.2F;
      return snowman;
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      ag.a(agi.b.c);

      for (int snowman = 0; snowman < 7; snowman++) {
         int snowmanx = snowman.nextInt(16) + 8;
         int snowmanxx = snowman.nextInt(16) + 8;
         int snowmanxxx = snowman.nextInt(snowman.m(snowman.a(snowmanx, 0, snowmanxx)).o() + 32);
         ag.b(snowman, snowman, snowman.a(snowmanx, snowmanxxx, snowmanxx));
      }

      super.a(snowman, snowman, snowman);
   }

   public static class a extends aem {
      public a(int var1, ady var2) {
         super(snowman, snowman);
         this.as.A = 2;
         this.as.B = 2;
         this.as.C = 5;
      }

      @Override
      public void a(adm var1, Random var2, ans var3, int var4, int var5, double var6) {
         this.ak = afi.c.Q();
         this.al = afi.d.Q();
         if (snowman > 1.75) {
            this.ak = afi.b.Q();
            this.al = afi.b.Q();
         } else if (snowman > -0.5) {
            this.ak = afi.d.Q().a(agf.a, agf.a.b);
         }

         this.b(snowman, snowman, snowman, snowman, snowman, snowman);
      }

      @Override
      public void a(adm var1, Random var2, cj var3) {
         this.as.a(snowman, snowman, this, snowman);
      }
   }
}
