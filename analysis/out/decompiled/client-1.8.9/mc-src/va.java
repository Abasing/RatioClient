import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.server.MinecraftServer;

public abstract class va extends pk implements op {
   private boolean a;
   private String b;
   private static final int[][][] c = new int[][][]{
      {{0, 0, -1}, {0, 0, 1}},
      {{-1, 0, 0}, {1, 0, 0}},
      {{-1, -1, 0}, {1, 0, 0}},
      {{-1, 0, 0}, {1, -1, 0}},
      {{0, 0, -1}, {0, -1, 1}},
      {{0, -1, -1}, {0, 0, 1}},
      {{0, 0, 1}, {1, 0, 0}},
      {{0, 0, 1}, {-1, 0, 0}},
      {{0, 0, -1}, {-1, 0, 0}},
      {{0, 0, -1}, {1, 0, 0}}
   };
   private int d;
   private double e;
   private double f;
   private double g;
   private double h;
   private double i;
   private double ar;
   private double as;
   private double at;

   public va(adm var1) {
      super(☃);
      this.k = true;
      this.a(0.98F, 0.7F);
   }

   public static va a(adm var0, double var1, double var3, double var5, va.a var7) {
      switch (☃) {
         case b:
            return new vb(☃, ☃, ☃, ☃);
         case c:
            return new ve(☃, ☃, ☃, ☃);
         case d:
            return new vi(☃, ☃, ☃, ☃);
         case e:
            return new vh(☃, ☃, ☃, ☃);
         case f:
            return new vf(☃, ☃, ☃, ☃);
         case g:
            return new vc(☃, ☃, ☃, ☃);
         default:
            return new vg(☃, ☃, ☃, ☃);
      }
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   protected void h() {
      this.ac.a(17, new Integer(0));
      this.ac.a(18, new Integer(1));
      this.ac.a(19, new Float(0.0F));
      this.ac.a(20, new Integer(0));
      this.ac.a(21, new Integer(6));
      this.ac.a(22, Byte.valueOf((byte)0));
   }

   @Override
   public aug j(pk var1) {
      return ☃.ae() ? ☃.aR() : null;
   }

   @Override
   public aug S() {
      return null;
   }

   @Override
   public boolean ae() {
      return true;
   }

   public va(adm var1, double var2, double var4, double var6) {
      this(☃);
      this.b(☃, ☃, ☃);
      this.v = 0.0;
      this.w = 0.0;
      this.x = 0.0;
      this.p = ☃;
      this.q = ☃;
      this.r = ☃;
   }

   @Override
   public double an() {
      return 0.0;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.o.D || this.I) {
         return true;
      } else if (this.b(☃)) {
         return false;
      } else {
         this.k(-this.r());
         this.j(10);
         this.ac();
         this.a(this.p() + ☃ * 10.0F);
         boolean ☃ = ☃.j() instanceof wn && ((wn)☃.j()).bA.d;
         if (☃ || this.p() > 40.0F) {
            if (this.l != null) {
               this.l.a(null);
            }

            if (☃ && !this.l_()) {
               this.J();
            } else {
               this.a(☃);
            }
         }

         return true;
      }
   }

   public void a(ow var1) {
      this.J();
      if (this.o.Q().b("doEntityDrops")) {
         zx ☃ = new zx(zy.az, 1);
         if (this.b != null) {
            ☃.c(this.b);
         }

         this.a(☃, 0.0F);
      }
   }

   @Override
   public void ar() {
      this.k(-this.r());
      this.j(10);
      this.a(this.p() + this.p() * 10.0F);
   }

   @Override
   public boolean ad() {
      return !this.I;
   }

   @Override
   public void J() {
      super.J();
   }

