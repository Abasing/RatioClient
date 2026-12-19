import java.util.Random;

public class qz extends rd {
   private py a;
   private double b;
   private double c;
   private double d;
   private double e;
   private adm f;

   public qz(py var1, double var2) {
      this.a = ☃;
      this.e = ☃;
      this.f = ☃.o;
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
         aui ☃ = this.f();
         if (☃ == null) {
            return false;
         } else {
            this.b = ☃.a;
            this.c = ☃.b;
            this.d = ☃.c;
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
      Random ☃ = this.a.bc();
      cj ☃x = new cj(this.a.s, this.a.aR().b, this.a.u);

      for (int ☃xx = 0; ☃xx < 10; ☃xx++) {
         cj ☃xxx = ☃x.a(☃.nextInt(20) - 10, ☃.nextInt(6) - 3, ☃.nextInt(20) - 10);
         if (!this.f.i(☃xxx) && this.a.a(☃xxx) < 0.0F) {
            return new aui(☃xxx.n(), ☃xxx.o(), ☃xxx.p());
         }
      }

      return null;
   }
}
