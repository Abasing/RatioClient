public class ayp extends ayl {
   private static final jy u = new jy("textures/gui/container/brewing_stand.png");
   private final wm v;
   private og w;

   public ayp(wm var1, og var2) {
      super(new xm(snowman, snowman));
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
      int snowmanxx = this.w.a_(0);
      if (snowmanxx > 0) {
         int snowmanxxx = (int)(28.0F * (1.0F - snowmanxx / 400.0F));
         if (snowmanxxx > 0) {
            this.b(snowman + 97, snowmanx + 16, 176, 0, 9, snowmanxxx);
         }

         int snowmanxxxx = snowmanxx / 2 % 7;
         switch (snowmanxxxx) {
            case 0:
               snowmanxxx = 29;
               break;
            case 1:
               snowmanxxx = 24;
               break;
            case 2:
               snowmanxxx = 20;
               break;
            case 3:
               snowmanxxx = 16;
               break;
            case 4:
               snowmanxxx = 11;
               break;
            case 5:
               snowmanxxx = 6;
               break;
            case 6:
               snowmanxxx = 0;
         }

         if (snowmanxxx > 0) {
            this.b(snowman + 65, snowmanx + 14 + 29 - snowmanxxx, 185, 29 - snowmanxxx, 12, snowmanxxx);
         }
      }
   }
}
