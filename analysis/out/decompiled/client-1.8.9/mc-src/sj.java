public class sj extends rg {
   private int e;
   private wi f;

   public sj(wi var1) {
      super(☃, wi.class, 3.0F, 0.02F);
      this.f = ☃;
   }

   @Override
   public void c() {
      super.c();
      if (this.f.cs() && this.b instanceof wi && ((wi)this.b).ct()) {
         this.e = 10;
      } else {
         this.e = 0;
      }
   }

   @Override
   public void e() {
      super.e();
      if (this.e > 0) {
         this.e--;
         if (this.e == 0) {
            oq ☃ = this.f.cq();

            for (int ☃x = 0; ☃x < ☃.o_(); ☃x++) {
               zx ☃xx = ☃.a(☃x);
               zx ☃xxx = null;
               if (☃xx != null) {
                  zw ☃xxxx = ☃xx.b();
                  if ((☃xxxx == zy.P || ☃xxxx == zy.bS || ☃xxxx == zy.bR) && ☃xx.b > 3) {
                     int ☃xxxxx = ☃xx.b / 2;
                     ☃xx.b -= ☃xxxxx;
                     ☃xxx = new zx(☃xxxx, ☃xxxxx, ☃xx.i());
                  } else if (☃xxxx == zy.O && ☃xx.b > 5) {
                     int ☃xxxxx = ☃xx.b / 2 / 3 * 3;
                     int ☃xxxxxx = ☃xxxxx / 3;
                     ☃xx.b -= ☃xxxxx;
                     ☃xxx = new zx(zy.P, ☃xxxxxx, 0);
                  }

                  if (☃xx.b <= 0) {
                     ☃.a(☃x, null);
                  }
               }

               if (☃xxx != null) {
                  double ☃xxxxx = this.f.t - 0.3F + this.f.aS();
                  uz ☃xxxxxx = new uz(this.f.o, this.f.s, ☃xxxxx, this.f.u, ☃xxx);
                  float ☃xxxxxxx = 0.3F;
                  float ☃xxxxxxxx = this.f.aK;
                  float ☃xxxxxxxxx = this.f.z;
                  ☃xxxxxx.v = -ns.a(☃xxxxxxxx / 180.0F * (float) Math.PI) * ns.b(☃xxxxxxxxx / 180.0F * (float) Math.PI) * ☃xxxxxxx;
                  ☃xxxxxx.x = ns.b(☃xxxxxxxx / 180.0F * (float) Math.PI) * ns.b(☃xxxxxxxxx / 180.0F * (float) Math.PI) * ☃xxxxxxx;
                  ☃xxxxxx.w = -ns.a(☃xxxxxxxxx / 180.0F * (float) Math.PI) * ☃xxxxxxx + 0.1F;
                  ☃xxxxxx.p();
                  this.f.o.d(☃xxxxxx);
                  break;
               }
            }
         }
      }
   }
}
