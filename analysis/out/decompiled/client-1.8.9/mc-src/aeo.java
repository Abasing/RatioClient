import java.util.Random;

public class aeo extends ady {
   protected boolean aD;

   protected aeo(int var1) {
      super(☃);
      this.a(0.8F, 0.4F);
      this.a(e);
      this.au.add(new ady.c(tp.class, 5, 2, 6));
      this.as.A = -999;
      this.as.B = 4;
      this.as.C = 10;
   }

   @Override
   public agw.a a(Random var1, cj var2) {
      double ☃ = af.a(☃.n() / 200.0, ☃.p() / 200.0);
      if (☃ < -0.8) {
         int ☃x = ☃.nextInt(4);
         switch (☃x) {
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
      } else if (☃.nextInt(3) > 0) {
         int ☃x = ☃.nextInt(3);
         if (☃x == 0) {
            return agw.a.b;
         } else {
            return ☃x == 1 ? agw.a.e : agw.a.j;
         }
      } else {
         return agw.a.a;
      }
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      double ☃ = af.a((☃.n() + 8) / 200.0, (☃.p() + 8) / 200.0);
      if (☃ < -0.8) {
         this.as.B = 15;
         this.as.C = 5;
      } else {
         this.as.B = 4;
         this.as.C = 10;
         ag.a(agi.b.c);

         for (int ☃x = 0; ☃x < 7; ☃x++) {
            int ☃xx = ☃.nextInt(16) + 8;
            int ☃xxx = ☃.nextInt(16) + 8;
            int ☃xxxx = ☃.nextInt(☃.m(☃.a(☃xx, 0, ☃xxx)).o() + 32);
            ag.b(☃, ☃, ☃.a(☃xx, ☃xxxx, ☃xxx));
         }
      }

      if (this.aD) {
         ag.a(agi.b.a);

         for (int ☃x = 0; ☃x < 10; ☃x++) {
            int ☃xx = ☃.nextInt(16) + 8;
            int ☃xxx = ☃.nextInt(16) + 8;
            int ☃xxxx = ☃.nextInt(☃.m(☃.a(☃xx, 0, ☃xxx)).o() + 32);
            ag.b(☃, ☃, ☃.a(☃xx, ☃xxxx, ☃xxx));
         }
      }

      super.a(☃, ☃, ☃);
   }

   @Override
   protected ady d(int var1) {
      aeo ☃ = new aeo(☃);
      ☃.a("Sunflower Plains");
      ☃.aD = true;
      ☃.b(9286496);
      ☃.aj = 14273354;
      return ☃;
   }
}
