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
      this.c = snowman;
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
      this.o = snowman;
      this.b(0.0, 0.0, 0.0);
      if (snowman != null) {
         this.am = snowman.t.q();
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
      return snowman instanceof pk ? ((pk)snowman).c == this.c : false;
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
      if (snowman != this.J || snowman != this.K) {
         float snowman = this.J;
         this.J = snowman;
         this.K = snowman;
         this.a(new aug(this.aR().a, this.aR().b, this.aR().c, this.aR().a + this.J, this.aR().b + this.K, this.aR().c + this.J));
         if (this.J > snowman && !this.aa && !this.o.D) {
            this.d(snowman - this.J, 0.0, snowman - this.J);
         }
      }
   }

   protected void b(float var1, float var2) {
      this.y = snowman % 360.0F;
      this.z = snowman % 360.0F;
   }

   public void b(double var1, double var3, double var5) {
      this.s = snowman;
      this.t = snowman;
      this.u = snowman;
      float snowman = this.J / 2.0F;
      float snowmanx = this.K;
      this.a(new aug(snowman - snowman, snowman, snowman - snowman, snowman + snowman, snowman + snowmanx, snowman + snowman));
   }

   public void c(float var1, float var2) {
      float snowman = this.z;
      float snowmanx = this.y;
      this.y = (float)(this.y + snowman * 0.15);
      this.z = (float)(this.z - snowman * 0.15);
      this.z = ns.a(this.z, -90.0F, 90.0F);
      this.B = this.B + (this.z - snowman);
      this.A = this.A + (this.y - snowmanx);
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
         MinecraftServer snowman = ((le)this.o).r();
         int snowmanx = this.L();
         if (this.ak) {
            if (snowman.C()) {
               if (this.m == null && this.al++ >= snowmanx) {
                  this.al = snowmanx;
                  this.aj = this.aq();
                  int snowmanxx;
                  if (this.o.t.q() == -1) {
                     snowmanxx = 0;
                  } else {
                     snowmanxx = -1;
                  }

                  this.c(snowmanxx);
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
      int snowman = snowman * 20;
      snowman = acr.a(this, snowman);
      if (this.i < snowman) {
         this.i = snowman;
      }
   }

   public void N() {
      this.i = 0;
   }

   protected void O() {
      this.J();
   }

   public boolean c(double var1, double var3, double var5) {
      aug snowman = this.aR().c(snowman, snowman, snowman);
      return this.b(snowman);
   }

   private boolean b(aug var1) {
      return this.o.a(this, snowman).isEmpty() && !this.o.d(snowman);
   }

   public void d(double var1, double var3, double var5) {
      if (this.T) {
         this.a(this.aR().c(snowman, snowman, snowman));
         this.m();
      } else {
         this.o.B.a("move");
         double snowman = this.s;
         double snowmanx = this.t;
         double snowmanxx = this.u;
         if (this.H) {
            this.H = false;
            snowman *= 0.25;
            snowman *= 0.05F;
            snowman *= 0.25;
            this.v = 0.0;
            this.w = 0.0;
            this.x = 0.0;
         }

         double snowmanxxx = snowman;
         double snowmanxxxx = snowman;
         double snowmanxxxxx = snowman;
         boolean snowmanxxxxxx = this.C && this.av() && this instanceof wn;
         if (snowmanxxxxxx) {
            double snowmanxxxxxxx;
            for (snowmanxxxxxxx = 0.05; snowman != 0.0 && this.o.a(this, this.aR().c(snowman, -1.0, 0.0)).isEmpty(); snowmanxxx = snowman) {
               if (snowman < snowmanxxxxxxx && snowman >= -snowmanxxxxxxx) {
                  snowman = 0.0;
               } else if (snowman > 0.0) {
                  snowman -= snowmanxxxxxxx;
               } else {
                  snowman += snowmanxxxxxxx;
               }
            }

            for (; snowman != 0.0 && this.o.a(this, this.aR().c(0.0, -1.0, snowman)).isEmpty(); snowmanxxxxx = snowman) {
               if (snowman < snowmanxxxxxxx && snowman >= -snowmanxxxxxxx) {
                  snowman = 0.0;
               } else if (snowman > 0.0) {
                  snowman -= snowmanxxxxxxx;
               } else {
                  snowman += snowmanxxxxxxx;
               }
            }

            for (; snowman != 0.0 && snowman != 0.0 && this.o.a(this, this.aR().c(snowman, -1.0, snowman)).isEmpty(); snowmanxxxxx = snowman) {
               if (snowman < snowmanxxxxxxx && snowman >= -snowmanxxxxxxx) {
                  snowman = 0.0;
               } else if (snowman > 0.0) {
                  snowman -= snowmanxxxxxxx;
               } else {
                  snowman += snowmanxxxxxxx;
               }

               snowmanxxx = snowman;
               if (snowman < snowmanxxxxxxx && snowman >= -snowmanxxxxxxx) {
                  snowman = 0.0;
               } else if (snowman > 0.0) {
                  snowman -= snowmanxxxxxxx;
               } else {
                  snowman += snowmanxxxxxxx;
               }
            }
         }

         List<aug> snowmanxxxxxxx = this.o.a(this, this.aR().a(snowman, snowman, snowman));
         aug snowmanxxxxxxxx = this.aR();

         for (aug snowmanxxxxxxxxx : snowmanxxxxxxx) {
            snowman = snowmanxxxxxxxxx.b(this.aR(), snowman);
         }

         this.a(this.aR().c(0.0, snowman, 0.0));
         boolean snowmanxxxxxxxxx = this.C || snowmanxxxx != snowman && snowmanxxxx < 0.0;

         for (aug snowmanxxxxxxxxxx : snowmanxxxxxxx) {
            snowman = snowmanxxxxxxxxxx.a(this.aR(), snowman);
         }

         this.a(this.aR().c(snowman, 0.0, 0.0));

         for (aug snowmanxxxxxxxxxx : snowmanxxxxxxx) {
            snowman = snowmanxxxxxxxxxx.c(this.aR(), snowman);
         }

         this.a(this.aR().c(0.0, 0.0, snowman));
         if (this.S > 0.0F && snowmanxxxxxxxxx && (snowmanxxx != snowman || snowmanxxxxx != snowman)) {
            double snowmanxxxxxxxxxx = snowman;
            double snowmanxxxxxxxxxxx = snowman;
            double snowmanxxxxxxxxxxxx = snowman;
            aug snowmanxxxxxxxxxxxxx = this.aR();
            this.a(snowmanxxxxxxxx);
            snowman = this.S;
            List<aug> snowmanxxxxxxxxxxxxxx = this.o.a(this, this.aR().a(snowmanxxx, snowman, snowmanxxxxx));
            aug snowmanxxxxxxxxxxxxxxx = this.aR();
            aug snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.a(snowmanxxx, 0.0, snowmanxxxxx);
            double snowmanxxxxxxxxxxxxxxxxx = snowman;

            for (aug snowmanxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx.b(snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx);
            }

            snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.c(0.0, snowmanxxxxxxxxxxxxxxxxx, 0.0);
            double snowmanxxxxxxxxxxxxxxxxxx = snowmanxxx;

            for (aug snowmanxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx);
            }

            snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxxx, 0.0, 0.0);
            double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxx;

            for (aug snowmanxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx);
            }

            snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.c(0.0, 0.0, snowmanxxxxxxxxxxxxxxxxxxx);
            aug snowmanxxxxxxxxxxxxxxxxxxxx = this.aR();
            double snowmanxxxxxxxxxxxxxxxxxxxxx = snowman;

            for (aug snowmanxxxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxx.b(snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx);
            }

            snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx.c(0.0, snowmanxxxxxxxxxxxxxxxxxxxxx, 0.0);
            double snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxx;

            for (aug snowmanxxxxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx);
            }

            snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxxxxxxx, 0.0, 0.0);
            double snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxx;

            for (aug snowmanxxxxxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx);
            }

            snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx.c(0.0, 0.0, snowmanxxxxxxxxxxxxxxxxxxxxxxx);
            double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxx;
            double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxx;
            if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx > snowmanxxxxxxxxxxxxxxxxxxxxxxxxx) {
               snowman = snowmanxxxxxxxxxxxxxxxxxx;
               snowman = snowmanxxxxxxxxxxxxxxxxxxx;
               snowman = -snowmanxxxxxxxxxxxxxxxxx;
               this.a(snowmanxxxxxxxxxxxxxxx);
            } else {
               snowman = snowmanxxxxxxxxxxxxxxxxxxxxxx;
               snowman = snowmanxxxxxxxxxxxxxxxxxxxxxxx;
               snowman = -snowmanxxxxxxxxxxxxxxxxxxxxx;
               this.a(snowmanxxxxxxxxxxxxxxxxxxxx);
            }

            for (aug snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
               snowman = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.b(this.aR(), snowman);
            }

            this.a(this.aR().c(0.0, snowman, 0.0));
            if (snowmanxxxxxxxxxx * snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx >= snowman * snowman + snowman * snowman) {
               snowman = snowmanxxxxxxxxxx;
               snowman = snowmanxxxxxxxxxxx;
               snowman = snowmanxxxxxxxxxxxx;
               this.a(snowmanxxxxxxxxxxxxx);
            }
         }

         this.o.B.b();
         this.o.B.a("rest");
         this.m();
         this.D = snowmanxxx != snowman || snowmanxxxxx != snowman;
         this.E = snowmanxxxx != snowman;
         this.C = this.E && snowmanxxxx < 0.0;
         this.F = this.D || this.E;
         int snowmanxxxxxxxxxx = ns.c(this.s);
         int snowmanxxxxxxxxxxx = ns.c(this.t - 0.2F);
         int snowmanxxxxxxxxxxxx = ns.c(this.u);
         cj snowmanxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx);
         afh snowmanxxxxxxxxxxxxxx = this.o.p(snowmanxxxxxxxxxxxxx).c();
         if (snowmanxxxxxxxxxxxxxx.t() == arm.a) {
            afh snowmanxxxxxxxxxxxxxxx = this.o.p(snowmanxxxxxxxxxxxxx.b()).c();
            if (snowmanxxxxxxxxxxxxxxx instanceof agt || snowmanxxxxxxxxxxxxxxx instanceof akl || snowmanxxxxxxxxxxxxxxx instanceof agu) {
               snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.b();
            }
         }

         this.a(snowman, this.C, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx);
         if (snowmanxxx != snowman) {
            this.v = 0.0;
         }

         if (snowmanxxxxx != snowman) {
            this.x = 0.0;
         }

         if (snowmanxxxx != snowman) {
            snowmanxxxxxxxxxxxxxx.a(this.o, this);
         }

         if (this.s_() && !snowmanxxxxxx && this.m == null) {
            double snowmanxxxxxxxxxxxxxxx = this.s - snowman;
            double snowmanxxxxxxxxxxxxxxxx = this.t - snowmanx;
            double snowmanxxxxxxxxxxxxxxxxx = this.u - snowmanxx;
            if (snowmanxxxxxxxxxxxxxx != afi.au) {
               snowmanxxxxxxxxxxxxxxxx = 0.0;
            }

            if (snowmanxxxxxxxxxxxxxx != null && this.C) {
               snowmanxxxxxxxxxxxxxx.a(this.o, snowmanxxxxxxxxxxxxx, this);
            }

            this.M = (float)(this.M + ns.a(snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx) * 0.6);
            this.N = (float)(
               this.N + ns.a(snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx) * 0.6
            );
            if (this.N > this.h && snowmanxxxxxxxxxxxxxx.t() != arm.a) {
               this.h = (int)this.N + 1;
               if (this.V()) {
                  float snowmanxxxxxxxxxxxxxxxxxx = ns.a(this.v * this.v * 0.2F + this.w * this.w + this.x * this.x * 0.2F) * 0.35F;
                  if (snowmanxxxxxxxxxxxxxxxxxx > 1.0F) {
                     snowmanxxxxxxxxxxxxxxxxxx = 1.0F;
                  }

                  this.a(this.P(), snowmanxxxxxxxxxxxxxxxxxx, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
               }

               this.a(snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx);
            }
         }

         try {
            this.Q();
         } catch (Throwable var52) {
            b snowmanxxxxxxxxxxxxxxxxxx = b.a(var52, "Checking entity block collision");
            c snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx.a("Entity being checked for collision");
            this.a(snowmanxxxxxxxxxxxxxxxxxxx);
            throw new e(snowmanxxxxxxxxxxxxxxxxxx);
         }

         boolean snowmanxxxxxxxxxxxxxxxxxx = this.U();
         if (this.o.e(this.aR().d(0.001, 0.001, 0.001))) {
            this.f(1);
            if (!snowmanxxxxxxxxxxxxxxxxxx) {
               this.i++;
               if (this.i == 0) {
                  this.e(8);
               }
            }
         } else if (this.i <= 0) {
            this.i = -this.X;
         }

         if (snowmanxxxxxxxxxxxxxxxxxx && this.i > 0) {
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
      cj snowman = new cj(this.aR().a + 0.001, this.aR().b + 0.001, this.aR().c + 0.001);
      cj snowmanx = new cj(this.aR().d - 0.001, this.aR().e - 0.001, this.aR().f - 0.001);
      if (this.o.a(snowman, snowmanx)) {
         for (int snowmanxx = snowman.n(); snowmanxx <= snowmanx.n(); snowmanxx++) {
            for (int snowmanxxx = snowman.o(); snowmanxxx <= snowmanx.o(); snowmanxxx++) {
               for (int snowmanxxxx = snowman.p(); snowmanxxxx <= snowmanx.p(); snowmanxxxx++) {
                  cj snowmanxxxxx = new cj(snowmanxx, snowmanxxx, snowmanxxxx);
                  alz snowmanxxxxxx = this.o.p(snowmanxxxxx);

                  try {
                     snowmanxxxxxx.c().a(this.o, snowmanxxxxx, snowmanxxxxxx, this);
                  } catch (Throwable var11) {
                     b snowmanxxxxxxx = b.a(var11, "Colliding entity with block");
                     c snowmanxxxxxxxx = snowmanxxxxxxx.a("Block being collided with");
                     c.a(snowmanxxxxxxxx, snowmanxxxxx, snowmanxxxxxx);
                     throw new e(snowmanxxxxxxx);
                  }
               }
            }
         }
      }
   }

   protected void a(cj var1, afh var2) {
      afh.b snowman = snowman.H;
      if (this.o.p(snowman.a()).c() == afi.aH) {
         snowman = afi.aH.H;
         this.a(snowman.c(), snowman.d() * 0.15F, snowman.e());
      } else if (!snowman.t().d()) {
         this.a(snowman.c(), snowman.d() * 0.15F, snowman.e());
      }
   }

   public void a(String var1, float var2, float var3) {
      if (!this.R()) {
         this.o.a(this, snowman, snowman, snowman);
      }
   }

   public boolean R() {
      return this.ac.a(4) == 1;
   }

   public void b(boolean var1) {
      this.ac.b(4, Byte.valueOf((byte)(snowman ? 1 : 0)));
   }

   protected boolean s_() {
      return true;
   }

   protected void a(double var1, boolean var3, afh var4, cj var5) {
      if (snowman) {
         if (this.O > 0.0F) {
            if (snowman != null) {
               snowman.a(this.o, snowman, this, this.O);
            } else {
               this.e(this.O, 1.0F);
            }

            this.O = 0.0F;
         }
      } else if (snowman < 0.0) {
         this.O = (float)(this.O - snowman);
      }
   }

   public aug S() {
      return null;
   }

   protected void f(int var1) {
      if (!this.ab) {
         this.a(ow.a, (float)snowman);
      }
   }

   public final boolean T() {
      return this.ab;
   }

   public void e(float var1, float var2) {
      if (this.l != null) {
         this.l.e(snowman, snowman);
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
      float snowman = ns.a(this.v * this.v * 0.2F + this.w * this.w + this.x * this.x * 0.2F) * 0.2F;
      if (snowman > 1.0F) {
         snowman = 1.0F;
      }

      this.a(this.aa(), snowman, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.4F);
      float snowmanx = ns.c(this.aR().b);

      for (int snowmanxx = 0; snowmanxx < 1.0F + this.J * 20.0F; snowmanxx++) {
         float snowmanxxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         float snowmanxxxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         this.o.a(cy.e, this.s + snowmanxxx, snowmanx + 1.0F, this.u + snowmanxxxx, this.v, this.w - this.V.nextFloat() * 0.2F, this.x);
      }

      for (int snowmanxx = 0; snowmanxx < 1.0F + this.J * 20.0F; snowmanxx++) {
         float snowmanxxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         float snowmanxxxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J;
         this.o.a(cy.f, this.s + snowmanxxx, snowmanx + 1.0F, this.u + snowmanxxxx, this.v, this.w, this.x);
      }
   }

   public void Y() {
      if (this.aw() && !this.V()) {
         this.Z();
      }
   }

   protected void Z() {
      int snowman = ns.c(this.s);
      int snowmanx = ns.c(this.t - 0.2F);
      int snowmanxx = ns.c(this.u);
      cj snowmanxxx = new cj(snowman, snowmanx, snowmanxx);
      alz snowmanxxxx = this.o.p(snowmanxxx);
      afh snowmanxxxxx = snowmanxxxx.c();
      if (snowmanxxxxx.b() != -1) {
         this.o
            .a(
               cy.L,
               this.s + (this.V.nextFloat() - 0.5) * this.J,
               this.aR().b + 0.1,
               this.u + (this.V.nextFloat() - 0.5) * this.J,
               -this.v * 4.0,
               1.5,
               -this.x * 4.0,
               afh.f(snowmanxxxx)
            );
      }
   }

   protected String aa() {
      return "game.neutral.swim.splash";
   }

   public boolean a(arm var1) {
      double snowman = this.t + this.aS();
      cj snowmanx = new cj(this.s, snowman, this.u);
      alz snowmanxx = this.o.p(snowmanx);
      afh snowmanxxx = snowmanxx.c();
      if (snowmanxxx.t() == snowman) {
         float snowmanxxxx = ahv.b(snowmanxx.c().c(snowmanxx)) - 0.11111111F;
         float snowmanxxxxx = snowmanx.o() + 1 - snowmanxxxx;
         boolean snowmanxxxxxx = snowman < snowmanxxxxx;
         return !snowmanxxxxxx && this instanceof wn ? false : snowmanxxxxxx;
      } else {
         return false;
      }
   }

   public boolean ab() {
      return this.o.a(this.aR().b(-0.1F, -0.4F, -0.1F), arm.i);
   }

   public void a(float var1, float var2, float var3) {
      float snowman = snowman * snowman + snowman * snowman;
      if (!(snowman < 1.0E-4F)) {
         snowman = ns.c(snowman);
         if (snowman < 1.0F) {
            snowman = 1.0F;
         }

         snowman = snowman / snowman;
         snowman *= snowman;
         snowman *= snowman;
         float snowmanx = ns.a(this.y * (float) Math.PI / 180.0F);
         float snowmanxx = ns.b(this.y * (float) Math.PI / 180.0F);
         this.v += snowman * snowmanxx - snowman * snowmanx;
         this.x += snowman * snowmanxx + snowman * snowmanx;
      }
   }

   public int b(float var1) {
      cj snowman = new cj(this.s, this.t + this.aS(), this.u);
      return this.o.e(snowman) ? this.o.b(snowman, 0) : 0;
   }

   public float c(float var1) {
      cj snowman = new cj(this.s, this.t + this.aS(), this.u);
      return this.o.e(snowman) ? this.o.o(snowman) : 0.0F;
   }

   public void a(adm var1) {
      this.o = snowman;
   }

   public void a(double var1, double var3, double var5, float var7, float var8) {
      this.p = this.s = snowman;
      this.q = this.t = snowman;
      this.r = this.u = snowman;
      this.A = this.y = snowman;
      this.B = this.z = snowman;
      double snowman = this.A - snowman;
      if (snowman < -180.0) {
         this.A += 360.0F;
      }

      if (snowman >= 180.0) {
         this.A -= 360.0F;
      }

      this.b(this.s, this.t, this.u);
      this.b(snowman, snowman);
   }

   public void a(cj var1, float var2, float var3) {
      this.b(snowman.n() + 0.5, snowman.o(), snowman.p() + 0.5, snowman, snowman);
   }

   public void b(double var1, double var3, double var5, float var7, float var8) {
      this.P = this.p = this.s = snowman;
      this.Q = this.q = this.t = snowman;
      this.R = this.r = this.u = snowman;
      this.y = snowman;
      this.z = snowman;
      this.b(this.s, this.t, this.u);
   }

   public float g(pk var1) {
      float snowman = (float)(this.s - snowman.s);
      float snowmanx = (float)(this.t - snowman.t);
      float snowmanxx = (float)(this.u - snowman.u);
      return ns.c(snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx);
   }

   public double e(double var1, double var3, double var5) {
      double snowman = this.s - snowman;
      double snowmanx = this.t - snowman;
      double snowmanxx = this.u - snowman;
      return snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
   }

   public double b(cj var1) {
      return snowman.c(this.s, this.t, this.u);
   }

   public double c(cj var1) {
      return snowman.d(this.s, this.t, this.u);
   }

   public double f(double var1, double var3, double var5) {
      double snowman = this.s - snowman;
      double snowmanx = this.t - snowman;
      double snowmanxx = this.u - snowman;
      return ns.a(snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx);
   }

   public double h(pk var1) {
      double snowman = this.s - snowman.s;
      double snowmanx = this.t - snowman.t;
      double snowmanxx = this.u - snowman.u;
      return snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
   }

   public void d(wn var1) {
   }

   public void i(pk var1) {
      if (snowman.l != this && snowman.m != this) {
         if (!snowman.T && !this.T) {
            double snowman = snowman.s - this.s;
            double snowmanx = snowman.u - this.u;
            double snowmanxx = ns.a(snowman, snowmanx);
            if (snowmanxx >= 0.01F) {
               snowmanxx = ns.a(snowmanxx);
               snowman /= snowmanxx;
               snowmanx /= snowmanxx;
               double snowmanxxx = 1.0 / snowmanxx;
               if (snowmanxxx > 1.0) {
                  snowmanxxx = 1.0;
               }

               snowman *= snowmanxxx;
               snowmanx *= snowmanxxx;
               snowman *= 0.05F;
               snowmanx *= 0.05F;
               snowman *= 1.0F - this.U;
               snowmanx *= 1.0F - this.U;
               if (this.l == null) {
                  this.g(-snowman, 0.0, -snowmanx);
               }

               if (snowman.l == null) {
                  snowman.g(snowman, 0.0, snowmanx);
               }
            }
         }
      }
   }

   public void g(double var1, double var3, double var5) {
      this.v += snowman;
      this.w += snowman;
      this.x += snowman;
      this.ai = true;
   }

   protected void ac() {
      this.G = true;
   }

   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         this.ac();
         return false;
      }
   }

   public aui d(float var1) {
      if (snowman == 1.0F) {
         return this.f(this.z, this.y);
      } else {
         float snowman = this.B + (this.z - this.B) * snowman;
         float snowmanx = this.A + (this.y - this.A) * snowman;
         return this.f(snowman, snowmanx);
      }
   }

   protected final aui f(float var1, float var2) {
      float snowman = ns.b(-snowman * (float) (Math.PI / 180.0) - (float) Math.PI);
      float snowmanx = ns.a(-snowman * (float) (Math.PI / 180.0) - (float) Math.PI);
      float snowmanxx = -ns.b(-snowman * (float) (Math.PI / 180.0));
      float snowmanxxx = ns.a(-snowman * (float) (Math.PI / 180.0));
      return new aui(snowmanx * snowmanxx, snowmanxxx, snowman * snowmanxx);
   }

   public aui e(float var1) {
      if (snowman == 1.0F) {
         return new aui(this.s, this.t + this.aS(), this.u);
      } else {
         double snowman = this.p + (this.s - this.p) * snowman;
         double snowmanx = this.q + (this.t - this.q) * snowman + this.aS();
         double snowmanxx = this.r + (this.u - this.r) * snowman;
         return new aui(snowman, snowmanx, snowmanxx);
      }
   }

   public auh a(double var1, float var3) {
      aui snowman = this.e(snowman);
      aui snowmanx = this.d(snowman);
      aui snowmanxx = snowman.b(snowmanx.a * snowman, snowmanx.b * snowman, snowmanx.c * snowman);
      return this.o.a(snowman, snowmanxx, false, false, true);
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
      double snowman = this.s - snowman;
      double snowmanx = this.t - snowman;
      double snowmanxx = this.u - snowman;
      double snowmanxxx = snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
      return this.a(snowmanxxx);
   }

   public boolean a(double var1) {
      double snowman = this.aR().a();
      if (Double.isNaN(snowman)) {
         snowman = 1.0;
      }

      snowman *= 64.0 * this.j;
      return snowman < snowman * snowman;
   }

   public boolean c(dn var1) {
      String snowman = this.ag();
      if (!this.I && snowman != null) {
         snowman.a("id", snowman);
         this.e(snowman);
         return true;
      } else {
         return false;
      }
   }

   public boolean d(dn var1) {
      String snowman = this.ag();
      if (!this.I && snowman != null && this.l == null) {
         snowman.a("id", snowman);
         this.e(snowman);
         return true;
      } else {
         return false;
      }
   }

   public void e(dn var1) {
      try {
         snowman.a("Pos", this.a(this.s, this.t, this.u));
         snowman.a("Motion", this.a(this.v, this.w, this.x));
         snowman.a("Rotation", this.a(this.y, this.z));
         snowman.a("FallDistance", this.O);
         snowman.a("Fire", (short)this.i);
         snowman.a("Air", (short)this.az());
         snowman.a("OnGround", this.C);
         snowman.a("Dimension", this.am);
         snowman.a("Invulnerable", this.at);
         snowman.a("PortalCooldown", this.aj);
         snowman.a("UUIDMost", this.aK().getMostSignificantBits());
         snowman.a("UUIDLeast", this.aK().getLeastSignificantBits());
         if (this.aM() != null && this.aM().length() > 0) {
            snowman.a("CustomName", this.aM());
            snowman.a("CustomNameVisible", this.aN());
         }

         this.au.b(snowman);
         if (this.R()) {
            snowman.a("Silent", this.R());
         }

         this.b(snowman);
         if (this.m != null) {
            dn snowman = new dn();
            if (this.m.c(snowman)) {
               snowman.a("Riding", snowman);
            }
         }
      } catch (Throwable var5) {
         b snowman = b.a(var5, "Saving entity NBT");
         c snowmanx = snowman.a("Entity being saved");
         this.a(snowmanx);
         throw new e(snowman);
      }
   }

   public void f(dn var1) {
      try {
         du snowman = snowman.c("Pos", 6);
         du snowmanx = snowman.c("Motion", 6);
         du snowmanxx = snowman.c("Rotation", 5);
         this.v = snowmanx.d(0);
         this.w = snowmanx.d(1);
         this.x = snowmanx.d(2);
         if (Math.abs(this.v) > 10.0) {
            this.v = 0.0;
         }

         if (Math.abs(this.w) > 10.0) {
            this.w = 0.0;
         }

         if (Math.abs(this.x) > 10.0) {
            this.x = 0.0;
         }

         this.p = this.P = this.s = snowman.d(0);
         this.q = this.Q = this.t = snowman.d(1);
         this.r = this.R = this.u = snowman.d(2);
         this.A = this.y = snowmanxx.e(0);
         this.B = this.z = snowmanxx.e(1);
         this.f(this.y);
         this.g(this.y);
         this.O = snowman.h("FallDistance");
         this.i = snowman.e("Fire");
         this.h(snowman.e("Air"));
         this.C = snowman.n("OnGround");
         this.am = snowman.f("Dimension");
         this.at = snowman.n("Invulnerable");
         this.aj = snowman.f("PortalCooldown");
         if (snowman.b("UUIDMost", 4) && snowman.b("UUIDLeast", 4)) {
            this.aq = new UUID(snowman.g("UUIDMost"), snowman.g("UUIDLeast"));
         } else if (snowman.b("UUID", 8)) {
            this.aq = UUID.fromString(snowman.j("UUID"));
         }

         this.b(this.s, this.t, this.u);
         this.b(this.y, this.z);
         if (snowman.b("CustomName", 8) && snowman.j("CustomName").length() > 0) {
            this.a(snowman.j("CustomName"));
         }

         this.g(snowman.n("CustomNameVisible"));
         this.au.a(snowman);
         this.b(snowman.n("Silent"));
         this.a(snowman);
         if (this.af()) {
            this.b(this.s, this.t, this.u);
         }
      } catch (Throwable var5) {
         b snowmanxxx = b.a(var5, "Loading entity NBT");
         c snowmanxxxx = snowmanxxx.a("Entity being loaded");
         this.a(snowmanxxxx);
         throw new e(snowmanxxx);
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
      du snowman = new du();

      for (double snowmanx : snowman) {
         snowman.a(new dp(snowmanx));
      }

      return snowman;
   }

   protected du a(float... var1) {
      du snowman = new du();

      for (float snowmanx : snowman) {
         snowman.a(new dr(snowmanx));
      }

      return snowman;
   }

   public uz a(zw var1, int var2) {
      return this.a(snowman, snowman, 0.0F);
   }

   public uz a(zw var1, int var2, float var3) {
      return this.a(new zx(snowman, snowman, 0), snowman);
   }

   public uz a(zx var1, float var2) {
      if (snowman.b != 0 && snowman.b() != null) {
         uz snowman = new uz(this.o, this.s, this.t + snowman, this.u, snowman);
         snowman.p();
         this.o.d(snowman);
         return snowman;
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
         cj.a snowman = new cj.a(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

         for (int snowmanx = 0; snowmanx < 8; snowmanx++) {
            int snowmanxx = ns.c(this.t + ((snowmanx >> 0) % 2 - 0.5F) * 0.1F + this.aS());
            int snowmanxxx = ns.c(this.s + ((snowmanx >> 1) % 2 - 0.5F) * this.J * 0.8F);
            int snowmanxxxx = ns.c(this.u + ((snowmanx >> 2) % 2 - 0.5F) * this.J * 0.8F);
            if (snowman.n() != snowmanxxx || snowman.o() != snowmanxx || snowman.p() != snowmanxxxx) {
               snowman.c(snowmanxxx, snowmanxx, snowmanxxxx);
               if (this.o.p(snowman).c().w()) {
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

            double snowman = this.as * 0.5;
            double snowmanx = this.ar * 0.5;
            float snowmanxx = 10.0F;
            if (snowman > snowmanxx) {
               snowman = snowmanxx;
            }

            if (snowman < -snowmanxx) {
               snowman = -snowmanxx;
            }

            if (snowmanx > snowmanxx) {
               snowmanx = snowmanxx;
            }

            if (snowmanx < -snowmanxx) {
               snowmanx = -snowmanxx;
            }

            this.as -= snowman;
            this.ar -= snowmanx;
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
      if (snowman == null) {
         if (this.m != null) {
            this.b(this.m.s, this.m.aR().b + this.m.K, this.m.u, this.y, this.z);
            this.m.l = null;
         }

         this.m = null;
      } else {
         if (this.m != null) {
            this.m.l = null;
         }

         if (snowman != null) {
            for (pk snowman = snowman.m; snowman != null; snowman = snowman.m) {
               if (snowman == this) {
                  return;
               }
            }
         }

         this.m = snowman;
         snowman.l = this;
      }
   }

   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.b(snowman, snowman, snowman);
      this.b(snowman, snowman);
      List<aug> snowman = this.o.a(this, this.aR().d(0.03125, 0.0, 0.03125));
      if (!snowman.isEmpty()) {
         double snowmanx = 0.0;

         for (aug snowmanxx : snowman) {
            if (snowmanxx.e > snowmanx) {
               snowmanx = snowmanxx.e;
            }
         }

         snowman += snowmanx - this.aR().b;
         this.b(snowman, snowman, snowman);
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
         if (!this.o.D && !snowman.equals(this.an)) {
            this.an = snowman;
            amd.b snowman = afi.aY.f(this.o, snowman);
            double snowmanx = snowman.b().k() == cq.a.a ? snowman.a().p() : snowman.a().n();
            double snowmanxx = snowman.b().k() == cq.a.a ? this.u : this.s;
            snowmanxx = Math.abs(ns.c(snowmanxx - (snowman.b().e().c() == cq.b.b ? 1 : 0), snowmanx, snowmanx - snowman.d()));
            double snowmanxxx = ns.c(this.t - 1.0, (double)snowman.a().o(), (double)(snowman.a().o() - snowman.e()));
            this.ao = new aui(snowmanxx, snowmanxxx, 0.0);
            this.ap = snowman.b();
         }

         this.ak = true;
      }
   }

   public int aq() {
      return 300;
   }

   public void i(double var1, double var3, double var5) {
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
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
      boolean snowman = this.o != null && this.o.D;
      return !this.ab && (this.i > 0 || snowman && this.g(0));
   }

   public boolean au() {
      return this.m != null;
   }

   public boolean av() {
      return this.g(1);
   }

   public void c(boolean var1) {
      this.b(1, snowman);
   }

   public boolean aw() {
      return this.g(3);
   }

   public void d(boolean var1) {
      this.b(3, snowman);
   }

   public boolean ax() {
      return this.g(5);
   }

   public boolean f(wn var1) {
      return snowman.v() ? false : this.ax();
   }

   public void e(boolean var1) {
      this.b(5, snowman);
   }

   public boolean ay() {
      return this.g(4);
   }

   public void f(boolean var1) {
      this.b(4, snowman);
   }

   protected boolean g(int var1) {
      return (this.ac.a(0) & 1 << snowman) != 0;
   }

   protected void b(int var1, boolean var2) {
      byte snowman = this.ac.a(0);
      if (snowman) {
         this.ac.b(0, (byte)(snowman | 1 << snowman));
      } else {
         this.ac.b(0, (byte)(snowman & ~(1 << snowman)));
      }
   }

   public int az() {
      return this.ac.b(1);
   }

   public void h(int var1) {
      this.ac.b(1, (short)snowman);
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
      cj snowman = new cj(snowman, snowman, snowman);
      double snowmanx = snowman - snowman.n();
      double snowmanxx = snowman - snowman.o();
      double snowmanxxx = snowman - snowman.p();
      List<aug> snowmanxxxx = this.o.a(this.aR());
      if (snowmanxxxx.isEmpty() && !this.o.u(snowman)) {
         return false;
      } else {
         int snowmanxxxxx = 3;
         double snowmanxxxxxx = 9999.0;
         if (!this.o.u(snowman.e()) && snowmanx < snowmanxxxxxx) {
            snowmanxxxxxx = snowmanx;
            snowmanxxxxx = 0;
         }

         if (!this.o.u(snowman.f()) && 1.0 - snowmanx < snowmanxxxxxx) {
            snowmanxxxxxx = 1.0 - snowmanx;
            snowmanxxxxx = 1;
         }

         if (!this.o.u(snowman.a()) && 1.0 - snowmanxx < snowmanxxxxxx) {
            snowmanxxxxxx = 1.0 - snowmanxx;
            snowmanxxxxx = 3;
         }

         if (!this.o.u(snowman.c()) && snowmanxxx < snowmanxxxxxx) {
            snowmanxxxxxx = snowmanxxx;
            snowmanxxxxx = 4;
         }

         if (!this.o.u(snowman.d()) && 1.0 - snowmanxxx < snowmanxxxxxx) {
            snowmanxxxxxx = 1.0 - snowmanxxx;
            snowmanxxxxx = 5;
         }

         float snowmanxxxxxxx = this.V.nextFloat() * 0.2F + 0.1F;
         if (snowmanxxxxx == 0) {
            this.v = -snowmanxxxxxxx;
         }

         if (snowmanxxxxx == 1) {
            this.v = snowmanxxxxxxx;
         }

         if (snowmanxxxxx == 3) {
            this.w = snowmanxxxxxxx;
         }

         if (snowmanxxxxx == 4) {
            this.x = -snowmanxxxxxxx;
         }

         if (snowmanxxxxx == 5) {
            this.x = snowmanxxxxxxx;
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
         String snowman = pm.b(this);
         if (snowman == null) {
            snowman = "generic";
         }

         return di.a("entity." + snowman + ".name");
      }
   }

   public pk[] aB() {
      return null;
   }

   public boolean k(pk var1) {
      return this == snowman;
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
      return this.at && snowman != ow.j && !snowman.u();
   }

   public void m(pk var1) {
      this.b(snowman.s, snowman.t, snowman.u, snowman.y, snowman.z);
   }

   public void n(pk var1) {
      dn snowman = new dn();
      snowman.e(snowman);
      this.f(snowman);
      this.aj = snowman.aj;
      this.an = snowman.an;
      this.ao = snowman.ao;
      this.ap = snowman.ap;
   }

   public void c(int var1) {
      if (!this.o.D && !this.I) {
         this.o.B.a("changeDimension");
         MinecraftServer snowman = MinecraftServer.N();
         int snowmanx = this.am;
         le snowmanxx = snowman.a(snowmanx);
         le snowmanxxx = snowman.a(snowman);
         this.am = snowman;
         if (snowmanx == 1 && snowman == 1) {
            snowmanxxx = snowman.a(0);
            this.am = 0;
         }

         this.o.e(this);
         this.I = false;
         this.o.B.a("reposition");
         snowman.ap().a(this, snowmanx, snowmanxx, snowmanxxx);
         this.o.B.c("reloading");
         pk snowmanxxxx = pm.a(pm.b(this), snowmanxxx);
         if (snowmanxxxx != null) {
            snowmanxxxx.n(this);
            if (snowmanx == 1 && snowman == 1) {
               cj snowmanxxxxx = this.o.r(snowmanxxx.M());
               snowmanxxxx.a(snowmanxxxxx, snowmanxxxx.y, snowmanxxxx.z);
            }

            snowmanxxx.d(snowmanxxxx);
         }

         this.I = true;
         this.o.B.b();
         snowmanxx.j();
         snowmanxxx.j();
         this.o.B.b();
      }
   }

   public float a(adi var1, adm var2, cj var3, alz var4) {
      return snowman.c().a(this);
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
      snowman.a("Entity Type", new Callable<String>() {
         public String a() throws Exception {
            return pm.b(pk.this) + " (" + pk.this.getClass().getCanonicalName() + ")";
         }
      });
      snowman.a("Entity ID", this.c);
      snowman.a("Entity Name", new Callable<String>() {
         public String a() throws Exception {
            return pk.this.e_();
         }
      });
      snowman.a("Entity's Exact location", String.format("%.2f, %.2f, %.2f", this.s, this.t, this.u));
      snowman.a("Entity's Block location", c.a(ns.c(this.s), ns.c(this.t), ns.c(this.u)));
      snowman.a("Entity's Momentum", String.format("%.2f, %.2f, %.2f", this.v, this.w, this.x));
      snowman.a("Entity's Rider", new Callable<String>() {
         public String a() throws Exception {
            return pk.this.l.toString();
         }
      });
      snowman.a("Entity's Vehicle", new Callable<String>() {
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
      fa snowman = new fa(this.e_());
      snowman.b().a(this.aQ());
      snowman.b().a(this.aK().toString());
      return snowman;
   }

   public void a(String var1) {
      this.ac.b(2, snowman);
   }

   public String aM() {
      return this.ac.e(2);
   }

   public boolean l_() {
      return this.ac.e(2).length() > 0;
   }

   public void g(boolean var1) {
      this.ac.b(3, Byte.valueOf((byte)(snowman ? 1 : 0)));
   }

   public boolean aN() {
      return this.ac.a(3) == 1;
   }

   public void a(double var1, double var3, double var5) {
      this.b(snowman, snowman, snowman, this.y, this.z);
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
      dn snowman = new dn();
      String snowmanx = pm.b(this);
      snowman.a("id", this.aK().toString());
      if (snowmanx != null) {
         snowman.a("type", snowmanx);
      }

      snowman.a("name", this.e_());
      return new ew(ew.a.d, new fa(snowman.toString()));
   }

   public boolean a(lf var1) {
      return true;
   }

   public aug aR() {
      return this.f;
   }

   public void a(aug var1) {
      this.f = snowman;
   }

   public float aS() {
      return this.K * 0.85F;
   }

   public boolean aT() {
      return this.g;
   }

   public void h(boolean var1) {
      this.g = snowman;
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
      this.au.a(this, snowman, snowman);
   }

   public n aU() {
      return this.au;
   }

   public void o(pk var1) {
      this.au.a(snowman.aU());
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
      if (snowman instanceof pr) {
         ack.a((pr)snowman, snowman);
      }

      ack.b(snowman, snowman);
   }
}
