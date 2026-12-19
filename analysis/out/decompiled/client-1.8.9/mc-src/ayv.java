public class ayv extends ayl {
   private static final jy v = new jy("textures/gui/container/dispenser.png");
   private final wm w;
   public og u;

   public ayv(wm var1, og var2) {
      super(new xr(☃, ☃));
      this.w = ☃;
      this.u = ☃;
   }

   @Override
   protected void b(int var1, int var2) {
      String ☃ = this.u.f_().c();
      this.q.a(☃, this.f / 2 - this.q.a(☃) / 2, 6, 4210752);
      this.q.a(this.w.f_().c(), 8, this.g - 96 + 2, 4210752);
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(v);
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;
      this.b(☃, ☃x, 0, 0, this.f, this.g);
   }
}
