public class bas extends bbj {
   public bas() {
      this(0.0F);
   }

   public bas(float var1) {
      this(snowman, 64, 32);
   }

   protected bas(float var1, int var2, int var3) {
      super(snowman, 0.0F, snowman, snowman);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      if (snowman instanceof um) {
         um snowman = (um)snowman;
         this.e.f = (float) (Math.PI / 180.0) * snowman.t().b();
         this.e.g = (float) (Math.PI / 180.0) * snowman.t().c();
         this.e.h = (float) (Math.PI / 180.0) * snowman.t().d();
         this.e.a(0.0F, 1.0F, 0.0F);
         this.g.f = (float) (Math.PI / 180.0) * snowman.u().b();
         this.g.g = (float) (Math.PI / 180.0) * snowman.u().c();
         this.g.h = (float) (Math.PI / 180.0) * snowman.u().d();
         this.i.f = (float) (Math.PI / 180.0) * snowman.v().b();
         this.i.g = (float) (Math.PI / 180.0) * snowman.v().c();
         this.i.h = (float) (Math.PI / 180.0) * snowman.v().d();
         this.h.f = (float) (Math.PI / 180.0) * snowman.w().b();
         this.h.g = (float) (Math.PI / 180.0) * snowman.w().c();
         this.h.h = (float) (Math.PI / 180.0) * snowman.w().d();
         this.k.f = (float) (Math.PI / 180.0) * snowman.x().b();
         this.k.g = (float) (Math.PI / 180.0) * snowman.x().c();
         this.k.h = (float) (Math.PI / 180.0) * snowman.x().d();
         this.k.a(1.9F, 11.0F, 0.0F);
         this.j.f = (float) (Math.PI / 180.0) * snowman.y().b();
         this.j.g = (float) (Math.PI / 180.0) * snowman.y().c();
         this.j.h = (float) (Math.PI / 180.0) * snowman.y().d();
         this.j.a(-1.9F, 11.0F, 0.0F);
         a(this.e, this.f);
      }
   }
}
