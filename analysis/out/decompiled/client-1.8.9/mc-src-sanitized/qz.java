import java.util.Random;

public class qz extends rd {
   private py a;
   private double b;
   private double c;
   private double d;
   private double e;
   private adm f;

   public qz(py var1, double var2) {
      this.a = snowman;
      this.e = snowman;
      this.f = snowman.o;
      this.a(1);
   }

   @Override
   public boolean a() {
      if (!this.f.w()) {
         return false;
      } else if (!this.a.at()) {
         return false;
      } else if (!this.f.i(new cj(this.a.s, this.a.aR().b, this.a.u))) {
         return false;
      } else {
         aui snowman = this.f();
         if (snowman == null) {
            return false;
         } else {
            this.b = snowman.a;
            this.c = snowman.b;
            this.d = snowman.c;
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

   private aui f() {
      Random snowman = this.a.bc();
      cj snowmanx = new cj(this.a.s, this.a.aR().b, this.a.u);

      for (int snowmanxx = 0; snowmanxx < 10; snowmanxx++) {
         cj snowmanxxx = snowmanx.a(snowman.nextInt(20) - 10, snowman.nextInt(6) - 3, snowman.nextInt(20) - 10);
         if (!this.f.i(snowmanxxx) && this.a.a(snowmanxxx) < 0.0F) {
            return new aui(snowmanxxx.n(), snowmanxxx.o(), snowmanxxx.p());
         }
      }

      return null;
   }
}
