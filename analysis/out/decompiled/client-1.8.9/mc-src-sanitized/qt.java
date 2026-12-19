public class qt extends rd {
   private ua a;
   private wn b;
   private adm c;
   private float d;
   private int e;

   public qt(ua var1, float var2) {
      this.a = snowman;
      this.c = snowman.o;
      this.d = snowman;
      this.a(2);
   }

   @Override
   public boolean a() {
      this.b = this.c.a(this.a, (double)this.d);
      return this.b == null ? false : this.a(this.b);
   }

   @Override
   public boolean b() {
      if (!this.b.ai()) {
         return false;
      } else {
         return this.a.h(this.b) > this.d * this.d ? false : this.e > 0 && this.a(this.b);
      }
   }

   @Override
   public void c() {
      this.a.p(true);
      this.e = 40 + this.a.bc().nextInt(40);
   }

   @Override
   public void d() {
      this.a.p(false);
      this.b = null;
   }

   @Override
   public void e() {
      this.a.p().a(this.b.s, this.b.t + this.b.aS(), this.b.u, 10.0F, this.a.bQ());
      this.e--;
   }

   private boolean a(wn var1) {
      zx snowman = snowman.bi.h();
      if (snowman == null) {
         return false;
      } else {
         return !this.a.cl() && snowman.b() == zy.aX ? true : this.a.d(snowman);
      }
   }
}
