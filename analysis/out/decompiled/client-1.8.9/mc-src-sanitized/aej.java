import java.util.Random;

public class aej extends ady {
   private boolean aD;
   private static final alz aE = afi.r.Q().a(ail.b, aio.a.d);
   private static final alz aF = afi.t.Q().a(aik.Q, aio.a.d).a(ahs.b, false);
   private static final alz aG = afi.t.Q().a(aik.Q, aio.a.a).a(ahs.b, false);

   public aej(int var1, boolean var2) {
      super(snowman);
      this.aD = snowman;
      if (snowman) {
         this.as.A = 2;
      } else {
         this.as.A = 50;
      }

      this.as.C = 25;
      this.as.B = 4;
      if (!snowman) {
         this.at.add(new ady.c(ts.class, 2, 1, 1));
      }

      this.au.add(new ady.c(tn.class, 10, 4, 4));
   }

   @Override
   public aoh a(Random var1) {
      if (snowman.nextInt(10) == 0) {
         return this.aB;
      } else if (snowman.nextInt(2) == 0) {
         return new aov(aE, aG);
      } else {
         return (aoh)(!this.aD && snowman.nextInt(3) == 0 ? new ape(false, 10, 20, aE, aF) : new apv(false, 4 + snowman.nextInt(7), aE, aF, true));
      }
   }

   @Override
   public aot b(Random var1) {
      return snowman.nextInt(4) == 0 ? new apu(akc.a.c) : new apu(akc.a.b);
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      super.a(snowman, snowman, snowman);
      int snowman = snowman.nextInt(16) + 8;
      int snowmanx = snowman.nextInt(16) + 8;
      int snowmanxx = snowman.nextInt(snowman.m(snowman.a(snowman, 0, snowmanx)).o() * 2);
      new aph().b(snowman, snowman, snowman.a(snowman, snowmanxx, snowmanx));
      apw snowmanxxx = new apw();

      for (int snowmanxxxx = 0; snowmanxxxx < 50; snowmanxxxx++) {
         snowmanxx = snowman.nextInt(16) + 8;
         int snowmanxxxxx = 128;
         int snowmanxxxxxx = snowman.nextInt(16) + 8;
         snowmanxxx.b(snowman, snowman, snowman.a(snowmanxx, 128, snowmanxxxxxx));
      }
   }
}
