import java.util.UUID;

public abstract class ps extends pr {
   public int a_;
   protected int b_;
   private qp a;
   protected qq f;
   protected qo g;
   private qm b;
   protected sw h;
   protected final re i;
   protected final re bi;
   private pr c;
   private ta bk;
   private zx[] bl = new zx[5];
   protected float[] bj = new float[5];
   private boolean bm;
   private boolean bn;
   private boolean bo;
   private pk bp;
   private dn bq;

   public ps(adm var1) {
      super(☃);
      this.i = new re(☃ != null && ☃.B != null ? ☃.B : null);
      this.bi = new re(☃ != null && ☃.B != null ? ☃.B : null);
      this.a = new qp(this);
      this.f = new qq(this);
      this.g = new qo(this);
      this.b = new qm(this);
      this.h = this.b(☃);
      this.bk = new ta(this);

      for (int ☃ = 0; ☃ < this.bj.length; ☃++) {
         this.bj[☃] = 0.085F;
      }
   }

   @Override
   protected void aX() {
      super.aX();
      this.by().b(vy.b).a(16.0);
   }

   protected sw b(adm var1) {
      return new sv(this, ☃);
   }

   public qp p() {
      return this.a;
   }

   public qq q() {
      return this.f;
   }

   public qo r() {
      return this.g;
   }

   public sw s() {
      return this.h;
   }

   public ta t() {
      return this.bk;
   }

   public pr u() {
      return this.c;
   }

   public void d(pr var1) {
      this.c = ☃;
   }

   public boolean a(Class<? extends pr> var1) {
      return ☃ != vr.class;
   }

   public void v() {
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(15, Byte.valueOf((byte)0));
   }

   public int w() {
      return 80;
   }

   public void x() {
      String ☃ = this.z();
      if (☃ != null) {
         this.a(☃, this.bB(), this.bC());
      }
   }

   @Override
   public void K() {
      super.K();
      this.o.B.a("mobBaseTick");
      if (this.ai() && this.V.nextInt(1000) < this.a_++) {
         this.a_ = -this.w();
         this.x();
      }

      this.o.B.b();
   }

   @Override
   protected int b(wn var1) {
      if (this.b_ > 0) {
         int ☃ = this.b_;
         zx[] ☃x = this.as();

         for (int ☃xx = 0; ☃xx < ☃x.length; ☃xx++) {
            if (☃x[☃xx] != null && this.bj[☃xx] <= 1.0F) {
               ☃ += 1 + this.V.nextInt(3);
            }
         }

         return ☃;
      } else {
         return this.b_;
      }
   }

   public void y() {
      if (this.o.D) {
         for (int ☃ = 0; ☃ < 20; ☃++) {
            double ☃x = this.V.nextGaussian() * 0.02;
            double ☃xx = this.V.nextGaussian() * 0.02;
            double ☃xxx = this.V.nextGaussian() * 0.02;
            double ☃xxxx = 10.0;
            this.o
               .a(
                  cy.a,
                  this.s + this.V.nextFloat() * this.J * 2.0F - this.J - ☃x * ☃xxxx,
                  this.t + this.V.nextFloat() * this.K - ☃xx * ☃xxxx,
                  this.u + this.V.nextFloat() * this.J * 2.0F - this.J - ☃xxx * ☃xxxx,
                  ☃x,
                  ☃xx,
                  ☃xxx
               );
         }
      } else {
         this.o.a(this, (byte)20);
      }
   }

   @Override
   public void a(byte var1) {
      if (☃ == 20) {
         this.y();
      } else {
         super.a(☃);
      }
   }

   @Override
   public void t_() {
      super.t_();
      if (!this.o.D) {
         this.ca();
      }
   }

   @Override
   protected float h(float var1, float var2) {
      this.b.a();
      return ☃;
   }

   protected String z() {
      return null;
   }

   protected zw A() {
      return null;
   }

