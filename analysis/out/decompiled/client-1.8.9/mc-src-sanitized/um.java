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
      super(snowman);
      this.b(true);
      this.T = this.p();
      this.a(0.5F, 1.975F);
   }

   public um(adm var1, double var2, double var4, double var6) {
      this(snowman);
      this.b(snowman, snowman, snowman);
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
      return this.g[snowman];
   }

   @Override
   public zx q(int var1) {
      return this.g[snowman + 1];
   }

   @Override
   public void c(int var1, zx var2) {
      this.g[snowman] = snowman;
   }

   @Override
   public zx[] as() {
      return this.g;
   }

   @Override
   public boolean d(int var1, zx var2) {
      int snowman;
      if (snowman == 99) {
         snowman = 0;
      } else {
         snowman = snowman - 100 + 1;
         if (snowman < 0 || snowman >= this.g.length) {
            return false;
         }
      }

      if (snowman != null && ps.c(snowman) != snowman && (snowman != 4 || !(snowman.b() instanceof yo))) {
         return false;
      } else {
         this.c(snowman, snowman);
         return true;
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.g.length; snowmanx++) {
         dn snowmanxx = new dn();
         if (this.g[snowmanx] != null) {
            this.g[snowmanx].b(snowmanxx);
         }

         snowman.a(snowmanxx);
      }

      snowman.a("Equipment", snowman);
      if (this.aN() && (this.aM() == null || this.aM().length() == 0)) {
         snowman.a("CustomNameVisible", this.aN());
      }

      snowman.a("Invisible", this.ax());
      snowman.a("Small", this.n());
      snowman.a("ShowArms", this.q());
      snowman.a("DisabledSlots", this.bi);
      snowman.a("NoGravity", this.p());
      snowman.a("NoBasePlate", this.r());
      if (this.s()) {
         snowman.a("Marker", this.s());
      }

      snowman.a("Pose", this.z());
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      if (snowman.b("Equipment", 9)) {
         du snowman = snowman.c("Equipment", 10);

         for (int snowmanx = 0; snowmanx < this.g.length; snowmanx++) {
            this.g[snowmanx] = zx.a(snowman.b(snowmanx));
         }
      }

      this.e(snowman.n("Invisible"));
      this.j(snowman.n("Small"));
      this.l(snowman.n("ShowArms"));
      this.bi = snowman.f("DisabledSlots");
      this.k(snowman.n("NoGravity"));
      this.m(snowman.n("NoBasePlate"));
      this.n(snowman.n("Marker"));
      this.bj = !this.s();
      this.T = this.p();
      dn snowman = snowman.m("Pose");
      this.h(snowman);
   }

   private void h(dn var1) {
      du snowman = snowman.c("Head", 5);
      if (snowman.c() > 0) {
         this.a(new dc(snowman));
      } else {
         this.a(a);
      }

      du snowmanx = snowman.c("Body", 5);
      if (snowmanx.c() > 0) {
         this.b(new dc(snowmanx));
      } else {
         this.b(b);
      }

      du snowmanxx = snowman.c("LeftArm", 5);
      if (snowmanxx.c() > 0) {
         this.c(new dc(snowmanxx));
      } else {
         this.c(c);
      }

      du snowmanxxx = snowman.c("RightArm", 5);
      if (snowmanxxx.c() > 0) {
         this.d(new dc(snowmanxxx));
      } else {
         this.d(d);
      }

      du snowmanxxxx = snowman.c("LeftLeg", 5);
      if (snowmanxxxx.c() > 0) {
         this.e(new dc(snowmanxxxx));
      } else {
         this.e(e);
      }

      du snowmanxxxxx = snowman.c("RightLeg", 5);
      if (snowmanxxxxx.c() > 0) {
         this.f(new dc(snowmanxxxxx));
      } else {
         this.f(f);
      }
   }

   private dn z() {
      dn snowman = new dn();
      if (!a.equals(this.bk)) {
         snowman.a("Head", this.bk.a());
      }

      if (!b.equals(this.bl)) {
         snowman.a("Body", this.bl.a());
      }

      if (!c.equals(this.bm)) {
         snowman.a("LeftArm", this.bm.a());
      }

      if (!d.equals(this.bn)) {
         snowman.a("RightArm", this.bn.a());
      }

      if (!e.equals(this.bo)) {
         snowman.a("LeftLeg", this.bo.a());
      }

      if (!f.equals(this.bp)) {
         snowman.a("RightLeg", this.bp.a());
      }

      return snowman;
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
      List<pk> snowman = this.o.b(this, this.aR());
      if (snowman != null && !snowman.isEmpty()) {
         for (int snowmanx = 0; snowmanx < snowman.size(); snowmanx++) {
            pk snowmanxx = snowman.get(snowmanx);
            if (snowmanxx instanceof va && ((va)snowmanxx).s() == va.a.a && this.h(snowmanxx) <= 0.2) {
               snowmanxx.i(this);
            }
         }
      }
   }

   @Override
   public boolean a(wn var1, aui var2) {
      if (this.s()) {
         return false;
      } else if (!this.o.D && !snowman.v()) {
         int snowman = 0;
         zx snowmanx = snowman.bZ();
         boolean snowmanxx = snowmanx != null;
         if (snowmanxx && snowmanx.b() instanceof yj) {
            yj snowmanxxx = (yj)snowmanx.b();
            if (snowmanxxx.b == 3) {
               snowman = 1;
            } else if (snowmanxxx.b == 2) {
               snowman = 2;
            } else if (snowmanxxx.b == 1) {
               snowman = 3;
            } else if (snowmanxxx.b == 0) {
               snowman = 4;
            }
         }

         if (snowmanxx && (snowmanx.b() == zy.bX || snowmanx.b() == zw.a(afi.aU))) {
            snowman = 4;
         }

         double snowmanxxx = 0.1;
         double snowmanxxxx = 0.9;
         double snowmanxxxxx = 0.4;
         double snowmanxxxxxx = 1.6;
         int snowmanxxxxxxx = 0;
         boolean snowmanxxxxxxxx = this.n();
         double snowmanxxxxxxxxx = snowmanxxxxxxxx ? snowman.b * 2.0 : snowman.b;
         if (snowmanxxxxxxxxx >= 0.1 && snowmanxxxxxxxxx < 0.1 + (snowmanxxxxxxxx ? 0.8 : 0.45) && this.g[1] != null) {
            snowmanxxxxxxx = 1;
         } else if (snowmanxxxxxxxxx >= 0.9 + (snowmanxxxxxxxx ? 0.3 : 0.0) && snowmanxxxxxxxxx < 0.9 + (snowmanxxxxxxxx ? 1.0 : 0.7) && this.g[3] != null) {
            snowmanxxxxxxx = 3;
         } else if (snowmanxxxxxxxxx >= 0.4 && snowmanxxxxxxxxx < 0.4 + (snowmanxxxxxxxx ? 1.0 : 0.8) && this.g[2] != null) {
            snowmanxxxxxxx = 2;
         } else if (snowmanxxxxxxxxx >= 1.6 && this.g[4] != null) {
            snowmanxxxxxxx = 4;
         }

         boolean snowmanxxxxxxxxxx = this.g[snowmanxxxxxxx] != null;
         if ((this.bi & 1 << snowmanxxxxxxx) != 0 || (this.bi & 1 << snowman) != 0) {
            snowmanxxxxxxx = snowman;
            if ((this.bi & 1 << snowman) != 0) {
               if ((this.bi & 1) != 0) {
                  return true;
               }

               snowmanxxxxxxx = 0;
            }
         }

         if (snowmanxx && snowman == 0 && !this.q()) {
            return true;
         } else {
            if (snowmanxx) {
               this.a(snowman, snowman);
            } else if (snowmanxxxxxxxxxx) {
               this.a(snowman, snowmanxxxxxxx);
            }

            return true;
         }
      } else {
         return true;
      }
   }

   private void a(wn var1, int var2) {
      zx snowman = this.g[snowman];
      if (snowman == null || (this.bi & 1 << snowman + 8) == 0) {
         if (snowman != null || (this.bi & 1 << snowman + 16) == 0) {
            int snowmanx = snowman.bi.c;
            zx snowmanxx = snowman.bi.a(snowmanx);
            if (snowman.bA.d && (snowman == null || snowman.b() == zw.a(afi.a)) && snowmanxx != null) {
               zx snowmanxxx = snowmanxx.k();
               snowmanxxx.b = 1;
               this.c(snowman, snowmanxxx);
            } else if (snowmanxx == null || snowmanxx.b <= 1) {
               this.c(snowman, snowmanxx);
               snowman.bi.a(snowmanx, snowman);
            } else if (snowman == null) {
               zx snowmanxxx = snowmanxx.k();
               snowmanxxx.b = 1;
               this.c(snowman, snowmanxxx);
               snowmanxx.b--;
            }
         }
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.o.D) {
         return false;
      } else if (ow.j.equals(snowman)) {
         this.J();
         return false;
      } else if (this.b(snowman) || this.h || this.s()) {
         return false;
      } else if (snowman.c()) {
         this.D();
         this.J();
         return false;
      } else if (ow.a.equals(snowman)) {
         if (!this.at()) {
            this.e(5);
         } else {
            this.a(0.15F);
         }

         return false;
      } else if (ow.c.equals(snowman) && this.bn() > 0.5F) {
         this.a(4.0F);
         return false;
      } else {
         boolean snowman = "arrow".equals(snowman.p());
         boolean snowmanx = "player".equals(snowman.p());
         if (!snowmanx && !snowman) {
            return false;
         } else {
            if (snowman.i() instanceof wq) {
               snowman.i().J();
            }

            if (snowman.j() instanceof wn && !((wn)snowman.j()).bA.e) {
               return false;
            } else if (snowman.u()) {
               this.A();
               this.J();
               return false;
            } else {
               long snowmanxx = this.o.K();
               if (snowmanxx - this.i > 5L && !snowman) {
                  this.i = snowmanxx;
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
      double snowman = this.aR().a() * 4.0;
      if (Double.isNaN(snowman) || snowman == 0.0) {
         snowman = 4.0;
      }

      snowman *= 64.0;
      return snowman < snowman * snowman;
   }

   private void A() {
      if (this.o instanceof le) {
         ((le)this.o).a(cy.M, this.s, this.t + this.K / 1.5, this.u, 10, this.J / 4.0F, this.K / 4.0F, this.J / 4.0F, 0.05, afh.f(afi.f.Q()));
      }
   }

   private void a(float var1) {
      float snowman = this.bn();
      snowman -= snowman;
      if (snowman <= 0.5F) {
         this.D();
         this.J();
      } else {
         this.i(snowman);
      }
   }

   private void C() {
      afh.a(this.o, new cj(this), new zx(zy.cj));
      this.D();
   }

   private void D() {
      for (int snowman = 0; snowman < this.g.length; snowman++) {
         if (this.g[snowman] != null && this.g[snowman].b > 0) {
            if (this.g[snowman] != null) {
               afh.a(this.o, new cj(this).a(), this.g[snowman]);
            }

            this.g[snowman] = null;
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
         super.g(snowman, snowman);
      }
   }

   @Override
   public void t_() {
      super.t_();
      dc snowman = this.ac.h(11);
      if (!this.bk.equals(snowman)) {
         this.a(snowman);
      }

      dc snowmanx = this.ac.h(12);
      if (!this.bl.equals(snowmanx)) {
         this.b(snowmanx);
      }

      dc snowmanxx = this.ac.h(13);
      if (!this.bm.equals(snowmanxx)) {
         this.c(snowmanxx);
      }

      dc snowmanxxx = this.ac.h(14);
      if (!this.bn.equals(snowmanxxx)) {
         this.d(snowmanxxx);
      }

      dc snowmanxxxx = this.ac.h(15);
      if (!this.bo.equals(snowmanxxxx)) {
         this.e(snowmanxxxx);
      }

      dc snowmanxxxxx = this.ac.h(16);
      if (!this.bp.equals(snowmanxxxxx)) {
         this.f(snowmanxxxxx);
      }

      boolean snowmanxxxxxx = this.s();
      if (!this.bj && snowmanxxxxxx) {
         this.a(false);
      } else {
         if (!this.bj || snowmanxxxxxx) {
            return;
         }

         this.a(true);
      }

      this.bj = snowmanxxxxxx;
   }

   private void a(boolean var1) {
      double snowman = this.s;
      double snowmanx = this.t;
      double snowmanxx = this.u;
      if (snowman) {
         this.a(0.5F, 1.975F);
      } else {
         this.a(0.0F, 0.0F);
      }

      this.b(snowman, snowmanx, snowmanxx);
   }

   @Override
   protected void B() {
      this.e(this.h);
   }

   @Override
   public void e(boolean var1) {
      this.h = snowman;
      super.e(snowman);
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
      byte snowman = this.ac.a(10);
      if (snowman) {
         snowman = (byte)(snowman | 1);
      } else {
         snowman = (byte)(snowman & -2);
      }

      this.ac.b(10, snowman);
   }

   public boolean n() {
      return (this.ac.a(10) & 1) != 0;
   }

   private void k(boolean var1) {
      byte snowman = this.ac.a(10);
      if (snowman) {
         snowman = (byte)(snowman | 2);
      } else {
         snowman = (byte)(snowman & -3);
      }

      this.ac.b(10, snowman);
   }

   public boolean p() {
      return (this.ac.a(10) & 2) != 0;
   }

   private void l(boolean var1) {
      byte snowman = this.ac.a(10);
      if (snowman) {
         snowman = (byte)(snowman | 4);
      } else {
         snowman = (byte)(snowman & -5);
      }

      this.ac.b(10, snowman);
   }

   public boolean q() {
      return (this.ac.a(10) & 4) != 0;
   }

   private void m(boolean var1) {
      byte snowman = this.ac.a(10);
      if (snowman) {
         snowman = (byte)(snowman | 8);
      } else {
         snowman = (byte)(snowman & -9);
      }

      this.ac.b(10, snowman);
   }

   public boolean r() {
      return (this.ac.a(10) & 8) != 0;
   }

   private void n(boolean var1) {
      byte snowman = this.ac.a(10);
      if (snowman) {
         snowman = (byte)(snowman | 16);
      } else {
         snowman = (byte)(snowman & -17);
      }

      this.ac.b(10, snowman);
   }

   public boolean s() {
      return (this.ac.a(10) & 16) != 0;
   }

   public void a(dc var1) {
      this.bk = snowman;
      this.ac.b(11, snowman);
   }

   public void b(dc var1) {
      this.bl = snowman;
      this.ac.b(12, snowman);
   }

   public void c(dc var1) {
      this.bm = snowman;
      this.ac.b(13, snowman);
   }

   public void d(dc var1) {
      this.bn = snowman;
      this.ac.b(14, snowman);
   }

   public void e(dc var1) {
      this.bo = snowman;
      this.ac.b(15, snowman);
   }

   public void f(dc var1) {
      this.bp = snowman;
      this.ac.b(16, snowman);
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
