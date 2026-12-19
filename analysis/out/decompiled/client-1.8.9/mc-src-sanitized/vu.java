public class vu extends wb {
   public vu(adm var1) {
      super(snowman);
      this.ab = true;
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.d).a(0.2F);
   }

   @Override
   public boolean bR() {
      return this.o.aa() != oj.a;
   }

   @Override
   public boolean bS() {
      return this.o.a(this.aR(), this) && this.o.a(this, this.aR()).isEmpty() && !this.o.d(this.aR());
   }

   @Override
   public int br() {
      return this.cm() * 3;
   }

   @Override
   public int b(float var1) {
      return 15728880;
   }

   @Override
   public float c(float var1) {
      return 1.0F;
   }

   @Override
   protected cy n() {
      return cy.A;
   }

   @Override
   protected wb cf() {
      return new vu(this.o);
   }

   @Override
   protected zw A() {
      return zy.bE;
   }

   @Override
   protected void b(boolean var1, int var2) {
      zw snowman = this.A();
      if (snowman != null && this.cm() > 1) {
         int snowmanx = this.V.nextInt(4) - 2;
         if (snowman > 0) {
            snowmanx += this.V.nextInt(snowman + 1);
         }

         for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
            this.a(snowman, 1);
         }
      }
   }

   @Override
   public boolean at() {
      return false;
   }

   @Override
   protected int cg() {
      return super.cg() * 4;
   }

   @Override
   protected void ch() {
      this.a *= 0.9F;
   }

   @Override
   protected void bF() {
      this.w = 0.42F + this.cm() * 0.1F;
      this.ai = true;
   }

   @Override
   protected void bH() {
      this.w = 0.22F + this.cm() * 0.05F;
      this.ai = true;
   }

   @Override
   public void e(float var1, float var2) {
   }

   @Override
   protected boolean ci() {
      return true;
   }

   @Override
   protected int cj() {
      return super.cj() + 2;
   }

   @Override
   protected String ck() {
      return this.cm() > 1 ? "mob.magmacube.big" : "mob.magmacube.small";
   }

   @Override
   protected boolean cl() {
      return true;
   }
}
