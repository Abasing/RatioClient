import java.util.List;

public class um extends pr {
   private static final dc a = new dc(0.0F, 0.0F, 0.0F);
   private static final dc b = new dc(0.0F, 0.0F, 0.0F);
   private static final dc c = new dc(-10.0F, 0.0F, -10.0F);
   private static final dc d = new dc(-15.0F, 0.0F, 10.0F);
   private static final dc e = new dc(-1.0F, 0.0F, -1.0F);
   private static final dc f = new dc(1.0F, 0.0F, 1.0F);
   private final zx[] g = new zx[5];
   private boolean h;
   private long i;
   private int bi;
   private boolean bj;
   private dc bk = a;
   private dc bl = b;
   private dc bm = c;
   private dc bn = d;
   private dc bo = e;
   private dc bp = f;

   public um(adm var1) {
      super(☃);
      this.b(true);
      this.T = this.p();
      this.a(0.5F, 1.975F);
   }

   public um(adm var1, double var2, double var4, double var6) {
      this(☃);
      this.b(☃, ☃, ☃);
   }

   @Override
   public boolean bM() {
      return super.bM() && !this.p();
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(10, Byte.valueOf((byte)0));
      this.ac.a(11, a);
      this.ac.a(12, b);
      this.ac.a(13, c);
      this.ac.a(14, d);
      this.ac.a(15, e);
      this.ac.a(16, f);
   }

   @Override
   public zx bA() {
      return this.g[0];
   }

   @Override
   public zx p(int var1) {
      return this.g[☃];
   }

   @Override
   public zx q(int var1) {
      return this.g[☃ + 1];
   }

   @Override
   public void c(int var1, zx var2) {
      this.g[☃] = ☃;
   }

   @Override
   public zx[] as() {
      return this.g;
   }

   @Override
   public boolean d(int var1, zx var2) {
      int ☃;
      if (☃ == 99) {
         ☃ = 0;
      } else {
         ☃ = ☃ - 100 + 1;
         if (☃ < 0 || ☃ >= this.g.length) {
            return false;
         }
      }

      if (☃ != null && ps.c(☃) != ☃ && (☃ != 4 || !(☃.b() instanceof yo))) {
         return false;
      } else {
         this.c(☃, ☃);
         return true;
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.g.length; ☃x++) {
         dn ☃xx = new dn();
         if (this.g[☃x] != null) {
            this.g[☃x].b(☃xx);
         }

         ☃.a(☃xx);
      }

      ☃.a("Equipment", ☃);
      if (this.aN() && (this.aM() == null || this.aM().length() == 0)) {
         ☃.a("CustomNameVisible", this.aN());
      }

      ☃.a("Invisible", this.ax());
      ☃.a("Small", this.n());
      ☃.a("ShowArms", this.q());
      ☃.a("DisabledSlots", this.bi);
      ☃.a("NoGravity", this.p());
      ☃.a("NoBasePlate", this.r());
      if (this.s()) {
         ☃.a("Marker", this.s());
      }

      ☃.a("Pose", this.z());
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      if (☃.b("Equipment", 9)) {
         du ☃ = ☃.c("Equipment", 10);

         for (int ☃x = 0; ☃x < this.g.length; ☃x++) {
            this.g[☃x] = zx.a(☃.b(☃x));
         }
      }

      this.e(☃.n("Invisible"));
      this.j(☃.n("Small"));
      this.l(☃.n("ShowArms"));
      this.bi = ☃.f("DisabledSlots");
      this.k(☃.n("NoGravity"));
      this.m(☃.n("NoBasePlate"));
      this.n(☃.n("Marker"));
      this.bj = !this.s();
      this.T = this.p();
      dn ☃ = ☃.m("Pose");
      this.h(☃);
   }

   private void h(dn var1) {
      du ☃ = ☃.c("Head", 5);
      if (☃.c() > 0) {
         this.a(new dc(☃));
      } else {
         this.a(a);
      }

      du ☃x = ☃.c("Body", 5);
      if (☃x.c() > 0) {
         this.b(new dc(☃x));
      } else {
         this.b(b);
      }

      du ☃xx = ☃.c("LeftArm", 5);
      if (☃xx.c() > 0) {
         this.c(new dc(☃xx));
      } else {
         this.c(c);
      }

      du ☃xxx = ☃.c("RightArm", 5);
      if (☃xxx.c() > 0) {
         this.d(new dc(☃xxx));
      } else {
         this.d(d);
      }

      du ☃xxxx = ☃.c("LeftLeg", 5);
      if (☃xxxx.c() > 0) {
         this.e(new dc(☃xxxx));
      } else {
         this.e(e);
      }

      du ☃xxxxx = ☃.c("RightLeg", 5);
      if (☃xxxxx.c() > 0) {
         this.f(new dc(☃xxxxx));
      } else {
         this.f(f);
      }
   }

