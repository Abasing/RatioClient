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
      this.h = ☃;
      this.i = ☃;
      this.c = ☃.ah();
      this.l = new avq(☃.P());
      this.G = new blz(16, 16);
      this.I = ☃.P().a("lightMap", this.G);
      this.H = this.G.e();
      this.aa = null;

      for (int ☃ = 0; ☃ < 32; ☃++) {
         for (int ☃x = 0; ☃x < 32; ☃x++) {
            float ☃xx = ☃x - 16;
            float ☃xxx = ☃ - 16;
            float ☃xxxx = ns.c(☃xx * ☃xx + ☃xxx * ☃xxx);
            this.N[☃ << 5 | ☃x] = -☃xxx / ☃xxxx;
            this.O[☃ << 5 | ☃x] = ☃xx / ☃xxxx;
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
         if (☃ instanceof vn) {
            this.a(new jy("shaders/post/creeper.json"));
         } else if (☃ instanceof wc) {
            this.a(new jy("shaders/post/spider.json"));
         } else if (☃ instanceof vo) {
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
         this.aa = new blr(this.h.P(), this.i, this.h.b(), ☃);
         this.aa.a(this.h.d, this.h.e);
         this.ad = true;
      } catch (IOException var3) {
         e.warn("Failed to load shader: " + ☃, var3);
         this.ac = d;
         this.ad = false;
      } catch (JsonSyntaxException var4) {
         e.warn("Failed to load shader: " + ☃, var4);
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
         float ☃ = this.h.t.a * 0.6F + 0.2F;
         float ☃x = ☃ * ☃ * ☃ * 8.0F;
         this.u = this.o.a(this.s, 0.05F * ☃x);
         this.v = this.p.a(this.t, 0.05F * ☃x);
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

      float ☃ = this.h.f.o(new cj(this.h.ac()));
      float ☃x = this.h.t.c / 32.0F;
      float ☃xx = ☃ * (1.0F - ☃x) + ☃x;
      this.U = this.U + (☃xx - this.U) * 0.1F;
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
            this.aa.a(☃, ☃);
         }

         this.h.g.a(☃, ☃);
      }
   }

   public void a(float var1) {
      pk ☃ = this.h.ac();
      if (☃ != null) {
         if (this.h.f != null) {
            this.h.A.a("pick");
            this.h.i = null;
            double ☃x = this.h.c.d();
            this.h.s = ☃.a(☃x, ☃);
            double ☃xx = ☃x;
            aui ☃xxx = ☃.e(☃);
            boolean ☃xxxx = false;
            int ☃xxxxx = 3;
            if (this.h.c.i()) {
               ☃x = 6.0;
               ☃xx = 6.0;
            } else {
               if (☃x > 3.0) {
                  ☃xxxx = true;
               }

               ☃x = ☃x;
            }

            if (this.h.s != null) {
               ☃xx = this.h.s.c.f(☃xxx);
            }

            aui ☃xxxxxx = ☃.d(☃);
            aui ☃xxxxxxx = ☃xxx.b(☃xxxxxx.a * ☃x, ☃xxxxxx.b * ☃x, ☃xxxxxx.c * ☃x);
            this.n = null;
            aui ☃xxxxxxxx = null;
            float ☃xxxxxxxxx = 1.0F;
            List<pk> ☃xxxxxxxxxx = this.h
               .f
               .a(☃, ☃.aR().a(☃xxxxxx.a * ☃x, ☃xxxxxx.b * ☃x, ☃xxxxxx.c * ☃x).b(☃xxxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxx), Predicates.and(po.d, new Predicate<pk>() {
                  public boolean a(pk var1) {
                     return ☃.ad();
                  }
               }));
            double ☃xxxxxxxxxxx = ☃xx;

            for (int ☃xxxxxxxxxxxx = 0; ☃xxxxxxxxxxxx < ☃xxxxxxxxxx.size(); ☃xxxxxxxxxxxx++) {
               pk ☃xxxxxxxxxxxxx = ☃xxxxxxxxxx.get(☃xxxxxxxxxxxx);
               float ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.ao();
               aug ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.aR().b(☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx);
               auh ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.a(☃xxx, ☃xxxxxxx);
               if (☃xxxxxxxxxxxxxxx.a(☃xxx)) {
                  if (☃xxxxxxxxxxx >= 0.0) {
                     this.n = ☃xxxxxxxxxxxxx;
                     ☃xxxxxxxx = ☃xxxxxxxxxxxxxxxx == null ? ☃xxx : ☃xxxxxxxxxxxxxxxx.c;
                     ☃xxxxxxxxxxx = 0.0;
                  }
               } else if (☃xxxxxxxxxxxxxxxx != null) {
                  double ☃xxxxxxxxxxxxxxxxx = ☃xxx.f(☃xxxxxxxxxxxxxxxx.c);
                  if (☃xxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxx || ☃xxxxxxxxxxx == 0.0) {
                     if (☃xxxxxxxxxxxxx == ☃.m) {
                        if (☃xxxxxxxxxxx == 0.0) {
                           this.n = ☃xxxxxxxxxxxxx;
                           ☃xxxxxxxx = ☃xxxxxxxxxxxxxxxx.c;
                        }
                     } else {
                        this.n = ☃xxxxxxxxxxxxx;
                        ☃xxxxxxxx = ☃xxxxxxxxxxxxxxxx.c;
                        ☃xxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx;
                     }
                  }
               }
            }

            if (this.n != null && ☃xxxx && ☃xxx.f(☃xxxxxxxx) > 3.0) {
               this.n = null;
               this.h.s = new auh(auh.a.a, ☃xxxxxxxx, null, new cj(☃xxxxxxxx));
            }

            if (this.n != null && (☃xxxxxxxxxxx < ☃xx || this.h.s == null)) {
               this.h.s = new auh(this.n, ☃xxxxxxxx);
               if (this.n instanceof pr || this.n instanceof uo) {
                  this.h.i = this.n;
               }
            }

            this.h.A.b();
         }
      }
   }

   private void l() {
      float ☃ = 1.0F;
      if (this.h.ac() instanceof bet) {
         bet ☃x = (bet)this.h.ac();
         ☃ = ☃x.o();
      }

      this.y = this.x;
      this.x = this.x + (☃ - this.x) * 0.5F;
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
         pk ☃ = this.h.ac();
         float ☃x = 70.0F;
         if (☃) {
            ☃x = this.h.t.aI;
            ☃x *= this.y + (this.x - this.y) * ☃;
         }

         if (☃ instanceof pr && ((pr)☃).bn() <= 0.0F) {
            float ☃xx = ((pr)☃).ax + ☃;
            ☃x /= (1.0F - 500.0F / (☃xx + 500.0F)) * 2.0F + 1.0F;
         }

         afh ☃xx = auz.a(this.h.f, ☃, ☃);
         if (☃xx.t() == arm.h) {
            ☃x = ☃x * 60.0F / 70.0F;
         }

         return ☃x;
      }
   }

   private void d(float var1) {
      if (this.h.ac() instanceof pr) {
         pr ☃ = (pr)this.h.ac();
         float ☃x = ☃.au - ☃;
         if (☃.bn() <= 0.0F) {
            float ☃xx = ☃.ax + ☃;
            bfl.b(40.0F - 8000.0F / (☃xx + 200.0F), 0.0F, 0.0F, 1.0F);
         }

         if (☃x < 0.0F) {
            return;
         }

         ☃x /= ☃.av;
         ☃x = ns.a(☃x * ☃x * ☃x * ☃x * (float) Math.PI);
         float ☃xx = ☃.aw;
         bfl.b(-☃xx, 0.0F, 1.0F, 0.0F);
         bfl.b(-☃x * 14.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(☃xx, 0.0F, 1.0F, 0.0F);
      }
   }

   private void e(float var1) {
      if (this.h.ac() instanceof wn) {
         wn ☃ = (wn)this.h.ac();
         float ☃x = ☃.M - ☃.L;
         float ☃xx = -(☃.M + ☃x * ☃);
         float ☃xxx = ☃.bn + (☃.bo - ☃.bn) * ☃;
         float ☃xxxx = ☃.aE + (☃.aF - ☃.aE) * ☃;
         bfl.b(ns.a(☃xx * (float) Math.PI) * ☃xxx * 0.5F, -Math.abs(ns.b(☃xx * (float) Math.PI) * ☃xxx), 0.0F);
         bfl.b(ns.a(☃xx * (float) Math.PI) * ☃xxx * 3.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(Math.abs(ns.b(☃xx * (float) Math.PI - 0.2F) * ☃xxx) * 5.0F, 1.0F, 0.0F, 0.0F);
         bfl.b(☃xxxx, 1.0F, 0.0F, 0.0F);
      }
   }

   private void f(float var1) {
      pk ☃ = this.h.ac();
      float ☃x = ☃.aS();
      double ☃xx = ☃.p + (☃.s - ☃.p) * ☃;
      double ☃xxx = ☃.q + (☃.t - ☃.q) * ☃ + ☃x;
      double ☃xxxx = ☃.r + (☃.u - ☃.r) * ☃;
      if (☃ instanceof pr && ((pr)☃).bJ()) {
         ☃x = (float)(☃x + 1.0);
         bfl.b(0.0F, 0.3F, 0.0F);
         if (!this.h.t.aH) {
            cj ☃xxxxx = new cj(☃);
            alz ☃xxxxxx = this.h.f.p(☃xxxxx);
            afh ☃xxxxxxx = ☃xxxxxx.c();
            if (☃xxxxxxx == afi.C) {
               int ☃xxxxxxxx = ☃xxxxxx.b(afg.O).b();
               bfl.b((float)(☃xxxxxxxx * 90), 0.0F, 1.0F, 0.0F);
            }

            bfl.b(☃.A + (☃.y - ☃.A) * ☃ + 180.0F, 0.0F, -1.0F, 0.0F);
            bfl.b(☃.B + (☃.z - ☃.B) * ☃, -1.0F, 0.0F, 0.0F);
         }
      } else if (this.h.t.aB > 0) {
         double ☃xxxxx = this.r + (this.q - this.r) * ☃;
         if (this.h.t.aH) {
            bfl.b(0.0F, 0.0F, (float)(-☃xxxxx));
         } else {
            float ☃xxxxxx = ☃.y;
            float ☃xxxxxxx = ☃.z;
            if (this.h.t.aB == 2) {
               ☃xxxxxxx += 180.0F;
            }

            double ☃xxxxxxxx = -ns.a(☃xxxxxx / 180.0F * (float) Math.PI) * ns.b(☃xxxxxxx / 180.0F * (float) Math.PI) * ☃xxxxx;
            double ☃xxxxxxxxx = ns.b(☃xxxxxx / 180.0F * (float) Math.PI) * ns.b(☃xxxxxxx / 180.0F * (float) Math.PI) * ☃xxxxx;
            double ☃xxxxxxxxxx = -ns.a(☃xxxxxxx / 180.0F * (float) Math.PI) * ☃xxxxx;

            for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < 8; ☃xxxxxxxxxxx++) {
               float ☃xxxxxxxxxxxx = (☃xxxxxxxxxxx & 1) * 2 - 1;
               float ☃xxxxxxxxxxxxx = (☃xxxxxxxxxxx >> 1 & 1) * 2 - 1;
               float ☃xxxxxxxxxxxxxx = (☃xxxxxxxxxxx >> 2 & 1) * 2 - 1;
               ☃xxxxxxxxxxxx *= 0.1F;
               ☃xxxxxxxxxxxxx *= 0.1F;
               ☃xxxxxxxxxxxxxx *= 0.1F;
               auh ☃xxxxxxxxxxxxxxx = this.h
                  .f
                  .a(
                     new aui(☃xx + ☃xxxxxxxxxxxx, ☃xxx + ☃xxxxxxxxxxxxx, ☃xxxx + ☃xxxxxxxxxxxxxx),
                     new aui(☃xx - ☃xxxxxxxx + ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxx, ☃xxx - ☃xxxxxxxxxx + ☃xxxxxxxxxxxxx, ☃xxxx - ☃xxxxxxxxx + ☃xxxxxxxxxxxxxx)
                  );
               if (☃xxxxxxxxxxxxxxx != null) {
                  double ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.c.f(new aui(☃xx, ☃xxx, ☃xxxx));
                  if (☃xxxxxxxxxxxxxxxx < ☃xxxxx) {
                     ☃xxxxx = ☃xxxxxxxxxxxxxxxx;
                  }
               }
            }

            if (this.h.t.aB == 2) {
               bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            }

            bfl.b(☃.z - ☃xxxxxxx, 1.0F, 0.0F, 0.0F);
            bfl.b(☃.y - ☃xxxxxx, 0.0F, 1.0F, 0.0F);
            bfl.b(0.0F, 0.0F, (float)(-☃xxxxx));
            bfl.b(☃xxxxxx - ☃.y, 0.0F, 1.0F, 0.0F);
            bfl.b(☃xxxxxxx - ☃.z, 1.0F, 0.0F, 0.0F);
         }
      } else {
         bfl.b(0.0F, 0.0F, -0.1F);
      }

      if (!this.h.t.aH) {
         bfl.b(☃.B + (☃.z - ☃.B) * ☃, 1.0F, 0.0F, 0.0F);
         if (☃ instanceof tm) {
            tm ☃xxxxx = (tm)☃;
            bfl.b(☃xxxxx.aL + (☃xxxxx.aK - ☃xxxxx.aL) * ☃ + 180.0F, 0.0F, 1.0F, 0.0F);
         } else {
            bfl.b(☃.A + (☃.y - ☃.A) * ☃ + 180.0F, 0.0F, 1.0F, 0.0F);
         }
      }

      bfl.b(0.0F, -☃x, 0.0F);
      ☃xx = ☃.p + (☃.s - ☃.p) * ☃;
      ☃xxx = ☃.q + (☃.t - ☃.q) * ☃ + ☃x;
      ☃xxxx = ☃.r + (☃.u - ☃.r) * ☃;
      this.B = this.h.g.a(☃xx, ☃xxx, ☃xxxx, ☃);
   }

   private void a(float var1, int var2) {
      this.k = this.h.t.c * 16;
      bfl.n(5889);
      bfl.D();
      float ☃ = 0.07F;
      if (this.h.t.e) {
         bfl.b(-(☃ * 2 - 1) * ☃, 0.0F, 0.0F);
      }

      if (this.X != 1.0) {
         bfl.b((float)this.Y, (float)(-this.Z), 0.0F);
         bfl.a(this.X, this.X, 1.0);
      }

      Project.gluPerspective(this.a(☃, true), (float)this.h.d / this.h.e, 0.05F, this.k * ns.a);
      bfl.n(5888);
      bfl.D();
      if (this.h.t.e) {
         bfl.b((☃ * 2 - 1) * 0.1F, 0.0F, 0.0F);
      }

      this.d(☃);
      if (this.h.t.d) {
         this.e(☃);
      }

      float ☃x = this.h.h.bI + (this.h.h.bH - this.h.h.bI) * ☃;
      if (☃x > 0.0F) {
         int ☃xx = 20;
         if (this.h.h.a(pe.k)) {
            ☃xx = 7;
         }

         float ☃xxx = 5.0F / (☃x * ☃x + 5.0F) - ☃x * 0.04F;
         ☃xxx *= ☃xxx;
         bfl.b((this.m + ☃) * ☃xx, 0.0F, 1.0F, 1.0F);
         bfl.a(1.0F / ☃xxx, 1.0F, 1.0F);
         bfl.b(-(this.m + ☃) * ☃xx, 0.0F, 1.0F, 1.0F);
      }

      this.f(☃);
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
         float ☃ = 0.07F;
         if (this.h.t.e) {
            bfl.b(-(☃ * 2 - 1) * ☃, 0.0F, 0.0F);
         }

         Project.gluPerspective(this.a(☃, false), (float)this.h.d / this.h.e, 0.05F, this.k * 2.0F);
         bfl.n(5888);
         bfl.D();
         if (this.h.t.e) {
            bfl.b((☃ * 2 - 1) * 0.1F, 0.0F, 0.0F);
         }

         bfl.E();
         this.d(☃);
         if (this.h.t.d) {
            this.e(☃);
         }

         boolean ☃x = this.h.ac() instanceof pr && ((pr)this.h.ac()).bJ();
         if (this.h.t.aB == 0 && !☃x && !this.h.t.aA && !this.h.c.a()) {
            this.i();
            this.c.a(☃);
            this.h();
         }

         bfl.F();
         if (this.h.t.aB == 0 && !☃x) {
            this.c.b(☃);
            this.d(☃);
         }

         if (this.h.t.d) {
            this.e(☃);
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
      float ☃ = 0.00390625F;
      bfl.a(☃, ☃, ☃);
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
         adm ☃ = this.h.f;
         if (☃ != null) {
            float ☃x = ☃.b(1.0F);
            float ☃xx = ☃x * 0.95F + 0.05F;

            for (int ☃xxx = 0; ☃xxx < 256; ☃xxx++) {
               float ☃xxxx = ☃.t.p()[☃xxx / 16] * ☃xx;
               float ☃xxxxx = ☃.t.p()[☃xxx % 16] * (this.K * 0.1F + 1.5F);
               if (☃.ac() > 0) {
                  ☃xxxx = ☃.t.p()[☃xxx / 16];
               }

               float ☃xxxxxx = ☃xxxx * (☃x * 0.65F + 0.35F);
               float ☃xxxxxxx = ☃xxxx * (☃x * 0.65F + 0.35F);
               float ☃xxxxxxxx = ☃xxxxx * ((☃xxxxx * 0.6F + 0.4F) * 0.6F + 0.4F);
               float ☃xxxxxxxxx = ☃xxxxx * (☃xxxxx * ☃xxxxx * 0.6F + 0.4F);
               float ☃xxxxxxxxxx = ☃xxxxxx + ☃xxxxx;
               float ☃xxxxxxxxxxx = ☃xxxxxxx + ☃xxxxxxxx;
               float ☃xxxxxxxxxxxx = ☃xxxx + ☃xxxxxxxxx;
               ☃xxxxxxxxxx = ☃xxxxxxxxxx * 0.96F + 0.03F;
               ☃xxxxxxxxxxx = ☃xxxxxxxxxxx * 0.96F + 0.03F;
               ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxx * 0.96F + 0.03F;
               if (this.z > 0.0F) {
                  float ☃xxxxxxxxxxxxx = this.A + (this.z - this.A) * ☃;
                  ☃xxxxxxxxxx = ☃xxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxx) + ☃xxxxxxxxxx * 0.7F * ☃xxxxxxxxxxxxx;
                  ☃xxxxxxxxxxx = ☃xxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxx) + ☃xxxxxxxxxxx * 0.6F * ☃xxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxx) + ☃xxxxxxxxxxxx * 0.6F * ☃xxxxxxxxxxxxx;
               }

               if (☃.t.q() == 1) {
                  ☃xxxxxxxxxx = 0.22F + ☃xxxxx * 0.75F;
                  ☃xxxxxxxxxxx = 0.28F + ☃xxxxxxxx * 0.75F;
                  ☃xxxxxxxxxxxx = 0.25F + ☃xxxxxxxxx * 0.75F;
               }

               if (this.h.h.a(pe.r)) {
                  float ☃xxxxxxxxxxxxx = this.a(this.h.h, ☃);
                  float ☃xxxxxxxxxxxxxx = 1.0F / ☃xxxxxxxxxx;
                  if (☃xxxxxxxxxxxxxx > 1.0F / ☃xxxxxxxxxxx) {
                     ☃xxxxxxxxxxxxxx = 1.0F / ☃xxxxxxxxxxx;
                  }

                  if (☃xxxxxxxxxxxxxx > 1.0F / ☃xxxxxxxxxxxx) {
                     ☃xxxxxxxxxxxxxx = 1.0F / ☃xxxxxxxxxxxx;
                  }

                  ☃xxxxxxxxxx = ☃xxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxx) + ☃xxxxxxxxxx * ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxx;
                  ☃xxxxxxxxxxx = ☃xxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxx) + ☃xxxxxxxxxxx * ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxx) + ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxx;
               }

               if (☃xxxxxxxxxx > 1.0F) {
                  ☃xxxxxxxxxx = 1.0F;
               }

               if (☃xxxxxxxxxxx > 1.0F) {
                  ☃xxxxxxxxxxx = 1.0F;
               }

               if (☃xxxxxxxxxxxx > 1.0F) {
                  ☃xxxxxxxxxxxx = 1.0F;
               }

               float ☃xxxxxxxxxxxxxxx = this.h.t.aJ;
               float ☃xxxxxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxx;
               float ☃xxxxxxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxx;
               float ☃xxxxxxxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxx = ☃xxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxxx) + ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxx = ☃xxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxxx) + ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxxx) + ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx;
               ☃xxxxxxxxxx = ☃xxxxxxxxxx * 0.96F + 0.03F;
               ☃xxxxxxxxxxx = ☃xxxxxxxxxxx * 0.96F + 0.03F;
               ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxx * 0.96F + 0.03F;
               if (☃xxxxxxxxxx > 1.0F) {
                  ☃xxxxxxxxxx = 1.0F;
               }

               if (☃xxxxxxxxxxx > 1.0F) {
                  ☃xxxxxxxxxxx = 1.0F;
               }

               if (☃xxxxxxxxxxxx > 1.0F) {
                  ☃xxxxxxxxxxxx = 1.0F;
               }

               if (☃xxxxxxxxxx < 0.0F) {
                  ☃xxxxxxxxxx = 0.0F;
               }

               if (☃xxxxxxxxxxx < 0.0F) {
                  ☃xxxxxxxxxxx = 0.0F;
               }

               if (☃xxxxxxxxxxxx < 0.0F) {
                  ☃xxxxxxxxxxxx = 0.0F;
               }

               int ☃xxxxxxxxxxxxxxxxxxx = 255;
               int ☃xxxxxxxxxxxxxxxxxxxx = (int)(☃xxxxxxxxxx * 255.0F);
               int ☃xxxxxxxxxxxxxxxxxxxxx = (int)(☃xxxxxxxxxxx * 255.0F);
               int ☃xxxxxxxxxxxxxxxxxxxxxx = (int)(☃xxxxxxxxxxxx * 255.0F);
               this.H[☃xxx] = ☃xxxxxxxxxxxxxxxxxxx << 24 | ☃xxxxxxxxxxxxxxxxxxxx << 16 | ☃xxxxxxxxxxxxxxxxxxxxx << 8 | ☃xxxxxxxxxxxxxxxxxxxxxx;
            }

            this.G.d();
            this.J = false;
            this.h.A.b();
         }
      }
   }

   private float a(pr var1, float var2) {
      int ☃ = ☃.b(pe.r).b();
      return ☃ > 200 ? 1.0F : 0.7F + ns.a((☃ - ☃) * (float) Math.PI * 0.2F) * 0.3F;
   }

   public void a(float var1, long var2) {
      boolean ☃ = Display.isActive();
      if (!☃ && this.h.t.z && (!this.h.t.A || !Mouse.isButtonDown(1))) {
         if (ave.J() - this.E > 500L) {
            this.h.p();
         }
      } else {
         this.E = ave.J();
      }

      this.h.A.a("mouse");
      if (☃ && ave.a && this.h.w && !Mouse.isInsideWindow()) {
         Mouse.setGrabbed(false);
         Mouse.setCursorPosition(Display.getWidth() / 2, Display.getHeight() / 2);
         Mouse.setGrabbed(true);
      }

      if (this.h.w && ☃) {
         this.h.u.c();
         float ☃x = this.h.t.a * 0.6F + 0.2F;
         float ☃xx = ☃x * ☃x * ☃x * 8.0F;
         float ☃xxx = this.h.u.a * ☃xx;
         float ☃xxxx = this.h.u.b * ☃xx;
         int ☃xxxxx = 1;
         if (this.h.t.b) {
            ☃xxxxx = -1;
         }

         if (this.h.t.aG) {
            this.s += ☃xxx;
            this.t += ☃xxxx;
            float ☃xxxxxx = ☃ - this.w;
            this.w = ☃;
            ☃xxx = this.u * ☃xxxxxx;
            ☃xxxx = this.v * ☃xxxxxx;
            this.h.h.c(☃xxx, ☃xxxx * ☃xxxxx);
         } else {
            this.s = 0.0F;
            this.t = 0.0F;
            this.h.h.c(☃xxx, ☃xxxx * ☃xxxxx);
         }
      }

      this.h.A.b();
      if (!this.h.r) {
         a = this.h.t.e;
         final avr ☃xxxxxx = new avr(this.h);
         int ☃xxxxxxx = ☃xxxxxx.a();
         int ☃xxxxxxxx = ☃xxxxxx.b();
         final int ☃xxxxxxxxx = Mouse.getX() * ☃xxxxxxx / this.h.d;
         final int ☃xxxxxxxxxx = ☃xxxxxxxx - Mouse.getY() * ☃xxxxxxxx / this.h.e - 1;
         int ☃xxxxxxxxxxx = this.h.t.g;
         if (this.h.f != null) {
            this.h.A.a("level");
            int ☃xxxxxxxxxxxx = Math.min(ave.ai(), ☃xxxxxxxxxxx);
            ☃xxxxxxxxxxxx = Math.max(☃xxxxxxxxxxxx, 60);
            long ☃xxxxxxxxxxxxx = System.nanoTime() - ☃;
            long ☃xxxxxxxxxxxxxx = Math.max(1000000000 / ☃xxxxxxxxxxxx / 4 - ☃xxxxxxxxxxxxx, 0L);
            this.b(☃, System.nanoTime() + ☃xxxxxxxxxxxxxx);
            if (bqs.O) {
               this.h.g.c();
               if (this.aa != null && this.ad) {
                  bfl.n(5890);
                  bfl.E();
                  bfl.D();
                  this.aa.a(☃);
                  bfl.F();
               }

               this.h.b().a(true);
            }

            this.F = System.nanoTime();
            this.h.A.c("gui");
            if (!this.h.t.aA || this.h.m != null) {
               bfl.a(516, 0.1F);
               this.h.q.a(☃);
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
               this.h.m.a(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃);
            } catch (Throwable var16) {
               b ☃xxxxxxxxxxxxxxx = b.a(var16, "Rendering screen");
               c ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.a("Screen render details");
               ☃xxxxxxxxxxxxxxxx.a("Screen name", new Callable<String>() {
                  public String a() throws Exception {
                     return bfk.this.h.m.getClass().getCanonicalName();
                  }
               });
               ☃xxxxxxxxxxxxxxxx.a("Mouse location", new Callable<String>() {
                  public String a() throws Exception {
                     return String.format("Scaled: (%d, %d). Absolute: (%d, %d)", ☃, ☃, Mouse.getX(), Mouse.getY());
                  }
               });
               ☃xxxxxxxxxxxxxxxx.a("Screen size", new Callable<String>() {
                  public String a() throws Exception {
                     return String.format("Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d", ☃.a(), ☃.b(), bfk.this.h.d, bfk.this.h.e, ☃.e());
                  }
               });
               throw new e(☃xxxxxxxxxxxxxxx);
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
         pk ☃ = this.h.ac();
         boolean ☃x = ☃ instanceof wn && !this.h.t.aA;
         if (☃x && !((wn)☃).bA.e) {
            zx ☃xx = ((wn)☃).bZ();
            if (this.h.s != null && this.h.s.a == auh.a.b) {
               cj ☃xxx = this.h.s.a();
               afh ☃xxxx = this.h.f.p(☃xxx).c();
               if (this.h.c.l() == adp.a.e) {
                  ☃x = ☃xxxx.z() && this.h.f.s(☃xxx) instanceof og;
               } else {
                  ☃x = ☃xx != null && (☃xx.c(☃xxxx) || ☃xx.d(☃xxxx));
               }
            }
         }

         return ☃x;
      }
   }

   private void h(float var1) {
      if (this.h.t.aC && !this.h.t.aA && !this.h.h.cq() && !this.h.t.w) {
         pk ☃ = this.h.ac();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         GL11.glLineWidth(1.0F);
         bfl.x();
         bfl.a(false);
         bfl.E();
         bfl.n(5888);
         bfl.D();
         this.f(☃);
         bfl.b(0.0F, ☃.aS(), 0.0F);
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
      this.g(☃);
      if (this.h.ac() == null) {
         this.h.a(this.h.h);
      }

      this.a(☃);
      bfl.j();
      bfl.d();
      bfl.a(516, 0.5F);
      this.h.A.a("center");
      if (this.h.t.e) {
         b = 0;
         bfl.a(false, true, true, false);
         this.a(0, ☃, ☃);
         b = 1;
         bfl.a(true, false, false, false);
         this.a(1, ☃, ☃);
         bfl.a(true, true, true, false);
      } else {
         this.a(2, ☃, ☃);
      }

      this.h.A.b();
   }

   private void a(int var1, float var2, long var3) {
      bfr ☃ = this.h.g;
      bec ☃x = this.h.j;
      boolean ☃xx = this.n();
      bfl.o();
      this.h.A.c("clear");
      bfl.b(0, 0, this.h.d, this.h.e);
      this.i(☃);
      bfl.m(16640);
      this.h.A.c("camera");
      this.a(☃, ☃);
      auz.a(this.h.h, this.h.t.aB == 2);
      this.h.A.c("frustum");
      bib.a();
      this.h.A.c("culling");
      bia ☃xxx = new bic();
      pk ☃xxxx = this.h.ac();
      double ☃xxxxx = ☃xxxx.P + (☃xxxx.s - ☃xxxx.P) * ☃;
      double ☃xxxxxx = ☃xxxx.Q + (☃xxxx.t - ☃xxxx.Q) * ☃;
      double ☃xxxxxxx = ☃xxxx.R + (☃xxxx.u - ☃xxxx.R) * ☃;
      ☃xxx.a(☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
      if (this.h.t.c >= 4) {
         this.a(-1, ☃);
         this.h.A.c("sky");
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(☃, true), (float)this.h.d / this.h.e, 0.05F, this.k * 2.0F);
         bfl.n(5888);
         ☃.a(☃, ☃);
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(☃, true), (float)this.h.d / this.h.e, 0.05F, this.k * ns.a);
         bfl.n(5888);
      }

      this.a(0, ☃);
      bfl.j(7425);
      if (☃xxxx.t + ☃xxxx.aS() < 128.0) {
         this.a(☃, ☃, ☃);
      }

      this.h.A.c("prepareterrain");
      this.a(0, ☃);
      this.h.P().a(bmh.g);
      avc.a();
      this.h.A.c("terrain_setup");
      ☃.a(☃xxxx, ☃, ☃xxx, this.ae++, this.h.h.v());
      if (☃ == 0 || ☃ == 2) {
         this.h.A.c("updatechunks");
         this.h.g.a(☃);
      }

      this.h.A.c("terrain");
      bfl.n(5888);
      bfl.E();
      bfl.c();
      ☃.a(adf.a, ☃, ☃, ☃xxxx);
      bfl.d();
      ☃.a(adf.b, ☃, ☃, ☃xxxx);
      this.h.P().b(bmh.g).b(false, false);
      ☃.a(adf.c, ☃, ☃, ☃xxxx);
      this.h.P().b(bmh.g).a();
      bfl.j(7424);
      bfl.a(516, 0.1F);
      if (!this.W) {
         bfl.n(5888);
         bfl.F();
         bfl.E();
         avc.b();
         this.h.A.c("entities");
         ☃.a(☃xxxx, ☃xxx, ☃);
         avc.a();
         this.h();
         bfl.n(5888);
         bfl.F();
         bfl.E();
         if (this.h.s != null && ☃xxxx.a(arm.h) && ☃xx) {
            wn ☃xxxxxxxx = (wn)☃xxxx;
            bfl.c();
            this.h.A.c("outline");
            ☃.a(☃xxxxxxxx, this.h.s, 0, ☃);
            bfl.d();
         }
      }

      bfl.n(5888);
      bfl.F();
      if (☃xx && this.h.s != null && !☃xxxx.a(arm.h)) {
         wn ☃xxxxxxxx = (wn)☃xxxx;
         bfl.c();
         this.h.A.c("outline");
         ☃.a(☃xxxxxxxx, this.h.s, 0, ☃);
         bfl.d();
      }

      this.h.A.c("destroyProgress");
      bfl.l();
      bfl.a(770, 1, 1, 0);
      this.h.P().b(bmh.g).b(false, false);
      ☃.a(bfx.a(), bfx.a().c(), ☃xxxx, ☃);
      this.h.P().b(bmh.g).a();
      bfl.k();
      if (!this.W) {
         this.i();
         this.h.A.c("litParticles");
         ☃x.b(☃xxxx, ☃);
         avc.a();
         this.a(0, ☃);
         this.h.A.c("particles");
         ☃x.a(☃xxxx, ☃);
         this.h();
      }

      bfl.a(false);
      bfl.o();
      this.h.A.c("weather");
      this.c(☃);
      bfl.a(true);
      ☃.a(☃xxxx, ☃);
      bfl.k();
      bfl.o();
      bfl.a(770, 771, 1, 0);
      bfl.a(516, 0.1F);
      this.a(0, ☃);
      bfl.l();
      bfl.a(false);
      this.h.P().a(bmh.g);
      bfl.j(7425);
      this.h.A.c("translucent");
      ☃.a(adf.d, ☃, ☃, ☃xxxx);
      bfl.j(7424);
      bfl.a(true);
      bfl.o();
      bfl.k();
      bfl.n();
      if (☃xxxx.t + ☃xxxx.aS() >= 128.0) {
         this.h.A.c("aboveClouds");
         this.a(☃, ☃, ☃);
      }

      this.h.A.c("hand");
      if (this.C) {
         bfl.m(256);
         this.b(☃, ☃);
         this.h(☃);
      }
   }

   private void a(bfr var1, float var2, int var3) {
      if (this.h.t.e() != 0) {
         this.h.A.c("clouds");
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(☃, true), (float)this.h.d / this.h.e, 0.05F, this.k * 4.0F);
         bfl.n(5888);
         bfl.E();
         this.a(0, ☃);
         ☃.b(☃, ☃);
         bfl.n();
         bfl.F();
         bfl.n(5889);
         bfl.D();
         Project.gluPerspective(this.a(☃, true), (float)this.h.d / this.h.e, 0.05F, this.k * ns.a);
         bfl.n(5888);
      }
   }

   private void o() {
      float ☃ = this.h.f.j(1.0F);
      if (!this.h.t.i) {
         ☃ /= 2.0F;
      }

      if (☃ != 0.0F) {
         this.j.setSeed(this.m * 312987231L);
         pk ☃x = this.h.ac();
         adm ☃xx = this.h.f;
         cj ☃xxx = new cj(☃x);
         int ☃xxxx = 10;
         double ☃xxxxx = 0.0;
         double ☃xxxxxx = 0.0;
         double ☃xxxxxxx = 0.0;
         int ☃xxxxxxxx = 0;
         int ☃xxxxxxxxx = (int)(100.0F * ☃ * ☃);
         if (this.h.t.aM == 1) {
            ☃xxxxxxxxx >>= 1;
         } else if (this.h.t.aM == 2) {
            ☃xxxxxxxxx = 0;
         }

         for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx < ☃xxxxxxxxx; ☃xxxxxxxxxx++) {
            cj ☃xxxxxxxxxxx = ☃xx.q(☃xxx.a(this.j.nextInt(☃xxxx) - this.j.nextInt(☃xxxx), 0, this.j.nextInt(☃xxxx) - this.j.nextInt(☃xxxx)));
            ady ☃xxxxxxxxxxxx = ☃xx.b(☃xxxxxxxxxxx);
            cj ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b();
            afh ☃xxxxxxxxxxxxxx = ☃xx.p(☃xxxxxxxxxxxxx).c();
            if (☃xxxxxxxxxxx.o() <= ☃xxx.o() + ☃xxxx && ☃xxxxxxxxxxx.o() >= ☃xxx.o() - ☃xxxx && ☃xxxxxxxxxxxx.e() && ☃xxxxxxxxxxxx.a(☃xxxxxxxxxxx) >= 0.15F) {
               double ☃xxxxxxxxxxxxxxx = this.j.nextDouble();
               double ☃xxxxxxxxxxxxxxxx = this.j.nextDouble();
               if (☃xxxxxxxxxxxxxx.t() == arm.i) {
                  this.h
                     .f
                     .a(
                        cy.l,
                        ☃xxxxxxxxxxx.n() + ☃xxxxxxxxxxxxxxx,
                        ☃xxxxxxxxxxx.o() + 0.1F - ☃xxxxxxxxxxxxxx.D(),
                        ☃xxxxxxxxxxx.p() + ☃xxxxxxxxxxxxxxxx,
                        0.0,
                        0.0,
                        0.0,
                        new int[0]
                     );
               } else if (☃xxxxxxxxxxxxxx.t() != arm.a) {
                  ☃xxxxxxxxxxxxxx.a((adq)☃xx, ☃xxxxxxxxxxxxx);
                  if (this.j.nextInt(++☃xxxxxxxx) == 0) {
                     ☃xxxxx = ☃xxxxxxxxxxxxx.n() + ☃xxxxxxxxxxxxxxx;
                     ☃xxxxxx = ☃xxxxxxxxxxxxx.o() + 0.1F + ☃xxxxxxxxxxxxxx.E() - 1.0;
                     ☃xxxxxxx = ☃xxxxxxxxxxxxx.p() + ☃xxxxxxxxxxxxxxxx;
                  }

                  this.h
                     .f
                     .a(
                        cy.N,
                        ☃xxxxxxxxxxxxx.n() + ☃xxxxxxxxxxxxxxx,
                        ☃xxxxxxxxxxxxx.o() + 0.1F + ☃xxxxxxxxxxxxxx.E(),
                        ☃xxxxxxxxxxxxx.p() + ☃xxxxxxxxxxxxxxxx,
                        0.0,
                        0.0,
                        0.0,
                        new int[0]
                     );
               }
            }
         }

         if (☃xxxxxxxx > 0 && this.j.nextInt(3) < this.M++) {
            this.M = 0;
            if (☃xxxxxx > ☃xxx.o() + 1 && ☃xx.q(☃xxx).o() > ns.d((float)☃xxx.o())) {
               this.h.f.a(☃xxxxx, ☃xxxxxx, ☃xxxxxxx, "ambient.weather.rain", 0.1F, 0.5F, false);
            } else {
               this.h.f.a(☃xxxxx, ☃xxxxxx, ☃xxxxxxx, "ambient.weather.rain", 0.2F, 1.0F, false);
            }
         }
      }
   }

   protected void c(float var1) {
      float ☃ = this.h.f.j(☃);
      if (!(☃ <= 0.0F)) {
         this.i();
         pk ☃x = this.h.ac();
         adm ☃xx = this.h.f;
         int ☃xxx = ns.c(☃x.s);
         int ☃xxxx = ns.c(☃x.t);
         int ☃xxxxx = ns.c(☃x.u);
         bfx ☃xxxxxx = bfx.a();
         bfd ☃xxxxxxx = ☃xxxxxx.c();
         bfl.p();
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.a(516, 0.1F);
         double ☃xxxxxxxx = ☃x.P + (☃x.s - ☃x.P) * ☃;
         double ☃xxxxxxxxx = ☃x.Q + (☃x.t - ☃x.Q) * ☃;
         double ☃xxxxxxxxxx = ☃x.R + (☃x.u - ☃x.R) * ☃;
         int ☃xxxxxxxxxxx = ns.c(☃xxxxxxxxx);
         int ☃xxxxxxxxxxxx = 5;
         if (this.h.t.i) {
            ☃xxxxxxxxxxxx = 10;
         }

         int ☃xxxxxxxxxxxxx = -1;
         float ☃xxxxxxxxxxxxxx = this.m + ☃;
         ☃xxxxxxx.c(-☃xxxxxxxx, -☃xxxxxxxxx, -☃xxxxxxxxxx);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         cj.a ☃xxxxxxxxxxxxxxx = new cj.a();

         for (int ☃xxxxxxxxxxxxxxxx = ☃xxxxx - ☃xxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxx <= ☃xxxxx + ☃xxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxx++) {
            for (int ☃xxxxxxxxxxxxxxxxx = ☃xxx - ☃xxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxx <= ☃xxx + ☃xxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxx++) {
               int ☃xxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxx - ☃xxxxx + 16) * 32 + ☃xxxxxxxxxxxxxxxxx - ☃xxx + 16;
               double ☃xxxxxxxxxxxxxxxxxxx = this.N[☃xxxxxxxxxxxxxxxxxx] * 0.5;
               double ☃xxxxxxxxxxxxxxxxxxxx = this.O[☃xxxxxxxxxxxxxxxxxx] * 0.5;
               ☃xxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxx, 0, ☃xxxxxxxxxxxxxxxx);
               ady ☃xxxxxxxxxxxxxxxxxxxxx = ☃xx.b(☃xxxxxxxxxxxxxxx);
               if (☃xxxxxxxxxxxxxxxxxxxxx.e() || ☃xxxxxxxxxxxxxxxxxxxxx.d()) {
                  int ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xx.q(☃xxxxxxxxxxxxxxx).o();
                  int ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxx - ☃xxxxxxxxxxxx;
                  int ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxx + ☃xxxxxxxxxxxx;
                  if (☃xxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxxx) {
                     ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxx;
                  }

                  if (☃xxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxxx) {
                     ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxx;
                  }

                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxx;
                  if (☃xxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxx) {
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx;
                  }

                  if (☃xxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxxxxxxxxx) {
                     this.j
                        .setSeed(
                           ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx * 3121 + ☃xxxxxxxxxxxxxxxxx * 45238971
                              ^ ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx * 418711 + ☃xxxxxxxxxxxxxxxx * 13761
                        );
                     ☃xxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx);
                     float ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxx);
                     if (☃xx.v().a(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx) >= 0.15F) {
                        if (☃xxxxxxxxxxxxx != 0) {
                           if (☃xxxxxxxxxxxxx >= 0) {
                              ☃xxxxxx.b();
                           }

                           ☃xxxxxxxxxxxxx = 0;
                           this.h.P().a(f);
                           ☃xxxxxxx.a(7, bms.d);
                        }

                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = (
                              (double)(
                                    this.m
                                          + ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx * 3121
                                          + ☃xxxxxxxxxxxxxxxxx * 45238971
                                          + ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx * 418711
                                          + ☃xxxxxxxxxxxxxxxx * 13761
                                       & 31
                                 )
                                 + ☃
                           )
                           / 32.0
                           * (3.0 + this.j.nextDouble());
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx + 0.5F - ☃x.s;
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx + 0.5F - ☃x.u;
                        float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.a(
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           / ☃xxxxxxxxxxxx;
                        float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ((1.0F - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5F + 0.5F) * ☃;
                        ☃xxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx);
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xx.b(☃xxxxxxxxxxxxxxx, 0);
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx >> 16 & 65535;
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx & 65535;
                        ☃xxxxxxx.b(
                              ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)☃xxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxx * 0.25 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(1.0F, 1.0F, 1.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        ☃xxxxxxx.b(
                              ☃xxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)☃xxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxx * 0.25 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(1.0F, 1.0F, 1.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        ☃xxxxxxx.b(
                              ☃xxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)☃xxxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(1.0F, 1.0F, 1.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        ☃xxxxxxx.b(
                              ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)☃xxxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(1.0F, 1.0F, 1.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                     } else {
                        if (☃xxxxxxxxxxxxx != 1) {
                           if (☃xxxxxxxxxxxxx >= 0) {
                              ☃xxxxxx.b();
                           }

                           ☃xxxxxxxxxxxxx = 1;
                           this.h.P().a(g);
                           ☃xxxxxxx.a(7, bms.d);
                        }

                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ((this.m & 511) + ☃) / 512.0F;
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.j.nextDouble() + ☃xxxxxxxxxxxxxx * 0.01 * (float)this.j.nextGaussian();
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.j.nextDouble() + ☃xxxxxxxxxxxxxx * (float)this.j.nextGaussian() * 0.001;
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx + 0.5F - ☃x.s;
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx + 0.5F - ☃x.u;
                        float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.a(
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           / ☃xxxxxxxxxxxx;
                        float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (
                              (1.0F - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.3F + 0.5F
                           )
                           * ☃;
                        ☃xxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx);
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xx.b(☃xxxxxxxxxxxxxxx, 0) * 3 + 15728880) / 4;
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx >> 16 & 65535;
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx & 65535;
                        ☃xxxxxxx.b(
                              ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)☃xxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(
                              0.0 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxxxxxxxxx * 0.25 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           .a(1.0F, 1.0F, 1.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        ☃xxxxxxx.b(
                              ☃xxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)☃xxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(
                              1.0 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxxxxxxxxx * 0.25 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           .a(1.0F, 1.0F, 1.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        ☃xxxxxxx.b(
                              ☃xxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)☃xxxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(
                              1.0 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           .a(1.0F, 1.0F, 1.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                        ☃xxxxxxx.b(
                              ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx + 0.5,
                              (double)☃xxxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxx + 0.5
                           )
                           .a(
                              0.0 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxxxxxxxxxx * 0.25 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                           .a(1.0F, 1.0F, 1.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                           .d();
                     }
                  }
               }
            }
         }

         if (☃xxxxxxxxxxxxx >= 0) {
            ☃xxxxxx.b();
         }

         ☃xxxxxxx.c(0.0, 0.0, 0.0);
         bfl.o();
         bfl.k();
         bfl.a(516, 0.1F);
         this.h();
      }
   }

   public void j() {
      avr ☃ = new avr(this.h);
      bfl.m(256);
      bfl.n(5889);
      bfl.D();
      bfl.a(0.0, ☃.c(), ☃.d(), 0.0, 1000.0, 3000.0);
      bfl.n(5888);
      bfl.D();
      bfl.b(0.0F, 0.0F, -2000.0F);
   }

   private void i(float var1) {
      adm ☃ = this.h.f;
      pk ☃x = this.h.ac();
      float ☃xx = 0.25F + 0.75F * this.h.t.c / 32.0F;
      ☃xx = 1.0F - (float)Math.pow(☃xx, 0.25);
      aui ☃xxx = ☃.a(this.h.ac(), ☃);
      float ☃xxxx = (float)☃xxx.a;
      float ☃xxxxx = (float)☃xxx.b;
      float ☃xxxxxx = (float)☃xxx.c;
      aui ☃xxxxxxx = ☃.f(☃);
      this.Q = (float)☃xxxxxxx.a;
      this.R = (float)☃xxxxxxx.b;
      this.S = (float)☃xxxxxxx.c;
      if (this.h.t.c >= 4) {
         double ☃xxxxxxxx = -1.0;
         aui ☃xxxxxxxxx = ns.a(☃.d(☃)) > 0.0F ? new aui(☃xxxxxxxx, 0.0, 0.0) : new aui(1.0, 0.0, 0.0);
         float ☃xxxxxxxxxx = (float)☃x.d(☃).b(☃xxxxxxxxx);
         if (☃xxxxxxxxxx < 0.0F) {
            ☃xxxxxxxxxx = 0.0F;
         }

         if (☃xxxxxxxxxx > 0.0F) {
            float[] ☃xxxxxxxxxxx = ☃.t.a(☃.c(☃), ☃);
            if (☃xxxxxxxxxxx != null) {
               ☃xxxxxxxxxx *= ☃xxxxxxxxxxx[3];
               this.Q = this.Q * (1.0F - ☃xxxxxxxxxx) + ☃xxxxxxxxxxx[0] * ☃xxxxxxxxxx;
               this.R = this.R * (1.0F - ☃xxxxxxxxxx) + ☃xxxxxxxxxxx[1] * ☃xxxxxxxxxx;
               this.S = this.S * (1.0F - ☃xxxxxxxxxx) + ☃xxxxxxxxxxx[2] * ☃xxxxxxxxxx;
            }
         }
      }

      this.Q = this.Q + (☃xxxx - this.Q) * ☃xx;
      this.R = this.R + (☃xxxxx - this.R) * ☃xx;
      this.S = this.S + (☃xxxxxx - this.S) * ☃xx;
      float ☃xxxxxxxxxxx = ☃.j(☃);
      if (☃xxxxxxxxxxx > 0.0F) {
         float ☃xxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxx * 0.5F;
         float ☃xxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxx * 0.4F;
         this.Q *= ☃xxxxxxxxxxxx;
         this.R *= ☃xxxxxxxxxxxx;
         this.S *= ☃xxxxxxxxxxxxx;
      }

      float ☃xxxxxxxxxxxx = ☃.h(☃);
      if (☃xxxxxxxxxxxx > 0.0F) {
         float ☃xxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxxx * 0.5F;
         this.Q *= ☃xxxxxxxxxxxxx;
         this.R *= ☃xxxxxxxxxxxxx;
         this.S *= ☃xxxxxxxxxxxxx;
      }

      afh ☃xxxxxxxxxxxxx = auz.a(this.h.f, ☃x, ☃);
      if (this.B) {
         aui ☃xxxxxxxxxxxxxx = ☃.e(☃);
         this.Q = (float)☃xxxxxxxxxxxxxx.a;
         this.R = (float)☃xxxxxxxxxxxxxx.b;
         this.S = (float)☃xxxxxxxxxxxxxx.c;
      } else if (☃xxxxxxxxxxxxx.t() == arm.h) {
         float ☃xxxxxxxxxxxxxx = ack.a(☃x) * 0.2F;
         if (☃x instanceof pr && ((pr)☃x).a(pe.o)) {
            ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx * 0.3F + 0.6F;
         }

         this.Q = 0.02F + ☃xxxxxxxxxxxxxx;
         this.R = 0.02F + ☃xxxxxxxxxxxxxx;
         this.S = 0.2F + ☃xxxxxxxxxxxxxx;
      } else if (☃xxxxxxxxxxxxx.t() == arm.i) {
         this.Q = 0.6F;
         this.R = 0.1F;
         this.S = 0.0F;
      }

      float ☃xxxxxxxxxxxxxx = this.T + (this.U - this.T) * ☃;
      this.Q *= ☃xxxxxxxxxxxxxx;
      this.R *= ☃xxxxxxxxxxxxxx;
      this.S *= ☃xxxxxxxxxxxxxx;
      double ☃xxxxxxxxxxxxxxx = (☃x.Q + (☃x.t - ☃x.Q) * ☃) * ☃.t.j();
      if (☃x instanceof pr && ((pr)☃x).a(pe.q)) {
         int ☃xxxxxxxxxxxxxxxx = ((pr)☃x).b(pe.q).b();
         if (☃xxxxxxxxxxxxxxxx < 20) {
            ☃xxxxxxxxxxxxxxx *= 1.0F - ☃xxxxxxxxxxxxxxxx / 20.0F;
         } else {
            ☃xxxxxxxxxxxxxxx = 0.0;
         }
      }

      if (☃xxxxxxxxxxxxxxx < 1.0) {
         if (☃xxxxxxxxxxxxxxx < 0.0) {
            ☃xxxxxxxxxxxxxxx = 0.0;
         }

         ☃xxxxxxxxxxxxxxx *= ☃xxxxxxxxxxxxxxx;
         this.Q = (float)(this.Q * ☃xxxxxxxxxxxxxxx);
         this.R = (float)(this.R * ☃xxxxxxxxxxxxxxx);
         this.S = (float)(this.S * ☃xxxxxxxxxxxxxxx);
      }

      if (this.z > 0.0F) {
         float ☃xxxxxxxxxxxxxxxx = this.A + (this.z - this.A) * ☃;
         this.Q = this.Q * (1.0F - ☃xxxxxxxxxxxxxxxx) + this.Q * 0.7F * ☃xxxxxxxxxxxxxxxx;
         this.R = this.R * (1.0F - ☃xxxxxxxxxxxxxxxx) + this.R * 0.6F * ☃xxxxxxxxxxxxxxxx;
         this.S = this.S * (1.0F - ☃xxxxxxxxxxxxxxxx) + this.S * 0.6F * ☃xxxxxxxxxxxxxxxx;
      }

      if (☃x instanceof pr && ((pr)☃x).a(pe.r)) {
         float ☃xxxxxxxxxxxxxxxx = this.a((pr)☃x, ☃);
         float ☃xxxxxxxxxxxxxxxxx = 1.0F / this.Q;
         if (☃xxxxxxxxxxxxxxxxx > 1.0F / this.R) {
            ☃xxxxxxxxxxxxxxxxx = 1.0F / this.R;
         }

         if (☃xxxxxxxxxxxxxxxxx > 1.0F / this.S) {
            ☃xxxxxxxxxxxxxxxxx = 1.0F / this.S;
         }

         this.Q = this.Q * (1.0F - ☃xxxxxxxxxxxxxxxx) + this.Q * ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx;
         this.R = this.R * (1.0F - ☃xxxxxxxxxxxxxxxx) + this.R * ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx;
         this.S = this.S * (1.0F - ☃xxxxxxxxxxxxxxxx) + this.S * ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx;
      }

      if (this.h.t.e) {
         float ☃xxxxxxxxxxxxxxxxxx = (this.Q * 30.0F + this.R * 59.0F + this.S * 11.0F) / 100.0F;
         float ☃xxxxxxxxxxxxxxxxxxx = (this.Q * 30.0F + this.R * 70.0F) / 100.0F;
         float ☃xxxxxxxxxxxxxxxxxxxx = (this.Q * 30.0F + this.S * 70.0F) / 100.0F;
         this.Q = ☃xxxxxxxxxxxxxxxxxx;
         this.R = ☃xxxxxxxxxxxxxxxxxxx;
         this.S = ☃xxxxxxxxxxxxxxxxxxxx;
      }

      bfl.a(this.Q, this.R, this.S, 0.0F);
   }

   private void a(int var1, float var2) {
      pk ☃ = this.h.ac();
      boolean ☃x = false;
      if (☃ instanceof wn) {
         ☃x = ((wn)☃).bA.d;
      }

      GL11.glFog(2918, this.a(this.Q, this.R, this.S, 1.0F));
      GL11.glNormal3f(0.0F, -1.0F, 0.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      afh ☃xx = auz.a(this.h.f, ☃, ☃);
      if (☃ instanceof pr && ((pr)☃).a(pe.q)) {
         float ☃xxx = 5.0F;
         int ☃xxxx = ((pr)☃).b(pe.q).b();
         if (☃xxxx < 20) {
            ☃xxx = 5.0F + (this.k - 5.0F) * (1.0F - ☃xxxx / 20.0F);
         }

         bfl.d(9729);
         if (☃ == -1) {
            bfl.b(0.0F);
            bfl.c(☃xxx * 0.8F);
         } else {
            bfl.b(☃xxx * 0.25F);
            bfl.c(☃xxx);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance) {
            GL11.glFogi(34138, 34139);
         }
      } else if (this.B) {
         bfl.d(2048);
         bfl.a(0.1F);
      } else if (☃xx.t() == arm.h) {
         bfl.d(2048);
         if (☃ instanceof pr && ((pr)☃).a(pe.o)) {
            bfl.a(0.01F);
         } else {
            bfl.a(0.1F - ack.a(☃) * 0.03F);
         }
      } else if (☃xx.t() == arm.i) {
         bfl.d(2048);
         bfl.a(2.0F);
      } else {
         float ☃xxxxx = this.k;
         bfl.d(9729);
         if (☃ == -1) {
            bfl.b(0.0F);
            bfl.c(☃xxxxx);
         } else {
            bfl.b(☃xxxxx * 0.75F);
            bfl.c(☃xxxxx);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance) {
            GL11.glFogi(34138, 34139);
         }

         if (this.h.f.t.b((int)☃.s, (int)☃.u)) {
            bfl.b(☃xxxxx * 0.05F);
            bfl.c(Math.min(☃xxxxx, 192.0F) * 0.5F);
         }
      }

      bfl.g();
      bfl.m();
      bfl.a(1028, 4608);
   }

   private FloatBuffer a(float var1, float var2, float var3, float var4) {
      ((Buffer)this.P).clear();
      this.P.put(☃).put(☃).put(☃).put(☃);
      ((Buffer)this.P).flip();
      return this.P;
   }

   public avq k() {
      return this.l;
   }
}
