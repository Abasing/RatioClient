public class tr extends to {
   public tr(adm var1) {
      super(☃);
      this.a(0.9F, 1.3F);
      this.bn = afi.bw;
   }

   @Override
   public boolean a(wn var1) {
      zx ☃ = ☃.bi.h();
      if (☃ != null && ☃.b() == zy.z && this.l() >= 0) {
         if (☃.b == 1) {
            ☃.bi.a(☃.bi.c, new zx(zy.A));
            return true;
         }

         if (☃.bi.a(new zx(zy.A)) && !☃.bA.d) {
            ☃.bi.a(☃.bi.c, 1);
            return true;
         }
      }

      if (☃ != null && ☃.b() == zy.be && this.l() >= 0) {
         this.J();
         this.o.a(cy.b, this.s, this.t + this.K / 2.0F, this.u, 0.0, 0.0, 0.0);
         if (!this.o.D) {
            to ☃x = new to(this.o);
            ☃x.b(this.s, this.t, this.u, this.y, this.z);
            ☃x.i(this.bn());
            ☃x.aI = this.aI;
            if (this.l_()) {
               ☃x.a(this.aM());
            }

            this.o.d(☃x);

            for (int ☃xx = 0; ☃xx < 5; ☃xx++) {
               this.o.d(new uz(this.o, this.s, this.t + this.K, this.u, new zx(afi.Q)));
            }

            ☃.a(1, ☃);
            this.a("mob.sheep.shear", 1.0F, 1.0F);
         }

         return true;
      } else {
         return super.a(☃);
      }
   }

   public tr c(ph var1) {
      return new tr(this.o);
   }
}
