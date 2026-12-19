import org.lwjgl.opengl.GL11;

public class bjc extends bjo<vt> {
   private static final jy e = new jy("textures/entity/guardian.png");
   private static final jy j = new jy("textures/entity/guardian_elder.png");
   private static final jy k = new jy("textures/entity/guardian_beam.png");
   int a = ((bbg)this.f).a();

   public bjc(biu var1) {
      super(☃, new bbg(), 0.5F);
   }

   public boolean a(vt var1, bia var2, double var3, double var5, double var7) {
      if (super.a(☃, ☃, ☃, ☃, ☃)) {
         return true;
      } else {
         if (☃.cp()) {
            pr ☃ = ☃.cq();
            if (☃ != null) {
               aui ☃x = this.a(☃, ☃.K * 0.5, 1.0F);
               aui ☃xx = this.a(☃, ☃.aS(), 1.0F);
               if (☃.a(aug.a(☃xx.a, ☃xx.b, ☃xx.c, ☃x.a, ☃x.b, ☃x.c))) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private aui a(pr var1, double var2, float var4) {
      double ☃ = ☃.P + (☃.s - ☃.P) * ☃;
      double ☃x = ☃ + ☃.Q + (☃.t - ☃.Q) * ☃;
      double ☃xx = ☃.R + (☃.u - ☃.R) * ☃;
      return new aui(☃, ☃x, ☃xx);
   }

   public void a(vt var1, double var2, double var4, double var6, float var8, float var9) {
      if (this.a != ((bbg)this.f).a()) {
         this.f = new bbg();
         this.a = ((bbg)this.f).a();
      }

      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      pr ☃ = ☃.cq();
      if (☃ != null) {
         float ☃x = ☃.q(☃);
         bfx ☃xx = bfx.a();
         bfd ☃xxx = ☃xx.c();
         this.a(k);
         GL11.glTexParameterf(3553, 10242, 10497.0F);
         GL11.glTexParameterf(3553, 10243, 10497.0F);
         bfl.f();
         bfl.p();
         bfl.k();
         bfl.a(true);
         float ☃xxxx = 240.0F;
         bqs.a(bqs.r, ☃xxxx, ☃xxxx);
         bfl.a(770, 1, 1, 0);
         float ☃xxxxx = (float)☃.o.K() + ☃;
         float ☃xxxxxx = ☃xxxxx * 0.5F % 1.0F;
         float ☃xxxxxxx = ☃.aS();
         bfl.E();
         bfl.b((float)☃, (float)☃ + ☃xxxxxxx, (float)☃);
         aui ☃xxxxxxxx = this.a(☃, ☃.K * 0.5, ☃);
         aui ☃xxxxxxxxx = this.a(☃, ☃xxxxxxx, ☃);
         aui ☃xxxxxxxxxx = ☃xxxxxxxx.d(☃xxxxxxxxx);
         double ☃xxxxxxxxxxx = ☃xxxxxxxxxx.b() + 1.0;
         ☃xxxxxxxxxx = ☃xxxxxxxxxx.a();
         float ☃xxxxxxxxxxxx = (float)Math.acos(☃xxxxxxxxxx.b);
         float ☃xxxxxxxxxxxxx = (float)Math.atan2(☃xxxxxxxxxx.c, ☃xxxxxxxxxx.a);
         bfl.b(((float) (Math.PI / 2) + -☃xxxxxxxxxxxxx) * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         bfl.b(☃xxxxxxxxxxxx * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         int ☃xxxxxxxxxxxxxx = 1;
         double ☃xxxxxxxxxxxxxxx = ☃xxxxx * 0.05 * (1.0 - (☃xxxxxxxxxxxxxx & 1) * 2.5);
         ☃xxx.a(7, bms.i);
         float ☃xxxxxxxxxxxxxxxx = ☃x * ☃x;
         int ☃xxxxxxxxxxxxxxxxx = 64 + (int)(☃xxxxxxxxxxxxxxxx * 240.0F);
         int ☃xxxxxxxxxxxxxxxxxx = 32 + (int)(☃xxxxxxxxxxxxxxxx * 192.0F);
         int ☃xxxxxxxxxxxxxxxxxxx = 128 - (int)(☃xxxxxxxxxxxxxxxx * 64.0F);
         double ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx * 0.2;
         double ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx * 1.41;
         double ☃xxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(☃xxxxxxxxxxxxxxx + (Math.PI * 3.0 / 4.0)) * ☃xxxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(☃xxxxxxxxxxxxxxx + (Math.PI * 3.0 / 4.0)) * ☃xxxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(☃xxxxxxxxxxxxxxx + (Math.PI / 4)) * ☃xxxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(☃xxxxxxxxxxxxxxx + (Math.PI / 4)) * ☃xxxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(☃xxxxxxxxxxxxxxx + (Math.PI * 5.0 / 4.0)) * ☃xxxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(☃xxxxxxxxxxxxxxx + (Math.PI * 5.0 / 4.0)) * ☃xxxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(☃xxxxxxxxxxxxxxx + (Math.PI * 7.0 / 4.0)) * ☃xxxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(☃xxxxxxxxxxxxxxx + (Math.PI * 7.0 / 4.0)) * ☃xxxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(☃xxxxxxxxxxxxxxx + Math.PI) * ☃xxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(☃xxxxxxxxxxxxxxx + Math.PI) * ☃xxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(☃xxxxxxxxxxxxxxx + 0.0) * ☃xxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(☃xxxxxxxxxxxxxxx + 0.0) * ☃xxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(☃xxxxxxxxxxxxxxx + (Math.PI / 2)) * ☃xxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(☃xxxxxxxxxxxxxxx + (Math.PI / 2)) * ☃xxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(☃xxxxxxxxxxxxxxx + (Math.PI * 3.0 / 2.0)) * ☃xxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(☃xxxxxxxxxxxxxxx + (Math.PI * 3.0 / 2.0)) * ☃xxxxxxxxxxxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.4999;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = -1.0F + ☃xxxxxx;
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx * (0.5 / ☃xxxxxxxxxxxxxxxxxxxx) + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.4999, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.4999, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.4999, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.4999, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
         if (☃.W % 2 == 0) {
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.5;
         }

         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.5, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.5, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 255)
            .d();
         ☃xx.b();
         bfl.F();
      }
   }

   protected void a(vt var1, float var2) {
      if (☃.cn()) {
         bfl.a(2.35F, 2.35F, 2.35F);
      }
   }

   protected jy a(vt var1) {
      return ☃.cn() ? j : e;
   }
}
