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
      super(☃);
      this.f = ☃;
      this.c = ☃;
   }

   protected <V extends pr, U extends blb<V>> boolean a(U var1) {
      return this.h.add(☃);
   }

   protected <V extends pr, U extends blb<V>> boolean b(U var1) {
      return this.h.remove(☃);
   }

   public bbo b() {
      return this.f;
   }

   protected float a(float var1, float var2, float var3) {
      float ☃ = ☃ - ☃;

      while (☃ < -180.0F) {
         ☃ += 360.0F;
      }

      while (☃ >= 180.0F) {
         ☃ -= 360.0F;
      }

      return ☃ + ☃ * ☃;
   }

   public void C_() {
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.p();
      this.f.p = this.d(☃, ☃);
      this.f.q = ☃.au();
      this.f.r = ☃.j_();

      try {
         float ☃ = this.a(☃.aJ, ☃.aI, ☃);
         float ☃x = this.a(☃.aL, ☃.aK, ☃);
         float ☃xx = ☃x - ☃;
         if (☃.au() && ☃.m instanceof pr) {
            pr ☃xxx = (pr)☃.m;
            ☃ = this.a(☃xxx.aJ, ☃xxx.aI, ☃);
            ☃xx = ☃x - ☃;
            float ☃xxxx = ns.g(☃xx);
            if (☃xxxx < -85.0F) {
               ☃xxxx = -85.0F;
            }

            if (☃xxxx >= 85.0F) {
               ☃xxxx = 85.0F;
            }

            ☃ = ☃x - ☃xxxx;
            if (☃xxxx * ☃xxxx > 2500.0F) {
               ☃ += ☃xxxx * 0.2F;
            }
         }

         float ☃xxxxx = ☃.B + (☃.z - ☃.B) * ☃;
         this.a(☃, ☃, ☃, ☃);
         float ☃xxxxxx = this.b(☃, ☃);
         this.a(☃, ☃xxxxxx, ☃, ☃);
         bfl.B();
         bfl.a(-1.0F, -1.0F, 1.0F);
         this.a(☃, ☃);
         float ☃xxxxxxx = 0.0625F;
         bfl.b(0.0F, -1.5078125F, 0.0F);
         float ☃xxxxxxxx = ☃.aA + (☃.aB - ☃.aA) * ☃;
         float ☃xxxxxxxxx = ☃.aC - ☃.aB * (1.0F - ☃);
         if (☃.j_()) {
            ☃xxxxxxxxx *= 3.0F;
         }

         if (☃xxxxxxxx > 1.0F) {
            ☃xxxxxxxx = 1.0F;
         }

         bfl.d();
         this.f.a(☃, ☃xxxxxxxxx, ☃xxxxxxxx, ☃);
         this.f.a(☃xxxxxxxxx, ☃xxxxxxxx, ☃xxxxxx, ☃xx, ☃xxxxx, 0.0625F, ☃);
         if (this.i) {
            boolean ☃xxxxxxxxxx = this.c(☃);
            this.a(☃, ☃xxxxxxxxx, ☃xxxxxxxx, ☃xxxxxx, ☃xx, ☃xxxxx, 0.0625F);
            if (☃xxxxxxxxxx) {
               this.e();
            }
         } else {
            boolean ☃xxxxxxxxxx = this.c(☃, ☃);
            this.a(☃, ☃xxxxxxxxx, ☃xxxxxxxx, ☃xxxxxx, ☃xx, ☃xxxxx, 0.0625F);
            if (☃xxxxxxxxxx) {
               this.f();
            }

            bfl.a(true);
            if (!(☃ instanceof wn) || !((wn)☃).v()) {
               this.a(☃, ☃xxxxxxxxx, ☃xxxxxxxx, ☃, ☃xxxxxx, ☃xx, ☃xxxxx, 0.0625F);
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
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   protected boolean c(T var1) {
      int ☃ = 16777215;
      if (☃ instanceof wn) {
         aul ☃x = (aul)☃.bO();
         if (☃x != null) {
            String ☃xx = avn.b(☃x.e());
            if (☃xx.length() >= 2) {
               ☃ = this.c().b(☃xx.charAt(1));
            }
         }
      }

      float ☃x = (☃ >> 16 & 0xFF) / 255.0F;
      float ☃xx = (☃ >> 8 & 0xFF) / 255.0F;
      float ☃xxx = (☃ & 0xFF) / 255.0F;
      bfl.f();
      bfl.g(bqs.q);
      bfl.c(☃x, ☃xx, ☃xxx, 1.0F);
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
      boolean ☃ = !☃.ax();
      boolean ☃x = !☃ && !☃.f(ave.A().h);
      if (☃ || ☃x) {
         if (!this.c(☃)) {
            return;
         }

         if (☃x) {
            bfl.E();
            bfl.c(1.0F, 1.0F, 1.0F, 0.15F);
            bfl.a(false);
            bfl.l();
            bfl.b(770, 771);
            bfl.a(516, 0.003921569F);
         }

         this.f.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
         if (☃x) {
            bfl.k();
            bfl.a(516, 0.1F);
            bfl.F();
            bfl.a(true);
         }
      }
   }

   protected boolean c(T var1, float var2) {
      return this.a(☃, ☃, true);
   }

   protected boolean a(T var1, float var2, boolean var3) {
      float ☃ = ☃.c(☃);
      int ☃x = this.a(☃, ☃, ☃);
      boolean ☃xx = (☃x >> 24 & 0xFF) > 0;
      boolean ☃xxx = ☃.au > 0 || ☃.ax > 0;
      if (!☃xx && !☃xxx) {
         return false;
      } else if (!☃xx && !☃) {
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
         if (☃xxx) {
            this.g.put(1.0F);
            this.g.put(0.0F);
            this.g.put(0.0F);
            this.g.put(0.3F);
         } else {
            float ☃xxxx = (☃x >> 24 & 0xFF) / 255.0F;
            float ☃xxxxx = (☃x >> 16 & 0xFF) / 255.0F;
            float ☃xxxxxx = (☃x >> 8 & 0xFF) / 255.0F;
            float ☃xxxxxxx = (☃x & 0xFF) / 255.0F;
            this.g.put(☃xxxxx);
            this.g.put(☃xxxxxx);
            this.g.put(☃xxxxxxx);
            this.g.put(1.0F - ☃xxxx);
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
      bfl.b((float)☃, (float)☃, (float)☃);
   }

   protected void a(T var1, float var2, float var3, float var4) {
      bfl.b(180.0F - ☃, 0.0F, 1.0F, 0.0F);
      if (☃.ax > 0) {
         float ☃ = (☃.ax + ☃ - 1.0F) / 20.0F * 1.6F;
         ☃ = ns.c(☃);
         if (☃ > 1.0F) {
            ☃ = 1.0F;
         }

         bfl.b(☃ * this.b(☃), 0.0F, 0.0F, 1.0F);
      } else {
         String ☃ = a.a(☃.e_());
         if (☃ != null && (☃.equals("Dinnerbone") || ☃.equals("Grumm")) && (!(☃ instanceof wn) || ((wn)☃).a(wo.a))) {
            bfl.b(0.0F, ☃.K + 0.1F, 0.0F);
            bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
         }
      }
   }

   protected float d(T var1, float var2) {
      return ☃.l(☃);
   }

   protected float b(T var1, float var2) {
      return ☃.W + ☃;
   }

   protected void a(T var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      for (blb<T> ☃ : this.h) {
         boolean ☃x = this.a(☃, ☃, ☃.b());
         ☃.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
         if (☃x) {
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
      if (this.a(☃)) {
         double ☃ = ☃.h(this.b.c);
         float ☃x = ☃.av() ? 32.0F : 64.0F;
         if (!(☃ >= ☃x * ☃x)) {
            String ☃xx = ☃.f_().d();
            float ☃xxx = 0.02666667F;
            bfl.a(516, 0.1F);
            if (☃.av()) {
               avn ☃xxxx = this.c();
               bfl.E();
               bfl.b((float)☃, (float)☃ + ☃.K + 0.5F - (☃.j_() ? ☃.K / 2.0F : 0.0F), (float)☃);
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
               int ☃xxxxx = ☃xxxx.a(☃xx) / 2;
               bfx ☃xxxxxx = bfx.a();
               bfd ☃xxxxxxx = ☃xxxxxx.c();
               ☃xxxxxxx.a(7, bms.f);
               ☃xxxxxxx.b((double)(-☃xxxxx - 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               ☃xxxxxxx.b((double)(-☃xxxxx - 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               ☃xxxxxxx.b((double)(☃xxxxx + 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               ☃xxxxxxx.b((double)(☃xxxxx + 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               ☃xxxxxx.b();
               bfl.w();
               bfl.a(true);
               ☃xxxx.a(☃xx, -☃xxxx.a(☃xx) / 2, 0, 553648127);
               bfl.e();
               bfl.k();
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfl.F();
            } else {
               this.a(☃, ☃, ☃ - (☃.j_() ? ☃.K / 2.0F : 0.0), ☃, ☃xx, 0.02666667F, ☃);
            }
         }
      }
   }

   protected boolean a(T var1) {
      bew ☃ = ave.A().h;
      if (☃ instanceof wn && ☃ != ☃) {
         auq ☃x = ☃.bO();
         auq ☃xx = ☃.bO();
         if (☃x != null) {
            auq.a ☃xxx = ☃x.i();
            switch (☃xxx) {
               case a:
                  return true;
               case b:
                  return false;
               case c:
                  return ☃xx == null || ☃x.a(☃xx);
               case d:
                  return ☃xx == null || !☃x.a(☃xx);
               default:
                  return true;
            }
         }
      }

      return ave.v() && ☃ != this.b.c && !☃.f(☃) && ☃.l == null;
   }

   public void a(boolean var1) {
      this.i = ☃;
   }

   static {
      int[] ☃ = e.e();

      for (int ☃x = 0; ☃x < 256; ☃x++) {
         ☃[☃x] = -1;
      }

      e.d();
   }
}
