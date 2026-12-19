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
      super(☃, ☃.e());
      this.a = ☃;
      this.bJ = ☃;
      this.c = ☃;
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
      super.a(☃);
      if (☃ instanceof va) {
         this.c.W().a(new bpe(this, (va)☃));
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
      boolean ☃ = this.aw();
      if (☃ != this.bQ) {
         if (☃) {
            this.a.a(new is(this, is.a.d));
         } else {
            this.a.a(new is(this, is.a.e));
         }

         this.bQ = ☃;
      }

      boolean ☃x = this.av();
      if (☃x != this.bP) {
         if (☃x) {
            this.a.a(new is(this, is.a.a));
         } else {
            this.a.a(new is(this, is.a.b));
         }

         this.bP = ☃x;
      }

      if (this.A()) {
         double ☃xx = this.s - this.bK;
         double ☃xxx = this.aR().b - this.bL;
         double ☃xxxx = this.u - this.bM;
         double ☃xxxxx = this.y - this.bN;
         double ☃xxxxxx = this.z - this.bO;
         boolean ☃xxxxxxx = ☃xx * ☃xx + ☃xxx * ☃xxx + ☃xxxx * ☃xxxx > 9.0E-4 || this.bR >= 20;
         boolean ☃xxxxxxxx = ☃xxxxx != 0.0 || ☃xxxxxx != 0.0;
         if (this.m == null) {
            if (☃xxxxxxx && ☃xxxxxxxx) {
               this.a.a(new ip.b(this.s, this.aR().b, this.u, this.y, this.z, this.C));
            } else if (☃xxxxxxx) {
               this.a.a(new ip.a(this.s, this.aR().b, this.u, this.C));
            } else if (☃xxxxxxxx) {
               this.a.a(new ip.c(this.y, this.z, this.C));
            } else {
               this.a.a(new ip(this.C));
            }
         } else {
            this.a.a(new ip.b(this.v, -999.0, this.x, this.y, this.z, this.C));
            ☃xxxxxxx = false;
         }

         this.bR++;
         if (☃xxxxxxx) {
            this.bK = this.s;
            this.bL = this.aR().b;
            this.bM = this.u;
            this.bR = 0;
         }

         if (☃xxxxxxxx) {
            this.bN = this.y;
            this.bO = this.z;
         }
      }
   }

   @Override
   public uz a(boolean var1) {
      ir.a ☃ = ☃ ? ir.a.d : ir.a.e;
      this.a.a(new ir(☃, cj.a, cq.a));
      return null;
   }

   @Override
   protected void a(uz var1) {
   }

   public void e(String var1) {
      this.a.a(new ie(☃));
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
      if (!this.b(☃)) {
         this.i(this.bn() - ☃);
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
         float ☃ = this.bn() - ☃;
         if (☃ <= 0.0F) {
            this.i(☃);
            if (☃ < 0.0F) {
               this.Z = this.aD / 2;
            }
         } else {
            this.aX = ☃;
            this.i(this.bn());
            this.Z = this.aD;
            this.d(ow.k, ☃);
            this.au = this.av = 10;
         }
      } else {
         this.i(☃);
         this.bS = true;
      }
   }

   @Override
   public void a(mw var1, int var2) {
      if (☃ != null) {
         if (☃.f) {
            super.a(☃, ☃);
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
      this.bT = ☃;
   }

   public String w() {
      return this.bT;
   }

   public nb x() {
      return this.bJ;
   }

   @Override
   public void b(eu var1) {
      this.c.q.d().a(☃);
   }

   @Override
   protected boolean j(double var1, double var3, double var5) {
      if (this.T) {
         return false;
      } else {
         cj ☃ = new cj(☃, ☃, ☃);
         double ☃x = ☃ - ☃.n();
         double ☃xx = ☃ - ☃.p();
         if (!this.e(☃)) {
            int ☃xxx = -1;
            double ☃xxxx = 9999.0;
            if (this.e(☃.e()) && ☃x < ☃xxxx) {
               ☃xxxx = ☃x;
               ☃xxx = 0;
            }

            if (this.e(☃.f()) && 1.0 - ☃x < ☃xxxx) {
               ☃xxxx = 1.0 - ☃x;
               ☃xxx = 1;
            }

            if (this.e(☃.c()) && ☃xx < ☃xxxx) {
               ☃xxxx = ☃xx;
               ☃xxx = 4;
            }

            if (this.e(☃.d()) && 1.0 - ☃xx < ☃xxxx) {
               ☃xxxx = 1.0 - ☃xx;
               ☃xxx = 5;
            }

            float ☃xxxxx = 0.1F;
            if (☃xxx == 0) {
               this.v = -☃xxxxx;
            }

            if (☃xxx == 1) {
               this.v = ☃xxxxx;
            }

            if (☃xxx == 4) {
               this.x = -☃xxxxx;
            }

            if (☃xxx == 5) {
               this.x = ☃xxxxx;
            }
         }

         return false;
      }
   }

   private boolean e(cj var1) {
      return !this.o.p(☃).c().v() && !this.o.p(☃.a()).c().v();
   }

   @Override
   public void d(boolean var1) {
      super.d(☃);
      this.e = ☃ ? 600 : 0;
   }

   public void a(float var1, int var2, int var3) {
      this.bD = ☃;
      this.bC = ☃;
      this.bB = ☃;
   }

   @Override
   public void a(eu var1) {
      this.c.q.d().a(☃);
   }

   @Override
   public boolean a(int var1, String var2) {
      return ☃ <= 0;
   }

   @Override
   public cj c() {
      return new cj(this.s + 0.5, this.t + 0.5, this.u + 0.5);
   }

   @Override
   public void a(String var1, float var2, float var3) {
      this.o.a(this.s, this.t, this.u, ☃, ☃, ☃, false);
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
      this.c.a(new aze(☃));
   }

   @Override
   public void a(adc var1) {
      this.c.a(new ayq(☃));
   }

   @Override
   public void a(zx var1) {
      zw ☃ = ☃.b();
      if (☃ == zy.bM) {
         this.c.a(new ayo(this, ☃, true));
      }
   }

   @Override
   public void a(og var1) {
      String ☃ = ☃ instanceof ol ? ((ol)☃).k() : "minecraft:container";
      if ("minecraft:chest".equals(☃)) {
         this.c.a(new ayr(this.bi, ☃));
      } else if ("minecraft:hopper".equals(☃)) {
         this.c.a(new aza(this.bi, ☃));
      } else if ("minecraft:furnace".equals(☃)) {
         this.c.a(new ayz(this.bi, ☃));
      } else if ("minecraft:brewing_stand".equals(☃)) {
         this.c.a(new ayp(this.bi, ☃));
      } else if ("minecraft:beacon".equals(☃)) {
         this.c.a(new ayn(this.bi, ☃));
      } else if (!"minecraft:dispenser".equals(☃) && !"minecraft:dropper".equals(☃)) {
         this.c.a(new ayr(this.bi, ☃));
      } else {
         this.c.a(new ayv(this.bi, ☃));
      }
   }

   @Override
   public void a(tp var1, og var2) {
      this.c.a(new azb(this.bi, ☃, ☃));
   }

   @Override
   public void a(ol var1) {
      String ☃ = ☃.k();
      if ("minecraft:crafting_table".equals(☃)) {
         this.c.a(new ays(this.bi, this.o));
      } else if ("minecraft:enchanting_table".equals(☃)) {
         this.c.a(new ayy(this.bi, this.o, ☃));
      } else if ("minecraft:anvil".equals(☃)) {
         this.c.a(new aym(this.bi, this.o));
      }
   }

   @Override
   public void a(acy var1) {
      this.c.a(new azd(this.bi, ☃, this.o));
   }

   @Override
   public void b(pk var1) {
      this.c.j.a(☃, cy.j);
   }

   @Override
   public void c(pk var1) {
      this.c.j.a(☃, cy.k);
   }

   @Override
   public boolean av() {
      boolean ☃ = this.b != null ? this.b.d : false;
      return ☃ && !this.bw;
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

      boolean ☃ = this.b.c;
      boolean ☃x = this.b.d;
      float ☃xx = 0.8F;
      boolean ☃xxx = this.b.b >= ☃xx;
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
      boolean ☃xxxx = this.cl().a() > 6.0F || this.bA.c;
      if (this.C && !☃x && !☃xxx && this.b.b >= ☃xx && !this.aw() && ☃xxxx && !this.bS() && !this.a(pe.q)) {
         if (this.d <= 0 && !this.c.t.ae.d()) {
            this.d = 7;
         } else {
            this.d(true);
         }
      }

      if (!this.aw() && this.b.b >= ☃xx && ☃xxxx && !this.bS() && !this.a(pe.q) && this.c.t.ae.d()) {
         this.d(true);
      }

      if (this.aw() && (this.b.b < ☃xx || this.D || !☃xxxx)) {
         this.d(false);
      }

      if (this.bA.c) {
         if (this.c.c.k()) {
            if (!this.bA.b) {
               this.bA.b = true;
               this.t();
            }
         } else if (!☃ && this.b.c) {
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

         if (☃ && !this.b.c) {
            this.bU = -10;
            this.r();
         } else if (!☃ && this.b.c) {
            this.bU = 0;
            this.bV = 0.0F;
         } else if (☃) {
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
