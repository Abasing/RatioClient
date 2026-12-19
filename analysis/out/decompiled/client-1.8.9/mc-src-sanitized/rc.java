import java.util.List;

public class rc extends rd {
   tm a;
   tm b;
   double c;
   private int d;

   public rc(tm var1, double var2) {
      this.a = snowman;
      this.c = snowman;
   }

   @Override
   public boolean a() {
      if (this.a.l() >= 0) {
         return false;
      } else {
         List<tm> snowman = this.a.o.a((Class<? extends tm>)this.a.getClass(), this.a.aR().b(8.0, 4.0, 8.0));
         tm snowmanx = null;
         double snowmanxx = Double.MAX_VALUE;

         for (tm snowmanxxx : snowman) {
            if (snowmanxxx.l() >= 0) {
               double snowmanxxxx = this.a.h(snowmanxxx);
               if (!(snowmanxxxx > snowmanxx)) {
                  snowmanxx = snowmanxxxx;
                  snowmanx = snowmanxxx;
               }
            }
         }

         if (snowmanx == null) {
            return false;
         } else if (snowmanxx < 9.0) {
            return false;
         } else {
            this.b = snowmanx;
            return true;
         }
      }
   }

   @Override
   public boolean b() {
      if (this.a.l() >= 0) {
         return false;
      } else if (!this.b.ai()) {
         return false;
      } else {
         double snowman = this.a.h(this.b);
         return !(snowman < 9.0) && !(snowman > 256.0);
      }
   }

   @Override
   public void c() {
      this.d = 0;
   }

   @Override
   public void d() {
      this.b = null;
   }

   @Override
   public void e() {
      if (--this.d <= 0) {
         this.d = 10;
         this.a.s().a(this.b, this.c);
      }
   }
}
