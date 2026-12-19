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
      this(snowman, snowman, snowman);
      this.g = snowman;
   }

   public rl(py var1, double var2, boolean var4) {
      this.b = snowman;
      this.a = snowman.o;
      this.d = snowman;
      this.e = snowman;
      this.a(3);
   }

   @Override
   public boolean a() {
      pr snowman = this.b.u();
      if (snowman == null) {
         return false;
      } else if (!snowman.ai()) {
         return false;
      } else if (this.g != null && !this.g.isAssignableFrom(snowman.getClass())) {
         return false;
      } else {
         this.f = this.b.s().a(snowman);
         return this.f != null;
      }
   }

   @Override
   public boolean b() {
      pr snowman = this.b.u();
      if (snowman == null) {
         return false;
      } else if (!snowman.ai()) {
         return false;
      } else {
         return !this.e ? !this.b.s().m() : this.b.e(new cj(snowman));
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
      pr snowman = this.b.u();
      this.b.p().a(snowman, 30.0F, 30.0F);
      double snowmanx = this.b.e(snowman.s, snowman.aR().b, snowman.u);
      double snowmanxx = this.a(snowman);
      this.h--;
      if ((this.e || this.b.t().a(snowman))
         && this.h <= 0
         && (this.i == 0.0 && this.j == 0.0 && this.k == 0.0 || snowman.e(this.i, this.j, this.k) >= 1.0 || this.b.bc().nextFloat() < 0.05F)) {
         this.i = snowman.s;
         this.j = snowman.aR().b;
         this.k = snowman.u;
         this.h = 4 + this.b.bc().nextInt(7);
         if (snowmanx > 1024.0) {
            this.h += 10;
         } else if (snowmanx > 256.0) {
            this.h += 5;
         }

         if (!this.b.s().a(snowman, this.d)) {
            this.h += 15;
         }
      }

      this.c = Math.max(this.c - 1, 0);
      if (snowmanx <= snowmanxx && this.c <= 0) {
         this.c = 20;
         if (this.b.bA() != null) {
            this.b.bw();
         }

         this.b.r(snowman);
      }
   }

   protected double a(pr var1) {
      return this.b.J * 2.0F * (this.b.J * 2.0F) + snowman.J;
   }
}
