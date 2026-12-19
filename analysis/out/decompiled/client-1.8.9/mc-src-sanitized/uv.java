import java.util.List;

public class uv extends uu {
   private int b;
   public long a;
   private int c;

   public uv(adm var1, double var2, double var4, double var6) {
      super(snowman);
      this.b(snowman, snowman, snowman, 0.0F, 0.0F);
      this.b = 2;
      this.a = this.V.nextLong();
      this.c = this.V.nextInt(3) + 1;
      cj snowman = new cj(this);
      if (!snowman.D && snowman.Q().b("doFireTick") && (snowman.aa() == oj.c || snowman.aa() == oj.d) && snowman.a(snowman, 10)) {
         if (snowman.p(snowman).c().t() == arm.a && afi.ab.d(snowman, snowman)) {
            snowman.a(snowman, afi.ab.Q());
         }

         for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
            cj snowmanxx = snowman.a(this.V.nextInt(3) - 1, this.V.nextInt(3) - 1, this.V.nextInt(3) - 1);
            if (snowman.p(snowmanxx).c().t() == arm.a && afi.ab.d(snowman, snowmanxx)) {
               snowman.a(snowmanxx, afi.ab.Q());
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
            cj snowman = new cj(this);
            if (!this.o.D && this.o.Q().b("doFireTick") && this.o.a(snowman, 10) && this.o.p(snowman).c().t() == arm.a && afi.ab.d(this.o, snowman)) {
               this.o.a(snowman, afi.ab.Q());
            }
         }
      }

      if (this.b >= 0) {
         if (this.o.D) {
            this.o.d(2);
         } else {
            double snowman = 3.0;
            List<pk> snowmanx = this.o.b(this, new aug(this.s - snowman, this.t - snowman, this.u - snowman, this.s + snowman, this.t + 6.0 + snowman, this.u + snowman));

            for (int snowmanxx = 0; snowmanxx < snowmanx.size(); snowmanxx++) {
               pk snowmanxxx = snowmanx.get(snowmanxx);
               snowmanxxx.a(this);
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
