public class sl extends st {
   ty a;
   pr b;

   public sl(ty var1) {
      super(☃, false, true);
      this.a = ☃;
      this.a(1);
   }

   @Override
   public boolean a() {
      tf ☃ = this.a.n();
      if (☃ == null) {
         return false;
      } else {
         this.b = ☃.b(this.a);
         if (this.b instanceof vn) {
            return false;
         } else if (!this.a(this.b, false)) {
            if (this.e.bc().nextInt(20) == 0) {
               this.b = ☃.c(this.a);
               return this.a(this.b, false);
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }

   @Override
   public void c() {
      this.a.d(this.b);
      super.c();
   }
}
