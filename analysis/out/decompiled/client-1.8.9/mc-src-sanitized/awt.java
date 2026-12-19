import net.minecraft.realms.RealmsSimpleScrolledSelectionList;

public class awt extends awi {
   private final RealmsSimpleScrolledSelectionList u;

   public awt(RealmsSimpleScrolledSelectionList var1, int var2, int var3, int var4, int var5, int var6) {
      super(ave.A(), snowman, snowman, snowman, snowman, snowman);
      this.u = snowman;
   }

   @Override
   protected int b() {
      return this.u.getItemCount();
   }

   @Override
   protected void a(int var1, boolean var2, int var3, int var4) {
      this.u.selectItem(snowman, snowman, snowman, snowman);
   }

   @Override
   protected boolean a(int var1) {
      return this.u.isSelectedItem(snowman);
   }

   @Override
   protected void a() {
      this.u.renderBackground();
   }

   @Override
   protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.u.renderItem(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public int e() {
      return super.b;
   }

   public int f() {
      return super.j;
   }

   public int g() {
      return super.i;
   }

   @Override
   protected int k() {
      return this.u.getMaxPosition();
   }

   @Override
   protected int d() {
      return this.u.getScrollbarPosition();
   }

   @Override
   public void p() {
      super.p();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (this.q) {
         this.i = snowman;
         this.j = snowman;
         this.a();
         int snowman = this.d();
         int snowmanx = snowman + 6;
         this.l();
         bfl.f();
         bfl.n();
         bfx snowmanxx = bfx.a();
         bfd snowmanxxx = snowmanxx.c();
         int snowmanxxxx = this.g + this.b / 2 - this.c() / 2 + 2;
         int snowmanxxxxx = this.d + 4 - (int)this.n;
         if (this.s) {
            this.a(snowmanxxxx, snowmanxxxxx, snowmanxx);
         }

         this.b(snowmanxxxx, snowmanxxxxx, snowman, snowman);
         bfl.i();
         int snowmanxxxxxx = 4;
         this.c(0, this.d, 255, 255);
         this.c(this.e, this.c, 255, 255);
         bfl.l();
         bfl.a(770, 771, 0, 1);
         bfl.c();
         bfl.j(7425);
         bfl.x();
         int snowmanxxxxxxx = this.m();
         if (snowmanxxxxxxx > 0) {
            int snowmanxxxxxxxx = (this.e - this.d) * (this.e - this.d) / this.k();
            snowmanxxxxxxxx = ns.a(snowmanxxxxxxxx, 32, this.e - this.d - 8);
            int snowmanxxxxxxxxx = (int)this.n * (this.e - this.d - snowmanxxxxxxxx) / snowmanxxxxxxx + this.d;
            if (snowmanxxxxxxxxx < this.d) {
               snowmanxxxxxxxxx = this.d;
            }

            snowmanxxx.a(7, bms.i);
            snowmanxxx.b((double)snowman, (double)this.e, 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxx.b((double)snowmanx, (double)this.e, 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxx.b((double)snowmanx, (double)this.d, 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
            snowmanxxx.b((double)snowman, (double)this.d, 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
            snowmanxx.b();
            snowmanxxx.a(7, bms.i);
            snowmanxxx.b((double)snowman, (double)(snowmanxxxxxxxxx + snowmanxxxxxxxx), 0.0).a(0.0, 1.0).b(128, 128, 128, 255).d();
            snowmanxxx.b((double)snowmanx, (double)(snowmanxxxxxxxxx + snowmanxxxxxxxx), 0.0).a(1.0, 1.0).b(128, 128, 128, 255).d();
            snowmanxxx.b((double)snowmanx, (double)snowmanxxxxxxxxx, 0.0).a(1.0, 0.0).b(128, 128, 128, 255).d();
            snowmanxxx.b((double)snowman, (double)snowmanxxxxxxxxx, 0.0).a(0.0, 0.0).b(128, 128, 128, 255).d();
            snowmanxx.b();
            snowmanxxx.a(7, bms.i);
            snowmanxxx.b((double)snowman, (double)(snowmanxxxxxxxxx + snowmanxxxxxxxx - 1), 0.0).a(0.0, 1.0).b(192, 192, 192, 255).d();
            snowmanxxx.b((double)(snowmanx - 1), (double)(snowmanxxxxxxxxx + snowmanxxxxxxxx - 1), 0.0).a(1.0, 1.0).b(192, 192, 192, 255).d();
            snowmanxxx.b((double)(snowmanx - 1), (double)snowmanxxxxxxxxx, 0.0).a(1.0, 0.0).b(192, 192, 192, 255).d();
            snowmanxxx.b((double)snowman, (double)snowmanxxxxxxxxx, 0.0).a(0.0, 0.0).b(192, 192, 192, 255).d();
            snowmanxx.b();
         }

         this.b(snowman, snowman);
         bfl.w();
         bfl.j(7424);
         bfl.d();
         bfl.k();
      }
   }
}
