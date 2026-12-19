import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

public abstract class pr extends pk {
   private static final UUID a = UUID.fromString("662A6B8D-DA3E-4C1C-8813-96EA6097278D");
   private static final qd b = new qd(a, "Sprinting speed boost", 0.3F, 2).a(false);
   private qf c;
   private final ov f = new ov(this);
   private final Map<Integer, pf> g = Maps.newHashMap();
   private final zx[] h = new zx[5];
   public boolean ar;
   public int as;
   public int at;
   public int au;
   public int av;
   public float aw;
   public int ax;
   public float ay;
   public float az;
   public float aA;
   public float aB;
   public float aC;
   public int aD = 20;
   public float aE;
   public float aF;
   public float aG;
   public float aH;
   public float aI;
   public float aJ;
   public float aK;
   public float aL;
   public float aM = 0.02F;
   protected wn aN;
   protected int aO;
   protected boolean aP;
   protected int aQ;
   protected float aR;
   protected float aS;
   protected float aT;
   protected float aU;
   protected float aV;
   protected int aW;
   protected float aX;
   protected boolean aY;
   public float aZ;
   public float ba;
   protected float bb;
   protected int bc;
   protected double bd;
   protected double be;
   protected double bf;
   protected double bg;
   protected double bh;
   private boolean i = true;
   private pr bi;
   private int bj;
   private pr bk;
   private int bl;
   private float bm;
   private int bn;
   private float bo;

   @Override
   public void G() {
      this.a(ow.j, Float.MAX_VALUE);
   }

   public pr(adm var1) {
      super(☃);
      this.aX();
      this.i(this.bu());
      this.k = true;
      this.aH = (float)((Math.random() + 1.0) * 0.01F);
      this.b(this.s, this.t, this.u);
      this.aG = (float)Math.random() * 12398.0F;
      this.y = (float)(Math.random() * (float) Math.PI * 2.0);
      this.aK = this.y;
      this.S = 0.6F;
   }

   @Override
   protected void h() {
      this.ac.a(7, Integer.valueOf(0));
      this.ac.a(8, Byte.valueOf((byte)0));
      this.ac.a(9, Byte.valueOf((byte)0));
      this.ac.a(6, 1.0F);
   }

   protected void aX() {
      this.by().b(vy.a);
      this.by().b(vy.c);
      this.by().b(vy.d);
   }

   @Override
   protected void a(double var1, boolean var3, afh var4, cj var5) {
      if (!this.V()) {
         this.W();
      }

      if (!this.o.D && this.O > 3.0F && ☃) {
         alz ☃ = this.o.p(☃);
         afh ☃x = ☃.c();
         float ☃xx = ns.f(this.O - 3.0F);
         if (☃x.t() != arm.a) {
            double ☃xxx = Math.min(0.2F + ☃xx / 15.0F, 10.0F);
            if (☃xxx > 2.5) {
               ☃xxx = 2.5;
            }

            int ☃xxxx = (int)(150.0 * ☃xxx);
            ((le)this.o).a(cy.M, this.s, this.t, this.u, ☃xxxx, 0.0, 0.0, 0.0, 0.15F, afh.f(☃));
         }
      }

      super.a(☃, ☃, ☃, ☃);
   }

   public boolean aY() {
      return false;
   }

   @Override
   public void K() {
      this.ay = this.az;
      super.K();
      this.o.B.a("livingEntityBaseTick");
      boolean ☃ = this instanceof wn;
      if (this.ai()) {
         if (this.aj()) {
            this.a(ow.e, 1.0F);
         } else if (☃ && !this.o.af().a(this.aR())) {
            double ☃x = this.o.af().a(this) + this.o.af().m();
            if (☃x < 0.0) {
               this.a(ow.e, (float)Math.max(1, ns.c(-☃x * this.o.af().n())));
            }
         }
      }

      if (this.T() || this.o.D) {
         this.N();
      }

      boolean ☃x = ☃ && ((wn)this).bA.a;
      if (this.ai()) {
         if (this.a(arm.h)) {
            if (!this.aY() && !this.k(pe.o.H) && !☃x) {
               this.h(this.j(this.az()));
               if (this.az() == -20) {
                  this.h(0);

                  for (int ☃xx = 0; ☃xx < 8; ☃xx++) {
                     float ☃xxx = this.V.nextFloat() - this.V.nextFloat();
                     float ☃xxxx = this.V.nextFloat() - this.V.nextFloat();
                     float ☃xxxxx = this.V.nextFloat() - this.V.nextFloat();
                     this.o.a(cy.e, this.s + ☃xxx, this.t + ☃xxxx, this.u + ☃xxxxx, this.v, this.w, this.x);
                  }

                  this.a(ow.f, 2.0F);
               }
            }

            if (!this.o.D && this.au() && this.m instanceof pr) {
               this.a(null);
            }
         } else {
            this.h(300);
         }
      }

      if (this.ai() && this.U()) {
         this.N();
      }

      this.aE = this.aF;
      if (this.au > 0) {
         this.au--;
      }

      if (this.Z > 0 && !(this instanceof lf)) {
         this.Z--;
      }

      if (this.bn() <= 0.0F) {
         this.aZ();
      }

      if (this.aO > 0) {
         this.aO--;
      } else {
         this.aN = null;
      }

      if (this.bk != null && !this.bk.ai()) {
         this.bk = null;
      }

      if (this.bi != null) {
         if (!this.bi.ai()) {
            this.b(null);
         } else if (this.W - this.bj > 100) {
            this.b(null);
         }
      }

      this.bi();
      this.aU = this.aT;
      this.aJ = this.aI;
      this.aL = this.aK;
      this.A = this.y;
      this.B = this.z;
      this.o.B.b();
   }

