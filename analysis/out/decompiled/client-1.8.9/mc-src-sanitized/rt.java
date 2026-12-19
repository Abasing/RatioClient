public class rt extends rd {
   private ty a;
   private wi b;
   private int c;

   public rt(ty var1) {
      this.a = snowman;
      this.a(3);
   }

   @Override
   public boolean a() {
      if (!this.a.o.w()) {
         return false;
      } else if (this.a.bc().nextInt(8000) != 0) {
         return false;
      } else {
         this.b = this.a.o.a(wi.class, this.a.aR().b(6.0, 2.0, 6.0), this.a);
         return this.b != null;
      }
   }

   @Override
   public boolean b() {
      return this.c > 0;
   }

   @Override
   public void c() {
      this.c = 400;
      this.a.a(true);
   }

   @Override
   public void d() {
      this.a.a(false);
      this.b = null;
   }

   @Override
   public void e() {
      this.a.p().a(this.b, 30.0F, 30.0F);
      this.c--;
   }
}
