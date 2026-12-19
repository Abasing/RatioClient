public class sj extends rg {
   private int e;
   private wi f;

   public sj(wi var1) {
      super(snowman, wi.class, 3.0F, 0.02F);
      this.f = snowman;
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
            oq snowman = this.f.cq();

            for (int snowmanx = 0; snowmanx < snowman.o_(); snowmanx++) {
               zx snowmanxx = snowman.a(snowmanx);
               zx snowmanxxx = null;
               if (snowmanxx != null) {
                  zw snowmanxxxx = snowmanxx.b();
                  if ((snowmanxxxx == zy.P || snowmanxxxx == zy.bS || snowmanxxxx == zy.bR) && snowmanxx.b > 3) {
                     int snowmanxxxxx = snowmanxx.b / 2;
                     snowmanxx.b -= snowmanxxxxx;
                     snowmanxxx = new zx(snowmanxxxx, snowmanxxxxx, snowmanxx.i());
                  } else if (snowmanxxxx == zy.O && snowmanxx.b > 5) {
                     int snowmanxxxxx = snowmanxx.b / 2 / 3 * 3;
                     int snowmanxxxxxx = snowmanxxxxx / 3;
                     snowmanxx.b -= snowmanxxxxx;
                     snowmanxxx = new zx(zy.P, snowmanxxxxxx, 0);
                  }

                  if (snowmanxx.b <= 0) {
                     snowman.a(snowmanx, null);
                  }
               }

               if (snowmanxxx != null) {
                  double snowmanxxxxx = this.f.t - 0.3F + this.f.aS();
                  uz snowmanxxxxxx = new uz(this.f.o, this.f.s, snowmanxxxxx, this.f.u, snowmanxxx);
                  float snowmanxxxxxxx = 0.3F;
                  float snowmanxxxxxxxx = this.f.aK;
                  float snowmanxxxxxxxxx = this.f.z;
                  snowmanxxxxxx.v = -ns.a(snowmanxxxxxxxx / 180.0F * (float) Math.PI) * ns.b(snowmanxxxxxxxxx / 180.0F * (float) Math.PI) * snowmanxxxxxxx;
                  snowmanxxxxxx.x = ns.b(snowmanxxxxxxxx / 180.0F * (float) Math.PI) * ns.b(snowmanxxxxxxxxx / 180.0F * (float) Math.PI) * snowmanxxxxxxx;
                  snowmanxxxxxx.w = -ns.a(snowmanxxxxxxxxx / 180.0F * (float) Math.PI) * snowmanxxxxxxx + 0.1F;
                  snowmanxxxxxx.p();
                  this.f.o.d(snowmanxxxxxx);
                  break;
               }
            }
         }
      }
   }
}
