public class xb extends wy {
   public xb(adm var1) {
      super(☃);
   }

   public xb(adm var1, pr var2) {
      super(☃, ☃);
   }

   public xb(adm var1, double var2, double var4, double var6) {
      super(☃, ☃, ☃, ☃);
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
         int ☃ = 3 + this.o.s.nextInt(5) + this.o.s.nextInt(5);

         while (☃ > 0) {
            int ☃x = pp.a(☃);
            ☃ -= ☃x;
            this.o.d(new pp(this.o, this.s, this.t, this.u, ☃x));
         }

         this.J();
      }
   }
}
