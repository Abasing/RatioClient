package mc;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;

public class aza extends ayl {
   private static final jy u = new jy("textures/gui/container/hopper.png");
   private og v;
   private og w;

   public aza(wm var1, og var2) {
      super(new xw(var1, var2, ave.A().h));
      this.v = var1;
      this.w = var2;
      this.p = false;
      this.g = 133;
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
      cz.m(var4, var5, this.f, this.g, this.l, this.m);
   }
}
