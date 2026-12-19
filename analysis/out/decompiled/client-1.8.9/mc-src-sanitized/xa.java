public class xa extends wy {
   private pr c;

   public xa(adm var1) {
      super(snowman);
   }

   public xa(adm var1, pr var2) {
      super(snowman, snowman);
      this.c = snowman;
   }

   public xa(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   protected void a(auh var1) {
      pr snowman = this.n();
      if (snowman.d != null) {
         if (snowman.d == this.c) {
            return;
         }

         snowman.d.a(ow.a(this, snowman), 0.0F);
      }

      for (int snowmanx = 0; snowmanx < 32; snowmanx++) {
         this.o.a(cy.y, this.s, this.t + this.V.nextDouble() * 2.0, this.u, this.V.nextGaussian(), 0.0, this.V.nextGaussian());
      }

      if (!this.o.D) {
         if (snowman instanceof lf) {
            lf snowmanx = (lf)snowman;
            if (snowmanx.a.a().g() && snowmanx.o == this.o && !snowmanx.bJ()) {
               if (this.V.nextFloat() < 0.05F && this.o.Q().b("doMobSpawning")) {
                  vp snowmanxx = new vp(this.o);
                  snowmanxx.a(true);
                  snowmanxx.b(snowman.s, snowman.t, snowman.u, snowman.y, snowman.z);
                  this.o.d(snowmanxx);
               }

               if (snowman.au()) {
                  snowman.a(null);
               }

               snowman.a(this.s, this.t, this.u);
               snowman.O = 0.0F;
               snowman.a(ow.i, 5.0F);
            }
         } else if (snowman != null) {
            snowman.a(this.s, this.t, this.u);
            snowman.O = 0.0F;
         }

         this.J();
      }
   }

   @Override
   public void t_() {
      pr snowman = this.n();
      if (snowman != null && snowman instanceof wn && !snowman.ai()) {
         this.J();
      } else {
         super.t_();
      }
   }
}
