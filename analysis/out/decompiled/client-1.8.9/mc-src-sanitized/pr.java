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
      super(snowman);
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

      if (!this.o.D && this.O > 3.0F && snowman) {
         alz snowman = this.o.p(snowman);
         afh snowmanx = snowman.c();
         float snowmanxx = ns.f(this.O - 3.0F);
         if (snowmanx.t() != arm.a) {
            double snowmanxxx = Math.min(0.2F + snowmanxx / 15.0F, 10.0F);
            if (snowmanxxx > 2.5) {
               snowmanxxx = 2.5;
            }

            int snowmanxxxx = (int)(150.0 * snowmanxxx);
            ((le)this.o).a(cy.M, this.s, this.t, this.u, snowmanxxxx, 0.0, 0.0, 0.0, 0.15F, afh.f(snowman));
         }
      }

      super.a(snowman, snowman, snowman, snowman);
   }

   public boolean aY() {
      return false;
   }

   @Override
   public void K() {
      this.ay = this.az;
      super.K();
      this.o.B.a("livingEntityBaseTick");
      boolean snowman = this instanceof wn;
      if (this.ai()) {
         if (this.aj()) {
            this.a(ow.e, 1.0F);
         } else if (snowman && !this.o.af().a(this.aR())) {
            double snowmanx = this.o.af().a(this) + this.o.af().m();
            if (snowmanx < 0.0) {
               this.a(ow.e, (float)Math.max(1, ns.c(-snowmanx * this.o.af().n())));
            }
         }
      }

      if (this.T() || this.o.D) {
         this.N();
      }

      boolean snowmanx = snowman && ((wn)this).bA.a;
      if (this.ai()) {
         if (this.a(arm.h)) {
            if (!this.aY() && !this.k(pe.o.H) && !snowmanx) {
               this.h(this.j(this.az()));
               if (this.az() == -20) {
                  this.h(0);

                  for (int snowmanxx = 0; snowmanxx < 8; snowmanxx++) {
                     float snowmanxxx = this.V.nextFloat() - this.V.nextFloat();
                     float snowmanxxxx = this.V.nextFloat() - this.V.nextFloat();
                     float snowmanxxxxx = this.V.nextFloat() - this.V.nextFloat();
                     this.o.a(cy.e, this.s + snowmanxxx, this.t + snowmanxxxx, this.u + snowmanxxxxx, this.v, this.w, this.x);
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
            int snowman = this.b(this.aN);

            while (snowman > 0) {
               int snowmanx = pp.a(snowman);
               snowman -= snowmanx;
               this.o.d(new pp(this.o, this.s, this.t, this.u, snowmanx));
            }
         }

         this.J();

         for (int snowman = 0; snowman < 20; snowman++) {
            double snowmanx = this.V.nextGaussian() * 0.02;
            double snowmanxx = this.V.nextGaussian() * 0.02;
            double snowmanxxx = this.V.nextGaussian() * 0.02;
            this.o
               .a(
                  cy.a,
                  this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
                  this.t + this.V.nextFloat() * this.K,
                  this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
                  snowmanx,
                  snowmanxx,
                  snowmanxxx
               );
         }
      }
   }

   protected boolean ba() {
      return !this.j_();
   }

   protected int j(int var1) {
      int snowman = ack.a((pk)this);
      return snowman > 0 && this.V.nextInt(snowman + 1) > 0 ? snowman : snowman - 1;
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
      this.bi = snowman;
      this.bj = this.W;
   }

   public pr bf() {
      return this.bk;
   }

   public int bg() {
      return this.bl;
   }

   public void p(pk var1) {
      if (snowman instanceof pr) {
         this.bk = (pr)snowman;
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
      snowman.a("HealF", this.bn());
      snowman.a("Health", (short)Math.ceil(this.bn()));
      snowman.a("HurtTime", (short)this.au);
      snowman.a("HurtByTimestamp", this.bj);
      snowman.a("DeathTime", (short)this.ax);
      snowman.a("AbsorptionAmount", this.bN());

      for (zx snowman : this.as()) {
         if (snowman != null) {
            this.c.a(snowman.B());
         }
      }

      snowman.a("Attributes", vy.a(this.by()));

      for (zx snowmanx : this.as()) {
         if (snowmanx != null) {
            this.c.b(snowmanx.B());
         }
      }

      if (!this.g.isEmpty()) {
         du snowmanxx = new du();

         for (pf snowmanxxx : this.g.values()) {
            snowmanxx.a(snowmanxxx.a(new dn()));
         }

         snowman.a("ActiveEffects", snowmanxx);
      }
   }

   @Override
   public void a(dn var1) {
      this.m(snowman.h("AbsorptionAmount"));
      if (snowman.b("Attributes", 9) && this.o != null && !this.o.D) {
         vy.a(this.by(), snowman.c("Attributes", 10));
      }

      if (snowman.b("ActiveEffects", 9)) {
         du snowman = snowman.c("ActiveEffects", 10);

         for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
            dn snowmanxx = snowman.b(snowmanx);
            pf snowmanxxx = pf.b(snowmanxx);
            if (snowmanxxx != null) {
               this.g.put(snowmanxxx.a(), snowmanxxx);
            }
         }
      }

      if (snowman.b("HealF", 99)) {
         this.i(snowman.h("HealF"));
      } else {
         eb snowman = snowman.a("Health");
         if (snowman == null) {
            this.i(this.bu());
         } else if (snowman.a() == 5) {
            this.i(((dr)snowman).h());
         } else if (snowman.a() == 2) {
            this.i(((dz)snowman).e());
         }
      }

      this.au = snowman.e("HurtTime");
      this.ax = snowman.e("DeathTime");
      this.bj = snowman.f("HurtByTimestamp");
   }

   protected void bi() {
      Iterator<Integer> snowman = this.g.keySet().iterator();

      while (snowman.hasNext()) {
         Integer snowmanx = snowman.next();
         pf snowmanxx = this.g.get(snowmanx);
         if (!snowmanxx.a(this)) {
            if (!this.o.D) {
               snowman.remove();
               this.b(snowmanxx);
            }
         } else if (snowmanxx.b() % 600 == 0) {
            this.a(snowmanxx, false);
         }
      }

      if (this.i) {
         if (!this.o.D) {
            this.B();
         }

         this.i = false;
      }

      int snowmanx = this.ac.c(7);
      boolean snowmanxx = this.ac.a(8) > 0;
      if (snowmanx > 0) {
         boolean snowmanxxx = false;
         if (!this.ax()) {
            snowmanxxx = this.V.nextBoolean();
         } else {
            snowmanxxx = this.V.nextInt(15) == 0;
         }

         if (snowmanxx) {
            snowmanxxx &= this.V.nextInt(5) == 0;
         }

         if (snowmanxxx && snowmanx > 0) {
            double snowmanxxxx = (snowmanx >> 16 & 0xFF) / 255.0;
            double snowmanxxxxx = (snowmanx >> 8 & 0xFF) / 255.0;
            double snowmanxxxxxx = (snowmanx >> 0 & 0xFF) / 255.0;
            this.o
               .a(
                  snowmanxx ? cy.q : cy.p,
                  this.s + (this.V.nextDouble() - 0.5) * this.J,
                  this.t + this.V.nextDouble() * this.K,
                  this.u + (this.V.nextDouble() - 0.5) * this.J,
                  snowmanxxxx,
                  snowmanxxxxx,
                  snowmanxxxxxx
               );
         }
      }
   }

   protected void B() {
      if (this.g.isEmpty()) {
         this.bj();
         this.e(false);
      } else {
         int snowman = abe.a(this.g.values());
         this.ac.b(8, Byte.valueOf((byte)(abe.b(this.g.values()) ? 1 : 0)));
         this.ac.b(7, snowman);
         this.e(this.k(pe.p.H));
      }
   }

   protected void bj() {
      this.ac.b(8, (byte)0);
      this.ac.b(7, 0);
   }

   public void bk() {
      Iterator<Integer> snowman = this.g.keySet().iterator();

      while (snowman.hasNext()) {
         Integer snowmanx = snowman.next();
         pf snowmanxx = this.g.get(snowmanx);
         if (!this.o.D) {
            snowman.remove();
            this.b(snowmanxx);
         }
      }
   }

   public Collection<pf> bl() {
      return this.g.values();
   }

   public boolean k(int var1) {
      return this.g.containsKey(snowman);
   }

   public boolean a(pe var1) {
      return this.g.containsKey(snowman.H);
   }

   public pf b(pe var1) {
      return this.g.get(snowman.H);
   }

   public void c(pf var1) {
      if (this.d(snowman)) {
         if (this.g.containsKey(snowman.a())) {
            this.g.get(snowman.a()).a(snowman);
            this.a(this.g.get(snowman.a()), true);
         } else {
            this.g.put(snowman.a(), snowman);
            this.a(snowman);
         }
      }
   }

   public boolean d(pf var1) {
      if (this.bz() == pw.b) {
         int snowman = snowman.a();
         if (snowman == pe.l.H || snowman == pe.u.H) {
            return false;
         }
      }

      return true;
   }

   public boolean bm() {
      return this.bz() == pw.b;
   }

   public void l(int var1) {
      this.g.remove(snowman);
   }

   public void m(int var1) {
      pf snowman = this.g.remove(snowman);
      if (snowman != null) {
         this.b(snowman);
      }
   }

   protected void a(pf var1) {
      this.i = true;
      if (!this.o.D) {
         pe.a[snowman.a()].b(this, this.by(), snowman.c());
      }
   }

   protected void a(pf var1, boolean var2) {
      this.i = true;
      if (snowman && !this.o.D) {
         pe.a[snowman.a()].a(this, this.by(), snowman.c());
         pe.a[snowman.a()].b(this, this.by(), snowman.c());
      }
   }

   protected void b(pf var1) {
      this.i = true;
      if (!this.o.D) {
         pe.a[snowman.a()].a(this, this.by(), snowman.c());
      }
   }

   public void h(float var1) {
      float snowman = this.bn();
      if (snowman > 0.0F) {
         this.i(snowman + snowman);
      }
   }

   public final float bn() {
      return this.ac.d(6);
   }

   public void i(float var1) {
      this.ac.b(6, ns.a(snowman, 0.0F, this.bu()));
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else if (this.o.D) {
         return false;
      } else {
         this.aQ = 0;
         if (this.bn() <= 0.0F) {
            return false;
         } else if (snowman.o() && this.a(pe.n)) {
            return false;
         } else {
            if ((snowman == ow.n || snowman == ow.o) && this.p(4) != null) {
               this.p(4).a((int)(snowman * 4.0F + this.V.nextFloat() * snowman * 2.0F), this);
               snowman *= 0.75F;
            }

            this.aB = 1.5F;
            boolean snowman = true;
            if (this.Z > this.aD / 2.0F) {
               if (snowman <= this.aX) {
                  return false;
               }

               this.d(snowman, snowman - this.aX);
               this.aX = snowman;
               snowman = false;
            } else {
               this.aX = snowman;
               this.Z = this.aD;
               this.d(snowman, snowman);
               this.au = this.av = 10;
            }

            this.aw = 0.0F;
            pk snowmanx = snowman.j();
            if (snowmanx != null) {
               if (snowmanx instanceof pr) {
                  this.b((pr)snowmanx);
               }

               if (snowmanx instanceof wn) {
                  this.aO = 100;
                  this.aN = (wn)snowmanx;
               } else if (snowmanx instanceof ua) {
                  ua snowmanxx = (ua)snowmanx;
                  if (snowmanxx.cl()) {
                     this.aO = 100;
                     this.aN = null;
                  }
               }
            }

            if (snowman) {
               this.o.a(this, (byte)2);
               if (snowman != ow.f) {
                  this.ac();
               }

               if (snowmanx != null) {
                  double snowmanxx = snowmanx.s - this.s;

                  double snowmanxxx;
                  for (snowmanxxx = snowmanx.u - this.u; snowmanxx * snowmanxx + snowmanxxx * snowmanxxx < 1.0E-4; snowmanxxx = (Math.random() - Math.random()) * 0.01) {
                     snowmanxx = (Math.random() - Math.random()) * 0.01;
                  }

                  this.aw = (float)(ns.b(snowmanxxx, snowmanxx) * 180.0 / (float) Math.PI - this.y);
                  this.a(snowmanx, snowman, snowmanxx, snowmanxxx);
               } else {
                  this.aw = (int)(Math.random() * 2.0) * 180;
               }
            }

            if (this.bn() <= 0.0F) {
               String snowmanxx = this.bp();
               if (snowman && snowmanxx != null) {
                  this.a(snowmanxx, this.bB(), this.bC());
               }

               this.a(snowman);
            } else {
               String snowmanxx = this.bo();
               if (snowman && snowmanxx != null) {
                  this.a(snowmanxx, this.bB(), this.bC());
               }
            }

            return true;
         }
      }
   }

   public void b(zx var1) {
      this.a("random.break", 0.8F, 0.8F + this.o.s.nextFloat() * 0.4F);

      for (int snowman = 0; snowman < 5; snowman++) {
         aui snowmanx = new aui((this.V.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
         snowmanx = snowmanx.a(-this.z * (float) Math.PI / 180.0F);
         snowmanx = snowmanx.b(-this.y * (float) Math.PI / 180.0F);
         double snowmanxx = -this.V.nextFloat() * 0.6 - 0.3;
         aui snowmanxxx = new aui((this.V.nextFloat() - 0.5) * 0.3, snowmanxx, 0.6);
         snowmanxxx = snowmanxxx.a(-this.z * (float) Math.PI / 180.0F);
         snowmanxxx = snowmanxxx.b(-this.y * (float) Math.PI / 180.0F);
         snowmanxxx = snowmanxxx.b(this.s, this.t + this.aS(), this.u);
         this.o.a(cy.K, snowmanxxx.a, snowmanxxx.b, snowmanxxx.c, snowmanx.a, snowmanx.b + 0.05, snowmanx.c, zw.b(snowman.b()));
      }
   }

   public void a(ow var1) {
      pk snowman = snowman.j();
      pr snowmanx = this.bt();
      if (this.aW >= 0 && snowmanx != null) {
         snowmanx.b(this, this.aW);
      }

      if (snowman != null) {
         snowman.a(this);
      }

      this.aP = true;
      this.bs().g();
      if (!this.o.D) {
         int snowmanxx = 0;
         if (snowman instanceof wn) {
            snowmanxx = ack.i((pr)snowman);
         }

         if (this.ba() && this.o.Q().b("doMobLoot")) {
            this.b(this.aO > 0, snowmanxx);
            this.a(this.aO > 0, snowmanxx);
            if (this.aO > 0 && this.V.nextFloat() < 0.025F + snowmanxx * 0.01F) {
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
         float snowman = ns.a(snowman * snowman + snowman * snowman);
         float snowmanx = 0.4F;
         this.v /= 2.0;
         this.w /= 2.0;
         this.x /= 2.0;
         this.v -= snowman / snowman * snowmanx;
         this.w += snowmanx;
         this.x -= snowman / snowman * snowmanx;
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
      int snowman = ns.c(this.s);
      int snowmanx = ns.c(this.aR().b);
      int snowmanxx = ns.c(this.u);
      afh snowmanxxx = this.o.p(new cj(snowman, snowmanx, snowmanxx)).c();
      return (snowmanxxx == afi.au || snowmanxxx == afi.bn) && (!(this instanceof wn) || !((wn)this).v());
   }

   @Override
   public boolean ai() {
      return !this.I && this.bn() > 0.0F;
   }

   @Override
   public void e(float var1, float var2) {
      super.e(snowman, snowman);
      pf snowman = this.b(pe.j);
      float snowmanx = snowman != null ? snowman.c() + 1 : 0.0F;
      int snowmanxx = ns.f((snowman - 3.0F - snowmanx) * snowman);
      if (snowmanxx > 0) {
         this.a(this.n(snowmanxx), 1.0F, 1.0F);
         this.a(ow.i, (float)snowmanxx);
         int snowmanxxx = ns.c(this.s);
         int snowmanxxxx = ns.c(this.t - 0.2F);
         int snowmanxxxxx = ns.c(this.u);
         afh snowmanxxxxxx = this.o.p(new cj(snowmanxxx, snowmanxxxx, snowmanxxxxx)).c();
         if (snowmanxxxxxx.t() != arm.a) {
            afh.b snowmanxxxxxxx = snowmanxxxxxx.H;
            this.a(snowmanxxxxxxx.c(), snowmanxxxxxxx.d() * 0.5F, snowmanxxxxxxx.e() * 0.75F);
         }
      }
   }

   protected String n(int var1) {
      return snowman > 4 ? "game.neutral.hurt.fall.big" : "game.neutral.hurt.fall.small";
   }

   @Override
   public void ar() {
      this.au = this.av = 10;
      this.aw = 0.0F;
   }

   public int br() {
      int snowman = 0;

      for (zx snowmanx : this.as()) {
         if (snowmanx != null && snowmanx.b() instanceof yj) {
            int snowmanxx = ((yj)snowmanx.b()).c;
            snowman += snowmanxx;
         }
      }

      return snowman;
   }

   protected void j(float var1) {
   }

   protected float b(ow var1, float var2) {
      if (!snowman.e()) {
         int snowman = 25 - this.br();
         float snowmanx = snowman * snowman;
         this.j(snowman);
         snowman = snowmanx / 25.0F;
      }

      return snowman;
   }

   protected float c(ow var1, float var2) {
      if (snowman.h()) {
         return snowman;
      } else {
         if (this.a(pe.m) && snowman != ow.j) {
            int snowman = (this.b(pe.m).c() + 1) * 5;
            int snowmanx = 25 - snowman;
            float snowmanxx = snowman * snowmanx;
            snowman = snowmanxx / 25.0F;
         }

         if (snowman <= 0.0F) {
            return 0.0F;
         } else {
            int snowman = ack.a(this.as(), snowman);
            if (snowman > 20) {
               snowman = 20;
            }

            if (snowman > 0 && snowman <= 20) {
               int snowmanx = 25 - snowman;
               float snowmanxx = snowman * snowmanx;
               snowman = snowmanxx / 25.0F;
            }

            return snowman;
         }
      }
   }

   protected void d(ow var1, float var2) {
      if (!this.b(snowman)) {
         snowman = this.b(snowman, snowman);
         snowman = this.c(snowman, snowman);
         float var7 = Math.max(snowman - this.bN(), 0.0F);
         this.m(this.bN() - (snowman - var7));
         if (var7 != 0.0F) {
            float snowman = this.bn();
            this.i(snowman - var7);
            this.bs().a(snowman, snowman, var7);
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
      this.ac.b(9, (byte)snowman);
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
      if (snowman == 2) {
         this.aB = 1.5F;
         this.Z = this.aD;
         this.au = this.av = 10;
         this.aw = 0.0F;
         String snowman = this.bo();
         if (snowman != null) {
            this.a(this.bo(), this.bB(), (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         }

         this.a(ow.k, 0.0F);
      } else if (snowman == 3) {
         String snowman = this.bp();
         if (snowman != null) {
            this.a(this.bp(), this.bB(), (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         }

         this.i(0.0F);
         this.a(ow.k);
      } else {
         super.a(snowman);
      }
   }

   @Override
   protected void O() {
      this.a(ow.j, 4.0F);
   }

   protected void bx() {
      int snowman = this.n();
      if (this.ar) {
         this.as++;
         if (this.as >= snowman) {
            this.as = 0;
            this.ar = false;
         }
      } else {
         this.as = 0;
      }

      this.az = (float)this.as / snowman;
   }

   public qc a(qb var1) {
      return this.by().a(snowman);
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
      super.d(snowman);
      qc snowman = this.a(vy.d);
      if (snowman.a(a) != null) {
         snowman.c(b);
      }

      if (snowman) {
         snowman.b(b);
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
      double snowman = snowman.s;
      double snowmanx = snowman.aR().b + snowman.K;
      double snowmanxx = snowman.u;
      int snowmanxxx = 1;

      for (int snowmanxxxx = -snowmanxxx; snowmanxxxx <= snowmanxxx; snowmanxxxx++) {
         for (int snowmanxxxxx = -snowmanxxx; snowmanxxxxx < snowmanxxx; snowmanxxxxx++) {
            if (snowmanxxxx != 0 || snowmanxxxxx != 0) {
               int snowmanxxxxxx = (int)(this.s + snowmanxxxx);
               int snowmanxxxxxxx = (int)(this.u + snowmanxxxxx);
               aug snowmanxxxxxxxx = this.aR().c(snowmanxxxx, 1.0, snowmanxxxxx);
               if (this.o.a(snowmanxxxxxxxx).isEmpty()) {
                  if (adm.a(this.o, new cj(snowmanxxxxxx, (int)this.t, snowmanxxxxxxx))) {
                     this.a(this.s + snowmanxxxx, this.t + 1.0, this.u + snowmanxxxxx);
                     return;
                  }

                  if (adm.a(this.o, new cj(snowmanxxxxxx, (int)this.t - 1, snowmanxxxxxxx)) || this.o.p(new cj(snowmanxxxxxx, (int)this.t - 1, snowmanxxxxxxx)).c().t() == arm.h) {
                     snowman = this.s + snowmanxxxx;
                     snowmanx = this.t + 1.0;
                     snowmanxx = this.u + snowmanxxxxx;
                  }
               }
            }
         }
      }

      this.a(snowman, snowmanx, snowmanxx);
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
         float snowman = this.y * (float) (Math.PI / 180.0);
         this.v = this.v - ns.a(snowman) * 0.2F;
         this.x = this.x + ns.b(snowman) * 0.2F;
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
               float snowman = 0.91F;
               if (this.C) {
                  snowman = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.91F;
               }

               float snowmanx = 0.16277136F / (snowman * snowman * snowman);
               float snowmanxx;
               if (this.C) {
                  snowmanxx = this.bI() * snowmanx;
               } else {
                  snowmanxx = this.aM;
               }

               this.a(snowman, snowman, snowmanxx);
               snowman = 0.91F;
               if (this.C) {
                  snowman = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.91F;
               }

               if (this.k_()) {
                  float snowmanxxx = 0.15F;
                  this.v = ns.a(this.v, (double)(-snowmanxxx), (double)snowmanxxx);
                  this.x = ns.a(this.x, (double)(-snowmanxxx), (double)snowmanxxx);
                  this.O = 0.0F;
                  if (this.w < -0.15) {
                     this.w = -0.15;
                  }

                  boolean snowmanxxxx = this.av() && this instanceof wn;
                  if (snowmanxxxx && this.w < 0.0) {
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
               this.v *= snowman;
               this.x *= snowman;
            } else {
               double snowmanxxxx = this.t;
               this.a(snowman, snowman, 0.02F);
               this.d(this.v, this.w, this.x);
               this.v *= 0.5;
               this.w *= 0.5;
               this.x *= 0.5;
               this.w -= 0.02;
               if (this.D && this.c(this.v, this.w + 0.6F - this.t + snowmanxxxx, this.x)) {
                  this.w = 0.3F;
               }
            }
         } else {
            double snowmanxxxx = this.t;
            float snowmanxxxxx = 0.8F;
            float snowmanxxxxxx = 0.02F;
            float snowmanxxxxxxx = ack.b((pk)this);
            if (snowmanxxxxxxx > 3.0F) {
               snowmanxxxxxxx = 3.0F;
            }

            if (!this.C) {
               snowmanxxxxxxx *= 0.5F;
            }

            if (snowmanxxxxxxx > 0.0F) {
               snowmanxxxxx += (0.54600006F - snowmanxxxxx) * snowmanxxxxxxx / 3.0F;
               snowmanxxxxxx += (this.bI() * 1.0F - snowmanxxxxxx) * snowmanxxxxxxx / 3.0F;
            }

            this.a(snowman, snowman, snowmanxxxxxx);
            this.d(this.v, this.w, this.x);
            this.v *= snowmanxxxxx;
            this.w *= 0.8F;
            this.x *= snowmanxxxxx;
            this.w -= 0.02;
            if (this.D && this.c(this.v, this.w + 0.6F - this.t + snowmanxxxx, this.x)) {
               this.w = 0.3F;
            }
         }
      }

      this.aA = this.aB;
      double snowmanxxxxxxxx = this.s - this.p;
      double snowmanxxxxxxxxx = this.u - this.r;
      float snowmanxxxxxxxxxx = ns.a(snowmanxxxxxxxx * snowmanxxxxxxxx + snowmanxxxxxxxxx * snowmanxxxxxxxxx) * 4.0F;
      if (snowmanxxxxxxxxxx > 1.0F) {
         snowmanxxxxxxxxxx = 1.0F;
      }

      this.aB = this.aB + (snowmanxxxxxxxxxx - this.aB) * 0.4F;
      this.aC = this.aC + this.aB;
   }

   public float bI() {
      return this.bm;
   }

   public void k(float var1) {
      this.bm = snowman;
   }

   public boolean r(pk var1) {
      this.p(snowman);
      return false;
   }

   public boolean bJ() {
      return false;
   }

   @Override
   public void t_() {
      super.t_();
      if (!this.o.D) {
         int snowman = this.bv();
         if (snowman > 0) {
            if (this.at <= 0) {
               this.at = 20 * (30 - snowman);
            }

            this.at--;
            if (this.at <= 0) {
               this.o(snowman - 1);
            }
         }

         for (int snowmanx = 0; snowmanx < 5; snowmanx++) {
            zx snowmanxx = this.h[snowmanx];
            zx snowmanxxx = this.p(snowmanx);
            if (!zx.b(snowmanxxx, snowmanxx)) {
               ((le)this.o).s().a(this, new hn(this.F(), snowmanx, snowmanxxx));
               if (snowmanxx != null) {
                  this.c.a(snowmanxx.B());
               }

               if (snowmanxxx != null) {
                  this.c.b(snowmanxxx.B());
               }

               this.h[snowmanx] = snowmanxxx == null ? null : snowmanxxx.k();
            }
         }

         if (this.W % 20 == 0) {
            this.bs().g();
         }
      }

      this.m();
      double snowmanxx = this.s - this.p;
      double snowmanxxx = this.u - this.r;
      float snowmanxxxx = (float)(snowmanxx * snowmanxx + snowmanxxx * snowmanxxx);
      float snowmanxxxxx = this.aI;
      float snowmanxxxxxx = 0.0F;
      this.aR = this.aS;
      float snowmanxxxxxxx = 0.0F;
      if (snowmanxxxx > 0.0025000002F) {
         snowmanxxxxxxx = 1.0F;
         snowmanxxxxxx = (float)Math.sqrt(snowmanxxxx) * 3.0F;
         snowmanxxxxx = (float)ns.b(snowmanxxx, snowmanxx) * 180.0F / (float) Math.PI - 90.0F;
      }

      if (this.az > 0.0F) {
         snowmanxxxxx = this.y;
      }

      if (!this.C) {
         snowmanxxxxxxx = 0.0F;
      }

      this.aS = this.aS + (snowmanxxxxxxx - this.aS) * 0.3F;
      this.o.B.a("headTurn");
      snowmanxxxxxx = this.h(snowmanxxxxx, snowmanxxxxxx);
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
      this.aT += snowmanxxxxxx;
   }

   protected float h(float var1, float var2) {
      float snowman = ns.g(snowman - this.aI);
      this.aI += snowman * 0.3F;
      float snowmanx = ns.g(this.y - this.aI);
      boolean snowmanxx = snowmanx < -90.0F || snowmanx >= 90.0F;
      if (snowmanx < -75.0F) {
         snowmanx = -75.0F;
      }

      if (snowmanx >= 75.0F) {
         snowmanx = 75.0F;
      }

      this.aI = this.y - snowmanx;
      if (snowmanx * snowmanx > 2500.0F) {
         this.aI += snowmanx * 0.2F;
      }

      if (snowmanxx) {
         snowman *= -1.0F;
      }

      return snowman;
   }

   @Override
   public void m() {
      if (this.bn > 0) {
         this.bn--;
      }

      if (this.bc > 0) {
         double snowman = this.s + (this.bd - this.s) / this.bc;
         double snowmanx = this.t + (this.be - this.t) / this.bc;
         double snowmanxx = this.u + (this.bf - this.u) / this.bc;
         double snowmanxxx = ns.g(this.bg - this.y);
         this.y = (float)(this.y + snowmanxxx / this.bc);
         this.z = (float)(this.z + (this.bh - this.z) / this.bc);
         this.bc--;
         this.b(snowman, snowmanx, snowmanxx);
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
      List<pk> snowman = this.o.a(this, this.aR().b(0.2F, 0.0, 0.2F), Predicates.and(po.d, new Predicate<pk>() {
         public boolean a(pk var1) {
            return snowman.ae();
         }
      }));
      if (!snowman.isEmpty()) {
         for (int snowmanx = 0; snowmanx < snowman.size(); snowmanx++) {
            pk snowmanxx = snowman.get(snowmanx);
            this.s(snowmanxx);
         }
      }
   }

   protected void s(pk var1) {
      snowman.i(this);
   }

   @Override
   public void a(pk var1) {
      if (this.m != null && snowman == null) {
         if (!this.o.D) {
            this.q(this.m);
         }

         if (this.m != null) {
            this.m.l = null;
         }

         this.m = null;
      } else {
         super.a(snowman);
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
      this.bd = snowman;
      this.be = snowman;
      this.bf = snowman;
      this.bg = snowman;
      this.bh = snowman;
      this.bc = snowman;
   }

   public void i(boolean var1) {
      this.aY = snowman;
   }

   public void a(pk var1, int var2) {
      if (!snowman.I && !this.o.D) {
         la snowman = ((le)this.o).s();
         if (snowman instanceof uz) {
            snowman.a(snowman, new hy(snowman.F(), this.F()));
         }

         if (snowman instanceof wq) {
            snowman.a(snowman, new hy(snowman.F(), this.F()));
         }

         if (snowman instanceof pp) {
            snowman.a(snowman, new hy(snowman.F(), this.F()));
         }
      }
   }

   public boolean t(pk var1) {
      return this.o.a(new aui(this.s, this.t + this.aS(), this.u), new aui(snowman.s, snowman.t + snowman.aS(), snowman.u)) == null;
   }

   @Override
   public aui ap() {
      return this.d(1.0F);
   }

   @Override
   public aui d(float var1) {
      if (snowman == 1.0F) {
         return this.f(this.z, this.aK);
      } else {
         float snowman = this.B + (this.z - this.B) * snowman;
         float snowmanx = this.aL + (this.aK - this.aL) * snowman;
         return this.f(snowman, snowmanx);
      }
   }

   public float l(float var1) {
      float snowman = this.az - this.ay;
      if (snowman < 0.0F) {
         snowman++;
      }

      return this.ay + snowman * snowman;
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
      this.aK = snowman;
   }

   @Override
   public void g(float var1) {
      this.aI = snowman;
   }

   public float bN() {
      return this.bo;
   }

   public void m(float var1) {
      if (snowman < 0.0F) {
         snowman = 0.0F;
      }

      this.bo = snowman;
   }

   public auq bO() {
      return this.o.Z().h(this.aK().toString());
   }

   public boolean c(pr var1) {
      return this.a(snowman.bO());
   }

   public boolean a(auq var1) {
      return this.bO() != null ? this.bO().a(snowman) : false;
   }

   public void h_() {
   }

   public void j() {
   }

   protected void bP() {
      this.i = true;
   }
}