   private dn z() {
      dn ☃ = new dn();
      if (!a.equals(this.bk)) {
         ☃.a("Head", this.bk.a());
      }

      if (!b.equals(this.bl)) {
         ☃.a("Body", this.bl.a());
      }

      if (!c.equals(this.bm)) {
         ☃.a("LeftArm", this.bm.a());
      }

      if (!d.equals(this.bn)) {
         ☃.a("RightArm", this.bn.a());
      }

      if (!e.equals(this.bo)) {
         ☃.a("LeftLeg", this.bo.a());
      }

      if (!f.equals(this.bp)) {
         ☃.a("RightLeg", this.bp.a());
      }

      return ☃;
   }

   @Override
   public boolean ae() {
      return false;
   }

   @Override
   protected void s(pk var1) {
   }

   @Override
   protected void bL() {
      List<pk> ☃ = this.o.b(this, this.aR());
      if (☃ != null && !☃.isEmpty()) {
         for (int ☃x = 0; ☃x < ☃.size(); ☃x++) {
            pk ☃xx = ☃.get(☃x);
            if (☃xx instanceof va && ((va)☃xx).s() == va.a.a && this.h(☃xx) <= 0.2) {
               ☃xx.i(this);
            }
         }
      }
   }

   @Override
   public boolean a(wn var1, aui var2) {
      if (this.s()) {
         return false;
      } else if (!this.o.D && !☃.v()) {
         int ☃ = 0;
         zx ☃x = ☃.bZ();
         boolean ☃xx = ☃x != null;
         if (☃xx && ☃x.b() instanceof yj) {
            yj ☃xxx = (yj)☃x.b();
            if (☃xxx.b == 3) {
               ☃ = 1;
            } else if (☃xxx.b == 2) {
               ☃ = 2;
            } else if (☃xxx.b == 1) {
               ☃ = 3;
            } else if (☃xxx.b == 0) {
               ☃ = 4;
            }
         }

         if (☃xx && (☃x.b() == zy.bX || ☃x.b() == zw.a(afi.aU))) {
            ☃ = 4;
         }

         double ☃xxx = 0.1;
         double ☃xxxx = 0.9;
         double ☃xxxxx = 0.4;
         double ☃xxxxxx = 1.6;
         int ☃xxxxxxx = 0;
         boolean ☃xxxxxxxx = this.n();
         double ☃xxxxxxxxx = ☃xxxxxxxx ? ☃.b * 2.0 : ☃.b;
         if (☃xxxxxxxxx >= 0.1 && ☃xxxxxxxxx < 0.1 + (☃xxxxxxxx ? 0.8 : 0.45) && this.g[1] != null) {
            ☃xxxxxxx = 1;
         } else if (☃xxxxxxxxx >= 0.9 + (☃xxxxxxxx ? 0.3 : 0.0) && ☃xxxxxxxxx < 0.9 + (☃xxxxxxxx ? 1.0 : 0.7) && this.g[3] != null) {
            ☃xxxxxxx = 3;
         } else if (☃xxxxxxxxx >= 0.4 && ☃xxxxxxxxx < 0.4 + (☃xxxxxxxx ? 1.0 : 0.8) && this.g[2] != null) {
            ☃xxxxxxx = 2;
         } else if (☃xxxxxxxxx >= 1.6 && this.g[4] != null) {
            ☃xxxxxxx = 4;
         }

         boolean ☃xxxxxxxxxx = this.g[☃xxxxxxx] != null;
         if ((this.bi & 1 << ☃xxxxxxx) != 0 || (this.bi & 1 << ☃) != 0) {
            ☃xxxxxxx = ☃;
            if ((this.bi & 1 << ☃) != 0) {
               if ((this.bi & 1) != 0) {
                  return true;
               }

               ☃xxxxxxx = 0;
            }
         }

         if (☃xx && ☃ == 0 && !this.q()) {
            return true;
         } else {
            if (☃xx) {
               this.a(☃, ☃);
            } else if (☃xxxxxxxxxx) {
               this.a(☃, ☃xxxxxxx);
            }

            return true;
         }
      } else {
         return true;
      }
   }

