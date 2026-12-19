public class ww extends ws {
   public ww(adm var1) {
      super(☃);
      this.a(0.3125F, 0.3125F);
   }

   public ww(adm var1, pr var2, double var3, double var5, double var7) {
      super(☃, ☃, ☃, ☃, ☃);
      this.a(0.3125F, 0.3125F);
   }

   public ww(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.a(0.3125F, 0.3125F);
   }

   @Override
   protected void a(auh var1) {
      if (!this.o.D) {
         if (☃.d != null) {
            boolean ☃ = ☃.d.a(ow.a((ws)this, this.a), 5.0F);
            if (☃) {
               this.a(this.a, ☃.d);
               if (!☃.d.T()) {
                  ☃.d.e(5);
               }
            }
         } else {
            boolean ☃ = true;
            if (this.a != null && this.a instanceof ps) {
               ☃ = this.o.Q().b("mobGriefing");
            }

            if (☃) {
               cj ☃x = ☃.a().a(☃.b);
               if (this.o.d(☃x)) {
                  this.o.a(☃x, afi.ab.Q());
               }
            }
         }

         this.J();
      }
   }

   @Override
   public boolean ad() {
      return false;
   }

   @Override
   public boolean a(ow var1, float var2) {
      return false;
   }
}
