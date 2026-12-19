public class azb extends ayl {
   private static final jy u = new jy("textures/gui/container/horse.png");
   private og v;
   private og w;
   private tp x;
   private float y;
   private float z;

   public azb(og var1, og var2, tp var3) {
      super(new xx(snowman, snowman, snowman, ave.A().h));
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
      this.p = false;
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
      if (this.x.cw()) {
         this.b(snowman + 79, snowmanx + 17, 0, this.g, 90, 54);
      }

      if (this.x.cO()) {
         this.b(snowman + 7, snowmanx + 35, 0, this.g + 54, 18, 18);
      }

      azc.a(snowman + 51, snowmanx + 60, 17, snowman + 51 - this.y, snowmanx + 75 - 50 - this.z, this.x);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.y = snowman;
      this.z = snowman;
      super.a(snowman, snowman, snowman);
   }
}
