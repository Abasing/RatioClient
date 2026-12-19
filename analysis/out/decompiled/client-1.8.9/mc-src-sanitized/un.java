import org.apache.commons.lang3.Validate;

public abstract class un extends pk {
   private int c;
   protected cj a;
   public cq b;

   public un(adm var1) {
      super(snowman);
      this.a(0.5F, 0.5F);
   }

   public un(adm var1, cj var2) {
      this(snowman);
      this.a = snowman;
   }

   @Override
   protected void h() {
   }

   protected void a(cq var1) {
      Validate.notNull(snowman);
      Validate.isTrue(snowman.k().c());
      this.b = snowman;
      this.A = this.y = this.b.b() * 90;
      this.o();
   }

   private void o() {
      if (this.b != null) {
         double snowman = this.a.n() + 0.5;
         double snowmanx = this.a.o() + 0.5;
         double snowmanxx = this.a.p() + 0.5;
         double snowmanxxx = 0.46875;
         double snowmanxxxx = this.a(this.l());
         double snowmanxxxxx = this.a(this.m());
         snowman -= this.b.g() * 0.46875;
         snowmanxx -= this.b.i() * 0.46875;
         snowmanx += snowmanxxxxx;
         cq snowmanxxxxxx = this.b.f();
         snowman += snowmanxxxx * snowmanxxxxxx.g();
         snowmanxx += snowmanxxxx * snowmanxxxxxx.i();
         this.s = snowman;
         this.t = snowmanx;
         this.u = snowmanxx;
         double snowmanxxxxxxx = this.l();
         double snowmanxxxxxxxx = this.m();
         double snowmanxxxxxxxxx = this.l();
         if (this.b.k() == cq.a.c) {
            snowmanxxxxxxxxx = 1.0;
         } else {
            snowmanxxxxxxx = 1.0;
         }

         snowmanxxxxxxx /= 32.0;
         snowmanxxxxxxxx /= 32.0;
         snowmanxxxxxxxxx /= 32.0;
         this.a(new aug(snowman - snowmanxxxxxxx, snowmanx - snowmanxxxxxxxx, snowmanxx - snowmanxxxxxxxxx, snowman + snowmanxxxxxxx, snowmanx + snowmanxxxxxxxx, snowmanxx + snowmanxxxxxxxxx));
      }
   }

   private double a(int var1) {
      return snowman % 32 == 0 ? 0.5 : 0.0;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      if (this.c++ == 100 && !this.o.D) {
         this.c = 0;
         if (!this.I && !this.j()) {
            this.J();
            this.b(null);
         }
      }
   }

   public boolean j() {
      if (!this.o.a(this, this.aR()).isEmpty()) {
         return false;
      } else {
         int snowman = Math.max(1, this.l() / 16);
         int snowmanx = Math.max(1, this.m() / 16);
         cj snowmanxx = this.a.a(this.b.d());
         cq snowmanxxx = this.b.f();

         for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
            for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanx; snowmanxxxxx++) {
               cj snowmanxxxxxx = snowmanxx.a(snowmanxxx, snowmanxxxx).b(snowmanxxxxx);
               afh snowmanxxxxxxx = this.o.p(snowmanxxxxxx).c();
               if (!snowmanxxxxxxx.t().a() && !agd.d(snowmanxxxxxxx)) {
                  return false;
               }
            }
         }

         for (pk snowmanxxxx : this.o.b(this, this.aR())) {
            if (snowmanxxxx instanceof un) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public boolean ad() {
      return true;
   }

   @Override
   public boolean l(pk var1) {
      return snowman instanceof wn ? this.a(ow.a((wn)snowman), 0.0F) : false;
   }

   @Override
   public cq aP() {
      return this.b;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         if (!this.I && !this.o.D) {
            this.J();
            this.ac();
            this.b(snowman.j());
         }

         return true;
      }
   }

   @Override
   public void d(double var1, double var3, double var5) {
      if (!this.o.D && !this.I && snowman * snowman + snowman * snowman + snowman * snowman > 0.0) {
         this.J();
         this.b(null);
      }
   }

   @Override
   public void g(double var1, double var3, double var5) {
      if (!this.o.D && !this.I && snowman * snowman + snowman * snowman + snowman * snowman > 0.0) {
         this.J();
         this.b(null);
      }
   }

   @Override
   public void b(dn var1) {
      snowman.a("Facing", (byte)this.b.b());
      snowman.a("TileX", this.n().n());
      snowman.a("TileY", this.n().o());
      snowman.a("TileZ", this.n().p());
   }

   @Override
   public void a(dn var1) {
      this.a = new cj(snowman.f("TileX"), snowman.f("TileY"), snowman.f("TileZ"));
      cq snowman;
      if (snowman.b("Direction", 99)) {
         snowman = cq.b(snowman.d("Direction"));
         this.a = this.a.a(snowman);
      } else if (snowman.b("Facing", 99)) {
         snowman = cq.b(snowman.d("Facing"));
      } else {
         snowman = cq.b(snowman.d("Dir"));
      }

      this.a(snowman);
   }

   public abstract int l();

   public abstract int m();

   public abstract void b(pk var1);

   @Override
   protected boolean af() {
      return false;
   }

   @Override
   public void b(double var1, double var3, double var5) {
      this.s = snowman;
      this.t = snowman;
      this.u = snowman;
      cj snowman = this.a;
      this.a = new cj(snowman, snowman, snowman);
      if (!this.a.equals(snowman)) {
         this.o();
         this.ai = true;
      }
   }

   public cj n() {
      return this.a;
   }
}
