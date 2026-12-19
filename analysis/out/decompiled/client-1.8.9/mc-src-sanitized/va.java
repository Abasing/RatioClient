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
      super(snowman);
      this.k = true;
      this.a(0.98F, 0.7F);
   }

   public static va a(adm var0, double var1, double var3, double var5, va.a var7) {
      switch (snowman) {
         case b:
            return new vb(snowman, snowman, snowman, snowman);
         case c:
            return new ve(snowman, snowman, snowman, snowman);
         case d:
            return new vi(snowman, snowman, snowman, snowman);
         case e:
            return new vh(snowman, snowman, snowman, snowman);
         case f:
            return new vf(snowman, snowman, snowman, snowman);
         case g:
            return new vc(snowman, snowman, snowman, snowman);
         default:
            return new vg(snowman, snowman, snowman, snowman);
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
      return snowman.ae() ? snowman.aR() : null;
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
      this(snowman);
      this.b(snowman, snowman, snowman);
      this.v = 0.0;
      this.w = 0.0;
      this.x = 0.0;
      this.p = snowman;
      this.q = snowman;
      this.r = snowman;
   }

   @Override
   public double an() {
      return 0.0;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.o.D || this.I) {
         return true;
      } else if (this.b(snowman)) {
         return false;
      } else {
         this.k(-this.r());
         this.j(10);
         this.ac();
         this.a(this.p() + snowman * 10.0F);
         boolean snowman = snowman.j() instanceof wn && ((wn)snowman.j()).bA.d;
         if (snowman || this.p() > 40.0F) {
            if (this.l != null) {
               this.l.a(null);
            }

            if (snowman && !this.l_()) {
               this.J();
            } else {
               this.a(snowman);
            }
         }

         return true;
      }
   }

   public void a(ow var1) {
      this.J();
      if (this.o.Q().b("doEntityDrops")) {
         zx snowman = new zx(zy.az, 1);
         if (this.b != null) {
            snowman.c(this.b);
         }

         this.a(snowman, 0.0F);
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

      if (this.o.D) {
         if (this.d > 0) {
            double snowmanxx = this.s + (this.e - this.s) / this.d;
            double snowmanxxx = this.t + (this.f - this.t) / this.d;
            double snowmanxxxx = this.u + (this.g - this.u) / this.d;
            double snowmanxxxxx = ns.g(this.h - this.y);
            this.y = (float)(this.y + snowmanxxxxx / this.d);
            this.z = (float)(this.z + (this.i - this.z) / this.d);
            this.d--;
            this.b(snowmanxx, snowmanxxx, snowmanxxxx);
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
         int snowmanxx = ns.c(this.s);
         int snowmanxxx = ns.c(this.t);
         int snowmanxxxx = ns.c(this.u);
         if (afe.e(this.o, new cj(snowmanxx, snowmanxxx - 1, snowmanxxxx))) {
            snowmanxxx--;
         }

         cj snowmanxxxxx = new cj(snowmanxx, snowmanxxx, snowmanxxxx);
         alz snowmanxxxxxx = this.o.p(snowmanxxxxx);
         if (afe.d(snowmanxxxxxx)) {
            this.a(snowmanxxxxx, snowmanxxxxxx);
            if (snowmanxxxxxx.c() == afi.cs) {
               this.a(snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxxx.b(ais.N));
            }
         } else {
            this.n();
         }

         this.Q();
         this.z = 0.0F;
         double snowmanxxxxxxx = this.p - this.s;
         double snowmanxxxxxxxx = this.r - this.u;
         if (snowmanxxxxxxx * snowmanxxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxx > 0.001) {
            this.y = (float)(ns.b(snowmanxxxxxxxx, snowmanxxxxxxx) * 180.0 / Math.PI);
            if (this.a) {
               this.y += 180.0F;
            }
         }

         double snowmanxxxxxxxxx = ns.g(this.y - this.A);
         if (snowmanxxxxxxxxx < -170.0 || snowmanxxxxxxxxx >= 170.0) {
            this.y += 180.0F;
            this.a = !this.a;
         }

         this.b(this.y, this.z);

         for (pk snowmanxxxxxxxxxx : this.o.b(this, this.aR().b(0.2F, 0.0, 0.2F))) {
            if (snowmanxxxxxxxxxx != this.l && snowmanxxxxxxxxxx.ae() && snowmanxxxxxxxxxx instanceof va) {
               snowmanxxxxxxxxxx.i(this);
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
      double snowman = this.m();
      this.v = ns.a(this.v, -snowman, snowman);
      this.x = ns.a(this.x, -snowman, snowman);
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
      aui snowman = this.k(this.s, this.t, this.u);
      this.t = snowman.o();
      boolean snowmanx = false;
      boolean snowmanxx = false;
      afe snowmanxxx = (afe)snowman.c();
      if (snowmanxxx == afi.D) {
         snowmanx = snowman.b(ais.N);
         snowmanxx = !snowmanx;
      }

      double snowmanxxxx = 0.0078125;
      afe.b snowmanxxxxx = snowman.b(snowmanxxx.n());
      switch (snowmanxxxxx) {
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

      int[][] snowmanxxxx = c[snowmanxxxxx.a()];
      double snowmanxxxxx = snowmanxxxx[1][0] - snowmanxxxx[0][0];
      double snowmanxxxxxx = snowmanxxxx[1][2] - snowmanxxxx[0][2];
      double snowmanxxxxxxx = Math.sqrt(snowmanxxxxx * snowmanxxxxx + snowmanxxxxxx * snowmanxxxxxx);
      double snowmanxxxxxxxx = this.v * snowmanxxxxx + this.x * snowmanxxxxxx;
      if (snowmanxxxxxxxx < 0.0) {
         snowmanxxxxx = -snowmanxxxxx;
         snowmanxxxxxx = -snowmanxxxxxx;
      }

      double snowmanxxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
      if (snowmanxxxxxxxxx > 2.0) {
         snowmanxxxxxxxxx = 2.0;
      }

      this.v = snowmanxxxxxxxxx * snowmanxxxxx / snowmanxxxxxxx;
      this.x = snowmanxxxxxxxxx * snowmanxxxxxx / snowmanxxxxxxx;
      if (this.l instanceof pr) {
         double snowmanxxxxxxxxxx = ((pr)this.l).ba;
         if (snowmanxxxxxxxxxx > 0.0) {
            double snowmanxxxxxxxxxxx = -Math.sin(this.l.y * (float) Math.PI / 180.0F);
            double snowmanxxxxxxxxxxxx = Math.cos(this.l.y * (float) Math.PI / 180.0F);
            double snowmanxxxxxxxxxxxxx = this.v * this.v + this.x * this.x;
            if (snowmanxxxxxxxxxxxxx < 0.01) {
               this.v += snowmanxxxxxxxxxxx * 0.1;
               this.x += snowmanxxxxxxxxxxxx * 0.1;
               snowmanxx = false;
            }
         }
      }

      if (snowmanxx) {
         double snowmanxxxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         if (snowmanxxxxxxxxxx < 0.03) {
            this.v *= 0.0;
            this.w *= 0.0;
            this.x *= 0.0;
         } else {
            this.v *= 0.5;
            this.w *= 0.0;
            this.x *= 0.5;
         }
      }

      double snowmanxxxxxxxxxx = 0.0;
      double snowmanxxxxxxxxxxx = snowman.n() + 0.5 + snowmanxxxx[0][0] * 0.5;
      double snowmanxxxxxxxxxxxx = snowman.p() + 0.5 + snowmanxxxx[0][2] * 0.5;
      double snowmanxxxxxxxxxxxxx = snowman.n() + 0.5 + snowmanxxxx[1][0] * 0.5;
      double snowmanxxxxxxxxxxxxxx = snowman.p() + 0.5 + snowmanxxxx[1][2] * 0.5;
      snowmanxxxxx = snowmanxxxxxxxxxxxxx - snowmanxxxxxxxxxxx;
      snowmanxxxxxx = snowmanxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxx;
      if (snowmanxxxxx == 0.0) {
         this.s = snowman.n() + 0.5;
         snowmanxxxxxxxxxx = this.u - snowman.p();
      } else if (snowmanxxxxxx == 0.0) {
         this.u = snowman.p() + 0.5;
         snowmanxxxxxxxxxx = this.s - snowman.n();
      } else {
         double snowmanxxxxxxxxxxxxxxx = this.s - snowmanxxxxxxxxxxx;
         double snowmanxxxxxxxxxxxxxxxx = this.u - snowmanxxxxxxxxxxxx;
         snowmanxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxx * snowmanxxxxx + snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxx) * 2.0;
      }

      this.s = snowmanxxxxxxxxxxx + snowmanxxxxx * snowmanxxxxxxxxxx;
      this.u = snowmanxxxxxxxxxxxx + snowmanxxxxxx * snowmanxxxxxxxxxx;
      this.b(this.s, this.t, this.u);
      double snowmanxxxxxxxxxxxxxxx = this.v;
      double snowmanxxxxxxxxxxxxxxxx = this.x;
      if (this.l != null) {
         snowmanxxxxxxxxxxxxxxx *= 0.75;
         snowmanxxxxxxxxxxxxxxxx *= 0.75;
      }

      double snowmanxxxxxxxxxxxxxxxxx = this.m();
      snowmanxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxxx, -snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx);
      snowmanxxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxxxx, -snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx);
      this.d(snowmanxxxxxxxxxxxxxxx, 0.0, snowmanxxxxxxxxxxxxxxxx);
      if (snowmanxxxx[0][1] != 0 && ns.c(this.s) - snowman.n() == snowmanxxxx[0][0] && ns.c(this.u) - snowman.p() == snowmanxxxx[0][2]) {
         this.b(this.s, this.t + snowmanxxxx[0][1], this.u);
      } else if (snowmanxxxx[1][1] != 0 && ns.c(this.s) - snowman.n() == snowmanxxxx[1][0] && ns.c(this.u) - snowman.p() == snowmanxxxx[1][2]) {
         this.b(this.s, this.t + snowmanxxxx[1][1], this.u);
      }

      this.o();
      aui snowmanxxxxxxxxxxxxxxxxxx = this.k(this.s, this.t, this.u);
      if (snowmanxxxxxxxxxxxxxxxxxx != null && snowman != null) {
         double snowmanxxxxxxxxxxxxxxxxxxx = (snowman.b - snowmanxxxxxxxxxxxxxxxxxx.b) * 0.05;
         snowmanxxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         if (snowmanxxxxxxxxx > 0.0) {
            this.v = this.v / snowmanxxxxxxxxx * (snowmanxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx);
            this.x = this.x / snowmanxxxxxxxxx * (snowmanxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx);
         }

         this.b(this.s, snowmanxxxxxxxxxxxxxxxxxx.b, this.u);
      }

      int snowmanxxxxxxxxxxxxxxxxxxx = ns.c(this.s);
      int snowmanxxxxxxxxxxxxxxxxxxxx = ns.c(this.u);
      if (snowmanxxxxxxxxxxxxxxxxxxx != snowman.n() || snowmanxxxxxxxxxxxxxxxxxxxx != snowman.p()) {
         snowmanxxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         this.v = snowmanxxxxxxxxx * (snowmanxxxxxxxxxxxxxxxxxxx - snowman.n());
         this.x = snowmanxxxxxxxxx * (snowmanxxxxxxxxxxxxxxxxxxxx - snowman.p());
      }

      if (snowmanx) {
         double snowmanxxxxxxxxxxxxxxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         if (snowmanxxxxxxxxxxxxxxxxxxxxx > 0.01) {
            double snowmanxxxxxxxxxxxxxxxxxxxxxx = 0.06;
            this.v = this.v + this.v / snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx;
            this.x = this.x + this.x / snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx;
         } else if (snowmanxxxxx == afe.b.b) {
            if (this.o.p(snowman.e()).c().v()) {
               this.v = 0.02;
            } else if (this.o.p(snowman.f()).c().v()) {
               this.v = -0.02;
            }
         } else if (snowmanxxxxx == afe.b.a) {
            if (this.o.p(snowman.c()).c().v()) {
               this.x = 0.02;
            } else if (this.o.p(snowman.d()).c().v()) {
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
      this.s = snowman;
      this.t = snowman;
      this.u = snowman;
      float snowman = this.J / 2.0F;
      float snowmanx = this.K;
      this.a(new aug(snowman - snowman, snowman, snowman - snowman, snowman + snowman, snowman + snowmanx, snowman + snowman));
   }

   public aui a(double var1, double var3, double var5, double var7) {
      int snowman = ns.c(snowman);
      int snowmanx = ns.c(snowman);
      int snowmanxx = ns.c(snowman);
      if (afe.e(this.o, new cj(snowman, snowmanx - 1, snowmanxx))) {
         snowmanx--;
      }

      alz snowmanxxx = this.o.p(new cj(snowman, snowmanx, snowmanxx));
      if (afe.d(snowmanxxx)) {
         afe.b snowmanxxxx = snowmanxxx.b(((afe)snowmanxxx.c()).n());
         snowman = snowmanx;
         if (snowmanxxxx.c()) {
            snowman = snowmanx + 1;
         }

         int[][] snowmanxxxxx = c[snowmanxxxx.a()];
         double snowmanxxxxxx = snowmanxxxxx[1][0] - snowmanxxxxx[0][0];
         double snowmanxxxxxxx = snowmanxxxxx[1][2] - snowmanxxxxx[0][2];
         double snowmanxxxxxxxx = Math.sqrt(snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxx * snowmanxxxxxxx);
         snowmanxxxxxx /= snowmanxxxxxxxx;
         snowmanxxxxxxx /= snowmanxxxxxxxx;
         snowman += snowmanxxxxxx * snowman;
         snowman += snowmanxxxxxxx * snowman;
         if (snowmanxxxxx[0][1] != 0 && ns.c(snowman) - snowman == snowmanxxxxx[0][0] && ns.c(snowman) - snowmanxx == snowmanxxxxx[0][2]) {
            snowman += snowmanxxxxx[0][1];
         } else if (snowmanxxxxx[1][1] != 0 && ns.c(snowman) - snowman == snowmanxxxxx[1][0] && ns.c(snowman) - snowmanxx == snowmanxxxxx[1][2]) {
            snowman += snowmanxxxxx[1][1];
         }

         return this.k(snowman, snowman, snowman);
      } else {
         return null;
      }
   }

   public aui k(double var1, double var3, double var5) {
      int snowman = ns.c(snowman);
      int snowmanx = ns.c(snowman);
      int snowmanxx = ns.c(snowman);
      if (afe.e(this.o, new cj(snowman, snowmanx - 1, snowmanxx))) {
         snowmanx--;
      }

      alz snowmanxxx = this.o.p(new cj(snowman, snowmanx, snowmanxx));
      if (afe.d(snowmanxxx)) {
         afe.b snowmanxxxx = snowmanxxx.b(((afe)snowmanxxx.c()).n());
         int[][] snowmanxxxxx = c[snowmanxxxx.a()];
         double snowmanxxxxxx = 0.0;
         double snowmanxxxxxxx = snowman + 0.5 + snowmanxxxxx[0][0] * 0.5;
         double snowmanxxxxxxxx = snowmanx + 0.0625 + snowmanxxxxx[0][1] * 0.5;
         double snowmanxxxxxxxxx = snowmanxx + 0.5 + snowmanxxxxx[0][2] * 0.5;
         double snowmanxxxxxxxxxx = snowman + 0.5 + snowmanxxxxx[1][0] * 0.5;
         double snowmanxxxxxxxxxxx = snowmanx + 0.0625 + snowmanxxxxx[1][1] * 0.5;
         double snowmanxxxxxxxxxxxx = snowmanxx + 0.5 + snowmanxxxxx[1][2] * 0.5;
         double snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxx - snowmanxxxxxxx;
         double snowmanxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxx - snowmanxxxxxxxx) * 2.0;
         double snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx - snowmanxxxxxxxxx;
         if (snowmanxxxxxxxxxxxxx == 0.0) {
            snowman = snowman + 0.5;
            snowmanxxxxxx = snowman - snowmanxx;
         } else if (snowmanxxxxxxxxxxxxxxx == 0.0) {
            snowman = snowmanxx + 0.5;
            snowmanxxxxxx = snowman - snowman;
         } else {
            double snowmanxxxxxxxxxxxxxxxx = snowman - snowmanxxxxxxx;
            double snowmanxxxxxxxxxxxxxxxxx = snowman - snowmanxxxxxxxxx;
            snowmanxxxxxx = (snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx) * 2.0;
         }

         snowman = snowmanxxxxxxx + snowmanxxxxxxxxxxxxx * snowmanxxxxxx;
         snowman = snowmanxxxxxxxx + snowmanxxxxxxxxxxxxxx * snowmanxxxxxx;
         snowman = snowmanxxxxxxxxx + snowmanxxxxxxxxxxxxxxx * snowmanxxxxxx;
         if (snowmanxxxxxxxxxxxxxx < 0.0) {
            snowman++;
         }

         if (snowmanxxxxxxxxxxxxxx > 0.0) {
            snowman += 0.5;
         }

         return new aui(snowman, snowman, snowman);
      } else {
         return null;
      }
   }

   @Override
   protected void a(dn var1) {
      if (snowman.n("CustomDisplayTile")) {
         int snowman = snowman.f("DisplayData");
         if (snowman.b("DisplayTile", 8)) {
            afh snowmanx = afh.b(snowman.j("DisplayTile"));
            if (snowmanx == null) {
               this.a(afi.a.Q());
            } else {
               this.a(snowmanx.a(snowman));
            }
         } else {
            afh snowmanx = afh.c(snowman.f("DisplayTile"));
            if (snowmanx == null) {
               this.a(afi.a.Q());
            } else {
               this.a(snowmanx.a(snowman));
            }
         }

         this.l(snowman.f("DisplayOffset"));
      }

      if (snowman.b("CustomName", 8) && snowman.j("CustomName").length() > 0) {
         this.b = snowman.j("CustomName");
      }
   }

   @Override
   protected void b(dn var1) {
      if (this.x()) {
         snowman.a("CustomDisplayTile", true);
         alz snowman = this.t();
         jy snowmanx = afh.c.c(snowman.c());
         snowman.a("DisplayTile", snowmanx == null ? "" : snowmanx.toString());
         snowman.a("DisplayData", snowman.c().c(snowman));
         snowman.a("DisplayOffset", this.v());
      }

      if (this.b != null && this.b.length() > 0) {
         snowman.a("CustomName", this.b);
      }
   }

   @Override
   public void i(pk var1) {
      if (!this.o.D) {
         if (!snowman.T && !this.T) {
            if (snowman != this.l) {
               if (snowman instanceof pr
                  && !(snowman instanceof wn)
                  && !(snowman instanceof ty)
                  && this.s() == va.a.a
                  && this.v * this.v + this.x * this.x > 0.01
                  && this.l == null
                  && snowman.m == null) {
                  snowman.a(this);
               }

               double snowman = snowman.s - this.s;
               double snowmanx = snowman.u - this.u;
               double snowmanxx = snowman * snowman + snowmanx * snowmanx;
               if (snowmanxx >= 1.0E-4F) {
                  snowmanxx = ns.a(snowmanxx);
                  snowman /= snowmanxx;
                  snowmanx /= snowmanxx;
                  double snowmanxxx = 1.0 / snowmanxx;
                  if (snowmanxxx > 1.0) {
                     snowmanxxx = 1.0;
                  }

                  snowman *= snowmanxxx;
                  snowmanx *= snowmanxxx;
                  snowman *= 0.1F;
                  snowmanx *= 0.1F;
                  snowman *= 1.0F - this.U;
                  snowmanx *= 1.0F - this.U;
                  snowman *= 0.5;
                  snowmanx *= 0.5;
                  if (snowman instanceof va) {
                     double snowmanxxxx = snowman.s - this.s;
                     double snowmanxxxxx = snowman.u - this.u;
                     aui snowmanxxxxxx = new aui(snowmanxxxx, 0.0, snowmanxxxxx).a();
                     aui snowmanxxxxxxx = new aui(ns.b(this.y * (float) Math.PI / 180.0F), 0.0, ns.a(this.y * (float) Math.PI / 180.0F)).a();
                     double snowmanxxxxxxxx = Math.abs(snowmanxxxxxx.b(snowmanxxxxxxx));
                     if (snowmanxxxxxxxx < 0.8F) {
                        return;
                     }

                     double snowmanxxxxxxxxx = snowman.v + this.v;
                     double snowmanxxxxxxxxxx = snowman.x + this.x;
                     if (((va)snowman).s() == va.a.c && this.s() != va.a.c) {
                        this.v *= 0.2F;
                        this.x *= 0.2F;
                        this.g(snowman.v - snowman, 0.0, snowman.x - snowmanx);
                        snowman.v *= 0.95F;
                        snowman.x *= 0.95F;
                     } else if (((va)snowman).s() != va.a.c && this.s() == va.a.c) {
                        snowman.v *= 0.2F;
                        snowman.x *= 0.2F;
                        snowman.g(this.v + snowman, 0.0, this.x + snowmanx);
                        this.v *= 0.95F;
                        this.x *= 0.95F;
                     } else {
                        snowmanxxxxxxxxx /= 2.0;
                        snowmanxxxxxxxxxx /= 2.0;
                        this.v *= 0.2F;
                        this.x *= 0.2F;
                        this.g(snowmanxxxxxxxxx - snowman, 0.0, snowmanxxxxxxxxxx - snowmanx);
                        snowman.v *= 0.2F;
                        snowman.x *= 0.2F;
                        snowman.g(snowmanxxxxxxxxx + snowman, 0.0, snowmanxxxxxxxxxx + snowmanx);
                     }
                  } else {
                     this.g(-snowman, 0.0, -snowmanx);
                     snowman.g(snowman / 4.0, 0.0, snowmanx / 4.0);
                  }
               }
            }
         }
      }
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.e = snowman;
      this.f = snowman;
      this.g = snowman;
      this.h = snowman;
      this.i = snowman;
      this.d = snowman + 2;
      this.v = this.ar;
      this.w = this.as;
      this.x = this.at;
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.ar = this.v = snowman;
      this.as = this.w = snowman;
      this.at = this.x = snowman;
   }

   public void a(float var1) {
      this.ac.b(19, snowman);
   }

   public float p() {
      return this.ac.d(19);
   }

   public void j(int var1) {
      this.ac.b(17, snowman);
   }

   public int q() {
      return this.ac.c(17);
   }

   public void k(int var1) {
      this.ac.b(18, snowman);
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
      this.H().b(20, afh.f(snowman));
      this.a(true);
   }

   public void l(int var1) {
      this.H().b(21, snowman);
      this.a(true);
   }

   public boolean x() {
      return this.H().a(22) == 1;
   }

   public void a(boolean var1) {
      this.H().b(22, (byte)(snowman ? 1 : 0));
   }

   @Override
   public void a(String var1) {
      this.b = snowman;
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
         fa snowman = new fa(this.b);
         snowman.b().a(this.aQ());
         snowman.b().a(this.aK().toString());
         return snowman;
      } else {
         fb snowman = new fb(this.e_());
         snowman.b().a(this.aQ());
         snowman.b().a(this.aK().toString());
         return snowman;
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
         this.i = snowman;
         this.j = snowman;
      }

      public int a() {
         return this.i;
      }

      public String b() {
         return this.j;
      }

      public static va.a a(int var0) {
         va.a snowman = h.get(snowman);
         return snowman == null ? a : snowman;
      }

      static {
         for (va.a snowman : values()) {
            h.put(snowman.a(), snowman);
         }
      }
   }
}
