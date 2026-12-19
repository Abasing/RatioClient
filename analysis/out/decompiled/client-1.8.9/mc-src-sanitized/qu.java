public class qu extends qx {
   private int g;
   private int h = -1;

   public qu(ps var1) {
      super(snowman);
   }

   @Override
   public boolean a() {
      if (!super.a()) {
         return false;
      } else {
         return !this.a.o.Q().b("mobGriefing") ? false : !agh.f(this.a.o, this.b);
      }
   }

   @Override
   public void c() {
      super.c();
      this.g = 0;
   }

   @Override
   public boolean b() {
      double snowman = this.a.b(this.b);
      return this.g <= 240 && !agh.f(this.a.o, this.b) && snowman < 4.0;
   }

   @Override
   public void d() {
      super.d();
      this.a.o.c(this.a.F(), this.b, -1);
   }

   @Override
   public void e() {
      super.e();
      if (this.a.bc().nextInt(20) == 0) {
         this.a.o.b(1010, this.b, 0);
      }

      this.g++;
      int snowman = (int)(this.g / 240.0F * 10.0F);
      if (snowman != this.h) {
         this.a.o.c(this.a.F(), this.b, snowman);
         this.h = snowman;
      }

      if (this.g == 240 && this.a.o.aa() == oj.d) {
         this.a.o.g(this.b);
         this.a.o.b(1012, this.b, 0);
         this.a.o.b(2001, this.b, afh.a(this.c));
      }
   }
}
