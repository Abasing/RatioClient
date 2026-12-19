public class rk extends rd {
   private wi b;
   private wi c;
   private adm d;
   private int e;
   tf a;

   public rk(wi var1) {
      this.b = snowman;
      this.d = snowman.o;
      this.a(3);
   }

   @Override
   public boolean a() {
      if (this.b.l() != 0) {
         return false;
      } else if (this.b.bc().nextInt(500) != 0) {
         return false;
      } else {
         this.a = this.d.ae().a(new cj(this.b), 0);
         if (this.a == null) {
            return false;
         } else if (this.f() && this.b.n(true)) {
            pk snowman = this.d.a(wi.class, this.b.aR().b(8.0, 3.0, 8.0), this.b);
            if (snowman == null) {
               return false;
            } else {
               this.c = (wi)snowman;
               return this.c.l() == 0 && this.c.n(true);
            }
         } else {
            return false;
         }
      }
   }

   @Override
   public void c() {
      this.e = 300;
      this.b.l(true);
   }

   @Override
   public void d() {
      this.a = null;
      this.c = null;
      this.b.l(false);
   }

   @Override
   public boolean b() {
      return this.e >= 0 && this.f() && this.b.l() == 0 && this.b.n(false);
   }

   @Override
   public void e() {
      this.e--;
      this.b.p().a(this.c, 10.0F, 30.0F);
      if (this.b.h(this.c) > 2.25) {
         this.b.s().a(this.c, 0.25);
      } else if (this.e == 0 && this.c.cm()) {
         this.g();
      }

      if (this.b.bc().nextInt(35) == 0) {
         this.d.a(this.b, (byte)12);
      }
   }

   private boolean f() {
      if (!this.a.i()) {
         return false;
      } else {
         int snowman = (int)(this.a.c() * 0.35);
         return this.a.e() < snowman;
      }
   }

   private void g() {
      wi snowman = this.b.b((ph)this.c);
      this.c.b(6000);
      this.b.b(6000);
      this.c.o(false);
      this.b.o(false);
      snowman.b(-24000);
      snowman.b(this.b.s, this.b.t, this.b.u, 0.0F, 0.0F);
      this.d.d(snowman);
      this.d.a(snowman, (byte)12);
   }
}
