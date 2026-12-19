public class rb extends rd {
   private qa d;
   private pr e;
   adm a;
   private double f;
   private sw g;
   private int h;
   float b;
   float c;
   private boolean i;

   public rb(qa var1, double var2, float var4, float var5) {
      this.d = snowman;
      this.a = snowman.o;
      this.f = snowman;
      this.g = snowman.s();
      this.c = snowman;
      this.b = snowman;
      this.a(3);
      if (!(snowman.s() instanceof sv)) {
         throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
      }
   }

   @Override
   public boolean a() {
      pr snowman = this.d.co();
      if (snowman == null) {
         return false;
      } else if (snowman instanceof wn && ((wn)snowman).v()) {
         return false;
      } else if (this.d.cn()) {
         return false;
      } else if (this.d.h(snowman) < this.c * this.c) {
         return false;
      } else {
         this.e = snowman;
         return true;
      }
   }

   @Override
   public boolean b() {
      return !this.g.m() && this.d.h(this.e) > this.b * this.b && !this.d.cn();
   }

   @Override
   public void c() {
      this.h = 0;
      this.i = ((sv)this.d.s()).e();
      ((sv)this.d.s()).a(false);
   }

   @Override
   public void d() {
      this.e = null;
      this.g.n();
      ((sv)this.d.s()).a(true);
   }

   private boolean a(cj var1) {
      alz snowman = this.a.p(snowman);
      afh snowmanx = snowman.c();
      return snowmanx == afi.a ? true : !snowmanx.d();
   }

   @Override
   public void e() {
      this.d.p().a(this.e, 10.0F, this.d.bQ());
      if (!this.d.cn()) {
         if (--this.h <= 0) {
            this.h = 10;
            if (!this.g.a(this.e, this.f)) {
               if (!this.d.cc()) {
                  if (!(this.d.h(this.e) < 144.0)) {
                     int snowman = ns.c(this.e.s) - 2;
                     int snowmanx = ns.c(this.e.u) - 2;
                     int snowmanxx = ns.c(this.e.aR().b);

                     for (int snowmanxxx = 0; snowmanxxx <= 4; snowmanxxx++) {
                        for (int snowmanxxxx = 0; snowmanxxxx <= 4; snowmanxxxx++) {
                           if ((snowmanxxx < 1 || snowmanxxxx < 1 || snowmanxxx > 3 || snowmanxxxx > 3)
                              && adm.a(this.a, new cj(snowman + snowmanxxx, snowmanxx - 1, snowmanx + snowmanxxxx))
                              && this.a(new cj(snowman + snowmanxxx, snowmanxx, snowmanx + snowmanxxxx))
                              && this.a(new cj(snowman + snowmanxxx, snowmanxx + 1, snowmanx + snowmanxxxx))) {
                              this.d.b(snowman + snowmanxxx + 0.5F, snowmanxx, snowmanx + snowmanxxxx + 0.5F, this.d.y, this.d.z);
                              this.g.n();
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
