public class rr extends rd {
   adm a;
   ps b;
   pr c;
   int d;

   public rr(ps var1) {
      this.b = snowman;
      this.a = snowman.o;
      this.a(3);
   }

   @Override
   public boolean a() {
      pr snowman = this.b.u();
      if (snowman == null) {
         return false;
      } else {
         this.c = snowman;
         return true;
      }
   }

   @Override
   public boolean b() {
      if (!this.c.ai()) {
         return false;
      } else {
         return this.b.h(this.c) > 225.0 ? false : !this.b.s().m() || this.a();
      }
   }

   @Override
   public void d() {
      this.c = null;
      this.b.s().n();
   }

   @Override
   public void e() {
      this.b.p().a(this.c, 30.0F, 30.0F);
      double snowman = this.b.J * 2.0F * (this.b.J * 2.0F);
      double snowmanx = this.b.e(this.c.s, this.c.aR().b, this.c.u);
      double snowmanxx = 0.8;
      if (snowmanx > snowman && snowmanx < 16.0) {
         snowmanxx = 1.33;
      } else if (snowmanx < 225.0) {
         snowmanxx = 0.6;
      }

      this.b.s().a(this.c, snowmanxx);
      this.d = Math.max(this.d - 1, 0);
      if (!(snowmanx > snowman)) {
         if (this.d <= 0) {
            this.d = 20;
            this.b.r(this.c);
         }
      }
   }
}
