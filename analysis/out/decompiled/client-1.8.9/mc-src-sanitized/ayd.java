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
      this.f = snowman;
      this.m = snowman.ag();
   }

   public void a(mq var1) {
      this.i = bnq.a("achievement.get");
      this.j = snowman.e().c();
      this.l = ave.J();
      this.k = snowman;
      this.n = false;
   }

   public void b(mq var1) {
      this.i = snowman.e().c();
      this.j = snowman.f();
      this.l = ave.J() + 2500L;
      this.k = snowman;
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
      avr snowman = new avr(this.f);
      this.g = snowman.a();
      this.h = snowman.b();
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
         double snowman = (ave.J() - this.l) / 3000.0;
         if (!this.n) {
            if (snowman < 0.0 || snowman > 1.0) {
               this.l = 0L;
               return;
            }
         } else if (snowman > 0.5) {
            snowman = 0.5;
         }

         this.c();
         bfl.i();
         bfl.a(false);
         double snowmanx = snowman * 2.0;
         if (snowmanx > 1.0) {
            snowmanx = 2.0 - snowmanx;
         }

         snowmanx *= 4.0;
         snowmanx = 1.0 - snowmanx;
         if (snowmanx < 0.0) {
            snowmanx = 0.0;
         }

         snowmanx *= snowmanx;
         snowmanx *= snowmanx;
         int snowmanxx = this.g - 160;
         int snowmanxxx = 0 - (int)(snowmanx * 36.0);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.w();
         this.f.P().a(a);
         bfl.f();
         this.b(snowmanxx, snowmanxxx, 96, 202, 160, 32);
         if (this.n) {
            this.f.k.a(this.j, snowmanxx + 30, snowmanxxx + 7, 120, -1);
         } else {
            this.f.k.a(this.i, snowmanxx + 30, snowmanxxx + 7, -256);
            this.f.k.a(this.j, snowmanxx + 30, snowmanxxx + 18, -1);
         }

         avc.c();
         bfl.f();
         bfl.B();
         bfl.g();
         bfl.e();
         this.m.b(this.k.d, snowmanxx + 8, snowmanxxx + 8);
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
