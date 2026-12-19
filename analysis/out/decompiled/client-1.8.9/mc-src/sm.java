public class sm extends st {
   private boolean a;
   private int b;
   private final Class[] c;

   public sm(py var1, boolean var2, Class... var3) {
      super(☃, false);
      this.a = ☃;
      this.c = ☃;
      this.a(1);
   }

   @Override
   public boolean a() {
      int ☃ = this.e.be();
      return ☃ != this.b && this.a(this.e.bd(), false);
   }

   @Override
   public void c() {
      this.e.d(this.e.bd());
      this.b = this.e.be();
      if (this.a) {
         double ☃ = this.f();

         for (py ☃x : this.e.o.a(this.e.getClass(), new aug(this.e.s, this.e.t, this.e.u, this.e.s + 1.0, this.e.t + 1.0, this.e.u + 1.0).b(☃, 10.0, ☃))) {
            if (this.e != ☃x && ☃x.u() == null && !☃x.c(this.e.bd())) {
               boolean ☃xx = false;

               for (Class ☃xxx : this.c) {
                  if (☃x.getClass() == ☃xxx) {
                     ☃xx = true;
                     break;
                  }
               }

               if (!☃xx) {
                  this.a(☃x, this.e.bd());
               }
            }
         }
      }

      super.c();
   }

   protected void a(py var1, pr var2) {
      ☃.d(☃);
   }
}