   private void a(wn var1, int var2) {
      zx ☃ = this.g[☃];
      if (☃ == null || (this.bi & 1 << ☃ + 8) == 0) {
         if (☃ != null || (this.bi & 1 << ☃ + 16) == 0) {
            int ☃x = ☃.bi.c;
            zx ☃xx = ☃.bi.a(☃x);
            if (☃.bA.d && (☃ == null || ☃.b() == zw.a(afi.a)) && ☃xx != null) {
               zx ☃xxx = ☃xx.k();
               ☃xxx.b = 1;
               this.c(☃, ☃xxx);
            } else if (☃xx == null || ☃xx.b <= 1) {
               this.c(☃, ☃xx);
               ☃.bi.a(☃x, ☃);
            } else if (☃ == null) {
               zx ☃xxx = ☃xx.k();
               ☃xxx.b = 1;
               this.c(☃, ☃xxx);
               ☃xx.b--;
            }
         }
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.o.D) {
         return false;
      } else if (ow.j.equals(☃)) {
         this.J();
         return false;
      } else if (this.b(☃) || this.h || this.s()) {
         return false;
      } else if (☃.c()) {
         this.D();
         this.J();
         return false;
      } else if (ow.a.equals(☃)) {
         if (!this.at()) {
            this.e(5);
         } else {
            this.a(0.15F);
         }

         return false;
      } else if (ow.c.equals(☃) && this.bn() > 0.5F) {
         this.a(4.0F);
         return false;
      } else {
         boolean ☃ = "arrow".equals(☃.p());
         boolean ☃x = "player".equals(☃.p());
         if (!☃x && !☃) {
            return false;
         } else {
            if (☃.i() instanceof wq) {
               ☃.i().J();
            }

            if (☃.j() instanceof wn && !((wn)☃.j()).bA.e) {
               return false;
            } else if (☃.u()) {
               this.A();
               this.J();
               return false;
            } else {
               long ☃xx = this.o.K();
               if (☃xx - this.i > 5L && !☃) {
                  this.i = ☃xx;
               } else {
                  this.C();
                  this.A();
                  this.J();
               }

               return false;
            }
         }
      }
   }

   @Override
   public boolean a(double var1) {
      double ☃ = this.aR().a() * 4.0;
      if (Double.isNaN(☃) || ☃ == 0.0) {
         ☃ = 4.0;
      }

      ☃ *= 64.0;
      return ☃ < ☃ * ☃;
   }

   private void A() {
      if (this.o instanceof le) {
         ((le)this.o).a(cy.M, this.s, this.t + this.K / 1.5, this.u, 10, this.J / 4.0F, this.K / 4.0F, this.J / 4.0F, 0.05, afh.f(afi.f.Q()));
      }
   }

   private void a(float var1) {
      float ☃ = this.bn();
      ☃ -= ☃;
      if (☃ <= 0.5F) {
         this.D();
         this.J();
      } else {
         this.i(☃);
      }
   }

   private void C() {
      afh.a(this.o, new cj(this), new zx(zy.cj));
      this.D();
   }

   private void D() {
      for (int ☃ = 0; ☃ < this.g.length; ☃++) {
         if (this.g[☃] != null && this.g[☃].b > 0) {
            if (this.g[☃] != null) {
               afh.a(this.o, new cj(this).a(), this.g[☃]);
            }

            this.g[☃] = null;
         }
      }
   }

   @Override
   protected float h(float var1, float var2) {
      this.aJ = this.A;
      this.aI = this.y;
      return 0.0F;
   }

   @Override
   public float aS() {
      return this.j_() ? this.K * 0.5F : this.K * 0.9F;
   }

   @Override
   public void g(float var1, float var2) {
      if (!this.p()) {
         super.g(☃, ☃);
      }
   }

