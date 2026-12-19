import java.util.Random;

public class ahp extends ahj {
   public ahp() {
      super(arm.w, false);
      this.L = 0.98F;
      this.a(true);
      this.a(yz.b);
   }

   @Override
   public adf m() {
      return adf.d;
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      ☃.b(na.ab[afh.a(this)]);
      ☃.a(0.025F);
      if (this.I() && ack.e(☃)) {
         zx ☃ = this.i(☃);
         if (☃ != null) {
            a(☃, ☃, ☃);
         }
      } else {
         if (☃.t.n()) {
            ☃.g(☃);
            return;
         }

         int ☃ = ack.f(☃);
         this.b(☃, ☃, ☃, ☃);
         arm ☃x = ☃.p(☃.b()).c().t();
         if (☃x.c() || ☃x.d()) {
            ☃.a(☃, afi.i.Q());
         }
      }
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (☃.b(ads.b, ☃) > 11 - this.p()) {
         if (☃.t.n()) {
            ☃.g(☃);
         } else {
            this.b(☃, ☃, ☃.p(☃), 0);
            ☃.a(☃, afi.j.Q());
         }
      }
   }

   @Override
   public int k() {
      return 0;
   }
}