   @Override
   public void t_() {
      if (this.q() > 0) {
         this.j(this.q() - 1);
      }

      if (this.p() > 0.0F) {
         this.a(this.p() - 1.0F);
      }

      if (this.t < -64.0) {
         this.O();
      }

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

      if (this.o.D) {
         if (this.d > 0) {
            double ☃xx = this.s + (this.e - this.s) / this.d;
            double ☃xxx = this.t + (this.f - this.t) / this.d;
            double ☃xxxx = this.u + (this.g - this.u) / this.d;
            double ☃xxxxx = ns.g(this.h - this.y);
            this.y = (float)(this.y + ☃xxxxx / this.d);
            this.z = (float)(this.z + (this.i - this.z) / this.d);
            this.d--;
            this.b(☃xx, ☃xxx, ☃xxxx);
            this.b(this.y, this.z);
         } else {
            this.b(this.s, this.t, this.u);
            this.b(this.y, this.z);
         }
      } else {
         this.p = this.s;
         this.q = this.t;
         this.r = this.u;
         this.w -= 0.04F;
         int ☃xx = ns.c(this.s);
         int ☃xxx = ns.c(this.t);
         int ☃xxxx = ns.c(this.u);
         if (afe.e(this.o, new cj(☃xx, ☃xxx - 1, ☃xxxx))) {
            ☃xxx--;
         }

         cj ☃xxxxx = new cj(☃xx, ☃xxx, ☃xxxx);
         alz ☃xxxxxx = this.o.p(☃xxxxx);
         if (afe.d(☃xxxxxx)) {
            this.a(☃xxxxx, ☃xxxxxx);
            if (☃xxxxxx.c() == afi.cs) {
               this.a(☃xx, ☃xxx, ☃xxxx, ☃xxxxxx.b(ais.N));
            }
         } else {
            this.n();
         }

         this.Q();
         this.z = 0.0F;
         double ☃xxxxxxx = this.p - this.s;
         double ☃xxxxxxxx = this.r - this.u;
         if (☃xxxxxxx * ☃xxxxxxx + ☃xxxxxxxx * ☃xxxxxxxx > 0.001) {
            this.y = (float)(ns.b(☃xxxxxxxx, ☃xxxxxxx) * 180.0 / Math.PI);
            if (this.a) {
               this.y += 180.0F;
            }
         }

         double ☃xxxxxxxxx = ns.g(this.y - this.A);
         if (☃xxxxxxxxx < -170.0 || ☃xxxxxxxxx >= 170.0) {
            this.y += 180.0F;
            this.a = !this.a;
         }

         this.b(this.y, this.z);

         for (pk ☃xxxxxxxxxx : this.o.b(this, this.aR().b(0.2F, 0.0, 0.2F))) {
            if (☃xxxxxxxxxx != this.l && ☃xxxxxxxxxx.ae() && ☃xxxxxxxxxx instanceof va) {
               ☃xxxxxxxxxx.i(this);
            }
         }

         if (this.l != null && this.l.I) {
            if (this.l.m == this) {
               this.l.m = null;
            }

            this.l = null;
         }

         this.W();
      }
   }

   protected double m() {
      return 0.4;
   }

   public void a(int var1, int var2, int var3, boolean var4) {
   }

   protected void n() {
      double ☃ = this.m();
      this.v = ns.a(this.v, -☃, ☃);
      this.x = ns.a(this.x, -☃, ☃);
      if (this.C) {
         this.v *= 0.5;
         this.w *= 0.5;
         this.x *= 0.5;
      }

      this.d(this.v, this.w, this.x);
      if (!this.C) {
         this.v *= 0.95F;
         this.w *= 0.95F;
         this.x *= 0.95F;
      }
   }

