import com.google.common.collect.Lists;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class bjl<T extends pr> extends biv<T> {
   private static final Logger a = LogManager.getLogger();
   private static final blz e = new blz(16, 16);
   protected bbo f;
   protected FloatBuffer g = avd.h(4);
   protected List<blb<T>> h = Lists.newArrayList();
   protected boolean i = false;

   public bjl(biu var1, bbo var2, float var3) {
      super(snowman);
      this.f = snowman;
      this.c = snowman;
   }

   protected <V extends pr, U extends blb<V>> boolean a(U var1) {
      return this.h.add(snowman);
   }

   protected <V extends pr, U extends blb<V>> boolean b(U var1) {
      return this.h.remove(snowman);
   }

   public bbo b() {
      return this.f;
   }

   protected float a(float var1, float var2, float var3) {
      float snowman = snowman - snowman;

      while (snowman < -180.0F) {
         snowman += 360.0F;
      }

      while (snowman >= 180.0F) {
         snowman -= 360.0F;
      }

      return snowman + snowman * snowman;
   }

   public void C_() {
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.p();
      this.f.p = this.d(snowman, snowman);
      this.f.q = snowman.au();
      this.f.r = snowman.j_();

      try {
         float snowman = this.a(snowman.aJ, snowman.aI, snowman);
         float snowmanx = this.a(snowman.aL, snowman.aK, snowman);
         float snowmanxx = snowmanx - snowman;
         if (snowman.au() && snowman.m instanceof pr) {
            pr snowmanxxx = (pr)snowman.m;
            snowman = this.a(snowmanxxx.aJ, snowmanxxx.aI, snowman);
            snowmanxx = snowmanx - snowman;
            float snowmanxxxx = ns.g(snowmanxx);
            if (snowmanxxxx < -85.0F) {
               snowmanxxxx = -85.0F;
            }

            if (snowmanxxxx >= 85.0F) {
               snowmanxxxx = 85.0F;
            }

            snowman = snowmanx - snowmanxxxx;
            if (snowmanxxxx * snowmanxxxx > 2500.0F) {
               snowman += snowmanxxxx * 0.2F;
            }
         }

         float snowmanxxxxx = snowman.B + (snowman.z - snowman.B) * snowman;
         this.a(snowman, snowman, snowman, snowman);
         float snowmanxxxxxx = this.b(snowman, snowman);
         this.a(snowman, snowmanxxxxxx, snowman, snowman);
         bfl.B();
         bfl.a(-1.0F, -1.0F, 1.0F);
         this.a(snowman, snowman);
         float snowmanxxxxxxx = 0.0625F;
         bfl.b(0.0F, -1.5078125F, 0.0F);
         float snowmanxxxxxxxx = snowman.aA + (snowman.aB - snowman.aA) * snowman;
         float snowmanxxxxxxxxx = snowman.aC - snowman.aB * (1.0F - snowman);
         if (snowman.j_()) {
            snowmanxxxxxxxxx *= 3.0F;
         }

         if (snowmanxxxxxxxx > 1.0F) {
            snowmanxxxxxxxx = 1.0F;
         }

         bfl.d();
         this.f.a(snowman, snowmanxxxxxxxxx, snowmanxxxxxxxx, snowman);
         this.f.a(snowmanxxxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxx, snowmanxx, snowmanxxxxx, 0.0625F, snowman);
         if (this.i) {
            boolean snowmanxxxxxxxxxx = this.c(snowman);
            this.a(snowman, snowmanxxxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxx, snowmanxx, snowmanxxxxx, 0.0625F);
            if (snowmanxxxxxxxxxx) {
               this.e();
            }
         } else {
            boolean snowmanxxxxxxxxxx = this.c(snowman, snowman);
            this.a(snowman, snowmanxxxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxx, snowmanxx, snowmanxxxxx, 0.0625F);
            if (snowmanxxxxxxxxxx) {
               this.f();
            }

            bfl.a(true);
            if (!(snowman instanceof wn) || !((wn)snowman).v()) {
               this.a(snowman, snowmanxxxxxxxxx, snowmanxxxxxxxx, snowman, snowmanxxxxxx, snowmanxx, snowmanxxxxx, 0.0625F);
            }
         }

         bfl.C();
      } catch (Exception var19) {
         a.error("Couldn't render entity", var19);
      }

      bfl.g(bqs.r);
      bfl.w();
      bfl.g(bqs.q);
      bfl.o();
      bfl.F();
      if (!this.i) {
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   protected boolean c(T var1) {
      int snowman = 16777215;
      if (snowman instanceof wn) {
         aul snowmanx = (aul)snowman.bO();
         if (snowmanx != null) {
            String snowmanxx = avn.b(snowmanx.e());
            if (snowmanxx.length() >= 2) {
               snowman = this.c().b(snowmanxx.charAt(1));
            }
         }
      }

      float snowmanx = (snowman >> 16 & 0xFF) / 255.0F;
      float snowmanxx = (snowman >> 8 & 0xFF) / 255.0F;
      float snowmanxxx = (snowman & 0xFF) / 255.0F;
      bfl.f();
      bfl.g(bqs.q);
      bfl.c(snowmanx, snowmanxx, snowmanxxx, 1.0F);
      bfl.x();
      bfl.g(bqs.r);
      bfl.x();
      bfl.g(bqs.q);
      return true;
   }

   protected void e() {
      bfl.e();
      bfl.g(bqs.q);
      bfl.w();
      bfl.g(bqs.r);
      bfl.w();
      bfl.g(bqs.q);
   }

   protected void a(T var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      boolean snowman = !snowman.ax();
      boolean snowmanx = !snowman && !snowman.f(ave.A().h);
      if (snowman || snowmanx) {
         if (!this.c(snowman)) {
            return;
         }

         if (snowmanx) {
            bfl.E();
            bfl.c(1.0F, 1.0F, 1.0F, 0.15F);
            bfl.a(false);
            bfl.l();
            bfl.b(770, 771);
            bfl.a(516, 0.003921569F);
         }

         this.f.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         if (snowmanx) {
            bfl.k();
            bfl.a(516, 0.1F);
            bfl.F();
            bfl.a(true);
         }
      }
   }

   protected boolean c(T var1, float var2) {
      return this.a(snowman, snowman, true);
   }

   protected boolean a(T var1, float var2, boolean var3) {
      float snowman = snowman.c(snowman);
      int snowmanx = this.a(snowman, snowman, snowman);
      boolean snowmanxx = (snowmanx >> 24 & 0xFF) > 0;
      boolean snowmanxxx = snowman.au > 0 || snowman.ax > 0;
      if (!snowmanxx && !snowmanxxx) {
         return false;
      } else if (!snowmanxx && !snowman) {
         return false;
      } else {
         bfl.g(bqs.q);
         bfl.w();
         GL11.glTexEnvi(8960, 8704, bqs.t);
         GL11.glTexEnvi(8960, bqs.y, 8448);
         GL11.glTexEnvi(8960, bqs.z, bqs.q);
         GL11.glTexEnvi(8960, bqs.A, bqs.v);
         GL11.glTexEnvi(8960, bqs.C, 768);
         GL11.glTexEnvi(8960, bqs.D, 768);
         GL11.glTexEnvi(8960, bqs.F, 7681);
         GL11.glTexEnvi(8960, bqs.G, bqs.q);
         GL11.glTexEnvi(8960, bqs.J, 770);
         bfl.g(bqs.r);
         bfl.w();
         GL11.glTexEnvi(8960, 8704, bqs.t);
         GL11.glTexEnvi(8960, bqs.y, bqs.u);
         GL11.glTexEnvi(8960, bqs.z, bqs.w);
         GL11.glTexEnvi(8960, bqs.A, bqs.x);
         GL11.glTexEnvi(8960, bqs.B, bqs.w);
         GL11.glTexEnvi(8960, bqs.C, 768);
         GL11.glTexEnvi(8960, bqs.D, 768);
         GL11.glTexEnvi(8960, bqs.E, 770);
         GL11.glTexEnvi(8960, bqs.F, 7681);
         GL11.glTexEnvi(8960, bqs.G, bqs.x);
         GL11.glTexEnvi(8960, bqs.J, 770);
         ((Buffer)this.g).position(0);
         if (snowmanxxx) {
            this.g.put(1.0F);
            this.g.put(0.0F);
            this.g.put(0.0F);
            this.g.put(0.3F);
         } else {
            float snowmanxxxx = (snowmanx >> 24 & 0xFF) / 255.0F;
            float snowmanxxxxx = (snowmanx >> 16 & 0xFF) / 255.0F;
            float snowmanxxxxxx = (snowmanx >> 8 & 0xFF) / 255.0F;
            float snowmanxxxxxxx = (snowmanx & 0xFF) / 255.0F;
            this.g.put(snowmanxxxxx);
            this.g.put(snowmanxxxxxx);
            this.g.put(snowmanxxxxxxx);
            this.g.put(1.0F - snowmanxxxx);
         }

         ((Buffer)this.g).flip();
         GL11.glTexEnv(8960, 8705, this.g);
         bfl.g(bqs.s);
         bfl.w();
         bfl.i(e.b());
         GL11.glTexEnvi(8960, 8704, bqs.t);
         GL11.glTexEnvi(8960, bqs.y, 8448);
         GL11.glTexEnvi(8960, bqs.z, bqs.x);
         GL11.glTexEnvi(8960, bqs.A, bqs.r);
         GL11.glTexEnvi(8960, bqs.C, 768);
         GL11.glTexEnvi(8960, bqs.D, 768);
         GL11.glTexEnvi(8960, bqs.F, 7681);
         GL11.glTexEnvi(8960, bqs.G, bqs.x);
         GL11.glTexEnvi(8960, bqs.J, 770);
         bfl.g(bqs.q);
         return true;
      }
   }

   protected void f() {
      bfl.g(bqs.q);
      bfl.w();
      GL11.glTexEnvi(8960, 8704, bqs.t);
      GL11.glTexEnvi(8960, bqs.y, 8448);
      GL11.glTexEnvi(8960, bqs.z, bqs.q);
      GL11.glTexEnvi(8960, bqs.A, bqs.v);
      GL11.glTexEnvi(8960, bqs.C, 768);
      GL11.glTexEnvi(8960, bqs.D, 768);
      GL11.glTexEnvi(8960, bqs.F, 8448);
      GL11.glTexEnvi(8960, bqs.G, bqs.q);
      GL11.glTexEnvi(8960, bqs.H, bqs.v);
      GL11.glTexEnvi(8960, bqs.J, 770);
      GL11.glTexEnvi(8960, bqs.K, 770);
      bfl.g(bqs.r);
      GL11.glTexEnvi(8960, 8704, bqs.t);
      GL11.glTexEnvi(8960, bqs.y, 8448);
      GL11.glTexEnvi(8960, bqs.C, 768);
      GL11.glTexEnvi(8960, bqs.D, 768);
      GL11.glTexEnvi(8960, bqs.z, 5890);
      GL11.glTexEnvi(8960, bqs.A, bqs.x);
      GL11.glTexEnvi(8960, bqs.F, 8448);
      GL11.glTexEnvi(8960, bqs.J, 770);
      GL11.glTexEnvi(8960, bqs.G, 5890);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.g(bqs.s);
      bfl.x();
      bfl.i(0);
      GL11.glTexEnvi(8960, 8704, bqs.t);
      GL11.glTexEnvi(8960, bqs.y, 8448);
      GL11.glTexEnvi(8960, bqs.C, 768);
      GL11.glTexEnvi(8960, bqs.D, 768);
      GL11.glTexEnvi(8960, bqs.z, 5890);
      GL11.glTexEnvi(8960, bqs.A, bqs.x);
      GL11.glTexEnvi(8960, bqs.F, 8448);
      GL11.glTexEnvi(8960, bqs.J, 770);
      GL11.glTexEnvi(8960, bqs.G, 5890);
      bfl.g(bqs.q);
   }

   protected void a(T var1, double var2, double var4, double var6) {
      bfl.b((float)snowman, (float)snowman, (float)snowman);
   }

   protected void a(T var1, float var2, float var3, float var4) {
      bfl.b(180.0F - snowman, 0.0F, 1.0F, 0.0F);
      if (snowman.ax > 0) {
         float snowman = (snowman.ax + snowman - 1.0F) / 20.0F * 1.6F;
         snowman = ns.c(snowman);
         if (snowman > 1.0F) {
            snowman = 1.0F;
         }

         bfl.b(snowman * this.b(snowman), 0.0F, 0.0F, 1.0F);
      } else {
         String snowman = a.a(snowman.e_());
         if (snowman != null && (snowman.equals("Dinnerbone") || snowman.equals("Grumm")) && (!(snowman instanceof wn) || ((wn)snowman).a(wo.a))) {
            bfl.b(0.0F, snowman.K + 0.1F, 0.0F);
            bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
         }
      }
   }

   protected float d(T var1, float var2) {
      return snowman.l(snowman);
   }

   protected float b(T var1, float var2) {
      return snowman.W + snowman;
   }

   protected void a(T var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      for (blb<T> snowman : this.h) {
         boolean snowmanx = this.a(snowman, snowman, snowman.b());
         snowman.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         if (snowmanx) {
            this.f();
         }
      }
   }

   protected float b(T var1) {
      return 90.0F;
   }

   protected int a(T var1, float var2, float var3) {
      return 0;
   }

   protected void a(T var1, float var2) {
   }

   public void b(T var1, double var2, double var4, double var6) {
      if (this.a(snowman)) {
         double snowman = snowman.h(this.b.c);
         float snowmanx = snowman.av() ? 32.0F : 64.0F;
         if (!(snowman >= snowmanx * snowmanx)) {
            String snowmanxx = snowman.f_().d();
            float snowmanxxx = 0.02666667F;
            bfl.a(516, 0.1F);
            if (snowman.av()) {
               avn snowmanxxxx = this.c();
               bfl.E();
               bfl.b((float)snowman, (float)snowman + snowman.K + 0.5F - (snowman.j_() ? snowman.K / 2.0F : 0.0F), (float)snowman);
               GL11.glNormal3f(0.0F, 1.0F, 0.0F);
               bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
               bfl.b(this.b.f, 1.0F, 0.0F, 0.0F);
               bfl.a(-0.02666667F, -0.02666667F, 0.02666667F);
               bfl.b(0.0F, 9.374999F, 0.0F);
               bfl.f();
               bfl.a(false);
               bfl.l();
               bfl.x();
               bfl.a(770, 771, 1, 0);
               int snowmanxxxxx = snowmanxxxx.a(snowmanxx) / 2;
               bfx snowmanxxxxxx = bfx.a();
               bfd snowmanxxxxxxx = snowmanxxxxxx.c();
               snowmanxxxxxxx.a(7, bms.f);
               snowmanxxxxxxx.b((double)(-snowmanxxxxx - 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               snowmanxxxxxxx.b((double)(-snowmanxxxxx - 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               snowmanxxxxxxx.b((double)(snowmanxxxxx + 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               snowmanxxxxxxx.b((double)(snowmanxxxxx + 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               snowmanxxxxxx.b();
               bfl.w();
               bfl.a(true);
               snowmanxxxx.a(snowmanxx, -snowmanxxxx.a(snowmanxx) / 2, 0, 553648127);
               bfl.e();
               bfl.k();
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfl.F();
            } else {
               this.a(snowman, snowman, snowman - (snowman.j_() ? snowman.K / 2.0F : 0.0), snowman, snowmanxx, 0.02666667F, snowman);
            }
         }
      }
   }

   protected boolean a(T var1) {
      bew snowman = ave.A().h;
      if (snowman instanceof wn && snowman != snowman) {
         auq snowmanx = snowman.bO();
         auq snowmanxx = snowman.bO();
         if (snowmanx != null) {
            auq.a snowmanxxx = snowmanx.i();
            switch (snowmanxxx) {
               case a:
                  return true;
               case b:
                  return false;
               case c:
                  return snowmanxx == null || snowmanx.a(snowmanxx);
               case d:
                  return snowmanxx == null || !snowmanx.a(snowmanxx);
               default:
                  return true;
            }
         }
      }

      return ave.v() && snowman != this.b.c && !snowman.f(snowman) && snowman.l == null;
   }

   public void a(boolean var1) {
      this.i = snowman;
   }

   static {
      int[] snowman = e.e();

      for (int snowmanx = 0; snowmanx < 256; snowmanx++) {
         snowman[snowmanx] = -1;
      }

      e.d();
   }
}
