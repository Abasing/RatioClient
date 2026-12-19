public class xv extends yg {
   private wn a;
   private int b;

   public xv(wn var1, og var2, int var3, int var4, int var5) {
      super(snowman, snowman, snowman, snowman);
      this.a = snowman;
   }

   @Override
   public boolean a(zx var1) {
      return false;
   }

   @Override
   public zx a(int var1) {
      if (this.e()) {
         this.b = this.b + Math.min(snowman, this.d().b);
      }

      return super.a(snowman);
   }

   @Override
   public void a(wn var1, zx var2) {
      this.c(snowman);
      super.a(snowman, snowman);
   }

   @Override
   protected void a(zx var1, int var2) {
      this.b += snowman;
      this.c(snowman);
   }

   @Override
   protected void c(zx var1) {
      snowman.a(this.a.o, this.a, this.b);
      if (!this.a.o.D) {
         int snowman = this.b;
         float snowmanx = abo.a().b(snowman);
         if (snowmanx == 0.0F) {
            snowman = 0;
         } else if (snowmanx < 1.0F) {
            int snowmanxx = ns.d(snowman * snowmanx);
            if (snowmanxx < ns.f(snowman * snowmanx) && Math.random() < snowman * snowmanx - snowmanxx) {
               snowmanxx++;
            }

            snowman = snowmanxx;
         }

         while (snowman > 0) {
            int snowmanxx = pp.a(snowman);
            snowman -= snowmanxx;
            this.a.o.d(new pp(this.a.o, this.a.s, this.a.t + 0.5, this.a.u + 0.5, snowmanxx));
         }
      }

      this.b = 0;
      if (snowman.b() == zy.j) {
         this.a.b(mr.k);
      }

      if (snowman.b() == zy.aV) {
         this.a.b(mr.p);
      }
   }
}