   @Override
   protected void b(boolean var1, int var2) {
      zw ☃ = this.A();
      if (☃ != null) {
         int ☃x = this.V.nextInt(3);
         if (☃ > 0) {
            ☃x += this.V.nextInt(☃ + 1);
         }

         for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
            this.a(☃, 1);
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("CanPickUpLoot", this.bY());
      ☃.a("PersistenceRequired", this.bn);
      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.bl.length; ☃x++) {
         dn ☃xx = new dn();
         if (this.bl[☃x] != null) {
            this.bl[☃x].b(☃xx);
         }

         ☃.a(☃xx);
      }

      ☃.a("Equipment", ☃);
      du ☃x = new du();

      for (int ☃xx = 0; ☃xx < this.bj.length; ☃xx++) {
         ☃x.a(new dr(this.bj[☃xx]));
      }

      ☃.a("DropChances", ☃x);
      ☃.a("Leashed", this.bo);
      if (this.bp != null) {
         dn ☃xx = new dn();
         if (this.bp instanceof pr) {
            ☃xx.a("UUIDMost", this.bp.aK().getMostSignificantBits());
            ☃xx.a("UUIDLeast", this.bp.aK().getLeastSignificantBits());
         } else if (this.bp instanceof un) {
            cj ☃xxx = ((un)this.bp).n();
            ☃xx.a("X", ☃xxx.n());
            ☃xx.a("Y", ☃xxx.o());
            ☃xx.a("Z", ☃xxx.p());
         }

         ☃.a("Leash", ☃xx);
      }

      if (this.ce()) {
         ☃.a("NoAI", this.ce());
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      if (☃.b("CanPickUpLoot", 1)) {
         this.j(☃.n("CanPickUpLoot"));
      }

      this.bn = ☃.n("PersistenceRequired");
      if (☃.b("Equipment", 9)) {
         du ☃ = ☃.c("Equipment", 10);

         for (int ☃x = 0; ☃x < this.bl.length; ☃x++) {
            this.bl[☃x] = zx.a(☃.b(☃x));
         }
      }

      if (☃.b("DropChances", 9)) {
         du ☃ = ☃.c("DropChances", 5);

         for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
            this.bj[☃x] = ☃.e(☃x);
         }
      }

      this.bo = ☃.n("Leashed");
      if (this.bo && ☃.b("Leash", 10)) {
         this.bq = ☃.m("Leash");
      }

      this.k(☃.n("NoAI"));
   }

   public void n(float var1) {
      this.ba = ☃;
   }

   @Override
   public void k(float var1) {
      super.k(☃);
      this.n(☃);
   }

   @Override
   public void m() {
      super.m();
      this.o.B.a("looting");
      if (!this.o.D && this.bY() && !this.aP && this.o.Q().b("mobGriefing")) {
         for (uz ☃ : this.o.a(uz.class, this.aR().b(1.0, 0.0, 1.0))) {
            if (!☃.I && ☃.l() != null && !☃.s()) {
               this.a(☃);
            }
         }
      }

      this.o.B.b();
   }

   protected void a(uz var1) {
      zx ☃ = ☃.l();
      int ☃x = c(☃);
      if (☃x > -1) {
         boolean ☃xx = true;
         zx ☃xxx = this.p(☃x);
         if (☃xxx != null) {
            if (☃x == 0) {
               if (☃.b() instanceof aay && !(☃xxx.b() instanceof aay)) {
                  ☃xx = true;
               } else if (☃.b() instanceof aay && ☃xxx.b() instanceof aay) {
                  aay ☃xxxx = (aay)☃.b();
                  aay ☃xxxxx = (aay)☃xxx.b();
                  if (☃xxxx.g() != ☃xxxxx.g()) {
                     ☃xx = ☃xxxx.g() > ☃xxxxx.g();
                  } else {
                     ☃xx = ☃.i() > ☃xxx.i() || ☃.n() && !☃xxx.n();
                  }
               } else if (☃.b() instanceof yt && ☃xxx.b() instanceof yt) {
                  ☃xx = ☃.n() && !☃xxx.n();
               } else {
                  ☃xx = false;
               }
            } else if (☃.b() instanceof yj && !(☃xxx.b() instanceof yj)) {
               ☃xx = true;
            } else if (☃.b() instanceof yj && ☃xxx.b() instanceof yj) {
               yj ☃xxxx = (yj)☃.b();
               yj ☃xxxxx = (yj)☃xxx.b();
               if (☃xxxx.c != ☃xxxxx.c) {
                  ☃xx = ☃xxxx.c > ☃xxxxx.c;
               } else {
                  ☃xx = ☃.i() > ☃xxx.i() || ☃.n() && !☃xxx.n();
               }
            } else {
               ☃xx = false;
            }
         }

         if (☃xx && this.a(☃)) {
            if (☃xxx != null && this.V.nextFloat() - 0.1F < this.bj[☃x]) {
               this.a(☃xxx, 0.0F);
            }

            if (☃.b() == zy.i && ☃.n() != null) {
               wn ☃xxxx = this.o.a(☃.n());
               if (☃xxxx != null) {
                  ☃xxxx.b(mr.x);
               }
            }

            this.c(☃x, ☃);
            this.bj[☃x] = 2.0F;
            this.bn = true;
            this.a(☃, 1);
            ☃.J();
         }
      }
   }

