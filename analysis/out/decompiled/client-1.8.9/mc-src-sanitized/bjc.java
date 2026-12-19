import org.lwjgl.opengl.GL11;

public class bjc extends bjo<vt> {
   private static final jy e = new jy("textures/entity/guardian.png");
   private static final jy j = new jy("textures/entity/guardian_elder.png");
   private static final jy k = new jy("textures/entity/guardian_beam.png");
   int a = ((bbg)this.f).a();

   public bjc(biu var1) {
      super(snowman, new bbg(), 0.5F);
   }

   public boolean a(vt var1, bia var2, double var3, double var5, double var7) {
      if (super.a(snowman, snowman, snowman, snowman, snowman)) {
         return true;
      } else {
         if (snowman.cp()) {
            pr snowman = snowman.cq();
            if (snowman != null) {
               aui snowmanx = this.a(snowman, snowman.K * 0.5, 1.0F);
               aui snowmanxx = this.a(snowman, snowman.aS(), 1.0F);
               if (snowman.a(aug.a(snowmanxx.a, snowmanxx.b, snowmanxx.c, snowmanx.a, snowmanx.b, snowmanx.c))) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private aui a(pr var1, double var2, float var4) {
      double snowman = snowman.P + (snowman.s - snowman.P) * snowman;
      double snowmanx = snowman + snowman.Q + (snowman.t - snowman.Q) * snowman;
      double snowmanxx = snowman.R + (snowman.u - snowman.R) * snowman;
      return new aui(snowman, snowmanx, snowmanxx);
   }

   public void a(vt var1, double var2, double var4, double var6, float var8, float var9) {
      if (this.a != ((bbg)this.f).a()) {
         this.f = new bbg();
         this.a = ((bbg)this.f).a();
      }

      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      pr snowman = snowman.cq();
      if (snowman != null) {
         float snowmanx = snowman.q(snowman);
         bfx snowmanxx = bfx.a();
         bfd snowmanxxx = snowmanxx.c();
         this.a(k);
         GL11.glTexParameterf(3553, 10242, 10497.0F);
         GL11.glTexParameterf(3553, 10243, 10497.0F);
         bfl.f();
         bfl.p();
         bfl.k();
         bfl.a(true);
         float snowmanxxxx = 240.0F;
         bqs.a(bqs.r, snowmanxxxx, snowmanxxxx);
         bfl.a(770, 1, 1, 0);
         float snowmanxxxxx = (float)snowman.o.K() + snowman;
         float snowmanxxxxxx = snowmanxxxxx * 0.5F % 1.0F;
         float snowmanxxxxxxx = snowman.aS();
         bfl.E();
         bfl.b((float)snowman, (float)snowman + snowmanxxxxxxx, (float)snowman);
         aui snowmanxxxxxxxx = this.a(snowman, snowman.K * 0.5, snowman);
         aui snowmanxxxxxxxxx = this.a(snowman, snowmanxxxxxxx, snowman);
         aui snowmanxxxxxxxxxx = snowmanxxxxxxxx.d(snowmanxxxxxxxxx);
         double snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.b() + 1.0;
         snowmanxxxxxxxxxx = snowmanxxxxxxxxxx.a();
         float snowmanxxxxxxxxxxxx = (float)Math.acos(snowmanxxxxxxxxxx.b);
         float snowmanxxxxxxxxxxxxx = (float)Math.atan2(snowmanxxxxxxxxxx.c, snowmanxxxxxxxxxx.a);
         bfl.b(((float) (Math.PI / 2) + -snowmanxxxxxxxxxxxxx) * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         bfl.b(snowmanxxxxxxxxxxxx * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         int snowmanxxxxxxxxxxxxxx = 1;
         double snowmanxxxxxxxxxxxxxxx = snowmanxxxxx * 0.05 * (1.0 - (snowmanxxxxxxxxxxxxxx & 1) * 2.5);
         snowmanxxx.a(7, bms.i);
         float snowmanxxxxxxxxxxxxxxxx = snowmanx * snowmanx;
         int snowmanxxxxxxxxxxxxxxxxx = 64 + (int)(snowmanxxxxxxxxxxxxxxxx * 240.0F);
         int snowmanxxxxxxxxxxxxxxxxxx = 32 + (int)(snowmanxxxxxxxxxxxxxxxx * 192.0F);
         int snowmanxxxxxxxxxxxxxxxxxxx = 128 - (int)(snowmanxxxxxxxxxxxxxxxx * 64.0F);
         double snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx * 0.2;
         double snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx * 1.41;
         double snowmanxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(snowmanxxxxxxxxxxxxxxx + (Math.PI * 3.0 / 4.0)) * snowmanxxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(snowmanxxxxxxxxxxxxxxx + (Math.PI * 3.0 / 4.0)) * snowmanxxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(snowmanxxxxxxxxxxxxxxx + (Math.PI / 4)) * snowmanxxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(snowmanxxxxxxxxxxxxxxx + (Math.PI / 4)) * snowmanxxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(snowmanxxxxxxxxxxxxxxx + (Math.PI * 5.0 / 4.0)) * snowmanxxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(snowmanxxxxxxxxxxxxxxx + (Math.PI * 5.0 / 4.0)) * snowmanxxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(snowmanxxxxxxxxxxxxxxx + (Math.PI * 7.0 / 4.0)) * snowmanxxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(snowmanxxxxxxxxxxxxxxx + (Math.PI * 7.0 / 4.0)) * snowmanxxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(snowmanxxxxxxxxxxxxxxx + Math.PI) * snowmanxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(snowmanxxxxxxxxxxxxxxx + Math.PI) * snowmanxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(snowmanxxxxxxxxxxxxxxx + 0.0) * snowmanxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(snowmanxxxxxxxxxxxxxxx + 0.0) * snowmanxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(snowmanxxxxxxxxxxxxxxx + (Math.PI / 2)) * snowmanxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(snowmanxxxxxxxxxxxxxxx + (Math.PI / 2)) * snowmanxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.cos(snowmanxxxxxxxxxxxxxxx + (Math.PI * 3.0 / 2.0)) * snowmanxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 + Math.sin(snowmanxxxxxxxxxxxxxxx + (Math.PI * 3.0 / 2.0)) * snowmanxxxxxxxxxxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.4999;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = -1.0F + snowmanxxxxxx;
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx * (0.5 / snowmanxxxxxxxxxxxxxxxxxxxx) + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.4999, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.4999, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.4999, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.4999, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
         if (snowman.W % 2 == 0) {
            snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.5;
         }

         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.5, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .a(0.5, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
            .b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 255)
            .d();
         snowmanxx.b();
         bfl.F();
      }
   }

   protected void a(vt var1, float var2) {
      if (snowman.cn()) {
         bfl.a(2.35F, 2.35F, 2.35F);
      }
   }

   protected jy a(vt var1) {
      return snowman.cn() ? j : e;
   }
}
