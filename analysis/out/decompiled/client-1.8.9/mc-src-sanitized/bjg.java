import org.lwjgl.opengl.GL11;

public class bjg extends biv<uo> {
   private static final jy a = new jy("textures/map/map_background.png");
   private final ave e = ave.A();
   private final bov f = new bov("item_frame", "normal");
   private final bov g = new bov("item_frame", "map");
   private bjh h;

   public bjg(biu var1, bjh var2) {
      super(snowman);
      this.h = snowman;
   }

   public void a(uo var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      cj snowman = snowman.n();
      double snowmanx = snowman.n() - snowman.s + snowman;
      double snowmanxx = snowman.o() - snowman.t + snowman;
      double snowmanxxx = snowman.p() - snowman.u + snowman;
      bfl.b(snowmanx + 0.5, snowmanxx + 0.5, snowmanxxx + 0.5);
      bfl.b(180.0F - snowman.y, 0.0F, 1.0F, 0.0F);
      this.b.a.a(bmh.g);
      bgd snowmanxxxx = this.e.ae();
      bou snowmanxxxxx = snowmanxxxx.a().b();
      boq snowmanxxxxxx;
      if (snowman.o() != null && snowman.o().b() == zy.bd) {
         snowmanxxxxxx = snowmanxxxxx.a(this.g);
      } else {
         snowmanxxxxxx = snowmanxxxxx.a(this.f);
      }

      bfl.E();
      bfl.b(-0.5F, -0.5F, -0.5F);
      snowmanxxxx.b().a(snowmanxxxxxx, 1.0F, 1.0F, 1.0F, 1.0F);
      bfl.F();
      bfl.b(0.0F, 0.0F, 0.4375F);
      this.b(snowman);
      bfl.F();
      this.a(snowman, snowman + snowman.b.g() * 0.3F, snowman - 0.25, snowman + snowman.b.i() * 0.3F);
   }

   protected jy a(uo var1) {
      return null;
   }

   private void b(uo var1) {
      zx snowman = snowman.o();
      if (snowman != null) {
         uz snowmanx = new uz(snowman.o, 0.0, 0.0, 0.0, snowman);
         zw snowmanxx = snowmanx.l().b();
         snowmanx.l().b = 1;
         snowmanx.a = 0.0F;
         bfl.E();
         bfl.f();
         int snowmanxxx = snowman.p();
         if (snowmanxx == zy.bd) {
            snowmanxxx = snowmanxxx % 4 * 2;
         }

         bfl.b(snowmanxxx * 360.0F / 8.0F, 0.0F, 0.0F, 1.0F);
         if (snowmanxx == zy.bd) {
            this.b.a.a(a);
            bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
            float snowmanxxxx = 0.0078125F;
            bfl.a(snowmanxxxx, snowmanxxxx, snowmanxxxx);
            bfl.b(-64.0F, -64.0F, 0.0F);
            atg snowmanxxxxx = zy.bd.a(snowmanx.l(), snowman.o);
            bfl.b(0.0F, 0.0F, -1.0F);
            if (snowmanxxxxx != null) {
               this.e.o.k().a(snowmanxxxxx, true);
            }
         } else {
            bmi snowmanxxxx = null;
            if (snowmanxx == zy.aQ) {
               snowmanxxxx = this.e.T().a(bmp.l);
               this.e.P().a(bmh.g);
               if (snowmanxxxx instanceof bmp) {
                  bmp snowmanxxxxx = (bmp)snowmanxxxx;
                  double snowmanxxxxxx = snowmanxxxxx.j;
                  double snowmanxxxxxxx = snowmanxxxxx.k;
                  snowmanxxxxx.j = 0.0;
                  snowmanxxxxx.k = 0.0;
                  snowmanxxxxx.a(snowman.o, snowman.s, snowman.u, ns.g((float)(180 + snowman.b.b() * 90)), false, true);
                  snowmanxxxxx.j = snowmanxxxxxx;
                  snowmanxxxxx.k = snowmanxxxxxxx;
               } else {
                  snowmanxxxx = null;
               }
            }

            bfl.a(0.5F, 0.5F, 0.5F);
            if (!this.h.a(snowmanx.l()) || snowmanxx instanceof aat) {
               bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            }

            bfl.a();
            avc.b();
            this.h.a(snowmanx.l(), bgr.b.g);
            avc.a();
            bfl.b();
            if (snowmanxxxx != null && snowmanxxxx.k() > 0) {
               snowmanxxxx.j();
            }
         }

         bfl.e();
         bfl.F();
      }
   }

   protected void a(uo var1, double var2, double var4, double var6) {
      if (ave.v() && snowman.o() != null && snowman.o().s() && this.b.d == snowman) {
         float snowman = 1.6F;
         float snowmanx = 0.016666668F * snowman;
         double snowmanxx = snowman.h(this.b.c);
         float snowmanxxx = snowman.av() ? 32.0F : 64.0F;
         if (snowmanxx < snowmanxxx * snowmanxxx) {
            String snowmanxxxx = snowman.o().q();
            if (snowman.av()) {
               avn snowmanxxxxx = this.c();
               bfl.E();
               bfl.b((float)snowman + 0.0F, (float)snowman + snowman.K + 0.5F, (float)snowman);
               GL11.glNormal3f(0.0F, 1.0F, 0.0F);
               bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
               bfl.b(this.b.f, 1.0F, 0.0F, 0.0F);
               bfl.a(-snowmanx, -snowmanx, snowmanx);
               bfl.f();
               bfl.b(0.0F, 0.25F / snowmanx, 0.0F);
               bfl.a(false);
               bfl.l();
               bfl.b(770, 771);
               bfx snowmanxxxxxx = bfx.a();
               bfd snowmanxxxxxxx = snowmanxxxxxx.c();
               int snowmanxxxxxxxx = snowmanxxxxx.a(snowmanxxxx) / 2;
               bfl.x();
               snowmanxxxxxxx.a(7, bms.f);
               snowmanxxxxxxx.b((double)(-snowmanxxxxxxxx - 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               snowmanxxxxxxx.b((double)(-snowmanxxxxxxxx - 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               snowmanxxxxxxx.b((double)(snowmanxxxxxxxx + 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               snowmanxxxxxxx.b((double)(snowmanxxxxxxxx + 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               snowmanxxxxxx.b();
               bfl.w();
               bfl.a(true);
               snowmanxxxxx.a(snowmanxxxx, -snowmanxxxxx.a(snowmanxxxx) / 2, 0, 553648127);
               bfl.e();
               bfl.k();
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfl.F();
            } else {
               this.a(snowman, snowmanxxxx, snowman, snowman, snowman, 64);
            }
         }
      }
   }
}
