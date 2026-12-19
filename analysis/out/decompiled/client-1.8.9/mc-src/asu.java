public class asu {
   private asv[] a = new asv[1024];
   private int b;

   public asv a(asv var1) {
      if (☃.d >= 0) {
         throw new IllegalStateException("OW KNOWS!");
      } else {
         if (this.b == this.a.length) {
            asv[] ☃ = new asv[this.b << 1];
            System.arraycopy(this.a, 0, ☃, 0, this.b);
            this.a = ☃;
         }

         this.a[this.b] = ☃;
         ☃.d = this.b;
         this.a(this.b++);
         return ☃;
      }
   }

   public void a() {
      this.b = 0;
   }

   public asv c() {
      asv ☃ = this.a[0];
      this.a[0] = this.a[--this.b];
      this.a[this.b] = null;
      if (this.b > 0) {
         this.b(0);
      }

      ☃.d = -1;
      return ☃;
   }

   public void a(asv var1, float var2) {
      float ☃ = ☃.g;
      ☃.g = ☃;
      if (☃ < ☃) {
         this.a(☃.d);
      } else {
         this.b(☃.d);
      }
   }

   private void a(int var1) {
      asv ☃ = this.a[☃];
      float ☃x = ☃.g;

      while (☃ > 0) {
         int ☃xx = ☃ - 1 >> 1;
         asv ☃xxx = this.a[☃xx];
         if (!(☃x < ☃xxx.g)) {
            break;
         }

         this.a[☃] = ☃xxx;
         ☃xxx.d = ☃;
         ☃ = ☃xx;
      }

      this.a[☃] = ☃;
      ☃.d = ☃;
   }

   private void b(int var1) {
      asv ☃ = this.a[☃];
      float ☃x = ☃.g;

      while (true) {
         int ☃xx = 1 + (☃ << 1);
         int ☃xxx = ☃xx + 1;
         if (☃xx >= this.b) {
            break;
         }

         asv ☃xxxx = this.a[☃xx];
         float ☃xxxxx = ☃xxxx.g;
         asv ☃xxxxxx;
         float ☃xxxxxxx;
         if (☃xxx >= this.b) {
            ☃xxxxxx = null;
            ☃xxxxxxx = Float.POSITIVE_INFINITY;
         } else {
            ☃xxxxxx = this.a[☃xxx];
            ☃xxxxxxx = ☃xxxxxx.g;
         }

         if (☃xxxxx < ☃xxxxxxx) {
            if (!(☃xxxxx < ☃x)) {
               break;
            }

            this.a[☃] = ☃xxxx;
            ☃xxxx.d = ☃;
            ☃ = ☃xx;
         } else {
            if (!(☃xxxxxxx < ☃x)) {
               break;
            }

            this.a[☃] = ☃xxxxxx;
            ☃xxxxxx.d = ☃;
            ☃ = ☃xxx;
         }
      }

      this.a[☃] = ☃;
      ☃.d = ☃;
   }

   public boolean e() {
      return this.b == 0;
   }
}
