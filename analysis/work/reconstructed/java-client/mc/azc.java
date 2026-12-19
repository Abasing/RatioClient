package mc;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.a.o;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Mouse;

public class azc extends ayw {
   private float u;
   private float v;

   public azc(wn var1) {
      super(var1.bj);
      this.p = true;
   }

   @Override
   public void e() {
      if (this.j.c.h()) {
         this.j.a(new ayu(this.j.h));
      }

      this.a();
   }

   @Override
   public void b() {
      this.n.clear();
      if (this.j.c.h()) {
         this.j.a(new ayu(this.j.h));
      } else {
         super.b();
      }
   }

   @Override
   protected void b(int var1, int var2) {
      this.q.a(bnq.a("container.crafting", new Object[0]), 86, 16, 4210752);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      boolean var4 = aaW.a(aaW.c.INVENTORY);
      if (var4) {
         var1 = Mouse.getX() * this.l / this.j.d;
         var2 = this.m - Mouse.getY() * this.m / this.j.e - 1;
      }

      super.a(var1, var2, var3);
      this.u = var1;
      this.v = var2;
      aaW.eG(var4);
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
      this.j.P().a(a);
      int var4 = this.i;
      int var5 = this.r;
      this.b(var4, var5, 0, 0, this.f, this.g);
      db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().ark();
      a(var4 + 51, var5 + 75, 30, var4 + 51 - this.u, var5 + 75 - 50 - this.v, this.j.h);
      cz.m(var4, var5, this.f, this.g, this.l, this.m);
   }

   public static void a(int var0, int var1, int var2, float var3, float var4, pr var5) {
      net.badlion.a.o.cl = var5;
      bfl.g();
      bfl.E();
      bfl.b((float)var0, (float)var1, 50.0F);
      bfl.a((float)(-var2), (float)var2, (float)var2);
      bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
      float var6 = var5.aI;
      float var7 = var5.y;
      float var8 = var5.z;
      float var9 = var5.aL;
      float var10 = var5.aK;
      bfl.b(135.0F, 0.0F, 1.0F, 0.0F);
      avc.b();
      bfl.b(-135.0F, 0.0F, 1.0F, 0.0F);
      bfl.b(-((float)Math.atan(var4 / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F);
      var5.aI = (float)Math.atan(var3 / 40.0F) * 20.0F;
      var5.y = (float)Math.atan(var3 / 40.0F) * 40.0F;
      var5.z = -((float)Math.atan(var4 / 40.0F)) * 20.0F;
      var5.aK = var5.y;
      var5.aL = var5.y;
      bfl.b(0.0F, 0.0F, 0.0F);
      biu var11 = ave.A().af();
      var11.a(180.0F);
      var11.a(false);
      var11.a(var5, 0.0, 0.0, 0.0, 0.0F, 1.0F);
      var11.a(true);
      var5.aI = var6;
      var5.y = var7;
      var5.z = var8;
      var5.aL = var9;
      var5.aK = var10;
      bfl.F();
      avc.a();
      bfl.C();
      bfl.g(bqs.r);
      bfl.x();
      bfl.g(bqs.q);
      net.badlion.a.o.cl = null;
   }

   @Override
   protected void a(avs var1) {
      if (var1.k == 0) {
         this.j.a(new aye(this, this.j.h.x()));
      }

      if (var1.k == 1) {
         this.j.a(new ayf(this, this.j.h.x()));
      }
   }
}
