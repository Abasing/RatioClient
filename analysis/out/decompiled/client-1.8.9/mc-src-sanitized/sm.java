public class sm extends st {
   private boolean a;
   private int b;
   private final Class[] c;

   public sm(py var1, boolean var2, Class... var3) {
      super(snowman, false);
      this.a = snowman;
      this.c = snowman;
      this.a(1);
   }

   @Override
   public boolean a() {
      int snowman = this.e.be();
      return snowman != this.b && this.a(this.e.bd(), false);
   }

   @Override
   public void c() {
      this.e.d(this.e.bd());
      this.b = this.e.be();
      if (this.a) {
         double snowman = this.f();

         for (py snowmanx : this.e.o.a(this.e.getClass(), new aug(this.e.s, this.e.t, this.e.u, this.e.s + 1.0, this.e.t + 1.0, this.e.u + 1.0).b(snowman, 10.0, snowman))) {
            if (this.e != snowmanx && snowmanx.u() == null && !snowmanx.c(this.e.bd())) {
               boolean snowmanxx = false;

               for (Class snowmanxxx : this.c) {
                  if (snowmanx.getClass() == snowmanxxx) {
                     snowmanxx = true;
                     break;
                  }
               }

               if (!snowmanxx) {
                  this.a(snowmanx, this.e.bd());
               }
            }
         }
      }

      super.c();
   }

   protected void a(py var1, pr var2) {
      snowman.d(snowman);
   }
}