   public boolean j_() {
      return false;
   }

   protected void aZ() {
      this.ax++;
      if (this.ax == 20) {
         if (!this.o.D && (this.aO > 0 || this.bb()) && this.ba() && this.o.Q().b("doMobLoot")) {
            int ☃ = this.b(this.aN);

            while (☃ > 0) {
               int ☃x = pp.a(☃);
               ☃ -= ☃x;
               this.o.d(new pp(this.o, this.s, this.t, this.u, ☃x));
            }
         }

         this.J();

         for (int ☃ = 0; ☃ < 20; ☃++) {
            double ☃x = this.V.nextGaussian() * 0.02;
            double ☃xx = this.V.nextGaussian() * 0.02;
            double ☃xxx = this.V.nextGaussian() * 0.02;
            this.o
               .a(
                  cy.a,
                  this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
                  this.t + this.V.nextFloat() * this.K,
                  this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
                  ☃x,
                  ☃xx,
                  ☃xxx
               );
         }
      }
   }

   protected boolean ba() {
      return !this.j_();
   }

   protected int j(int var1) {
      int ☃ = ack.a((pk)this);
      return ☃ > 0 && this.V.nextInt(☃ + 1) > 0 ? ☃ : ☃ - 1;
   }

   protected int b(wn var1) {
      return 0;
   }

   protected boolean bb() {
      return false;
   }

   public Random bc() {
      return this.V;
   }

   public pr bd() {
      return this.bi;
   }

   public int be() {
      return this.bj;
   }

   public void b(pr var1) {
      this.bi = ☃;
      this.bj = this.W;
   }

   public pr bf() {
      return this.bk;
   }

   public int bg() {
      return this.bl;
   }

   public void p(pk var1) {
      if (☃ instanceof pr) {
         this.bk = (pr)☃;
      } else {
         this.bk = null;
      }

      this.bl = this.W;
   }

   public int bh() {
      return this.aQ;
   }

   @Override
   public void b(dn var1) {
      ☃.a("HealF", this.bn());
      ☃.a("Health", (short)Math.ceil(this.bn()));
      ☃.a("HurtTime", (short)this.au);
      ☃.a("HurtByTimestamp", this.bj);
      ☃.a("DeathTime", (short)this.ax);
      ☃.a("AbsorptionAmount", this.bN());

      for (zx ☃ : this.as()) {
         if (☃ != null) {
            this.c.a(☃.B());
         }
      }

      ☃.a("Attributes", vy.a(this.by()));

      for (zx ☃x : this.as()) {
         if (☃x != null) {
            this.c.b(☃x.B());
         }
      }

      if (!this.g.isEmpty()) {
         du ☃xx = new du();

         for (pf ☃xxx : this.g.values()) {
            ☃xx.a(☃xxx.a(new dn()));
         }

         ☃.a("ActiveEffects", ☃xx);
      }
   }

   @Override
   public void a(dn var1) {
      this.m(☃.h("AbsorptionAmount"));
      if (☃.b("Attributes", 9) && this.o != null && !this.o.D) {
         vy.a(this.by(), ☃.c("Attributes", 10));
      }

      if (☃.b("ActiveEffects", 9)) {
         du ☃ = ☃.c("ActiveEffects", 10);

         for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
            dn ☃xx = ☃.b(☃x);
            pf ☃xxx = pf.b(☃xx);
            if (☃xxx != null) {
               this.g.put(☃xxx.a(), ☃xxx);
            }
         }
      }

      if (☃.b("HealF", 99)) {
         this.i(☃.h("HealF"));
      } else {
         eb ☃ = ☃.a("Health");
         if (☃ == null) {
            this.i(this.bu());
         } else if (☃.a() == 5) {
            this.i(((dr)☃).h());
         } else if (☃.a() == 2) {
            this.i(((dz)☃).e());
         }
      }