   protected void a(cj var1, alz var2) {
      this.O = 0.0F;
      aui ☃ = this.k(this.s, this.t, this.u);
      this.t = ☃.o();
      boolean ☃x = false;
      boolean ☃xx = false;
      afe ☃xxx = (afe)☃.c();
      if (☃xxx == afi.D) {
         ☃x = ☃.b(ais.N);
         ☃xx = !☃x;
      }

      double ☃xxxx = 0.0078125;
      afe.b ☃xxxxx = ☃.b(☃xxx.n());
      switch (☃xxxxx) {
         case c:
            this.v -= 0.0078125;
            this.t++;
            break;
         case d:
            this.v += 0.0078125;
            this.t++;
            break;
         case e:
            this.x += 0.0078125;
            this.t++;
            break;
         case f:
            this.x -= 0.0078125;
            this.t++;
      }

      int[][] ☃xxxx = c[☃xxxxx.a()];
      double ☃xxxxx = ☃xxxx[1][0] - ☃xxxx[0][0];
      double ☃xxxxxx = ☃xxxx[1][2] - ☃xxxx[0][2];
      double ☃xxxxxxx = Math.sqrt(☃xxxxx * ☃xxxxx + ☃xxxxxx * ☃xxxxxx);
      double ☃xxxxxxxx = this.v * ☃xxxxx + this.x * ☃xxxxxx;
      if (☃xxxxxxxx < 0.0) {
         ☃xxxxx = -☃xxxxx;
         ☃xxxxxx = -☃xxxxxx;
      }

      double ☃xxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
      if (☃xxxxxxxxx > 2.0) {
         ☃xxxxxxxxx = 2.0;
      }

      this.v = ☃xxxxxxxxx * ☃xxxxx / ☃xxxxxxx;
      this.x = ☃xxxxxxxxx * ☃xxxxxx / ☃xxxxxxx;
      if (this.l instanceof pr) {
         double ☃xxxxxxxxxx = ((pr)this.l).ba;
         if (☃xxxxxxxxxx > 0.0) {
            double ☃xxxxxxxxxxx = -Math.sin(this.l.y * (float) Math.PI / 180.0F);
            double ☃xxxxxxxxxxxx = Math.cos(this.l.y * (float) Math.PI / 180.0F);
            double ☃xxxxxxxxxxxxx = this.v * this.v + this.x * this.x;
            if (☃xxxxxxxxxxxxx < 0.01) {
               this.v += ☃xxxxxxxxxxx * 0.1;
               this.x += ☃xxxxxxxxxxxx * 0.1;
               ☃xx = false;
            }
         }
      }

      if (☃xx) {
         double ☃xxxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         if (☃xxxxxxxxxx < 0.03) {
            this.v *= 0.0;
            this.w *= 0.0;
            this.x *= 0.0;
         } else {
            this.v *= 0.5;
            this.w *= 0.0;
            this.x *= 0.5;
         }
      }

      double ☃xxxxxxxxxx = 0.0;
      double ☃xxxxxxxxxxx = ☃.n() + 0.5 + ☃xxxx[0][0] * 0.5;
      double ☃xxxxxxxxxxxx = ☃.p() + 0.5 + ☃xxxx[0][2] * 0.5;
      double ☃xxxxxxxxxxxxx = ☃.n() + 0.5 + ☃xxxx[1][0] * 0.5;
      double ☃xxxxxxxxxxxxxx = ☃.p() + 0.5 + ☃xxxx[1][2] * 0.5;
      ☃xxxxx = ☃xxxxxxxxxxxxx - ☃xxxxxxxxxxx;
      ☃xxxxxx = ☃xxxxxxxxxxxxxx - ☃xxxxxxxxxxxx;
      if (☃xxxxx == 0.0) {
         this.s = ☃.n() + 0.5;
         ☃xxxxxxxxxx = this.u - ☃.p();
      } else if (☃xxxxxx == 0.0) {
         this.u = ☃.p() + 0.5;
         ☃xxxxxxxxxx = this.s - ☃.n();
      } else {
         double ☃xxxxxxxxxxxxxxx = this.s - ☃xxxxxxxxxxx;
         double ☃xxxxxxxxxxxxxxxx = this.u - ☃xxxxxxxxxxxx;
         ☃xxxxxxxxxx = (☃xxxxxxxxxxxxxxx * ☃xxxxx + ☃xxxxxxxxxxxxxxxx * ☃xxxxxx) * 2.0;
      }

      this.s = ☃xxxxxxxxxxx + ☃xxxxx * ☃xxxxxxxxxx;
      this.u = ☃xxxxxxxxxxxx + ☃xxxxxx * ☃xxxxxxxxxx;
      this.b(this.s, this.t, this.u);
      double ☃xxxxxxxxxxxxxxx = this.v;
      double ☃xxxxxxxxxxxxxxxx = this.x;
      if (this.l != null) {
         ☃xxxxxxxxxxxxxxx *= 0.75;
         ☃xxxxxxxxxxxxxxxx *= 0.75;
      }

      double ☃xxxxxxxxxxxxxxxxx = this.m();
      ☃xxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxxx, -☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx);
      ☃xxxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxxxx, -☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx);
      this.d(☃xxxxxxxxxxxxxxx, 0.0, ☃xxxxxxxxxxxxxxxx);
      if (☃xxxx[0][1] != 0 && ns.c(this.s) - ☃.n() == ☃xxxx[0][0] && ns.c(this.u) - ☃.p() == ☃xxxx[0][2]) {
         this.b(this.s, this.t + ☃xxxx[0][1], this.u);
      } else if (☃xxxx[1][1] != 0 && ns.c(this.s) - ☃.n() == ☃xxxx[1][0] && ns.c(this.u) - ☃.p() == ☃xxxx[1][2]) {
         this.b(this.s, this.t + ☃xxxx[1][1], this.u);
      }

      this.o();
      aui ☃xxxxxxxxxxxxxxxxxx = this.k(this.s, this.t, this.u);
      if (☃xxxxxxxxxxxxxxxxxx != null && ☃ != null) {
         double ☃xxxxxxxxxxxxxxxxxxx = (☃.b - ☃xxxxxxxxxxxxxxxxxx.b) * 0.05;
         ☃xxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         if (☃xxxxxxxxx > 0.0) {
            this.v = this.v / ☃xxxxxxxxx * (☃xxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx);
            this.x = this.x / ☃xxxxxxxxx * (☃xxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx);
         }

         this.b(this.s, ☃xxxxxxxxxxxxxxxxxx.b, this.u);
      }

      int ☃xxxxxxxxxxxxxxxxxxx = ns.c(this.s);
      int ☃xxxxxxxxxxxxxxxxxxxx = ns.c(this.u);
      if (☃xxxxxxxxxxxxxxxxxxx != ☃.n() || ☃xxxxxxxxxxxxxxxxxxxx != ☃.p()) {
         ☃xxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         this.v = ☃xxxxxxxxx * (☃xxxxxxxxxxxxxxxxxxx - ☃.n());
         this.x = ☃xxxxxxxxx * (☃xxxxxxxxxxxxxxxxxxxx - ☃.p());
      }

      if (☃x) {
         double ☃xxxxxxxxxxxxxxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         if (☃xxxxxxxxxxxxxxxxxxxxx > 0.01) {
            double ☃xxxxxxxxxxxxxxxxxxxxxx = 0.06;
            this.v = this.v + this.v / ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx;
            this.x = this.x + this.x / ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx;
         } else if (☃xxxxx == afe.b.b) {
            if (this.o.p(☃.e()).c().v()) {
               this.v = 0.02;
            } else if (this.o.p(☃.f()).c().v()) {
               this.v = -0.02;
            }
         } else if (☃xxxxx == afe.b.a) {
            if (this.o.p(☃.c()).c().v()) {
               this.x = 0.02;
            } else if (this.o.p(☃.d()).c().v()) {
               this.x = -0.02;
            }
         }
      }
   }

   protected void o() {
      if (this.l != null) {
         this.v *= 0.997F;
         this.w *= 0.0;
         this.x *= 0.997F;
      } else {
         this.v *= 0.96F;
         this.w *= 0.0;
         this.x *= 0.96F;
      }
   }

   @Override
   public void b(double var1, double var3, double var5) {
      this.s = ☃;
      this.t = ☃;
      this.u = ☃;
      float ☃ = this.J / 2.0F;
      float ☃x = this.K;
      this.a(new aug(☃ - ☃, ☃, ☃ - ☃, ☃ + ☃, ☃ + ☃x, ☃ + ☃));
   }

   public aui a(double var1, double var3, double var5, double var7) {
      int ☃ = ns.c(☃);
      int ☃x = ns.c(☃);
      int ☃xx = ns.c(☃);
      if (afe.e(this.o, new cj(☃, ☃x - 1, ☃xx))) {
         ☃x--;
      }

      alz ☃xxx = this.o.p(new cj(☃, ☃x, ☃xx));
      if (afe.d(☃xxx)) {
         afe.b ☃xxxx = ☃xxx.b(((afe)☃xxx.c()).n());
         ☃ = ☃x;
         if (☃xxxx.c()) {
            ☃ = ☃x + 1;
         }

         int[][] ☃xxxxx = c[☃xxxx.a()];
         double ☃xxxxxx = ☃xxxxx[1][0] - ☃xxxxx[0][0];
         double ☃xxxxxxx = ☃xxxxx[1][2] - ☃xxxxx[0][2];
         double ☃xxxxxxxx = Math.sqrt(☃xxxxxx * ☃xxxxxx + ☃xxxxxxx * ☃xxxxxxx);
         ☃xxxxxx /= ☃xxxxxxxx;
         ☃xxxxxxx /= ☃xxxxxxxx;
         ☃ += ☃xxxxxx * ☃;
         ☃ += ☃xxxxxxx * ☃;
         if (☃xxxxx[0][1] != 0 && ns.c(☃) - ☃ == ☃xxxxx[0][0] && ns.c(☃) - ☃xx == ☃xxxxx[0][2]) {
            ☃ += ☃xxxxx[0][1];
         } else if (☃xxxxx[1][1] != 0 && ns.c(☃) - ☃ == ☃xxxxx[1][0] && ns.c(☃) - ☃xx == ☃xxxxx[1][2]) {
            ☃ += ☃xxxxx[1][1];
         }

         return this.k(☃, ☃, ☃);
      } else {
         return null;
      }
   }

   public aui k(double var1, double var3, double var5) {
      int ☃ = ns.c(☃);
      int ☃x = ns.c(☃);
      int ☃xx = ns.c(☃);
      if (afe.e(this.o, new cj(☃, ☃x - 1, ☃xx))) {
         ☃x--;
      }

      alz ☃xxx = this.o.p(new cj(☃, ☃x, ☃xx));
      if (afe.d(☃xxx)) {
         afe.b ☃xxxx = ☃xxx.b(((afe)☃xxx.c()).n());
         int[][] ☃xxxxx = c[☃xxxx.a()];
         double ☃xxxxxx = 0.0;
         double ☃xxxxxxx = ☃ + 0.5 + ☃xxxxx[0][0] * 0.5;
         double ☃xxxxxxxx = ☃x + 0.0625 + ☃xxxxx[0][1] * 0.5;
         double ☃xxxxxxxxx = ☃xx + 0.5 + ☃xxxxx[0][2] * 0.5;
         double ☃xxxxxxxxxx = ☃ + 0.5 + ☃xxxxx[1][0] * 0.5;
         double ☃xxxxxxxxxxx = ☃x + 0.0625 + ☃xxxxx[1][1] * 0.5;
         double ☃xxxxxxxxxxxx = ☃xx + 0.5 + ☃xxxxx[1][2] * 0.5;
         double ☃xxxxxxxxxxxxx = ☃xxxxxxxxxx - ☃xxxxxxx;
         double ☃xxxxxxxxxxxxxx = (☃xxxxxxxxxxx - ☃xxxxxxxx) * 2.0;
         double ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx - ☃xxxxxxxxx;
         if (☃xxxxxxxxxxxxx == 0.0) {
            ☃ = ☃ + 0.5;
            ☃xxxxxx = ☃ - ☃xx;
         } else if (☃xxxxxxxxxxxxxxx == 0.0) {
            ☃ = ☃xx + 0.5;
            ☃xxxxxx = ☃ - ☃;
         } else {
            double ☃xxxxxxxxxxxxxxxx = ☃ - ☃xxxxxxx;
            double ☃xxxxxxxxxxxxxxxxx = ☃ - ☃xxxxxxxxx;
            ☃xxxxxx = (☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx) * 2.0;
         }

         ☃ = ☃xxxxxxx + ☃xxxxxxxxxxxxx * ☃xxxxxx;
         ☃ = ☃xxxxxxxx + ☃xxxxxxxxxxxxxx * ☃xxxxxx;
         ☃ = ☃xxxxxxxxx + ☃xxxxxxxxxxxxxxx * ☃xxxxxx;
         if (☃xxxxxxxxxxxxxx < 0.0) {
            ☃++;
         }

         if (☃xxxxxxxxxxxxxx > 0.0) {
            ☃ += 0.5;
         }

         return new aui(☃, ☃, ☃);
      } else {
         return null;
      }
   }

   @Override
   protected void a(dn var1) {
      if (☃.n("CustomDisplayTile")) {
         int ☃ = ☃.f("DisplayData");
         if (☃.b("DisplayTile", 8)) {
            afh ☃x = afh.b(☃.j("DisplayTile"));
            if (☃x == null) {
               this.a(afi.a.Q());
            } else {
               this.a(☃x.a(☃));
            }
         } else {
            afh ☃x = afh.c(☃.f("DisplayTile"));
            if (☃x == null) {
               this.a(afi.a.Q());
            } else {
               this.a(☃x.a(☃));
            }
         }

         this.l(☃.f("DisplayOffset"));
      }

      if (☃.b("CustomName", 8) && ☃.j("CustomName").length() > 0) {
         this.b = ☃.j("CustomName");
      }
   }

   @Override
   protected void b(dn var1) {
      if (this.x()) {
         ☃.a("CustomDisplayTile", true);
         alz ☃ = this.t();
         jy ☃x = afh.c.c(☃.c());
         ☃.a("DisplayTile", ☃x == null ? "" : ☃x.toString());
         ☃.a("DisplayData", ☃.c().c(☃));
         ☃.a("DisplayOffset", this.v());
      }

      if (this.b != null && this.b.length() > 0) {
         ☃.a("CustomName", this.b);
      }
   }

   @Override
   public void i(pk var1) {
      if (!this.o.D) {
         if (!☃.T && !this.T) {
            if (☃ != this.l) {
               if (☃ instanceof pr
                  && !(☃ instanceof wn)
                  && !(☃ instanceof ty)
                  && this.s() == va.a.a
                  && this.v * this.v + this.x * this.x > 0.01
                  && this.l == null
                  && ☃.m == null) {
                  ☃.a(this);
               }

               double ☃ = ☃.s - this.s;
               double ☃x = ☃.u - this.u;
               double ☃xx = ☃ * ☃ + ☃x * ☃x;
               if (☃xx >= 1.0E-4F) {
                  ☃xx = ns.a(☃xx);
                  ☃ /= ☃xx;
                  ☃x /= ☃xx;
                  double ☃xxx = 1.0 / ☃xx;
                  if (☃xxx > 1.0) {
                     ☃xxx = 1.0;
                  }

                  ☃ *= ☃xxx;
                  ☃x *= ☃xxx;
                  ☃ *= 0.1F;
                  ☃x *= 0.1F;
                  ☃ *= 1.0F - this.U;
                  ☃x *= 1.0F - this.U;
                  ☃ *= 0.5;
                  ☃x *= 0.5;
                  if (☃ instanceof va) {
                     double ☃xxxx = ☃.s - this.s;
                     double ☃xxxxx = ☃.u - this.u;
                     aui ☃xxxxxx = new aui(☃xxxx, 0.0, ☃xxxxx).a();
                     aui ☃xxxxxxx = new aui(ns.b(this.y * (float) Math.PI / 180.0F), 0.0, ns.a(this.y * (float) Math.PI / 180.0F)).a();
                     double ☃xxxxxxxx = Math.abs(☃xxxxxx.b(☃xxxxxxx));
                     if (☃xxxxxxxx < 0.8F) {
                        return;
                     }

                     double ☃xxxxxxxxx = ☃.v + this.v;
                     double ☃xxxxxxxxxx = ☃.x + this.x;
                     if (((va)☃).s() == va.a.c && this.s() != va.a.c) {
                        this.v *= 0.2F;
                        this.x *= 0.2F;
                        this.g(☃.v - ☃, 0.0, ☃.x - ☃x);
                        ☃.v *= 0.95F;
                        ☃.x *= 0.95F;
                     } else if (((va)☃).s() != va.a.c && this.s() == va.a.c) {
                        ☃.v *= 0.2F;
                        ☃.x *= 0.2F;
                        ☃.g(this.v + ☃, 0.0, this.x + ☃x);
                        this.v *= 0.95F;
                        this.x *= 0.95F;
                     } else {
                        ☃xxxxxxxxx /= 2.0;
                        ☃xxxxxxxxxx /= 2.0;
                        this.v *= 0.2F;
                        this.x *= 0.2F;
                        this.g(☃xxxxxxxxx - ☃, 0.0, ☃xxxxxxxxxx - ☃x);
                        ☃.v *= 0.2F;
                        ☃.x *= 0.2F;
                        ☃.g(☃xxxxxxxxx + ☃, 0.0, ☃xxxxxxxxxx + ☃x);
                     }
                  } else {
                     this.g(-☃, 0.0, -☃x);
                     ☃.g(☃ / 4.0, 0.0, ☃x / 4.0);
                  }
               }
            }
         }
      }
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.e = ☃;
      this.f = ☃;
      this.g = ☃;
      this.h = ☃;
      this.i = ☃;
      this.d = ☃ + 2;
      this.v = this.ar;
      this.w = this.as;
      this.x = this.at;
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.ar = this.v = ☃;
      this.as = this.w = ☃;
      this.at = this.x = ☃;
   }

   public void a(float var1) {
      this.ac.b(19, ☃);
   }

   public float p() {
      return this.ac.d(19);
   }

   public void j(int var1) {
      this.ac.b(17, ☃);
   }

   public int q() {
      return this.ac.c(17);
   }

   public void k(int var1) {
      this.ac.b(18, ☃);
   }

   public int r() {
      return this.ac.c(18);
   }

   public abstract va.a s();

   public alz t() {
      return !this.x() ? this.u() : afh.d(this.H().c(20));
   }

   public alz u() {
      return afi.a.Q();
   }

   public int v() {
      return !this.x() ? this.w() : this.H().c(21);
   }

   public int w() {
      return 6;
   }

   public void a(alz var1) {
      this.H().b(20, afh.f(☃));
      this.a(true);
   }

   public void l(int var1) {
      this.H().b(21, ☃);
      this.a(true);
   }

   public boolean x() {
      return this.H().a(22) == 1;
   }

   public void a(boolean var1) {
      this.H().b(22, (byte)(☃ ? 1 : 0));
   }

   @Override
   public void a(String var1) {
      this.b = ☃;
   }

   @Override
   public String e_() {
      return this.b != null ? this.b : super.e_();
   }

   @Override
   public boolean l_() {
      return this.b != null;
   }

   @Override
   public String aM() {
      return this.b;
   }

   @Override
   public eu f_() {
      if (this.l_()) {
         fa ☃ = new fa(this.b);
         ☃.b().a(this.aQ());
         ☃.b().a(this.aK().toString());
         return ☃;
      } else {
         fb ☃ = new fb(this.e_());
         ☃.b().a(this.aQ());
         ☃.b().a(this.aK().toString());
         return ☃;
      }
   }

   public static enum a {
      a(0, "MinecartRideable"),
      b(1, "MinecartChest"),
      c(2, "MinecartFurnace"),
      d(3, "MinecartTNT"),
      e(4, "MinecartSpawner"),
      f(5, "MinecartHopper"),
      g(6, "MinecartCommandBlock");

      private static final Map<Integer, va.a> h = Maps.newHashMap();
      private final int i;
      private final String j;

      private a(int var3, String var4) {
         this.i = ☃;
         this.j = ☃;
      }

      public int a() {
         return this.i;
      }

      public String b() {
         return this.j;
      }

      public static va.a a(int var0) {
         va.a ☃ = h.get(☃);
         return ☃ == null ? a : ☃;
      }

      static {
         for (va.a ☃ : values()) {
            h.put(☃.a(), ☃);
         }
      }
   }
}
