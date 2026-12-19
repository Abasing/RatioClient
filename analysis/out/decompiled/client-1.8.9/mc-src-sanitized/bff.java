import java.util.Arrays;

public class bff extends adv {
   private static final alz f = afi.a.Q();
   private final cj g;
   private int[] h;
   private alz[] i;

   public bff(adm var1, cj var2, cj var3, int var4) {
      super(snowman, snowman, snowman, snowman);
      this.g = snowman.b(new df(snowman, snowman, snowman));
      int snowman = 8000;
      this.h = new int[8000];
      Arrays.fill(this.h, -1);
      this.i = new alz[8000];
   }

   @Override
   public akw s(cj var1) {
      int snowman = (snowman.n() >> 4) - this.a;
      int snowmanx = (snowman.p() >> 4) - this.b;
      return this.c[snowman][snowmanx].a(snowman, amy.a.b);
   }

   @Override
   public int b(cj var1, int var2) {
      int snowman = this.e(snowman);
      int snowmanx = this.h[snowman];
      if (snowmanx == -1) {
         snowmanx = super.b(snowman, snowman);
         this.h[snowman] = snowmanx;
      }

      return snowmanx;
   }

   @Override
   public alz p(cj var1) {
      int snowman = this.e(snowman);
      alz snowmanx = this.i[snowman];
      if (snowmanx == null) {
         snowmanx = this.c(snowman);
         this.i[snowman] = snowmanx;
      }

      return snowmanx;
   }

   private alz c(cj var1) {
      if (snowman.o() >= 0 && snowman.o() < 256) {
         int snowman = (snowman.n() >> 4) - this.a;
         int snowmanx = (snowman.p() >> 4) - this.b;
         return this.c[snowman][snowmanx].g(snowman);
      } else {
         return f;
      }
   }

   private int e(cj var1) {
      int snowman = snowman.n() - this.g.n();
      int snowmanx = snowman.o() - this.g.o();
      int snowmanxx = snowman.p() - this.g.p();
      return snowman * 400 + snowmanxx * 20 + snowmanx;
   }
}