   @Override
   public void t_() {
      super.t_();
      dc ☃ = this.ac.h(11);
      if (!this.bk.equals(☃)) {
         this.a(☃);
      }

      dc ☃x = this.ac.h(12);
      if (!this.bl.equals(☃x)) {
         this.b(☃x);
      }

      dc ☃xx = this.ac.h(13);
      if (!this.bm.equals(☃xx)) {
         this.c(☃xx);
      }

      dc ☃xxx = this.ac.h(14);
      if (!this.bn.equals(☃xxx)) {
         this.d(☃xxx);
      }

      dc ☃xxxx = this.ac.h(15);
      if (!this.bo.equals(☃xxxx)) {
         this.e(☃xxxx);
      }

      dc ☃xxxxx = this.ac.h(16);
      if (!this.bp.equals(☃xxxxx)) {
         this.f(☃xxxxx);
      }

      boolean ☃xxxxxx = this.s();
      if (!this.bj && ☃xxxxxx) {
         this.a(false);
      } else {
         if (!this.bj || ☃xxxxxx) {
            return;
         }

         this.a(true);
      }

      this.bj = ☃xxxxxx;
   }

   private void a(boolean var1) {
      double ☃ = this.s;
      double ☃x = this.t;
      double ☃xx = this.u;
      if (☃) {
         this.a(0.5F, 1.975F);
      } else {
         this.a(0.0F, 0.0F);
      }

      this.b(☃, ☃x, ☃xx);
   }

   @Override
   protected void B() {
      this.e(this.h);
   }

   @Override
   public void e(boolean var1) {
      this.h = ☃;
      super.e(☃);
   }

   @Override
   public boolean j_() {
      return this.n();
   }

   @Override
   public void G() {
      this.J();
   }

   @Override
   public boolean aW() {
      return this.ax();
   }

   private void j(boolean var1) {
      byte ☃ = this.ac.a(10);
      if (☃) {
         ☃ = (byte)(☃ | 1);
      } else {
         ☃ = (byte)(☃ & -2);
      }

      this.ac.b(10, ☃);
   }

   public boolean n() {
      return (this.ac.a(10) & 1) != 0;
   }

   private void k(boolean var1) {
      byte ☃ = this.ac.a(10);
      if (☃) {
         ☃ = (byte)(☃ | 2);
      } else {
         ☃ = (byte)(☃ & -3);
      }

      this.ac.b(10, ☃);
   }

   public boolean p() {
      return (this.ac.a(10) & 2) != 0;
   }

   private void l(boolean var1) {
      byte ☃ = this.ac.a(10);
      if (☃) {
         ☃ = (byte)(☃ | 4);
      } else {
         ☃ = (byte)(☃ & -5);
      }

      this.ac.b(10, ☃);
   }

   public boolean q() {
      return (this.ac.a(10) & 4) != 0;
   }

   private void m(boolean var1) {
      byte ☃ = this.ac.a(10);
      if (☃) {
         ☃ = (byte)(☃ | 8);
      } else {
         ☃ = (byte)(☃ & -9);
      }

      this.ac.b(10, ☃);
   }

   public boolean r() {
      return (this.ac.a(10) & 8) != 0;
   }

   private void n(boolean var1) {
      byte ☃ = this.ac.a(10);
      if (☃) {
         ☃ = (byte)(☃ | 16);
      } else {
         ☃ = (byte)(☃ & -17);
      }

      this.ac.b(10, ☃);
   }

   public boolean s() {
      return (this.ac.a(10) & 16) != 0;
   }

   public void a(dc var1) {
      this.bk = ☃;
      this.ac.b(11, ☃);
   }

   public void b(dc var1) {
      this.bl = ☃;
      this.ac.b(12, ☃);
   }

   public void c(dc var1) {
      this.bm = ☃;
      this.ac.b(13, ☃);
   }

   public void d(dc var1) {
      this.bn = ☃;
      this.ac.b(14, ☃);
   }

   public void e(dc var1) {
      this.bo = ☃;
      this.ac.b(15, ☃);
   }

   public void f(dc var1) {
      this.bp = ☃;
      this.ac.b(16, ☃);
   }

   public dc t() {
      return this.bk;
   }

   public dc u() {
      return this.bl;
   }

   public dc v() {
      return this.bm;
   }

   public dc w() {
      return this.bn;
   }

   public dc x() {
      return this.bo;
   }

   public dc y() {
      return this.bp;
   }

   @Override
   public boolean ad() {
      return super.ad() && !this.s();
   }
}
