public class tr extends to {
   public tr(adm var1) {
      super(snowman);
      this.a(0.9F, 1.3F);
      this.bn = afi.bw;
   }

   @Override
   public boolean a(wn var1) {
      zx snowman = snowman.bi.h();
      if (snowman != null && snowman.b() == zy.z && this.l() >= 0) {
         if (snowman.b == 1) {
            snowman.bi.a(snowman.bi.c, new zx(zy.A));
            return true;
         }

         if (snowman.bi.a(new zx(zy.A)) && !snowman.bA.d) {
            snowman.bi.a(snowman.bi.c, 1);
            return true;
         }
      }

      if (snowman != null && snowman.b() == zy.be && this.l() >= 0) {
         this.J();
         this.o.a(cy.b, this.s, this.t + this.K / 2.0F, this.u, 0.0, 0.0, 0.0);
         if (!this.o.D) {
            to snowmanx = new to(this.o);
            snowmanx.b(this.s, this.t, this.u, this.y, this.z);
            snowmanx.i(this.bn());
            snowmanx.aI = this.aI;
            if (this.l_()) {
               snowmanx.a(this.aM());
            }

            this.o.d(snowmanx);

            for (int snowmanxx = 0; snowmanxx < 5; snowmanxx++) {
               this.o.d(new uz(this.o, this.s, this.t + this.K, this.u, new zx(afi.Q)));
            }

            snowman.a(1, snowman);
            this.a("mob.sheep.shear", 1.0F, 1.0F);
         }

         return true;
      } else {
         return super.a(snowman);
      }
   }

   public tr c(ph var1) {
      return new tr(this.o);
   }
}
