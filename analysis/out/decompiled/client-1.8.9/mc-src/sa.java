public class sa extends rd {
   private final ps a;
   private final vx b;
   private pr c;
   private int d = -1;
   private double e;
   private int f;
   private int g;
   private int h;
   private float i;
   private float j;

   public sa(vx var1, double var2, int var4, float var5) {
      this(☃, ☃, ☃, ☃, ☃);
   }

   public sa(vx var1, double var2, int var4, int var5, float var6) {
      if (!(☃ instanceof pr)) {
         throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
      } else {
         this.b = ☃;
         this.a = (ps)☃;
         this.e = ☃;
         this.g = ☃;
         this.h = ☃;
         this.i = ☃;
         this.j = ☃ * ☃;
         this.a(3);
      }
   }

   @Override
   public boolean a() {
      pr ☃ = this.a.u();
      if (☃ == null) {
         return false;
      } else {
         this.c = ☃;
         return true;
      }
   }

   @Override
   public boolean b() {
      return this.a() || !this.a.s().m();
   }

   @Override
   public void d() {
      this.c = null;
      this.f = 0;
      this.d = -1;
   }

   @Override
   public void e() {
      double ☃ = this.a.e(this.c.s, this.c.aR().b, this.c.u);
      boolean ☃x = this.a.t().a(this.c);
      if (☃x) {
         this.f++;
      } else {
         this.f = 0;
      }

      if (!(☃ > this.j) && this.f >= 20) {
         this.a.s().n();
      } else {
         this.a.s().a(this.c, this.e);
      }

      this.a.p().a(this.c, 30.0F, 30.0F);
      if (--this.d == 0) {
         if (☃ > this.j || !☃x) {
            return;
         }

         float ☃xx = ns.a(☃) / this.i;
         float var5 = ns.a(☃xx, 0.1F, 1.0F);
         this.b.a(this.c, var5);
         this.d = ns.d(☃xx * (this.h - this.g) + this.g);
      } else if (this.d < 0) {
         float ☃xx = ns.a(☃) / this.i;
         this.d = ns.d(☃xx * (this.h - this.g) + this.g);
      }
   }
}
