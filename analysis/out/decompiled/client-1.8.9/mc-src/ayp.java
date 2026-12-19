public class ayp extends ayl {
   private static final jy u = new jy("textures/gui/container/brewing_stand.png");
   private final wm v;
   private og w;

   public ayp(wm var1, og var2) {
      super(new xm(☃, ☃));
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
      int ☃xx = this.w.a_(0);
      if (☃xx > 0) {
         int ☃xxx = (int)(28.0F * (1.0F - ☃xx / 400.0F));
         if (☃xxx > 0) {
            this.b(☃ + 97, ☃x + 16, 176, 0, 9, ☃xxx);
         }

         int ☃xxxx = ☃xx / 2 % 7;
         switch (☃xxxx) {
            case 0:
               ☃xxx = 29;
               break;
            case 1:
               ☃xxx = 24;
               break;
            case 2:
               ☃xxx = 20;
               break;
            case 3:
               ☃xxx = 16;
               break;
            case 4:
               ☃xxx = 11;
               break;
            case 5:
               ☃xxx = 6;
               break;
            case 6:
               ☃xxx = 0;
         }

         if (☃xxx > 0) {
            this.b(☃ + 65, ☃x + 14 + 29 - ☃xxx, 185, 29 - ☃xxx, 12, ☃xxx);
         }
      }
   }
}
