public class aza extends ayl {
   private static final jy u = new jy("textures/gui/container/hopper.png");
   private og v;
   private og w;

   public aza(wm var1, og var2) {
      super(new xw(snowman, snowman, ave.A().h));
      this.v = snowman;
      this.w = snowman;
      this.p = false;
      this.g = 133;
   }

   @Override
   protected void b(int var1, int var2) {
      this.q.a(this.w.f_().c(), 8, 6, 4210752);
      this.q.a(this.v.f_().c(), 8, this.g - 96 + 2, 4210752);
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(u);
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.b(snowman, snowmanx, 0, 0, this.f, this.g);
   }
}
