import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;

public class bfk implements bnj {
   private static final Logger e = LogManager.getLogger();
   private static final jy f = new jy("textures/environment/rain.png");
   private static final jy g = new jy("textures/environment/snow.png");
   public static boolean a;
   public static int b;
   private ave h;
   private final bni i;
   private Random j = new Random();
   private float k;
   public final bfn c;
   private final avq l;
   private int m;
   private pk n;
   private nv o = new nv();
   private nv p = new nv();
   private float q = 4.0F;
   private float r = 4.0F;
   private float s;
   private float t;
   private float u;
   private float v;
   private float w;
   private float x;
   private float y;
   private float z;
   private float A;
   private boolean B;
   private boolean C = true;
   private boolean D = true;
   private long E = ave.J();
   private long F;
   private final blz G;
   private final int[] H;
   private final jy I;
   private boolean J;
   private float K;
   private float L;
   private int M;
   private float[] N = new float[1024];
   private float[] O = new float[1024];
   private FloatBuffer P = avd.h(16);
   private float Q;
   private float R;
   private float S;
   private float T;
   private float U;
   private int V = 0;
   private boolean W = false;
   private double X = 1.0;
   private double Y;
   private double Z;
   private blr aa;
   private static final jy[] ab = new jy[]{
      new jy("shaders/post/notch.json"),
      new jy("shaders/post/fxaa.json"),
      new jy("shaders/post/art.json"),
      new jy("shaders/post/bumpy.json"),
      new jy("shaders/post/blobs2.json"),
      new jy("shaders/post/pencil.json"),
      new jy("shaders/post/color_convolve.json"),
      new jy("shaders/post/deconverge.json"),
      new jy("shaders/post/flip.json"),
      new jy("shaders/post/invert.json"),
      new jy("shaders/post/ntsc.json"),
      new jy("shaders/post/outline.json"),
      new jy("shaders/post/phosphor.json"),
      new jy("shaders/post/scan_pincushion.json"),
      new jy("shaders/post/sobel.json"),
      new jy("shaders/post/bits.json"),
      new jy("shaders/post/desaturate.json"),
      new jy("shaders/post/green.json"),
      new jy("shaders/post/blur.json"),
      new jy("shaders/post/wobble.json"),
      new jy("shaders/post/blobs.json"),
      new jy("shaders/post/antialias.json"),
      new jy("shaders/post/creeper.json"),
      new jy("shaders/post/spider.json")
   };
   public static final int d = ab.length;
   private int ac = d;
   private boolean ad = false;
   private int ae = 0;

   public bfk(ave var1, bni var2) {
      this.h = snowman;
      this.i = snowman;
      this.c = snowman.ah();
      this.l = new avq(snowman.P());
      this.G = new blz(16, 16);
      this.I = snowman.P().a("lightMap", this.G);
      this.H = this.G.e();
      this.aa = null;

      for (int snowman = 0; snowman < 32; snowman++) {
         for (int snowmanx = 0; snowmanx < 32; snowmanx++) {
            float snowmanxx = snowmanx - 16;
            float snowmanxxx = snowman - 16;
            float snowmanxxxx = ns.c(snowmanxx * snowmanxx + snowmanxxx * snowmanxxx);
            this.N[snowman << 5 | snowmanx] = -snowmanxxx / snowmanxxxx;
            this.O[snowman << 5 | snowmanx] = snowmanxx / snowmanxxxx;
         }
      }
   }

   public boolean a() {
      return bqs.O && this.aa != null;
   }

   public void b() {
      if (this.aa != null) {
         this.aa.a();
      }

      this.aa = null;
      this.ac = d;
   }

   public void c() {
      this.ad = !this.ad;
   }

   public void a(pk var1) {
      if (bqs.O) {
         if (this.aa != null) {
            this.aa.a();
         }

         this.aa = null;
         if (snowman instanceof vn) {
            this.a(new jy("shaders/post/creeper.json"));
         } else if (snowman instanceof wc) {
            this.a(new jy("shaders/post/spider.json"));
         } else if (snowman instanceof vo) {
            this.a(new jy("shaders/post/invert.json"));
         }
      }
   }

   public void d() {
      if (bqs.O) {
         if (this.h.ac() instanceof wn) {
            if (this.aa != null) {
               this.aa.a();
            }

            this.ac = (this.ac + 1) % (ab.length + 1);
            if (this.ac != d) {
               this.a(ab[this.ac]);
            } else {
               this.aa = null;
            }
         }
      }
   }

   private void a(jy var1) {
      try {
         this.aa = new blr(this.h.P(), this.i, this.h.b(), snowman);
         this.aa.a(this.h.d, this.h.e);
         this.ad = true;
      } catch (IOException var3) {
         e.warn("Failed to load shader: " + snowman, var3);
         this.ac = d;
         this.ad = false;
      } catch (JsonSyntaxException var4) {
         e.warn("Failed to load shader: " + snowman, var4);
         this.ac = d;
         this.ad = false;
      }
   }

   @Override
   public void a(bni var1) {
      if (this.aa != null) {
         this.aa.a();
      }

      this.aa = null;
      if (this.ac != d) {
         this.a(ab[this.ac]);
      } else {
         this.a(this.h.ac());
      }
   }

   public void e() {
      if (bqs.O && blu.b() == null) {
         blu.a();
      }

      this.l();
      this.m();
      this.T = this.U;
      this.r = this.q;
      if (this.h.t.aG) {
         float snowman = this.h.t.a * 0.6F + 0.2F;
         float snowmanx = snowman * snowman * snowman * 8.0F;
         this.u = this.o.a(this.s, 0.05F * snowmanx);
         this.v = this.p.a(this.t, 0.05F * snowmanx);
         this.w = 0.0F;
         this.s = 0.0F;
         this.t = 0.0F;
      } else {
         this.u = 0.0F;
         this.v = 0.0F;
         this.o.a();
         this.p.a();
      }

      if (this.h.ac() == null) {
         this.h.a(this.h.h);
      }

      float snowman = this.h.f.o(new cj(this.h.ac()));
      float snowmanx = this.h.t.c / 32.0F;
      float snowmanxx = snowman * (1.0F - snowmanx) + snowmanx;
      this.U = this.U + (snowmanxx - this.U) * 0.1F;
      this.m++;
      this.c.a();
      this.o();
      this.A = this.z;
      if (bfc.d) {
         this.z += 0.05F;
         if (this.z > 1.0F) {
            this.z = 1.0F;
         }

         bfc.d = false;
      } else if (this.z > 0.0F) {
         this.z -= 0.0125F;
      }
   }

   public blr f() {
      return this.aa;
   }

   public void a(int var1, int var2) {
      if (bqs.O) {
         if (this.aa != null) {
            this.aa.a(snowman, snowman);
         }

         this.h.g.a(snowman, snowman);
      }
   }