   protected boolean a(zx var1) {
      return true;
   }

   protected boolean C() {
      return true;
   }

   protected void D() {
      if (this.bn) {
         this.aQ = 0;
      } else {
         pk ☃ = this.o.a(this, -1.0);
         if (☃ != null) {
            double ☃x = ☃.s - this.s;
            double ☃xx = ☃.t - this.t;
            double ☃xxx = ☃.u - this.u;
            double ☃xxxx = ☃x * ☃x + ☃xx * ☃xx + ☃xxx * ☃xxx;
            if (this.C() && ☃xxxx > 16384.0) {
               this.J();
            }

            if (this.aQ > 600 && this.V.nextInt(800) == 0 && ☃xxxx > 1024.0 && this.C()) {
               this.J();
            } else if (☃xxxx < 1024.0) {
               this.aQ = 0;
            }
         }
      }
   }

   @Override
   protected final void bK() {
      this.aQ++;
      this.o.B.a("checkDespawn");
      this.D();
      this.o.B.b();
      this.o.B.a("sensing");
      this.bk.a();
      this.o.B.b();
      this.o.B.a("targetSelector");
      this.bi.a();
      this.o.B.b();
      this.o.B.a("goalSelector");
      this.i.a();
      this.o.B.b();
      this.o.B.a("navigation");
      this.h.k();
      this.o.B.b();
      this.o.B.a("mob tick");
      this.E();
      this.o.B.b();
      this.o.B.a("controls");
      this.o.B.a("move");
      this.f.c();
      this.o.B.c("look");
      this.a.a();
      this.o.B.c("jump");
      this.g.b();
      this.o.B.b();
      this.o.B.b();
   }

   protected void E() {
   }

   public int bQ() {
      return 40;
   }

   public void a(pk var1, float var2, float var3) {
      double ☃ = ☃.s - this.s;
      double ☃x = ☃.u - this.u;
      double ☃xx;
      if (☃ instanceof pr) {
         pr ☃xxx = (pr)☃;
         ☃xx = ☃xxx.t + ☃xxx.aS() - (this.t + this.aS());
      } else {
         ☃xx = (☃.aR().b + ☃.aR().e) / 2.0 - (this.t + this.aS());
      }

      double ☃xxx = ns.a(☃ * ☃ + ☃x * ☃x);
      float ☃xxxx = (float)(ns.b(☃x, ☃) * 180.0 / (float) Math.PI) - 90.0F;
      float ☃xxxxx = (float)(-(ns.b(☃xx, ☃xxx) * 180.0 / (float) Math.PI));
      this.z = this.b(this.z, ☃xxxxx, ☃);
      this.y = this.b(this.y, ☃xxxx, ☃);
   }

   private float b(float var1, float var2, float var3) {
      float ☃ = ns.g(☃ - ☃);
      if (☃ > ☃) {
         ☃ = ☃;
      }

      if (☃ < -☃) {
         ☃ = -☃;
      }

      return ☃ + ☃;
   }

   public boolean bR() {
      return true;
   }

   public boolean bS() {
      return this.o.a(this.aR(), this) && this.o.a(this, this.aR()).isEmpty() && !this.o.d(this.aR());
   }

   public float bT() {
      return 1.0F;
   }

   public int bV() {
      return 4;
   }

   @Override
   public int aE() {
      if (this.u() == null) {
         return 3;
      } else {
         int ☃ = (int)(this.bn() - this.bu() * 0.33F);
         ☃ -= (3 - this.o.aa().a()) * 4;
         if (☃ < 0) {
            ☃ = 0;
         }

         return ☃ + 3;
      }
   }

   @Override
   public zx bA() {
      return this.bl[0];
   }

