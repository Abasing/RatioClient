public class ayd extends avp {
   private static final jy a = new jy("textures/gui/achievement/achievement_background.png");
   private ave f;
   private int g;
   private int h;
   private String i;
   private String j;
   private mq k;
   private long l;
   private bjh m;
   private boolean n;

   public ayd(ave var1) {
      this.f = ☃;
      this.m = ☃.ag();
   }

   public void a(mq var1) {
      this.i = bnq.a("achievement.get");
      this.j = ☃.e().c();
      this.l = ave.J();
      this.k = ☃;
      this.n = false;
   }

   public void b(mq var1) {
      this.i = ☃.e().c();
      this.j = ☃.f();
      this.l = ave.J() + 2500L;
      this.k = ☃;
      this.n = true;
   }

   private void c() {
      bfl.b(0, 0, this.f.d, this.f.e);
      bfl.n(5889);
      bfl.D();
      bfl.n(5888);
      bfl.D();
      this.g = this.f.d;
      this.h = this.f.e;
      avr ☃ = new avr(this.f);
      this.g = ☃.a();
      this.h = ☃.b();
      bfl.m(256);
      bfl.n(5889);
      bfl.D();
      bfl.a(0.0, this.g, this.h, 0.0, 1000.0, 3000.0);
      bfl.n(5888);
      bfl.D();
      bfl.b(0.0F, 0.0F, -2000.0F);
   }

   public void a() {
      if (this.k != null && this.l != 0L && ave.A().h != null) {
         double ☃ = (ave.J() - this.l) / 3000.0;
         if (!this.n) {
            if (☃ < 0.0 || ☃ > 1.0) {
               this.l = 0L;
               return;
            }
         } else if (☃ > 0.5) {
            ☃ = 0.5;
         }

         this.c();
         bfl.i();
         bfl.a(false);
         double ☃x = ☃ * 2.0;
         if (☃x > 1.0) {
            ☃x = 2.0 - ☃x;
         }

         ☃x *= 4.0;
         ☃x = 1.0 - ☃x;
         if (☃x < 0.0) {
            ☃x = 0.0;
         }

         ☃x *= ☃x;
         ☃x *= ☃x;
         int ☃xx = this.g - 160;
         int ☃xxx = 0 - (int)(☃x * 36.0);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.w();
         this.f.P().a(a);
         bfl.f();
         this.b(☃xx, ☃xxx, 96, 202, 160, 32);
         if (this.n) {
            this.f.k.a(this.j, ☃xx + 30, ☃xxx + 7, 120, -1);
         } else {
            this.f.k.a(this.i, ☃xx + 30, ☃xxx + 7, -256);
            this.f.k.a(this.j, ☃xx + 30, ☃xxx + 18, -1);
         }

         avc.c();
         bfl.f();
         bfl.B();
         bfl.g();
         bfl.e();
         this.m.b(this.k.d, ☃xx + 8, ☃xxx + 8);
         bfl.f();
         bfl.a(true);
         bfl.j();
      }
   }

   public void b() {
      this.k = null;
      this.l = 0L;
   }
}
