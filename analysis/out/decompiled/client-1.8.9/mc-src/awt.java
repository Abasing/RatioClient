import net.minecraft.realms.RealmsSimpleScrolledSelectionList;

public class awt extends awi {
   private final RealmsSimpleScrolledSelectionList u;

   public awt(RealmsSimpleScrolledSelectionList var1, int var2, int var3, int var4, int var5, int var6) {
      super(ave.A(), ☃, ☃, ☃, ☃, ☃);
      this.u = ☃;
   }

   @Override
   protected int b() {
      return this.u.getItemCount();
   }

   @Override
   protected void a(int var1, boolean var2, int var3, int var4) {
      this.u.selectItem(☃, ☃, ☃, ☃);
   }

   @Override
   protected boolean a(int var1) {
      return this.u.isSelectedItem(☃);
   }

   @Override
   protected void a() {
      this.u.renderBackground();
   }

   @Override
   protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.u.renderItem(☃, ☃, ☃, ☃, ☃, ☃);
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
         this.i = ☃;
         this.j = ☃;
         this.a();
         int ☃ = this.d();
         int ☃x = ☃ + 6;
         this.l();
         bfl.f();
         bfl.n();
         bfx ☃xx = bfx.a();
         bfd ☃xxx = ☃xx.c();
         int ☃xxxx = this.g + this.b / 2 - this.c() / 2 + 2;
         int ☃xxxxx = this.d + 4 - (int)this.n;
         if (this.s) {
            this.a(☃xxxx, ☃xxxxx, ☃xx);
         }

         this.b(☃xxxx, ☃xxxxx, ☃, ☃);
         bfl.i();
         int ☃xxxxxx = 4;
         this.c(0, this.d, 255, 255);
         this.c(this.e, this.c, 255, 255);
         bfl.l();
         bfl.a(770, 771, 0, 1);
         bfl.c();
         bfl.j(7425);
         bfl.x();
         int ☃xxxxxxx = this.m();
         if (☃xxxxxxx > 0) {
            int ☃xxxxxxxx = (this.e - this.d) * (this.e - this.d) / this.k();
            ☃xxxxxxxx = ns.a(☃xxxxxxxx, 32, this.e - this.d - 8);
            int ☃xxxxxxxxx = (int)this.n * (this.e - this.d - ☃xxxxxxxx) / ☃xxxxxxx + this.d;
            if (☃xxxxxxxxx < this.d) {
               ☃xxxxxxxxx = this.d;
            }

            ☃xxx.a(7, bms.i);
            ☃xxx.b((double)☃, (double)this.e, 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxx.b((double)☃x, (double)this.e, 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxx.b((double)☃x, (double)this.d, 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
            ☃xxx.b((double)☃, (double)this.d, 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
            ☃xx.b();
            ☃xxx.a(7, bms.i);
            ☃xxx.b((double)☃, (double)(☃xxxxxxxxx + ☃xxxxxxxx), 0.0).a(0.0, 1.0).b(128, 128, 128, 255).d();
            ☃xxx.b((double)☃x, (double)(☃xxxxxxxxx + ☃xxxxxxxx), 0.0).a(1.0, 1.0).b(128, 128, 128, 255).d();
            ☃xxx.b((double)☃x, (double)☃xxxxxxxxx, 0.0).a(1.0, 0.0).b(128, 128, 128, 255).d();
            ☃xxx.b((double)☃, (double)☃xxxxxxxxx, 0.0).a(0.0, 0.0).b(128, 128, 128, 255).d();
            ☃xx.b();
            ☃xxx.a(7, bms.i);
            ☃xxx.b((double)☃, (double)(☃xxxxxxxxx + ☃xxxxxxxx - 1), 0.0).a(0.0, 1.0).b(192, 192, 192, 255).d();
            ☃xxx.b((double)(☃x - 1), (double)(☃xxxxxxxxx + ☃xxxxxxxx - 1), 0.0).a(1.0, 1.0).b(192, 192, 192, 255).d();
            ☃xxx.b((double)(☃x - 1), (double)☃xxxxxxxxx, 0.0).a(1.0, 0.0).b(192, 192, 192, 255).d();
            ☃xxx.b((double)☃, (double)☃xxxxxxxxx, 0.0).a(0.0, 0.0).b(192, 192, 192, 255).d();
            ☃xx.b();
         }

         this.b(☃, ☃);
         bfl.w();
         bfl.j(7424);
         bfl.d();
         bfl.k();
      }
   }
}
