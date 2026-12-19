import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;

public abstract class wn extends pr {
   public wm bi = new wm(this);
   private yd a = new yd();
   public xi bj;
   public xi bk;
   protected xg bl = new xg();
   protected int bm;
   public float bn;
   public float bo;
   public int bp;
   public double bq;
   public double br;
   public double bs;
   public double bt;
   public double bu;
   public double bv;
   protected boolean bw;
   public cj bx;
   private int b;
   public float by;
   public float bZ;
   public float bz;
   private cj c;
   private boolean d;
   private cj e;
   public wl bA = new wl();
   public int bB;
   public int bC;
   public float bD;
   private int f;
   private zx g;
   private int h;
   protected float bE = 0.1F;
   protected float bF = 0.02F;
   private int i;
   private final GameProfile bH;
   private boolean bI = false;
   public ur bG;

   public wn(adm var1, GameProfile var2) {
      super(snowman);
      this.aq = a(snowman);
      this.bH = snowman;
      this.bj = new xy(this.bi, !snowman.D, this);
      this.bk = this.bj;
      cj snowman = snowman.M();
      this.b(snowman.n() + 0.5, snowman.o() + 1, snowman.p() + 0.5, 0.0F, 0.0F);
      this.aV = 180.0F;
      this.X = 20;
   }