   public void a(float var1) {
      pk snowman = this.h.ac();
      if (snowman != null) {
         if (this.h.f != null) {
            this.h.A.a("pick");
            this.h.i = null;
            double snowmanx = this.h.c.d();
            this.h.s = snowman.a(snowmanx, snowman);
            double snowmanxx = snowmanx;
            aui snowmanxxx = snowman.e(snowman);
            boolean snowmanxxxx = false;
            int snowmanxxxxx = 3;
            if (this.h.c.i()) {
               snowmanx = 6.0;
               snowmanxx = 6.0;
            } else {
               if (snowmanx > 3.0) {
                  snowmanxxxx = true;
               }

               snowmanx = snowmanx;
            }

            if (this.h.s != null) {
               snowmanxx = this.h.s.c.f(snowmanxxx);
            }

            aui snowmanxxxxxx = snowman.d(snowman);
            aui snowmanxxxxxxx = snowmanxxx.b(snowmanxxxxxx.a * snowmanx, snowmanxxxxxx.b * snowmanx, snowmanxxxxxx.c * snowmanx);
            this.n = null;
            aui snowmanxxxxxxxx = null;
            float snowmanxxxxxxxxx = 1.0F;
            List<pk> snowmanxxxxxxxxxx = this.h
               .f
               .a(snowman, snowman.aR().a(snowmanxxxxxx.a * snowmanx, snowmanxxxxxx.b * snowmanx, snowmanxxxxxx.c * snowmanx).b(snowmanxxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxx), Predicates.and(po.d, new Predicate<pk>() {
                  public boolean a(pk var1) {
                     return snowman.ad();
                  }
               }));
            double snowmanxxxxxxxxxxx = snowmanxx;

            for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx < snowmanxxxxxxxxxx.size(); snowmanxxxxxxxxxxxx++) {
               pk snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxx.get(snowmanxxxxxxxxxxxx);
               float snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.ao();
               aug snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.aR().b(snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx);
               auh snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.a(snowmanxxx, snowmanxxxxxxx);
               if (snowmanxxxxxxxxxxxxxxx.a(snowmanxxx)) {
                  if (snowmanxxxxxxxxxxx >= 0.0) {
                     this.n = snowmanxxxxxxxxxxxxx;
                     snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxxxx == null ? snowmanxxx : snowmanxxxxxxxxxxxxxxxx.c;
                     snowmanxxxxxxxxxxx = 0.0;
                  }
               } else if (snowmanxxxxxxxxxxxxxxxx != null) {
                  double snowmanxxxxxxxxxxxxxxxxx = snowmanxxx.f(snowmanxxxxxxxxxxxxxxxx.c);
                  if (snowmanxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxx || snowmanxxxxxxxxxxx == 0.0) {
                     if (snowmanxxxxxxxxxxxxx == snowman.m) {
                        if (snowmanxxxxxxxxxxx == 0.0) {
                           this.n = snowmanxxxxxxxxxxxxx;
                           snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxxxx.c;
                        }
                     } else {
                        this.n = snowmanxxxxxxxxxxxxx;
                        snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxxxx.c;
                        snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx;
                     }
                  }
               }
            }

            if (this.n != null && snowmanxxxx && snowmanxxx.f(snowmanxxxxxxxx) > 3.0) {
               this.n = null;
               this.h.s = new auh(auh.a.a, snowmanxxxxxxxx, null, new cj(snowmanxxxxxxxx));
            }

            if (this.n != null && (snowmanxxxxxxxxxxx < snowmanxx || this.h.s == null)) {
               this.h.s = new auh(this.n, snowmanxxxxxxxx);
               if (this.n instanceof pr || this.n instanceof uo) {
                  this.h.i = this.n;
               }
            }

            this.h.A.b();
         }
      }
   }

   private void l() {
      float snowman = 1.0F;
      if (this.h.ac() instanceof bet) {
         bet snowmanx = (bet)this.h.ac();
         snowman = snowmanx.o();
      }

      this.y = this.x;
      this.x = this.x + (snowman - this.x) * 0.5F;
      if (this.x > 1.5F) {
         this.x = 1.5F;
      }

      if (this.x < 0.1F) {
         this.x = 0.1F;
      }
   }

   private float a(float var1, boolean var2) {
      if (this.W) {
         return 90.0F;
      } else {
         pk snowman = this.h.ac();
         float snowmanx = 70.0F;
         if (snowman) {
            snowmanx = this.h.t.aI;
            snowmanx *= this.y + (this.x - this.y) * snowman;
         }

         if (snowman instanceof pr && ((pr)snowman).bn() <= 0.0F) {
            float snowmanxx = ((pr)snowman).ax + snowman;
            snowmanx /= (1.0F - 500.0F / (snowmanxx + 500.0F)) * 2.0F + 1.0F;
         }

         afh snowmanxx = auz.a(this.h.f, snowman, snowman);
         if (snowmanxx.t() == arm.h) {
            snowmanx = snowmanx * 60.0F / 70.0F;
         }

         return snowmanx;
      }
   }

   private void d(float var1) {
      if (this.h.ac() instanceof pr) {
         pr snowman = (pr)this.h.ac();
         float snowmanx = snowman.au - snowman;
         if (snowman.bn() <= 0.0F) {
            float snowmanxx = snowman.ax + snowman;
            bfl.b(40.0F - 8000.0F / (snowmanxx + 200.0F), 0.0F, 0.0F, 1.0F);
         }

         if (snowmanx < 0.0F) {
            return;
         }

         snowmanx /= snowman.av;
         snowmanx = ns.a(snowmanx * snowmanx * snowmanx * snowmanx * (float) Math.PI);
         float snowmanxx = snowman.aw;
         bfl.b(-snowmanxx, 0.0F, 1.0F, 0.0F);
         bfl.b(-snowmanx * 14.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(snowmanxx, 0.0F, 1.0F, 0.0F);
      }
   }

   private void e(float var1) {
      if (this.h.ac() instanceof wn) {
         wn snowman = (wn)this.h.ac();
         float snowmanx = snowman.M - snowman.L;
         float snowmanxx = -(snowman.M + snowmanx * snowman);
         float snowmanxxx = snowman.bn + (snowman.bo - snowman.bn) * snowman;
         float snowmanxxxx = snowman.aE + (snowman.aF - snowman.aE) * snowman;
         bfl.b(ns.a(snowmanxx * (float) Math.PI) * snowmanxxx * 0.5F, -Math.abs(ns.b(snowmanxx * (float) Math.PI) * snowmanxxx), 0.0F);
         bfl.b(ns.a(snowmanxx * (float) Math.PI) * snowmanxxx * 3.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(Math.abs(ns.b(snowmanxx * (float) Math.PI - 0.2F) * snowmanxxx) * 5.0F, 1.0F, 0.0F, 0.0F);
         bfl.b(snowmanxxxx, 1.0F, 0.0F, 0.0F);
      }
   }

   private void f(float var1) {
      pk snowman = this.h.ac();
      float snowmanx = snowman.aS();
      double snowmanxx = snowman.p + (snowman.s - snowman.p) * snowman;
      double snowmanxxx = snowman.q + (snowman.t - snowman.q) * snowman + snowmanx;
      double snowmanxxxx = snowman.r + (snowman.u - snowman.r) * snowman;
      if (snowman instanceof pr && ((pr)snowman).bJ()) {
         snowmanx = (float)(snowmanx + 1.0);
         bfl.b(0.0F, 0.3F, 0.0F);
         if (!this.h.t.aH) {
            cj snowmanxxxxx = new cj(snowman);
            alz snowmanxxxxxx = this.h.f.p(snowmanxxxxx);
            afh snowmanxxxxxxx = snowmanxxxxxx.c();
            if (snowmanxxxxxxx == afi.C) {
               int snowmanxxxxxxxx = snowmanxxxxxx.b(afg.O).b();
               bfl.b((float)(snowmanxxxxxxxx * 90), 0.0F, 1.0F, 0.0F);
            }

            bfl.b(snowman.A + (snowman.y - snowman.A) * snowman + 180.0F, 0.0F, -1.0F, 0.0F);
            bfl.b(snowman.B + (snowman.z - snowman.B) * snowman, -1.0F, 0.0F, 0.0F);
         }
      } else if (this.h.t.aB > 0) {
         double snowmanxxxxx = this.r + (this.q - this.r) * snowman;
         if (this.h.t.aH) {
            bfl.b(0.0F, 0.0F, (float)(-snowmanxxxxx));
         } else {
            float snowmanxxxxxx = snowman.y;
            float snowmanxxxxxxx = snowman.z;
            if (this.h.t.aB == 2) {
               snowmanxxxxxxx += 180.0F;
            }

            double snowmanxxxxxxxx = -ns.a(snowmanxxxxxx / 180.0F * (float) Math.PI) * ns.b(snowmanxxxxxxx / 180.0F * (float) Math.PI) * snowmanxxxxx;
            double snowmanxxxxxxxxx = ns.b(snowmanxxxxxx / 180.0F * (float) Math.PI) * ns.b(snowmanxxxxxxx / 180.0F * (float) Math.PI) * snowmanxxxxx;
            double snowmanxxxxxxxxxx = -ns.a(snowmanxxxxxxx / 180.0F * (float) Math.PI) * snowmanxxxxx;

            for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < 8; snowmanxxxxxxxxxxx++) {
               float snowmanxxxxxxxxxxxx = (snowmanxxxxxxxxxxx & 1) * 2 - 1;
               float snowmanxxxxxxxxxxxxx = (snowmanxxxxxxxxxxx >> 1 & 1) * 2 - 1;
               float snowmanxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxx >> 2 & 1) * 2 - 1;
               snowmanxxxxxxxxxxxx *= 0.1F;
               snowmanxxxxxxxxxxxxx *= 0.1F;
               snowmanxxxxxxxxxxxxxx *= 0.1F;
               auh snowmanxxxxxxxxxxxxxxx = this.h
                  .f
                  .a(
                     new aui(snowmanxx + snowmanxxxxxxxxxxxx, snowmanxxx + snowmanxxxxxxxxxxxxx, snowmanxxxx + snowmanxxxxxxxxxxxxxx),
                     new aui(snowmanxx - snowmanxxxxxxxx + snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx, snowmanxxx - snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxx, snowmanxxxx - snowmanxxxxxxxxx + snowmanxxxxxxxxxxxxxx)
                  );
               if (snowmanxxxxxxxxxxxxxxx != null) {
                  double snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.c.f(new aui(snowmanxx, snowmanxxx, snowmanxxxx));
                  if (snowmanxxxxxxxxxxxxxxxx < snowmanxxxxx) {
                     snowmanxxxxx = snowmanxxxxxxxxxxxxxxxx;
                  }
               }
            }

            if (this.h.t.aB == 2) {
               bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            }

            bfl.b(snowman.z - snowmanxxxxxxx, 1.0F, 0.0F, 0.0F);
            bfl.b(snowman.y - snowmanxxxxxx, 0.0F, 1.0F, 0.0F);
            bfl.b(0.0F, 0.0F, (float)(-snowmanxxxxx));
            bfl.b(snowmanxxxxxx - snowman.y, 0.0F, 1.0F, 0.0F);
            bfl.b(snowmanxxxxxxx - snowman.z, 1.0F, 0.0F, 0.0F);
         }
      } else {
         bfl.b(0.0F, 0.0F, -0.1F);
      }

      if (!this.h.t.aH) {
         bfl.b(snowman.B + (snowman.z - snowman.B) * snowman, 1.0F, 0.0F, 0.0F);
         if (snowman instanceof tm) {
            tm snowmanxxxxx = (tm)snowman;
            bfl.b(snowmanxxxxx.aL + (snowmanxxxxx.aK - snowmanxxxxx.aL) * snowman + 180.0F, 0.0F, 1.0F, 0.0F);
         } else {
            bfl.b(snowman.A + (snowman.y - snowman.A) * snowman + 180.0F, 0.0F, 1.0F, 0.0F);
         }
      }

      bfl.b(0.0F, -snowmanx, 0.0F);
      snowmanxx = snowman.p + (snowman.s - snowman.p) * snowman;
      snowmanxxx = snowman.q + (snowman.t - snowman.q) * snowman + snowmanx;
      snowmanxxxx = snowman.r + (snowman.u - snowman.r) * snowman;
      this.B = this.h.g.a(snowmanxx, snowmanxxx, snowmanxxxx, snowman);
   }

   private void a(float var1, int var2) {
      this.k = this.h.t.c * 16;
      bfl.n(5889);
      bfl.D();
      float snowman = 0.07F;
      if (this.h.t.e) {
         bfl.b(-(snowman * 2 - 1) * snowman, 0.0F, 0.0F);
      }

      if (this.X != 1.0) {
         bfl.b((float)this.Y, (float)(-this.Z), 0.0F);
         bfl.a(this.X, this.X, 1.0);
      }

      Project.gluPerspective(this.a(snowman, true), (float)this.h.d / this.h.e, 0.05F, this.k * ns.a);
      bfl.n(5888);
      bfl.D();
      if (this.h.t.e) {
         bfl.b((snowman * 2 - 1) * 0.1F, 0.0F, 0.0F);
      }

      this.d(snowman);
      if (this.h.t.d) {
         this.e(snowman);
      }

      float snowmanx = this.h.h.bI + (this.h.h.bH - this.h.h.bI) * snowman;
      if (snowmanx > 0.0F) {
         int snowmanxx = 20;
         if (this.h.h.a(pe.k)) {
            snowmanxx = 7;
         }

         float snowmanxxx = 5.0F / (snowmanx * snowmanx + 5.0F) - snowmanx * 0.04F;
         snowmanxxx *= snowmanxxx;
         bfl.b((this.m + snowman) * snowmanxx, 0.0F, 1.0F, 1.0F);
         bfl.a(1.0F / snowmanxxx, 1.0F, 1.0F);
         bfl.b(-(this.m + snowman) * snowmanxx, 0.0F, 1.0F, 1.0F);
      }

      this.f(snowman);
      if (this.W) {
         switch (this.V) {
            case 0:
               bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 1:
               bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 2:
               bfl.b(-90.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 3:
               bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
               break;
            case 4:
               bfl.b(-90.0F, 1.0F, 0.0F, 0.0F);
         }
      }
   }

   private void b(float var1, int var2) {
      if (!this.W) {
         bfl.n(5889);
         bfl.D();
         float snowman = 0.07F;
         if (this.h.t.e) {
            bfl.b(-(snowman * 2 - 1) * snowman, 0.0F, 0.0F);
         }

         Project.gluPerspective(this.a(snowman, false), (float)this.h.d / this.h.e, 0.05F, this.k * 2.0F);
         bfl.n(5888);
         bfl.D();
         if (this.h.t.e) {
            bfl.b((snowman * 2 - 1) * 0.1F, 0.0F, 0.0F);
         }

         bfl.E();
         this.d(snowman);
         if (this.h.t.d) {
            this.e(snowman);
         }

         boolean snowmanx = this.h.ac() instanceof pr && ((pr)this.h.ac()).bJ();
         if (this.h.t.aB == 0 && !snowmanx && !this.h.t.aA && !this.h.c.a()) {
            this.i();
            this.c.a(snowman);
            this.h();
         }

         bfl.F();
         if (this.h.t.aB == 0 && !snowmanx) {
            this.c.b(snowman);
            this.d(snowman);
         }

         if (this.h.t.d) {
            this.e(snowman);
         }
      }
   }

   public void h() {
      bfl.g(bqs.r);
      bfl.x();
      bfl.g(bqs.q);
   }

   public void i() {
      bfl.g(bqs.r);
      bfl.n(5890);
      bfl.D();
      float snowman = 0.00390625F;
      bfl.a(snowman, snowman, snowman);
      bfl.b(8.0F, 8.0F, 8.0F);
      bfl.n(5888);
      this.h.P().a(this.I);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 10496);
      GL11.glTexParameteri(3553, 10243, 10496);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.w();
      bfl.g(bqs.q);
   }

   private void m() {
      this.L = (float)(this.L + (Math.random() - Math.random()) * Math.random() * Math.random());
      this.L = (float)(this.L * 0.9);
      this.K = this.K + (this.L - this.K) * 1.0F;
      this.J = true;
   }

   private void g(float var1) {
      if (this.J) {
         this.h.A.a("lightTex");
         adm snowman = this.h.f;
         if (snowman != null) {
            float snowmanx = snowman.b(1.0F);
            float snowmanxx = snowmanx * 0.95F + 0.05F;

            for (int snowmanxxx = 0; snowmanxxx < 256; snowmanxxx++) {
               float snowmanxxxx = snowman.t.p()[snowmanxxx / 16] * snowmanxx;
               float snowmanxxxxx = snowman.t.p()[snowmanxxx % 16] * (this.K * 0.1F + 1.5F);
               if (snowman.ac() > 0) {
                  snowmanxxxx = snowman.t.p()[snowmanxxx / 16];
               }

               float snowmanxxxxxx = snowmanxxxx * (snowmanx * 0.65F + 0.35F);
               float snowmanxxxxxxx = snowmanxxxx * (snowmanx * 0.65F + 0.35F);
               float snowmanxxxxxxxx = snowmanxxxxx * ((snowmanxxxxx * 0.6F + 0.4F) * 0.6F + 0.4F);
               float snowmanxxxxxxxxx = snowmanxxxxx * (snowmanxxxxx * snowmanxxxxx * 0.6F + 0.4F);
               float snowmanxxxxxxxxxx = snowmanxxxxxx + snowmanxxxxx;
               float snowmanxxxxxxxxxxx = snowmanxxxxxxx + snowmanxxxxxxxx;
               float snowmanxxxxxxxxxxxx = snowmanxxxx + snowmanxxxxxxxxx;
               snowmanxxxxxxxxxx = snowmanxxxxxxxxxx * 0.96F + 0.03F;
               snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx * 0.96F + 0.03F;
               snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * 0.96F + 0.03F;
               if (this.z > 0.0F) {
                  float snowmanxxxxxxxxxxxxx = this.A + (this.z - this.A) * snowman;
                  snowmanxxxxxxxxxx = snowmanxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxx) + snowmanxxxxxxxxxx * 0.7F * snowmanxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxx) + snowmanxxxxxxxxxxx * 0.6F * snowmanxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxx) + snowmanxxxxxxxxxxxx * 0.6F * snowmanxxxxxxxxxxxxx;
               }

               if (snowman.t.q() == 1) {
                  snowmanxxxxxxxxxx = 0.22F + snowmanxxxxx * 0.75F;
                  snowmanxxxxxxxxxxx = 0.28F + snowmanxxxxxxxx * 0.75F;
                  snowmanxxxxxxxxxxxx = 0.25F + snowmanxxxxxxxxx * 0.75F;
               }

               if (this.h.h.a(pe.r)) {
                  float snowmanxxxxxxxxxxxxx = this.a(this.h.h, snowman);
                  float snowmanxxxxxxxxxxxxxx = 1.0F / snowmanxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxxxxx > 1.0F / snowmanxxxxxxxxxxx) {
                     snowmanxxxxxxxxxxxxxx = 1.0F / snowmanxxxxxxxxxxx;
                  }

                  if (snowmanxxxxxxxxxxxxxx > 1.0F / snowmanxxxxxxxxxxxx) {
                     snowmanxxxxxxxxxxxxxx = 1.0F / snowmanxxxxxxxxxxxx;
                  }

                  snowmanxxxxxxxxxx = snowmanxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxx) + snowmanxxxxxxxxxx * snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxx) + snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxx) + snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx;
               }

               if (snowmanxxxxxxxxxx > 1.0F) {
                  snowmanxxxxxxxxxx = 1.0F;
               }

               if (snowmanxxxxxxxxxxx > 1.0F) {
                  snowmanxxxxxxxxxxx = 1.0F;
               }

               if (snowmanxxxxxxxxxxxx > 1.0F) {
                  snowmanxxxxxxxxxxxx = 1.0F;
               }

               float snowmanxxxxxxxxxxxxxxx = this.h.t.aJ;
               float snowmanxxxxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxx;
               float snowmanxxxxxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxx;
               float snowmanxxxxxxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxx = snowmanxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxxx) + snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxxx) + snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxxx) + snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxx = snowmanxxxxxxxxxx * 0.96F + 0.03F;
               snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx * 0.96F + 0.03F;
               snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * 0.96F + 0.03F;
               if (snowmanxxxxxxxxxx > 1.0F) {
                  snowmanxxxxxxxxxx = 1.0F;
               }

               if (snowmanxxxxxxxxxxx > 1.0F) {
                  snowmanxxxxxxxxxxx = 1.0F;
               }

               if (snowmanxxxxxxxxxxxx > 1.0F) {
                  snowmanxxxxxxxxxxxx = 1.0F;
               }

               if (snowmanxxxxxxxxxx < 0.0F) {
                  snowmanxxxxxxxxxx = 0.0F;
               }

               if (snowmanxxxxxxxxxxx < 0.0F) {
                  snowmanxxxxxxxxxxx = 0.0F;
               }

               if (snowmanxxxxxxxxxxxx < 0.0F) {
                  snowmanxxxxxxxxxxxx = 0.0F;
               }

               int snowmanxxxxxxxxxxxxxxxxxxx = 255;
               int snowmanxxxxxxxxxxxxxxxxxxxx = (int)(snowmanxxxxxxxxxx * 255.0F);
               int snowmanxxxxxxxxxxxxxxxxxxxxx = (int)(snowmanxxxxxxxxxxx * 255.0F);
               int snowmanxxxxxxxxxxxxxxxxxxxxxx = (int)(snowmanxxxxxxxxxxxx * 255.0F);
               this.H[snowmanxxx] = snowmanxxxxxxxxxxxxxxxxxxx << 24 | snowmanxxxxxxxxxxxxxxxxxxxx << 16 | snowmanxxxxxxxxxxxxxxxxxxxxx << 8 | snowmanxxxxxxxxxxxxxxxxxxxxxx;
            }

            this.G.d();
            this.J = false;
            this.h.A.b();
         }
      }
   }

   private float a(pr var1, float var2) {
      int snowman = snowman.b(pe.r).b();
      return snowman > 200 ? 1.0F : 0.7F + ns.a((snowman - snowman) * (float) Math.PI * 0.2F) * 0.3F;
   }

   public void a(float var1, long var2) {
      boolean snowman = Display.isActive();
      if (!snowman && this.h.t.z && (!this.h.t.A || !Mouse.isButtonDown(1))) {
         if (ave.J() - this.E > 500L) {
            this.h.p();
         }
      } else {
         this.E = ave.J();
      }

      this.h.A.a("mouse");
      if (snowman && ave.a && this.h.w && !Mouse.isInsideWindow()) {
         Mouse.setGrabbed(false);
         Mouse.setCursorPosition(Display.getWidth() / 2, Display.getHeight() / 2);
         Mouse.setGrabbed(true);
      }

      if (this.h.w && snowman) {
         this.h.u.c();
         float snowmanx = this.h.t.a * 0.6F + 0.2F;
         float snowmanxx = snowmanx * snowmanx * snowmanx * 8.0F;
         float snowmanxxx = this.h.u.a * snowmanxx;
         float snowmanxxxx = this.h.u.b * snowmanxx;
         int snowmanxxxxx = 1;
         if (this.h.t.b) {
            snowmanxxxxx = -1;
         }

         if (this.h.t.aG) {
            this.s += snowmanxxx;
            this.t += snowmanxxxx;
            float snowmanxxxxxx = snowman - this.w;
            this.w = snowman;
            snowmanxxx = this.u * snowmanxxxxxx;
            snowmanxxxx = this.v * snowmanxxxxxx;
            this.h.h.c(snowmanxxx, snowmanxxxx * snowmanxxxxx);
         } else {
            this.s = 0.0F;
            this.t = 0.0F;
            this.h.h.c(snowmanxxx, snowmanxxxx * snowmanxxxxx);
         }
      }

      this.h.A.b();
      if (!this.h.r) {
         a = this.h.t.e;
         final avr snowmanxxxxxx = new avr(this.h);
         int snowmanxxxxxxx = snowmanxxxxxx.a();
         int snowmanxxxxxxxx = snowmanxxxxxx.b();
         final int snowmanxxxxxxxxx = Mouse.getX() * snowmanxxxxxxx / this.h.d;
         final int snowmanxxxxxxxxxx = snowmanxxxxxxxx - Mouse.getY() * snowmanxxxxxxxx / this.h.e - 1;
         int snowmanxxxxxxxxxxx = this.h.t.g;
         if (this.h.f != null) {
            this.h.A.a("level");
            int snowmanxxxxxxxxxxxx = Math.min(ave.ai(), snowmanxxxxxxxxxxx);
            snowmanxxxxxxxxxxxx = Math.max(snowmanxxxxxxxxxxxx, 60);
            long snowmanxxxxxxxxxxxxx = System.nanoTime() - snowman;
            long snowmanxxxxxxxxxxxxxx = Math.max(1000000000 / snowmanxxxxxxxxxxxx / 4 - snowmanxxxxxxxxxxxxx, 0L);
            this.b(snowman, System.nanoTime() + snowmanxxxxxxxxxxxxxx);
            if (bqs.O) {
               this.h.g.c();
               if (this.aa != null && this.ad) {
                  bfl.n(5890);
                  bfl.E();
                  bfl.D();
                  this.aa.a(snowman);
                  bfl.F();
               }

               this.h.b().a(true);
            }

            this.F = System.nanoTime();
            this.h.A.c("gui");
            if (!this.h.t.aA || this.h.m != null) {
               bfl.a(516, 0.1F);
               this.h.q.a(snowman);
            }

            this.h.A.b();
         } else {
            bfl.b(0, 0, this.h.d, this.h.e);
            bfl.n(5889);
            bfl.D();
            bfl.n(5888);
            bfl.D();
            this.j();
            this.F = System.nanoTime();
         }

         if (this.h.m != null) {
            bfl.m(256);

            try {
               this.h.m.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowman);
            } catch (Throwable var16) {
               b snowmanxxxxxxxxxxxxxxx = b.a(var16, "Rendering screen");
               c snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.a("Screen render details");
               snowmanxxxxxxxxxxxxxxxx.a("Screen name", new Callable<String>() {
                  public String a() throws Exception {
                     return bfk.this.h.m.getClass().getCanonicalName();
                  }
               });
               snowmanxxxxxxxxxxxxxxxx.a("Mouse location", new Callable<String>() {
                  public String a() throws Exception {
                     return String.format("Scaled: (%d, %d). Absolute: (%d, %d)", snowman, snowman, Mouse.getX(), Mouse.getY());
                  }
               });
               snowmanxxxxxxxxxxxxxxxx.a("Screen size", new Callable<String>() {
                  public String a() throws Exception {
                     return String.format("Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d", snowman.a(), snowman.b(), bfk.this.h.d, bfk.this.h.e, snowman.e());
                  }
               });
               throw new e(snowmanxxxxxxxxxxxxxxx);
            }
         }
      }
   }

   public void b(float var1) {
      this.j();
      this.h.q.c(new avr(this.h));
   }

   private boolean n() {
      if (!this.D) {
         return false;
      } else {
         pk snowman = this.h.ac();
         boolean snowmanx = snowman instanceof wn && !this.h.t.aA;
         if (snowmanx && !((wn)snowman).bA.e) {
            zx snowmanxx = ((wn)snowman).bZ();
            if (this.h.s != null && this.h.s.a == auh.a.b) {
               cj snowmanxxx = this.h.s.a();
               afh snowmanxxxx = this.h.f.p(snowmanxxx).c();
               if (this.h.c.l() == adp.a.e) {
                  snowmanx = snowmanxxxx.z() && this.h.f.s(snowmanxxx) instanceof og;
               } else {
                  snowmanx = snowmanxx != null && (snowmanxx.c(snowmanxxxx) || snowmanxx.d(snowmanxxxx));
               }
            }
         }

         return snowmanx;
      }
   }

   private void h(float var1) {
      if (this.h.t.aC && !this.h.t.aA && !this.h.h.cq() && !this.h.t.w) {
         pk snowman = this.h.ac();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         GL11.glLineWidth(1.0F);
         bfl.x();
         bfl.a(false);
         bfl.E();
         bfl.n(5888);
         bfl.D();
         this.f(snowman);
         bfl.b(0.0F, snowman.aS(), 0.0F);
         bfr.a(new aug(0.0, 0.0, 0.0, 0.005, 1.0E-4, 1.0E-4), 255, 0, 0, 255);
         bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 1.0E-4, 0.005), 0, 0, 255, 255);
         bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 0.0033, 1.0E-4), 0, 255, 0, 255);
         bfl.F();
         bfl.a(true);
         bfl.w();
         bfl.k();
      }
   }

   public void b(float var1, long var2) {
      this.g(snowman);
      if (this.h.ac() == null) {
         this.h.a(this.h.h);
      }

      this.a(snowman);
      bfl.j();
      bfl.d();
      bfl.a(516, 0.5F);
      this.h.A.a("center");
      if (this.h.t.e) {
         b = 0;
         bfl.a(false, true, true, false);
         this.a(0, snowman, snowman);
         b = 1;
         bfl.a(true, false, false, false);
         this.a(1, snowman, snowman);
         bfl.a(true, true, true, false);
      } else {
         this.a(2, snowman, snowman);
      }

      this.h.A.b();
   }

   private void a(int var1, float var2, long var3) {
      bfr snowman = this.h.g;
      bec snowmanx = this.h.j;
      boolean snowmanxx = this.n();
      bfl.o();
      this.h.A.c("clear");
      bfl.b(0, 0, this.h.d, this.h.e);
      this.i(snowman);
      bfl.m(16640);
      this.h.A.c("camera");
      this.a(snowman, snowman);
      auz.a(this.h.h, this.h.t.aB == 2);
      this.h.A.c("frustum");
      bib.a();
      this.h.A.c("culling");
      bia snowmanxxx = new bic();
      pk snowmanxxxx = this.h.ac();
      double snowmanxxxxx = snowmanxxxx.P + (snowmanxxxx.s - snowmanxxxx.P) * snowman;
      double snowmanxxxxxx = snowmanxxxx.Q + (snowmanxxxx.t - snowmanxxxx.Q) * snowman;
      double snowmanxxxxxxx = snowmanxxxx.R + (snowmanxxxx.u - snowmanxxxx.R) * snowman;
      snowmanxxx.a(snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
      if (this.h.t.c >= 4) {
         this.a(-1, snowman);
         this.h.A.c("sky");
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(snowman, true), (float)this.h.d / this.h.e, 0.05F, this.k * 2.0F);
         bfl.n(5888);
         snowman.a(snowman, snowman);
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(snowman, true), (float)this.h.d / this.h.e, 0.05F, this.k * ns.a);
         bfl.n(5888);
      }

      this.a(0, snowman);
      bfl.j(7425);
      if (snowmanxxxx.t + snowmanxxxx.aS() < 128.0) {
         this.a(snowman, snowman, snowman);
      }

      this.h.A.c("prepareterrain");
      this.a(0, snowman);
      this.h.P().a(bmh.g);
      avc.a();
      this.h.A.c("terrain_setup");
      snowman.a(snowmanxxxx, snowman, snowmanxxx, this.ae++, this.h.h.v());
      if (snowman == 0 || snowman == 2) {
         this.h.A.c("updatechunks");
         this.h.g.a(snowman);
      }

      this.h.A.c("terrain");
      bfl.n(5888);
      bfl.E();
      bfl.c();
      snowman.a(adf.a, snowman, snowman, snowmanxxxx);
      bfl.d();
      snowman.a(adf.b, snowman, snowman, snowmanxxxx);
      this.h.P().b(bmh.g).b(false, false);
      snowman.a(adf.c, snowman, snowman, snowmanxxxx);
      this.h.P().b(bmh.g).a();
      bfl.j(7424);
      bfl.a(516, 0.1F);
      if (!this.W) {
         bfl.n(5888);
         bfl.F();
         bfl.E();
         avc.b();
         this.h.A.c("entities");
         snowman.a(snowmanxxxx, snowmanxxx, snowman);
         avc.a();
         this.h();
         bfl.n(5888);
         bfl.F();
         bfl.E();
         if (this.h.s != null && snowmanxxxx.a(arm.h) && snowmanxx) {
            wn snowmanxxxxxxxx = (wn)snowmanxxxx;
            bfl.c();
            this.h.A.c("outline");
            snowman.a(snowmanxxxxxxxx, this.h.s, 0, snowman);
            bfl.d();
         }
      }

      bfl.n(5888);
      bfl.F();
      if (snowmanxx && this.h.s != null && !snowmanxxxx.a(arm.h)) {
         wn snowmanxxxxxxxx = (wn)snowmanxxxx;
         bfl.c();
         this.h.A.c("outline");
         snowman.a(snowmanxxxxxxxx, this.h.s, 0, snowman);
         bfl.d();
      }

      this.h.A.c("destroyProgress");
      bfl.l();
      bfl.a(770, 1, 1, 0);
      this.h.P().b(bmh.g).b(false, false);
      snowman.a(bfx.a(), bfx.a().c(), snowmanxxxx, snowman);
      this.h.P().b(bmh.g).a();
      bfl.k();
      if (!this.W) {
         this.i();
         this.h.A.c("litParticles");
         snowmanx.b(snowmanxxxx, snowman);
         avc.a();
         this.a(0, snowman);
         this.h.A.c("particles");
         snowmanx.a(snowmanxxxx, snowman);
         this.h();
      }

      bfl.a(false);
      bfl.o();
      this.h.A.c("weather");
      this.c(snowman);
      bfl.a(true);
      snowman.a(snowmanxxxx, snowman);
      bfl.k();
      bfl.o();
      bfl.a(770, 771, 1, 0);
      bfl.a(516, 0.1F);
      this.a(0, snowman);
      bfl.l();
      bfl.a(false);
      this.h.P().a(bmh.g);
      bfl.j(7425);
      this.h.A.c("translucent");
      snowman.a(adf.d, snowman, snowman, snowmanxxxx);
      bfl.j(7424);
      bfl.a(true);
      bfl.o();
      bfl.k();
      bfl.n();
      if (snowmanxxxx.t + snowmanxxxx.aS() >= 128.0) {
         this.h.A.c("aboveClouds");
         this.a(snowman, snowman, snowman);
      }

      this.h.A.c("hand");
      if (this.C) {
         bfl.m(256);
         this.b(snowman, snowman);
         this.h(snowman);
      }
   }

   private void a(bfr var1, float var2, int var3) {
      if (this.h.t.e() != 0) {
         this.h.A.c("clouds");
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(snowman, true), (float)this.h.d / this.h.e, 0.05F, this.k * 4.0F);
         bfl.n(5888);
         bfl.E();
         this.a(0, snowman);
         snowman.b(snowman, snowman);
         bfl.n();
         bfl.F();
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(snowman, true), (float)this.h.d / this.h.e, 0.05F, this.k * ns.a);
         bfl.n(5888);
      }
   }

   private void o() {
      float snowman = this.h.f.j(1.0F);
      if (!this.h.t.i) {
         snowman /= 2.0F;
      }

      if (snowman != 0.0F) {
         this.j.setSeed(this.m * 312987231L);
         pk snowmanx = this.h.ac();
         adm snowmanxx = this.h.f;
         cj snowmanxxx = new cj(snowmanx);
         int snowmanxxxx = 10;
         double snowmanxxxxx = 0.0;
         double snowmanxxxxxx = 0.0;
         double snowmanxxxxxxx = 0.0;
         int snowmanxxxxxxxx = 0;
         int snowmanxxxxxxxxx = (int)(100.0F * snowman * snowman);
         if (this.h.t.aM == 1) {
            snowmanxxxxxxxxx >>= 1;
         } else if (this.h.t.aM == 2) {
            snowmanxxxxxxxxx = 0;
         }

         for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx < snowmanxxxxxxxxx; snowmanxxxxxxxxxx++) {
            cj snowmanxxxxxxxxxxx = snowmanxx.q(snowmanxxx.a(this.j.nextInt(snowmanxxxx) - this.j.nextInt(snowmanxxxx), 0, this.j.nextInt(snowmanxxxx) - this.j.nextInt(snowmanxxxx)));
            ady snowmanxxxxxxxxxxxx = snowmanxx.b(snowmanxxxxxxxxxxx);
            cj snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b();
            afh snowmanxxxxxxxxxxxxxx = snowmanxx.p(snowmanxxxxxxxxxxxxx).c();
            if (snowmanxxxxxxxxxxx.o() <= snowmanxxx.o() + snowmanxxxx && snowmanxxxxxxxxxxx.o() >= snowmanxxx.o() - snowmanxxxx && snowmanxxxxxxxxxxxx.e() && snowmanxxxxxxxxxxxx.a(snowmanxxxxxxxxxxx) >= 0.15F) {
               double snowmanxxxxxxxxxxxxxxx = this.j.nextDouble();
               double snowmanxxxxxxxxxxxxxxxx = this.j.nextDouble();
               if (snowmanxxxxxxxxxxxxxx.t() == arm.i) {
                  this.h
                     .f
                     .a(
                        cy.l,
                        snowmanxxxxxxxxxxx.n() + snowmanxxxxxxxxxxxxxxx,
                        snowmanxxxxxxxxxxx.o() + 0.1F - snowmanxxxxxxxxxxxxxx.D(),
                        snowmanxxxxxxxxxxx.p() + snowmanxxxxxxxxxxxxxxxx,
                        0.0,
                        0.0,
                        0.0,
                        new int[0]
                     );
               } else if (snowmanxxxxxxxxxxxxxx.t() != arm.a) {
                  snowmanxxxxxxxxxxxxxx.a((adq)snowmanxx, snowmanxxxxxxxxxxxxx);
                  if (this.j.nextInt(++snowmanxxxxxxxx) == 0) {
                     snowmanxxxxx = snowmanxxxxxxxxxxxxx.n() + snowmanxxxxxxxxxxxxxxx;
                     snowmanxxxxxx = snowmanxxxxxxxxxxxxx.o() + 0.1F + snowmanxxxxxxxxxxxxxx.E() - 1.0;
                     snowmanxxxxxxx = snowmanxxxxxxxxxxxxx.p() + snowmanxxxxxxxxxxxxxxxx;
                  }

                  this.h
                     .f
                     .a(
                        cy.N,
                        snowmanxxxxxxxxxxxxx.n() + snowmanxxxxxxxxxxxxxxx,
                        snowmanxxxxxxxxxxxxx.o() + 0.1F + snowmanxxxxxxxxxxxxxx.E(),
                        snowmanxxxxxxxxxxxxx.p() + snowmanxxxxxxxxxxxxxxxx,
                        0.0,
                        0.0,
                        0.0,
                        new int[0]
                     );
               }
            }
         }

         if (snowmanxxxxxxxx > 0 && this.j.nextInt(3) < this.M++) {
            this.M = 0;
            if (snowmanxxxxxx > snowmanxxx.o() + 1 && snowmanxx.q(snowmanxxx).o() > ns.d((float)snowmanxxx.o())) {
               this.h.f.a(snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx, "ambient.weather.rain", 0.1F, 0.5F, false);
            } else {
               this.h.f.a(snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx, "ambient.weather.rain", 0.2F, 1.0F, false);
            }
         }
      }
   }

   protected void c(float var1) {
      float snowman = this.h.f.j(snowman);
      if (!(snowman <= 0.0F)) {
         this.i();
         pk snowmanx = this.h.ac();
         adm snowmanxx = this.h.f;
         int snowmanxxx = ns.c(snowmanx.s);
         int snowmanxxxx = ns.c(snowmanx.t);
         int snowmanxxxxx = ns.c(snowmanx.u);
         bfx snowmanxxxxxx = bfx.a();
         bfd snowmanxxxxxxx = snowmanxxxxxx.c();
         bfl.p();
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.a(516, 0.1F);
         double snowmanxxxxxxxx = snowmanx.P + (snowmanx.s - snowmanx.P) * snowman;
         double snowmanxxxxxxxxx = snowmanx.Q + (snowmanx.t - snowmanx.Q) * snowman;
         double snowmanxxxxxxxxxx = snowmanx.R + (snowmanx.u - snowmanx.R) * snowman;
         int snowmanxxxxxxxxxxx = ns.c(snowmanxxxxxxxxx);
         int snowmanxxxxxxxxxxxx = 5;
         if (this.h.t.i) {
            snowmanxxxxxxxxxxxx = 10;
         }

         int snowmanxxxxxxxxxxxxx = -1;
         float snowmanxxxxxxxxxxxxxx = this.m + snowman;
         snowmanxxxxxxx.c(-snowmanxxxxxxxx, -snowmanxxxxxxxxx, -snowmanxxxxxxxxxx);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         cj.a snowmanxxxxxxxxxxxxxxx = new cj.a();

         for (int snowmanxxxxxxxxxxxxxxxx = snowmanxxxxx - snowmanxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxx <= snowmanxxxxx + snowmanxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxxxxxxxxx = snowmanxxx - snowmanxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxx <= snowmanxxx + snowmanxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxx++) {
               int snowmanxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxx - snowmanxxxxx + 16) * 32 + snowmanxxxxxxxxxxxxxxxxx - snowmanxxx + 16;
               double snowmanxxxxxxxxxxxxxxxxxxx = this.N[snowmanxxxxxxxxxxxxxxxxxx] * 0.5;
               double snowmanxxxxxxxxxxxxxxxxxxxx = this.O[snowmanxxxxxxxxxxxxxxxxxx] * 0.5;
               snowmanxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxx, 0, snowmanxxxxxxxxxxxxxxxx);
               ady snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxx.b(snowmanxxxxxxxxxxxxxxx);
               if (snowmanxxxxxxxxxxxxxxxxxxxxx.e() || snowmanxxxxxxxxxxxxxxxxxxxxx.d()) {
                  int snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxx.q(snowmanxxxxxxxxxxxxxxx).o();
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxx - snowmanxxxxxxxxxxxx;
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxx + snowmanxxxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxx) {
                     snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxx) {
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxx;
                  }

                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxx) {
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx;
                  }

                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxxxxxxxxx) {
                     this.j
                        .setSeed(
                           snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx * 3121 + snowmanxxxxxxxxxxxxxxxxx * 45238971
                              ^ snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx * 418711 + snowmanxxxxxxxxxxxxxxxx * 13761
                        );
                     snowmanxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx);
                     float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxx);
                     if (snowmanxx.v().a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx) >= 0.15F) {
                        if (snowmanxxxxxxxxxxxxx != 0) {
                           if (snowmanxxxxxxxxxxxxx >= 0) {
                              snowmanxxxxxx.b();
                           }

                           snowmanxxxxxxxxxxxxx = 0;
                           this.h.P().a(f);
                           snowmanxxxxxxx.a(7, bms.d);
                        }

                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = (
                              (double)(
                                    this.m
                                          + snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx * 3121
                                          + snowmanxxxxxxxxxxxxxxxxx * 45238971
                                          + snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx * 418711
                                          + snowmanxxxxxxxxxxxxxxxx * 13761
                                       & 31
                                 )
                                 + snowman
                           )
                           / 32.0
                           * (3.0 + this.j.nextDouble());
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx + 0.5F - snowmanx.s;
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx + 0.5F - snowmanx.u;
                        float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.a(
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           / snowmanxxxxxxxxxxxx;
                        float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ((1.0F - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5F + 0.5F) * snowman;
                        snowmanxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx);
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxx.b(snowmanxxxxxxxxxxxxxxx, 0);
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx >> 16 & 65535;
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx & 65535;
                        snowmanxxxxxxx.b(
                              snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)snowmanxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(1.0F, 1.0F, 1.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        snowmanxxxxxxx.b(
                              snowmanxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)snowmanxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(1.0F, 1.0F, 1.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        snowmanxxxxxxx.b(
                              snowmanxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)snowmanxxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(1.0F, 1.0F, 1.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        snowmanxxxxxxx.b(
                              snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)snowmanxxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(1.0F, 1.0F, 1.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                     } else {
                        if (snowmanxxxxxxxxxxxxx != 1) {
                           if (snowmanxxxxxxxxxxxxx >= 0) {
                              snowmanxxxxxx.b();
                           }

                           snowmanxxxxxxxxxxxxx = 1;
                           this.h.P().a(g);
                           snowmanxxxxxxx.a(7, bms.d);
                        }

                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = ((this.m & 511) + snowman) / 512.0F;
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.j.nextDouble() + snowmanxxxxxxxxxxxxxx * 0.01 * (float)this.j.nextGaussian();
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.j.nextDouble() + snowmanxxxxxxxxxxxxxx * (float)this.j.nextGaussian() * 0.001;
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx + 0.5F - snowmanx.s;
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx + 0.5F - snowmanx.u;
                        float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.a(
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           / snowmanxxxxxxxxxxxx;
                        float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (
                              (1.0F - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.3F + 0.5F
                           )
                           * snowman;
                        snowmanxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx);
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxx.b(snowmanxxxxxxxxxxxxxxx, 0) * 3 + 15728880) / 4;
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx >> 16 & 65535;
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx & 65535;
                        snowmanxxxxxxx.b(
                              snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)snowmanxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(
                              0.0 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           .a(1.0F, 1.0F, 1.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        snowmanxxxxxxx.b(
                              snowmanxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)snowmanxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(
                              1.0 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           .a(1.0F, 1.0F, 1.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        snowmanxxxxxxx.b(
                              snowmanxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)snowmanxxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(
                              1.0 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           .a(1.0F, 1.0F, 1.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        snowmanxxxxxxx.b(
                              snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)snowmanxxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(
                              0.0 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           .a(1.0F, 1.0F, 1.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                     }
                  }
               }
            }
         }

         if (snowmanxxxxxxxxxxxxx >= 0) {
            snowmanxxxxxx.b();
         }

         snowmanxxxxxxx.c(0.0, 0.0, 0.0);
         bfl.o();
         bfl.k();
         bfl.a(516, 0.1F);
         this.h();
      }
   }

   public void j() {
      avr snowman = new avr(this.h);
      bfl.m(256);
      bfl.n(5889);
      bfl.D();
      bfl.a(0.0, snowman.c(), snowman.d(), 0.0, 1000.0, 3000.0);
      bfl.n(5888);
      bfl.D();
      bfl.b(0.0F, 0.0F, -2000.0F);
   }

   private void i(float var1) {
      adm snowman = this.h.f;
      pk snowmanx = this.h.ac();
      float snowmanxx = 0.25F + 0.75F * this.h.t.c / 32.0F;
      snowmanxx = 1.0F - (float)Math.pow(snowmanxx, 0.25);
      aui snowmanxxx = snowman.a(this.h.ac(), snowman);
      float snowmanxxxx = (float)snowmanxxx.a;
      float snowmanxxxxx = (float)snowmanxxx.b;
      float snowmanxxxxxx = (float)snowmanxxx.c;
      aui snowmanxxxxxxx = snowman.f(snowman);
      this.Q = (float)snowmanxxxxxxx.a;
      this.R = (float)snowmanxxxxxxx.b;
      this.S = (float)snowmanxxxxxxx.c;
      if (this.h.t.c >= 4) {
         double snowmanxxxxxxxx = -1.0;
         aui snowmanxxxxxxxxx = ns.a(snowman.d(snowman)) > 0.0F ? new aui(snowmanxxxxxxxx, 0.0, 0.0) : new aui(1.0, 0.0, 0.0);
         float snowmanxxxxxxxxxx = (float)snowmanx.d(snowman).b(snowmanxxxxxxxxx);
         if (snowmanxxxxxxxxxx < 0.0F) {
            snowmanxxxxxxxxxx = 0.0F;
         }

         if (snowmanxxxxxxxxxx > 0.0F) {
            float[] snowmanxxxxxxxxxxx = snowman.t.a(snowman.c(snowman), snowman);
            if (snowmanxxxxxxxxxxx != null) {
               snowmanxxxxxxxxxx *= snowmanxxxxxxxxxxx[3];
               this.Q = this.Q * (1.0F - snowmanxxxxxxxxxx) + snowmanxxxxxxxxxxx[0] * snowmanxxxxxxxxxx;
               this.R = this.R * (1.0F - snowmanxxxxxxxxxx) + snowmanxxxxxxxxxxx[1] * snowmanxxxxxxxxxx;
               this.S = this.S * (1.0F - snowmanxxxxxxxxxx) + snowmanxxxxxxxxxxx[2] * snowmanxxxxxxxxxx;
            }
         }
      }

      this.Q = this.Q + (snowmanxxxx - this.Q) * snowmanxx;
      this.R = this.R + (snowmanxxxxx - this.R) * snowmanxx;
      this.S = this.S + (snowmanxxxxxx - this.S) * snowmanxx;
      float snowmanxxxxxxxxxxx = snowman.j(snowman);
      if (snowmanxxxxxxxxxxx > 0.0F) {
         float snowmanxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxx * 0.5F;
         float snowmanxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxx * 0.4F;
         this.Q *= snowmanxxxxxxxxxxxx;
         this.R *= snowmanxxxxxxxxxxxx;
         this.S *= snowmanxxxxxxxxxxxxx;
      }

      float snowmanxxxxxxxxxxxx = snowman.h(snowman);
      if (snowmanxxxxxxxxxxxx > 0.0F) {
         float snowmanxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxxx * 0.5F;
         this.Q *= snowmanxxxxxxxxxxxxx;
         this.R *= snowmanxxxxxxxxxxxxx;
         this.S *= snowmanxxxxxxxxxxxxx;
      }

      afh snowmanxxxxxxxxxxxxx = auz.a(this.h.f, snowmanx, snowman);
      if (this.B) {
         aui snowmanxxxxxxxxxxxxxx = snowman.e(snowman);
         this.Q = (float)snowmanxxxxxxxxxxxxxx.a;
         this.R = (float)snowmanxxxxxxxxxxxxxx.b;
         this.S = (float)snowmanxxxxxxxxxxxxxx.c;
      } else if (snowmanxxxxxxxxxxxxx.t() == arm.h) {
         float snowmanxxxxxxxxxxxxxx = ack.a(snowmanx) * 0.2F;
         if (snowmanx instanceof pr && ((pr)snowmanx).a(pe.o)) {
            snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx * 0.3F + 0.6F;
         }

         this.Q = 0.02F + snowmanxxxxxxxxxxxxxx;
         this.R = 0.02F + snowmanxxxxxxxxxxxxxx;
         this.S = 0.2F + snowmanxxxxxxxxxxxxxx;
      } else if (snowmanxxxxxxxxxxxxx.t() == arm.i) {
         this.Q = 0.6F;
         this.R = 0.1F;
         this.S = 0.0F;
      }

      float snowmanxxxxxxxxxxxxxx = this.T + (this.U - this.T) * snowman;
      this.Q *= snowmanxxxxxxxxxxxxxx;
      this.R *= snowmanxxxxxxxxxxxxxx;
      this.S *= snowmanxxxxxxxxxxxxxx;
      double snowmanxxxxxxxxxxxxxxx = (snowmanx.Q + (snowmanx.t - snowmanx.Q) * snowman) * snowman.t.j();
      if (snowmanx instanceof pr && ((pr)snowmanx).a(pe.q)) {
         int snowmanxxxxxxxxxxxxxxxx = ((pr)snowmanx).b(pe.q).b();
         if (snowmanxxxxxxxxxxxxxxxx < 20) {
            snowmanxxxxxxxxxxxxxxx *= 1.0F - snowmanxxxxxxxxxxxxxxxx / 20.0F;
         } else {
            snowmanxxxxxxxxxxxxxxx = 0.0;
         }
      }

      if (snowmanxxxxxxxxxxxxxxx < 1.0) {
         if (snowmanxxxxxxxxxxxxxxx < 0.0) {
            snowmanxxxxxxxxxxxxxxx = 0.0;
         }

         snowmanxxxxxxxxxxxxxxx *= snowmanxxxxxxxxxxxxxxx;
         this.Q = (float)(this.Q * snowmanxxxxxxxxxxxxxxx);
         this.R = (float)(this.R * snowmanxxxxxxxxxxxxxxx);
         this.S = (float)(this.S * snowmanxxxxxxxxxxxxxxx);
      }

      if (this.z > 0.0F) {
         float snowmanxxxxxxxxxxxxxxxx = this.A + (this.z - this.A) * snowman;
         this.Q = this.Q * (1.0F - snowmanxxxxxxxxxxxxxxxx) + this.Q * 0.7F * snowmanxxxxxxxxxxxxxxxx;
         this.R = this.R * (1.0F - snowmanxxxxxxxxxxxxxxxx) + this.R * 0.6F * snowmanxxxxxxxxxxxxxxxx;
         this.S = this.S * (1.0F - snowmanxxxxxxxxxxxxxxxx) + this.S * 0.6F * snowmanxxxxxxxxxxxxxxxx;
      }

      if (snowmanx instanceof pr && ((pr)snowmanx).a(pe.r)) {
         float snowmanxxxxxxxxxxxxxxxx = this.a((pr)snowmanx, snowman);
         float snowmanxxxxxxxxxxxxxxxxx = 1.0F / this.Q;
         if (snowmanxxxxxxxxxxxxxxxxx > 1.0F / this.R) {
            snowmanxxxxxxxxxxxxxxxxx = 1.0F / this.R;
         }

         if (snowmanxxxxxxxxxxxxxxxxx > 1.0F / this.S) {
            snowmanxxxxxxxxxxxxxxxxx = 1.0F / this.S;
         }

         this.Q = this.Q * (1.0F - snowmanxxxxxxxxxxxxxxxx) + this.Q * snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx;
         this.R = this.R * (1.0F - snowmanxxxxxxxxxxxxxxxx) + this.R * snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx;
         this.S = this.S * (1.0F - snowmanxxxxxxxxxxxxxxxx) + this.S * snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx;
      }

      if (this.h.t.e) {
         float snowmanxxxxxxxxxxxxxxxxxx = (this.Q * 30.0F + this.R * 59.0F + this.S * 11.0F) / 100.0F;
         float snowmanxxxxxxxxxxxxxxxxxxx = (this.Q * 30.0F + this.R * 70.0F) / 100.0F;
         float snowmanxxxxxxxxxxxxxxxxxxxx = (this.Q * 30.0F + this.S * 70.0F) / 100.0F;
         this.Q = snowmanxxxxxxxxxxxxxxxxxx;
         this.R = snowmanxxxxxxxxxxxxxxxxxxx;
         this.S = snowmanxxxxxxxxxxxxxxxxxxxx;
      }

      bfl.a(this.Q, this.R, this.S, 0.0F);
   }

   private void a(int var1, float var2) {
      pk snowman = this.h.ac();
      boolean snowmanx = false;
      if (snowman instanceof wn) {
         snowmanx = ((wn)snowman).bA.d;
      }

      GL11.glFog(2918, this.a(this.Q, this.R, this.S, 1.0F));
      GL11.glNormal3f(0.0F, -1.0F, 0.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      afh snowmanxx = auz.a(this.h.f, snowman, snowman);
      if (snowman instanceof pr && ((pr)snowman).a(pe.q)) {
         float snowmanxxx = 5.0F;
         int snowmanxxxx = ((pr)snowman).b(pe.q).b();
         if (snowmanxxxx < 20) {
            snowmanxxx = 5.0F + (this.k - 5.0F) * (1.0F - snowmanxxxx / 20.0F);
         }

         bfl.d(9729);
         if (snowman == -1) {
            bfl.b(0.0F);
            bfl.c(snowmanxxx * 0.8F);
         } else {
            bfl.b(snowmanxxx * 0.25F);
            bfl.c(snowmanxxx);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance) {
            GL11.glFogi(34138, 34139);
         }
      } else if (this.B) {
         bfl.d(2048);
         bfl.a(0.1F);
      } else if (snowmanxx.t() == arm.h) {
         bfl.d(2048);
         if (snowman instanceof pr && ((pr)snowman).a(pe.o)) {
            bfl.a(0.01F);
         } else {
            bfl.a(0.1F - ack.a(snowman) * 0.03F);
         }
      } else if (snowmanxx.t() == arm.i) {
         bfl.d(2048);
         bfl.a(2.0F);
      } else {
         float snowmanxxxxx = this.k;
         bfl.d(9729);
         if (snowman == -1) {
            bfl.b(0.0F);
            bfl.c(snowmanxxxxx);
         } else {
            bfl.b(snowmanxxxxx * 0.75F);
            bfl.c(snowmanxxxxx);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance) {
            GL11.glFogi(34138, 34139);
         }

         if (this.h.f.t.b((int)snowman.s, (int)snowman.u)) {
            bfl.b(snowmanxxxxx * 0.05F);
            bfl.c(Math.min(snowmanxxxxx, 192.0F) * 0.5F);
         }
      }

      bfl.g();
      bfl.m();
      bfl.a(1028, 4608);
   }

   private FloatBuffer a(float var1, float var2, float var3, float var4) {
      ((Buffer)this.P).clear();
      this.P.put(snowman).put(snowman).put(snowman).put(snowman);
      ((Buffer)this.P).flip();
      return this.P;
   }

   public avq k() {
      return this.l;
   }
}
