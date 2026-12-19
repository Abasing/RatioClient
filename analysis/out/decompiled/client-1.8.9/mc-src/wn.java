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
      super(☃);
      this.aq = a(☃);
      this.bH = ☃;
      this.bj = new xy(this.bi, !☃.D, this);
      this.bk = this.bj;
      cj ☃ = ☃.M();
      this.b(☃.n() + 0.5, ☃.o() + 1, ☃.p() + 0.5, 0.0F, 0.0F);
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
         zx ☃ = this.bi.h();
         if (☃ == this.g) {
            if (this.h <= 25 && this.h % 4 == 0) {
               this.b(☃, 5);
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
      double ☃ = this.s - this.bt;
      double ☃x = this.t - this.bu;
      double ☃xx = this.u - this.bv;
      double ☃xxx = 10.0;
      if (☃ > ☃xxx) {
         this.bq = this.bt = this.s;
      }

      if (☃xx > ☃xxx) {
         this.bs = this.bv = this.u;
      }

      if (☃x > ☃xxx) {
         this.br = this.bu = this.t;
      }

      if (☃ < -☃xxx) {
         this.bq = this.bt = this.s;
      }

      if (☃xx < -☃xxx) {
         this.bs = this.bv = this.u;
      }

      if (☃x < -☃xxx) {
         this.br = this.bu = this.t;
      }

      this.bt += ☃ * 0.25;
      this.bv += ☃xx * 0.25;
      this.bu += ☃x * 0.25;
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

      int ☃xxxx = 29999999;
      double ☃xxxxx = ns.a(this.s, -2.9999999E7, 2.9999999E7);
      double ☃xxxxxx = ns.a(this.u, -2.9999999E7, 2.9999999E7);
      if (☃xxxxx != this.s || ☃xxxxxx != this.u) {
         this.b(☃xxxxx, this.t, ☃xxxxxx);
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
      this.o.a(this, ☃, ☃, ☃);
   }

   protected void b(zx var1, int var2) {
      if (☃.m() == aba.c) {
         this.a("random.drink", 0.5F, this.o.s.nextFloat() * 0.1F + 0.9F);
      }

      if (☃.m() == aba.b) {
         for (int ☃ = 0; ☃ < ☃; ☃++) {
            aui ☃x = new aui((this.V.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
            ☃x = ☃x.a(-this.z * (float) Math.PI / 180.0F);
            ☃x = ☃x.b(-this.y * (float) Math.PI / 180.0F);
            double ☃xx = -this.V.nextFloat() * 0.6 - 0.3;
            aui ☃xxx = new aui((this.V.nextFloat() - 0.5) * 0.3, ☃xx, 0.6);
            ☃xxx = ☃xxx.a(-this.z * (float) Math.PI / 180.0F);
            ☃xxx = ☃xxx.b(-this.y * (float) Math.PI / 180.0F);
            ☃xxx = ☃xxx.b(this.s, this.t + this.aS(), this.u);
            if (☃.f()) {
               this.o.a(cy.K, ☃xxx.a, ☃xxx.b, ☃xxx.c, ☃x.a, ☃x.b + 0.05, ☃x.c, zw.b(☃.b()), ☃.i());
            } else {
               this.o.a(cy.K, ☃xxx.a, ☃xxx.b, ☃xxx.c, ☃x.a, ☃x.b + 0.05, ☃x.c, zw.b(☃.b()));
            }
         }

         this.a("random.eat", 0.5F + 0.5F * this.V.nextInt(2), (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
      }
   }

   protected void s() {
      if (this.g != null) {
         this.b(this.g, 16);
         int ☃ = this.g.b;
         zx ☃x = this.g.b(this.o, this);
         if (☃x != this.g || ☃x != null && ☃x.b != ☃) {
            this.bi.a[this.bi.c] = ☃x;
            if (☃x.b == 0) {
               this.bi.a[this.bi.c] = null;
            }
         }

         this.bV();
      }
   }

   @Override
   public void a(byte var1) {
      if (☃ == 9) {
         this.s();
      } else if (☃ == 23) {
         this.bI = false;
      } else if (☃ == 22) {
         this.bI = true;
      } else {
         super.a(☃);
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
         double ☃ = this.s;
         double ☃x = this.t;
         double ☃xx = this.u;
         float ☃xxx = this.y;
         float ☃xxxx = this.z;
         super.ak();
         this.bn = this.bo;
         this.bo = 0.0F;
         this.l(this.s - ☃, this.t - ☃x, this.u - ☃xx);
         if (this.m instanceof tt) {
            this.z = ☃xxxx;
            this.y = ☃xxx;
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
      qc ☃ = this.a(vy.d);
      if (!this.o.D) {
         ☃.a((double)this.bA.b());
      }

      this.aM = this.bF;
      if (this.aw()) {
         this.aM = (float)(this.aM + this.bF * 0.3);
      }

      this.k((float)☃.e());
      float ☃x = ns.a(this.v * this.v + this.x * this.x);
      float ☃xx = (float)(Math.atan(-this.w * 0.2F) * 15.0);
      if (☃x > 0.1F) {
         ☃x = 0.1F;
      }

      if (!this.C || this.bn() <= 0.0F) {
         ☃x = 0.0F;
      }

      if (this.C || this.bn() <= 0.0F) {
         ☃xx = 0.0F;
      }

      this.bo = this.bo + (☃x - this.bo) * 0.4F;
      this.aF = this.aF + (☃xx - this.aF) * 0.8F;
      if (this.bn() > 0.0F && !this.v()) {
         aug ☃xxx = null;
         if (this.m != null && !this.m.I) {
            ☃xxx = this.aR().a(this.m.aR()).b(1.0, 0.0, 1.0);
         } else {
            ☃xxx = this.aR().b(1.0, 0.5, 1.0);
         }

         List<pk> ☃xxxx = this.o.b(this, ☃xxx);

         for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.size(); ☃xxxxx++) {
            pk ☃xxxxxx = ☃xxxx.get(☃xxxxx);
            if (!☃xxxxxx.I) {
               this.d(☃xxxxxx);
            }
         }
      }
   }

   private void d(pk var1) {
      ☃.d(this);
   }

   public int bX() {
      return this.ac.c(18);
   }

   public void r(int var1) {
      this.ac.b(18, ☃);
   }

   public void s(int var1) {
      int ☃ = this.bX();
      this.ac.b(18, ☃ + ☃);
   }

   @Override
   public void a(ow var1) {
      super.a(☃);
      this.a(0.2F, 0.2F);
      this.b(this.s, this.t, this.u);
      this.w = 0.1F;
      if (this.e_().equals("Notch")) {
         this.a(new zx(zy.e, 1), true, false);
      }

      if (!this.o.Q().b("keepInventory")) {
         this.bi.n();
      }

      if (☃ != null) {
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
      this.s(☃);
      Collection<auk> ☃ = this.cp().a(auu.f);
      if (☃ instanceof wn) {
         this.b(na.B);
         ☃.addAll(this.cp().a(auu.e));
         ☃.addAll(this.e(☃));
      } else {
         this.b(na.z);
      }

      for (auk ☃x : ☃) {
         aum ☃xx = this.cp().c(this.e_(), ☃x);
         ☃xx.a();
      }
   }

   private Collection<auk> e(pk var1) {
      aul ☃ = this.cp().h(this.e_());
      if (☃ != null) {
         int ☃x = ☃.l().b();
         if (☃x >= 0 && ☃x < auu.i.length) {
            for (auk ☃xx : this.cp().a(auu.i[☃x])) {
               aum ☃xxx = this.cp().c(☃.e_(), ☃xx);
               ☃xxx.a();
            }
         }
      }

      aul ☃x = this.cp().h(☃.e_());
      if (☃x != null) {
         int ☃xx = ☃x.l().b();
         if (☃xx >= 0 && ☃xx < auu.h.length) {
            return this.cp().a(auu.h[☃xx]);
         }
      }

      return Lists.newArrayList();
   }

   public uz a(boolean var1) {
      return this.a(this.bi.a(this.bi.c, ☃ && this.bi.h() != null ? this.bi.h().b : 1), false, true);
   }

   public uz a(zx var1, boolean var2) {
      return this.a(☃, false, false);
   }

   public uz a(zx var1, boolean var2, boolean var3) {
      if (☃ == null) {
         return null;
      } else if (☃.b == 0) {
         return null;
      } else {
         double ☃ = this.t - 0.3F + this.aS();
         uz ☃x = new uz(this.o, this.s, ☃, this.u, ☃);
         ☃x.a(40);
         if (☃) {
            ☃x.c(this.e_());
         }

         if (☃) {
            float ☃xx = this.V.nextFloat() * 0.5F;
            float ☃xxx = this.V.nextFloat() * (float) Math.PI * 2.0F;
            ☃x.v = -ns.a(☃xxx) * ☃xx;
            ☃x.x = ns.b(☃xxx) * ☃xx;
            ☃x.w = 0.2F;
         } else {
            float ☃xx = 0.3F;
            ☃x.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * ☃xx;
            ☃x.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * ☃xx;
            ☃x.w = -ns.a(this.z / 180.0F * (float) Math.PI) * ☃xx + 0.1F;
            float ☃xxx = this.V.nextFloat() * (float) Math.PI * 2.0F;
            ☃xx = 0.02F * this.V.nextFloat();
            ☃x.v = ☃x.v + Math.cos(☃xxx) * ☃xx;
            ☃x.w = ☃x.w + (this.V.nextFloat() - this.V.nextFloat()) * 0.1F;
            ☃x.x = ☃x.x + Math.sin(☃xxx) * ☃xx;
         }

         this.a(☃x);
         if (☃) {
            this.b(na.v);
         }

         return ☃x;
      }
   }

   protected void a(uz var1) {
      this.o.d(☃);
   }

   public float a(afh var1) {
      float ☃ = this.bi.a(☃);
      if (☃ > 1.0F) {
         int ☃x = ack.c(this);
         zx ☃xx = this.bi.h();
         if (☃x > 0 && ☃xx != null) {
            ☃ += ☃x * ☃x + 1;
         }
      }

      if (this.a(pe.e)) {
         ☃ *= 1.0F + (this.b(pe.e).c() + 1) * 0.2F;
      }

      if (this.a(pe.f)) {
         float ☃x = 1.0F;
         switch (this.b(pe.f).c()) {
            case 0:
               ☃x = 0.3F;
               break;
            case 1:
               ☃x = 0.09F;
               break;
            case 2:
               ☃x = 0.0027F;
               break;
            case 3:
            default:
               ☃x = 8.1E-4F;
         }

         ☃ *= ☃x;
      }

      if (this.a(arm.h) && !ack.j(this)) {
         ☃ /= 5.0F;
      }

      if (!this.C) {
         ☃ /= 5.0F;
      }

      return ☃;
   }

   public boolean b(afh var1) {
      return this.bi.b(☃);
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.aq = a(this.bH);
      du ☃ = ☃.c("Inventory", 10);
      this.bi.b(☃);
      this.bi.c = ☃.f("SelectedItemSlot");
      this.bw = ☃.n("Sleeping");
      this.b = ☃.e("SleepTimer");
      this.bD = ☃.h("XpP");
      this.bB = ☃.f("XpLevel");
      this.bC = ☃.f("XpTotal");
      this.f = ☃.f("XpSeed");
      if (this.f == 0) {
         this.f = this.V.nextInt();
      }

      this.r(☃.f("Score"));
      if (this.bw) {
         this.bx = new cj(this);
         this.a(true, true, false);
      }

      if (☃.b("SpawnX", 99) && ☃.b("SpawnY", 99) && ☃.b("SpawnZ", 99)) {
         this.c = new cj(☃.f("SpawnX"), ☃.f("SpawnY"), ☃.f("SpawnZ"));
         this.d = ☃.n("SpawnForced");
      }

      this.bl.a(☃);
      this.bA.b(☃);
      if (☃.b("EnderItems", 9)) {
         du ☃x = ☃.c("EnderItems", 10);
         this.a.a(☃x);
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("Inventory", this.bi.a(new du()));
      ☃.a("SelectedItemSlot", this.bi.c);
      ☃.a("Sleeping", this.bw);
      ☃.a("SleepTimer", (short)this.b);
      ☃.a("XpP", this.bD);
      ☃.a("XpLevel", this.bB);
      ☃.a("XpTotal", this.bC);
      ☃.a("XpSeed", this.f);
      ☃.a("Score", this.bX());
      if (this.c != null) {
         ☃.a("SpawnX", this.c.n());
         ☃.a("SpawnY", this.c.o());
         ☃.a("SpawnZ", this.c.p());
         ☃.a("SpawnForced", this.d);
      }

      this.bl.b(☃);
      this.bA.a(☃);
      ☃.a("EnderItems", this.a.h());
      zx ☃ = this.bi.h();
      if (☃ != null && ☃.b() != null) {
         ☃.a("SelectedItem", ☃.b(new dn()));
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else if (this.bA.a && !☃.g()) {
         return false;
      } else {
         this.aQ = 0;
         if (this.bn() <= 0.0F) {
            return false;
         } else {
            if (this.bJ() && !this.o.D) {
               this.a(true, true, false);
            }

            if (☃.r()) {
               if (this.o.aa() == oj.a) {
                  ☃ = 0.0F;
               }

               if (this.o.aa() == oj.b) {
                  ☃ = ☃ / 2.0F + 1.0F;
               }

               if (this.o.aa() == oj.d) {
                  ☃ = ☃ * 3.0F / 2.0F;
               }
            }

            if (☃ == 0.0F) {
               return false;
            } else {
               pk ☃ = ☃.j();
               if (☃ instanceof wq && ((wq)☃).c != null) {
                  ☃ = ((wq)☃).c;
               }

               return super.a(☃, ☃);
            }
         }
      }
   }

   public boolean a(wn var1) {
      auq ☃ = this.bO();
      auq ☃x = ☃.bO();
      if (☃ == null) {
         return true;
      } else {
         return !☃.a(☃x) ? true : ☃.g();
      }
   }

   @Override
   protected void j(float var1) {
      this.bi.a(☃);
   }

   @Override
   public int br() {
      return this.bi.m();
   }

   public float bY() {
      int ☃ = 0;

      for (zx ☃x : this.bi.b) {
         if (☃x != null) {
            ☃++;
         }
      }

      return (float)☃ / this.bi.b.length;
   }

   @Override
   protected void d(ow var1, float var2) {
      if (!this.b(☃)) {
         if (!☃.e() && this.bW() && ☃ > 0.0F) {
            ☃ = (1.0F + ☃) * 0.5F;
         }

         ☃ = this.b(☃, ☃);
         ☃ = this.c(☃, ☃);
         float var7 = Math.max(☃ - this.bN(), 0.0F);
         this.m(this.bN() - (☃ - var7));
         if (var7 != 0.0F) {
            this.a(☃.f());
            float ☃ = this.bn();
            this.i(this.bn() - var7);
            this.bs().a(☃, ☃, var7);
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
         if (☃ instanceof og) {
            this.a((og)☃);
         }

         return false;
      } else {
         zx ☃ = this.bZ();
         zx ☃x = ☃ != null ? ☃.k() : null;
         if (!☃.e(this)) {
            if (☃ != null && ☃ instanceof pr) {
               if (this.bA.d) {
                  ☃ = ☃x;
               }

               if (☃.a(this, (pr)☃)) {
                  if (☃.b <= 0 && !this.bA.d) {
                     this.ca();
                  }

                  return true;
               }
            }

            return false;
         } else {
            if (☃ != null && ☃ == this.bZ()) {
               if (☃.b <= 0 && !this.bA.d) {
                  this.ca();
               } else if (☃.b < ☃x.b && this.bA.d) {
                  ☃.b = ☃x.b;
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
      if (☃.aD()) {
         if (!☃.l(this)) {
            float ☃ = (float)this.a(vy.e).e();
            int ☃x = 0;
            float ☃xx = 0.0F;
            if (☃ instanceof pr) {
               ☃xx = ack.a(this.bA(), ((pr)☃).bz());
            } else {
               ☃xx = ack.a(this.bA(), pw.a);
            }

            ☃x += ack.a((pr)this);
            if (this.aw()) {
               ☃x++;
            }

            if (☃ > 0.0F || ☃xx > 0.0F) {
               boolean ☃xxx = this.O > 0.0F && !this.C && !this.k_() && !this.V() && !this.a(pe.q) && this.m == null && ☃ instanceof pr;
               if (☃xxx && ☃ > 0.0F) {
                  ☃ *= 1.5F;
               }

               ☃ += ☃xx;
               boolean ☃xxxx = false;
               int ☃xxxxx = ack.b((pr)this);
               if (☃ instanceof pr && ☃xxxxx > 0 && !☃.at()) {
                  ☃xxxx = true;
                  ☃.e(1);
               }

               double ☃xxxxxx = ☃.v;
               double ☃xxxxxxx = ☃.w;
               double ☃xxxxxxxx = ☃.x;
               boolean ☃xxxxxxxxx = ☃.a(ow.a(this), ☃);
               if (☃xxxxxxxxx) {
                  if (☃x > 0) {
                     ☃.g(-ns.a(this.y * (float) Math.PI / 180.0F) * ☃x * 0.5F, 0.1, ns.b(this.y * (float) Math.PI / 180.0F) * ☃x * 0.5F);
                     this.v *= 0.6;
                     this.x *= 0.6;
                     this.d(false);
                  }

                  if (☃ instanceof lf && ☃.G) {
                     ((lf)☃).a.a(new hm(☃));
                     ☃.G = false;
                     ☃.v = ☃xxxxxx;
                     ☃.w = ☃xxxxxxx;
                     ☃.x = ☃xxxxxxxx;
                  }

                  if (☃xxx) {
                     this.b(☃);
                  }

                  if (☃xx > 0.0F) {
                     this.c(☃);
                  }

                  if (☃ >= 18.0F) {
                     this.b(mr.F);
                  }

                  this.p(☃);
                  if (☃ instanceof pr) {
                     ack.a((pr)☃, this);
                  }

                  ack.b(this, ☃);
                  zx ☃xxxxxxxxxx = this.bZ();
                  pk ☃xxxxxxxxxxx = ☃;
                  if (☃ instanceof ue) {
                     ud ☃xxxxxxxxxxxx = ((ue)☃).a;
                     if (☃xxxxxxxxxxxx instanceof pr) {
                        ☃xxxxxxxxxxx = (pr)☃xxxxxxxxxxxx;
                     }
                  }

                  if (☃xxxxxxxxxx != null && ☃xxxxxxxxxxx instanceof pr) {
                     ☃xxxxxxxxxx.a((pr)☃xxxxxxxxxxx, this);
                     if (☃xxxxxxxxxx.b <= 0) {
                        this.ca();
                     }
                  }

                  if (☃ instanceof pr) {
                     this.a(na.w, Math.round(☃ * 10.0F));
                     if (☃xxxxx > 0) {
                        ☃.e(☃xxxxx * 4);
                     }
                  }

                  this.a(0.3F);
               } else if (☃xxxx) {
                  ☃.N();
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

         if (Math.abs(this.s - ☃.n()) > 3.0 || Math.abs(this.t - ☃.o()) > 2.0 || Math.abs(this.u - ☃.p()) > 3.0) {
            return wn.a.d;
         }

         double ☃ = 8.0;
         double ☃x = 5.0;
         List<vv> ☃xx = this.o.a(vv.class, new aug(☃.n() - ☃, ☃.o() - ☃x, ☃.p() - ☃, ☃.n() + ☃, ☃.o() + ☃x, ☃.p() + ☃));
         if (!☃xx.isEmpty()) {
            return wn.a.f;
         }
      }

      if (this.au()) {
         this.a(null);
      }

      this.a(0.2F, 0.2F);
      if (this.o.e(☃)) {
         cq ☃ = this.o.p(☃).b(age.O);
         float ☃x = 0.5F;
         float ☃xx = 0.5F;
         switch (☃) {
            case d:
               ☃xx = 0.9F;
               break;
            case c:
               ☃xx = 0.1F;
               break;
            case e:
               ☃x = 0.1F;
               break;
            case f:
               ☃x = 0.9F;
         }

         this.a(☃);
         this.b(☃.n() + ☃x, ☃.o() + 0.6875F, ☃.p() + ☃xx);
      } else {
         this.b(☃.n() + 0.5F, ☃.o() + 0.6875F, ☃.p() + 0.5F);
      }

      this.bw = true;
      this.b = 0;
      this.bx = ☃;
      this.v = this.x = this.w = 0.0;
      if (!this.o.D) {
         this.o.d();
      }

      return wn.a.a;
   }

   private void a(cq var1) {
      this.by = 0.0F;
      this.bz = 0.0F;
      switch (☃) {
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
      alz ☃ = this.o.p(this.bx);
      if (this.bx != null && ☃.c() == afi.C) {
         this.o.a(this.bx, ☃.a(afg.b, false), 4);
         cj ☃x = afg.a(this.o, this.bx, 0);
         if (☃x == null) {
            ☃x = this.bx.a();
         }

         this.b(☃x.n() + 0.5F, ☃x.o() + 0.1F, ☃x.p() + 0.5F);
      }

      this.bw = false;
      if (!this.o.D && ☃) {
         this.o.d();
      }

      this.b = ☃ ? 0 : 100;
      if (☃) {
         this.a(this.bx, false);
      }
   }

   private boolean p() {
      return this.o.p(this.bx).c() == afi.C;
   }

   public static cj a(adm var0, cj var1, boolean var2) {
      afh ☃ = ☃.p(☃).c();
      if (☃ != afi.C) {
         if (!☃) {
            return null;
         } else {
            boolean ☃x = ☃.g();
            boolean ☃xx = ☃.p(☃.a()).c().g();
            return ☃x && ☃xx ? ☃ : null;
         }
      } else {
         return afg.a(☃, ☃, 0);
      }
   }

   public float ce() {
      if (this.bx != null) {
         cq ☃ = this.o.p(this.bx).b(age.O);
         switch (☃) {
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
      if (☃ != null) {
         this.c = ☃;
         this.d = ☃;
      } else {
         this.c = null;
         this.d = false;
      }
   }

   public void b(mw var1) {
      this.a(☃, 1);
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
      double ☃ = this.s;
      double ☃x = this.t;
      double ☃xx = this.u;
      if (this.bA.b && this.m == null) {
         double ☃xxx = this.w;
         float ☃xxxx = this.aM;
         this.aM = this.bA.a() * (this.aw() ? 2 : 1);
         super.g(☃, ☃);
         this.w = ☃xxx * 0.6;
         this.aM = ☃xxxx;
      } else {
         super.g(☃, ☃);
      }

      this.k(this.s - ☃, this.t - ☃x, this.u - ☃xx);
   }

   @Override
   public float bI() {
      return (float)this.a(vy.d).e();
   }

   public void k(double var1, double var3, double var5) {
      if (this.m == null) {
         if (this.a(arm.h)) {
            int ☃ = Math.round(ns.a(☃ * ☃ + ☃ * ☃ + ☃ * ☃) * 100.0F);
            if (☃ > 0) {
               this.a(na.p, ☃);
               this.a(0.015F * ☃ * 0.01F);
            }
         } else if (this.V()) {
            int ☃ = Math.round(ns.a(☃ * ☃ + ☃ * ☃) * 100.0F);
            if (☃ > 0) {
               this.a(na.l, ☃);
               this.a(0.015F * ☃ * 0.01F);
            }
         } else if (this.k_()) {
            if (☃ > 0.0) {
               this.a(na.n, (int)Math.round(☃ * 100.0));
            }
         } else if (this.C) {
            int ☃ = Math.round(ns.a(☃ * ☃ + ☃ * ☃) * 100.0F);
            if (☃ > 0) {
               this.a(na.i, ☃);
               if (this.aw()) {
                  this.a(na.k, ☃);
                  this.a(0.099999994F * ☃ * 0.01F);
               } else {
                  if (this.av()) {
                     this.a(na.j, ☃);
                  }

                  this.a(0.01F * ☃ * 0.01F);
               }
            }
         } else {
            int ☃ = Math.round(ns.a(☃ * ☃ + ☃ * ☃) * 100.0F);
            if (☃ > 25) {
               this.a(na.o, ☃);
            }
         }
      }
   }

   private void l(double var1, double var3, double var5) {
      if (this.m != null) {
         int ☃ = Math.round(ns.a(☃ * ☃ + ☃ * ☃ + ☃ * ☃) * 100.0F);
         if (☃ > 0) {
            if (this.m instanceof va) {
               this.a(na.q, ☃);
               if (this.e == null) {
                  this.e = new cj(this);
               } else if (this.e.c(ns.c(this.s), ns.c(this.t), ns.c(this.u)) >= 1000000.0) {
                  this.b(mr.q);
               }
            } else if (this.m instanceof ux) {
               this.a(na.r, ☃);
            } else if (this.m instanceof tt) {
               this.a(na.s, ☃);
            } else if (this.m instanceof tp) {
               this.a(na.t, ☃);
            }
         }
      }
   }

   @Override
   public void e(float var1, float var2) {
      if (!this.bA.c) {
         if (☃ >= 2.0F) {
            this.a(na.m, (int)Math.round(☃ * 100.0));
         }

         super.e(☃, ☃);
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
      return ☃ > 4 ? "game.player.hurt.fall.big" : "game.player.hurt.fall.small";
   }

   @Override
   public void a(pr var1) {
      if (☃ instanceof vq) {
         this.b(mr.s);
      }

      pm.a ☃ = pm.a.get(pm.a(☃));
      if (☃ != null) {
         this.b(☃.d);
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
      return this.bi.e(☃);
   }

   public void u(int var1) {
      this.s(☃);
      int ☃ = Integer.MAX_VALUE - this.bC;
      if (☃ > ☃) {
         ☃ = ☃;
      }

      this.bD = this.bD + (float)☃ / this.ck();

      for (this.bC += ☃; this.bD >= 1.0F; this.bD = this.bD / this.ck()) {
         this.bD = (this.bD - 1.0F) * this.ck();
         this.a(1);
      }
   }

   public int cj() {
      return this.f;
   }

   public void b(int var1) {
      this.bB -= ☃;
      if (this.bB < 0) {
         this.bB = 0;
         this.bD = 0.0F;
         this.bC = 0;
      }

      this.f = this.V.nextInt();
   }

   public void a(int var1) {
      this.bB += ☃;
      if (this.bB < 0) {
         this.bB = 0;
         this.bD = 0.0F;
         this.bC = 0;
      }

      if (☃ > 0 && this.bB % 5 == 0 && this.i < this.W - 100.0F) {
         float ☃ = this.bB > 30 ? 1.0F : this.bB / 30.0F;
         this.o.a((pk)this, "random.levelup", ☃ * 0.75F, 1.0F);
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
            this.bl.a(☃);
         }
      }
   }

   public xg cl() {
      return this.bl;
   }

   public boolean j(boolean var1) {
      return (☃ || this.bl.c()) && !this.bA.a;
   }

   public boolean cm() {
      return this.bn() > 0.0F && this.bn() < this.bu();
   }

   public void a(zx var1, int var2) {
      if (☃ != this.g) {
         this.g = ☃;
         this.h = ☃;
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
      } else if (☃ == null) {
         return false;
      } else {
         cj ☃ = ☃.a(☃.d());
         afh ☃x = this.o.p(☃).c();
         return ☃.d(☃x) || ☃.x();
      }
   }

   @Override
   protected int b(wn var1) {
      if (this.o.Q().b("keepInventory")) {
         return 0;
      } else {
         int ☃ = this.bB * 7;
         return ☃ > 100 ? 100 : ☃;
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
      if (☃) {
         this.bi.b(☃.bi);
         this.i(☃.bn());
         this.bl = ☃.bl;
         this.bB = ☃.bB;
         this.bC = ☃.bC;
         this.bD = ☃.bD;
         this.r(☃.bX());
         this.an = ☃.an;
         this.ao = ☃.ao;
         this.ap = ☃.ap;
      } else if (this.o.Q().b("keepInventory")) {
         this.bi.b(☃.bi);
         this.bB = ☃.bB;
         this.bC = ☃.bC;
         this.bD = ☃.bD;
         this.r(☃.bX());
      }

      this.f = ☃.f;
      this.a = ☃.a;
      this.H().b(10, ☃.H().a(10));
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
      return ☃ == 0 ? this.bi.h() : this.bi.b[☃ - 1];
   }

   @Override
   public zx bA() {
      return this.bi.h();
   }

   @Override
   public void c(int var1, zx var2) {
      this.bi.b[☃] = ☃;
   }

   @Override
   public boolean f(wn var1) {
      if (!this.ax()) {
         return false;
      } else if (☃.v()) {
         return false;
      } else {
         auq ☃ = this.bO();
         return ☃ == null || ☃ == null || ☃.bO() != ☃ || !☃.h();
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
      eu ☃ = new fa(aul.a(this.bO(), this.e_()));
      ☃.b().a(new et(et.a.e, "/msg " + this.e_() + " "));
      ☃.b().a(this.aQ());
      ☃.b().a(this.e_());
      return ☃;
   }

   @Override
   public float aS() {
      float ☃ = 1.62F;
      if (this.bJ()) {
         ☃ = 0.2F;
      }

      if (this.av()) {
         ☃ -= 0.08F;
      }

      return ☃;
   }

   @Override
   public void m(float var1) {
      if (☃ < 0.0F) {
         ☃ = 0.0F;
      }

      this.H().b(17, ☃);
   }

   @Override
   public float bN() {
      return this.H().d(17);
   }

   public static UUID a(GameProfile var0) {
      UUID ☃ = ☃.getId();
      if (☃ == null) {
         ☃ = b(☃.getName());
      }

      return ☃;
   }

   public static UUID b(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + ☃).getBytes(Charsets.UTF_8));
   }

   public boolean a(on var1) {
      if (☃.a()) {
         return true;
      } else {
         zx ☃ = this.bZ();
         return ☃ != null && ☃.s() ? ☃.q().equals(☃.b()) : false;
      }
   }

   public boolean a(wo var1) {
      return (this.H().a(10) & ☃.a()) == ☃.a();
   }

   @Override
   public boolean u_() {
      return MinecraftServer.N().d[0].Q().b("sendCommandFeedback");
   }

   @Override
   public boolean d(int var1, zx var2) {
      if (☃ >= 0 && ☃ < this.bi.a.length) {
         this.bi.a(☃, ☃);
         return true;
      } else {
         int ☃ = ☃ - 100;
         if (☃ >= 0 && ☃ < this.bi.b.length) {
            int ☃x = ☃ + 1;
            if (☃ != null && ☃.b() != null) {
               if (☃.b() instanceof yj) {
                  if (ps.c(☃) != ☃x) {
                     return false;
                  }
               } else if (☃x != 4 || ☃.b() != zy.bX && !(☃.b() instanceof yo)) {
                  return false;
               }
            }

            this.bi.a(☃ + this.bi.a.length, ☃);
            return true;
         } else {
            int ☃x = ☃ - 200;
            if (☃x >= 0 && ☃x < this.a.o_()) {
               this.a.a(☃x, ☃);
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
      this.bI = ☃;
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
         this.e = ☃;
         this.f = ☃;
      }

      public int a() {
         return this.e;
      }

      public static wn.b a(int var0) {
         return d[☃ % d.length];
      }

      public String b() {
         return this.f;
      }

      static {
         for (wn.b ☃ : values()) {
            d[☃.e] = ☃;
         }
      }
   }
}
