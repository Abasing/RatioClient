public class rh extends rd {
   ps a;
   pr b;
   float c;

   public rh(ps var1, float var2) {
      this.a = snowman;
      this.c = snowman;
      this.a(5);
   }

   @Override
   public boolean a() {
      this.b = this.a.u();
      if (this.b == null) {
         return false;
      } else {
         double snowman = this.a.h(this.b);
         if (snowman < 4.0 || snowman > 16.0) {
            return false;
         } else {
            return !this.a.C ? false : this.a.bc().nextInt(5) == 0;
         }
      }
   }

   @Override
   public boolean b() {
      return !this.a.C;
   }

   @Override
   public void c() {
      double snowman = this.b.s - this.a.s;
      double snowmanx = this.b.u - this.a.u;
      float snowmanxx = ns.a(snowman * snowman + snowmanx * snowmanx);
      this.a.v = this.a.v + (snowman / snowmanxx * 0.5 * 0.8F + this.a.v * 0.2F);
      this.a.x = this.a.x + (snowmanx / snowmanxx * 0.5 * 0.8F + this.a.x * 0.2F);
      this.a.w = this.c;
   }
}
