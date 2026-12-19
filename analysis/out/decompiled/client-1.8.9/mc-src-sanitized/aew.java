public class aew extends aeb {
   protected aot M = new apq(afi.bH);

   @Override
   protected void a(ady var1) {
      this.a();
      if (this.b.nextInt(5) == 0) {
         int snowman = this.b.nextInt(16) + 8;
         int snowmanx = this.b.nextInt(16) + 8;
         this.M.b(this.a, this.b, this.a.r(this.c.a(snowman, 0, snowmanx)));
      }

      if (this.c.n() == 0 && this.c.p() == 0) {
         ug snowman = new ug(this.a);
         snowman.b(0.0, 128.0, 0.0, this.b.nextFloat() * 360.0F, 0.0F);
         this.a.d(snowman);
      }
   }
}
