public class xb extends wy {
   public xb(adm var1) {
      super(snowman);
   }

   public xb(adm var1, pr var2) {
      super(snowman, snowman);
   }

   public xb(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   protected float m() {
      return 0.07F;
   }

   @Override
   protected float j() {
      return 0.7F;
   }

   @Override
   protected float l() {
      return -20.0F;
   }

   @Override
   protected void a(auh var1) {
      if (!this.o.D) {
         this.o.b(2002, new cj(this), 0);
         int snowman = 3 + this.o.s.nextInt(5) + this.o.s.nextInt(5);

         while (snowman > 0) {
            int snowmanx = pp.a(snowman);
            snowman -= snowmanx;
            this.o.d(new pp(this.o, this.s, this.t, this.u, snowmanx));
         }

         this.J();
      }
   }
}
