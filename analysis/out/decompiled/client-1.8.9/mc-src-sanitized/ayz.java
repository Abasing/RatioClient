public class ayz extends ayl {
   private static final jy u = new jy("textures/gui/container/furnace.png");
   private final wm v;
   private og w;

   public ayz(wm var1, og var2) {
      super(new xu(snowman, snowman));
      this.v = snowman;
      this.w = snowman;
   }

   @Override
   protected void b(int var1, int var2) {
      String snowman = this.w.f_().c();
      this.q.a(snowman, this.f / 2 - this.q.a(snowman) / 2, 6, 4210752);
      this.q.a(this.v.f_().c(), 8, this.g - 96 + 2, 4210752);
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(u);
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.b(snowman, snowmanx, 0, 0, this.f, this.g);
      if (alh.a(this.w)) {
         int snowmanxx = this.i(13);
         this.b(snowman + 56, snowmanx + 36 + 12 - snowmanxx, 176, 12 - snowmanxx, 14, snowmanxx + 1);
      }

      int snowmanxx = this.h(24);
      this.b(snowman + 79, snowmanx + 34, 176, 14, snowmanxx + 1, 16);
   }

   private int h(int var1) {
      int snowman = this.w.a_(2);
      int snowmanx = this.w.a_(3);
      return snowmanx != 0 && snowman != 0 ? snowman * snowman / snowmanx : 0;
   }

   private int i(int var1) {
      int snowman = this.w.a_(1);
      if (snowman == 0) {
         snowman = 200;
      }

      return this.w.a_(0) * snowman / snowman;
   }
}
