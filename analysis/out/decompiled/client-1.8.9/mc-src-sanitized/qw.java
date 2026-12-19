public class qw extends rd {
   private final ps a;
   private final float b;
   private float c;
   private boolean d;
   private int e;
   private int f;

   public qw(ps var1, float var2) {
      this.a = snowman;
      this.b = snowman;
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
      wn snowman = (wn)this.a.l;
      py snowmanx = (py)this.a;
      float snowmanxx = ns.g(snowman.y - this.a.y) * 0.5F;
      if (snowmanxx > 5.0F) {
         snowmanxx = 5.0F;
      }

      if (snowmanxx < -5.0F) {
         snowmanxx = -5.0F;
      }

      this.a.y = ns.g(this.a.y + snowmanxx);
      if (this.c < this.b) {
         this.c = this.c + (this.b - this.c) * 0.01F;
      }

      if (this.c > this.b) {
         this.c = this.b;
      }

      int snowmanxxx = ns.c(this.a.s);
      int snowmanxxxx = ns.c(this.a.t);
      int snowmanxxxxx = ns.c(this.a.u);
      float snowmanxxxxxx = this.c;
      if (this.d) {
         if (this.e++ > this.f) {
            this.d = false;
         }

         snowmanxxxxxx += snowmanxxxxxx * 1.15F * ns.a((float)this.e / this.f * (float) Math.PI);
      }

      float snowmanxxxxxxx = 0.91F;
      if (this.a.C) {
         snowmanxxxxxxx = this.a.o.p(new cj(ns.d((float)snowmanxxx), ns.d((float)snowmanxxxx) - 1, ns.d((float)snowmanxxxxx))).c().L * 0.91F;
      }

      float snowmanxxxxxxxx = 0.16277136F / (snowmanxxxxxxx * snowmanxxxxxxx * snowmanxxxxxxx);
      float snowmanxxxxxxxxx = ns.a(snowmanx.y * (float) Math.PI / 180.0F);
      float snowmanxxxxxxxxxx = ns.b(snowmanx.y * (float) Math.PI / 180.0F);
      float snowmanxxxxxxxxxxx = snowmanx.bI() * snowmanxxxxxxxx;
      float snowmanxxxxxxxxxxxx = Math.max(snowmanxxxxxx, 1.0F);
      snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx / snowmanxxxxxxxxxxxx;
      float snowmanxxxxxxxxxxxxx = snowmanxxxxxx * snowmanxxxxxxxxxxxx;
      float snowmanxxxxxxxxxxxxxx = -(snowmanxxxxxxxxxxxxx * snowmanxxxxxxxxx);
      float snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx * snowmanxxxxxxxxxx;
      if (ns.e(snowmanxxxxxxxxxxxxxx) > ns.e(snowmanxxxxxxxxxxxxxxx)) {
         if (snowmanxxxxxxxxxxxxxx < 0.0F) {
            snowmanxxxxxxxxxxxxxx -= this.a.J / 2.0F;
         }

         if (snowmanxxxxxxxxxxxxxx > 0.0F) {
            snowmanxxxxxxxxxxxxxx += this.a.J / 2.0F;
         }

         snowmanxxxxxxxxxxxxxxx = 0.0F;
      } else {
         snowmanxxxxxxxxxxxxxx = 0.0F;
         if (snowmanxxxxxxxxxxxxxxx < 0.0F) {
            snowmanxxxxxxxxxxxxxxx -= this.a.J / 2.0F;
         }

         if (snowmanxxxxxxxxxxxxxxx > 0.0F) {
            snowmanxxxxxxxxxxxxxxx += this.a.J / 2.0F;
         }
      }

      int snowmanxxxxxxxxxxxxxxxx = ns.c(this.a.s + snowmanxxxxxxxxxxxxxx);
      int snowmanxxxxxxxxxxxxxxxxx = ns.c(this.a.u + snowmanxxxxxxxxxxxxxxx);
      int snowmanxxxxxxxxxxxxxxxxxx = ns.d(this.a.J + 1.0F);
      int snowmanxxxxxxxxxxxxxxxxxxx = ns.d(this.a.K + snowman.K + 1.0F);
      int snowmanxxxxxxxxxxxxxxxxxxxx = ns.d(this.a.J + 1.0F);
      if (snowmanxxx != snowmanxxxxxxxxxxxxxxxx || snowmanxxxxx != snowmanxxxxxxxxxxxxxxxxx) {
         afh snowmanxxxxxxxxxxxxxxxxxxxxx = this.a.o.p(new cj(snowmanxxx, snowmanxxxx, snowmanxxxxx)).c();
         boolean snowmanxxxxxxxxxxxxxxxxxxxxxx = !this.a(snowmanxxxxxxxxxxxxxxxxxxxxx)
            && (snowmanxxxxxxxxxxxxxxxxxxxxx.t() != arm.a || !this.a(this.a.o.p(new cj(snowmanxxx, snowmanxxxx - 1, snowmanxxxxx)).c()));
         if (snowmanxxxxxxxxxxxxxxxxxxxxxx
            && 0
               == ata.a(
                  this.a.o,
                  this.a,
                  snowmanxxxxxxxxxxxxxxxx,
                  snowmanxxxx,
                  snowmanxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxxxx,
                  false,
                  false,
                  true
               )
            && 1 == ata.a(this.a.o, this.a, snowmanxxx, snowmanxxxx + 1, snowmanxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, false, false, true)
            && 1
               == ata.a(
                  this.a.o,
                  this.a,
                  snowmanxxxxxxxxxxxxxxxx,
                  snowmanxxxx + 1,
                  snowmanxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxxxx,
                  false,
                  false,
                  true
               )) {
            snowmanx.r().a();
         }
      }

      if (!snowman.bA.d && this.c >= this.b * 0.5F && this.a.bc().nextFloat() < 0.006F && !this.d) {
         zx snowmanxxxxxxxxxxxxxxxxxxxxx = snowman.bA();
         if (snowmanxxxxxxxxxxxxxxxxxxxxx != null && snowmanxxxxxxxxxxxxxxxxxxxxx.b() == zy.bY) {
            snowmanxxxxxxxxxxxxxxxxxxxxx.a(1, snowman);
            if (snowmanxxxxxxxxxxxxxxxxxxxxx.b == 0) {
               zx snowmanxxxxxxxxxxxxxxxxxxxxxx = new zx(zy.aR);
               snowmanxxxxxxxxxxxxxxxxxxxxxx.d(snowmanxxxxxxxxxxxxxxxxxxxxx.o());
               snowman.bi.a[snowman.bi.c] = snowmanxxxxxxxxxxxxxxxxxxxxxx;
            }
         }
      }

      this.a.g(0.0F, snowmanxxxxxx);
   }

   private boolean a(afh var1) {
      return snowman instanceof aju || snowman instanceof ahh;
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
