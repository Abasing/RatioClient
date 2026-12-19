public class xa extends wy {
   private pr c;

   public xa(adm var1) {
      super(☃);
   }

   public xa(adm var1, pr var2) {
      super(☃, ☃);
      this.c = ☃;
   }

   public xa(adm var1, double var2, double var4, double var6) {
      super(☃, ☃, ☃, ☃);
   }

   @Override
   protected void a(auh var1) {
      pr ☃ = this.n();
      if (☃.d != null) {
         if (☃.d == this.c) {
            return;
         }

         ☃.d.a(ow.a(this, ☃), 0.0F);
      }

      for (int ☃x = 0; ☃x < 32; ☃x++) {
         this.o.a(cy.y, this.s, this.t + this.V.nextDouble() * 2.0, this.u, this.V.nextGaussian(), 0.0, this.V.nextGaussian());
      }

      if (!this.o.D) {
         if (☃ instanceof lf) {
            lf ☃x = (lf)☃;
            if (☃x.a.a().g() && ☃x.o == this.o && !☃x.bJ()) {
               if (this.V.nextFloat() < 0.05F && this.o.Q().b("doMobSpawning")) {
                  vp ☃xx = new vp(this.o);
                  ☃xx.a(true);
                  ☃xx.b(☃.s, ☃.t, ☃.u, ☃.y, ☃.z);
                  this.o.d(☃xx);
               }

               if (☃.au()) {
                  ☃.a(null);
               }

               ☃.a(this.s, this.t, this.u);
               ☃.O = 0.0F;
               ☃.a(ow.i, 5.0F);
            }
         } else if (☃ != null) {
            ☃.a(this.s, this.t, this.u);
            ☃.O = 0.0F;
         }

         this.J();
      }
   }

   @Override
   public void t_() {
      pr ☃ = this.n();
      if (☃ != null && ☃ instanceof wn && !☃.ai()) {
         this.J();
      } else {
         super.t_();
      }
   }
}
