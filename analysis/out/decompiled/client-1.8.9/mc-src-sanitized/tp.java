import com.google.common.base.Predicate;

public class tp extends tm implements oh {
   private static final Predicate<pk> bs = new Predicate<pk>() {
      public boolean a(pk var1) {
         return snowman instanceof tp && ((tp)snowman).cA();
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
      super(snowman);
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
      this.ac.b(19, (byte)snowman);
      this.dc();
   }

   public int cl() {
      return this.ac.a(19);
   }

   public void s(int var1) {
      this.ac.b(20, snowman);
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
         int snowman = this.cl();
         switch (snowman) {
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
      return (this.ac.c(16) & snowman) != 0;
   }

   private void c(int var1, boolean var2) {
      int snowman = this.ac.c(16);
      if (snowman) {
         this.ac.b(16, snowman | snowman);
      } else {
         this.ac.b(16, snowman & ~snowman);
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
      this.ac.b(21, snowman);
   }

   public float cu() {
      return 0.5F;
   }

   @Override
   public void a(boolean var1) {
      if (snowman) {
         this.a(this.cu());
      } else {
         this.a(1.0F);
      }
   }

   public boolean cv() {
      return this.bp;
   }

   public void l(boolean var1) {
      this.c(2, snowman);
   }

   public void m(boolean var1) {
      this.bp = snowman;
   }

   @Override
   public boolean cb() {
      return !this.cR() && super.cb();
   }

   @Override
   protected void o(float var1) {
      if (snowman > 6.0F && this.cy()) {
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
      if (snowman == null) {
         return 0;
      } else {
         zw snowman = snowman.b();
         if (snowman == zy.ck) {
            return 1;
         } else if (snowman == zy.cl) {
            return 2;
         } else {
            return snowman == zy.cm ? 3 : 0;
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
      this.ac.b(22, this.f(snowman));
      this.dc();
   }

   public void n(boolean var1) {
      this.c(16, snowman);
   }

   public void o(boolean var1) {
      this.c(8, snowman);
   }

   public void p(boolean var1) {
      this.bF = snowman;
   }

   public void q(boolean var1) {
      this.c(4, snowman);
   }

   public int cC() {
      return this.bq;
   }

   public void t(int var1) {
      this.bq = snowman;
   }

   public int u(int var1) {
      int snowman = ns.a(this.cC() + snowman, 0, this.cI());
      this.t(snowman);
      return snowman;
   }

   @Override
   public boolean a(ow var1, float var2) {
      pk snowman = snowman.j();
      return this.l != null && this.l.equals(snowman) ? false : super.a(snowman, snowman);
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
      int snowman = ns.c(this.s);
      int snowmanx = ns.c(this.u);
      this.o.b(new cj(snowman, 0, snowmanx));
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
      if (snowman > 1.0F) {
         this.a("mob.horse.land", 0.4F, 1.0F);
      }

      int snowman = ns.f((snowman * 0.5F - 3.0F) * snowman);
      if (snowman > 0) {
         this.a(ow.i, (float)snowman);
         if (this.l != null) {
            this.l.a(ow.i, (float)snowman);
         }

         afh snowmanx = this.o.p(new cj(this.s, this.t - 0.2 - this.A, this.u)).c();
         if (snowmanx.t() != arm.a && !this.R()) {
            afh.b snowmanxx = snowmanx.H;
            this.o.a(this, snowmanxx.c(), snowmanxx.d() * 0.5F, snowmanxx.e() * 0.75F);
         }
      }
   }

   private int cZ() {
      int snowman = this.cl();
      return !this.cw() || snowman != 1 && snowman != 2 ? 2 : 17;
   }

   private void da() {
      xj snowman = this.bE;
      this.bE = new xj("HorseChest", this.cZ());
      this.bE.a(this.e_());
      if (snowman != null) {
         snowman.b(this);
         int snowmanx = Math.min(snowman.o_(), this.bE.o_());

         for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
            zx snowmanxxx = snowman.a(snowmanxx);
            if (snowmanxxx != null) {
               this.bE.a(snowmanxx, snowmanxxx.k());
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
      int snowman = this.cx();
      boolean snowmanx = this.cG();
      this.db();
      if (this.W > 20) {
         if (snowman == 0 && snowman != this.cx()) {
            this.a("mob.horse.armor", 0.5F, 1.0F);
         } else if (snowman != this.cx()) {
            this.a("mob.horse.armor", 0.5F, 1.0F);
         }

         if (!snowmanx && this.cG()) {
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
      double snowman = Double.MAX_VALUE;
      pk snowmanx = null;

      for (pk snowmanxx : this.o.a(snowman, snowman.aR().a(snowman, snowman, snowman), bs)) {
         double snowmanxxx = snowmanxx.e(snowman.s, snowman.t, snowman.u);
         if (snowmanxxx < snowman) {
            snowmanx = snowmanxx;
            snowman = snowmanxxx;
         }
      }

      return (tp)snowmanx;
   }

   public double cF() {
      return this.a(bt).e();
   }

   @Override
   protected String bp() {
      this.df();
      int snowman = this.cl();
      if (snowman == 3) {
         return "mob.horse.zombie.death";
      } else if (snowman == 4) {
         return "mob.horse.skeleton.death";
      } else {
         return snowman != 1 && snowman != 2 ? "mob.horse.death" : "mob.horse.donkey.death";
      }
   }

   @Override
   protected zw A() {
      boolean snowman = this.V.nextInt(4) == 0;
      int snowmanx = this.cl();
      if (snowmanx == 4) {
         return zy.aX;
      } else if (snowmanx == 3) {
         return snowman ? null : zy.bt;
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

      int snowman = this.cl();
      if (snowman == 3) {
         return "mob.horse.zombie.hit";
      } else if (snowman == 4) {
         return "mob.horse.skeleton.hit";
      } else {
         return snowman != 1 && snowman != 2 ? "mob.horse.hit" : "mob.horse.donkey.hit";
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

      int snowman = this.cl();
      if (snowman == 3) {
         return "mob.horse.zombie.idle";
      } else if (snowman == 4) {
         return "mob.horse.skeleton.idle";
      } else {
         return snowman != 1 && snowman != 2 ? "mob.horse.idle" : "mob.horse.donkey.idle";
      }
   }

   protected String cH() {
      this.df();
      this.dh();
      int snowman = this.cl();
      if (snowman == 3 || snowman == 4) {
         return null;
      } else {
         return snowman != 1 && snowman != 2 ? "mob.horse.angry" : "mob.horse.donkey.angry";
      }
   }

   @Override
   protected void a(cj var1, afh var2) {
      afh.b snowman = snowman.H;
      if (this.o.p(snowman.a()).c() == afi.aH) {
         snowman = afi.aH.H;
      }

      if (!snowman.t().d()) {
         int snowmanx = this.cl();
         if (this.l != null && snowmanx != 1 && snowmanx != 2) {
            this.bN++;
            if (this.bN > 5 && this.bN % 3 == 0) {
               this.a("mob.horse.gallop", snowman.d() * 0.15F, snowman.e());
               if (snowmanx == 0 && this.V.nextInt(10) == 0) {
                  this.a("mob.horse.breathe", snowman.d() * 0.6F, snowman.e());
               }
            } else if (this.bN <= 5) {
               this.a("mob.horse.wood", snowman.d() * 0.15F, snowman.e());
            }
         } else if (snowman == afh.f) {
            this.a("mob.horse.wood", snowman.d() * 0.15F, snowman.e());
         } else {
            this.a("mob.horse.soft", snowman.d() * 0.15F, snowman.e());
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
      int snowman = this.cl();
      int snowmanx = this.cm();
      if (snowman == 0) {
         int snowmanxx = snowmanx & 0xFF;
         int snowmanxxx = (snowmanx & 0xFF00) >> 8;
         if (snowmanxx >= bx.length) {
            this.bQ = false;
            return;
         }

         this.bP[0] = bx[snowmanxx];
         this.bO = this.bO + by[snowmanxx];
         if (snowmanxxx >= bz.length) {
            this.bQ = false;
            return;
         }

         this.bP[1] = bz[snowmanxxx];
         this.bO = this.bO + bA[snowmanxxx];
      } else {
         this.bP[0] = "";
         this.bO = this.bO + "_" + snowman + "_";
      }

      int snowmanxxxx = this.cx();
      if (snowmanxxxx >= bu.length) {
         this.bQ = false;
      } else {
         this.bP[2] = bu[snowmanxxxx];
         this.bO = this.bO + bv[snowmanxxxx];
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
      if (!this.o.D && (this.l == null || this.l == snowman) && this.co()) {
         this.bE.a(this.e_());
         snowman.a(this, this.bE);
      }
   }

   @Override
   public boolean a(wn var1) {
      zx snowman = snowman.bi.h();
      if (snowman != null && snowman.b() == zy.bJ) {
         return super.a(snowman);
      } else if (!this.co() && this.cR()) {
         return false;
      } else if (this.co() && this.cn() && snowman.av()) {
         this.g(snowman);
         return true;
      } else if (this.cp() && this.l != null) {
         return super.a(snowman);
      } else {
         if (snowman != null) {
            boolean snowmanx = false;
            if (this.cO()) {
               int snowmanxx = -1;
               if (snowman.b() == zy.ck) {
                  snowmanxx = 1;
               } else if (snowman.b() == zy.cl) {
                  snowmanxx = 2;
               } else if (snowman.b() == zy.cm) {
                  snowmanxx = 3;
               }

               if (snowmanxx >= 0) {
                  if (!this.co()) {
                     this.cW();
                     return true;
                  }

                  this.g(snowman);
                  return true;
               }
            }

            if (!snowmanx && !this.cR()) {
               float snowmanxxx = 0.0F;
               int snowmanxxxx = 0;
               int snowmanxxxxx = 0;
               if (snowman.b() == zy.O) {
                  snowmanxxx = 2.0F;
                  snowmanxxxx = 20;
                  snowmanxxxxx = 3;
               } else if (snowman.b() == zy.aY) {
                  snowmanxxx = 1.0F;
                  snowmanxxxx = 30;
                  snowmanxxxxx = 3;
               } else if (afh.a(snowman.b()) == afi.cx) {
                  snowmanxxx = 20.0F;
                  snowmanxxxx = 180;
               } else if (snowman.b() == zy.e) {
                  snowmanxxx = 3.0F;
                  snowmanxxxx = 60;
                  snowmanxxxxx = 3;
               } else if (snowman.b() == zy.bW) {
                  snowmanxxx = 4.0F;
                  snowmanxxxx = 60;
                  snowmanxxxxx = 5;
                  if (this.co() && this.l() == 0) {
                     snowmanx = true;
                     this.c(snowman);
                  }
               } else if (snowman.b() == zy.ao) {
                  snowmanxxx = 10.0F;
                  snowmanxxxx = 240;
                  snowmanxxxxx = 10;
                  if (this.co() && this.l() == 0) {
                     snowmanx = true;
                     this.c(snowman);
                  }
               }

               if (this.bn() < this.bu() && snowmanxxx > 0.0F) {
                  this.h(snowmanxxx);
                  snowmanx = true;
               }

               if (!this.cn() && snowmanxxxx > 0) {
                  this.a(snowmanxxxx);
                  snowmanx = true;
               }

               if (snowmanxxxxx > 0 && (snowmanx || !this.co()) && snowmanxxxxx < this.cI()) {
                  snowmanx = true;
                  this.u(snowmanxxxxx);
               }

               if (snowmanx) {
                  this.cY();
               }
            }

            if (!this.co() && !snowmanx) {
               if (snowman != null && snowman.a(snowman, this)) {
                  return true;
               }

               this.cW();
               return true;
            }

            if (!snowmanx && this.cP() && !this.cw() && snowman.b() == zw.a(afi.ae)) {
               this.o(true);
               this.a("mob.chickenplop", 1.0F, (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
               snowmanx = true;
               this.da();
            }

            if (!snowmanx && this.cp() && !this.cG() && snowman.b() == zy.aA) {
               this.g(snowman);
               return true;
            }

            if (snowmanx) {
               if (!snowman.bA.d && --snowman.b == 0) {
                  snowman.bi.a(snowman.bi.c, null);
               }

               return true;
            }
         }

         if (!this.cp() || this.l != null) {
            return super.a(snowman);
         } else if (snowman != null && snowman.a(snowman, this)) {
            return true;
         } else {
            this.i(snowman);
            return true;
         }
      }
   }

   private void i(wn var1) {
      snowman.y = this.y;
      snowman.z = this.z;
      this.r(false);
      this.s(false);
      if (!this.o.D) {
         snowman.a(this);
      }
   }

   public boolean cO() {
      return this.cl() == 0;
   }

   public boolean cP() {
      int snowman = this.cl();
      return snowman == 2 || snowman == 1;
   }

   @Override
   protected boolean bD() {
      return this.l != null && this.cG() ? true : this.cy() || this.cz();
   }

   public boolean cR() {
      int snowman = this.cl();
      return snowman == 3 || snowman == 4;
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
      super.a(snowman);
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
            tp snowman = this.a(this, 16.0);
            if (snowman != null && this.h(snowman) > 4.0) {
               this.h.a(snowman);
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
      this.c(32, snowman);
   }

   public void r(boolean var1) {
      this.f(snowman);
   }

   public void s(boolean var1) {
      if (snowman) {
         this.r(false);
      }

      this.c(64, snowman);
   }

   private void dh() {
      if (!this.o.D) {
         this.bD = 1;
         this.s(true);
      }
   }

   public void cW() {
      this.dh();
      String snowman = this.cH();
      if (snowman != null) {
         this.a(snowman, this.bB(), this.bC());
      }
   }

   public void cX() {
      this.a(this, this.bE);
      this.cE();
   }

   private void a(pk var1, xj var2) {
      if (snowman != null && !this.o.D) {
         for (int snowman = 0; snowman < snowman.o_(); snowman++) {
            zx snowmanx = snowman.a(snowman);
            if (snowmanx != null) {
               this.a(snowmanx, 0.0F);
            }
         }
      }
   }

   public boolean h(wn var1) {
      this.b(snowman.aK().toString());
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
         snowman = ((pr)this.l).aZ * 0.5F;
         snowman = ((pr)this.l).ba;
         if (snowman <= 0.0F) {
            snowman *= 0.25F;
            this.bN = 0;
         }

         if (this.C && this.br == 0.0F && this.cz() && !this.bG) {
            snowman = 0.0F;
            snowman = 0.0F;
         }

         if (this.br > 0.0F && !this.cv() && this.C) {
            this.w = this.cF() * this.br;
            if (this.a(pe.j)) {
               this.w = this.w + (this.b(pe.j).c() + 1) * 0.1F;
            }

            this.m(true);
            this.ai = true;
            if (snowman > 0.0F) {
               float snowman = ns.a(this.y * (float) Math.PI / 180.0F);
               float snowmanx = ns.b(this.y * (float) Math.PI / 180.0F);
               this.v = this.v + -0.4F * snowman * this.br;
               this.x = this.x + 0.4F * snowmanx * this.br;
               this.a("mob.horse.jump", 0.4F, 1.0F);
            }

            this.br = 0.0F;
         }

         this.S = 1.0F;
         this.aM = this.bI() * 0.1F;
         if (!this.o.D) {
            this.k((float)this.a(vy.d).e());
            super.g(snowman, snowman);
         }

         if (this.C) {
            this.br = 0.0F;
            this.m(false);
         }

         this.aA = this.aB;
         double snowman = this.s - this.p;
         double snowmanx = this.u - this.r;
         float snowmanxx = ns.a(snowman * snowman + snowmanx * snowmanx) * 4.0F;
         if (snowmanxx > 1.0F) {
            snowmanxx = 1.0F;
         }

         this.aB = this.aB + (snowmanxx - this.aB) * 0.4F;
         this.aC = this.aC + this.aB;
      } else {
         this.S = 0.5F;
         this.aM = 0.02F;
         super.g(snowman, snowman);
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("EatingHaystack", this.cy());
      snowman.a("ChestedHorse", this.cw());
      snowman.a("HasReproduced", this.cB());
      snowman.a("Bred", this.cA());
      snowman.a("Type", this.cl());
      snowman.a("Variant", this.cm());
      snowman.a("Temper", this.cC());
      snowman.a("Tame", this.co());
      snowman.a("OwnerUUID", this.ct());
      if (this.cw()) {
         du snowman = new du();

         for (int snowmanx = 2; snowmanx < this.bE.o_(); snowmanx++) {
            zx snowmanxx = this.bE.a(snowmanx);
            if (snowmanxx != null) {
               dn snowmanxxx = new dn();
               snowmanxxx.a("Slot", (byte)snowmanx);
               snowmanxx.b(snowmanxxx);
               snowman.a(snowmanxxx);
            }
         }

         snowman.a("Items", snowman);
      }

      if (this.bE.a(1) != null) {
         snowman.a("ArmorItem", this.bE.a(1).b(new dn()));
      }

      if (this.bE.a(0) != null) {
         snowman.a("SaddleItem", this.bE.a(0).b(new dn()));
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.r(snowman.n("EatingHaystack"));
      this.n(snowman.n("Bred"));
      this.o(snowman.n("ChestedHorse"));
      this.p(snowman.n("HasReproduced"));
      this.r(snowman.f("Type"));
      this.s(snowman.f("Variant"));
      this.t(snowman.f("Temper"));
      this.l(snowman.n("Tame"));
      String snowman = "";
      if (snowman.b("OwnerUUID", 8)) {
         snowman = snowman.j("OwnerUUID");
      } else {
         String snowmanx = snowman.j("Owner");
         snowman = lw.a(snowmanx);
      }

      if (snowman.length() > 0) {
         this.b(snowman);
      }

      qc snowmanx = this.by().a("Speed");
      if (snowmanx != null) {
         this.a(vy.d).a(snowmanx.b() * 0.25);
      }

      if (this.cw()) {
         du snowmanxx = snowman.c("Items", 10);
         this.da();

         for (int snowmanxxx = 0; snowmanxxx < snowmanxx.c(); snowmanxxx++) {
            dn snowmanxxxx = snowmanxx.b(snowmanxxx);
            int snowmanxxxxx = snowmanxxxx.d("Slot") & 255;
            if (snowmanxxxxx >= 2 && snowmanxxxxx < this.bE.o_()) {
               this.bE.a(snowmanxxxxx, zx.a(snowmanxxxx));
            }
         }
      }

      if (snowman.b("ArmorItem", 10)) {
         zx snowmanxx = zx.a(snowman.m("ArmorItem"));
         if (snowmanxx != null && a(snowmanxx.b())) {
            this.bE.a(1, snowmanxx);
         }
      }

      if (snowman.b("SaddleItem", 10)) {
         zx snowmanxx = zx.a(snowman.m("SaddleItem"));
         if (snowmanxx != null && snowmanxx.b() == zy.aA) {
            this.bE.a(0, snowmanxx);
         }
      } else if (snowman.n("Saddle")) {
         this.bE.a(0, new zx(zy.aA));
      }

      this.db();
   }

   @Override
   public boolean a(tm var1) {
      if (snowman == this) {
         return false;
      } else if (snowman.getClass() != this.getClass()) {
         return false;
      } else {
         tp snowman = (tp)snowman;
         if (this.dg() && snowman.dg()) {
            int snowmanx = this.cl();
            int snowmanxx = snowman.cl();
            return snowmanx == snowmanxx || snowmanx == 0 && snowmanxx == 1 || snowmanx == 1 && snowmanxx == 0;
         } else {
            return false;
         }
      }
   }

   @Override
   public ph a(ph var1) {
      tp snowman = (tp)snowman;
      tp snowmanx = new tp(this.o);
      int snowmanxx = this.cl();
      int snowmanxxx = snowman.cl();
      int snowmanxxxx = 0;
      if (snowmanxx == snowmanxxx) {
         snowmanxxxx = snowmanxx;
      } else if (snowmanxx == 0 && snowmanxxx == 1 || snowmanxx == 1 && snowmanxxx == 0) {
         snowmanxxxx = 2;
      }

      if (snowmanxxxx == 0) {
         int snowmanxxxxx = this.V.nextInt(9);
         int snowmanxxxxxx;
         if (snowmanxxxxx < 4) {
            snowmanxxxxxx = this.cm() & 0xFF;
         } else if (snowmanxxxxx < 8) {
            snowmanxxxxxx = snowman.cm() & 0xFF;
         } else {
            snowmanxxxxxx = this.V.nextInt(7);
         }

         int snowmanxxxxxxx = this.V.nextInt(5);
         if (snowmanxxxxxxx < 2) {
            snowmanxxxxxx |= this.cm() & 0xFF00;
         } else if (snowmanxxxxxxx < 4) {
            snowmanxxxxxx |= snowman.cm() & 0xFF00;
         } else {
            snowmanxxxxxx |= this.V.nextInt(5) << 8 & 0xFF00;
         }

         snowmanx.s(snowmanxxxxxx);
      }

      snowmanx.r(snowmanxxxx);
      double snowmanxxxxxxx = this.a(vy.a).b() + snowman.a(vy.a).b() + this.di();
      snowmanx.a(vy.a).a(snowmanxxxxxxx / 3.0);
      double snowmanxxxxxxxx = this.a(bt).b() + snowman.a(bt).b() + this.dj();
      snowmanx.a(bt).a(snowmanxxxxxxxx / 3.0);
      double snowmanxxxxxxxxx = this.a(vy.d).b() + snowman.a(vy.d).b() + this.dk();
      snowmanx.a(vy.d).a(snowmanxxxxxxxxx / 3.0);
      return snowmanx;
   }

   @Override
   public pu a(ok var1, pu var2) {
      snowman = super.a(snowman, snowman);
      int snowman = 0;
      int snowmanx = 0;
      if (snowman instanceof tp.a) {
         snowman = ((tp.a)snowman).a;
         snowmanx = ((tp.a)snowman).b & 0xFF | this.V.nextInt(5) << 8;
      } else {
         if (this.V.nextInt(10) == 0) {
            snowman = 1;
         } else {
            int snowmanxx = this.V.nextInt(7);
            int snowmanxxx = this.V.nextInt(5);
            snowman = 0;
            snowmanx = snowmanxx | snowmanxxx << 8;
         }

         snowman = new tp.a(snowman, snowmanx);
      }

      this.r(snowman);
      this.s(snowmanx);
      if (this.V.nextInt(5) == 0) {
         this.b(-24000);
      }

      if (snowman != 4 && snowman != 3) {
         this.a(vy.a).a((double)this.di());
         if (snowman == 0) {
            this.a(vy.d).a(this.dk());
         } else {
            this.a(vy.d).a(0.175F);
         }
      } else {
         this.a(vy.a).a(15.0);
         this.a(vy.d).a(0.2F);
      }

      if (snowman != 2 && snowman != 1) {
         this.a(bt).a(this.dj());
      } else {
         this.a(bt).a(0.5);
      }

      this.i(this.bu());
      return snowman;
   }

   public float p(float var1) {
      return this.bI + (this.bH - this.bI) * snowman;
   }

   public float q(float var1) {
      return this.bK + (this.bJ - this.bK) * snowman;
   }

   public float r(float var1) {
      return this.bM + (this.bL - this.bM) * snowman;
   }

   public void v(int var1) {
      if (this.cG()) {
         if (snowman < 0) {
            snowman = 0;
         } else {
            this.bG = true;
            this.dh();
         }

         if (snowman >= 90) {
            this.br = 1.0F;
         } else {
            this.br = 0.4F + 0.4F * snowman / 90.0F;
         }
      }
   }

   protected void t(boolean var1) {
      cy snowman = snowman ? cy.I : cy.l;

      for (int snowmanx = 0; snowmanx < 7; snowmanx++) {
         double snowmanxx = this.V.nextGaussian() * 0.02;
         double snowmanxxx = this.V.nextGaussian() * 0.02;
         double snowmanxxxx = this.V.nextGaussian() * 0.02;
         this.o
            .a(
               snowman,
               this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
               this.t + 0.5 + this.V.nextFloat() * this.K,
               this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
               snowmanxx,
               snowmanxxx,
               snowmanxxxx
            );
      }
   }

   @Override
   public void a(byte var1) {
      if (snowman == 7) {
         this.t(true);
      } else if (snowman == 6) {
         this.t(false);
      } else {
         super.a(snowman);
      }
   }

   @Override
   public void al() {
      super.al();
      if (this.bK > 0.0F) {
         float snowman = ns.a(this.aI * (float) Math.PI / 180.0F);
         float snowmanx = ns.b(this.aI * (float) Math.PI / 180.0F);
         float snowmanxx = 0.7F * this.bK;
         float snowmanxxx = 0.15F * this.bK;
         this.l.b(this.s + snowmanxx * snowman, this.t + this.an() + this.l.am() + snowmanxxx, this.u - snowmanxx * snowmanx);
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
      return snowman == zy.ck || snowman == zy.cl || snowman == zy.cm;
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
      if (snowman == 499 && this.cP()) {
         if (snowman == null && this.cw()) {
            this.o(false);
            this.da();
            return true;
         }

         if (snowman != null && snowman.b() == zw.a(afi.ae) && !this.cw()) {
            this.o(true);
            this.da();
            return true;
         }
      }

      int snowman = snowman - 400;
      if (snowman >= 0 && snowman < 2 && snowman < this.bE.o_()) {
         if (snowman == 0 && snowman != null && snowman.b() != zy.aA) {
            return false;
         } else if (snowman != 1 || (snowman == null || a(snowman.b())) && this.cO()) {
            this.bE.a(snowman, snowman);
            this.db();
            return true;
         } else {
            return false;
         }
      } else {
         int snowmanx = snowman - 500 + 2;
         if (snowmanx >= 2 && snowmanx < this.bE.o_()) {
            this.bE.a(snowmanx, snowman);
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
         this.a = snowman;
         this.b = snowman;
      }
   }
}
