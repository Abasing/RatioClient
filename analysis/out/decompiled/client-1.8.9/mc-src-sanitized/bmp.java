public class bmp extends bmi {
   public double j;
   public double k;
   public static String l;

   public bmp(String var1) {
      super(snowman);
      l = snowman;
   }

   @Override
   public void j() {
      ave snowman = ave.A();
      if (snowman.f != null && snowman.h != null) {
         this.a(snowman.f, snowman.h.s, snowman.h.u, snowman.h.y, false, false);
      } else {
         this.a(null, 0.0, 0.0, 0.0, true, false);
      }
   }

   public void a(adm var1, double var2, double var4, double var6, boolean var8, boolean var9) {
      if (!this.a.isEmpty()) {
         double snowman = 0.0;
         if (snowman != null && !snowman) {
            cj snowmanx = snowman.M();
            double snowmanxx = snowmanx.n() - snowman;
            double snowmanxxx = snowmanx.p() - snowman;
            snowman %= 360.0;
            snowman = -((snowman - 90.0) * Math.PI / 180.0 - Math.atan2(snowmanxxx, snowmanxx));
            if (!snowman.t.d()) {
               snowman = Math.random() * (float) Math.PI * 2.0;
            }
         }

         if (snowman) {
            this.j = snowman;
         } else {
            double snowmanx = snowman - this.j;

            while (snowmanx < -Math.PI) {
               snowmanx += Math.PI * 2;
            }

            while (snowmanx >= Math.PI) {
               snowmanx -= Math.PI * 2;
            }

            snowmanx = ns.a(snowmanx, -1.0, 1.0);
            this.k += snowmanx * 0.1;
            this.k *= 0.8;
            this.j = this.j + this.k;
         }

         int snowmanx = (int)((this.j / (Math.PI * 2) + 1.0) * this.a.size()) % this.a.size();

         while (snowmanx < 0) {
            snowmanx = (snowmanx + this.a.size()) % this.a.size();
         }

         if (snowmanx != this.h) {
            this.h = snowmanx;
            bml.a(this.a.get(this.h), this.f, this.g, this.d, this.e, false, false);
         }
      }
   }
}