   @Override
   protected void aX() {
      super.aX();
      this.by().b(vy.e).a(1.0);
      this.a(vy.d).a(0.1F);
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Byte.valueOf((byte)0));
      this.ac.a(17, 0.0F);
      this.ac.a(18, Integer.valueOf(0));
      this.ac.a(10, Byte.valueOf((byte)0));
   }

   public zx bQ() {
      return this.g;
   }

   public int bR() {
      return this.h;
   }

   public boolean bS() {
      return this.g != null;
   }

   public int bT() {
      return this.bS() ? this.g.l() - this.h : 0;
   }

   public void bU() {
      if (this.g != null) {
         this.g.b(this.o, this, this.h);
      }

      this.bV();
   }

   public void bV() {
      this.g = null;
      this.h = 0;
      if (!this.o.D) {
         this.f(false);
      }
   }

   public boolean bW() {
      return this.bS() && this.g.b().e(this.g) == aba.d;
   }

   @Override
   public void t_() {
      this.T = this.v();
      if (this.v()) {
         this.C = false;
      }

      if (this.g != null) {
         zx snowman = this.bi.h();
         if (snowman == this.g) {
            if (this.h <= 25 && this.h % 4 == 0) {
               this.b(snowman, 5);
            }

            if (--this.h == 0 && !this.o.D) {
               this.s();
            }
         } else {
            this.bV();
         }
      }

      if (this.bp > 0) {
         this.bp--;
      }

      if (this.bJ()) {
         this.b++;
         if (this.b > 100) {
            this.b = 100;
         }

         if (!this.o.D) {
            if (!this.p()) {
               this.a(true, true, false);
            } else if (this.o.w()) {
               this.a(false, true, true);
            }
         }
      } else if (this.b > 0) {
         this.b++;
         if (this.b >= 110) {
            this.b = 0;
         }
      }

      super.t_();
      if (!this.o.D && this.bk != null && !this.bk.a(this)) {
         this.n();
         this.bk = this.bj;
      }

      if (this.at() && this.bA.a) {
         this.N();
      }

      this.bq = this.bt;
      this.br = this.bu;
      this.bs = this.bv;
      double snowman = this.s - this.bt;
      double snowmanx = this.t - this.bu;
      double snowmanxx = this.u - this.bv;
      double snowmanxxx = 10.0;
      if (snowman > snowmanxxx) {
         this.bq = this.bt = this.s;
      }

      if (snowmanxx > snowmanxxx) {
         this.bs = this.bv = this.u;
      }

      if (snowmanx > snowmanxxx) {
         this.br = this.bu = this.t;
      }

      if (snowman < -snowmanxxx) {
         this.bq = this.bt = this.s;
      }

      if (snowmanxx < -snowmanxxx) {
         this.bs = this.bv = this.u;
      }

      if (snowmanx < -snowmanxxx) {
         this.br = this.bu = this.t;
      }

      this.bt += snowman * 0.25;
      this.bv += snowmanxx * 0.25;
      this.bu += snowmanx * 0.25;
      if (this.m == null) {
         this.e = null;
      }

      if (!this.o.D) {
         this.bl.a(this);
         this.b(na.g);
         if (this.ai()) {
            this.b(na.h);
         }
      }

      int snowmanxxxx = 29999999;
      double snowmanxxxxx = ns.a(this.s, -2.9999999E7, 2.9999999E7);
      double snowmanxxxxxx = ns.a(this.u, -2.9999999E7, 2.9999999E7);
      if (snowmanxxxxx != this.s || snowmanxxxxxx != this.u) {
         this.b(snowmanxxxxx, this.t, snowmanxxxxxx);
      }
   }

   @Override
   public int L() {
      return this.bA.a ? 0 : 80;
   }

   @Override
   protected String P() {
      return "game.player.swim";
   }

   @Override
   protected String aa() {
      return "game.player.swim.splash";
   }

   @Override
   public int aq() {
      return 10;
   }

   @Override
   public void a(String var1, float var2, float var3) {
      this.o.a(this, snowman, snowman, snowman);
   }

   protected void b(zx var1, int var2) {
      if (snowman.m() == aba.c) {
         this.a("random.drink", 0.5F, this.o.s.nextFloat() * 0.1F + 0.9F);
      }

      if (snowman.m() == aba.b) {
         for (int snowman = 0; snowman < snowman; snowman++) {
            aui snowmanx = new aui((this.V.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
            snowmanx = snowmanx.a(-this.z * (float) Math.PI / 180.0F);
            snowmanx = snowmanx.b(-this.y * (float) Math.PI / 180.0F);
            double snowmanxx = -this.V.nextFloat() * 0.6 - 0.3;
            aui snowmanxxx = new aui((this.V.nextFloat() - 0.5) * 0.3, snowmanxx, 0.6);
            snowmanxxx = snowmanxxx.a(-this.z * (float) Math.PI / 180.0F);
            snowmanxxx = snowmanxxx.b(-this.y * (float) Math.PI / 180.0F);
            snowmanxxx = snowmanxxx.b(this.s, this.t + this.aS(), this.u);
            if (snowman.f()) {
               this.o.a(cy.K, snowmanxxx.a, snowmanxxx.b, snowmanxxx.c, snowmanx.a, snowmanx.b + 0.05, snowmanx.c, zw.b(snowman.b()), snowman.i());
            } else {
               this.o.a(cy.K, snowmanxxx.a, snowmanxxx.b, snowmanxxx.c, snowmanx.a, snowmanx.b + 0.05, snowmanx.c, zw.b(snowman.b()));
            }
         }

         this.a("random.eat", 0.5F + 0.5F * this.V.nextInt(2), (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
      }
   }

   protected void s() {
      if (this.g != null) {
         this.b(this.g, 16);
         int snowman = this.g.b;
         zx snowmanx = this.g.b(this.o, this);
         if (snowmanx != this.g || snowmanx != null && snowmanx.b != snowman) {
            this.bi.a[this.bi.c] = snowmanx;
            if (snowmanx.b == 0) {
               this.bi.a[this.bi.c] = null;
            }
         }

         this.bV();
      }
   }

   @Override
   public void a(byte var1) {
      if (snowman == 9) {
         this.s();
      } else if (snowman == 23) {
         this.bI = false;
      } else if (snowman == 22) {
         this.bI = true;
      } else {
         super.a(snowman);
      }
   }

   @Override
   protected boolean bD() {
      return this.bn() <= 0.0F || this.bJ();
   }

   protected void n() {
      this.bk = this.bj;
   }

   @Override
   public void ak() {
      if (!this.o.D && this.av()) {
         this.a(null);
         this.c(false);
      } else {
         double snowman = this.s;
         double snowmanx = this.t;
         double snowmanxx = this.u;
         float snowmanxxx = this.y;
         float snowmanxxxx = this.z;
         super.ak();
         this.bn = this.bo;
         this.bo = 0.0F;
         this.l(this.s - snowman, this.t - snowmanx, this.u - snowmanxx);
         if (this.m instanceof tt) {
            this.z = snowmanxxxx;
            this.y = snowmanxxx;
            this.aI = ((tt)this.m).aI;
         }
      }
   }

   @Override
   public void I() {
      this.a(0.6F, 1.8F);
      super.I();
      this.i(this.bu());
      this.ax = 0;
   }

   @Override
   protected void bK() {
      super.bK();
      this.bx();
      this.aK = this.y;
   }

   @Override
   public void m() {
      if (this.bm > 0) {
         this.bm--;
      }

      if (this.o.aa() == oj.a && this.o.Q().b("naturalRegeneration")) {
         if (this.bn() < this.bu() && this.W % 20 == 0) {
            this.h(1.0F);
         }

         if (this.bl.c() && this.W % 10 == 0) {
            this.bl.a(this.bl.a() + 1);
         }
      }

      this.bi.k();
      this.bn = this.bo;
      super.m();
      qc snowman = this.a(vy.d);
      if (!this.o.D) {
         snowman.a((double)this.bA.b());
      }

      this.aM = this.bF;
      if (this.aw()) {
         this.aM = (float)(this.aM + this.bF * 0.3);
      }

      this.k((float)snowman.e());
      float snowmanx = ns.a(this.v * this.v + this.x * this.x);
      float snowmanxx = (float)(Math.atan(-this.w * 0.2F) * 15.0);
      if (snowmanx > 0.1F) {
         snowmanx = 0.1F;
      }

      if (!this.C || this.bn() <= 0.0F) {
         snowmanx = 0.0F;
      }

      if (this.C || this.bn() <= 0.0F) {
         snowmanxx = 0.0F;
      }

      this.bo = this.bo + (snowmanx - this.bo) * 0.4F;
      this.aF = this.aF + (snowmanxx - this.aF) * 0.8F;
      if (this.bn() > 0.0F && !this.v()) {
         aug snowmanxxx = null;
         if (this.m != null && !this.m.I) {
            snowmanxxx = this.aR().a(this.m.aR()).b(1.0, 0.0, 1.0);
         } else {
            snowmanxxx = this.aR().b(1.0, 0.5, 1.0);
         }

         List<pk> snowmanxxxx = this.o.b(this, snowmanxxx);

         for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.size(); snowmanxxxxx++) {
            pk snowmanxxxxxx = snowmanxxxx.get(snowmanxxxxx);
            if (!snowmanxxxxxx.I) {
               this.d(snowmanxxxxxx);
            }
         }
      }
   }

   private void d(pk var1) {
      snowman.d(this);
   }

   public int bX() {
      return this.ac.c(18);
   }

   public void r(int var1) {
      this.ac.b(18, snowman);
   }

   public void s(int var1) {
      int snowman = this.bX();
      this.ac.b(18, snowman + snowman);
   }

   @Override
   public void a(ow var1) {
      super.a(snowman);
      this.a(0.2F, 0.2F);
      this.b(this.s, this.t, this.u);
      this.w = 0.1F;
      if (this.e_().equals("Notch")) {
         this.a(new zx(zy.e, 1), true, false);
      }

      if (!this.o.Q().b("keepInventory")) {
         this.bi.n();
      }

      if (snowman != null) {
         this.v = -ns.b((this.aw + this.y) * (float) Math.PI / 180.0F) * 0.1F;
         this.x = -ns.a((this.aw + this.y) * (float) Math.PI / 180.0F) * 0.1F;
      } else {
         this.v = this.x = 0.0;
      }

      this.b(na.y);
      this.a(na.h);
   }

   @Override
   protected String bo() {
      return "game.player.hurt";
   }

   @Override
   protected String bp() {
      return "game.player.die";
   }

   @Override
   public void b(pk var1, int var2) {
      this.s(snowman);
      Collection<auk> snowman = this.cp().a(auu.f);
      if (snowman instanceof wn) {
         this.b(na.B);
         snowman.addAll(this.cp().a(auu.e));
         snowman.addAll(this.e(snowman));
      } else {
         this.b(na.z);
      }

      for (auk snowmanx : snowman) {
         aum snowmanxx = this.cp().c(this.e_(), snowmanx);
         snowmanxx.a();
      }
   }

   private Collection<auk> e(pk var1) {
      aul snowman = this.cp().h(this.e_());
      if (snowman != null) {
         int snowmanx = snowman.l().b();
         if (snowmanx >= 0 && snowmanx < auu.i.length) {
            for (auk snowmanxx : this.cp().a(auu.i[snowmanx])) {
               aum snowmanxxx = this.cp().c(snowman.e_(), snowmanxx);
               snowmanxxx.a();
            }
         }
      }

      aul snowmanx = this.cp().h(snowman.e_());
      if (snowmanx != null) {
         int snowmanxx = snowmanx.l().b();
         if (snowmanxx >= 0 && snowmanxx < auu.h.length) {
            return this.cp().a(auu.h[snowmanxx]);
         }
      }

      return Lists.newArrayList();
   }

   public uz a(boolean var1) {
      return this.a(this.bi.a(this.bi.c, snowman && this.bi.h() != null ? this.bi.h().b : 1), false, true);
   }

   public uz a(zx var1, boolean var2) {
      return this.a(snowman, false, false);
   }

   public uz a(zx var1, boolean var2, boolean var3) {
      if (snowman == null) {
         return null;
      } else if (snowman.b == 0) {
         return null;
      } else {
         double snowman = this.t - 0.3F + this.aS();
         uz snowmanx = new uz(this.o, this.s, snowman, this.u, snowman);
         snowmanx.a(40);
         if (snowman) {
            snowmanx.c(this.e_());
         }

         if (snowman) {
            float snowmanxx = this.V.nextFloat() * 0.5F;
            float snowmanxxx = this.V.nextFloat() * (float) Math.PI * 2.0F;
            snowmanx.v = -ns.a(snowmanxxx) * snowmanxx;
            snowmanx.x = ns.b(snowmanxxx) * snowmanxx;
            snowmanx.w = 0.2F;
         } else {
            float snowmanxx = 0.3F;
            snowmanx.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * snowmanxx;
            snowmanx.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * snowmanxx;
            snowmanx.w = -ns.a(this.z / 180.0F * (float) Math.PI) * snowmanxx + 0.1F;
            float snowmanxxx = this.V.nextFloat() * (float) Math.PI * 2.0F;
            snowmanxx = 0.02F * this.V.nextFloat();
            snowmanx.v = snowmanx.v + Math.cos(snowmanxxx) * snowmanxx;
            snowmanx.w = snowmanx.w + (this.V.nextFloat() - this.V.nextFloat()) * 0.1F;
            snowmanx.x = snowmanx.x + Math.sin(snowmanxxx) * snowmanxx;
         }

         this.a(snowmanx);
         if (snowman) {
            this.b(na.v);
         }

         return snowmanx;
      }
   }

   protected void a(uz var1) {
      this.o.d(snowman);
   }

   public float a(afh var1) {
      float snowman = this.bi.a(snowman);
      if (snowman > 1.0F) {
         int snowmanx = ack.c(this);
         zx snowmanxx = this.bi.h();
         if (snowmanx > 0 && snowmanxx != null) {
            snowman += snowmanx * snowmanx + 1;
         }
      }

      if (this.a(pe.e)) {
         snowman *= 1.0F + (this.b(pe.e).c() + 1) * 0.2F;
      }

      if (this.a(pe.f)) {
         float snowmanx = 1.0F;
         switch (this.b(pe.f).c()) {
            case 0:
               snowmanx = 0.3F;
               break;
            case 1:
               snowmanx = 0.09F;
               break;
            case 2:
               snowmanx = 0.0027F;
               break;
            case 3:
            default:
               snowmanx = 8.1E-4F;
         }

         snowman *= snowmanx;
      }

      if (this.a(arm.h) && !ack.j(this)) {
         snowman /= 5.0F;
      }

      if (!this.C) {
         snowman /= 5.0F;
      }

      return snowman;
   }

   public boolean b(afh var1) {
      return this.bi.b(snowman);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.aq = a(this.bH);
      du snowman = snowman.c("Inventory", 10);
      this.bi.b(snowman);
      this.bi.c = snowman.f("SelectedItemSlot");
      this.bw = snowman.n("Sleeping");
      this.b = snowman.e("SleepTimer");
      this.bD = snowman.h("XpP");
      this.bB = snowman.f("XpLevel");
      this.bC = snowman.f("XpTotal");
      this.f = snowman.f("XpSeed");
      if (this.f == 0) {
         this.f = this.V.nextInt();
      }

      this.r(snowman.f("Score"));
      if (this.bw) {
         this.bx = new cj(this);
         this.a(true, true, false);
      }

      if (snowman.b("SpawnX", 99) && snowman.b("SpawnY", 99) && snowman.b("SpawnZ", 99)) {
         this.c = new cj(snowman.f("SpawnX"), snowman.f("SpawnY"), snowman.f("SpawnZ"));
         this.d = snowman.n("SpawnForced");
      }

      this.bl.a(snowman);
      this.bA.b(snowman);
      if (snowman.b("EnderItems", 9)) {
         du snowmanx = snowman.c("EnderItems", 10);
         this.a.a(snowmanx);
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Inventory", this.bi.a(new du()));
      snowman.a("SelectedItemSlot", this.bi.c);
      snowman.a("Sleeping", this.bw);
      snowman.a("SleepTimer", (short)this.b);
      snowman.a("XpP", this.bD);
      snowman.a("XpLevel", this.bB);
      snowman.a("XpTotal", this.bC);
      snowman.a("XpSeed", this.f);
      snowman.a("Score", this.bX());
      if (this.c != null) {
         snowman.a("SpawnX", this.c.n());
         snowman.a("SpawnY", this.c.o());
         snowman.a("SpawnZ", this.c.p());
         snowman.a("SpawnForced", this.d);
      }

      this.bl.b(snowman);
      this.bA.a(snowman);
      snowman.a("EnderItems", this.a.h());
      zx snowman = this.bi.h();
      if (snowman != null && snowman.b() != null) {
         snowman.a("SelectedItem", snowman.b(new dn()));
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else if (this.bA.a && !snowman.g()) {
         return false;
      } else {
         this.aQ = 0;
         if (this.bn() <= 0.0F) {
            return false;
         } else {
            if (this.bJ() && !this.o.D) {
               this.a(true, true, false);
            }

            if (snowman.r()) {
               if (this.o.aa() == oj.a) {
                  snowman = 0.0F;
               }

               if (this.o.aa() == oj.b) {
                  snowman = snowman / 2.0F + 1.0F;
               }

               if (this.o.aa() == oj.d) {
                  snowman = snowman * 3.0F / 2.0F;
               }
            }

            if (snowman == 0.0F) {
               return false;
            } else {
               pk snowman = snowman.j();
               if (snowman instanceof wq && ((wq)snowman).c != null) {
                  snowman = ((wq)snowman).c;
               }

               return super.a(snowman, snowman);
            }
         }
      }
   }

   public boolean a(wn var1) {
      auq snowman = this.bO();
      auq snowmanx = snowman.bO();
      if (snowman == null) {
         return true;
      } else {
         return !snowman.a(snowmanx) ? true : snowman.g();
      }
   }

   @Override
   protected void j(float var1) {
      this.bi.a(snowman);
   }

   @Override
   public int br() {
      return this.bi.m();
   }

   public float bY() {
      int snowman = 0;

      for (zx snowmanx : this.bi.b) {
         if (snowmanx != null) {
            snowman++;
         }
      }

      return (float)snowman / this.bi.b.length;
   }

   @Override
   protected void d(ow var1, float var2) {
      if (!this.b(snowman)) {
         if (!snowman.e() && this.bW() && snowman > 0.0F) {
            snowman = (1.0F + snowman) * 0.5F;
         }

         snowman = this.b(snowman, snowman);
         snowman = this.c(snowman, snowman);
         float var7 = Math.max(snowman - this.bN(), 0.0F);
         this.m(this.bN() - (snowman - var7));
         if (var7 != 0.0F) {
            this.a(snowman.f());
            float snowman = this.bn();
            this.i(this.bn() - var7);
            this.bs().a(snowman, snowman, var7);
            if (var7 < 3.4028235E37F) {
               this.a(na.x, Math.round(var7 * 10.0F));
            }
         }
      }
   }

   public void a(aln var1) {
   }

   public void a(adc var1) {
   }

   public void a(acy var1) {
   }

   public void a(og var1) {
   }

   public void a(tp var1, og var2) {
   }

   public void a(ol var1) {
   }

   public void a(zx var1) {
   }

   public boolean u(pk var1) {
      if (this.v()) {
         if (snowman instanceof og) {
            this.a((og)snowman);
         }

         return false;
      } else {
         zx snowman = this.bZ();
         zx snowmanx = snowman != null ? snowman.k() : null;
         if (!snowman.e(this)) {
            if (snowman != null && snowman instanceof pr) {
               if (this.bA.d) {
                  snowman = snowmanx;
               }

               if (snowman.a(this, (pr)snowman)) {
                  if (snowman.b <= 0 && !this.bA.d) {
                     this.ca();
                  }

                  return true;
               }
            }

            return false;
         } else {
            if (snowman != null && snowman == this.bZ()) {
               if (snowman.b <= 0 && !this.bA.d) {
                  this.ca();
               } else if (snowman.b < snowmanx.b && this.bA.d) {
                  snowman.b = snowmanx.b;
               }
            }

            return true;
         }
      }
   }

   public zx bZ() {
      return this.bi.h();
   }

   public void ca() {
      this.bi.a(this.bi.c, null);
   }

   @Override
   public double am() {
      return -0.35;
   }

   public void f(pk var1) {
      if (snowman.aD()) {
         if (!snowman.l(this)) {
            float snowman = (float)this.a(vy.e).e();
            int snowmanx = 0;
            float snowmanxx = 0.0F;
            if (snowman instanceof pr) {
               snowmanxx = ack.a(this.bA(), ((pr)snowman).bz());
            } else {
               snowmanxx = ack.a(this.bA(), pw.a);
            }

            snowmanx += ack.a((pr)this);
            if (this.aw()) {
               snowmanx++;
            }

            if (snowman > 0.0F || snowmanxx > 0.0F) {
               boolean snowmanxxx = this.O > 0.0F && !this.C && !this.k_() && !this.V() && !this.a(pe.q) && this.m == null && snowman instanceof pr;
               if (snowmanxxx && snowman > 0.0F) {
                  snowman *= 1.5F;
               }

               snowman += snowmanxx;
               boolean snowmanxxxx = false;
               int snowmanxxxxx = ack.b((pr)this);
               if (snowman instanceof pr && snowmanxxxxx > 0 && !snowman.at()) {
                  snowmanxxxx = true;
                  snowman.e(1);
               }

               double snowmanxxxxxx = snowman.v;
               double snowmanxxxxxxx = snowman.w;
               double snowmanxxxxxxxx = snowman.x;
               boolean snowmanxxxxxxxxx = snowman.a(ow.a(this), snowman);
               if (snowmanxxxxxxxxx) {
                  if (snowmanx > 0) {
                     snowman.g(-ns.a(this.y * (float) Math.PI / 180.0F) * snowmanx * 0.5F, 0.1, ns.b(this.y * (float) Math.PI / 180.0F) * snowmanx * 0.5F);
                     this.v *= 0.6;
                     this.x *= 0.6;
                     this.d(false);
                  }

                  if (snowman instanceof lf && snowman.G) {
                     ((lf)snowman).a.a(new hm(snowman));
                     snowman.G = false;
                     snowman.v = snowmanxxxxxx;
                     snowman.w = snowmanxxxxxxx;
                     snowman.x = snowmanxxxxxxxx;
                  }

                  if (snowmanxxx) {
                     this.b(snowman);
                  }

                  if (snowmanxx > 0.0F) {
                     this.c(snowman);
                  }

                  if (snowman >= 18.0F) {
                     this.b(mr.F);
                  }

                  this.p(snowman);
                  if (snowman instanceof pr) {
                     ack.a((pr)snowman, this);
                  }

                  ack.b(this, snowman);
                  zx snowmanxxxxxxxxxx = this.bZ();
                  pk snowmanxxxxxxxxxxx = snowman;
                  if (snowman instanceof ue) {
                     ud snowmanxxxxxxxxxxxx = ((ue)snowman).a;
                     if (snowmanxxxxxxxxxxxx instanceof pr) {
                        snowmanxxxxxxxxxxx = (pr)snowmanxxxxxxxxxxxx;
                     }
                  }

                  if (snowmanxxxxxxxxxx != null && snowmanxxxxxxxxxxx instanceof pr) {
                     snowmanxxxxxxxxxx.a((pr)snowmanxxxxxxxxxxx, this);
                     if (snowmanxxxxxxxxxx.b <= 0) {
                        this.ca();
                     }
                  }

                  if (snowman instanceof pr) {
                     this.a(na.w, Math.round(snowman * 10.0F));
                     if (snowmanxxxxx > 0) {
                        snowman.e(snowmanxxxxx * 4);
                     }
                  }

                  this.a(0.3F);
               } else if (snowmanxxxx) {
                  snowman.N();
               }
            }
         }
      }
   }

   public void b(pk var1) {
   }

   public void c(pk var1) {
   }

   public void cb() {
   }

   @Override
   public void J() {
      super.J();
      this.bj.b(this);
      if (this.bk != null) {
         this.bk.b(this);
      }
   }

   @Override
   public boolean aj() {
      return !this.bw && super.aj();
   }

   public boolean cc() {
      return false;
   }

   public GameProfile cd() {
      return this.bH;
   }

   public wn.a a(cj var1) {
      if (!this.o.D) {
         if (this.bJ() || !this.ai()) {
            return wn.a.e;
         }

         if (!this.o.t.d()) {
            return wn.a.b;
         }

         if (this.o.w()) {
            return wn.a.c;
         }

         if (Math.abs(this.s - snowman.n()) > 3.0 || Math.abs(this.t - snowman.o()) > 2.0 || Math.abs(this.u - snowman.p()) > 3.0) {
            return wn.a.d;
         }

         double snowman = 8.0;
         double snowmanx = 5.0;
         List<vv> snowmanxx = this.o.a(vv.class, new aug(snowman.n() - snowman, snowman.o() - snowmanx, snowman.p() - snowman, snowman.n() + snowman, snowman.o() + snowmanx, snowman.p() + snowman));
         if (!snowmanxx.isEmpty()) {
            return wn.a.f;
         }
      }

      if (this.au()) {
         this.a(null);
      }

      this.a(0.2F, 0.2F);
      if (this.o.e(snowman)) {
         cq snowman = this.o.p(snowman).b(age.O);
         float snowmanx = 0.5F;
         float snowmanxx = 0.5F;
         switch (snowman) {
            case d:
               snowmanxx = 0.9F;
               break;
            case c:
               snowmanxx = 0.1F;
               break;
            case e:
               snowmanx = 0.1F;
               break;
            case f:
               snowmanx = 0.9F;
         }

         this.a(snowman);
         this.b(snowman.n() + snowmanx, snowman.o() + 0.6875F, snowman.p() + snowmanxx);
      } else {
         this.b(snowman.n() + 0.5F, snowman.o() + 0.6875F, snowman.p() + 0.5F);
      }

      this.bw = true;
      this.b = 0;
      this.bx = snowman;
      this.v = this.x = this.w = 0.0;
      if (!this.o.D) {
         this.o.d();
      }

      return wn.a.a;
   }

   private void a(cq var1) {
      this.by = 0.0F;
      this.bz = 0.0F;
      switch (snowman) {
         case d:
            this.bz = -1.8F;
            break;
         case c:
            this.bz = 1.8F;
            break;
         case e:
            this.by = 1.8F;
            break;
         case f:
            this.by = -1.8F;
      }
   }

   public void a(boolean var1, boolean var2, boolean var3) {
      this.a(0.6F, 1.8F);
      alz snowman = this.o.p(this.bx);
      if (this.bx != null && snowman.c() == afi.C) {
         this.o.a(this.bx, snowman.a(afg.b, false), 4);
         cj snowmanx = afg.a(this.o, this.bx, 0);
         if (snowmanx == null) {
            snowmanx = this.bx.a();
         }

         this.b(snowmanx.n() + 0.5F, snowmanx.o() + 0.1F, snowmanx.p() + 0.5F);
      }

      this.bw = false;
      if (!this.o.D && snowman) {
         this.o.d();
      }

      this.b = snowman ? 0 : 100;
      if (snowman) {
         this.a(this.bx, false);
      }
   }

   private boolean p() {
      return this.o.p(this.bx).c() == afi.C;
   }

   public static cj a(adm var0, cj var1, boolean var2) {
      afh snowman = snowman.p(snowman).c();
      if (snowman != afi.C) {
         if (!snowman) {
            return null;
         } else {
            boolean snowmanx = snowman.g();
            boolean snowmanxx = snowman.p(snowman.a()).c().g();
            return snowmanx && snowmanxx ? snowman : null;
         }
      } else {
         return afg.a(snowman, snowman, 0);
      }
   }

   public float ce() {
      if (this.bx != null) {
         cq snowman = this.o.p(this.bx).b(age.O);
         switch (snowman) {
            case d:
               return 90.0F;
            case c:
               return 270.0F;
            case e:
               return 0.0F;
            case f:
               return 180.0F;
         }
      }

      return 0.0F;
   }

   @Override
   public boolean bJ() {
      return this.bw;
   }

   public boolean cf() {
      return this.bw && this.b >= 100;
   }

   public int cg() {
      return this.b;
   }

   public void b(eu var1) {
   }

   public cj ch() {
      return this.c;
   }

   public boolean ci() {
      return this.d;
   }

   public void a(cj var1, boolean var2) {
      if (snowman != null) {
         this.c = snowman;
         this.d = snowman;
      } else {
         this.c = null;
         this.d = false;
      }
   }

   public void b(mw var1) {
      this.a(snowman, 1);
   }

   public void a(mw var1, int var2) {
   }

   public void a(mw var1) {
   }

   @Override
   public void bF() {
      super.bF();
      this.b(na.u);
      if (this.aw()) {
         this.a(0.8F);
      } else {
         this.a(0.2F);
      }
   }

   @Override
   public void g(float var1, float var2) {
      double snowman = this.s;
      double snowmanx = this.t;
      double snowmanxx = this.u;
      if (this.bA.b && this.m == null) {
         double snowmanxxx = this.w;
         float snowmanxxxx = this.aM;
         this.aM = this.bA.a() * (this.aw() ? 2 : 1);
         super.g(snowman, snowman);
         this.w = snowmanxxx * 0.6;
         this.aM = snowmanxxxx;
      } else {
         super.g(snowman, snowman);
      }

      this.k(this.s - snowman, this.t - snowmanx, this.u - snowmanxx);
   }

   @Override
   public float bI() {
      return (float)this.a(vy.d).e();
   }

   public void k(double var1, double var3, double var5) {
      if (this.m == null) {
         if (this.a(arm.h)) {
            int snowman = Math.round(ns.a(snowman * snowman + snowman * snowman + snowman * snowman) * 100.0F);
            if (snowman > 0) {
               this.a(na.p, snowman);
               this.a(0.015F * snowman * 0.01F);
            }
         } else if (this.V()) {
            int snowman = Math.round(ns.a(snowman * snowman + snowman * snowman) * 100.0F);
            if (snowman > 0) {
               this.a(na.l, snowman);
               this.a(0.015F * snowman * 0.01F);
            }
         } else if (this.k_()) {
            if (snowman > 0.0) {
               this.a(na.n, (int)Math.round(snowman * 100.0));
            }
         } else if (this.C) {
            int snowman = Math.round(ns.a(snowman * snowman + snowman * snowman) * 100.0F);
            if (snowman > 0) {
               this.a(na.i, snowman);
               if (this.aw()) {
                  this.a(na.k, snowman);
                  this.a(0.099999994F * snowman * 0.01F);
               } else {
                  if (this.av()) {
                     this.a(na.j, snowman);
                  }

                  this.a(0.01F * snowman * 0.01F);
               }
            }
         } else {
            int snowman = Math.round(ns.a(snowman * snowman + snowman * snowman) * 100.0F);
            if (snowman > 25) {
               this.a(na.o, snowman);
            }
         }
      }
   }

   private void l(double var1, double var3, double var5) {
      if (this.m != null) {
         int snowman = Math.round(ns.a(snowman * snowman + snowman * snowman + snowman * snowman) * 100.0F);
         if (snowman > 0) {
            if (this.m instanceof va) {
               this.a(na.q, snowman);
               if (this.e == null) {
                  this.e = new cj(this);
               } else if (this.e.c(ns.c(this.s), ns.c(this.t), ns.c(this.u)) >= 1000000.0) {
                  this.b(mr.q);
               }
            } else if (this.m instanceof ux) {
               this.a(na.r, snowman);
            } else if (this.m instanceof tt) {
               this.a(na.s, snowman);
            } else if (this.m instanceof tp) {
               this.a(na.t, snowman);
            }
         }
      }
   }

   @Override
   public void e(float var1, float var2) {
      if (!this.bA.c) {
         if (snowman >= 2.0F) {
            this.a(na.m, (int)Math.round(snowman * 100.0));
         }

         super.e(snowman, snowman);
      }
   }

   @Override
   protected void X() {
      if (!this.v()) {
         super.X();
      }
   }

   @Override
   protected String n(int var1) {
      return snowman > 4 ? "game.player.hurt.fall.big" : "game.player.hurt.fall.small";
   }

   @Override
   public void a(pr var1) {
      if (snowman instanceof vq) {
         this.b(mr.s);
      }

      pm.a snowman = pm.a.get(pm.a(snowman));
      if (snowman != null) {
         this.b(snowman.d);
      }
   }

   @Override
   public void aA() {
      if (!this.bA.b) {
         super.aA();
      }
   }

   @Override
   public zx q(int var1) {
      return this.bi.e(snowman);
   }

   public void u(int var1) {
      this.s(snowman);
      int snowman = Integer.MAX_VALUE - this.bC;
      if (snowman > snowman) {
         snowman = snowman;
      }

      this.bD = this.bD + (float)snowman / this.ck();

      for (this.bC += snowman; this.bD >= 1.0F; this.bD = this.bD / this.ck()) {
         this.bD = (this.bD - 1.0F) * this.ck();
         this.a(1);
      }
   }

   public int cj() {
      return this.f;
   }

   public void b(int var1) {
      this.bB -= snowman;
      if (this.bB < 0) {
         this.bB = 0;
         this.bD = 0.0F;
         this.bC = 0;
      }

      this.f = this.V.nextInt();
   }

   public void a(int var1) {
      this.bB += snowman;
      if (this.bB < 0) {
         this.bB = 0;
         this.bD = 0.0F;
         this.bC = 0;
      }

      if (snowman > 0 && this.bB % 5 == 0 && this.i < this.W - 100.0F) {
         float snowman = this.bB > 30 ? 1.0F : this.bB / 30.0F;
         this.o.a((pk)this, "random.levelup", snowman * 0.75F, 1.0F);
         this.i = this.W;
      }
   }

   public int ck() {
      if (this.bB >= 30) {
         return 112 + (this.bB - 30) * 9;
      } else {
         return this.bB >= 15 ? 37 + (this.bB - 15) * 5 : 7 + this.bB * 2;
      }
   }

   public void a(float var1) {
      if (!this.bA.a) {
         if (!this.o.D) {
            this.bl.a(snowman);
         }
      }
   }

   public xg cl() {
      return this.bl;
   }

   public boolean j(boolean var1) {
      return (snowman || this.bl.c()) && !this.bA.a;
   }

   public boolean cm() {
      return this.bn() > 0.0F && this.bn() < this.bu();
   }

   public void a(zx var1, int var2) {
      if (snowman != this.g) {
         this.g = snowman;
         this.h = snowman;
         if (!this.o.D) {
            this.f(true);
         }
      }
   }

   public boolean cn() {
      return this.bA.e;
   }

   public boolean a(cj var1, cq var2, zx var3) {
      if (this.bA.e) {
         return true;
      } else if (snowman == null) {
         return false;
      } else {
         cj snowman = snowman.a(snowman.d());
         afh snowmanx = this.o.p(snowman).c();
         return snowman.d(snowmanx) || snowman.x();
      }
   }

   @Override
   protected int b(wn var1) {
      if (this.o.Q().b("keepInventory")) {
         return 0;
      } else {
         int snowman = this.bB * 7;
         return snowman > 100 ? 100 : snowman;
      }
   }

   @Override
   protected boolean bb() {
      return true;
   }

   @Override
   public boolean aO() {
      return true;
   }

   public void a(wn var1, boolean var2) {
      if (snowman) {
         this.bi.b(snowman.bi);
         this.i(snowman.bn());
         this.bl = snowman.bl;
         this.bB = snowman.bB;
         this.bC = snowman.bC;
         this.bD = snowman.bD;
         this.r(snowman.bX());
         this.an = snowman.an;
         this.ao = snowman.ao;
         this.ap = snowman.ap;
      } else if (this.o.Q().b("keepInventory")) {
         this.bi.b(snowman.bi);
         this.bB = snowman.bB;
         this.bC = snowman.bC;
         this.bD = snowman.bD;
         this.r(snowman.bX());
      }

      this.f = snowman.f;
      this.a = snowman.a;
      this.H().b(10, snowman.H().a(10));
   }

   @Override
   protected boolean s_() {
      return !this.bA.b;
   }

   public void t() {
   }

   public void a(adp.a var1) {
   }

   @Override
   public String e_() {
      return this.bH.getName();
   }

   public yd co() {
      return this.a;
   }

   @Override
   public zx p(int var1) {
      return snowman == 0 ? this.bi.h() : this.bi.b[snowman - 1];
   }

   @Override
   public zx bA() {
      return this.bi.h();
   }

   @Override
   public void c(int var1, zx var2) {
      this.bi.b[snowman] = snowman;
   }

   @Override
   public boolean f(wn var1) {
      if (!this.ax()) {
         return false;
      } else if (snowman.v()) {
         return false;
      } else {
         auq snowman = this.bO();
         return snowman == null || snowman == null || snowman.bO() != snowman || !snowman.h();
      }
   }

   public abstract boolean v();

   @Override
   public zx[] as() {
      return this.bi.b;
   }

   @Override
   public boolean aL() {
      return !this.bA.b;
   }

   public auo cp() {
      return this.o.Z();
   }

   @Override
   public auq bO() {
      return this.cp().h(this.e_());
   }

   @Override
   public eu f_() {
      eu snowman = new fa(aul.a(this.bO(), this.e_()));
      snowman.b().a(new et(et.a.e, "/msg " + this.e_() + " "));
      snowman.b().a(this.aQ());
      snowman.b().a(this.e_());
      return snowman;
   }

   @Override
   public float aS() {
      float snowman = 1.62F;
      if (this.bJ()) {
         snowman = 0.2F;
      }

      if (this.av()) {
         snowman -= 0.08F;
      }

      return snowman;
   }

   @Override
   public void m(float var1) {
      if (snowman < 0.0F) {
         snowman = 0.0F;
      }

      this.H().b(17, snowman);
   }

   @Override
   public float bN() {
      return this.H().d(17);
   }

   public static UUID a(GameProfile var0) {
      UUID snowman = snowman.getId();
      if (snowman == null) {
         snowman = b(snowman.getName());
      }

      return snowman;
   }

   public static UUID b(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + snowman).getBytes(Charsets.UTF_8));
   }

   public boolean a(on var1) {
      if (snowman.a()) {
         return true;
      } else {
         zx snowman = this.bZ();
         return snowman != null && snowman.s() ? snowman.q().equals(snowman.b()) : false;
      }
   }

   public boolean a(wo var1) {
      return (this.H().a(10) & snowman.a()) == snowman.a();
   }

   @Override
   public boolean u_() {
      return MinecraftServer.N().d[0].Q().b("sendCommandFeedback");
   }

   @Override
   public boolean d(int var1, zx var2) {
      if (snowman >= 0 && snowman < this.bi.a.length) {
         this.bi.a(snowman, snowman);
         return true;
      } else {
         int snowman = snowman - 100;
         if (snowman >= 0 && snowman < this.bi.b.length) {
            int snowmanx = snowman + 1;
            if (snowman != null && snowman.b() != null) {
               if (snowman.b() instanceof yj) {
                  if (ps.c(snowman) != snowmanx) {
                     return false;
                  }
               } else if (snowmanx != 4 || snowman.b() != zy.bX && !(snowman.b() instanceof yo)) {
                  return false;
               }
            }

            this.bi.a(snowman + this.bi.a.length, snowman);
            return true;
         } else {
            int snowmanx = snowman - 200;
            if (snowmanx >= 0 && snowmanx < this.a.o_()) {
               this.a.a(snowmanx, snowman);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public boolean cq() {
      return this.bI;
   }

   public void k(boolean var1) {
      this.bI = snowman;
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e,
      f;
   }

   public static enum b {
      a(0, "options.chat.visibility.full"),
      b(1, "options.chat.visibility.system"),
      c(2, "options.chat.visibility.hidden");

      private static final wn.b[] d = new wn.b[values().length];
      private final int e;
      private final String f;

      private b(int var3, String var4) {
         this.e = snowman;
         this.f = snowman;
      }

      public int a() {
         return this.e;
      }

      public static wn.b a(int var0) {
         return d[snowman % d.length];
      }

      public String b() {
         return this.f;
      }

      static {
         for (wn.b snowman : values()) {
            d[snowman.e] = snowman;
         }
      }
   }
}
