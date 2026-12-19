public class vg extends va {
   public vg(adm var1) {
      super(snowman);
   }

   public vg(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   public boolean e(wn var1) {
      if (this.l != null && this.l instanceof wn && this.l != snowman) {
         return true;
      } else if (this.l != null && this.l != snowman) {
         return false;
      } else {
         if (!this.o.D) {
            snowman.a(this);
         }

         return true;
      }
   }

   @Override
   public void a(int var1, int var2, int var3, boolean var4) {
      if (snowman) {
         if (this.l != null) {
            this.l.a(null);
         }

         if (this.q() == 0) {
            this.k(-this.r());
            this.j(10);
            this.a(50.0F);
            this.ac();
         }
      }
   }

   @Override
   public va.a s() {
      return va.a.a;
   }
}
