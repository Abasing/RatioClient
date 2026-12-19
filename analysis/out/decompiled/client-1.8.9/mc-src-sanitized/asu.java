public class asu {
   private asv[] a = new asv[1024];
   private int b;

   public asv a(asv var1) {
      if (snowman.d >= 0) {
         throw new IllegalStateException("OW KNOWS!");
      } else {
         if (this.b == this.a.length) {
            asv[] snowman = new asv[this.b << 1];
            System.arraycopy(this.a, 0, snowman, 0, this.b);
            this.a = snowman;
         }

         this.a[this.b] = snowman;
         snowman.d = this.b;
         this.a(this.b++);
         return snowman;
      }
   }

   public void a() {
      this.b = 0;
   }

   public asv c() {
      asv snowman = this.a[0];
      this.a[0] = this.a[--this.b];
      this.a[this.b] = null;
      if (this.b > 0) {
         this.b(0);
      }

      snowman.d = -1;
      return snowman;
   }

   public void a(asv var1, float var2) {
      float snowman = snowman.g;
      snowman.g = snowman;
      if (snowman < snowman) {
         this.a(snowman.d);
      } else {
         this.b(snowman.d);
      }
   }

   private void a(int var1) {
      asv snowman = this.a[snowman];
      float snowmanx = snowman.g;

      while (snowman > 0) {
         int snowmanxx = snowman - 1 >> 1;
         asv snowmanxxx = this.a[snowmanxx];
         if (!(snowmanx < snowmanxxx.g)) {
            break;
         }

         this.a[snowman] = snowmanxxx;
         snowmanxxx.d = snowman;
         snowman = snowmanxx;
      }

      this.a[snowman] = snowman;
      snowman.d = snowman;
   }

   private void b(int var1) {
      asv snowman = this.a[snowman];
      float snowmanx = snowman.g;

      while (true) {
         int snowmanxx = 1 + (snowman << 1);
         int snowmanxxx = snowmanxx + 1;
         if (snowmanxx >= this.b) {
            break;
         }

         asv snowmanxxxx = this.a[snowmanxx];
         float snowmanxxxxx = snowmanxxxx.g;
         asv snowmanxxxxxx;
         float snowmanxxxxxxx;
         if (snowmanxxx >= this.b) {
            snowmanxxxxxx = null;
            snowmanxxxxxxx = Float.POSITIVE_INFINITY;
         } else {
            snowmanxxxxxx = this.a[snowmanxxx];
            snowmanxxxxxxx = snowmanxxxxxx.g;
         }

         if (snowmanxxxxx < snowmanxxxxxxx) {
            if (!(snowmanxxxxx < snowmanx)) {
               break;
            }

            this.a[snowman] = snowmanxxxx;
            snowmanxxxx.d = snowman;
            snowman = snowmanxx;
         } else {
            if (!(snowmanxxxxxxx < snowmanx)) {
               break;
            }

            this.a[snowman] = snowmanxxxxxx;
            snowmanxxxxxx.d = snowman;
            snowman = snowmanxxx;
         }
      }

      this.a[snowman] = snowman;
      snowman.d = snowman;
   }

   public boolean e() {
      return this.b == 0;
   }
}