   @Override
   public zx p(int var1) {
      return this.bl[☃];
   }

   @Override
   public zx q(int var1) {
      return this.bl[☃ + 1];
   }

   @Override
   public void c(int var1, zx var2) {
      this.bl[☃] = ☃;
   }

   @Override
   public zx[] as() {
      return this.bl;
   }

   @Override
   protected void a(boolean var1, int var2) {
      for (int ☃ = 0; ☃ < this.as().length; ☃++) {
         zx ☃x = this.p(☃);
         boolean ☃xx = this.bj[☃] > 1.0F;
         if (☃x != null && (☃ || ☃xx) && this.V.nextFloat() - ☃ * 0.01F < this.bj[☃]) {
            if (!☃xx && ☃x.e()) {
               int ☃xxx = Math.max(☃x.j() - 25, 1);
               int ☃xxxx = ☃x.j() - this.V.nextInt(this.V.nextInt(☃xxx) + 1);
               if (☃xxxx > ☃xxx) {
                  ☃xxxx = ☃xxx;
               }

               if (☃xxxx < 1) {
                  ☃xxxx = 1;
               }

               ☃x.b(☃xxxx);
            }

            this.a(☃x, 0.0F);
         }
      }
   }

   protected void a(ok var1) {
      if (this.V.nextFloat() < 0.15F * ☃.c()) {
         int ☃ = this.V.nextInt(2);
         float ☃x = this.o.aa() == oj.d ? 0.1F : 0.25F;
         if (this.V.nextFloat() < 0.095F) {
            ☃++;
         }

         if (this.V.nextFloat() < 0.095F) {
            ☃++;
         }

         if (this.V.nextFloat() < 0.095F) {
            ☃++;
         }

         for (int ☃xx = 3; ☃xx >= 0; ☃xx--) {
            zx ☃xxx = this.q(☃xx);
            if (☃xx < 3 && this.V.nextFloat() < ☃x) {
               break;
            }

            if (☃xxx == null) {
               zw ☃xxxx = a(☃xx + 1, ☃);
               if (☃xxxx != null) {
                  this.c(☃xx + 1, new zx(☃xxxx));
               }
            }
         }
      }
   }

   public static int c(zx var0) {
      if (☃.b() == zw.a(afi.aU) || ☃.b() == zy.bX) {
         return 4;
      } else {
         if (☃.b() instanceof yj) {
            switch (((yj)☃.b()).b) {
               case 0:
                  return 4;
               case 1:
                  return 3;
               case 2:
                  return 2;
               case 3:
                  return 1;
            }
         }

         return 0;
      }
   }

   public static zw a(int var0, int var1) {
      switch (☃) {
         case 4:
            if (☃ == 0) {
               return zy.Q;
            } else if (☃ == 1) {
               return zy.ag;
            } else if (☃ == 2) {
               return zy.U;
            } else if (☃ == 3) {
               return zy.Y;
            } else if (☃ == 4) {
               return zy.ac;
            }
         case 3:
            if (☃ == 0) {
               return zy.R;
            } else if (☃ == 1) {
               return zy.ah;
            } else if (☃ == 2) {
               return zy.V;
            } else if (☃ == 3) {
               return zy.Z;
            } else if (☃ == 4) {
               return zy.ad;
            }
         case 2:
            if (☃ == 0) {
               return zy.S;
            } else if (☃ == 1) {
               return zy.ai;
            } else if (☃ == 2) {
               return zy.W;
            } else if (☃ == 3) {
               return zy.aa;
            } else if (☃ == 4) {
               return zy.ae;
            }
         case 1:
            if (☃ == 0) {
               return zy.T;
            } else if (☃ == 1) {
               return zy.aj;
            } else if (☃ == 2) {
               return zy.X;
            } else if (☃ == 3) {
               return zy.ab;
            } else if (☃ == 4) {
               return zy.af;
            }
         default:
            return null;
      }
   }

   protected void b(ok var1) {
      float ☃ = ☃.c();
      if (this.bA() != null && this.V.nextFloat() < 0.25F * ☃) {
         ack.a(this.V, this.bA(), (int)(5.0F + ☃ * this.V.nextInt(18)));
      }

      for (int ☃x = 0; ☃x < 4; ☃x++) {
         zx ☃xx = this.q(☃x);
         if (☃xx != null && this.V.nextFloat() < 0.5F * ☃) {
            ack.a(this.V, ☃xx, (int)(5.0F + ☃ * this.V.nextInt(18)));
         }
      }
   }

