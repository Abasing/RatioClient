public class sd extends rd {
   private tp a;
   private double b;
   private double c;
   private double d;
   private double e;

   public sd(tp var1, double var2) {
      this.a = snowman;
      this.b = snowman;
      this.a(1);
   }

   @Override
   public boolean a() {
      if (!this.a.co() && this.a.l != null) {
         aui snowman = tc.a(this.a, 5, 4);
         if (snowman == null) {
            return false;
         } else {
            this.c = snowman.a;
            this.d = snowman.b;
            this.e = snowman.c;
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public void c() {
      this.a.s().a(this.c, this.d, this.e, this.b);
   }

   @Override
   public boolean b() {
      return !this.a.s().m() && this.a.l != null;
   }

   @Override
   public void e() {
      if (this.a.bc().nextInt(50) == 0) {
         if (this.a.l instanceof wn) {
            int snowman = this.a.cC();
            int snowmanx = this.a.cI();
            if (snowmanx > 0 && this.a.bc().nextInt(snowmanx) < snowman) {
               this.a.h((wn)this.a.l);
               this.a.o.a(this.a, (byte)7);
               return;
            }

            this.a.u(5);
         }

         this.a.l.a(null);
         this.a.l = null;
         this.a.cW();
         this.a.o.a(this.a, (byte)6);
      }
   }
}
