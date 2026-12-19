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
      super(snowman);
      this.i = new re(snowman != null && snowman.B != null ? snowman.B : null);
      this.bi = new re(snowman != null && snowman.B != null ? snowman.B : null);
      this.a = new qp(this);
      this.f = new qq(this);
      this.g = new qo(this);
      this.b = new qm(this);
      this.h = this.b(snowman);
      this.bk = new ta(this);

      for (int snowman = 0; snowman < this.bj.length; snowman++) {
         this.bj[snowman] = 0.085F;
      }
   }

   @Override
   protected void aX() {
      super.aX();
      this.by().b(vy.b).a(16.0);
   }

   protected sw b(adm var1) {
      return new sv(this, snowman);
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
      this.c = snowman;
   }

   public boolean a(Class<? extends pr> var1) {
      return snowman != vr.class;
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
      String snowman = this.z();
      if (snowman != null) {
         this.a(snowman, this.bB(), this.bC());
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
         int snowman = this.b_;
         zx[] snowmanx = this.as();

         for (int snowmanxx = 0; snowmanxx < snowmanx.length; snowmanxx++) {
            if (snowmanx[snowmanxx] != null && this.bj[snowmanxx] <= 1.0F) {
               snowman += 1 + this.V.nextInt(3);
            }
         }

         return snowman;
      } else {
         return this.b_;
      }
   }

   public void y() {
      if (this.o.D) {
         for (int snowman = 0; snowman < 20; snowman++) {
            double snowmanx = this.V.nextGaussian() * 0.02;
            double snowmanxx = this.V.nextGaussian() * 0.02;
            double snowmanxxx = this.V.nextGaussian() * 0.02;
            double snowmanxxxx = 10.0;
            this.o
               .a(
                  cy.a,
                  this.s + this.V.nextFloat() * this.J * 2.0F - this.J - snowmanx * snowmanxxxx,
                  this.t + this.V.nextFloat() * this.K - snowmanxx * snowmanxxxx,
                  this.u + this.V.nextFloat() * this.J * 2.0F - this.J - snowmanxxx * snowmanxxxx,
                  snowmanx,
                  snowmanxx,
                  snowmanxxx
               );
         }
      } else {
         this.o.a(this, (byte)20);
      }
   }

   @Override
   public void a(byte var1) {
      if (snowman == 20) {
         this.y();
      } else {
         super.a(snowman);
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
      return snowman;
   }

   protected String z() {
      return null;
   }

   protected zw A() {
      return null;
   }

   @Override
   protected void b(boolean var1, int var2) {
      zw snowman = this.A();
      if (snowman != null) {
         int snowmanx = this.V.nextInt(3);
         if (snowman > 0) {
            snowmanx += this.V.nextInt(snowman + 1);
         }

         for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
            this.a(snowman, 1);
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("CanPickUpLoot", this.bY());
      snowman.a("PersistenceRequired", this.bn);
      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.bl.length; snowmanx++) {
         dn snowmanxx = new dn();
         if (this.bl[snowmanx] != null) {
            this.bl[snowmanx].b(snowmanxx);
         }

         snowman.a(snowmanxx);
      }

      snowman.a("Equipment", snowman);
      du snowmanx = new du();

      for (int snowmanxx = 0; snowmanxx < this.bj.length; snowmanxx++) {
         snowmanx.a(new dr(this.bj[snowmanxx]));
      }

      snowman.a("DropChances", snowmanx);
      snowman.a("Leashed", this.bo);
      if (this.bp != null) {
         dn snowmanxx = new dn();
         if (this.bp instanceof pr) {
            snowmanxx.a("UUIDMost", this.bp.aK().getMostSignificantBits());
            snowmanxx.a("UUIDLeast", this.bp.aK().getLeastSignificantBits());
         } else if (this.bp instanceof un) {
            cj snowmanxxx = ((un)this.bp).n();
            snowmanxx.a("X", snowmanxxx.n());
            snowmanxx.a("Y", snowmanxxx.o());
            snowmanxx.a("Z", snowmanxxx.p());
         }

         snowman.a("Leash", snowmanxx);
      }

      if (this.ce()) {
         snowman.a("NoAI", this.ce());
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      if (snowman.b("CanPickUpLoot", 1)) {
         this.j(snowman.n("CanPickUpLoot"));
      }

      this.bn = snowman.n("PersistenceRequired");
      if (snowman.b("Equipment", 9)) {
         du snowman = snowman.c("Equipment", 10);

         for (int snowmanx = 0; snowmanx < this.bl.length; snowmanx++) {
            this.bl[snowmanx] = zx.a(snowman.b(snowmanx));
         }
      }

      if (snowman.b("DropChances", 9)) {
         du snowman = snowman.c("DropChances", 5);

         for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
            this.bj[snowmanx] = snowman.e(snowmanx);
         }
      }

      this.bo = snowman.n("Leashed");
      if (this.bo && snowman.b("Leash", 10)) {
         this.bq = snowman.m("Leash");
      }

      this.k(snowman.n("NoAI"));
   }

   public void n(float var1) {
      this.ba = snowman;
   }

   @Override
   public void k(float var1) {
      super.k(snowman);
      this.n(snowman);
   }

   @Override
   public void m() {
      super.m();
      this.o.B.a("looting");
      if (!this.o.D && this.bY() && !this.aP && this.o.Q().b("mobGriefing")) {
         for (uz snowman : this.o.a(uz.class, this.aR().b(1.0, 0.0, 1.0))) {
            if (!snowman.I && snowman.l() != null && !snowman.s()) {
               this.a(snowman);
            }
         }
      }

      this.o.B.b();
   }

   protected void a(uz var1) {
      zx snowman = snowman.l();
      int snowmanx = c(snowman);
      if (snowmanx > -1) {
         boolean snowmanxx = true;
         zx snowmanxxx = this.p(snowmanx);
         if (snowmanxxx != null) {
            if (snowmanx == 0) {
               if (snowman.b() instanceof aay && !(snowmanxxx.b() instanceof aay)) {
                  snowmanxx = true;
               } else if (snowman.b() instanceof aay && snowmanxxx.b() instanceof aay) {
                  aay snowmanxxxx = (aay)snowman.b();
                  aay snowmanxxxxx = (aay)snowmanxxx.b();
                  if (snowmanxxxx.g() != snowmanxxxxx.g()) {
                     snowmanxx = snowmanxxxx.g() > snowmanxxxxx.g();
                  } else {
                     snowmanxx = snowman.i() > snowmanxxx.i() || snowman.n() && !snowmanxxx.n();
                  }
               } else if (snowman.b() instanceof yt && snowmanxxx.b() instanceof yt) {
                  snowmanxx = snowman.n() && !snowmanxxx.n();
               } else {
                  snowmanxx = false;
               }
            } else if (snowman.b() instanceof yj && !(snowmanxxx.b() instanceof yj)) {
               snowmanxx = true;
            } else if (snowman.b() instanceof yj && snowmanxxx.b() instanceof yj) {
               yj snowmanxxxx = (yj)snowman.b();
               yj snowmanxxxxx = (yj)snowmanxxx.b();
               if (snowmanxxxx.c != snowmanxxxxx.c) {
                  snowmanxx = snowmanxxxx.c > snowmanxxxxx.c;
               } else {
                  snowmanxx = snowman.i() > snowmanxxx.i() || snowman.n() && !snowmanxxx.n();
               }
            } else {
               snowmanxx = false;
            }
         }

         if (snowmanxx && this.a(snowman)) {
            if (snowmanxxx != null && this.V.nextFloat() - 0.1F < this.bj[snowmanx]) {
               this.a(snowmanxxx, 0.0F);
            }

            if (snowman.b() == zy.i && snowman.n() != null) {
               wn snowmanxxxx = this.o.a(snowman.n());
               if (snowmanxxxx != null) {
                  snowmanxxxx.b(mr.x);
               }
            }

            this.c(snowmanx, snowman);
            this.bj[snowmanx] = 2.0F;
            this.bn = true;
            this.a(snowman, 1);
            snowman.J();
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
         pk snowman = this.o.a(this, -1.0);
         if (snowman != null) {
            double snowmanx = snowman.s - this.s;
            double snowmanxx = snowman.t - this.t;
            double snowmanxxx = snowman.u - this.u;
            double snowmanxxxx = snowmanx * snowmanx + snowmanxx * snowmanxx + snowmanxxx * snowmanxxx;
            if (this.C() && snowmanxxxx > 16384.0) {
               this.J();
            }

            if (this.aQ > 600 && this.V.nextInt(800) == 0 && snowmanxxxx > 1024.0 && this.C()) {
               this.J();
            } else if (snowmanxxxx < 1024.0) {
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
      double snowman = snowman.s - this.s;
      double snowmanx = snowman.u - this.u;
      double snowmanxx;
      if (snowman instanceof pr) {
         pr snowmanxxx = (pr)snowman;
         snowmanxx = snowmanxxx.t + snowmanxxx.aS() - (this.t + this.aS());
      } else {
         snowmanxx = (snowman.aR().b + snowman.aR().e) / 2.0 - (this.t + this.aS());
      }

      double snowmanxxx = ns.a(snowman * snowman + snowmanx * snowmanx);
      float snowmanxxxx = (float)(ns.b(snowmanx, snowman) * 180.0 / (float) Math.PI) - 90.0F;
      float snowmanxxxxx = (float)(-(ns.b(snowmanxx, snowmanxxx) * 180.0 / (float) Math.PI));
      this.z = this.b(this.z, snowmanxxxxx, snowman);
      this.y = this.b(this.y, snowmanxxxx, snowman);
   }

   private float b(float var1, float var2, float var3) {
      float snowman = ns.g(snowman - snowman);
      if (snowman > snowman) {
         snowman = snowman;
      }

      if (snowman < -snowman) {
         snowman = -snowman;
      }

      return snowman + snowman;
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
         int snowman = (int)(this.bn() - this.bu() * 0.33F);
         snowman -= (3 - this.o.aa().a()) * 4;
         if (snowman < 0) {
            snowman = 0;
         }

         return snowman + 3;
      }
   }

   @Override
   public zx bA() {
      return this.bl[0];
   }

   @Override
   public zx p(int var1) {
      return this.bl[snowman];
   }

   @Override
   public zx q(int var1) {
      return this.bl[snowman + 1];
   }

   @Override
   public void c(int var1, zx var2) {
      this.bl[snowman] = snowman;
   }

   @Override
   public zx[] as() {
      return this.bl;
   }

   @Override
   protected void a(boolean var1, int var2) {
      for (int snowman = 0; snowman < this.as().length; snowman++) {
         zx snowmanx = this.p(snowman);
         boolean snowmanxx = this.bj[snowman] > 1.0F;
         if (snowmanx != null && (snowman || snowmanxx) && this.V.nextFloat() - snowman * 0.01F < this.bj[snowman]) {
            if (!snowmanxx && snowmanx.e()) {
               int snowmanxxx = Math.max(snowmanx.j() - 25, 1);
               int snowmanxxxx = snowmanx.j() - this.V.nextInt(this.V.nextInt(snowmanxxx) + 1);
               if (snowmanxxxx > snowmanxxx) {
                  snowmanxxxx = snowmanxxx;
               }

               if (snowmanxxxx < 1) {
                  snowmanxxxx = 1;
               }

               snowmanx.b(snowmanxxxx);
            }

            this.a(snowmanx, 0.0F);
         }
      }
   }

   protected void a(ok var1) {
      if (this.V.nextFloat() < 0.15F * snowman.c()) {
         int snowman = this.V.nextInt(2);
         float snowmanx = this.o.aa() == oj.d ? 0.1F : 0.25F;
         if (this.V.nextFloat() < 0.095F) {
            snowman++;
         }

         if (this.V.nextFloat() < 0.095F) {
            snowman++;
         }

         if (this.V.nextFloat() < 0.095F) {
            snowman++;
         }

         for (int snowmanxx = 3; snowmanxx >= 0; snowmanxx--) {
            zx snowmanxxx = this.q(snowmanxx);
            if (snowmanxx < 3 && this.V.nextFloat() < snowmanx) {
               break;
            }

            if (snowmanxxx == null) {
               zw snowmanxxxx = a(snowmanxx + 1, snowman);
               if (snowmanxxxx != null) {
                  this.c(snowmanxx + 1, new zx(snowmanxxxx));
               }
            }
         }
      }
   }

   public static int c(zx var0) {
      if (snowman.b() == zw.a(afi.aU) || snowman.b() == zy.bX) {
         return 4;
      } else {
         if (snowman.b() instanceof yj) {
            switch (((yj)snowman.b()).b) {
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
      switch (snowman) {
         case 4:
            if (snowman == 0) {
               return zy.Q;
            } else if (snowman == 1) {
               return zy.ag;
            } else if (snowman == 2) {
               return zy.U;
            } else if (snowman == 3) {
               return zy.Y;
            } else if (snowman == 4) {
               return zy.ac;
            }
         case 3:
            if (snowman == 0) {
               return zy.R;
            } else if (snowman == 1) {
               return zy.ah;
            } else if (snowman == 2) {
               return zy.V;
            } else if (snowman == 3) {
               return zy.Z;
            } else if (snowman == 4) {
               return zy.ad;
            }
         case 2:
            if (snowman == 0) {
               return zy.S;
            } else if (snowman == 1) {
               return zy.ai;
            } else if (snowman == 2) {
               return zy.W;
            } else if (snowman == 3) {
               return zy.aa;
            } else if (snowman == 4) {
               return zy.ae;
            }
         case 1:
            if (snowman == 0) {
               return zy.T;
            } else if (snowman == 1) {
               return zy.aj;
            } else if (snowman == 2) {
               return zy.X;
            } else if (snowman == 3) {
               return zy.ab;
            } else if (snowman == 4) {
               return zy.af;
            }
         default:
            return null;
      }
   }

   protected void b(ok var1) {
      float snowman = snowman.c();
      if (this.bA() != null && this.V.nextFloat() < 0.25F * snowman) {
         ack.a(this.V, this.bA(), (int)(5.0F + snowman * this.V.nextInt(18)));
      }

      for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
         zx snowmanxx = this.q(snowmanx);
         if (snowmanxx != null && this.V.nextFloat() < 0.5F * snowman) {
            ack.a(this.V, snowmanxx, (int)(5.0F + snowman * this.V.nextInt(18)));
         }
      }
   }

   public pu a(ok var1, pu var2) {
      this.a(vy.b).b(new qd("Random spawn bonus", this.V.nextGaussian() * 0.05, 1));
      return snowman;
   }

   public boolean bW() {
      return false;
   }

   public void bX() {
      this.bn = true;
   }

   public void a(int var1, float var2) {
      this.bj[snowman] = snowman;
   }

   public boolean bY() {
      return this.bm;
   }

   public void j(boolean var1) {
      this.bm = snowman;
   }

   public boolean bZ() {
      return this.bn;
   }

   @Override
   public final boolean e(wn var1) {
      if (this.cc() && this.cd() == snowman) {
         this.a(true, !snowman.bA.d);
         return true;
      } else {
         zx snowman = snowman.bi.h();
         if (snowman != null && snowman.b() == zy.cn && this.cb()) {
            if (!(this instanceof qa) || !((qa)this).cl()) {
               this.a(snowman, true);
               snowman.b--;
               return true;
            }

            if (((qa)this).e(snowman)) {
               this.a(snowman, true);
               snowman.b--;
               return true;
            }
         }

         return this.a(snowman) ? true : super.e(snowman);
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
         if (!this.o.D && snowman) {
            this.a(zy.cn, 1);
         }

         if (!this.o.D && snowman && this.o instanceof le) {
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
      this.bp = snowman;
      if (!this.o.D && snowman && this.o instanceof le) {
         ((le)this.o).s().a(this, new hl(1, this, this.bp));
      }
   }

   private void n() {
      if (this.bo && this.bq != null) {
         if (this.bq.b("UUIDMost", 4) && this.bq.b("UUIDLeast", 4)) {
            UUID snowman = new UUID(this.bq.g("UUIDMost"), this.bq.g("UUIDLeast"));

            for (pr snowmanx : this.o.a(pr.class, this.aR().b(10.0, 10.0, 10.0))) {
               if (snowmanx.aK().equals(snowman)) {
                  this.bp = snowmanx;
                  break;
               }
            }
         } else if (this.bq.b("X", 99) && this.bq.b("Y", 99) && this.bq.b("Z", 99)) {
            cj snowman = new cj(this.bq.f("X"), this.bq.f("Y"), this.bq.f("Z"));
            up snowmanxx = up.b(this.o, snowman);
            if (snowmanxx == null) {
               snowmanxx = up.a(this.o, snowman);
            }

            this.bp = snowmanxx;
         } else {
            this.a(false, true);
         }
      }

      this.bq = null;
   }

   @Override
   public boolean d(int var1, zx var2) {
      int snowman;
      if (snowman == 99) {
         snowman = 0;
      } else {
         snowman = snowman - 100 + 1;
         if (snowman < 0 || snowman >= this.bl.length) {
            return false;
         }
      }

      if (snowman != null && c(snowman) != snowman && (snowman != 4 || !(snowman.b() instanceof yo))) {
         return false;
      } else {
         this.c(snowman, snowman);
         return true;
      }
   }

   @Override
   public boolean bM() {
      return super.bM() && !this.ce();
   }

   public void k(boolean var1) {
      this.ac.b(15, Byte.valueOf((byte)(snowman ? 1 : 0)));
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
