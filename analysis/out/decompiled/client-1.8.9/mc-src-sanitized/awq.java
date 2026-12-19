import net.minecraft.realms.RealmsClickableScrolledSelectionList;
import net.minecraft.realms.Tezzelator;
import org.lwjgl.input.Mouse;

public class awq extends awi {
   private final RealmsClickableScrolledSelectionList u;

   public awq(RealmsClickableScrolledSelectionList var1, int var2, int var3, int var4, int var5, int var6) {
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
      if (this.m > 0.0F && Mouse.getEventButtonState()) {
         this.u.customMouseEvent(this.d, this.e, this.t, this.n, this.h);
      }
   }

   public void a(int var1, int var2, int var3, Tezzelator var4) {
      this.u.renderSelected(snowman, snowman, snowman, snowman);
   }

   @Override
   protected void b(int var1, int var2, int var3, int var4) {
      int snowman = this.b();

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         int snowmanxx = snowman + snowmanx * this.h + this.t;
         int snowmanxxx = this.h - 4;
         if (snowmanxx > this.e || snowmanxx + snowmanxxx < this.d) {
            this.a(snowmanx, snowman, snowmanxx);
         }

         if (this.r && this.a(snowmanx)) {
            this.a(this.b, snowmanxx, snowmanxxx, Tezzelator.instance);
         }

         this.a(snowmanx, snowman, snowmanxx, snowmanxxx, snowman, snowman);
      }
   }
}
