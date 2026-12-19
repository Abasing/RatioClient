package mc;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Mouse;

public class azb extends ayl {
   private static final jy u = new jy("textures/gui/container/horse.png");
   private og v;
   private og w;
   private tp x;
   private float y;
   private float z;

   public azb(og var1, og var2, tp var3) {
      super(new xx(var1, var2, var3, ave.A().h));
      this.v = var1;
      this.w = var2;
      this.x = var3;
      this.p = false;
   }

   @Override
   protected void b(int var1, int var2) {
      this.q.a(this.w.f_().c(), 8, 6, 4210752);
      this.q.a(this.v.f_().c(), 8, this.g - 96 + 2, 4210752);
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
      this.j.P().a(u);
      int var4 = (this.l - this.f) / 2;
      int var5 = (this.m - this.g) / 2;
      this.b(var4, var5, 0, 0, this.f, this.g);
      if (this.x.cw()) {
         this.b(var4 + 79, var5 + 17, 0, this.g, 90, 54);
      }

      if (this.x.cO()) {
         this.b(var4 + 7, var5 + 35, 0, this.g + 54, 18, 18);
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      azc.a(var4 + 51, var5 + 60, 17, var4 + 51 - this.y, var5 + 75 - 50 - this.z, this.x);
      cz.m(var4, var5, this.f, this.g, this.l, this.m);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      boolean var4 = aaW.a(aaW.c.MISC_INVENTORY);
      if (var4) {
         var1 = Mouse.getX() * this.l / this.j.d;
         var2 = this.m - Mouse.getY() * this.m / this.j.e - 1;
      }

      this.y = var1;
      this.z = var2;
      super.a(var1, var2, var3);
      aaW.eG(var4);
   }
}
