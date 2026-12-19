import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import net.minecraft.server.MinecraftServer;

public abstract class pk implements m {
   private static final aug a = new aug(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   private static int b;
   private int c;
   public double j;
   public boolean k;
   public pk l;
   public pk m;
   public boolean n;
   public adm o;
   public double p;
   public double q;
   public double r;
   public double s;
   public double t;
   public double u;
   public double v;
   public double w;
   public double x;
   public float y;
   public float z;
   public float A;
   public float B;
   private aug f;
   public boolean C;
   public boolean D;
   public boolean E;
   public boolean F;
   public boolean G;
   protected boolean H;
   private boolean g;
   public boolean I;
   public float J;
   public float K;
   public float L;
   public float M;
   public float N;
   public float O;
   private int h;
   public double P;
   public double Q;
   public double R;
   public float S;
   public boolean T;
   public float U;
   protected Random V;
   public int W;
   public int X;
   private int i;
   protected boolean Y;
   public int Z;
   protected boolean aa;
   protected boolean ab;
   protected pz ac;
   private double ar;
   private double as;
   public boolean ad;
   public int ae;
   public int af;
   public int ag;
   public int bW;
   public int bX;
   public int bY;
   public boolean ah;
   public boolean ai;
   public int aj;
   protected boolean ak;
   protected int al;
   public int am;
   protected cj an;
   protected aui ao;
   protected cq ap;
   private boolean at;
   protected UUID aq;
   private final n au;

   public int F() {
      return this.c;
   }

   public void d(int var1) {
      this.c = ☃;
   }

   public void G() {
      this.J();
   }

   public pk(adm var1) {
      this.c = b++;
      this.j = 1.0;
      this.f = a;
      this.J = 0.6F;
      this.K = 1.8F;
      this.h = 1;
      this.V = new Random();
      this.X = 1;
      this.aa = true;
      this.aq = ns.a(this.V);
      this.au = new n();
      this.o = ☃;
      this.b(0.0, 0.0, 0.0);
      if (☃ != null) {
         this.am = ☃.t.q();
      }

      this.ac = new pz(this);
      this.ac.a(0, Byte.valueOf((byte)0));
      this.ac.a(1, Short.valueOf((short)300));
      this.ac.a(3, Byte.valueOf((byte)0));
      this.ac.a(2, "");
      this.ac.a(4, Byte.valueOf((byte)0));
      this.h();
   }

   protected abstract void h();

   public pz H() {
      return this.ac;
   }

   @Override
   public boolean equals(Object var1) {
      return ☃ instanceof pk ? ((pk)☃).c == this.c : false;
   }

   @Override
   public int hashCode() {
      return this.c;
   }

   protected void I() {
      if (this.o != null) {
         while (this.t > 0.0 && this.t < 256.0) {
            this.b(this.s, this.t, this.u);
            if (this.o.a(this, this.aR()).isEmpty()) {
               break;
            }

            this.t++;
         }

         this.v = this.w = this.x = 0.0;
         this.z = 0.0F;
      }
   }

   public void J() {
      this.I = true;
   }

   protected void a(float var1, float var2) {
      if (☃ != this.J || ☃ != this.K) {
         float ☃ = this.J;
         this.J = ☃;
         this.K = ☃;
         this.a(new aug(this.aR().a, this.aR().b, this.aR().c, this.aR().a + this.J, this.aR().b + this.K, this.aR().c + this.J));
         if (this.J > ☃ && !this.aa && !this.o.D) {
            this.d(☃ - this.J, 0.0, ☃ - this.J);
         }
      }
   }

   protected void b(float var1, float var2) {
      this.y = ☃ % 360.0F;
      this.z = ☃ % 360.0F;
   }

   public void b(double var1, double var3, double var5) {
      this.s = ☃;
      this.t = ☃;
      this.u = ☃;
      float ☃ = this.J / 2.0F;
      float ☃x = this.K;
      this.a(new aug(☃ - ☃, ☃, ☃ - ☃, ☃ + ☃, ☃ + ☃x, ☃ + ☃));
   }

   public void c(float var1, float var2) {
      float ☃ = this.z;
      float ☃x = this.y;
      this.y = (float)(this.y + ☃ * 0.15);
      this.z = (float)(this.z - ☃ * 0.15);
      this.z = ns.a(this.z, -90.0F, 90.0F);
      this.B = this.B + (this.z - ☃);
      this.A = this.A + (this.y - ☃x);
   }

   public void t_() {
      this.K();
   }

   public void K() {
      this.o.B.a("entityBaseTick");
      if (this.m != null && this.m.I) {
         this.m = null;
      }

      this.L = this.M;
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.B = this.z;
      this.A = this.y;
      if (!this.o.D && this.o instanceof le) {
         this.o.B.a("portal");
         MinecraftServer ☃ = ((le)this.o).r();
         int ☃x = this.L();
         if (this.ak) {
            if (☃.C()) {
               if (this.m == null && this.al++ >= ☃x) {
                  this.al = ☃x;
                  this.aj = this.aq();
                  int ☃xx;
                  if (this.o.t.q() == -1) {
                     ☃xx = 0;
                  } else {
                     ☃xx = -1;
                  }

                  this.c(☃xx);
               }

               this.ak = false;
            }
         } else {
            if (this.al > 0) {
               this.al -= 4;
            }

            if (this.al < 0) {
               this.al = 0;
            }
         }

         if (this.aj > 0) {
            this.aj--;
         }

         this.o.B.b();
      }

      this.Y();
      this.W();
      if (this.o.D) {
         this.i = 0;
      } else if (this.i > 0) {
         if (this.ab) {
            this.i -= 4;
            if (this.i < 0) {
               this.i = 0;
            }
         } else {
            if (this.i % 20 == 0) {
               this.a(ow.c, 1.0F);
            }

            this.i--;
         }
      }

      if (this.ab()) {
         this.M();
         this.O *= 0.5F;
      }

      if (this.t < -64.0) {
         this.O();
      }

      if (!this.o.D) {
         this.b(0, this.i > 0);
      }

      this.aa = false;
      this.o.B.b();
   }

   public int L() {
      return 0;
   }

   protected void M() {
      if (!this.ab) {
         this.a(ow.d, 4.0F);
         this.e(15);
      }
   }

   public void e(int var1) {
      int ☃ = ☃ * 20;
      ☃ = acr.a(this, ☃);
      if (this.i < ☃) {
         this.i = ☃;
      }
   }

   public void N() {
      this.i = 0;
   }

   protected void O() {
      this.J();
   }

   public boolean c(double var1, double var3, double var5) {
      aug ☃ = this.aR().c(☃, ☃, ☃);
      return this.b(☃);
   }

   private boolean b(aug var1) {
      return this.o.a(this, ☃).isEmpty() && !this.o.d(☃);
   }

   public void d(double var1, double var3, double var5) {
      if (this.T) {
         this.a(this.aR().c(☃, ☃, ☃));
         this.m();
      } else {
         this.o.B.a("move");
         double ☃ = this.s;
         double ☃x = this.t;
         double ☃xx = this.u;
         if (this.H) {
            this.H = false;
            ☃ *= 0.25;
            ☃ *= 0.05F;
            ☃ *= 0.25;
            this.v = 0.0;
            this.w = 0.0;
            this.x = 0.0;
         }

         double ☃xxx = ☃;
         double ☃xxxx = ☃;
         double ☃xxxxx = ☃;
         boolean ☃xxxxxx = this.C && this.av() && this instanceof wn;
         if (☃xxxxxx) {
            double ☃xxxxxxx;
            for (☃xxxxxxx = 0.05; ☃ != 0.0 && this.o.a(this, this.aR().c(☃, -1.0, 0.0)).isEmpty(); ☃xxx = ☃) {
               if (☃ < ☃xxxxxxx && ☃ >= -☃xxxxxxx) {
                  ☃ = 0.0;
               } else if (☃ > 0.0) {
                  ☃ -= ☃xxxxxxx;
               } else {
                  ☃ += ☃xxxxxxx;
               }
            }

            for (; ☃ != 0.0 && this.o.a(this, this.aR().c(0.0, -1.0, ☃)).isEmpty(); ☃xxxxx = ☃) {
               if (☃ < ☃xxxxxxx && ☃ >= -☃xxxxxxx) {
                  ☃ = 0.0;
               } else if (☃ > 0.0) {
                  ☃ -= ☃xxxxxxx;
               } else {
                  ☃ += ☃xxxxxxx;
               }
            }

            for (; ☃ != 0.0 && ☃ != 0.0 && this.o.a(this, this.aR().c(☃, -1.0, ☃)).isEmpty(); ☃xxxxx = ☃) {
               if (☃ < ☃xxxxxxx && ☃ >= -☃xxxxxxx) {
                  ☃ = 0.0;
               } else if (☃ > 0.0) {
                  ☃ -= ☃xxxxxxx;
               } else {
                  ☃ += ☃xxxxxxx;
               }

               ☃xxx = ☃;
               if (☃ < ☃xxxxxxx && ☃ >= -☃xxxxxxx) {
                  ☃ = 0.0;
               } else if (☃ > 0.0) {
                  ☃ -= ☃xxxxxxx;
               } else {
                  ☃ += ☃xxxxxxx;
               }
            }
         }

         List<aug> ☃xxxxxxx = this.o.a(this, this.aR().a(☃, ☃, ☃));
         aug ☃xxxxxxxx = this.aR();

         for (aug ☃xxxxxxxxx : ☃xxxxxxx) {
            ☃ = ☃xxxxxxxxx.b(this.aR(), ☃);
         }

         this.a(this.aR().c(0.0, ☃, 0.0));
         boolean ☃xxxxxxxxx = this.C || ☃xxxx != ☃ && ☃xxxx < 0.0;

         for (aug ☃xxxxxxxxxx : ☃xxxxxxx) {
            ☃ = ☃xxxxxxxxxx.a(this.aR(), ☃);
         }

         this.a(this.aR().c(☃, 0.0, 0.0));

         for (aug ☃xxxxxxxxxx : ☃xxxxxxx) {
            ☃ = ☃xxxxxxxxxx.c(this.aR(), ☃);
         }

         this.a(this.aR().c(0.0, 0.0, ☃));
         if (this.S > 0.0F && ☃xxxxxxxxx && (☃xxx != ☃ || ☃xxxxx != ☃)) {
            double ☃xxxxxxxxxx = ☃;
            double ☃xxxxxxxxxxx = ☃;
            double ☃xxxxxxxxxxxx = ☃;
            aug ☃xxxxxxxxxxxxx = this.aR();
            this.a(☃xxxxxxxx);
            ☃ = this.S;
            List<aug> ☃xxxxxxxxxxxxxx = this.o.a(this, this.aR().a(☃xxx, ☃, ☃xxxxx));
            aug ☃xxxxxxxxxxxxxxx = this.aR();
            aug ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.a(☃xxx, 0.0, ☃xxxxx);
            double ☃xxxxxxxxxxxxxxxxx = ☃;

            for (aug ☃xxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx.b(☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx);
            }

            ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.c(0.0, ☃xxxxxxxxxxxxxxxxx, 0.0);
            double ☃xxxxxxxxxxxxxxxxxx = ☃xxx;

            for (aug ☃xxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx);
            }

            ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxxx, 0.0, 0.0);
            double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxx;

            for (aug ☃xxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx);
            }

            ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.c(0.0, 0.0, ☃xxxxxxxxxxxxxxxxxxx);
            aug ☃xxxxxxxxxxxxxxxxxxxx = this.aR();
            double ☃xxxxxxxxxxxxxxxxxxxxx = ☃;

            for (aug ☃xxxxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxx.b(☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx);
            }

            ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx.c(0.0, ☃xxxxxxxxxxxxxxxxxxxxx, 0.0);
            double ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxx;

            for (aug ☃xxxxxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx);
            }

            ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxxxxxxx, 0.0, 0.0);
            double ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxx;

            for (aug ☃xxxxxxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx);
            }

            ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx.c(0.0, 0.0, ☃xxxxxxxxxxxxxxxxxxxxxxx);
            double ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxx;
            double ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxx;
            if (☃xxxxxxxxxxxxxxxxxxxxxxxx > ☃xxxxxxxxxxxxxxxxxxxxxxxxx) {
               ☃ = ☃xxxxxxxxxxxxxxxxxx;
               ☃ = ☃xxxxxxxxxxxxxxxxxxx;
               ☃ = -☃xxxxxxxxxxxxxxxxx;
               this.a(☃xxxxxxxxxxxxxxx);
            } else {
               ☃ = ☃xxxxxxxxxxxxxxxxxxxxxx;
               ☃ = ☃xxxxxxxxxxxxxxxxxxxxxxx;
               ☃ = -☃xxxxxxxxxxxxxxxxxxxxx;
               this.a(☃xxxxxxxxxxxxxxxxxxxx);
            }

            for (aug ☃xxxxxxxxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
               ☃ = ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b(this.aR(), ☃);
            }

            this.a(this.aR().c(0.0, ☃, 0.0));
            if (☃xxxxxxxxxx * ☃xxxxxxxxxx + ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx >= ☃ * ☃ + ☃ * ☃) {
               ☃ = ☃xxxxxxxxxx;
               ☃ = ☃xxxxxxxxxxx;
               ☃ = ☃xxxxxxxxxxxx;
               this.a(☃xxxxxxxxxxxxx);
            }
         }

         this.o.B.b();
         this.o.B.a("rest");
         this.m();
         this.D = ☃xxx != ☃ || ☃xxxxx != ☃;
         this.E = ☃xxxx != ☃;
         this.C = this.E && ☃xxxx < 0.0;
         this.F = this.D || this.E;
         int ☃xxxxxxxxxx = ns.c(this.s);
         int ☃xxxxxxxxxxx = ns.c(this.t - 0.2F);
         int ☃xxxxxxxxxxxx = ns.c(this.u);
         cj ☃xxxxxxxxxxxxx = new cj(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx);
         afh ☃xxxxxxxxxxxxxx = this.o.p(☃xxxxxxxxxxxxx).c();
         if (☃xxxxxxxxxxxxxx.t() == arm.a) {
            afh ☃xxxxxxxxxxxxxxx = this.o.p(☃xxxxxxxxxxxxx.b()).c();
            if (☃xxxxxxxxxxxxxxx instanceof agt || ☃xxxxxxxxxxxxxxx instanceof akl || ☃xxxxxxxxxxxxxxx instanceof agu) {
               ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.b();
            }
         }

         this.a(☃, this.C, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx);
         if (☃xxx != ☃) {
            this.v = 0.0;
         }

         if (☃xxxxx != ☃) {
            this.x = 0.0;
         }

         if (☃xxxx != ☃) {
            ☃xxxxxxxxxxxxxx.a(this.o, this);
         }

         if (this.s_() && !☃xxxxxx && this.m == null) {
            double ☃xxxxxxxxxxxxxxx = this.s - ☃;
            double ☃xxxxxxxxxxxxxxxx = this.t - ☃x;
            double ☃xxxxxxxxxxxxxxxxx = this.u - ☃xx;
            if (☃xxxxxxxxxxxxxx != afi.au) {
               ☃xxxxxxxxxxxxxxxx = 0.0;
            }

            if (☃xxxxxxxxxxxxxx != null && this.C) {
               ☃xxxxxxxxxxxxxx.a(this.o, ☃xxxxxxxxxxxxx, this);
            }

            this.M = (float)(this.M + ns.a(☃xxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx) * 0.6);
            this.N = (float)(
               this.N + ns.a(☃xxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx) * 0.6
            );
            if (this.N > this.h && ☃xxxxxxxxxxxxxx.t() != arm.a) {
               this.h = (int)this.N + 1;
               if (this.V()) {
                  float ☃xxxxxxxxxxxxxxxxxx = ns.a(this.v * this.v * 0.2F + this.w * this.w + this.x * this.x * 0.2F) * 0.35F;
                  if (☃xxxxxxxxxxxxxxxxxx > 1.0F) {
                     ☃xxxxxxxxxxxxxxxxxx = 1.0F;
                  }

                  this.a(this.P(), ☃xxxxxxxxxxxxxxxxxx, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
               }

               this.a(☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx);
            }
         }

         try {
            this.Q();
         } catch (Throwable var52) {
            b ☃xxxxxxxxxxxxxxxxxx = b.a(var52, "Checking entity block collision");
            c ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx.a("Entity being checked for collision");
            this.a(☃xxxxxxxxxxxxxxxxxxx);
            throw new e(☃xxxxxxxxxxxxxxxxxx);
         }

         boolean ☃xxxxxxxxxxxxxxxxxx = this.U();
         if (this.o.e(this.aR().d(0.001, 0.001, 0.001))) {
            this.f(1);
            if (!☃xxxxxxxxxxxxxxxxxx) {
               this.i++;
               if (this.i == 0) {
                  this.e(8);
               }
            }
         } else if (this.i <= 0) {
            this.i = -this.X;
         }

         if (☃xxxxxxxxxxxxxxxxxx && this.i > 0) {
            this.a("random.fizz", 0.7F, 1.6F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
            this.i = -this.X;
         }

         this.o.B.b();
      }
   }

   private void m() {
      this.s = (this.aR().a + this.aR().d) / 2.0;
      this.t = this.aR().b;
      this.u = (this.aR().c + this.aR().f) / 2.0;
   }

   protected String P() {
      return "game.neutral.swim";
   }

   protected void Q() {
      cj ☃ = new cj(this.aR().a + 0.001, this.aR().b + 0.001, this.aR().c + 0.001);
      cj ☃x = new cj(this.aR().d - 0.001, this.aR().e - 0.001, this.aR().f - 0.001);
      if (this.o.a(☃, ☃x)) {
         for (int ☃xx = ☃.n(); ☃xx <= ☃x.n(); ☃xx++) {
            for (int ☃xxx = ☃.o(); ☃xxx <= ☃x.o(); ☃xxx++) {
               for (int ☃xxxx = ☃.p(); ☃xxxx <= ☃x.p(); ☃xxxx++) {
                  cj ☃xxxxx = new cj(☃xx, ☃xxx, ☃xxxx);
                  alz ☃xxxxxx = this.o.p(☃xxxxx);

                  try {
                     ☃xxxxxx.c().a(this.o, ☃xxxxx, ☃xxxxxx, this);
                  } catch (Throwable var11) {
                     b ☃xxxxxxx = b.a(var11, "Colliding entity with block");
                     c ☃xxxxxxxx = ☃xxxxxxx.a("Block being collided with");
                     c.a(☃xxxxxxxx, ☃xxxxx, ☃xxxxxx);
                     throw new e(☃xxxxxxx);
                  }
               }
            }
         }
      }
   }

   protected void a(cj var1, afh var2) {
      afh.b ☃ = ☃.H;
      if (this.o.p(☃.a()).c() == afi.aH) {
         ☃ = afi.aH.H;
         this.a(☃.c(), ☃.d() * 0.15F, ☃.e());
      } else if (!☃.t().d()) {
         this.a(☃.c(), ☃.d() * 0.15F, ☃.e());
      }
   }

   public void a(String var1, float var2, float var3) {
      if (!this.R()) {
         this.o.a(this, ☃, ☃, ☃);
      }
   }

   public boolean R() {
      return this.ac.a(4) == 1;
   }

   public void b(boolean var1) {
      this.ac.b(4, Byte.valueOf((byte)(☃ ? 1 : 0)));
   }

   protected boolean s_() {
      return true;
   }

   protected void a(double var1, boolean var3, afh var4, cj var5) {
      if (☃) {
         if (this.O > 0.0F) {
            if (☃ != null) {
               ☃.a(this.o, ☃, this, this.O);
            } else {
               this.e(this.O, 1.0F);
            }

            this.O = 0.0F;
         }
      } else if (☃ < 0.0) {
         this.O = (float)(this.O - ☃);
      }
   }

   public aug S() {
      return null;
   }

   protected void f(int var1) {
      if (!this.ab) {
         this.a(ow.a, (float)☃);
      }
   }

   public final boolean T() {
      return this.ab;
   }

   public void e(float var1, float var2) {
      if (this.l != null) {
         this.l.e(☃, ☃);
      }
   }

   public boolean U() {
      return this.Y || this.o.C(new cj(this.s, this.t, this.u)) || this.o.C(new cj(this.s, this.t + this.K, this.u));
   }

   public boolean V() {
      return this.Y;
   }

   public boolean W() {
      if (this.o.a(this.aR().b(0.0, -0.4F, 0.0).d(0.001, 0.001, 0.001), arm.h, this)) {
         if (!this.Y && !this.aa) {
            this.X();
         }

         this.O = 0.0F;
         this.Y = true;
         this.i = 0;
      } else {
         this.Y = false;
      }

      return this.Y;
   }

   protected void X() {
      float ☃ = ns.a(this.v * this.v * 0.2F + this.w * this.w + this.x * this.x * 0.2F) * 0.2F;
      if (☃ > 1.0F) {
         ☃ = 1.0F;
      }

      this.a(this.aa(), ☃, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
      float ☃x = ns.c(this.aR().b);

      for (int ☃xx = 0; ☃xx < 1.0F + this.J * 20.0F; ☃xx++) {
         float ☃xxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         float ☃xxxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         this.o.a(cy.e, this.s + ☃xxx, ☃x + 1.0F, this.u + ☃xxxx, this.v, this.w - this.V.nextFloat() * 0.2F, this.x);
      }

      for (int ☃xx = 0; ☃xx < 1.0F + this.J * 20.0F; ☃xx++) {
         float ☃xxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         float ☃xxxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         this.o.a(cy.f, this.s + ☃xxx, ☃x + 1.0F, this.u + ☃xxxx, this.v, this.w, this.x);
      }
   }

   public void Y() {
      if (this.aw() && !this.V()) {
         this.Z();
      }
   }

   protected void Z() {
      int ☃ = ns.c(this.s);
      int ☃x = ns.c(this.t - 0.2F);
      int ☃xx = ns.c(this.u);
      cj ☃xxx = new cj(☃, ☃x, ☃xx);
      alz ☃xxxx = this.o.p(☃xxx);
      afh ☃xxxxx = ☃xxxx.c();
      if (☃xxxxx.b() != -1) {
         this.o
            .a(
               cy.L,
               this.s + (this.V.nextFloat() - 0.5) * this.J,
               this.aR().b + 0.1,
               this.u + (this.V.nextFloat() - 0.5) * this.J,
               -this.v * 4.0,
               1.5,
               -this.x * 4.0,
               afh.f(☃xxxx)
            );
      }
   }

   protected String aa() {
      return "game.neutral.swim.splash";
   }

   public boolean a(arm var1) {
      double ☃ = this.t + this.aS();
      cj ☃x = new cj(this.s, ☃, this.u);
      alz ☃xx = this.o.p(☃x);
      afh ☃xxx = ☃xx.c();
      if (☃xxx.t() == ☃) {
         float ☃xxxx = ahv.b(☃xx.c().c(☃xx)) - 0.11111111F;
         float ☃xxxxx = ☃x.o() + 1 - ☃xxxx;
         boolean ☃xxxxxx = ☃ < ☃xxxxx;
         return !☃xxxxxx && this instanceof wn ? false : ☃xxxxxx;
      } else {
         return false;
      }
   }

   public boolean ab() {
      return this.o.a(this.aR().b(-0.1F, -0.4F, -0.1F), arm.i);
   }

   public void a(float var1, float var2, float var3) {
      float ☃ = ☃ * ☃ + ☃ * ☃;
      if (!(☃ < 1.0E-4F)) {
         ☃ = ns.c(☃);
         if (☃ < 1.0F) {
            ☃ = 1.0F;
         }

         ☃ = ☃ / ☃;
         ☃ *= ☃;
         ☃ *= ☃;
         float ☃x = ns.a(this.y * (float) Math.PI / 180.0F);
         float ☃xx = ns.b(this.y * (float) Math.PI / 180.0F);
         this.v += ☃ * ☃xx - ☃ * ☃x;
         this.x += ☃ * ☃xx + ☃ * ☃x;
      }
   }

   public int b(float var1) {
      cj ☃ = new cj(this.s, this.t + this.aS(), this.u);
      return this.o.e(☃) ? this.o.b(☃, 0) : 0;
   }

   public float c(float var1) {
      cj ☃ = new cj(this.s, this.t + this.aS(), this.u);
      return this.o.e(☃) ? this.o.o(☃) : 0.0F;
   }

   public void a(adm var1) {
      this.o = ☃;
   }

   public void a(double var1, double var3, double var5, float var7, float var8) {
      this.p = this.s = ☃;
      this.q = this.t = ☃;
      this.r = this.u = ☃;
      this.A = this.y = ☃;
      this.B = this.z = ☃;
      double ☃ = this.A - ☃;
      if (☃ < -180.0) {
         this.A += 360.0F;
      }

      if (☃ >= 180.0) {
         this.A -= 360.0F;
      }

      this.b(this.s, this.t, this.u);
      this.b(☃, ☃);
   }

   public void a(cj var1, float var2, float var3) {
      this.b(☃.n() + 0.5, ☃.o(), ☃.p() + 0.5, ☃, ☃);
   }

   public void b(double var1, double var3, double var5, float var7, float var8) {
      this.P = this.p = this.s = ☃;
      this.Q = this.q = this.t = ☃;
      this.R = this.r = this.u = ☃;
      this.y = ☃;
      this.z = ☃;
      this.b(this.s, this.t, this.u);
   }

   public float g(pk var1) {
      float ☃ = (float)(this.s - ☃.s);
      float ☃x = (float)(this.t - ☃.t);
      float ☃xx = (float)(this.u - ☃.u);
      return ns.c(☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx);
   }

   public double e(double var1, double var3, double var5) {
      double ☃ = this.s - ☃;
      double ☃x = this.t - ☃;
      double ☃xx = this.u - ☃;
      return ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
   }

   public double b(cj var1) {
      return ☃.c(this.s, this.t, this.u);
   }

   public double c(cj var1) {
      return ☃.d(this.s, this.t, this.u);
   }

   public double f(double var1, double var3, double var5) {
      double ☃ = this.s - ☃;
      double ☃x = this.t - ☃;
      double ☃xx = this.u - ☃;
      return ns.a(☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx);
   }

   public double h(pk var1) {
      double ☃ = this.s - ☃.s;
      double ☃x = this.t - ☃.t;
      double ☃xx = this.u - ☃.u;
      return ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
   }

   public void d(wn var1) {
   }

   public void i(pk var1) {
      if (☃.l != this && ☃.m != this) {
         if (!☃.T && !this.T) {
            double ☃ = ☃.s - this.s;
            double ☃x = ☃.u - this.u;
            double ☃xx = ns.a(☃, ☃x);
            if (☃xx >= 0.01F) {
               ☃xx = ns.a(☃xx);
               ☃ /= ☃xx;
               ☃x /= ☃xx;
               double ☃xxx = 1.0 / ☃xx;
               if (☃xxx > 1.0) {
                  ☃xxx = 1.0;
               }

               ☃ *= ☃xxx;
               ☃x *= ☃xxx;
               ☃ *= 0.05F;
               ☃x *= 0.05F;
               ☃ *= 1.0F - this.U;
               ☃x *= 1.0F - this.U;
               if (this.l == null) {
                  this.g(-☃, 0.0, -☃x);
               }

               if (☃.l == null) {
                  ☃.g(☃, 0.0, ☃x);
               }
            }
         }
      }
   }

   public void g(double var1, double var3, double var5) {
      this.v += ☃;
      this.w += ☃;
      this.x += ☃;
      this.ai = true;
   }

   protected void ac() {
      this.G = true;
   }

   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else {
         this.ac();
         return false;
      }
   }

   public aui d(float var1) {
      if (☃ == 1.0F) {
         return this.f(this.z, this.y);
      } else {
         float ☃ = this.B + (this.z - this.B) * ☃;
         float ☃x = this.A + (this.y - this.A) * ☃;
         return this.f(☃, ☃x);
      }
   }

   protected final aui f(float var1, float var2) {
      float ☃ = ns.b(-☃ * (float) (Math.PI / 180.0) - (float) Math.PI);
      float ☃x = ns.a(-☃ * (float) (Math.PI / 180.0) - (float) Math.PI);
      float ☃xx = -ns.b(-☃ * (float) (Math.PI / 180.0));
      float ☃xxx = ns.a(-☃ * (float) (Math.PI / 180.0));
      return new aui(☃x * ☃xx, ☃xxx, ☃ * ☃xx);
   }

   public aui e(float var1) {
      if (☃ == 1.0F) {
         return new aui(this.s, this.t + this.aS(), this.u);
      } else {
         double ☃ = this.p + (this.s - this.p) * ☃;
         double ☃x = this.q + (this.t - this.q) * ☃ + this.aS();
         double ☃xx = this.r + (this.u - this.r) * ☃;
         return new aui(☃, ☃x, ☃xx);
      }
   }

   public auh a(double var1, float var3) {
      aui ☃ = this.e(☃);
      aui ☃x = this.d(☃);
      aui ☃xx = ☃.b(☃x.a * ☃, ☃x.b * ☃, ☃x.c * ☃);
      return this.o.a(☃, ☃xx, false, false, true);
   }

   public boolean ad() {
      return false;
   }

   public boolean ae() {
      return false;
   }

   public void b(pk var1, int var2) {
   }

   public boolean h(double var1, double var3, double var5) {
      double ☃ = this.s - ☃;
      double ☃x = this.t - ☃;
      double ☃xx = this.u - ☃;
      double ☃xxx = ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
      return this.a(☃xxx);
   }

   public boolean a(double var1) {
      double ☃ = this.aR().a();
      if (Double.isNaN(☃)) {
         ☃ = 1.0;
      }

      ☃ *= 64.0 * this.j;
      return ☃ < ☃ * ☃;
   }

   public boolean c(dn var1) {
      String ☃ = this.ag();
      if (!this.I && ☃ != null) {
         ☃.a("id", ☃);
         this.e(☃);
         return true;
      } else {
         return false;
      }
   }

   public boolean d(dn var1) {
      String ☃ = this.ag();
      if (!this.I && ☃ != null && this.l == null) {
         ☃.a("id", ☃);
         this.e(☃);
         return true;
      } else {
         return false;
      }
   }

   public void e(dn var1) {
      try {
         ☃.a("Pos", this.a(this.s, this.t, this.u));
         ☃.a("Motion", this.a(this.v, this.w, this.x));
         ☃.a("Rotation", this.a(this.y, this.z));
         ☃.a("FallDistance", this.O);
         ☃.a("Fire", (short)this.i);
         ☃.a("Air", (short)this.az());
         ☃.a("OnGround", this.C);
         ☃.a("Dimension", this.am);
         ☃.a("Invulnerable", this.at);
         ☃.a("PortalCooldown", this.aj);
         ☃.a("UUIDMost", this.aK().getMostSignificantBits());
         ☃.a("UUIDLeast", this.aK().getLeastSignificantBits());
         if (this.aM() != null && this.aM().length() > 0) {
            ☃.a("CustomName", this.aM());
            ☃.a("CustomNameVisible", this.aN());
         }

         this.au.b(☃);
         if (this.R()) {
            ☃.a("Silent", this.R());
         }

         this.b(☃);
         if (this.m != null) {
            dn ☃ = new dn();
            if (this.m.c(☃)) {
               ☃.a("Riding", ☃);
            }
         }
      } catch (Throwable var5) {
         b ☃ = b.a(var5, "Saving entity NBT");
         c ☃x = ☃.a("Entity being saved");
         this.a(☃x);
         throw new e(☃);
      }
   }

   public void f(dn var1) {
      try {
         du ☃ = ☃.c("Pos", 6);
         du ☃x = ☃.c("Motion", 6);
         du ☃xx = ☃.c("Rotation", 5);
         this.v = ☃x.d(0);
         this.w = ☃x.d(1);
         this.x = ☃x.d(2);
         if (Math.abs(this.v) > 10.0) {
            this.v = 0.0;
         }

         if (Math.abs(this.w) > 10.0) {
            this.w = 0.0;
         }

         if (Math.abs(this.x) > 10.0) {
            this.x = 0.0;
         }

         this.p = this.P = this.s = ☃.d(0);
         this.q = this.Q = this.t = ☃.d(1);
         this.r = this.R = this.u = ☃.d(2);
         this.A = this.y = ☃xx.e(0);
         this.B = this.z = ☃xx.e(1);
         this.f(this.y);
         this.g(this.y);
         this.O = ☃.h("FallDistance");
         this.i = ☃.e("Fire");
         this.h(☃.e("Air"));
         this.C = ☃.n("OnGround");
         this.am = ☃.f("Dimension");
         this.at = ☃.n("Invulnerable");
         this.aj = ☃.f("PortalCooldown");
         if (☃.b("UUIDMost", 4) && ☃.b("UUIDLeast", 4)) {
            this.aq = new UUID(☃.g("UUIDMost"), ☃.g("UUIDLeast"));
         } else if (☃.b("UUID", 8)) {
            this.aq = UUID.fromString(☃.j("UUID"));
         }

         this.b(this.s, this.t, this.u);
         this.b(this.y, this.z);
         if (☃.b("CustomName", 8) && ☃.j("CustomName").length() > 0) {
            this.a(☃.j("CustomName"));
         }

         this.g(☃.n("CustomNameVisible"));
         this.au.a(☃);
         this.b(☃.n("Silent"));
         this.a(☃);
         if (this.af()) {
            this.b(this.s, this.t, this.u);
         }
      } catch (Throwable var5) {
         b ☃xxx = b.a(var5, "Loading entity NBT");
         c ☃xxxx = ☃xxx.a("Entity being loaded");
         this.a(☃xxxx);
         throw new e(☃xxx);
      }
   }

   protected boolean af() {
      return true;
   }

   protected final String ag() {
      return pm.b(this);
   }

   protected abstract void a(dn var1);

   protected abstract void b(dn var1);

   public void ah() {
   }

   protected du a(double... var1) {
      du ☃ = new du();

      for (double ☃x : ☃) {
         ☃.a(new dp(☃x));
      }

      return ☃;
   }

   protected du a(float... var1) {
      du ☃ = new du();

      for (float ☃x : ☃) {
         ☃.a(new dr(☃x));
      }

      return ☃;
   }

   public uz a(zw var1, int var2) {
      return this.a(☃, ☃, 0.0F);
   }

   public uz a(zw var1, int var2, float var3) {
      return this.a(new zx(☃, ☃, 0), ☃);
   }

   public uz a(zx var1, float var2) {
      if (☃.b != 0 && ☃.b() != null) {
         uz ☃ = new uz(this.o, this.s, this.t + ☃, this.u, ☃);
         ☃.p();
         this.o.d(☃);
         return ☃;
      } else {
         return null;
      }
   }

   public boolean ai() {
      return !this.I;
   }

   public boolean aj() {
      if (this.T) {
         return false;
      } else {
         cj.a ☃ = new cj.a(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

         for (int ☃x = 0; ☃x < 8; ☃x++) {
            int ☃xx = ns.c(this.t + ((☃x >> 0) % 2 - 0.5F) * 0.1F + this.aS());
            int ☃xxx = ns.c(this.s + ((☃x >> 1) % 2 - 0.5F) * this.J * 0.8F);
            int ☃xxxx = ns.c(this.u + ((☃x >> 2) % 2 - 0.5F) * this.J * 0.8F);
            if (☃.n() != ☃xxx || ☃.o() != ☃xx || ☃.p() != ☃xxxx) {
               ☃.c(☃xxx, ☃xx, ☃xxxx);
               if (this.o.p(☃).c().w()) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean e(wn var1) {
      return false;
   }

   public aug j(pk var1) {
      return null;
   }

   public void ak() {
      if (this.m.I) {
         this.m = null;
      } else {
         this.v = 0.0;
         this.w = 0.0;
         this.x = 0.0;
         this.t_();
         if (this.m != null) {
            this.m.al();
            this.as = this.as + (this.m.y - this.m.A);
            this.ar = this.ar + (this.m.z - this.m.B);

            while (this.as >= 180.0) {
               this.as -= 360.0;
            }

            while (this.as < -180.0) {
               this.as += 360.0;
            }

            while (this.ar >= 180.0) {
               this.ar -= 360.0;
            }

            while (this.ar < -180.0) {
               this.ar += 360.0;
            }

            double ☃ = this.as * 0.5;
            double ☃x = this.ar * 0.5;
            float ☃xx = 10.0F;
            if (☃ > ☃xx) {
               ☃ = ☃xx;
            }

            if (☃ < -☃xx) {
               ☃ = -☃xx;
            }

            if (☃x > ☃xx) {
               ☃x = ☃xx;
            }

            if (☃x < -☃xx) {
               ☃x = -☃xx;
            }

            this.as -= ☃;
            this.ar -= ☃x;
         }
      }
   }

   public void al() {
      if (this.l != null) {
         this.l.b(this.s, this.t + this.an() + this.l.am(), this.u);
      }
   }

   public double am() {
      return 0.0;
   }

   public double an() {
      return this.K * 0.75;
   }

   public void a(pk var1) {
      this.ar = 0.0;
      this.as = 0.0;
      if (☃ == null) {
         if (this.m != null) {
            this.b(this.m.s, this.m.aR().b + this.m.K, this.m.u, this.y, this.z);
            this.m.l = null;
         }

         this.m = null;
      } else {
         if (this.m != null) {
            this.m.l = null;
         }

         if (☃ != null) {
            for (pk ☃ = ☃.m; ☃ != null; ☃ = ☃.m) {
               if (☃ == this) {
                  return;
               }
            }
         }

         this.m = ☃;
         ☃.l = this;
      }
   }

   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.b(☃, ☃, ☃);
      this.b(☃, ☃);
      List<aug> ☃ = this.o.a(this, this.aR().d(0.03125, 0.0, 0.03125));
      if (!☃.isEmpty()) {
         double ☃x = 0.0;

         for (aug ☃xx : ☃) {
            if (☃xx.e > ☃x) {
               ☃x = ☃xx.e;
            }
         }

         ☃ += ☃x - this.aR().b;
         this.b(☃, ☃, ☃);
      }
   }

   public float ao() {
      return 0.1F;
   }

   public aui ap() {
      return null;
   }

   public void d(cj var1) {
      if (this.aj > 0) {
         this.aj = this.aq();
      } else {
         if (!this.o.D && !☃.equals(this.an)) {
            this.an = ☃;
            amd.b ☃ = afi.aY.f(this.o, ☃);
            double ☃x = ☃.b().k() == cq.a.a ? ☃.a().p() : ☃.a().n();
            double ☃xx = ☃.b().k() == cq.a.a ? this.u : this.s;
            ☃xx = Math.abs(ns.c(☃xx - (☃.b().e().c() == cq.b.b ? 1 : 0), ☃x, ☃x - ☃.d()));
            double ☃xxx = ns.c(this.t - 1.0, (double)☃.a().o(), (double)(☃.a().o() - ☃.e()));
            this.ao = new aui(☃xx, ☃xxx, 0.0);
            this.ap = ☃.b();
         }

         this.ak = true;
      }
   }

   public int aq() {
      return 300;
   }

   public void i(double var1, double var3, double var5) {
      this.v = ☃;
      this.w = ☃;
      this.x = ☃;
   }

   public void a(byte var1) {
   }

   public void ar() {
   }

   public zx[] as() {
      return null;
   }

   public void c(int var1, zx var2) {
   }

   public boolean at() {
      boolean ☃ = this.o != null && this.o.D;
      return !this.ab && (this.i > 0 || ☃ && this.g(0));
   }

   public boolean au() {
      return this.m != null;
   }

   public boolean av() {
      return this.g(1);
   }

   public void c(boolean var1) {
      this.b(1, ☃);
   }

   public boolean aw() {
      return this.g(3);
   }

   public void d(boolean var1) {
      this.b(3, ☃);
   }

   public boolean ax() {
      return this.g(5);
   }

   public boolean f(wn var1) {
      return ☃.v() ? false : this.ax();
   }

   public void e(boolean var1) {
      this.b(5, ☃);
   }

   public boolean ay() {
      return this.g(4);
   }

   public void f(boolean var1) {
      this.b(4, ☃);
   }

   protected boolean g(int var1) {
      return (this.ac.a(0) & 1 << ☃) != 0;
   }

   protected void b(int var1, boolean var2) {
      byte ☃ = this.ac.a(0);
      if (☃) {
         this.ac.b(0, (byte)(☃ | 1 << ☃));
      } else {
         this.ac.b(0, (byte)(☃ & ~(1 << ☃)));
      }
   }

   public int az() {
      return this.ac.b(1);
   }

   public void h(int var1) {
      this.ac.b(1, (short)☃);
   }

   public void a(uv var1) {
      this.a(ow.b, 5.0F);
      this.i++;
      if (this.i == 0) {
         this.e(8);
      }
   }

   public void a(pr var1) {
   }

   protected boolean j(double var1, double var3, double var5) {
      cj ☃ = new cj(☃, ☃, ☃);
      double ☃x = ☃ - ☃.n();
      double ☃xx = ☃ - ☃.o();
      double ☃xxx = ☃ - ☃.p();
      List<aug> ☃xxxx = this.o.a(this.aR());
      if (☃xxxx.isEmpty() && !this.o.u(☃)) {
         return false;
      } else {
         int ☃xxxxx = 3;
         double ☃xxxxxx = 9999.0;
         if (!this.o.u(☃.e()) && ☃x < ☃xxxxxx) {
            ☃xxxxxx = ☃x;
            ☃xxxxx = 0;
         }

         if (!this.o.u(☃.f()) && 1.0 - ☃x < ☃xxxxxx) {
            ☃xxxxxx = 1.0 - ☃x;
            ☃xxxxx = 1;
         }

         if (!this.o.u(☃.a()) && 1.0 - ☃xx < ☃xxxxxx) {
            ☃xxxxxx = 1.0 - ☃xx;
            ☃xxxxx = 3;
         }

         if (!this.o.u(☃.c()) && ☃xxx < ☃xxxxxx) {
            ☃xxxxxx = ☃xxx;
            ☃xxxxx = 4;
         }

         if (!this.o.u(☃.d()) && 1.0 - ☃xxx < ☃xxxxxx) {
            ☃xxxxxx = 1.0 - ☃xxx;
            ☃xxxxx = 5;
         }

         float ☃xxxxxxx = this.V.nextFloat() * 0.2F + 0.1F;
         if (☃xxxxx == 0) {
            this.v = -☃xxxxxxx;
         }

         if (☃xxxxx == 1) {
            this.v = ☃xxxxxxx;
         }

         if (☃xxxxx == 3) {
            this.w = ☃xxxxxxx;
         }

         if (☃xxxxx == 4) {
            this.x = -☃xxxxxxx;
         }

         if (☃xxxxx == 5) {
            this.x = ☃xxxxxxx;
         }

         return true;
      }
   }

   public void aA() {
      this.H = true;
      this.O = 0.0F;
   }

   @Override
   public String e_() {
      if (this.l_()) {
         return this.aM();
      } else {
         String ☃ = pm.b(this);
         if (☃ == null) {
            ☃ = "generic";
         }

         return di.a("entity." + ☃ + ".name");
      }
   }

   public pk[] aB() {
      return null;
   }

   public boolean k(pk var1) {
      return this == ☃;
   }

   public float aC() {
      return 0.0F;
   }

   public void f(float var1) {
   }

   public void g(float var1) {
   }

   public boolean aD() {
      return true;
   }

   public boolean l(pk var1) {
      return false;
   }

   @Override
   public String toString() {
      return String.format(
         "%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f]",
         this.getClass().getSimpleName(),
         this.e_(),
         this.c,
         this.o == null ? "~NULL~" : this.o.P().k(),
         this.s,
         this.t,
         this.u
      );
   }

   public boolean b(ow var1) {
      return this.at && ☃ != ow.j && !☃.u();
   }

   public void m(pk var1) {
      this.b(☃.s, ☃.t, ☃.u, ☃.y, ☃.z);
   }

   public void n(pk var1) {
      dn ☃ = new dn();
      ☃.e(☃);
      this.f(☃);
      this.aj = ☃.aj;
      this.an = ☃.an;
      this.ao = ☃.ao;
      this.ap = ☃.ap;
   }

   public void c(int var1) {
      if (!this.o.D && !this.I) {
         this.o.B.a("changeDimension");
         MinecraftServer ☃ = MinecraftServer.N();
         int ☃x = this.am;
         le ☃xx = ☃.a(☃x);
         le ☃xxx = ☃.a(☃);
         this.am = ☃;
         if (☃x == 1 && ☃ == 1) {
            ☃xxx = ☃.a(0);
            this.am = 0;
         }

         this.o.e(this);
         this.I = false;
         this.o.B.a("reposition");
         ☃.ap().a(this, ☃x, ☃xx, ☃xxx);
         this.o.B.c("reloading");
         pk ☃xxxx = pm.a(pm.b(this), ☃xxx);
         if (☃xxxx != null) {
            ☃xxxx.n(this);
            if (☃x == 1 && ☃ == 1) {
               cj ☃xxxxx = this.o.r(☃xxx.M());
               ☃xxxx.a(☃xxxxx, ☃xxxx.y, ☃xxxx.z);
            }

            ☃xxx.d(☃xxxx);
         }

         this.I = true;
         this.o.B.b();
         ☃xx.j();
         ☃xxx.j();
         this.o.B.b();
      }
   }

   public float a(adi var1, adm var2, cj var3, alz var4) {
      return ☃.c().a(this);
   }

   public boolean a(adi var1, adm var2, cj var3, alz var4, float var5) {
      return true;
   }

   public int aE() {
      return 3;
   }

   public aui aG() {
      return this.ao;
   }

   public cq aH() {
      return this.ap;
   }

   public boolean aI() {
      return false;
   }

   public void a(c var1) {
      ☃.a("Entity Type", new Callable<String>() {
         public String a() throws Exception {
            return pm.b(pk.this) + " (" + pk.this.getClass().getCanonicalName() + ")";
         }
      });
      ☃.a("Entity ID", this.c);
      ☃.a("Entity Name", new Callable<String>() {
         public String a() throws Exception {
            return pk.this.e_();
         }
      });
      ☃.a("Entity's Exact location", String.format("%.2f, %.2f, %.2f", this.s, this.t, this.u));
      ☃.a("Entity's Block location", c.a(ns.c(this.s), ns.c(this.t), ns.c(this.u)));
      ☃.a("Entity's Momentum", String.format("%.2f, %.2f, %.2f", this.v, this.w, this.x));
      ☃.a("Entity's Rider", new Callable<String>() {
         public String a() throws Exception {
            return pk.this.l.toString();
         }
      });
      ☃.a("Entity's Vehicle", new Callable<String>() {
         public String a() throws Exception {
            return pk.this.m.toString();
         }
      });
   }

   public boolean aJ() {
      return this.at();
   }

   public UUID aK() {
      return this.aq;
   }

   public boolean aL() {
      return true;
   }

   @Override
   public eu f_() {
      fa ☃ = new fa(this.e_());
      ☃.b().a(this.aQ());
      ☃.b().a(this.aK().toString());
      return ☃;
   }

   public void a(String var1) {
      this.ac.b(2, ☃);
   }

   public String aM() {
      return this.ac.e(2);
   }

   public boolean l_() {
      return this.ac.e(2).length() > 0;
   }

   public void g(boolean var1) {
      this.ac.b(3, Byte.valueOf((byte)(☃ ? 1 : 0)));
   }

   public boolean aN() {
      return this.ac.a(3) == 1;
   }

   public void a(double var1, double var3, double var5) {
      this.b(☃, ☃, ☃, this.y, this.z);
   }

   public boolean aO() {
      return this.aN();
   }

   public void i(int var1) {
   }

   public cq aP() {
      return cq.b(ns.c(this.y * 4.0F / 360.0F + 0.5) & 3);
   }

   protected ew aQ() {
      dn ☃ = new dn();
      String ☃x = pm.b(this);
      ☃.a("id", this.aK().toString());
      if (☃x != null) {
         ☃.a("type", ☃x);
      }

      ☃.a("name", this.e_());
      return new ew(ew.a.d, new fa(☃.toString()));
   }

   public boolean a(lf var1) {
      return true;
   }

   public aug aR() {
      return this.f;
   }

   public void a(aug var1) {
      this.f = ☃;
   }

   public float aS() {
      return this.K * 0.85F;
   }

   public boolean aT() {
      return this.g;
   }

   public void h(boolean var1) {
      this.g = ☃;
   }

   public boolean d(int var1, zx var2) {
      return false;
   }

   @Override
   public void a(eu var1) {
   }

   @Override
   public boolean a(int var1, String var2) {
      return true;
   }

   @Override
   public cj c() {
      return new cj(this.s, this.t + 0.5, this.u);
   }

   @Override
   public aui d() {
      return new aui(this.s, this.t, this.u);
   }

   @Override
   public adm e() {
      return this.o;
   }

   @Override
   public pk f() {
      return this;
   }

   @Override
   public boolean u_() {
      return false;
   }

   @Override
   public void a(n.a var1, int var2) {
      this.au.a(this, ☃, ☃);
   }

   public n aU() {
      return this.au;
   }

   public void o(pk var1) {
      this.au.a(☃.aU());
   }

   public dn aV() {
      return null;
   }

   public void g(dn var1) {
   }

   public boolean a(wn var1, aui var2) {
      return false;
   }

   public boolean aW() {
      return false;
   }

   protected void a(pr var1, pk var2) {
      if (☃ instanceof pr) {
         ack.a((pr)☃, ☃);
      }

      ack.b(☃, ☃);
   }
}
