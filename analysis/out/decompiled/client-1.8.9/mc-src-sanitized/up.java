public class up extends un {
   public up(adm var1) {
      super(snowman);
   }

   public up(adm var1, cj var2) {
      super(snowman, snowman);
      this.b(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5);
      float snowman = 0.125F;
      float snowmanx = 0.1875F;
      float snowmanxx = 0.25F;
      this.a(new aug(this.s - 0.1875, this.t - 0.25 + 0.125, this.u - 0.1875, this.s + 0.1875, this.t + 0.25 + 0.125, this.u + 0.1875));
   }

   @Override
   protected void h() {
      super.h();
   }

   @Override
   public void a(cq var1) {
   }

   @Override
   public int l() {
      return 9;
   }

   @Override
   public int m() {
      return 9;
   }

   @Override
   public float aS() {
      return -0.0625F;
   }

   @Override
   public boolean a(double var1) {
      return snowman < 1024.0;
   }

   @Override
   public void b(pk var1) {
   }

   @Override
   public boolean d(dn var1) {
      return false;
   }

   @Override
   public void b(dn var1) {
   }

   @Override
   public void a(dn var1) {
   }

   @Override
   public boolean e(wn var1) {
      zx snowman = snowman.bA();
      boolean snowmanx = false;
      if (snowman != null && snowman.b() == zy.cn && !this.o.D) {
         double snowmanxx = 7.0;

         for (ps snowmanxxx : this.o.a(ps.class, new aug(this.s - snowmanxx, this.t - snowmanxx, this.u - snowmanxx, this.s + snowmanxx, this.t + snowmanxx, this.u + snowmanxx))) {
            if (snowmanxxx.cc() && snowmanxxx.cd() == snowman) {
               snowmanxxx.a(this, true);
               snowmanx = true;
            }
         }
      }

      if (!this.o.D && !snowmanx) {
         this.J();
         if (snowman.bA.d) {
            double snowmanxx = 7.0;

            for (ps snowmanxxxx : this.o.a(ps.class, new aug(this.s - snowmanxx, this.t - snowmanxx, this.u - snowmanxx, this.s + snowmanxx, this.t + snowmanxx, this.u + snowmanxx))) {
               if (snowmanxxxx.cc() && snowmanxxxx.cd() == this) {
                  snowmanxxxx.a(true, false);
               }
            }
         }
      }

      return true;
   }

   @Override
   public boolean j() {
      return this.o.p(this.a).c() instanceof agt;
   }

   public static up a(adm var0, cj var1) {
      up snowman = new up(snowman, snowman);
      snowman.n = true;
      snowman.d(snowman);
      return snowman;
   }

   public static up b(adm var0, cj var1) {
      int snowman = snowman.n();
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p();

      for (up snowmanxxx : snowman.a(up.class, new aug(snowman - 1.0, snowmanx - 1.0, snowmanxx - 1.0, snowman + 1.0, snowmanx + 1.0, snowmanxx + 1.0))) {
         if (snowmanxxx.n().equals(snowman)) {
            return snowmanxxx;
         }
      }

      return null;
   }
}
