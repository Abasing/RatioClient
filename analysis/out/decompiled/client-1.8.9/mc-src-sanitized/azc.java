public class azc extends ayw {
   private float u;
   private float v;

   public azc(wn var1) {
      super(snowman.bj);
      this.p = true;
   }

   @Override
   public void e() {
      if (this.j.c.h()) {
         this.j.a(new ayu(this.j.h));
      }

      this.a();
   }

   @Override
   public void b() {
      this.n.clear();
      if (this.j.c.h()) {
         this.j.a(new ayu(this.j.h));
      } else {
         super.b();
      }
   }

   @Override
   protected void b(int var1, int var2) {
      this.q.a(bnq.a("container.crafting"), 86, 16, 4210752);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      super.a(snowman, snowman, snowman);
      this.u = snowman;
      this.v = snowman;
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(a);
      int snowman = this.i;
      int snowmanx = this.r;
      this.b(snowman, snowmanx, 0, 0, this.f, this.g);
      a(snowman + 51, snowmanx + 75, 30, snowman + 51 - this.u, snowmanx + 75 - 50 - this.v, this.j.h);
   }

   public static void a(int var0, int var1, int var2, float var3, float var4, pr var5) {
      bfl.g();
      bfl.E();
      bfl.b((float)snowman, (float)snowman, 50.0F);
      bfl.a((float)(-snowman), (float)snowman, (float)snowman);
      bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
      float snowman = snowman.aI;
      float snowmanx = snowman.y;
      float snowmanxx = snowman.z;
      float snowmanxxx = snowman.aL;
      float snowmanxxxx = snowman.aK;
      bfl.b(135.0F, 0.0F, 1.0F, 0.0F);
      avc.b();
      bfl.b(-135.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(-((float)Math.atan(snowman / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F);
      snowman.aI = (float)Math.atan(snowman / 40.0F) * 20.0F;
      snowman.y = (float)Math.atan(snowman / 40.0F) * 40.0F;
      snowman.z = -((float)Math.atan(snowman / 40.0F)) * 20.0F;
      snowman.aK = snowman.y;
      snowman.aL = snowman.y;
      bfl.b(0.0F, 0.0F, 0.0F);
      biu snowmanxxxxx = ave.A().af();
      snowmanxxxxx.a(180.0F);
      snowmanxxxxx.a(false);
      snowmanxxxxx.a(snowman, 0.0, 0.0, 0.0, 0.0F, 1.0F);
      snowmanxxxxx.a(true);
      snowman.aI = snowman;
      snowman.y = snowmanx;
      snowman.z = snowmanxx;
      snowman.aL = snowmanxxx;
      snowman.aK = snowmanxxxx;
      bfl.F();
      avc.a();
      bfl.C();
      bfl.g(bqs.r);
      bfl.x();
      bfl.g(bqs.q);
   }

   @Override
   protected void a(avs var1) {
      if (snowman.k == 0) {
         this.j.a(new aye(this, this.j.h.x()));
      }

      if (snowman.k == 1) {
         this.j.a(new ayf(this, this.j.h.x()));
      }
   }
}
