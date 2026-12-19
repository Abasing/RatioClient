import java.util.Arrays;

public class bff extends adv {
   private static final alz f = afi.a.Q();
   private final cj g;
   private int[] h;
   private alz[] i;

   public bff(adm var1, cj var2, cj var3, int var4) {
      super(☃, ☃, ☃, ☃);
      this.g = ☃.b(new df(☃, ☃, ☃));
      int ☃ = 8000;
      this.h = new int[8000];
      Arrays.fill(this.h, -1);
      this.i = new alz[8000];
   }

   @Override
   public akw s(cj var1) {
      int ☃ = (☃.n() >> 4) - this.a;
      int ☃x = (☃.p() >> 4) - this.b;
      return this.c[☃][☃x].a(☃, amy.a.b);
   }

   @Override
   public int b(cj var1, int var2) {
      int ☃ = this.e(☃);
      int ☃x = this.h[☃];
      if (☃x == -1) {
         ☃x = super.b(☃, ☃);
         this.h[☃] = ☃x;
      }

      return ☃x;
   }

   @Override
   public alz p(cj var1) {
      int ☃ = this.e(☃);
      alz ☃x = this.i[☃];
      if (☃x == null) {
         ☃x = this.c(☃);
         this.i[☃] = ☃x;
      }

      return ☃x;
   }

   private alz c(cj var1) {
      if (☃.o() >= 0 && ☃.o() < 256) {
         int ☃ = (☃.n() >> 4) - this.a;
         int ☃x = (☃.p() >> 4) - this.b;
         return this.c[☃][☃x].g(☃);
      } else {
         return f;
      }
   }

   private int e(cj var1) {
      int ☃ = ☃.n() - this.g.n();
      int ☃x = ☃.o() - this.g.o();
      int ☃xx = ☃.p() - this.g.p();
      return ☃ * 400 + ☃xx * 20 + ☃x;
   }
}
