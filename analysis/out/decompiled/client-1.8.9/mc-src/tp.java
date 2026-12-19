import com.google.common.base.Predicate;

public class tp extends tm implements oh {
   private static final Predicate<pk> bs = new Predicate<pk>() {
      public boolean a(pk var1) {
         return ☃ instanceof tp && ((tp)☃).cA();
      }
   };
   private static final qb bt = new qj(null, "horse.jumpStrength", 0.7, 0.0, 2.0).a("Jump Strength").a(true);
   private static final String[] bu = new String[]{
      null,
      "textures/entity/horse/armor/horse_armor_iron.png",
      "textures/entity/horse/armor/horse_armor_gold.png",
      "textures/entity/horse/armor/horse_armor_diamond.png"
   };
   private static final String[] bv = new String[]{"", "meo", "goo", "dio"};
   private static final int[] bw = new int[]{0, 5, 7, 11};
   private static final String[] bx = new String[]{
      "textures/entity/horse/horse_white.png",
      "textures/entity/horse/horse_creamy.png",
      "textures/entity/horse/horse_chestnut.png",
      "textures/entity/horse/horse_brown.png",
      "textures/entity/horse/horse_black.png",
      "textures/entity/horse/horse_gray.png",
      "textures/entity/horse/horse_darkbrown.png"
   };
   private static final String[] by = new String[]{"hwh", "hcr", "hch", "hbr", "hbl", "hgr", "hdb"};
   private static final String[] bz = new String[]{
      null,
      "textures/entity/horse/horse_markings_white.png",
      "textures/entity/horse/horse_markings_whitefield.png",
      "textures/entity/horse/horse_markings_whitedots.png",
      "textures/entity/horse/horse_markings_blackdots.png"
   };
   private static final String[] bA = new String[]{"", "wo_", "wmo", "wdo", "bdo"};
   private int bB;
   private int bC;
   private int bD;
   public int bm;
   public int bo;
   protected boolean bp;
   private xj bE;
   private boolean bF;
   protected int bq;
   protected float br;
   private boolean bG;
   private float bH;
   private float bI;
   private float bJ;
   private float bK;
   private float bL;
   private float bM;
   private int bN;
   private String bO;
   private String[] bP = new String[3];
   private boolean bQ = false;

