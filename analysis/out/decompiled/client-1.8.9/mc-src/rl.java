public class rl extends rd {
   adm a;
   protected py b;
   int c;
   double d;
   boolean e;
   asx f;
   Class<? extends pk> g;
   private int h;
   private double i;
   private double j;
   private double k;

   public rl(py var1, Class<? extends pk> var2, double var3, boolean var5) {
      this(☃, ☃, ☃);
      this.g = ☃;
   }

   public rl(py var1, double var2, boolean var4) {
      this.b = ☃;
      this.a = ☃.o;
      this.d = ☃;
      this.e = ☃;
      this.a(3);
   }

   @Override
   public boolean a() {
      pr ☃ = this.b.u();
      if (☃ == null) {
         return false;
      } else if (!☃.ai()) {
         return false;
      } else if (this.g != null && !this.g.isAssignableFrom(☃.getClass())) {
         return false;
      } else {
         this.f = this.b.s().a(☃);
         return this.f != null;
      }
   }

   @Override
   public boolean b() {
      pr ☃ = this.b.u();
      if (☃ == null) {
         return false;
      } else if (!☃.ai()) {
         return false;
      } else {
         return !this.e ? !this.b.s().m() : this.b.e(new cj(☃));
      }
   }

   @Override
   public void c() {
      this.b.s().a(this.f, this.d);
      this.h = 0;
   }

   @Override
   public void d() {
      this.b.s().n();
   }

   @Override
   public void e() {
      pr ☃ = this.b.u();
      this.b.p().a(☃, 30.0F, 30.0F);
      double ☃x = this.b.e(☃.s, ☃.aR().b, ☃.u);
      double ☃xx = this.a(☃);
      this.h--;
      if ((this.e || this.b.t().a(☃))
         && this.h <= 0
         && (this.i == 0.0 && this.j == 0.0 && this.k == 0.0 || ☃.e(this.i, this.j, this.k) >= 1.0 || this.b.bc().nextFloat() < 0.05F)) {
         this.i = ☃.s;
         this.j = ☃.aR().b;
         this.k = ☃.u;
         this.h = 4 + this.b.bc().nextInt(7);
         if (☃x > 1024.0) {
            this.h += 10;
         } else if (☃x > 256.0) {
            this.h += 5;
         }

         if (!this.b.s().a(☃, this.d)) {
            this.h += 15;
         }
      }

      this.c = Math.max(this.c - 1, 0);
      if (☃x <= ☃xx && this.c <= 0) {
         this.c = 20;
         if (this.b.bA() != null) {
            this.b.bw();
         }

         this.b.r(☃);
      }
   }

   protected double a(pr var1) {
      return this.b.J * 2.0F * (this.b.J * 2.0F) + ☃.J;
   }
}
