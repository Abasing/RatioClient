import java.util.Random;

public class aeo extends ady {
   protected boolean aD;

   protected aeo(int var1) {
      super(snowman);
      this.a(0.8F, 0.4F);
      this.a(e);
      this.au.add(new ady.c(tp.class, 5, 2, 6));
      this.as.A = -999;
      this.as.B = 4;
      this.as.C = 10;
   }

   @Override
   public agw.a a(Random var1, cj var2) {
      double snowman = af.a(snowman.n() / 200.0, snowman.p() / 200.0);
      if (snowman < -0.8) {
         int snowmanx = snowman.nextInt(4);
         switch (snowmanx) {
            case 0:
               return agw.a.g;
            case 1:
               return agw.a.f;
            case 2:
               return agw.a.i;
            case 3:
            default:
               return agw.a.h;
         }
      } else if (snowman.nextInt(3) > 0) {
         int snowmanx = snowman.nextInt(3);
         if (snowmanx == 0) {
            return agw.a.b;
         } else {
            return snowmanx == 1 ? agw.a.e : agw.a.j;
         }
      } else {
         return agw.a.a;
      }
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      double snowman = af.a((snowman.n() + 8) / 200.0, (snowman.p() + 8) / 200.0);
      if (snowman < -0.8) {
         this.as.B = 15;
         this.as.C = 5;
      } else {
         this.as.B = 4;
         this.as.C = 10;
         ag.a(agi.b.c);

         for (int snowmanx = 0; snowmanx < 7; snowmanx++) {
            int snowmanxx = snowman.nextInt(16) + 8;
            int snowmanxxx = snowman.nextInt(16) + 8;
            int snowmanxxxx = snowman.nextInt(snowman.m(snowman.a(snowmanxx, 0, snowmanxxx)).o() + 32);
            ag.b(snowman, snowman, snowman.a(snowmanxx, snowmanxxxx, snowmanxxx));
         }
      }

      if (this.aD) {
         ag.a(agi.b.a);

         for (int snowmanx = 0; snowmanx < 10; snowmanx++) {
            int snowmanxx = snowman.nextInt(16) + 8;
            int snowmanxxx = snowman.nextInt(16) + 8;
            int snowmanxxxx = snowman.nextInt(snowman.m(snowman.a(snowmanxx, 0, snowmanxxx)).o() + 32);
            ag.b(snowman, snowman, snowman.a(snowmanxx, snowmanxxxx, snowmanxxx));
         }
      }

      super.a(snowman, snowman, snowman);
   }

   @Override
   protected ady d(int var1) {
      aeo snowman = new aeo(snowman);
      snowman.a("Sunflower Plains");
      snowman.aD = true;
      snowman.b(9286496);
      snowman.aj = 14273354;
      return snowman;
   }
}
