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
      this(snowman, snowman, snowman, snowman, snowman);
   }

   public sa(vx var1, double var2, int var4, int var5, float var6) {
      if (!(snowman instanceof pr)) {
         throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
      } else {
         this.b = snowman;
         this.a = (ps)snowman;
         this.e = snowman;
         this.g = snowman;
         this.h = snowman;
         this.i = snowman;
         this.j = snowman * snowman;
         this.a(3);
      }
   }

   @Override
   public boolean a() {
      pr snowman = this.a.u();
      if (snowman == null) {
         return false;
      } else {
         this.c = snowman;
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
      double snowman = this.a.e(this.c.s, this.c.aR().b, this.c.u);
      boolean snowmanx = this.a.t().a(this.c);
      if (snowmanx) {
         this.f++;
      } else {
         this.f = 0;
      }

      if (!(snowman > this.j) && this.f >= 20) {
         this.a.s().n();
      } else {
         this.a.s().a(this.c, this.e);
      }

      this.a.p().a(this.c, 30.0F, 30.0F);
      if (--this.d == 0) {
         if (snowman > this.j || !snowmanx) {
            return;
         }

         float snowmanxx = ns.a(snowman) / this.i;
         float var5 = ns.a(snowmanxx, 0.1F, 1.0F);
         this.b.a(this.c, var5);
         this.d = ns.d(snowmanxx * (this.h - this.g) + this.g);
      } else if (this.d < 0) {
         float snowmanxx = ns.a(snowman) / this.i;
         this.d = ns.d(snowmanxx * (this.h - this.g) + this.g);
      }
   }
}
