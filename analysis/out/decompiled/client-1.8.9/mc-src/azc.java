public class azc extends ayw {
   private float u;
   private float v;

   public azc(wn var1) {
      super(☃.bj);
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
      super.a(☃, ☃, ☃);
      this.u = ☃;
      this.v = ☃;
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(a);
      int ☃ = this.i;
      int ☃x = this.r;
      this.b(☃, ☃x, 0, 0, this.f, this.g);
      a(☃ + 51, ☃x + 75, 30, ☃ + 51 - this.u, ☃x + 75 - 50 - this.v, this.j.h);
   }

   public static void a(int var0, int var1, int var2, float var3, float var4, pr var5) {
      bfl.g();
      bfl.E();
      bfl.b((float)☃, (float)☃, 50.0F);
      bfl.a((float)(-☃), (float)☃, (float)☃);
      bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
      float ☃ = ☃.aI;
      float ☃x = ☃.y;
      float ☃xx = ☃.z;
      float ☃xxx = ☃.aL;
      float ☃xxxx = ☃.aK;
      bfl.b(135.0F, 0.0F, 1.0F, 0.0F);
      avc.b();
      bfl.b(-135.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(-((float)Math.atan(☃ / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F);
      ☃.aI = (float)Math.atan(☃ / 40.0F) * 20.0F;
      ☃.y = (float)Math.atan(☃ / 40.0F) * 40.0F;
      ☃.z = -((float)Math.atan(☃ / 40.0F)) * 20.0F;
      ☃.aK = ☃.y;
      ☃.aL = ☃.y;
      bfl.b(0.0F, 0.0F, 0.0F);
      biu ☃xxxxx = ave.A().af();
      ☃xxxxx.a(180.0F);
      ☃xxxxx.a(false);
      ☃xxxxx.a(☃, 0.0, 0.0, 0.0, 0.0F, 1.0F);
      ☃xxxxx.a(true);
      ☃.aI = ☃;
      ☃.y = ☃x;
      ☃.z = ☃xx;
      ☃.aL = ☃xxx;
      ☃.aK = ☃xxxx;
      bfl.F();
      avc.a();
      bfl.C();
      bfl.g(bqs.r);
      bfl.x();
      bfl.g(bqs.q);
   }

   @Override
   protected void a(avs var1) {
      if (☃.k == 0) {
         this.j.a(new aye(this, this.j.h.x()));
      }

      if (☃.k == 1) {
         this.j.a(new ayf(this, this.j.h.x()));
      }
   }
}
