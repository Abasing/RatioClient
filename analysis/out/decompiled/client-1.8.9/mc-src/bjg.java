import org.lwjgl.opengl.GL11;

public class bjg extends biv<uo> {
   private static final jy a = new jy("textures/map/map_background.png");
   private final ave e = ave.A();
   private final bov f = new bov("item_frame", "normal");
   private final bov g = new bov("item_frame", "map");
   private bjh h;

   public bjg(biu var1, bjh var2) {
      super(☃);
      this.h = ☃;
   }

   public void a(uo var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      cj ☃ = ☃.n();
      double ☃x = ☃.n() - ☃.s + ☃;
      double ☃xx = ☃.o() - ☃.t + ☃;
      double ☃xxx = ☃.p() - ☃.u + ☃;
      bfl.b(☃x + 0.5, ☃xx + 0.5, ☃xxx + 0.5);
      bfl.b(180.0F - ☃.y, 0.0F, 1.0F, 0.0F);
      this.b.a.a(bmh.g);
      bgd ☃xxxx = this.e.ae();
      bou ☃xxxxx = ☃xxxx.a().b();
      boq ☃xxxxxx;
      if (☃.o() != null && ☃.o().b() == zy.bd) {
         ☃xxxxxx = ☃xxxxx.a(this.g);
      } else {
         ☃xxxxxx = ☃xxxxx.a(this.f);
      }

      bfl.E();
      bfl.b(-0.5F, -0.5F, -0.5F);
      ☃xxxx.b().a(☃xxxxxx, 1.0F, 1.0F, 1.0F, 1.0F);
      bfl.F();
      bfl.b(0.0F, 0.0F, 0.4375F);
      this.b(☃);
      bfl.F();
      this.a(☃, ☃ + ☃.b.g() * 0.3F, ☃ - 0.25, ☃ + ☃.b.i() * 0.3F);
   }

   protected jy a(uo var1) {
      return null;
   }

   private void b(uo var1) {
      zx ☃ = ☃.o();
      if (☃ != null) {
         uz ☃x = new uz(☃.o, 0.0, 0.0, 0.0, ☃);
         zw ☃xx = ☃x.l().b();
         ☃x.l().b = 1;
         ☃x.a = 0.0F;
         bfl.E();
         bfl.f();
         int ☃xxx = ☃.p();
         if (☃xx == zy.bd) {
            ☃xxx = ☃xxx % 4 * 2;
         }

         bfl.b(☃xxx * 360.0F / 8.0F, 0.0F, 0.0F, 1.0F);
         if (☃xx == zy.bd) {
            this.b.a.a(a);
            bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
            float ☃xxxx = 0.0078125F;
            bfl.a(☃xxxx, ☃xxxx, ☃xxxx);
            bfl.b(-64.0F, -64.0F, 0.0F);
            atg ☃xxxxx = zy.bd.a(☃x.l(), ☃.o);
            bfl.b(0.0F, 0.0F, -1.0F);
            if (☃xxxxx != null) {
               this.e.o.k().a(☃xxxxx, true);
            }
         } else {
            bmi ☃xxxx = null;
            if (☃xx == zy.aQ) {
               ☃xxxx = this.e.T().a(bmp.l);
               this.e.P().a(bmh.g);
               if (☃xxxx instanceof bmp) {
                  bmp ☃xxxxx = (bmp)☃xxxx;
                  double ☃xxxxxx = ☃xxxxx.j;
                  double ☃xxxxxxx = ☃xxxxx.k;
                  ☃xxxxx.j = 0.0;
                  ☃xxxxx.k = 0.0;
                  ☃xxxxx.a(☃.o, ☃.s, ☃.u, ns.g((float)(180 + ☃.b.b() * 90)), false, true);
                  ☃xxxxx.j = ☃xxxxxx;
                  ☃xxxxx.k = ☃xxxxxxx;
               } else {
                  ☃xxxx = null;
               }
            }

            bfl.a(0.5F, 0.5F, 0.5F);
            if (!this.h.a(☃x.l()) || ☃xx instanceof aat) {
               bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            }

            bfl.a();
            avc.b();
            this.h.a(☃x.l(), bgr.b.g);
            avc.a();
            bfl.b();
            if (☃xxxx != null && ☃xxxx.k() > 0) {
               ☃xxxx.j();
            }
         }

         bfl.e();
         bfl.F();
      }
   }

   protected void a(uo var1, double var2, double var4, double var6) {
      if (ave.v() && ☃.o() != null && ☃.o().s() && this.b.d == ☃) {
         float ☃ = 1.6F;
         float ☃x = 0.016666668F * ☃;
         double ☃xx = ☃.h(this.b.c);
         float ☃xxx = ☃.av() ? 32.0F : 64.0F;
         if (☃xx < ☃xxx * ☃xxx) {
            String ☃xxxx = ☃.o().q();
            if (☃.av()) {
               avn ☃xxxxx = this.c();
               bfl.E();
               bfl.b((float)☃ + 0.0F, (float)☃ + ☃.K + 0.5F, (float)☃);
               GL11.glNormal3f(0.0F, 1.0F, 0.0F);
               bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
               bfl.b(this.b.f, 1.0F, 0.0F, 0.0F);
               bfl.a(-☃x, -☃x, ☃x);
               bfl.f();
               bfl.b(0.0F, 0.25F / ☃x, 0.0F);
               bfl.a(false);
               bfl.l();
               bfl.b(770, 771);
               bfx ☃xxxxxx = bfx.a();
               bfd ☃xxxxxxx = ☃xxxxxx.c();
               int ☃xxxxxxxx = ☃xxxxx.a(☃xxxx) / 2;
               bfl.x();
               ☃xxxxxxx.a(7, bms.f);
               ☃xxxxxxx.b((double)(-☃xxxxxxxx - 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               ☃xxxxxxx.b((double)(-☃xxxxxxxx - 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               ☃xxxxxxx.b((double)(☃xxxxxxxx + 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               ☃xxxxxxx.b((double)(☃xxxxxxxx + 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               ☃xxxxxx.b();
               bfl.w();
               bfl.a(true);
               ☃xxxxx.a(☃xxxx, -☃xxxxx.a(☃xxxx) / 2, 0, 553648127);
               bfl.e();
               bfl.k();
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfl.F();
            } else {
               this.a(☃, ☃xxxx, ☃, ☃, ☃, 64);
            }
         }
      }
   }
}