   public tp(adm var1) {
      super(☃);
      this.a(1.4F, 1.6F);
      this.ab = false;
      this.o(false);
      ((sv)this.s()).a(true);
      this.i.a(0, new ra(this));
      this.i.a(1, new rv(this, 1.2));
      this.i.a(1, new sd(this, 1.2));
      this.i.a(2, new qv(this, 1.0));
      this.i.a(4, new rc(this, 1.0));
      this.i.a(6, new rz(this, 0.7));
      this.i.a(7, new ri(this, wn.class, 6.0F));
      this.i.a(8, new ry(this));
      this.da();
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Integer.valueOf(0));
      this.ac.a(19, Byte.valueOf((byte)0));
      this.ac.a(20, Integer.valueOf(0));
      this.ac.a(21, String.valueOf(""));
      this.ac.a(22, Integer.valueOf(0));
   }

   public void r(int var1) {
      this.ac.b(19, (byte)☃);
      this.dc();
   }

   public int cl() {
      return this.ac.a(19);
   }

   public void s(int var1) {
      this.ac.b(20, ☃);
      this.dc();
   }

   public int cm() {
      return this.ac.c(20);
   }

   @Override
   public String e_() {
      if (this.l_()) {
         return this.aM();
      } else {
         int ☃ = this.cl();
         switch (☃) {
            case 0:
            default:
               return di.a("entity.horse.name");
            case 1:
               return di.a("entity.donkey.name");
            case 2:
               return di.a("entity.mule.name");
            case 3:
               return di.a("entity.zombiehorse.name");
            case 4:
               return di.a("entity.skeletonhorse.name");
         }
      }
   }

   private boolean w(int var1) {
      return (this.ac.c(16) & ☃) != 0;
   }

   private void c(int var1, boolean var2) {
      int ☃ = this.ac.c(16);
      if (☃) {
         this.ac.b(16, ☃ | ☃);
      } else {
         this.ac.b(16, ☃ & ~☃);
      }
   }

   public boolean cn() {
      return !this.j_();
   }

   public boolean co() {
      return this.w(2);
   }

   public boolean cp() {
      return this.cn();
   }

   public String ct() {
      return this.ac.e(21);
   }

   public void b(String var1) {
      this.ac.b(21, ☃);
   }

   public float cu() {
      return 0.5F;
   }

   @Override
   public void a(boolean var1) {
      if (☃) {
         this.a(this.cu());
      } else {
         this.a(1.0F);
      }
   }

   public boolean cv() {
      return this.bp;
   }

   public void l(boolean var1) {
      this.c(2, ☃);
   }

   public void m(boolean var1) {
      this.bp = ☃;
   }

   @Override
   public boolean cb() {
      return !this.cR() && super.cb();
   }

   @Override
   protected void o(float var1) {
      if (☃ > 6.0F && this.cy()) {
         this.r(false);
      }
   }

   public boolean cw() {
      return this.w(8);
   }

   public int cx() {
      return this.ac.c(22);
   }

   private int f(zx var1) {
      if (☃ == null) {
         return 0;
      } else {
         zw ☃ = ☃.b();
         if (☃ == zy.ck) {
            return 1;
         } else if (☃ == zy.cl) {
            return 2;
         } else {
            return ☃ == zy.cm ? 3 : 0;
         }
      }
   }

   public boolean cy() {
      return this.w(32);
   }

   public boolean cz() {
      return this.w(64);
   }

   public boolean cA() {
      return this.w(16);
   }

   public boolean cB() {
      return this.bF;
   }

   public void e(zx var1) {
      this.ac.b(22, this.f(☃));
      this.dc();
   }

   public void n(boolean var1) {
      this.c(16, ☃);
   }

   public void o(boolean var1) {
      this.c(8, ☃);
   }

   public void p(boolean var1) {
      this.bF = ☃;
   }

   public void q(boolean var1) {
      this.c(4, ☃);
   }

   public int cC() {
      return this.bq;
   }

   public void t(int var1) {
      this.bq = ☃;
   }

   public int u(int var1) {
      int ☃ = ns.a(this.cC() + ☃, 0, this.cI());
      this.t(☃);
      return ☃;
   }

   @Override
   public boolean a(ow var1, float var2) {
      pk ☃ = ☃.j();
      return this.l != null && this.l.equals(☃) ? false : super.a(☃, ☃);
   }

   @Override
   public int br() {
      return bw[this.cx()];
   }

   @Override
   public boolean ae() {
      return this.l == null;
   }

   public boolean cD() {
      int ☃ = ns.c(this.s);
      int ☃x = ns.c(this.u);
      this.o.b(new cj(☃, 0, ☃x));
      return true;
   }

   public void cE() {
      if (!this.o.D && this.cw()) {
         this.a(zw.a(afi.ae), 1);
         this.o(false);
      }
   }

   private void cY() {
      this.df();
      if (!this.R()) {
         this.o.a(this, "eating", 1.0F, 1.0F + (this.V.nextFloat() - this.V.nextFloat()) * 0.2F);
      }
   }

   @Override
   public void e(float var1, float var2) {
      if (☃ > 1.0F) {
         this.a("mob.horse.land", 0.4F, 1.0F);
      }

      int ☃ = ns.f((☃ * 0.5F - 3.0F) * ☃);
      if (☃ > 0) {
         this.a(ow.i, (float)☃);
         if (this.l != null) {
            this.l.a(ow.i, (float)☃);
         }

         afh ☃x = this.o.p(new cj(this.s, this.t - 0.2 - this.A, this.u)).c();
         if (☃x.t() != arm.a && !this.R()) {
            afh.b ☃xx = ☃x.H;
            this.o.a(this, ☃xx.c(), ☃xx.d() * 0.5F, ☃xx.e() * 0.75F);
         }
      }
   }

   private int cZ() {
      int ☃ = this.cl();
      return !this.cw() || ☃ != 1 && ☃ != 2 ? 2 : 17;
   }

   private void da() {
      xj ☃ = this.bE;
      this.bE = new xj("HorseChest", this.cZ());
      this.bE.a(this.e_());
      if (☃ != null) {
         ☃.b(this);
         int ☃x = Math.min(☃.o_(), this.bE.o_());

         for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
            zx ☃xxx = ☃.a(☃xx);
            if (☃xxx != null) {
               this.bE.a(☃xx, ☃xxx.k());
            }
         }
      }

      this.bE.a(this);
      this.db();
   }

   private void db() {
      if (!this.o.D) {
         this.q(this.bE.a(0) != null);
         if (this.cO()) {
            this.e(this.bE.a(1));
         }
      }
   }

   @Override
   public void a(oq var1) {
      int ☃ = this.cx();
      boolean ☃x = this.cG();
      this.db();
      if (this.W > 20) {
         if (☃ == 0 && ☃ != this.cx()) {
            this.a("mob.horse.armor", 0.5F, 1.0F);
         } else if (☃ != this.cx()) {
            this.a("mob.horse.armor", 0.5F, 1.0F);
         }

         if (!☃x && this.cG()) {
            this.a("mob.horse.leather", 0.5F, 1.0F);
         }
      }
   }

   @Override
   public boolean bR() {
      this.cD();
      return super.bR();
   }

   protected tp a(pk var1, double var2) {
      double ☃ = Double.MAX_VALUE;
      pk ☃x = null;

      for (pk ☃xx : this.o.a(☃, ☃.aR().a(☃, ☃, ☃), bs)) {
         double ☃xxx = ☃xx.e(☃.s, ☃.t, ☃.u);
         if (☃xxx < ☃) {
            ☃x = ☃xx;
            ☃ = ☃xxx;
         }
      }

      return (tp)☃x;
   }

   public double cF() {
      return this.a(bt).e();
   }

   @Override
   protected String bp() {
      this.df();
      int ☃ = this.cl();
      if (☃ == 3) {
         return "mob.horse.zombie.death";
      } else if (☃ == 4) {
         return "mob.horse.skeleton.death";
      } else {
         return ☃ != 1 && ☃ != 2 ? "mob.horse.death" : "mob.horse.donkey.death";
      }
   }

   @Override
   protected zw A() {
      boolean ☃ = this.V.nextInt(4) == 0;
      int ☃x = this.cl();
      if (☃x == 4) {
         return zy.aX;
      } else if (☃x == 3) {
         return ☃ ? null : zy.bt;
      } else {
         return zy.aF;
      }
   }

   @Override
   protected String bo() {
      this.df();
      if (this.V.nextInt(3) == 0) {
         this.dh();
      }

      int ☃ = this.cl();
      if (☃ == 3) {
         return "mob.horse.zombie.hit";
      } else if (☃ == 4) {
         return "mob.horse.skeleton.hit";
      } else {
         return ☃ != 1 && ☃ != 2 ? "mob.horse.hit" : "mob.horse.donkey.hit";
      }
   }

   public boolean cG() {
      return this.w(4);
   }

   @Override
   protected String z() {
      this.df();
      if (this.V.nextInt(10) == 0 && !this.bD()) {
         this.dh();
      }

      int ☃ = this.cl();
      if (☃ == 3) {
         return "mob.horse.zombie.idle";
      } else if (☃ == 4) {
         return "mob.horse.skeleton.idle";
      } else {
         return ☃ != 1 && ☃ != 2 ? "mob.horse.idle" : "mob.horse.donkey.idle";
      }
   }

   protected String cH() {
      this.df();
      this.dh();
      int ☃ = this.cl();
      if (☃ == 3 || ☃ == 4) {
         return null;
      } else {
         return ☃ != 1 && ☃ != 2 ? "mob.horse.angry" : "mob.horse.donkey.angry";
      }
   }

   @Override
   protected void a(cj var1, afh var2) {
      afh.b ☃ = ☃.H;
      if (this.o.p(☃.a()).c() == afi.aH) {
         ☃ = afi.aH.H;
      }

      if (!☃.t().d()) {
         int ☃x = this.cl();
         if (this.l != null && ☃x != 1 && ☃x != 2) {
            this.bN++;
            if (this.bN > 5 && this.bN % 3 == 0) {
               this.a("mob.horse.gallop", ☃.d() * 0.15F, ☃.e());
               if (☃x == 0 && this.V.nextInt(10) == 0) {
                  this.a("mob.horse.breathe", ☃.d() * 0.6F, ☃.e());
               }
            } else if (this.bN <= 5) {
               this.a("mob.horse.wood", ☃.d() * 0.15F, ☃.e());
            }
         } else if (☃ == afh.f) {
            this.a("mob.horse.wood", ☃.d() * 0.15F, ☃.e());
         } else {
            this.a("mob.horse.soft", ☃.d() * 0.15F, ☃.e());
         }
      }
   }

   @Override
   protected void aX() {
      super.aX();
      this.by().b(bt);
      this.a(vy.a).a(53.0);
      this.a(vy.d).a(0.225F);
   }

   @Override
   public int bV() {
      return 6;
   }

   public int cI() {
      return 100;
   }

   @Override
   protected float bB() {
      return 0.8F;
   }

   @Override
   public int w() {
      return 400;
   }

   public boolean cJ() {
      return this.cl() == 0 || this.cx() > 0;
   }

   private void dc() {
      this.bO = null;
   }

   public boolean cK() {
      return this.bQ;
   }

   private void dd() {
      this.bO = "horse/";
      this.bP[0] = null;
      this.bP[1] = null;
      this.bP[2] = null;
      int ☃ = this.cl();
      int ☃x = this.cm();
      if (☃ == 0) {
         int ☃xx = ☃x & 0xFF;
         int ☃xxx = (☃x & 0xFF00) >> 8;
         if (☃xx >= bx.length) {
            this.bQ = false;
            return;
         }

         this.bP[0] = bx[☃xx];
         this.bO = this.bO + by[☃xx];
         if (☃xxx >= bz.length) {
            this.bQ = false;
            return;
         }

         this.bP[1] = bz[☃xxx];
         this.bO = this.bO + bA[☃xxx];
      } else {
         this.bP[0] = "";
         this.bO = this.bO + "_" + ☃ + "_";
      }

      int ☃xxxx = this.cx();
      if (☃xxxx >= bu.length) {
         this.bQ = false;
      } else {
         this.bP[2] = bu[☃xxxx];
         this.bO = this.bO + bv[☃xxxx];
         this.bQ = true;
      }
   }

   public String cL() {
      if (this.bO == null) {
         this.dd();
      }

      return this.bO;
   }

   public String[] cM() {
      if (this.bO == null) {
         this.dd();
      }

      return this.bP;
   }

   public void g(wn var1) {
      if (!this.o.D && (this.l == null || this.l == ☃) && this.co()) {
         this.bE.a(this.e_());
         ☃.a(this, this.bE);
      }
   }

   @Override
   public boolean a(wn var1) {
      zx ☃ = ☃.bi.h();
      if (☃ != null && ☃.b() == zy.bJ) {
         return super.a(☃);
      } else if (!this.co() && this.cR()) {
         return false;
      } else if (this.co() && this.cn() && ☃.av()) {
         this.g(☃);
         return true;
      } else if (this.cp() && this.l != null) {
         return super.a(☃);
      } else {
         if (☃ != null) {
            boolean ☃x = false;
            if (this.cO()) {
               int ☃xx = -1;
               if (☃.b() == zy.ck) {
                  ☃xx = 1;
               } else if (☃.b() == zy.cl) {
                  ☃xx = 2;
               } else if (☃.b() == zy.cm) {
                  ☃xx = 3;
               }

               if (☃xx >= 0) {
                  if (!this.co()) {
                     this.cW();
                     return true;
                  }

                  this.g(☃);
                  return true;
               }
            }

            if (!☃x && !this.cR()) {
               float ☃xxx = 0.0F;
               int ☃xxxx = 0;
               int ☃xxxxx = 0;
               if (☃.b() == zy.O) {
                  ☃xxx = 2.0F;
                  ☃xxxx = 20;
                  ☃xxxxx = 3;
               } else if (☃.b() == zy.aY) {
                  ☃xxx = 1.0F;
                  ☃xxxx = 30;
                  ☃xxxxx = 3;
               } else if (afh.a(☃.b()) == afi.cx) {
                  ☃xxx = 20.0F;
                  ☃xxxx = 180;
               } else if (☃.b() == zy.e) {
                  ☃xxx = 3.0F;
                  ☃xxxx = 60;
                  ☃xxxxx = 3;
               } else if (☃.b() == zy.bW) {
                  ☃xxx = 4.0F;
                  ☃xxxx = 60;
                  ☃xxxxx = 5;
                  if (this.co() && this.l() == 0) {
                     ☃x = true;
                     this.c(☃);
                  }
               } else if (☃.b() == zy.ao) {
                  ☃xxx = 10.0F;
                  ☃xxxx = 240;
                  ☃xxxxx = 10;
                  if (this.co() && this.l() == 0) {
                     ☃x = true;
                     this.c(☃);
                  }
               }

               if (this.bn() < this.bu() && ☃xxx > 0.0F) {
                  this.h(☃xxx);
                  ☃x = true;
               }

               if (!this.cn() && ☃xxxx > 0) {
                  this.a(☃xxxx);
                  ☃x = true;
               }

               if (☃xxxxx > 0 && (☃x || !this.co()) && ☃xxxxx < this.cI()) {
                  ☃x = true;
                  this.u(☃xxxxx);
               }

               if (☃x) {
                  this.cY();
               }
            }

            if (!this.co() && !☃x) {
               if (☃ != null && ☃.a(☃, this)) {
                  return true;
               }

               this.cW();
               return true;
            }

            if (!☃x && this.cP() && !this.cw() && ☃.b() == zw.a(afi.ae)) {
               this.o(true);
               this.a("mob.chickenplop", 1.0F, (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
               ☃x = true;
               this.da();
            }

            if (!☃x && this.cp() && !this.cG() && ☃.b() == zy.aA) {
               this.g(☃);
               return true;
            }

            if (☃x) {
               if (!☃.bA.d && --☃.b == 0) {
                  ☃.bi.a(☃.bi.c, null);
               }

               return true;
            }
         }

         if (!this.cp() || this.l != null) {
            return super.a(☃);
         } else if (☃ != null && ☃.a(☃, this)) {
            return true;
         } else {
            this.i(☃);
            return true;
         }
      }
   }

   private void i(wn var1) {
      ☃.y = this.y;
      ☃.z = this.z;
      this.r(false);
      this.s(false);
      if (!this.o.D) {
         ☃.a(this);
      }
   }

   public boolean cO() {
      return this.cl() == 0;
   }

   public boolean cP() {
      int ☃ = this.cl();
      return ☃ == 2 || ☃ == 1;
   }

   @Override
   protected boolean bD() {
      return this.l != null && this.cG() ? true : this.cy() || this.cz();
   }

   public boolean cR() {
      int ☃ = this.cl();
      return ☃ == 3 || ☃ == 4;
   }

   public boolean cS() {
      return this.cR() || this.cl() == 2;
   }

   @Override
   public boolean d(zx var1) {
      return false;
   }

   private void de() {
      this.bm = 1;
   }

   @Override
   public void a(ow var1) {
      super.a(☃);
      if (!this.o.D) {
         this.cX();
      }
   }

   @Override
   public void m() {
      if (this.V.nextInt(200) == 0) {
         this.de();
      }

      super.m();
      if (!this.o.D) {
         if (this.V.nextInt(900) == 0 && this.ax == 0) {
            this.h(1.0F);
         }

         if (!this.cy() && this.l == null && this.V.nextInt(300) == 0 && this.o.p(new cj(ns.c(this.s), ns.c(this.t) - 1, ns.c(this.u))).c() == afi.c) {
            this.r(true);
         }

         if (this.cy() && ++this.bB > 50) {
            this.bB = 0;
            this.r(false);
         }

         if (this.cA() && !this.cn() && !this.cy()) {
            tp ☃ = this.a(this, 16.0);
            if (☃ != null && this.h(☃) > 4.0) {
               this.h.a(☃);
            }
         }
      }
   }

   @Override
   public void t_() {
      super.t_();
      if (this.o.D && this.ac.a()) {
         this.ac.e();
         this.dc();
      }

      if (this.bC > 0 && ++this.bC > 30) {
         this.bC = 0;
         this.c(128, false);
      }

      if (!this.o.D && this.bD > 0 && ++this.bD > 20) {
         this.bD = 0;
         this.s(false);
      }

      if (this.bm > 0 && ++this.bm > 8) {
         this.bm = 0;
      }

      if (this.bo > 0) {
         this.bo++;
         if (this.bo > 300) {
            this.bo = 0;
         }
      }

      this.bI = this.bH;
      if (this.cy()) {
         this.bH = this.bH + ((1.0F - this.bH) * 0.4F + 0.05F);
         if (this.bH > 1.0F) {
            this.bH = 1.0F;
         }
      } else {
         this.bH = this.bH + ((0.0F - this.bH) * 0.4F - 0.05F);
         if (this.bH < 0.0F) {
            this.bH = 0.0F;
         }
      }

      this.bK = this.bJ;
      if (this.cz()) {
         this.bI = this.bH = 0.0F;
         this.bJ = this.bJ + ((1.0F - this.bJ) * 0.4F + 0.05F);
         if (this.bJ > 1.0F) {
            this.bJ = 1.0F;
         }
      } else {
         this.bG = false;
         this.bJ = this.bJ + ((0.8F * this.bJ * this.bJ * this.bJ - this.bJ) * 0.6F - 0.05F);
         if (this.bJ < 0.0F) {
            this.bJ = 0.0F;
         }
      }

      this.bM = this.bL;
      if (this.w(128)) {
         this.bL = this.bL + ((1.0F - this.bL) * 0.7F + 0.05F);
         if (this.bL > 1.0F) {
            this.bL = 1.0F;
         }
      } else {
         this.bL = this.bL + ((0.0F - this.bL) * 0.7F - 0.05F);
         if (this.bL < 0.0F) {
            this.bL = 0.0F;
         }
      }
   }

   private void df() {
      if (!this.o.D) {
         this.bC = 1;
         this.c(128, true);
      }
   }

   private boolean dg() {
      return this.l == null && this.m == null && this.co() && this.cn() && !this.cS() && this.bn() >= this.bu() && this.cr();
   }

   @Override
   public void f(boolean var1) {
      this.c(32, ☃);
   }

   public void r(boolean var1) {
      this.f(☃);
   }

   public void s(boolean var1) {
      if (☃) {
         this.r(false);
      }

      this.c(64, ☃);
   }

   private void dh() {
      if (!this.o.D) {
         this.bD = 1;
         this.s(true);
      }
   }

   public void cW() {
      this.dh();
      String ☃ = this.cH();
      if (☃ != null) {
         this.a(☃, this.bB(), this.bC());
      }
   }

   public void cX() {
      this.a(this, this.bE);
      this.cE();
   }

   private void a(pk var1, xj var2) {
      if (☃ != null && !this.o.D) {
         for (int ☃ = 0; ☃ < ☃.o_(); ☃++) {
            zx ☃x = ☃.a(☃);
            if (☃x != null) {
               this.a(☃x, 0.0F);
            }
         }
      }
   }

   public boolean h(wn var1) {
      this.b(☃.aK().toString());
      this.l(true);
      return true;
   }

   @Override
   public void g(float var1, float var2) {
      if (this.l != null && this.l instanceof pr && this.cG()) {
         this.A = this.y = this.l.y;
         this.z = this.l.z * 0.5F;
         this.b(this.y, this.z);
         this.aK = this.aI = this.y;
         ☃ = ((pr)this.l).aZ * 0.5F;
         ☃ = ((pr)this.l).ba;
         if (☃ <= 0.0F) {
            ☃ *= 0.25F;
            this.bN = 0;
         }

         if (this.C && this.br == 0.0F && this.cz() && !this.bG) {
            ☃ = 0.0F;
            ☃ = 0.0F;
         }

         if (this.br > 0.0F && !this.cv() && this.C) {
            this.w = this.cF() * this.br;
            if (this.a(pe.j)) {
               this.w = this.w + (this.b(pe.j).c() + 1) * 0.1F;
            }

            this.m(true);
            this.ai = true;
            if (☃ > 0.0F) {
               float ☃ = ns.a(this.y * (float) Math.PI / 180.0F);
               float ☃x = ns.b(this.y * (float) Math.PI / 180.0F);
               this.v = this.v + -0.4F * ☃ * this.br;
               this.x = this.x + 0.4F * ☃x * this.br;
               this.a("mob.horse.jump", 0.4F, 1.0F);
            }

            this.br = 0.0F;
         }

         this.S = 1.0F;
         this.aM = this.bI() * 0.1F;
         if (!this.o.D) {
            this.k((float)this.a(vy.d).e());
            super.g(☃, ☃);
         }

         if (this.C) {
            this.br = 0.0F;
            this.m(false);
         }

         this.aA = this.aB;
         double ☃ = this.s - this.p;
         double ☃x = this.u - this.r;
         float ☃xx = ns.a(☃ * ☃ + ☃x * ☃x) * 4.0F;
         if (☃xx > 1.0F) {
            ☃xx = 1.0F;
         }

         this.aB = this.aB + (☃xx - this.aB) * 0.4F;
         this.aC = this.aC + this.aB;
      } else {
         this.S = 0.5F;
         this.aM = 0.02F;
         super.g(☃, ☃);
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("EatingHaystack", this.cy());
      ☃.a("ChestedHorse", this.cw());
      ☃.a("HasReproduced", this.cB());
      ☃.a("Bred", this.cA());
      ☃.a("Type", this.cl());
      ☃.a("Variant", this.cm());
      ☃.a("Temper", this.cC());
      ☃.a("Tame", this.co());
      ☃.a("OwnerUUID", this.ct());
      if (this.cw()) {
         du ☃ = new du();

         for (int ☃x = 2; ☃x < this.bE.o_(); ☃x++) {
            zx ☃xx = this.bE.a(☃x);
            if (☃xx != null) {
               dn ☃xxx = new dn();
               ☃xxx.a("Slot", (byte)☃x);
               ☃xx.b(☃xxx);
               ☃.a(☃xxx);
            }
         }

         ☃.a("Items", ☃);
      }

      if (this.bE.a(1) != null) {
         ☃.a("ArmorItem", this.bE.a(1).b(new dn()));
      }

      if (this.bE.a(0) != null) {
         ☃.a("SaddleItem", this.bE.a(0).b(new dn()));
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.r(☃.n("EatingHaystack"));
      this.n(☃.n("Bred"));
      this.o(☃.n("ChestedHorse"));
      this.p(☃.n("HasReproduced"));
      this.r(☃.f("Type"));
      this.s(☃.f("Variant"));
      this.t(☃.f("Temper"));
      this.l(☃.n("Tame"));
      String ☃ = "";
      if (☃.b("OwnerUUID", 8)) {
         ☃ = ☃.j("OwnerUUID");
      } else {
         String ☃x = ☃.j("Owner");
         ☃ = lw.a(☃x);
      }

      if (☃.length() > 0) {
         this.b(☃);
      }

      qc ☃x = this.by().a("Speed");
      if (☃x != null) {
         this.a(vy.d).a(☃x.b() * 0.25);
      }

      if (this.cw()) {
         du ☃xx = ☃.c("Items", 10);
         this.da();

         for (int ☃xxx = 0; ☃xxx < ☃xx.c(); ☃xxx++) {
            dn ☃xxxx = ☃xx.b(☃xxx);
            int ☃xxxxx = ☃xxxx.d("Slot") & 255;
            if (☃xxxxx >= 2 && ☃xxxxx < this.bE.o_()) {
               this.bE.a(☃xxxxx, zx.a(☃xxxx));
            }
         }
      }

      if (☃.b("ArmorItem", 10)) {
         zx ☃xx = zx.a(☃.m("ArmorItem"));
         if (☃xx != null && a(☃xx.b())) {
            this.bE.a(1, ☃xx);
         }
      }

      if (☃.b("SaddleItem", 10)) {
         zx ☃xx = zx.a(☃.m("SaddleItem"));
         if (☃xx != null && ☃xx.b() == zy.aA) {
            this.bE.a(0, ☃xx);
         }
      } else if (☃.n("Saddle")) {
         this.bE.a(0, new zx(zy.aA));
      }

      this.db();
   }

   @Override
   public boolean a(tm var1) {
      if (☃ == this) {
         return false;
      } else if (☃.getClass() != this.getClass()) {
         return false;
      } else {
         tp ☃ = (tp)☃;
         if (this.dg() && ☃.dg()) {
            int ☃x = this.cl();
            int ☃xx = ☃.cl();
            return ☃x == ☃xx || ☃x == 0 && ☃xx == 1 || ☃x == 1 && ☃xx == 0;
         } else {
            return false;
         }
      }
   }

   @Override
   public ph a(ph var1) {
      tp ☃ = (tp)☃;
      tp ☃x = new tp(this.o);
      int ☃xx = this.cl();
      int ☃xxx = ☃.cl();
      int ☃xxxx = 0;
      if (☃xx == ☃xxx) {
         ☃xxxx = ☃xx;
      } else if (☃xx == 0 && ☃xxx == 1 || ☃xx == 1 && ☃xxx == 0) {
         ☃xxxx = 2;
      }

      if (☃xxxx == 0) {
         int ☃xxxxx = this.V.nextInt(9);
         int ☃xxxxxx;
         if (☃xxxxx < 4) {
            ☃xxxxxx = this.cm() & 0xFF;
         } else if (☃xxxxx < 8) {
            ☃xxxxxx = ☃.cm() & 0xFF;
         } else {
            ☃xxxxxx = this.V.nextInt(7);
         }

         int ☃xxxxxxx = this.V.nextInt(5);
         if (☃xxxxxxx < 2) {
            ☃xxxxxx |= this.cm() & 0xFF00;
         } else if (☃xxxxxxx < 4) {
            ☃xxxxxx |= ☃.cm() & 0xFF00;
         } else {
            ☃xxxxxx |= this.V.nextInt(5) << 8 & 0xFF00;
         }

         ☃x.s(☃xxxxxx);
      }

      ☃x.r(☃xxxx);
      double ☃xxxxxxx = this.a(vy.a).b() + ☃.a(vy.a).b() + this.di();
      ☃x.a(vy.a).a(☃xxxxxxx / 3.0);
      double ☃xxxxxxxx = this.a(bt).b() + ☃.a(bt).b() + this.dj();
      ☃x.a(bt).a(☃xxxxxxxx / 3.0);
      double ☃xxxxxxxxx = this.a(vy.d).b() + ☃.a(vy.d).b() + this.dk();
      ☃x.a(vy.d).a(☃xxxxxxxxx / 3.0);
      return ☃x;
   }

   @Override
   public pu a(ok var1, pu var2) {
      ☃ = super.a(☃, ☃);
      int ☃ = 0;
      int ☃x = 0;
      if (☃ instanceof tp.a) {
         ☃ = ((tp.a)☃).a;
         ☃x = ((tp.a)☃).b & 0xFF | this.V.nextInt(5) << 8;
      } else {
         if (this.V.nextInt(10) == 0) {
            ☃ = 1;
         } else {
            int ☃xx = this.V.nextInt(7);
            int ☃xxx = this.V.nextInt(5);
            ☃ = 0;
            ☃x = ☃xx | ☃xxx << 8;
         }

         ☃ = new tp.a(☃, ☃x);
      }

      this.r(☃);
      this.s(☃x);
      if (this.V.nextInt(5) == 0) {
         this.b(-24000);
      }

      if (☃ != 4 && ☃ != 3) {
         this.a(vy.a).a((double)this.di());
         if (☃ == 0) {
            this.a(vy.d).a(this.dk());
         } else {
            this.a(vy.d).a(0.175F);
         }
      } else {
         this.a(vy.a).a(15.0);
         this.a(vy.d).a(0.2F);
      }

      if (☃ != 2 && ☃ != 1) {
         this.a(bt).a(this.dj());
      } else {
         this.a(bt).a(0.5);
      }

      this.i(this.bu());
      return ☃;
   }

   public float p(float var1) {
      return this.bI + (this.bH - this.bI) * ☃;
   }

   public float q(float var1) {
      return this.bK + (this.bJ - this.bK) * ☃;
   }

   public float r(float var1) {
      return this.bM + (this.bL - this.bM) * ☃;
   }

   public void v(int var1) {
      if (this.cG()) {
         if (☃ < 0) {
            ☃ = 0;
         } else {
            this.bG = true;
            this.dh();
         }

         if (☃ >= 90) {
            this.br = 1.0F;
         } else {
            this.br = 0.4F + 0.4F * ☃ / 90.0F;
         }
      }
   }

   protected void t(boolean var1) {
      cy ☃ = ☃ ? cy.I : cy.l;

      for (int ☃x = 0; ☃x < 7; ☃x++) {
         double ☃xx = this.V.nextGaussian() * 0.02;
         double ☃xxx = this.V.nextGaussian() * 0.02;
         double ☃xxxx = this.V.nextGaussian() * 0.02;
         this.o
            .a(
               ☃,
               this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
               this.t + 0.5 + this.V.nextFloat() * this.K,
               this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
               ☃xx,
               ☃xxx,
               ☃xxxx
            );
      }
   }

   @Override
   public void a(byte var1) {
      if (☃ == 7) {
         this.t(true);
      } else if (☃ == 6) {
         this.t(false);
      } else {
         super.a(☃);
      }
   }

   @Override
   public void al() {
      super.al();
      if (this.bK > 0.0F) {
         float ☃ = ns.a(this.aI * (float) Math.PI / 180.0F);
         float ☃x = ns.b(this.aI * (float) Math.PI / 180.0F);
         float ☃xx = 0.7F * this.bK;
         float ☃xxx = 0.15F * this.bK;
         this.l.b(this.s + ☃xx * ☃, this.t + this.an() + this.l.am() + ☃xxx, this.u - ☃xx * ☃x);
         if (this.l instanceof pr) {
            ((pr)this.l).aI = this.aI;
         }
      }
   }

   private float di() {
      return 15.0F + this.V.nextInt(8) + this.V.nextInt(9);
   }

   private double dj() {
      return 0.4F + this.V.nextDouble() * 0.2 + this.V.nextDouble() * 0.2 + this.V.nextDouble() * 0.2;
   }

   private double dk() {
      return (0.45F + this.V.nextDouble() * 0.3 + this.V.nextDouble() * 0.3 + this.V.nextDouble() * 0.3) * 0.25;
   }

   public static boolean a(zw var0) {
      return ☃ == zy.ck || ☃ == zy.cl || ☃ == zy.cm;
   }

   @Override
   public boolean k_() {
      return false;
   }

   @Override
   public float aS() {
      return this.K;
   }

   @Override
   public boolean d(int var1, zx var2) {
      if (☃ == 499 && this.cP()) {
         if (☃ == null && this.cw()) {
            this.o(false);
            this.da();
            return true;
         }

         if (☃ != null && ☃.b() == zw.a(afi.ae) && !this.cw()) {
            this.o(true);
            this.da();
            return true;
         }
      }

      int ☃ = ☃ - 400;
      if (☃ >= 0 && ☃ < 2 && ☃ < this.bE.o_()) {
         if (☃ == 0 && ☃ != null && ☃.b() != zy.aA) {
            return false;
         } else if (☃ != 1 || (☃ == null || a(☃.b())) && this.cO()) {
            this.bE.a(☃, ☃);
            this.db();
            return true;
         } else {
            return false;
         }
      } else {
         int ☃x = ☃ - 500 + 2;
         if (☃x >= 2 && ☃x < this.bE.o_()) {
            this.bE.a(☃x, ☃);
            return true;
         } else {
            return false;
         }
      }
   }

   public static class a implements pu {
      public int a;
      public int b;

      public a(int var1, int var2) {
         this.a = ☃;
         this.b = ☃;
      }
   }
}
