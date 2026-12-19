import java.util.List;

public class uv extends uu {
   private int b;
   public long a;
   private int c;

   public uv(adm var1, double var2, double var4, double var6) {
      super(☃);
      this.b(☃, ☃, ☃, 0.0F, 0.0F);
      this.b = 2;
      this.a = this.V.nextLong();
      this.c = this.V.nextInt(3) + 1;
      cj ☃ = new cj(this);
      if (!☃.D && ☃.Q().b("doFireTick") && (☃.aa() == oj.c || ☃.aa() == oj.d) && ☃.a(☃, 10)) {
         if (☃.p(☃).c().t() == arm.a && afi.ab.d(☃, ☃)) {
            ☃.a(☃, afi.ab.Q());
         }

         for (int ☃x = 0; ☃x < 4; ☃x++) {
            cj ☃xx = ☃.a(this.V.nextInt(3) - 1, this.V.nextInt(3) - 1, this.V.nextInt(3) - 1);
            if (☃.p(☃xx).c().t() == arm.a && afi.ab.d(☃, ☃xx)) {
               ☃.a(☃xx, afi.ab.Q());
            }
         }
      }
   }

   @Override
   public void t_() {
      super.t_();
      if (this.b == 2) {
         this.o.a(this.s, this.t, this.u, "ambient.weather.thunder", 10000.0F, 0.8F + this.V.nextFloat() * 0.2F);
         this.o.a(this.s, this.t, this.u, "random.explode", 2.0F, 0.5F + this.V.nextFloat() * 0.2F);
      }

      this.b--;
      if (this.b < 0) {
         if (this.c == 0) {
            this.J();
         } else if (this.b < -this.V.nextInt(10)) {
            this.c--;
            this.b = 1;
            this.a = this.V.nextLong();
            cj ☃ = new cj(this);
            if (!this.o.D && this.o.Q().b("doFireTick") && this.o.a(☃, 10) && this.o.p(☃).c().t() == arm.a && afi.ab.d(this.o, ☃)) {
               this.o.a(☃, afi.ab.Q());
            }
         }
      }

      if (this.b >= 0) {
         if (this.o.D) {
            this.o.d(2);
         } else {
            double ☃ = 3.0;
            List<pk> ☃x = this.o.b(this, new aug(this.s - ☃, this.t - ☃, this.u - ☃, this.s + ☃, this.t + 6.0 + ☃, this.u + ☃));

            for (int ☃xx = 0; ☃xx < ☃x.size(); ☃xx++) {
               pk ☃xxx = ☃x.get(☃xx);
               ☃xxx.a(this);
            }
         }
      }
   }

   @Override
   protected void h() {
   }

   @Override
   protected void a(dn var1) {
   }

   @Override
   protected void b(dn var1) {
   }
}
