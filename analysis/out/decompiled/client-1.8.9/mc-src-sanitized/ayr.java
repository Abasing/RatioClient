public class ayr extends ayl {
   private static final jy u = new jy("textures/gui/container/generic_54.png");
   private og v;
   private og w;
   private int x;

   public ayr(og var1, og var2) {
      super(new xo(snowman, snowman, ave.A().h));
      this.v = snowman;
      this.w = snowman;
      this.p = false;
      int snowman = 222;
      int snowmanx = snowman - 108;
      this.x = snowman.o_() / 9;
      this.g = snowmanx + this.x * 18;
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
      this.b(snowman, snowmanx, 0, 0, this.f, this.x * 18 + 17);
      this.b(snowman, snowmanx + this.x * 18 + 17, 0, 126, this.f, 96);
   }
}
