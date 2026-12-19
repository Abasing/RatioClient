public class bmp extends bmi {
   public double j;
   public double k;
   public static String l;

   public bmp(String var1) {
      super(☃);
      l = ☃;
   }

   @Override
   public void j() {
      ave ☃ = ave.A();
      if (☃.f != null && ☃.h != null) {
         this.a(☃.f, ☃.h.s, ☃.h.u, ☃.h.y, false, false);
      } else {
         this.a(null, 0.0, 0.0, 0.0, true, false);
      }
   }

   public void a(adm var1, double var2, double var4, double var6, boolean var8, boolean var9) {
      if (!this.a.isEmpty()) {
         double ☃ = 0.0;
         if (☃ != null && !☃) {
            cj ☃x = ☃.M();
            double ☃xx = ☃x.n() - ☃;
            double ☃xxx = ☃x.p() - ☃;
            ☃ %= 360.0;
            ☃ = -((☃ - 90.0) * Math.PI / 180.0 - Math.atan2(☃xxx, ☃xx));
            if (!☃.t.d()) {
               ☃ = Math.random() * (float) Math.PI * 2.0;
            }
         }

         if (☃) {
            this.j = ☃;
         } else {
            double ☃x = ☃ - this.j;

            while (☃x < -Math.PI) {
               ☃x += Math.PI * 2;
            }

            while (☃x >= Math.PI) {
               ☃x -= Math.PI * 2;
            }

            ☃x = ns.a(☃x, -1.0, 1.0);
            this.k += ☃x * 0.1;
            this.k *= 0.8;
            this.j = this.j + this.k;
         }

         int ☃x = (int)((this.j / (Math.PI * 2) + 1.0) * this.a.size()) % this.a.size();

         while (☃x < 0) {
            ☃x = (☃x + this.a.size()) % this.a.size();
         }

         if (☃x != this.h) {
            this.h = ☃x;
            bml.a(this.a.get(this.h), this.f, this.g, this.d, this.e, false, false);
         }
      }
   }
}
