public class ww extends ws {
   public ww(adm var1) {
      super(snowman);
      this.a(0.3125F, 0.3125F);
   }

   public ww(adm var1, pr var2, double var3, double var5, double var7) {
      super(snowman, snowman, snowman, snowman, snowman);
      this.a(0.3125F, 0.3125F);
   }

   public ww(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(0.3125F, 0.3125F);
   }

   @Override
   protected void a(auh var1) {
      if (!this.o.D) {
         if (snowman.d != null) {
            boolean snowman = snowman.d.a(ow.a((ws)this, this.a), 5.0F);
            if (snowman) {
               this.a(this.a, snowman.d);
               if (!snowman.d.T()) {
                  snowman.d.e(5);
               }
            }
         } else {
            boolean snowman = true;
            if (this.a != null && this.a instanceof ps) {
               snowman = this.o.Q().b("mobGriefing");
            }

            if (snowman) {
               cj snowmanx = snowman.a().a(snowman.b);
               if (this.o.d(snowmanx)) {
                  this.o.a(snowmanx, afi.ab.Q());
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
