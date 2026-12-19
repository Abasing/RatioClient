public class ve extends va {
   private int c;
   public double a;
   public double b;

   public ve(adm var1) {
      super(snowman);
   }

   public ve(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   public va.a s() {
      return va.a.c;
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, new Byte((byte)0));
   }

   @Override
   public void t_() {
      super.t_();
      if (this.c > 0) {
         this.c--;
      }

      if (this.c <= 0) {
         this.a = this.b = 0.0;
      }

      this.i(this.c > 0);
      if (this.j() && this.V.nextInt(4) == 0) {
         this.o.a(cy.m, this.s, this.t + 0.8, this.u, 0.0, 0.0, 0.0);
      }
   }

   @Override
   protected double m() {
      return 0.2;
   }

   @Override
   public void a(ow var1) {
      super.a(snowman);
      if (!snowman.c() && this.o.Q().b("doEntityDrops")) {
         this.a(new zx(afi.al, 1), 0.0F);
      }
   }

   @Override
   protected void a(cj var1, alz var2) {
      super.a(snowman, snowman);
      double snowman = this.a * this.a + this.b * this.b;
      if (snowman > 1.0E-4 && this.v * this.v + this.x * this.x > 0.001) {
         snowman = ns.a(snowman);
         this.a /= snowman;
         this.b /= snowman;
         if (this.a * this.v + this.b * this.x < 0.0) {
            this.a = 0.0;
            this.b = 0.0;
         } else {
            double snowmanx = snowman / this.m();
            this.a *= snowmanx;
            this.b *= snowmanx;
         }
      }
   }

   @Override
   protected void o() {
      double snowman = this.a * this.a + this.b * this.b;
      if (snowman > 1.0E-4) {
         snowman = ns.a(snowman);
         this.a /= snowman;
         this.b /= snowman;
         double snowmanx = 1.0;
         this.v *= 0.8F;
         this.w *= 0.0;
         this.x *= 0.8F;
         this.v = this.v + this.a * snowmanx;
         this.x = this.x + this.b * snowmanx;
      } else {
         this.v *= 0.98F;
         this.w *= 0.0;
         this.x *= 0.98F;
      }

      super.o();
   }

   @Override
   public boolean e(wn var1) {
      zx snowman = snowman.bi.h();
      if (snowman != null && snowman.b() == zy.h) {
         if (!snowman.bA.d && --snowman.b == 0) {
            snowman.bi.a(snowman.bi.c, null);
         }

         this.c += 3600;
      }

      this.a = this.s - snowman.s;
      this.b = this.u - snowman.u;
      return true;
   }

   @Override
   protected void b(dn var1) {
      super.b(snowman);
      snowman.a("PushX", this.a);
      snowman.a("PushZ", this.b);
      snowman.a("Fuel", (short)this.c);
   }

   @Override
   protected void a(dn var1) {
      super.a(snowman);
      this.a = snowman.i("PushX");
      this.b = snowman.i("PushZ");
      this.c = snowman.e("Fuel");
   }

   protected boolean j() {
      return (this.ac.a(16) & 1) != 0;
   }

   protected void i(boolean var1) {
      if (snowman) {
         this.ac.b(16, (byte)(this.ac.a(16) | 1));
      } else {
         this.ac.b(16, (byte)(this.ac.a(16) & -2));
      }
   }

   @Override
   public alz u() {
      return (this.j() ? afi.am : afi.al).Q().a(ahb.a, cq.c);
   }
}