      this.au = ☃.e("HurtTime");
      this.ax = ☃.e("DeathTime");
      this.bj = ☃.f("HurtByTimestamp");
   }

   protected void bi() {
      Iterator<Integer> ☃ = this.g.keySet().iterator();

      while (☃.hasNext()) {
         Integer ☃x = ☃.next();
         pf ☃xx = this.g.get(☃x);
         if (!☃xx.a(this)) {
            if (!this.o.D) {
               ☃.remove();
               this.b(☃xx);
            }
         } else if (☃xx.b() % 600 == 0) {
            this.a(☃xx, false);
         }
      }

      if (this.i) {
         if (!this.o.D) {
            this.B();
         }

         this.i = false;
      }

      int ☃x = this.ac.c(7);
      boolean ☃xx = this.ac.a(8) > 0;
      if (☃x > 0) {
         boolean ☃xxx = false;
         if (!this.ax()) {
            ☃xxx = this.V.nextBoolean();
         } else {
            ☃xxx = this.V.nextInt(15) == 0;
         }

         if (☃xx) {
            ☃xxx &= this.V.nextInt(5) == 0;
         }

         if (☃xxx && ☃x > 0) {
            double ☃xxxx = (☃x >> 16 & 0xFF) / 255.0;
            double ☃xxxxx = (☃x >> 8 & 0xFF) / 255.0;
            double ☃xxxxxx = (☃x >> 0 & 0xFF) / 255.0;
            this.o
               .a(
                  ☃xx ? cy.q : cy.p,
                  this.s + (this.V.nextDouble() - 0.5) * this.J,
                  this.t + this.V.nextDouble() * this.K,
                  this.u + (this.V.nextDouble() - 0.5) * this.J,
                  ☃xxxx,
                  ☃xxxxx,
                  ☃xxxxxx
               );
         }
      }
   }

   protected void B() {
      if (this.g.isEmpty()) {
         this.bj();
         this.e(false);
      } else {
         int ☃ = abe.a(this.g.values());
         this.ac.b(8, Byte.valueOf((byte)(abe.b(this.g.values()) ? 1 : 0)));
         this.ac.b(7, ☃);
         this.e(this.k(pe.p.H));
      }
   }

   protected void bj() {
      this.ac.b(8, (byte)0);
      this.ac.b(7, 0);
   }

   public void bk() {
      Iterator<Integer> ☃ = this.g.keySet().iterator();

      while (☃.hasNext()) {
         Integer ☃x = ☃.next();
         pf ☃xx = this.g.get(☃x);
         if (!this.o.D) {
            ☃.remove();
            this.b(☃xx);
         }
      }
   }

   public Collection<pf> bl() {
      return this.g.values();
   }

   public boolean k(int var1) {
      return this.g.containsKey(☃);
   }

   public boolean a(pe var1) {
      return this.g.containsKey(☃.H);
   }

   public pf b(pe var1) {
      return this.g.get(☃.H);
   }

   public void c(pf var1) {
      if (this.d(☃)) {
         if (this.g.containsKey(☃.a())) {
            this.g.get(☃.a()).a(☃);
            this.a(this.g.get(☃.a()), true);
         } else {
            this.g.put(☃.a(), ☃);
            this.a(☃);
         }
      }
   }

   public boolean d(pf var1) {
      if (this.bz() == pw.b) {
         int ☃ = ☃.a();
         if (☃ == pe.l.H || ☃ == pe.u.H) {
            return false;
         }
      }

      return true;
   }

   public boolean bm() {
      return this.bz() == pw.b;
   }

   public void l(int var1) {
      this.g.remove(☃);
   }

   public void m(int var1) {
      pf ☃ = this.g.remove(☃);
      if (☃ != null) {
         this.b(☃);
      }
   }

   protected void a(pf var1) {
      this.i = true;
      if (!this.o.D) {
         pe.a[☃.a()].b(this, this.by(), ☃.c());
      }
   }

   protected void a(pf var1, boolean var2) {
      this.i = true;
      if (☃ && !this.o.D) {
         pe.a[☃.a()].a(this, this.by(), ☃.c());
         pe.a[☃.a()].b(this, this.by(), ☃.c());
      }
   }

   protected void b(pf var1) {
      this.i = true;
      if (!this.o.D) {
         pe.a[☃.a()].a(this, this.by(), ☃.c());
      }
   }

   public void h(float var1) {
      float ☃ = this.bn();
      if (☃ > 0.0F) {
         this.i(☃ + ☃);
      }
   }

   public final float bn() {
      return this.ac.d(6);
   }

   public void i(float var1) {
      this.ac.b(6, ns.a(☃, 0.0F, this.bu()));
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else if (this.o.D) {
         return false;
      } else {
         this.aQ = 0;
         if (this.bn() <= 0.0F) {
            return false;
         } else if (☃.o() && this.a(pe.n)) {
            return false;
         } else {
            if ((☃ == ow.n || ☃ == ow.o) && this.p(4) != null) {
               this.p(4).a((int)(☃ * 4.0F + this.V.nextFloat() * ☃ * 2.0F), this);
               ☃ *= 0.75F;
            }

            this.aB = 1.5F;
            boolean ☃ = true;
            if (this.Z > this.aD / 2.0F) {
               if (☃ <= this.aX) {
                  return false;
               }

               this.d(☃, ☃ - this.aX);
               this.aX = ☃;
               ☃ = false;
            } else {
               this.aX = ☃;
               this.Z = this.aD;
               this.d(☃, ☃);
               this.au = this.av = 10;
            }

            this.aw = 0.0F;
            pk ☃x = ☃.j();
            if (☃x != null) {
               if (☃x instanceof pr) {
                  this.b((pr)☃x);
               }

               if (☃x instanceof wn) {
                  this.aO = 100;
                  this.aN = (wn)☃x;
               } else if (☃x instanceof ua) {
                  ua ☃xx = (ua)☃x;
                  if (☃xx.cl()) {
                     this.aO = 100;
                     this.aN = null;
                  }
               }
            }

            if (☃) {
               this.o.a(this, (byte)2);
               if (☃ != ow.f) {
                  this.ac();
               }

               if (☃x != null) {
                  double ☃xx = ☃x.s - this.s;

                  double ☃xxx;
                  for (☃xxx = ☃x.u - this.u; ☃xx * ☃xx + ☃xxx * ☃xxx < 1.0E-4; ☃xxx = (Math.random() - Math.random()) * 0.01) {
                     ☃xx = (Math.random() - Math.random()) * 0.01;
                  }

                  this.aw = (float)(ns.b(☃xxx, ☃xx) * 180.0 / (float) Math.PI - this.y);
                  this.a(☃x, ☃, ☃xx, ☃xxx);
               } else {
                  this.aw = (int)(Math.random() * 2.0) * 180;
               }
            }

            if (this.bn() <= 0.0F) {
               String ☃xx = this.bp();
               if (☃ && ☃xx != null) {
                  this.a(☃xx, this.bB(), this.bC());
               }

               this.a(☃);
            } else {
               String ☃xx = this.bo();
               if (☃ && ☃xx != null) {
                  this.a(☃xx, this.bB(), this.bC());
               }
            }

            return true;
         }
      }
   }

   public void b(zx var1) {
      this.a("random.break", 0.8F, 0.8F + this.o.s.nextFloat() * 0.4F);

      for (int ☃ = 0; ☃ < 5; ☃++) {
         aui ☃x = new aui((this.V.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
         ☃x = ☃x.a(-this.z * (float) Math.PI / 180.0F);
         ☃x = ☃x.b(-this.y * (float) Math.PI / 180.0F);
         double ☃xx = -this.V.nextFloat() * 0.6 - 0.3;
         aui ☃xxx = new aui((this.V.nextFloat() - 0.5) * 0.3, ☃xx, 0.6);
         ☃xxx = ☃xxx.a(-this.z * (float) Math.PI / 180.0F);
         ☃xxx = ☃xxx.b(-this.y * (float) Math.PI / 180.0F);
         ☃xxx = ☃xxx.b(this.s, this.t + this.aS(), this.u);
         this.o.a(cy.K, ☃xxx.a, ☃xxx.b, ☃xxx.c, ☃x.a, ☃x.b + 0.05, ☃x.c, zw.b(☃.b()));
      }
   }

   public void a(ow var1) {
      pk ☃ = ☃.j();
      pr ☃x = this.bt();
      if (this.aW >= 0 && ☃x != null) {
         ☃x.b(this, this.aW);
      }

      if (☃ != null) {
         ☃.a(this);
      }

      this.aP = true;
      this.bs().g();
      if (!this.o.D) {
         int ☃xx = 0;
         if (☃ instanceof wn) {
            ☃xx = ack.i((pr)☃);
         }

         if (this.ba() && this.o.Q().b("doMobLoot")) {
            this.b(this.aO > 0, ☃xx);
            this.a(this.aO > 0, ☃xx);
            if (this.aO > 0 && this.V.nextFloat() < 0.025F + ☃xx * 0.01F) {
               this.bq();
            }
         }
      }

      this.o.a(this, (byte)3);
   }

   protected void a(boolean var1, int var2) {
   }

   public void a(pk var1, float var2, double var3, double var5) {
      if (!(this.V.nextDouble() < this.a(vy.c).e())) {
         this.ai = true;
         float ☃ = ns.a(☃ * ☃ + ☃ * ☃);
         float ☃x = 0.4F;
         this.v /= 2.0;
         this.w /= 2.0;
         this.x /= 2.0;
         this.v -= ☃ / ☃ * ☃x;
         this.w += ☃x;
         this.x -= ☃ / ☃ * ☃x;
         if (this.w > 0.4F) {
            this.w = 0.4F;
         }
      }
   }

   protected String bo() {
      return "game.neutral.hurt";
   }

   protected String bp() {
      return "game.neutral.die";
   }

   protected void bq() {
   }

   protected void b(boolean var1, int var2) {
   }

   public boolean k_() {
      int ☃ = ns.c(this.s);
      int ☃x = ns.c(this.aR().b);
      int ☃xx = ns.c(this.u);
      afh ☃xxx = this.o.p(new cj(☃, ☃x, ☃xx)).c();
      return (☃xxx == afi.au || ☃xxx == afi.bn) && (!(this instanceof wn) || !((wn)this).v());
   }

   @Override
   public boolean ai() {
      return !this.I && this.bn() > 0.0F;
   }

   @Override
   public void e(float var1, float var2) {
      super.e(☃, ☃);
      pf ☃ = this.b(pe.j);
      float ☃x = ☃ != null ? ☃.c() + 1 : 0.0F;
      int ☃xx = ns.f((☃ - 3.0F - ☃x) * ☃);
      if (☃xx > 0) {
         this.a(this.n(☃xx), 1.0F, 1.0F);
         this.a(ow.i, (float)☃xx);
         int ☃xxx = ns.c(this.s);
         int ☃xxxx = ns.c(this.t - 0.2F);
         int ☃xxxxx = ns.c(this.u);
         afh ☃xxxxxx = this.o.p(new cj(☃xxx, ☃xxxx, ☃xxxxx)).c();
         if (☃xxxxxx.t() != arm.a) {
            afh.b ☃xxxxxxx = ☃xxxxxx.H;
            this.a(☃xxxxxxx.c(), ☃xxxxxxx.d() * 0.5F, ☃xxxxxxx.e() * 0.75F);
         }
      }
   }

   protected String n(int var1) {
      return ☃ > 4 ? "game.neutral.hurt.fall.big" : "game.neutral.hurt.fall.small";
   }

   @Override
   public void ar() {
      this.au = this.av = 10;
      this.aw = 0.0F;
   }

   public int br() {
      int ☃ = 0;

      for (zx ☃x : this.as()) {
         if (☃x != null && ☃x.b() instanceof yj) {
            int ☃xx = ((yj)☃x.b()).c;
            ☃ += ☃xx;
         }
      }

      return ☃;
   }

   protected void j(float var1) {
   }

   protected float b(ow var1, float var2) {
      if (!☃.e()) {
         int ☃ = 25 - this.br();
         float ☃x = ☃ * ☃;
         this.j(☃);
         ☃ = ☃x / 25.0F;
      }

      return ☃;
   }

   protected float c(ow var1, float var2) {
      if (☃.h()) {
         return ☃;
      } else {
         if (this.a(pe.m) && ☃ != ow.j) {
            int ☃ = (this.b(pe.m).c() + 1) * 5;
            int ☃x = 25 - ☃;
            float ☃xx = ☃ * ☃x;
            ☃ = ☃xx / 25.0F;
         }

         if (☃ <= 0.0F) {
            return 0.0F;
         } else {
            int ☃ = ack.a(this.as(), ☃);
            if (☃ > 20) {
               ☃ = 20;
            }

            if (☃ > 0 && ☃ <= 20) {
               int ☃x = 25 - ☃;
               float ☃xx = ☃ * ☃x;
               ☃ = ☃xx / 25.0F;
            }

            return ☃;
         }
      }
   }

   protected void d(ow var1, float var2) {
      if (!this.b(☃)) {
         ☃ = this.b(☃, ☃);
         ☃ = this.c(☃, ☃);
         float var7 = Math.max(☃ - this.bN(), 0.0F);
         this.m(this.bN() - (☃ - var7));
         if (var7 != 0.0F) {
            float ☃ = this.bn();
            this.i(☃ - var7);
            this.bs().a(☃, ☃, var7);
            this.m(this.bN() - var7);
         }
      }
   }

   public ov bs() {
      return this.f;
   }

   public pr bt() {
      if (this.f.c() != null) {
         return this.f.c();
      } else if (this.aN != null) {
         return this.aN;
      } else {
         return this.bi != null ? this.bi : null;
      }
   }

   public final float bu() {
      return (float)this.a(vy.a).e();
   }

   public final int bv() {
      return this.ac.a(9);
   }

   public final void o(int var1) {
      this.ac.b(9, (byte)☃);
   }

   private int n() {
      if (this.a(pe.e)) {
         return 6 - (1 + this.b(pe.e).c()) * 1;
      } else {
         return this.a(pe.f) ? 6 + (1 + this.b(pe.f).c()) * 2 : 6;
      }
   }

   public void bw() {
      if (!this.ar || this.as >= this.n() / 2 || this.as < 0) {
         this.as = -1;
         this.ar = true;
         if (this.o instanceof le) {
            ((le)this.o).s().a(this, new fq(this, 0));
         }
      }
   }

   @Override
   public void a(byte var1) {
      if (☃ == 2) {
         this.aB = 1.5F;
         this.Z = this.aD;
         this.au = this.av = 10;
         this.aw = 0.0F;
         String ☃ = this.bo();
         if (☃ != null) {
            this.a(this.bo(), this.bB(), (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         }

         this.a(ow.k, 0.0F);
      } else if (☃ == 3) {
         String ☃ = this.bp();
         if (☃ != null) {
            this.a(this.bp(), this.bB(), (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         }

         this.i(0.0F);
         this.a(ow.k);
      } else {
         super.a(☃);
      }
   }

   @Override
   protected void O() {
      this.a(ow.j, 4.0F);
   }

   protected void bx() {
      int ☃ = this.n();
      if (this.ar) {
         this.as++;
         if (this.as >= ☃) {
            this.as = 0;
            this.ar = false;
         }
      } else {
         this.as = 0;
      }

      this.az = (float)this.as / ☃;
   }

   public qc a(qb var1) {
      return this.by().a(☃);
   }

   public qf by() {
      if (this.c == null) {
         this.c = new qi();
      }

      return this.c;
   }

   public pw bz() {
      return pw.a;
   }

   public abstract zx bA();

   public abstract zx p(int var1);

   public abstract zx q(int var1);

   @Override
   public abstract void c(int var1, zx var2);

   @Override
   public void d(boolean var1) {
      super.d(☃);
      qc ☃ = this.a(vy.d);
      if (☃.a(a) != null) {
         ☃.c(b);
      }

      if (☃) {
         ☃.b(b);
      }
   }

   @Override
   public abstract zx[] as();

   protected float bB() {
      return 1.0F;
   }

   protected float bC() {
      return this.j_() ? (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.5F : (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F;
   }

   protected boolean bD() {
      return this.bn() <= 0.0F;
   }

   public void q(pk var1) {
      double ☃ = ☃.s;
      double ☃x = ☃.aR().b + ☃.K;
      double ☃xx = ☃.u;
      int ☃xxx = 1;

      for (int ☃xxxx = -☃xxx; ☃xxxx <= ☃xxx; ☃xxxx++) {
         for (int ☃xxxxx = -☃xxx; ☃xxxxx < ☃xxx; ☃xxxxx++) {
            if (☃xxxx != 0 || ☃xxxxx != 0) {
               int ☃xxxxxx = (int)(this.s + ☃xxxx);
               int ☃xxxxxxx = (int)(this.u + ☃xxxxx);
               aug ☃xxxxxxxx = this.aR().c(☃xxxx, 1.0, ☃xxxxx);
               if (this.o.a(☃xxxxxxxx).isEmpty()) {
                  if (adm.a(this.o, new cj(☃xxxxxx, (int)this.t, ☃xxxxxxx))) {
                     this.a(this.s + ☃xxxx, this.t + 1.0, this.u + ☃xxxxx);
                     return;
                  }

                  if (adm.a(this.o, new cj(☃xxxxxx, (int)this.t - 1, ☃xxxxxxx)) || this.o.p(new cj(☃xxxxxx, (int)this.t - 1, ☃xxxxxxx)).c().t() == arm.h) {
                     ☃ = this.s + ☃xxxx;
                     ☃x = this.t + 1.0;
                     ☃xx = this.u + ☃xxxxx;
                  }
               }
            }
         }
      }

      this.a(☃, ☃x, ☃xx);
   }

   @Override
   public boolean aO() {
      return false;
   }

   protected float bE() {
      return 0.42F;
   }

   protected void bF() {
      this.w = this.bE();
      if (this.a(pe.j)) {
         this.w = this.w + (this.b(pe.j).c() + 1) * 0.1F;
      }

      if (this.aw()) {
         float ☃ = this.y * (float) (Math.PI / 180.0);
         this.v = this.v - ns.a(☃) * 0.2F;
         this.x = this.x + ns.b(☃) * 0.2F;
      }

      this.ai = true;
   }

   protected void bG() {
      this.w += 0.04F;
   }

   protected void bH() {
      this.w += 0.04F;
   }

   public void g(float var1, float var2) {
      if (this.bM()) {
         if (!this.V() || this instanceof wn && ((wn)this).bA.b) {
            if (!this.ab() || this instanceof wn && ((wn)this).bA.b) {
               float ☃ = 0.91F;
               if (this.C) {
                  ☃ = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.91F;
               }

               float ☃x = 0.16277136F / (☃ * ☃ * ☃);
               float ☃xx;
               if (this.C) {
                  ☃xx = this.bI() * ☃x;
               } else {
                  ☃xx = this.aM;
               }

               this.a(☃, ☃, ☃xx);
               ☃ = 0.91F;
               if (this.C) {
                  ☃ = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.91F;
               }

               if (this.k_()) {
                  float ☃xxx = 0.15F;
                  this.v = ns.a(this.v, (double)(-☃xxx), (double)☃xxx);
                  this.x = ns.a(this.x, (double)(-☃xxx), (double)☃xxx);
                  this.O = 0.0F;
                  if (this.w < -0.15) {
                     this.w = -0.15;
                  }

                  boolean ☃xxxx = this.av() && this instanceof wn;
                  if (☃xxxx && this.w < 0.0) {
                     this.w = 0.0;
                  }
               }

               this.d(this.v, this.w, this.x);
               if (this.D && this.k_()) {
                  this.w = 0.2;
               }

               if (this.o.D && (!this.o.e(new cj((int)this.s, 0, (int)this.u)) || !this.o.f(new cj((int)this.s, 0, (int)this.u)).o())) {
                  if (this.t > 0.0) {
                     this.w = -0.1;
                  } else {
                     this.w = 0.0;
                  }
               } else {
                  this.w -= 0.08;
               }

               this.w *= 0.98F;
               this.v *= ☃;
               this.x *= ☃;
            } else {
               double ☃xxxx = this.t;
               this.a(☃, ☃, 0.02F);
               this.d(this.v, this.w, this.x);
               this.v *= 0.5;
               this.w *= 0.5;
               this.x *= 0.5;
               this.w -= 0.02;
               if (this.D && this.c(this.v, this.w + 0.6F - this.t + ☃xxxx, this.x)) {
                  this.w = 0.3F;
               }
            }
         } else {
            double ☃xxxx = this.t;
            float ☃xxxxx = 0.8F;
            float ☃xxxxxx = 0.02F;
            float ☃xxxxxxx = ack.b((pk)this);
            if (☃xxxxxxx > 3.0F) {
               ☃xxxxxxx = 3.0F;
            }

            if (!this.C) {
               ☃xxxxxxx *= 0.5F;
            }

            if (☃xxxxxxx > 0.0F) {
               ☃xxxxx += (0.54600006F - ☃xxxxx) * ☃xxxxxxx / 3.0F;
               ☃xxxxxx += (this.bI() * 1.0F - ☃xxxxxx) * ☃xxxxxxx / 3.0F;
            }

            this.a(☃, ☃, ☃xxxxxx);
            this.d(this.v, this.w, this.x);
            this.v *= ☃xxxxx;
            this.w *= 0.8F;
            this.x *= ☃xxxxx;
            this.w -= 0.02;
            if (this.D && this.c(this.v, this.w + 0.6F - this.t + ☃xxxx, this.x)) {
               this.w = 0.3F;
            }
         }
      }

      this.aA = this.aB;
      double ☃xxxxxxxx = this.s - this.p;
      double ☃xxxxxxxxx = this.u - this.r;
      float ☃xxxxxxxxxx = ns.a(☃xxxxxxxx * ☃xxxxxxxx + ☃xxxxxxxxx * ☃xxxxxxxxx) * 4.0F;
      if (☃xxxxxxxxxx > 1.0F) {
         ☃xxxxxxxxxx = 1.0F;
      }

      this.aB = this.aB + (☃xxxxxxxxxx - this.aB) * 0.4F;
      this.aC = this.aC + this.aB;
   }

   public float bI() {
      return this.bm;
   }

   public void k(float var1) {
      this.bm = ☃;
   }

   public boolean r(pk var1) {
      this.p(☃);
      return false;
   }

   public boolean bJ() {
      return false;
   }

   @Override
   public void t_() {
      super.t_();
      if (!this.o.D) {
         int ☃ = this.bv();
         if (☃ > 0) {
            if (this.at <= 0) {
               this.at = 20 * (30 - ☃);
            }

            this.at--;
            if (this.at <= 0) {
               this.o(☃ - 1);
            }
         }

         for (int ☃x = 0; ☃x < 5; ☃x++) {
            zx ☃xx = this.h[☃x];
            zx ☃xxx = this.p(☃x);
            if (!zx.b(☃xxx, ☃xx)) {
               ((le)this.o).s().a(this, new hn(this.F(), ☃x, ☃xxx));
               if (☃xx != null) {
                  this.c.a(☃xx.B());
               }

               if (☃xxx != null) {
                  this.c.b(☃xxx.B());
               }

               this.h[☃x] = ☃xxx == null ? null : ☃xxx.k();
            }
         }

         if (this.W % 20 == 0) {
            this.bs().g();
         }
      }

      this.m();
      double ☃xx = this.s - this.p;
      double ☃xxx = this.u - this.r;
      float ☃xxxx = (float)(☃xx * ☃xx + ☃xxx * ☃xxx);
      float ☃xxxxx = this.aI;
      float ☃xxxxxx = 0.0F;
      this.aR = this.aS;
      float ☃xxxxxxx = 0.0F;
      if (☃xxxx > 0.0025000002F) {
         ☃xxxxxxx = 1.0F;
         ☃xxxxxx = (float)Math.sqrt(☃xxxx) * 3.0F;
         ☃xxxxx = (float)ns.b(☃xxx, ☃xx) * 180.0F / (float) Math.PI - 90.0F;
      }

      if (this.az > 0.0F) {
         ☃xxxxx = this.y;
      }

      if (!this.C) {
         ☃xxxxxxx = 0.0F;
      }

      this.aS = this.aS + (☃xxxxxxx - this.aS) * 0.3F;
      this.o.B.a("headTurn");
      ☃xxxxxx = this.h(☃xxxxx, ☃xxxxxx);
      this.o.B.b();
      this.o.B.a("rangeChecks");

      while (this.y - this.A < -180.0F) {
         this.A -= 360.0F;
      }

      while (this.y - this.A >= 180.0F) {
         this.A += 360.0F;
      }

      while (this.aI - this.aJ < -180.0F) {
         this.aJ -= 360.0F;
      }

      while (this.aI - this.aJ >= 180.0F) {
         this.aJ += 360.0F;
      }

      while (this.z - this.B < -180.0F) {
         this.B -= 360.0F;
      }

      while (this.z - this.B >= 180.0F) {
         this.B += 360.0F;
      }

      while (this.aK - this.aL < -180.0F) {
         this.aL -= 360.0F;
      }

      while (this.aK - this.aL >= 180.0F) {
         this.aL += 360.0F;
      }

      this.o.B.b();
      this.aT += ☃xxxxxx;
   }

   protected float h(float var1, float var2) {
      float ☃ = ns.g(☃ - this.aI);
      this.aI += ☃ * 0.3F;
      float ☃x = ns.g(this.y - this.aI);
      boolean ☃xx = ☃x < -90.0F || ☃x >= 90.0F;
      if (☃x < -75.0F) {
         ☃x = -75.0F;
      }

      if (☃x >= 75.0F) {
         ☃x = 75.0F;
      }

      this.aI = this.y - ☃x;
      if (☃x * ☃x > 2500.0F) {
         this.aI += ☃x * 0.2F;
      }

      if (☃xx) {
         ☃ *= -1.0F;
      }

      return ☃;
   }

   @Override
   public void m() {
      if (this.bn > 0) {
         this.bn--;
      }

      if (this.bc > 0) {
         double ☃ = this.s + (this.bd - this.s) / this.bc;
         double ☃x = this.t + (this.be - this.t) / this.bc;
         double ☃xx = this.u + (this.bf - this.u) / this.bc;
         double ☃xxx = ns.g(this.bg - this.y);
         this.y = (float)(this.y + ☃xxx / this.bc);
         this.z = (float)(this.z + (this.bh - this.z) / this.bc);
         this.bc--;
         this.b(☃, ☃x, ☃xx);
         this.b(this.y, this.z);
      } else if (!this.bM()) {
         this.v *= 0.98;
         this.w *= 0.98;
         this.x *= 0.98;
      }

      if (Math.abs(this.v) < 0.005) {
         this.v = 0.0;
      }

      if (Math.abs(this.w) < 0.005) {
         this.w = 0.0;
      }

      if (Math.abs(this.x) < 0.005) {
         this.x = 0.0;
      }

      this.o.B.a("ai");
      if (this.bD()) {
         this.aY = false;
         this.aZ = 0.0F;
         this.ba = 0.0F;
         this.bb = 0.0F;
      } else if (this.bM()) {
         this.o.B.a("newAi");
         this.bK();
         this.o.B.b();
      }

      this.o.B.b();
      this.o.B.a("jump");
      if (this.aY) {
         if (this.V()) {
            this.bG();
         } else if (this.ab()) {
            this.bH();
         } else if (this.C && this.bn == 0) {
            this.bF();
            this.bn = 10;
         }
      } else {
         this.bn = 0;
      }

      this.o.B.b();
      this.o.B.a("travel");
      this.aZ *= 0.98F;
      this.ba *= 0.98F;
      this.bb *= 0.9F;
      this.g(this.aZ, this.ba);
      this.o.B.b();
      this.o.B.a("push");
      if (!this.o.D) {
         this.bL();
      }

      this.o.B.b();
   }

   protected void bK() {
   }

   protected void bL() {
      List<pk> ☃ = this.o.a(this, this.aR().b(0.2F, 0.0, 0.2F), Predicates.and(po.d, new Predicate<pk>() {
         public boolean a(pk var1) {
            return ☃.ae();
         }
      }));
      if (!☃.isEmpty()) {
         for (int ☃x = 0; ☃x < ☃.size(); ☃x++) {
            pk ☃xx = ☃.get(☃x);
            this.s(☃xx);
         }
      }
   }

   protected void s(pk var1) {
      ☃.i(this);
   }

   @Override
   public void a(pk var1) {
      if (this.m != null && ☃ == null) {
         if (!this.o.D) {
            this.q(this.m);
         }

         if (this.m != null) {
            this.m.l = null;
         }

         this.m = null;
      } else {
         super.a(☃);
      }
   }

   @Override
   public void ak() {
      super.ak();
      this.aR = this.aS;
      this.aS = 0.0F;
      this.O = 0.0F;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.bd = ☃;
      this.be = ☃;
      this.bf = ☃;
      this.bg = ☃;
      this.bh = ☃;
      this.bc = ☃;
   }

   public void i(boolean var1) {
      this.aY = ☃;
   }

   public void a(pk var1, int var2) {
      if (!☃.I && !this.o.D) {
         la ☃ = ((le)this.o).s();
         if (☃ instanceof uz) {
            ☃.a(☃, new hy(☃.F(), this.F()));
         }

         if (☃ instanceof wq) {
            ☃.a(☃, new hy(☃.F(), this.F()));
         }

         if (☃ instanceof pp) {
            ☃.a(☃, new hy(☃.F(), this.F()));
         }
      }
   }

   public boolean t(pk var1) {
      return this.o.a(new aui(this.s, this.t + this.aS(), this.u), new aui(☃.s, ☃.t + ☃.aS(), ☃.u)) == null;
   }

   @Override
   public aui ap() {
      return this.d(1.0F);
   }

   @Override
   public aui d(float var1) {
      if (☃ == 1.0F) {
         return this.f(this.z, this.aK);
      } else {
         float ☃ = this.B + (this.z - this.B) * ☃;
         float ☃x = this.aL + (this.aK - this.aL) * ☃;
         return this.f(☃, ☃x);
      }
   }

   public float l(float var1) {
      float ☃ = this.az - this.ay;
      if (☃ < 0.0F) {
         ☃++;
      }

      return this.ay + ☃ * ☃;
   }

   public boolean bM() {
      return !this.o.D;
   }

   @Override
   public boolean ad() {
      return !this.I;
   }

   @Override
   public boolean ae() {
      return !this.I;
   }

   @Override
   protected void ac() {
      this.G = this.V.nextDouble() >= this.a(vy.c).e();
   }

   @Override
   public float aC() {
      return this.aK;
   }

   @Override
   public void f(float var1) {
      this.aK = ☃;
   }

   @Override
   public void g(float var1) {
      this.aI = ☃;
   }

   public float bN() {
      return this.bo;
   }

   public void m(float var1) {
      if (☃ < 0.0F) {
         ☃ = 0.0F;
      }

      this.bo = ☃;
   }

   public auq bO() {
      return this.o.Z().h(this.aK().toString());
   }

   public boolean c(pr var1) {
      return this.a(☃.bO());
   }

   public boolean a(auq var1) {
      return this.bO() != null ? this.bO().a(☃) : false;
   }

   public void h_() {
   }

   public void j() {
   }

   protected void bP() {
      this.i = true;
   }
}
