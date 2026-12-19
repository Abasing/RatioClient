public class ayz extends ayl {
   private static final jy u = new jy("textures/gui/container/furnace.png");
   private final wm v;
   private og w;

   public ayz(wm var1, og var2) {
      super(new xu(☃, ☃));
      this.v = ☃;
      this.w = ☃;
   }

   @Override
   protected void b(int var1, int var2) {
      String ☃ = this.w.f_().c();
      this.q.a(☃, this.f / 2 - this.q.a(☃) / 2, 6, 4210752);
      this.q.a(this.v.f_().c(), 8, this.g - 96 + 2, 4210752);
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(u);
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;
      this.b(☃, ☃x, 0, 0, this.f, this.g);
      if (alh.a(this.w)) {
         int ☃xx = this.i(13);
         this.b(☃ + 56, ☃x + 36 + 12 - ☃xx, 176, 12 - ☃xx, 14, ☃xx + 1);
      }

      int ☃xx = this.h(24);
      this.b(☃ + 79, ☃x + 34, 176, 14, ☃xx + 1, 16);
   }

   private int h(int var1) {
      int ☃ = this.w.a_(2);
      int ☃x = this.w.a_(3);
      return ☃x != 0 && ☃ != 0 ? ☃ * ☃ / ☃x : 0;
   }

   private int i(int var1) {
      int ☃ = this.w.a_(1);
      if (☃ == 0) {
         ☃ = 200;
      }

      return this.w.a_(0) * ☃ / ☃;
   }
}
