public class qw extends rd {
   private final ps a;
   private final float b;
   private float c;
   private boolean d;
   private int e;
   private int f;

   public qw(ps var1, float var2) {
      this.a = ☃;
      this.b = ☃;
      this.a(7);
   }

   @Override
   public void c() {
      this.c = 0.0F;
   }

   @Override
   public void d() {
      this.d = false;
      this.c = 0.0F;
   }

   @Override
   public boolean a() {
      return this.a.ai() && this.a.l != null && this.a.l instanceof wn && (this.d || this.a.bW());
   }

   @Override
   public void e() {
      wn ☃ = (wn)this.a.l;
      py ☃x = (py)this.a;
      float ☃xx = ns.g(☃.y - this.a.y) * 0.5F;
      if (☃xx > 5.0F) {
         ☃xx = 5.0F;
      }

      if (☃xx < -5.0F) {
         ☃xx = -5.0F;
      }

      this.a.y = ns.g(this.a.y + ☃xx);
      if (this.c < this.b) {
         this.c = this.c + (this.b - this.c) * 0.01F;
      }

      if (this.c > this.b) {
         this.c = this.b;
      }

      int ☃xxx = ns.c(this.a.s);
      int ☃xxxx = ns.c(this.a.t);
      int ☃xxxxx = ns.c(this.a.u);
      float ☃xxxxxx = this.c;
      if (this.d) {
         if (this.e++ > this.f) {
            this.d = false;
         }

         ☃xxxxxx += ☃xxxxxx * 1.15F * ns.a((float)this.e / this.f * (float) Math.PI);
      }

      float ☃xxxxxxx = 0.91F;
      if (this.a.C) {
         ☃xxxxxxx = this.a.o.p(new cj(ns.d((float)☃xxx), ns.d((float)☃xxxx) - 1, ns.d((float)☃xxxxx))).c().L * 0.91F;
      }

      float ☃xxxxxxxx = 0.16277136F / (☃xxxxxxx * ☃xxxxxxx * ☃xxxxxxx);
      float ☃xxxxxxxxx = ns.a(☃x.y * (float) Math.PI / 180.0F);
      float ☃xxxxxxxxxx = ns.b(☃x.y * (float) Math.PI / 180.0F);
      float ☃xxxxxxxxxxx = ☃x.bI() * ☃xxxxxxxx;
      float ☃xxxxxxxxxxxx = Math.max(☃xxxxxx, 1.0F);
      ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx / ☃xxxxxxxxxxxx;
      float ☃xxxxxxxxxxxxx = ☃xxxxxx * ☃xxxxxxxxxxxx;
      float ☃xxxxxxxxxxxxxx = -(☃xxxxxxxxxxxxx * ☃xxxxxxxxx);
      float ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx * ☃xxxxxxxxxx;
      if (ns.e(☃xxxxxxxxxxxxxx) > ns.e(☃xxxxxxxxxxxxxxx)) {
         if (☃xxxxxxxxxxxxxx < 0.0F) {
            ☃xxxxxxxxxxxxxx -= this.a.J / 2.0F;
         }

         if (☃xxxxxxxxxxxxxx > 0.0F) {
            ☃xxxxxxxxxxxxxx += this.a.J / 2.0F;
         }

         ☃xxxxxxxxxxxxxxx = 0.0F;
      } else {
         ☃xxxxxxxxxxxxxx = 0.0F;
         if (☃xxxxxxxxxxxxxxx < 0.0F) {
            ☃xxxxxxxxxxxxxxx -= this.a.J / 2.0F;
         }

         if (☃xxxxxxxxxxxxxxx > 0.0F) {
            ☃xxxxxxxxxxxxxxx += this.a.J / 2.0F;
         }
      }

      int ☃xxxxxxxxxxxxxxxx = ns.c(this.a.s + ☃xxxxxxxxxxxxxx);
      int ☃xxxxxxxxxxxxxxxxx = ns.c(this.a.u + ☃xxxxxxxxxxxxxxx);
      int ☃xxxxxxxxxxxxxxxxxx = ns.d(this.a.J + 1.0F);
      int ☃xxxxxxxxxxxxxxxxxxx = ns.d(this.a.K + ☃.K + 1.0F);
      int ☃xxxxxxxxxxxxxxxxxxxx = ns.d(this.a.J + 1.0F);
      if (☃xxx != ☃xxxxxxxxxxxxxxxx || ☃xxxxx != ☃xxxxxxxxxxxxxxxxx) {
         afh ☃xxxxxxxxxxxxxxxxxxxxx = this.a.o.p(new cj(☃xxx, ☃xxxx, ☃xxxxx)).c();
         boolean ☃xxxxxxxxxxxxxxxxxxxxxx = !this.a(☃xxxxxxxxxxxxxxxxxxxxx)
            && (☃xxxxxxxxxxxxxxxxxxxxx.t() != arm.a || !this.a(this.a.o.p(new cj(☃xxx, ☃xxxx - 1, ☃xxxxx)).c()));
         if (☃xxxxxxxxxxxxxxxxxxxxxx
            && 0
               == ata.a(
                  this.a.o,
                  this.a,
                  ☃xxxxxxxxxxxxxxxx,
                  ☃xxxx,
                  ☃xxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxxxx,
                  false,
                  false,
                  true
               )
            && 1 == ata.a(this.a.o, this.a, ☃xxx, ☃xxxx + 1, ☃xxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, false, false, true)
            && 1
               == ata.a(
                  this.a.o,
                  this.a,
                  ☃xxxxxxxxxxxxxxxx,
                  ☃xxxx + 1,
                  ☃xxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxxxx,
                  false,
                  false,
                  true
               )) {
            ☃x.r().a();
         }
      }

      if (!☃.bA.d && this.c >= this.b * 0.5F && this.a.bc().nextFloat() < 0.006F && !this.d) {
         zx ☃xxxxxxxxxxxxxxxxxxxxx = ☃.bA();
         if (☃xxxxxxxxxxxxxxxxxxxxx != null && ☃xxxxxxxxxxxxxxxxxxxxx.b() == zy.bY) {
            ☃xxxxxxxxxxxxxxxxxxxxx.a(1, ☃);
            if (☃xxxxxxxxxxxxxxxxxxxxx.b == 0) {
               zx ☃xxxxxxxxxxxxxxxxxxxxxx = new zx(zy.aR);
               ☃xxxxxxxxxxxxxxxxxxxxxx.d(☃xxxxxxxxxxxxxxxxxxxxx.o());
               ☃.bi.a[☃.bi.c] = ☃xxxxxxxxxxxxxxxxxxxxxx;
            }
         }
      }

      this.a.g(0.0F, ☃xxxxxx);
   }

   private boolean a(afh var1) {
      return ☃ instanceof aju || ☃ instanceof ahh;
   }

   public boolean f() {
      return this.d;
   }

   public void g() {
      this.d = true;
      this.e = 0;
      this.f = this.a.bc().nextInt(841) + 140;
   }

   public boolean h() {
      return !this.f() && this.c > this.b * 0.3F;
   }
}
