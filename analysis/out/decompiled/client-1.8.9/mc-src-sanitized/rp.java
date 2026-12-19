public class rp extends rd {
   private py a;
   private double b;
   private double c;
   private double d;
   private double e;

   public rp(py var1, double var2) {
      this.a = snowman;
      this.e = snowman;
      this.a(1);
   }

   @Override
   public boolean a() {
      if (this.a.cg()) {
         return false;
      } else {
         cj snowman = this.a.ch();
         aui snowmanx = tc.a(this.a, 16, 7, new aui(snowman.n(), snowman.o(), snowman.p()));
         if (snowmanx == null) {
            return false;
         } else {
            this.b = snowmanx.a;
            this.c = snowmanx.b;
            this.d = snowmanx.c;
            return true;
         }
      }
   }

   @Override
   public boolean b() {
      return !this.a.s().m();
   }

   @Override
   public void c() {
      this.a.s().a(this.b, this.c, this.d, this.e);
   }
}
