public class tw extends tq implements vx {
   public tw(adm var1) {
      super(snowman);
      this.a(0.7F, 1.9F);
      ((sv)this.s()).a(true);
      this.i.a(1, new sa(this, 1.25, 20, 10.0F));
      this.i.a(2, new rz(this, 1.0));
      this.i.a(3, new ri(this, wn.class, 6.0F));
      this.i.a(4, new ry(this));
      this.bi.a(1, new sp<>(this, ps.class, 10, true, false, vq.d));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(4.0);
      this.a(vy.d).a(0.2F);
   }

   @Override
   public void m() {
      super.m();
      if (!this.o.D) {
         int snowman = ns.c(this.s);
         int snowmanx = ns.c(this.t);
         int snowmanxx = ns.c(this.u);
         if (this.U()) {
            this.a(ow.f, 1.0F);
         }

         if (this.o.b(new cj(snowman, 0, snowmanxx)).a(new cj(snowman, snowmanx, snowmanxx)) > 1.0F) {
            this.a(ow.c, 1.0F);
         }

         for (int snowmanxxx = 0; snowmanxxx < 4; snowmanxxx++) {
            snowman = ns.c(this.s + (snowmanxxx % 2 * 2 - 1) * 0.25F);
            snowmanx = ns.c(this.t);
            snowmanxx = ns.c(this.u + (snowmanxxx / 2 % 2 * 2 - 1) * 0.25F);
            cj snowmanxxxx = new cj(snowman, snowmanx, snowmanxx);
            if (this.o.p(snowmanxxxx).c().t() == arm.a && this.o.b(new cj(snowman, 0, snowmanxx)).a(snowmanxxxx) < 0.8F && afi.aH.d(this.o, snowmanxxxx)) {
               this.o.a(snowmanxxxx, afi.aH.Q());
            }
         }
      }
   }

   @Override
   protected zw A() {
      return zy.aD;
   }

   @Override
   protected void b(boolean var1, int var2) {
      int snowman = this.V.nextInt(16);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.a(zy.aD, 1);
      }
   }

   @Override
   public void a(pr var1, float var2) {
      wx snowman = new wx(this.o, this);
      double snowmanx = snowman.t + snowman.aS() - 1.1F;
      double snowmanxx = snowman.s - this.s;
      double snowmanxxx = snowmanx - snowman.t;
      double snowmanxxxx = snowman.u - this.u;
      float snowmanxxxxx = ns.a(snowmanxx * snowmanxx + snowmanxxxx * snowmanxxxx) * 0.2F;
      snowman.c(snowmanxx, snowmanxxx + snowmanxxxxx, snowmanxxxx, 1.6F, 12.0F);
      this.a("random.bow", 1.0F, 1.0F / (this.bc().nextFloat() * 0.4F + 0.8F));
      this.o.d(snowman);
   }

   @Override
   public float aS() {
      return 1.7F;
   }
}
