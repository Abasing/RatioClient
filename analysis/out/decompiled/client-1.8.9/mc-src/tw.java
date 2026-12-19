public class tw extends tq implements vx {
   public tw(adm var1) {
      super(☃);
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
         int ☃ = ns.c(this.s);
         int ☃x = ns.c(this.t);
         int ☃xx = ns.c(this.u);
         if (this.U()) {
            this.a(ow.f, 1.0F);
         }

         if (this.o.b(new cj(☃, 0, ☃xx)).a(new cj(☃, ☃x, ☃xx)) > 1.0F) {
            this.a(ow.c, 1.0F);
         }

         for (int ☃xxx = 0; ☃xxx < 4; ☃xxx++) {
            ☃ = ns.c(this.s + (☃xxx % 2 * 2 - 1) * 0.25F);
            ☃x = ns.c(this.t);
            ☃xx = ns.c(this.u + (☃xxx / 2 % 2 * 2 - 1) * 0.25F);
            cj ☃xxxx = new cj(☃, ☃x, ☃xx);
            if (this.o.p(☃xxxx).c().t() == arm.a && this.o.b(new cj(☃, 0, ☃xx)).a(☃xxxx) < 0.8F && afi.aH.d(this.o, ☃xxxx)) {
               this.o.a(☃xxxx, afi.aH.Q());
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
      int ☃ = this.V.nextInt(16);

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         this.a(zy.aD, 1);
      }
   }

   @Override
   public void a(pr var1, float var2) {
      wx ☃ = new wx(this.o, this);
      double ☃x = ☃.t + ☃.aS() - 1.1F;
      double ☃xx = ☃.s - this.s;
      double ☃xxx = ☃x - ☃.t;
      double ☃xxxx = ☃.u - this.u;
      float ☃xxxxx = ns.a(☃xx * ☃xx + ☃xxxx * ☃xxxx) * 0.2F;
      ☃.c(☃xx, ☃xxx + ☃xxxxx, ☃xxxx, 1.6F, 12.0F);
      this.a("random.bow", 1.0F, 1.0F / (this.bc().nextFloat() * 0.4F + 0.8F));
      this.o.d(☃);
   }

   @Override
   public float aS() {
      return 1.7F;
   }
}
