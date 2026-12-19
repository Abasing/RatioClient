public class bew extends bet {
   public final bcy a;
   private final nb bJ;
   private double bK;
   private double bL;
   private double bM;
   private float bN;
   private float bO;
   private boolean bP;
   private boolean bQ;
   private int bR;
   private boolean bS;
   private String bT;
   public beu b;
   protected ave c;
   protected int d;
   public int e;
   public float f;
   public float g;
   public float h;
   public float i;
   private int bU;
   private float bV;
   public float bH;
   public float bI;

   public bew(ave var1, adm var2, bcy var3, nb var4) {
      super(snowman, snowman.e());
      this.a = snowman;
      this.bJ = snowman;
      this.c = snowman;
      this.am = 0;
   }

   @Override
   public boolean a(ow var1, float var2) {
      return false;
   }

   @Override
   public void h(float var1) {
   }

   @Override
   public void a(pk var1) {
      super.a(snowman);
      if (snowman instanceof va) {
         this.c.W().a(new bpe(this, (va)snowman));
      }
   }

   @Override
   public void t_() {
      if (this.o.e(new cj(this.s, 0.0, this.u))) {
         super.t_();
         if (this.au()) {
            this.a.a(new ip.c(this.y, this.z, this.C));
            this.a.a(new it(this.aZ, this.ba, this.b.c, this.b.d));
         } else {
            this.p();
         }
      }
   }

   public void p() {
      boolean snowman = this.aw();
      if (snowman != this.bQ) {
         if (snowman) {
            this.a.a(new is(this, is.a.d));
         } else {
            this.a.a(new is(this, is.a.e));
         }

         this.bQ = snowman;
      }

      boolean snowmanx = this.av();
      if (snowmanx != this.bP) {
         if (snowmanx) {
            this.a.a(new is(this, is.a.a));
         } else {
            this.a.a(new is(this, is.a.b));
         }

         this.bP = snowmanx;
      }

      if (this.A()) {
         double snowmanxx = this.s - this.bK;
         double snowmanxxx = this.aR().b - this.bL;
         double snowmanxxxx = this.u - this.bM;
         double snowmanxxxxx = this.y - this.bN;
         double snowmanxxxxxx = this.z - this.bO;
         boolean snowmanxxxxxxx = snowmanxx * snowmanxx + snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx > 9.0E-4 || this.bR >= 20;
         boolean snowmanxxxxxxxx = snowmanxxxxx != 0.0 || snowmanxxxxxx != 0.0;
         if (this.m == null) {
            if (snowmanxxxxxxx && snowmanxxxxxxxx) {
               this.a.a(new ip.b(this.s, this.aR().b, this.u, this.y, this.z, this.C));
            } else if (snowmanxxxxxxx) {
               this.a.a(new ip.a(this.s, this.aR().b, this.u, this.C));
            } else if (snowmanxxxxxxxx) {
               this.a.a(new ip.c(this.y, this.z, this.C));
            } else {
               this.a.a(new ip(this.C));
            }
         } else {
            this.a.a(new ip.b(this.v, -999.0, this.x, this.y, this.z, this.C));
            snowmanxxxxxxx = false;
         }

         this.bR++;
         if (snowmanxxxxxxx) {
            this.bK = this.s;
            this.bL = this.aR().b;
            this.bM = this.u;
            this.bR = 0;
         }

         if (snowmanxxxxxxxx) {
            this.bN = this.y;
            this.bO = this.z;
         }
      }
   }

   @Override
   public uz a(boolean var1) {
      ir.a snowman = snowman ? ir.a.d : ir.a.e;
      this.a.a(new ir(snowman, cj.a, cq.a));
      return null;
   }

   @Override
   protected void a(uz var1) {
   }

   public void e(String var1) {
      this.a.a(new ie(snowman));
   }

   @Override
   public void bw() {
      super.bw();
      this.a.a(new iy());
   }

   @Override
   public void cb() {
      this.a.a(new ig(ig.a.a));
   }

   @Override
   protected void d(ow var1, float var2) {
      if (!this.b(snowman)) {
         this.i(this.bn() - snowman);
      }
   }

   @Override
   public void n() {
      this.a.a(new il(this.bk.d));
      this.q();
   }

   public void q() {
      this.bi.b(null);
      super.n();
      this.c.a(null);
   }

   public void n(float var1) {
      if (this.bS) {
         float snowman = this.bn() - snowman;
         if (snowman <= 0.0F) {
            this.i(snowman);
            if (snowman < 0.0F) {
               this.Z = this.aD / 2;
            }
         } else {
            this.aX = snowman;
            this.i(this.bn());
            this.Z = this.aD;
            this.d(ow.k, snowman);
            this.au = this.av = 10;
         }
      } else {
         this.i(snowman);
         this.bS = true;
      }
   }

   @Override
   public void a(mw var1, int var2) {
      if (snowman != null) {
         if (snowman.f) {
            super.a(snowman, snowman);
         }
      }
   }

   @Override
   public void t() {
      this.a.a(new iq(this.bA));
   }

   @Override
   public boolean cc() {
      return true;
   }

   protected void r() {
      this.a.a(new is(this, is.a.f, (int)(this.z() * 100.0F)));
   }

   public void u() {
      this.a.a(new is(this, is.a.g));
   }

   public void f(String var1) {
      this.bT = snowman;
   }

   public String w() {
      return this.bT;
   }

   public nb x() {
      return this.bJ;
   }

   @Override
   public void b(eu var1) {
      this.c.q.d().a(snowman);
   }

   @Override
   protected boolean j(double var1, double var3, double var5) {
      if (this.T) {
         return false;
      } else {
         cj snowman = new cj(snowman, snowman, snowman);
         double snowmanx = snowman - snowman.n();
         double snowmanxx = snowman - snowman.p();
         if (!this.e(snowman)) {
            int snowmanxxx = -1;
            double snowmanxxxx = 9999.0;
            if (this.e(snowman.e()) && snowmanx < snowmanxxxx) {
               snowmanxxxx = snowmanx;
               snowmanxxx = 0;
            }

            if (this.e(snowman.f()) && 1.0 - snowmanx < snowmanxxxx) {
               snowmanxxxx = 1.0 - snowmanx;
               snowmanxxx = 1;
            }

            if (this.e(snowman.c()) && snowmanxx < snowmanxxxx) {
               snowmanxxxx = snowmanxx;
               snowmanxxx = 4;
            }

            if (this.e(snowman.d()) && 1.0 - snowmanxx < snowmanxxxx) {
               snowmanxxxx = 1.0 - snowmanxx;
               snowmanxxx = 5;
            }

            float snowmanxxxxx = 0.1F;
            if (snowmanxxx == 0) {
               this.v = -snowmanxxxxx;
            }

            if (snowmanxxx == 1) {
               this.v = snowmanxxxxx;
            }

            if (snowmanxxx == 4) {
               this.x = -snowmanxxxxx;
            }

            if (snowmanxxx == 5) {
               this.x = snowmanxxxxx;
            }
         }

         return false;
      }
   }

   private boolean e(cj var1) {
      return !this.o.p(snowman).c().v() && !this.o.p(snowman.a()).c().v();
   }

   @Override
   public void d(boolean var1) {
      super.d(snowman);
      this.e = snowman ? 600 : 0;
   }

   public void a(float var1, int var2, int var3) {
      this.bD = snowman;
      this.bC = snowman;
      this.bB = snowman;
   }

   @Override
   public void a(eu var1) {
      this.c.q.d().a(snowman);
   }

   @Override
   public boolean a(int var1, String var2) {
      return snowman <= 0;
   }

   @Override
   public cj c() {
      return new cj(this.s + 0.5, this.t + 0.5, this.u + 0.5);
   }

   @Override
   public void a(String var1, float var2, float var3) {
      this.o.a(this.s, this.t, this.u, snowman, snowman, snowman, false);
   }

   @Override
   public boolean bM() {
      return true;
   }

   public boolean y() {
      return this.m != null && this.m instanceof tp && ((tp)this.m).cG();
   }

   public float z() {
      return this.bV;
   }

   @Override
   public void a(aln var1) {
      this.c.a(new aze(snowman));
   }

   @Override
   public void a(adc var1) {
      this.c.a(new ayq(snowman));
   }

   @Override
   public void a(zx var1) {
      zw snowman = snowman.b();
      if (snowman == zy.bM) {
         this.c.a(new ayo(this, snowman, true));
      }
   }

   @Override
   public void a(og var1) {
      String snowman = snowman instanceof ol ? ((ol)snowman).k() : "minecraft:container";
      if ("minecraft:chest".equals(snowman)) {
         this.c.a(new ayr(this.bi, snowman));
      } else if ("minecraft:hopper".equals(snowman)) {
         this.c.a(new aza(this.bi, snowman));
      } else if ("minecraft:furnace".equals(snowman)) {
         this.c.a(new ayz(this.bi, snowman));
      } else if ("minecraft:brewing_stand".equals(snowman)) {
         this.c.a(new ayp(this.bi, snowman));
      } else if ("minecraft:beacon".equals(snowman)) {
         this.c.a(new ayn(this.bi, snowman));
      } else if (!"minecraft:dispenser".equals(snowman) && !"minecraft:dropper".equals(snowman)) {
         this.c.a(new ayr(this.bi, snowman));
      } else {
         this.c.a(new ayv(this.bi, snowman));
      }
   }

   @Override
   public void a(tp var1, og var2) {
      this.c.a(new azb(this.bi, snowman, snowman));
   }

   @Override
   public void a(ol var1) {
      String snowman = snowman.k();
      if ("minecraft:crafting_table".equals(snowman)) {
         this.c.a(new ays(this.bi, this.o));
      } else if ("minecraft:enchanting_table".equals(snowman)) {
         this.c.a(new ayy(this.bi, this.o, snowman));
      } else if ("minecraft:anvil".equals(snowman)) {
         this.c.a(new aym(this.bi, this.o));
      }
   }

   @Override
   public void a(acy var1) {
      this.c.a(new azd(this.bi, snowman, this.o));
   }

   @Override
   public void b(pk var1) {
      this.c.j.a(snowman, cy.j);
   }

   @Override
   public void c(pk var1) {
      this.c.j.a(snowman, cy.k);
   }

   @Override
   public boolean av() {
      boolean snowman = this.b != null ? this.b.d : false;
      return snowman && !this.bw;
   }

   @Override
   public void bK() {
      super.bK();
      if (this.A()) {
         this.aZ = this.b.a;
         this.ba = this.b.b;
         this.aY = this.b.c;
         this.h = this.f;
         this.i = this.g;
         this.g = (float)(this.g + (this.z - this.g) * 0.5);
         this.f = (float)(this.f + (this.y - this.f) * 0.5);
      }
   }

   protected boolean A() {
      return this.c.ac() == this;
   }

   @Override
   public void m() {
      if (this.e > 0) {
         this.e--;
         if (this.e == 0) {
            this.d(false);
         }
      }

      if (this.d > 0) {
         this.d--;
      }

      this.bI = this.bH;
      if (this.ak) {
         if (this.c.m != null && !this.c.m.d()) {
            this.c.a(null);
         }

         if (this.bH == 0.0F) {
            this.c.W().a(bpf.a(new jy("portal.trigger"), this.V.nextFloat() * 0.4F + 0.8F));
         }

         this.bH += 0.0125F;
         if (this.bH >= 1.0F) {
            this.bH = 1.0F;
         }

         this.ak = false;
      } else if (this.a(pe.k) && this.b(pe.k).b() > 60) {
         this.bH += 0.006666667F;
         if (this.bH > 1.0F) {
            this.bH = 1.0F;
         }
      } else {
         if (this.bH > 0.0F) {
            this.bH -= 0.05F;
         }

         if (this.bH < 0.0F) {
            this.bH = 0.0F;
         }
      }

      if (this.aj > 0) {
         this.aj--;
      }

      boolean snowman = this.b.c;
      boolean snowmanx = this.b.d;
      float snowmanxx = 0.8F;
      boolean snowmanxxx = this.b.b >= snowmanxx;
      this.b.a();
      if (this.bS() && !this.au()) {
         this.b.a *= 0.2F;
         this.b.b *= 0.2F;
         this.d = 0;
      }

      this.j(this.s - this.J * 0.35, this.aR().b + 0.5, this.u + this.J * 0.35);
      this.j(this.s - this.J * 0.35, this.aR().b + 0.5, this.u - this.J * 0.35);
      this.j(this.s + this.J * 0.35, this.aR().b + 0.5, this.u - this.J * 0.35);
      this.j(this.s + this.J * 0.35, this.aR().b + 0.5, this.u + this.J * 0.35);
      boolean snowmanxxxx = this.cl().a() > 6.0F || this.bA.c;
      if (this.C && !snowmanx && !snowmanxxx && this.b.b >= snowmanxx && !this.aw() && snowmanxxxx && !this.bS() && !this.a(pe.q)) {
         if (this.d <= 0 && !this.c.t.ae.d()) {
            this.d = 7;
         } else {
            this.d(true);
         }
      }

      if (!this.aw() && this.b.b >= snowmanxx && snowmanxxxx && !this.bS() && !this.a(pe.q) && this.c.t.ae.d()) {
         this.d(true);
      }

      if (this.aw() && (this.b.b < snowmanxx || this.D || !snowmanxxxx)) {
         this.d(false);
      }

      if (this.bA.c) {
         if (this.c.c.k()) {
            if (!this.bA.b) {
               this.bA.b = true;
               this.t();
            }
         } else if (!snowman && this.b.c) {
            if (this.bm == 0) {
               this.bm = 7;
            } else {
               this.bA.b = !this.bA.b;
               this.t();
               this.bm = 0;
            }
         }
      }

      if (this.bA.b && this.A()) {
         if (this.b.d) {
            this.w = this.w - this.bA.a() * 3.0F;
         }

         if (this.b.c) {
            this.w = this.w + this.bA.a() * 3.0F;
         }
      }

      if (this.y()) {
         if (this.bU < 0) {
            this.bU++;
            if (this.bU == 0) {
               this.bV = 0.0F;
            }
         }

         if (snowman && !this.b.c) {
            this.bU = -10;
            this.r();
         } else if (!snowman && this.b.c) {
            this.bU = 0;
            this.bV = 0.0F;
         } else if (snowman) {
            this.bU++;
            if (this.bU < 10) {
               this.bV = this.bU * 0.1F;
            } else {
               this.bV = 0.8F + 2.0F / (this.bU - 9) * 0.1F;
            }
         }
      } else {
         this.bV = 0.0F;
      }

      super.m();
      if (this.C && this.bA.b && !this.c.c.k()) {
         this.bA.b = false;
         this.t();
      }
   }
}
