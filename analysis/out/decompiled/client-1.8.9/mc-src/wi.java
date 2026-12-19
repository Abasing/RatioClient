import java.util.Random;

public class wi extends ph implements acy, wh {
   private int bn;
   private boolean bo;
   private boolean bp;
   tf bm;
   private wn bq;
   private ada br;
   private int bs;
   private boolean bt;
   private boolean bu;
   private int bv;
   private String bw;
   private int bx;
   private int by;
   private boolean bz;
   private boolean bA;
   private oq bB = new oq("Items", false, 8);
   private static final wi.f[][][][] bC = new wi.f[][][][]{
      {
            {
                  {new wi.a(zy.O, new wi.g(18, 22)), new wi.a(zy.bS, new wi.g(15, 19)), new wi.a(zy.bR, new wi.g(15, 19)), new wi.e(zy.P, new wi.g(-4, -2))},
                  {new wi.a(zw.a(afi.aU), new wi.g(8, 13)), new wi.e(zy.ca, new wi.g(-3, -2))},
                  {new wi.a(zw.a(afi.bk), new wi.g(7, 12)), new wi.e(zy.e, new wi.g(-5, -7))},
                  {new wi.e(zy.bc, new wi.g(-6, -10)), new wi.e(zy.aZ, new wi.g(1, 1))}
            },
            {
                  {new wi.a(zy.F, new wi.g(15, 20)), new wi.a(zy.h, new wi.g(16, 24)), new wi.d(zy.aU, new wi.g(6, 6), zy.aV, new wi.g(6, 6))},
                  {new wi.c(zy.aR, new wi.g(7, 8))}
            },
            {
                  {new wi.a(zw.a(afi.L), new wi.g(16, 22)), new wi.e(zy.be, new wi.g(3, 4))},
                  {
                        new wi.e(new zx(zw.a(afi.L), 1, 0), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 1), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 2), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 3), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 4), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 5), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 6), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 7), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 8), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 9), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 10), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 11), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 12), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 13), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 14), new wi.g(1, 2)),
                        new wi.e(new zx(zw.a(afi.L), 1, 15), new wi.g(1, 2))
                  }
            },
            {
                  {new wi.a(zy.F, new wi.g(15, 20)), new wi.e(zy.g, new wi.g(-12, -8))},
                  {new wi.e(zy.f, new wi.g(2, 3)), new wi.d(zw.a(afi.n), new wi.g(10, 10), zy.ak, new wi.g(6, 10))}
            }
      },
      {
            {
                  {new wi.a(zy.aK, new wi.g(24, 36)), new wi.b()},
                  {new wi.a(zy.aL, new wi.g(8, 10)), new wi.e(zy.aQ, new wi.g(10, 12)), new wi.e(zw.a(afi.X), new wi.g(3, 4))},
                  {new wi.a(zy.bN, new wi.g(2, 2)), new wi.e(zy.aS, new wi.g(10, 12)), new wi.e(zw.a(afi.w), new wi.g(-5, -3))},
                  {new wi.b()},
                  {new wi.b()},
                  {new wi.e(zy.co, new wi.g(20, 22))}
            }
      },
      {
            {
                  {new wi.a(zy.bt, new wi.g(36, 40)), new wi.a(zy.k, new wi.g(8, 10))},
                  {new wi.e(zy.aC, new wi.g(-4, -1)), new wi.e(new zx(zy.aW, 1, zd.l.b()), new wi.g(-2, -1))},
                  {new wi.e(zy.bH, new wi.g(7, 11)), new wi.e(zw.a(afi.aX), new wi.g(-3, -1))},
                  {new wi.e(zy.bK, new wi.g(3, 11))}
            }
      },
      {
            {
                  {new wi.a(zy.h, new wi.g(16, 24)), new wi.e(zy.Y, new wi.g(4, 6))},
                  {new wi.a(zy.j, new wi.g(7, 9)), new wi.e(zy.Z, new wi.g(10, 14))},
                  {new wi.a(zy.i, new wi.g(3, 4)), new wi.c(zy.ad, new wi.g(16, 19))},
                  {new wi.e(zy.X, new wi.g(5, 7)), new wi.e(zy.W, new wi.g(9, 11)), new wi.e(zy.U, new wi.g(5, 7)), new wi.e(zy.V, new wi.g(11, 15))}
            },
            {
                  {new wi.a(zy.h, new wi.g(16, 24)), new wi.e(zy.c, new wi.g(6, 8))},
                  {new wi.a(zy.j, new wi.g(7, 9)), new wi.c(zy.l, new wi.g(9, 10))},
                  {new wi.a(zy.i, new wi.g(3, 4)), new wi.c(zy.u, new wi.g(12, 15)), new wi.c(zy.x, new wi.g(9, 12))}
            },
            {
                  {new wi.a(zy.h, new wi.g(16, 24)), new wi.c(zy.a, new wi.g(5, 7))},
                  {new wi.a(zy.j, new wi.g(7, 9)), new wi.c(zy.b, new wi.g(9, 11))},
                  {new wi.a(zy.i, new wi.g(3, 4)), new wi.c(zy.w, new wi.g(12, 15))}
            }
      },
      {
            {
                  {new wi.a(zy.al, new wi.g(14, 18)), new wi.a(zy.bk, new wi.g(14, 18))},
                  {new wi.a(zy.h, new wi.g(16, 24)), new wi.e(zy.am, new wi.g(-7, -5)), new wi.e(zy.bl, new wi.g(-8, -6))}
            },
            {{new wi.a(zy.aF, new wi.g(9, 12)), new wi.e(zy.S, new wi.g(2, 4))}, {new wi.c(zy.R, new wi.g(7, 12))}, {new wi.e(zy.aA, new wi.g(8, 10))}}
      }
   };

   public wi(adm var1) {
      this(☃, 0);
   }

   public wi(adm var1, int var2) {
      super(☃);
      this.r(☃);
      this.a(0.6F, 1.8F);
      ((sv)this.s()).b(true);
      ((sv)this.s()).a(true);
      this.i.a(0, new ra(this));
      this.i.a(1, new qs<>(this, we.class, 8.0F, 0.6, 0.6));
      this.i.a(1, new si(this));
      this.i.a(1, new rj(this));
      this.i.a(2, new rm(this));
      this.i.a(3, new sb(this));
      this.i.a(4, new ru(this, true));
      this.i.a(5, new rp(this, 0.6));
      this.i.a(6, new rk(this));
      this.i.a(7, new sg(this));
      this.i.a(9, new rg(this, wn.class, 3.0F, 1.0F));
      this.i.a(9, new sj(this));
      this.i.a(9, new rz(this, 0.6));
      this.i.a(10, new ri(this, ps.class, 8.0F));
      this.j(true);
   }

   private void cv() {
      if (!this.bA) {
         this.bA = true;
         if (this.j_()) {
            this.i.a(8, new rw(this, 0.32));
         } else if (this.cl() == 0) {
            this.i.a(6, new rf(this, 0.6));
         }
      }
   }

   @Override
   protected void n() {
      if (this.cl() == 0) {
         this.i.a(8, new rf(this, 0.6));
      }

      super.n();
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.d).a(0.5);
   }

   @Override
   protected void E() {
      if (--this.bn <= 0) {
         cj ☃ = new cj(this);
         this.o.ae().a(☃);
         this.bn = 70 + this.V.nextInt(50);
         this.bm = this.o.ae().a(☃, 32);
         if (this.bm == null) {
            this.cj();
         } else {
            cj ☃x = this.bm.a();
            this.a(☃x, (int)(this.bm.b() * 1.0F));
            if (this.bz) {
               this.bz = false;
               this.bm.b(5);
            }
         }
      }

      if (!this.co() && this.bs > 0) {
         this.bs--;
         if (this.bs <= 0) {
            if (this.bt) {
               for (acz ☃ : this.br) {
                  if (☃.h()) {
                     ☃.a(this.V.nextInt(6) + this.V.nextInt(6) + 2);
                  }
               }

               this.cw();
               this.bt = false;
               if (this.bm != null && this.bw != null) {
                  this.o.a(this, (byte)14);
                  this.bm.a(this.bw, 1);
               }
            }

            this.c(new pf(pe.l.H, 200, 0));
         }
      }

      super.E();
   }

   @Override
   public boolean a(wn var1) {
      zx ☃ = ☃.bi.h();
      boolean ☃x = ☃ != null && ☃.b() == zy.bJ;
      if (!☃x && this.ai() && !this.co() && !this.j_()) {
         if (!this.o.D && (this.br == null || this.br.size() > 0)) {
            this.a_(☃);
            ☃.a((acy)this);
         }

         ☃.b(na.F);
         return true;
      } else {
         return super.a(☃);
      }
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Integer.valueOf(0));
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("Profession", this.cl());
      ☃.a("Riches", this.bv);
      ☃.a("Career", this.bx);
      ☃.a("CareerLevel", this.by);
      ☃.a("Willing", this.bu);
      if (this.br != null) {
         ☃.a("Offers", this.br.a());
      }

      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.bB.o_(); ☃x++) {
         zx ☃xx = this.bB.a(☃x);
         if (☃xx != null) {
            ☃.a(☃xx.b(new dn()));
         }
      }

      ☃.a("Inventory", ☃);
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.r(☃.f("Profession"));
      this.bv = ☃.f("Riches");
      this.bx = ☃.f("Career");
      this.by = ☃.f("CareerLevel");
      this.bu = ☃.n("Willing");
      if (☃.b("Offers", 10)) {
         dn ☃ = ☃.m("Offers");
         this.br = new ada(☃);
      }

      du ☃ = ☃.c("Inventory", 10);

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         zx ☃xx = zx.a(☃.b(☃x));
         if (☃xx != null) {
            this.bB.a(☃xx);
         }
      }

      this.j(true);
      this.cv();
   }

   @Override
   protected boolean C() {
      return false;
   }

   @Override
   protected String z() {
      return this.co() ? "mob.villager.haggle" : "mob.villager.idle";
   }

   @Override
   protected String bo() {
      return "mob.villager.hit";
   }

   @Override
   protected String bp() {
      return "mob.villager.death";
   }

   public void r(int var1) {
      this.ac.b(16, ☃);
   }

   public int cl() {
      return Math.max(this.ac.c(16) % 5, 0);
   }

   public boolean cm() {
      return this.bo;
   }

   public void l(boolean var1) {
      this.bo = ☃;
   }

   public void m(boolean var1) {
      this.bp = ☃;
   }

   public boolean cn() {
      return this.bp;
   }

   @Override
   public void b(pr var1) {
      super.b(☃);
      if (this.bm != null && ☃ != null) {
         this.bm.a(☃);
         if (☃ instanceof wn) {
            int ☃ = -1;
            if (this.j_()) {
               ☃ = -3;
            }

            this.bm.a(☃.e_(), ☃);
            if (this.ai()) {
               this.o.a(this, (byte)13);
            }
         }
      }
   }

   @Override
   public void a(ow var1) {
      if (this.bm != null) {
         pk ☃ = ☃.j();
         if (☃ != null) {
            if (☃ instanceof wn) {
               this.bm.a(☃.e_(), -2);
            } else if (☃ instanceof vq) {
               this.bm.h();
            }
         } else {
            wn ☃x = this.o.a(this, 16.0);
            if (☃x != null) {
               this.bm.h();
            }
         }
      }

      super.a(☃);
   }

   @Override
   public void a_(wn var1) {
      this.bq = ☃;
   }

   @Override
   public wn v_() {
      return this.bq;
   }

   public boolean co() {
      return this.bq != null;
   }

   public boolean n(boolean var1) {
      if (!this.bu && ☃ && this.cr()) {
         boolean ☃ = false;

         for (int ☃x = 0; ☃x < this.bB.o_(); ☃x++) {
            zx ☃xx = this.bB.a(☃x);
            if (☃xx != null) {
               if (☃xx.b() == zy.P && ☃xx.b >= 3) {
                  ☃ = true;
                  this.bB.a(☃x, 3);
               } else if ((☃xx.b() == zy.bS || ☃xx.b() == zy.bR) && ☃xx.b >= 12) {
                  ☃ = true;
                  this.bB.a(☃x, 12);
               }
            }

            if (☃) {
               this.o.a(this, (byte)18);
               this.bu = true;
               break;
            }
         }
      }

      return this.bu;
   }

   public void o(boolean var1) {
      this.bu = ☃;
   }

   @Override
   public void a(acz var1) {
      ☃.g();
      this.a_ = -this.w();
      this.a("mob.villager.yes", this.bB(), this.bC());
      int ☃ = 3 + this.V.nextInt(4);
      if (☃.e() == 1 || this.V.nextInt(5) == 0) {
         this.bs = 40;
         this.bt = true;
         this.bu = true;
         if (this.bq != null) {
            this.bw = this.bq.e_();
         } else {
            this.bw = null;
         }

         ☃ += 5;
      }

      if (☃.a().b() == zy.bO) {
         this.bv = this.bv + ☃.a().b;
      }

      if (☃.j()) {
         this.o.d(new pp(this.o, this.s, this.t + 0.5, this.u, ☃));
      }
   }

   @Override
   public void a_(zx var1) {
      if (!this.o.D && this.a_ > -this.w() + 20) {
         this.a_ = -this.w();
         if (☃ != null) {
            this.a("mob.villager.yes", this.bB(), this.bC());
         } else {
            this.a("mob.villager.no", this.bB(), this.bC());
         }
      }
   }

   @Override
   public ada b_(wn var1) {
      if (this.br == null) {
         this.cw();
      }

      return this.br;
   }

   private void cw() {
      wi.f[][][] ☃ = bC[this.cl()];
      if (this.bx != 0 && this.by != 0) {
         this.by++;
      } else {
         this.bx = this.V.nextInt(☃.length) + 1;
         this.by = 1;
      }

      if (this.br == null) {
         this.br = new ada();
      }

      int ☃x = this.bx - 1;
      int ☃xx = this.by - 1;
      wi.f[][] ☃xxx = ☃[☃x];
      if (☃xx >= 0 && ☃xx < ☃xxx.length) {
         wi.f[] ☃xxxx = ☃xxx[☃xx];

         for (wi.f ☃xxxxx : ☃xxxx) {
            ☃xxxxx.a(this.br, this.V);
         }
      }
   }

   @Override
   public void a(ada var1) {
   }

   @Override
   public eu f_() {
      String ☃ = this.aM();
      if (☃ != null && ☃.length() > 0) {
         fa ☃x = new fa(☃);
         ☃x.b().a(this.aQ());
         ☃x.b().a(this.aK().toString());
         return ☃x;
      } else {
         if (this.br == null) {
            this.cw();
         }

         String ☃x = null;
         switch (this.cl()) {
            case 0:
               if (this.bx == 1) {
                  ☃x = "farmer";
               } else if (this.bx == 2) {
                  ☃x = "fisherman";
               } else if (this.bx == 3) {
                  ☃x = "shepherd";
               } else if (this.bx == 4) {
                  ☃x = "fletcher";
               }
               break;
            case 1:
               ☃x = "librarian";
               break;
            case 2:
               ☃x = "cleric";
               break;
            case 3:
               if (this.bx == 1) {
                  ☃x = "armor";
               } else if (this.bx == 2) {
                  ☃x = "weapon";
               } else if (this.bx == 3) {
                  ☃x = "tool";
               }
               break;
            case 4:
               if (this.bx == 1) {
                  ☃x = "butcher";
               } else if (this.bx == 2) {
                  ☃x = "leather";
               }
         }

         if (☃x != null) {
            fb ☃x = new fb("entity.Villager." + ☃x);
            ☃x.b().a(this.aQ());
            ☃x.b().a(this.aK().toString());
            return ☃x;
         } else {
            return super.f_();
         }
      }
   }

   @Override
   public float aS() {
      float ☃ = 1.62F;
      if (this.j_()) {
         ☃ = (float)(☃ - 0.81);
      }

      return ☃;
   }

   @Override
   public void a(byte var1) {
      if (☃ == 12) {
         this.a(cy.I);
      } else if (☃ == 13) {
         this.a(cy.u);
      } else if (☃ == 14) {
         this.a(cy.v);
      } else {
         super.a(☃);
      }
   }

   private void a(cy var1) {
      for (int ☃ = 0; ☃ < 5; ☃++) {
         double ☃x = this.V.nextGaussian() * 0.02;
         double ☃xx = this.V.nextGaussian() * 0.02;
         double ☃xxx = this.V.nextGaussian() * 0.02;
         this.o
            .a(
               ☃,
               this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
               this.t + 1.0 + this.V.nextFloat() * this.K,
               this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
               ☃x,
               ☃xx,
               ☃xxx
            );
      }
   }

   @Override
   public pu a(ok var1, pu var2) {
      ☃ = super.a(☃, ☃);
      this.r(this.o.s.nextInt(5));
      this.cv();
      return ☃;
   }

   public void cp() {
      this.bz = true;
   }

   public wi b(ph var1) {
      wi ☃ = new wi(this.o);
      ☃.a(this.o.E(new cj(☃)), null);
      return ☃;
   }

   @Override
   public boolean cb() {
      return false;
   }

   @Override
   public void a(uv var1) {
      if (!this.o.D && !this.I) {
         wd ☃ = new wd(this.o);
         ☃.b(this.s, this.t, this.u, this.y, this.z);
         ☃.a(this.o.E(new cj(☃)), null);
         ☃.k(this.ce());
         if (this.l_()) {
            ☃.a(this.aM());
            ☃.g(this.aN());
         }

         this.o.d(☃);
         this.J();
      }
   }

   public oq cq() {
      return this.bB;
   }

   @Override
   protected void a(uz var1) {
      zx ☃ = ☃.l();
      zw ☃x = ☃.b();
      if (this.a(☃x)) {
         zx ☃xx = this.bB.a(☃);
         if (☃xx == null) {
            ☃.J();
         } else {
            ☃.b = ☃xx.b;
         }
      }
   }

   private boolean a(zw var1) {
      return ☃ == zy.P || ☃ == zy.bS || ☃ == zy.bR || ☃ == zy.O || ☃ == zy.N;
   }

   public boolean cr() {
      return this.s(1);
   }

   public boolean cs() {
      return this.s(2);
   }

   public boolean ct() {
      boolean ☃ = this.cl() == 0;
      return ☃ ? !this.s(5) : !this.s(1);
   }

   private boolean s(int var1) {
      boolean ☃ = this.cl() == 0;

      for (int ☃x = 0; ☃x < this.bB.o_(); ☃x++) {
         zx ☃xx = this.bB.a(☃x);
         if (☃xx != null) {
            if (☃xx.b() == zy.P && ☃xx.b >= 3 * ☃ || ☃xx.b() == zy.bS && ☃xx.b >= 12 * ☃ || ☃xx.b() == zy.bR && ☃xx.b >= 12 * ☃) {
               return true;
            }

            if (☃ && ☃xx.b() == zy.O && ☃xx.b >= 9 * ☃) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean cu() {
      for (int ☃ = 0; ☃ < this.bB.o_(); ☃++) {
         zx ☃x = this.bB.a(☃);
         if (☃x != null && (☃x.b() == zy.N || ☃x.b() == zy.bS || ☃x.b() == zy.bR)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean d(int var1, zx var2) {
      if (super.d(☃, ☃)) {
         return true;
      } else {
         int ☃ = ☃ - 300;
         if (☃ >= 0 && ☃ < this.bB.o_()) {
            this.bB.a(☃, ☃);
            return true;
         } else {
            return false;
         }
      }
   }

   static class a implements wi.f {
      public zw a;
      public wi.g b;

      public a(zw var1, wi.g var2) {
         this.a = ☃;
         this.b = ☃;
      }

      @Override
      public void a(ada var1, Random var2) {
         int ☃ = 1;
         if (this.b != null) {
            ☃ = this.b.a(☃);
         }

         ☃.add(new acz(new zx(this.a, ☃, 0), zy.bO));
      }
   }

   static class b implements wi.f {
      public b() {
      }

      @Override
      public void a(ada var1, Random var2) {
         aci ☃ = aci.b[☃.nextInt(aci.b.length)];
         int ☃x = ns.a(☃, ☃.e(), ☃.b());
         zx ☃xx = zy.cd.a(new acl(☃, ☃x));
         int ☃xxx = 2 + ☃.nextInt(5 + ☃x * 10) + 3 * ☃x;
         if (☃xxx > 64) {
            ☃xxx = 64;
         }

         ☃.add(new acz(new zx(zy.aL), new zx(zy.bO, ☃xxx), ☃xx));
      }
   }

   static class c implements wi.f {
      public zx a;
      public wi.g b;

      public c(zw var1, wi.g var2) {
         this.a = new zx(☃);
         this.b = ☃;
      }

      @Override
      public void a(ada var1, Random var2) {
         int ☃ = 1;
         if (this.b != null) {
            ☃ = this.b.a(☃);
         }

         zx ☃x = new zx(zy.bO, ☃, 0);
         zx ☃xx = new zx(this.a.b(), 1, this.a.i());
         ☃xx = ack.a(☃, ☃xx, 5 + ☃.nextInt(15));
         ☃.add(new acz(☃x, ☃xx));
      }
   }

   static class d implements wi.f {
      public zx a;
      public wi.g b;
      public zx c;
      public wi.g d;

      public d(zw var1, wi.g var2, zw var3, wi.g var4) {
         this.a = new zx(☃);
         this.b = ☃;
         this.c = new zx(☃);
         this.d = ☃;
      }

      @Override
      public void a(ada var1, Random var2) {
         int ☃ = 1;
         if (this.b != null) {
            ☃ = this.b.a(☃);
         }

         int ☃x = 1;
         if (this.d != null) {
            ☃x = this.d.a(☃);
         }

         ☃.add(new acz(new zx(this.a.b(), ☃, this.a.i()), new zx(zy.bO), new zx(this.c.b(), ☃x, this.c.i())));
      }
   }

   static class e implements wi.f {
      public zx a;
      public wi.g b;

      public e(zw var1, wi.g var2) {
         this.a = new zx(☃);
         this.b = ☃;
      }

      public e(zx var1, wi.g var2) {
         this.a = ☃;
         this.b = ☃;
      }

      @Override
      public void a(ada var1, Random var2) {
         int ☃ = 1;
         if (this.b != null) {
            ☃ = this.b.a(☃);
         }

         zx ☃x;
         zx ☃xx;
         if (☃ < 0) {
            ☃x = new zx(zy.bO, 1, 0);
            ☃xx = new zx(this.a.b(), -☃, this.a.i());
         } else {
            ☃x = new zx(zy.bO, ☃, 0);
            ☃xx = new zx(this.a.b(), 1, this.a.i());
         }

         ☃.add(new acz(☃x, ☃xx));
      }
   }

   interface f {
      void a(ada var1, Random var2);
   }

   static class g extends nz<Integer, Integer> {
      public g(int var1, int var2) {
         super(☃, ☃);
      }

      public int a(Random var1) {
         return this.a() >= this.b() ? this.a() : this.a() + ☃.nextInt(this.b() - this.a() + 1);
      }
   }
}
