public class sy extends sw {
   public sy(ps var1, adm var2) {
      super(snowman, snowman);
   }

   @Override
   protected asy a() {
      return new asy(new asz());
   }

   @Override
   protected boolean b() {
      return this.o();
   }

   @Override
   protected aui c() {
      return new aui(this.b.s, this.b.t + this.b.K * 0.5, this.b.u);
   }

   @Override
   protected void l() {
      aui snowman = this.c();
      float snowmanx = this.b.J * this.b.J;
      int snowmanxx = 6;
      if (snowman.g(this.d.a(this.b, this.d.e())) < snowmanx) {
         this.d.a();
      }

      for (int snowmanxxx = Math.min(this.d.e() + snowmanxx, this.d.d() - 1); snowmanxxx > this.d.e(); snowmanxxx--) {
         aui snowmanxxxx = this.d.a(this.b, snowmanxxx);
         if (!(snowmanxxxx.g(snowman) > 36.0) && this.a(snowman, snowmanxxxx, 0, 0, 0)) {
            this.d.c(snowmanxxx);
            break;
         }
      }

      this.a(snowman);
   }

   @Override
   protected void d() {
      super.d();
   }

   @Override
   protected boolean a(aui var1, aui var2, int var3, int var4, int var5) {
      auh snowman = this.c.a(snowman, new aui(snowman.a, snowman.b + this.b.K * 0.5, snowman.c), false, true, false);
      return snowman == null || snowman.a == auh.a.a;
   }
}
