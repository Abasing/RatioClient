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
      this(snowman, 0);
   }

   public wi(adm var1, int var2) {
      super(snowman);
      this.r(snowman);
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
         cj snowman = new cj(this);
         this.o.ae().a(snowman);
         this.bn = 70 + this.V.nextInt(50);
         this.bm = this.o.ae().a(snowman, 32);
         if (this.bm == null) {
            this.cj();
         } else {
            cj snowmanx = this.bm.a();
            this.a(snowmanx, (int)(this.bm.b() * 1.0F));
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
               for (acz snowman : this.br) {
                  if (snowman.h()) {
                     snowman.a(this.V.nextInt(6) + this.V.nextInt(6) + 2);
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
      zx snowman = snowman.bi.h();
      boolean snowmanx = snowman != null && snowman.b() == zy.bJ;
      if (!snowmanx && this.ai() && !this.co() && !this.j_()) {
         if (!this.o.D && (this.br == null || this.br.size() > 0)) {
            this.a_(snowman);
            snowman.a((acy)this);
         }

         snowman.b(na.F);
         return true;
      } else {
         return super.a(snowman);
      }
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Integer.valueOf(0));
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Profession", this.cl());
      snowman.a("Riches", this.bv);
      snowman.a("Career", this.bx);
      snowman.a("CareerLevel", this.by);
      snowman.a("Willing", this.bu);
      if (this.br != null) {
         snowman.a("Offers", this.br.a());
      }

      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.bB.o_(); snowmanx++) {
         zx snowmanxx = this.bB.a(snowmanx);
         if (snowmanxx != null) {
            snowman.a(snowmanxx.b(new dn()));
         }
      }

      snowman.a("Inventory", snowman);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.r(snowman.f("Profession"));
      this.bv = snowman.f("Riches");
      this.bx = snowman.f("Career");
      this.by = snowman.f("CareerLevel");
      this.bu = snowman.n("Willing");
      if (snowman.b("Offers", 10)) {
         dn snowman = snowman.m("Offers");
         this.br = new ada(snowman);
      }

      du snowman = snowman.c("Inventory", 10);

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         zx snowmanxx = zx.a(snowman.b(snowmanx));
         if (snowmanxx != null) {
            this.bB.a(snowmanxx);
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
      this.ac.b(16, snowman);
   }

   public int cl() {
      return Math.max(this.ac.c(16) % 5, 0);
   }

   public boolean cm() {
      return this.bo;
   }

   public void l(boolean var1) {
      this.bo = snowman;
   }

   public void m(boolean var1) {
      this.bp = snowman;
   }

   public boolean cn() {
      return this.bp;
   }

   @Override
   public void b(pr var1) {
      super.b(snowman);
      if (this.bm != null && snowman != null) {
         this.bm.a(snowman);
         if (snowman instanceof wn) {
            int snowman = -1;
            if (this.j_()) {
               snowman = -3;
            }

            this.bm.a(snowman.e_(), snowman);
            if (this.ai()) {
               this.o.a(this, (byte)13);
            }
         }
      }
   }

   @Override
   public void a(ow var1) {
      if (this.bm != null) {
         pk snowman = snowman.j();
         if (snowman != null) {
            if (snowman instanceof wn) {
               this.bm.a(snowman.e_(), -2);
            } else if (snowman instanceof vq) {
               this.bm.h();
            }
         } else {
            wn snowmanx = this.o.a(this, 16.0);
            if (snowmanx != null) {
               this.bm.h();
            }
         }
      }

      super.a(snowman);
   }

   @Override
   public void a_(wn var1) {
      this.bq = snowman;
   }

   @Override
   public wn v_() {
      return this.bq;
   }

   public boolean co() {
      return this.bq != null;
   }

   public boolean n(boolean var1) {
      if (!this.bu && snowman && this.cr()) {
         boolean snowman = false;

         for (int snowmanx = 0; snowmanx < this.bB.o_(); snowmanx++) {
            zx snowmanxx = this.bB.a(snowmanx);
            if (snowmanxx != null) {
               if (snowmanxx.b() == zy.P && snowmanxx.b >= 3) {
                  snowman = true;
                  this.bB.a(snowmanx, 3);
               } else if ((snowmanxx.b() == zy.bS || snowmanxx.b() == zy.bR) && snowmanxx.b >= 12) {
                  snowman = true;
                  this.bB.a(snowmanx, 12);
               }
            }

            if (snowman) {
               this.o.a(this, (byte)18);
               this.bu = true;
               break;
            }
         }
      }

      return this.bu;
   }

   public void o(boolean var1) {
      this.bu = snowman;
   }

   @Override
   public void a(acz var1) {
      snowman.g();
      this.a_ = -this.w();
      this.a("mob.villager.yes", this.bB(), this.bC());
      int snowman = 3 + this.V.nextInt(4);
      if (snowman.e() == 1 || this.V.nextInt(5) == 0) {
         this.bs = 40;
         this.bt = true;
         this.bu = true;
         if (this.bq != null) {
            this.bw = this.bq.e_();
         } else {
            this.bw = null;
         }

         snowman += 5;
      }

      if (snowman.a().b() == zy.bO) {
         this.bv = this.bv + snowman.a().b;
      }

      if (snowman.j()) {
         this.o.d(new pp(this.o, this.s, this.t + 0.5, this.u, snowman));
      }
   }

   @Override
   public void a_(zx var1) {
      if (!this.o.D && this.a_ > -this.w() + 20) {
         this.a_ = -this.w();
         if (snowman != null) {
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
      wi.f[][][] snowman = bC[this.cl()];
      if (this.bx != 0 && this.by != 0) {
         this.by++;
      } else {
         this.bx = this.V.nextInt(snowman.length) + 1;
         this.by = 1;
      }

      if (this.br == null) {
         this.br = new ada();
      }

      int snowmanx = this.bx - 1;
      int snowmanxx = this.by - 1;
      wi.f[][] snowmanxxx = snowman[snowmanx];
      if (snowmanxx >= 0 && snowmanxx < snowmanxxx.length) {
         wi.f[] snowmanxxxx = snowmanxxx[snowmanxx];

         for (wi.f snowmanxxxxx : snowmanxxxx) {
            snowmanxxxxx.a(this.br, this.V);
         }
      }
   }

   @Override
   public void a(ada var1) {
   }

   @Override
   public eu f_() {
      String snowman = this.aM();
      if (snowman != null && snowman.length() > 0) {
         fa snowmanx = new fa(snowman);
         snowmanx.b().a(this.aQ());
         snowmanx.b().a(this.aK().toString());
         return snowmanx;
      } else {
         if (this.br == null) {
            this.cw();
         }

         String snowmanx = null;
         switch (this.cl()) {
            case 0:
               if (this.bx == 1) {
                  snowmanx = "farmer";
               } else if (this.bx == 2) {
                  snowmanx = "fisherman";
               } else if (this.bx == 3) {
                  snowmanx = "shepherd";
               } else if (this.bx == 4) {
                  snowmanx = "fletcher";
               }
               break;
            case 1:
               snowmanx = "librarian";
               break;
            case 2:
               snowmanx = "cleric";
               break;
            case 3:
               if (this.bx == 1) {
                  snowmanx = "armor";
               } else if (this.bx == 2) {
                  snowmanx = "weapon";
               } else if (this.bx == 3) {
                  snowmanx = "tool";
               }
               break;
            case 4:
               if (this.bx == 1) {
                  snowmanx = "butcher";
               } else if (this.bx == 2) {
                  snowmanx = "leather";
               }
         }

         if (snowmanx != null) {
            fb snowmanx = new fb("entity.Villager." + snowmanx);
            snowmanx.b().a(this.aQ());
            snowmanx.b().a(this.aK().toString());
            return snowmanx;
         } else {
            return super.f_();
         }
      }
   }

   @Override
   public float aS() {
      float snowman = 1.62F;
      if (this.j_()) {
         snowman = (float)(snowman - 0.81);
      }

      return snowman;
   }

   @Override
   public void a(byte var1) {
      if (snowman == 12) {
         this.a(cy.I);
      } else if (snowman == 13) {
         this.a(cy.u);
      } else if (snowman == 14) {
         this.a(cy.v);
      } else {
         super.a(snowman);
      }
   }

   private void a(cy var1) {
      for (int snowman = 0; snowman < 5; snowman++) {
         double snowmanx = this.V.nextGaussian() * 0.02;
         double snowmanxx = this.V.nextGaussian() * 0.02;
         double snowmanxxx = this.V.nextGaussian() * 0.02;
         this.o
            .a(
               snowman,
               this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
               this.t + 1.0 + this.V.nextFloat() * this.K,
               this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
               snowmanx,
               snowmanxx,
               snowmanxxx
            );
      }
   }

   @Override
   public pu a(ok var1, pu var2) {
      snowman = super.a(snowman, snowman);
      this.r(this.o.s.nextInt(5));
      this.cv();
      return snowman;
   }

   public void cp() {
      this.bz = true;
   }

   public wi b(ph var1) {
      wi snowman = new wi(this.o);
      snowman.a(this.o.E(new cj(snowman)), null);
      return snowman;
   }

   @Override
   public boolean cb() {
      return false;
   }

   @Override
   public void a(uv var1) {
      if (!this.o.D && !this.I) {
         wd snowman = new wd(this.o);
         snowman.b(this.s, this.t, this.u, this.y, this.z);
         snowman.a(this.o.E(new cj(snowman)), null);
         snowman.k(this.ce());
         if (this.l_()) {
            snowman.a(this.aM());
            snowman.g(this.aN());
         }

         this.o.d(snowman);
         this.J();
      }
   }

   public oq cq() {
      return this.bB;
   }

   @Override
   protected void a(uz var1) {
      zx snowman = snowman.l();
      zw snowmanx = snowman.b();
      if (this.a(snowmanx)) {
         zx snowmanxx = this.bB.a(snowman);
         if (snowmanxx == null) {
            snowman.J();
         } else {
            snowman.b = snowmanxx.b;
         }
      }
   }

   private boolean a(zw var1) {
      return snowman == zy.P || snowman == zy.bS || snowman == zy.bR || snowman == zy.O || snowman == zy.N;
   }

   public boolean cr() {
      return this.s(1);
   }

   public boolean cs() {
      return this.s(2);
   }

   public boolean ct() {
      boolean snowman = this.cl() == 0;
      return snowman ? !this.s(5) : !this.s(1);
   }

   private boolean s(int var1) {
      boolean snowman = this.cl() == 0;

      for (int snowmanx = 0; snowmanx < this.bB.o_(); snowmanx++) {
         zx snowmanxx = this.bB.a(snowmanx);
         if (snowmanxx != null) {
            if (snowmanxx.b() == zy.P && snowmanxx.b >= 3 * snowman || snowmanxx.b() == zy.bS && snowmanxx.b >= 12 * snowman || snowmanxx.b() == zy.bR && snowmanxx.b >= 12 * snowman) {
               return true;
            }

            if (snowman && snowmanxx.b() == zy.O && snowmanxx.b >= 9 * snowman) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean cu() {
      for (int snowman = 0; snowman < this.bB.o_(); snowman++) {
         zx snowmanx = this.bB.a(snowman);
         if (snowmanx != null && (snowmanx.b() == zy.N || snowmanx.b() == zy.bS || snowmanx.b() == zy.bR)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean d(int var1, zx var2) {
      if (super.d(snowman, snowman)) {
         return true;
      } else {
         int snowman = snowman - 300;
         if (snowman >= 0 && snowman < this.bB.o_()) {
            this.bB.a(snowman, snowman);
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
         this.a = snowman;
         this.b = snowman;
      }

      @Override
      public void a(ada var1, Random var2) {
         int snowman = 1;
         if (this.b != null) {
            snowman = this.b.a(snowman);
         }

         snowman.add(new acz(new zx(this.a, snowman, 0), zy.bO));
      }
   }

   static class b implements wi.f {
      public b() {
      }

      @Override
      public void a(ada var1, Random var2) {
         aci snowman = aci.b[snowman.nextInt(aci.b.length)];
         int snowmanx = ns.a(snowman, snowman.e(), snowman.b());
         zx snowmanxx = zy.cd.a(new acl(snowman, snowmanx));
         int snowmanxxx = 2 + snowman.nextInt(5 + snowmanx * 10) + 3 * snowmanx;
         if (snowmanxxx > 64) {
            snowmanxxx = 64;
         }

         snowman.add(new acz(new zx(zy.aL), new zx(zy.bO, snowmanxxx), snowmanxx));
      }
   }

   static class c implements wi.f {
      public zx a;
      public wi.g b;

      public c(zw var1, wi.g var2) {
         this.a = new zx(snowman);
         this.b = snowman;
      }

      @Override
      public void a(ada var1, Random var2) {
         int snowman = 1;
         if (this.b != null) {
            snowman = this.b.a(snowman);
         }

         zx snowmanx = new zx(zy.bO, snowman, 0);
         zx snowmanxx = new zx(this.a.b(), 1, this.a.i());
         snowmanxx = ack.a(snowman, snowmanxx, 5 + snowman.nextInt(15));
         snowman.add(new acz(snowmanx, snowmanxx));
      }
   }

   static class d implements wi.f {
      public zx a;
      public wi.g b;
      public zx c;
      public wi.g d;

      public d(zw var1, wi.g var2, zw var3, wi.g var4) {
         this.a = new zx(snowman);
         this.b = snowman;
         this.c = new zx(snowman);
         this.d = snowman;
      }

      @Override
      public void a(ada var1, Random var2) {
         int snowman = 1;
         if (this.b != null) {
            snowman = this.b.a(snowman);
         }

         int snowmanx = 1;
         if (this.d != null) {
            snowmanx = this.d.a(snowman);
         }

         snowman.add(new acz(new zx(this.a.b(), snowman, this.a.i()), new zx(zy.bO), new zx(this.c.b(), snowmanx, this.c.i())));
      }
   }

   static class e implements wi.f {
      public zx a;
      public wi.g b;

      public e(zw var1, wi.g var2) {
         this.a = new zx(snowman);
         this.b = snowman;
      }

      public e(zx var1, wi.g var2) {
         this.a = snowman;
         this.b = snowman;
      }

      @Override
      public void a(ada var1, Random var2) {
         int snowman = 1;
         if (this.b != null) {
            snowman = this.b.a(snowman);
         }

         zx snowmanx;
         zx snowmanxx;
         if (snowman < 0) {
            snowmanx = new zx(zy.bO, 1, 0);
            snowmanxx = new zx(this.a.b(), -snowman, this.a.i());
         } else {
            snowmanx = new zx(zy.bO, snowman, 0);
            snowmanxx = new zx(this.a.b(), 1, this.a.i());
         }

         snowman.add(new acz(snowmanx, snowmanxx));
      }
   }

   interface f {
      void a(ada var1, Random var2);
   }

   static class g extends nz<Integer, Integer> {
      public g(int var1, int var2) {
         super(snowman, snowman);
      }

      public int a(Random var1) {
         return this.a() >= this.b() ? this.a() : this.a() + snowman.nextInt(this.b() - this.a() + 1);
      }
   }
}