   public pu a(ok var1, pu var2) {
      this.a(vy.b).b(new qd("Random spawn bonus", this.V.nextGaussian() * 0.05, 1));
      return ☃;
   }

   public boolean bW() {
      return false;
   }

   public void bX() {
      this.bn = true;
   }

   public void a(int var1, float var2) {
      this.bj[☃] = ☃;
   }

   public boolean bY() {
      return this.bm;
   }

   public void j(boolean var1) {
      this.bm = ☃;
   }

   public boolean bZ() {
      return this.bn;
   }

   @Override
   public final boolean e(wn var1) {
      if (this.cc() && this.cd() == ☃) {
         this.a(true, !☃.bA.d);
         return true;
      } else {
         zx ☃ = ☃.bi.h();
         if (☃ != null && ☃.b() == zy.cn && this.cb()) {
            if (!(this instanceof qa) || !((qa)this).cl()) {
               this.a(☃, true);
               ☃.b--;
               return true;
            }

            if (((qa)this).e(☃)) {
               this.a(☃, true);
               ☃.b--;
               return true;
            }
         }

         return this.a(☃) ? true : super.e(☃);
      }
   }

   protected boolean a(wn var1) {
      return false;
   }

   protected void ca() {
      if (this.bq != null) {
         this.n();
      }

      if (this.bo) {
         if (!this.ai()) {
            this.a(true, true);
         }

         if (this.bp == null || this.bp.I) {
            this.a(true, true);
         }
      }
   }

   public void a(boolean var1, boolean var2) {
      if (this.bo) {
         this.bo = false;
         this.bp = null;
         if (!this.o.D && ☃) {
            this.a(zy.cn, 1);
         }

         if (!this.o.D && ☃ && this.o instanceof le) {
            ((le)this.o).s().a(this, new hl(1, this, null));
         }
      }
   }

   public boolean cb() {
      return !this.cc() && !(this instanceof vq);
   }

   public boolean cc() {
      return this.bo;
   }

   public pk cd() {
      return this.bp;
   }

   public void a(pk var1, boolean var2) {
      this.bo = true;
      this.bp = ☃;
      if (!this.o.D && ☃ && this.o instanceof le) {
         ((le)this.o).s().a(this, new hl(1, this, this.bp));
      }
   }

   private void n() {
      if (this.bo && this.bq != null) {
         if (this.bq.b("UUIDMost", 4) && this.bq.b("UUIDLeast", 4)) {
            UUID ☃ = new UUID(this.bq.g("UUIDMost"), this.bq.g("UUIDLeast"));

            for (pr ☃x : this.o.a(pr.class, this.aR().b(10.0, 10.0, 10.0))) {
               if (☃x.aK().equals(☃)) {
                  this.bp = ☃x;
                  break;
               }
            }
         } else if (this.bq.b("X", 99) && this.bq.b("Y", 99) && this.bq.b("Z", 99)) {
            cj ☃ = new cj(this.bq.f("X"), this.bq.f("Y"), this.bq.f("Z"));
            up ☃xx = up.b(this.o, ☃);
            if (☃xx == null) {
               ☃xx = up.a(this.o, ☃);
            }

            this.bp = ☃xx;
         } else {
            this.a(false, true);
         }
      }

      this.bq = null;
   }

   @Override
   public boolean d(int var1, zx var2) {
      int ☃;
      if (☃ == 99) {
         ☃ = 0;
      } else {
         ☃ = ☃ - 100 + 1;
         if (☃ < 0 || ☃ >= this.bl.length) {
            return false;
         }
      }

      if (☃ != null && c(☃) != ☃ && (☃ != 4 || !(☃.b() instanceof yo))) {
         return false;
      } else {
         this.c(☃, ☃);
         return true;
      }
   }

   @Override
   public boolean bM() {
      return super.bM() && !this.ce();
   }

   public void k(boolean var1) {
      this.ac.b(15, Byte.valueOf((byte)(☃ ? 1 : 0)));
   }

   public boolean ce() {
      return this.ac.a(15) != 0;
   }

   public static enum a {
      a,
      b,
      c;
   }
}
