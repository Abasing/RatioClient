import net.minecraft.realms.RealmsClickableScrolledSelectionList;
import net.minecraft.realms.Tezzelator;
import org.lwjgl.input.Mouse;

public class awq extends awi {
   private final RealmsClickableScrolledSelectionList u;

   public awq(RealmsClickableScrolledSelectionList var1, int var2, int var3, int var4, int var5, int var6) {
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
      if (this.m > 0.0F && Mouse.getEventButtonState()) {
         this.u.customMouseEvent(this.d, this.e, this.t, this.n, this.h);
      }
   }

   public void a(int var1, int var2, int var3, Tezzelator var4) {
      this.u.renderSelected(☃, ☃, ☃, ☃);
   }

   @Override
   protected void b(int var1, int var2, int var3, int var4) {
      int ☃ = this.b();

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         int ☃xx = ☃ + ☃x * this.h + this.t;
         int ☃xxx = this.h - 4;
         if (☃xx > this.e || ☃xx + ☃xxx < this.d) {
            this.a(☃x, ☃, ☃xx);
         }

         if (this.r && this.a(☃x)) {
            this.a(this.b, ☃xx, ☃xxx, Tezzelator.instance);
         }

         this.a(☃x, ☃, ☃xx, ☃xxx, ☃, ☃);
      }
   }
}
