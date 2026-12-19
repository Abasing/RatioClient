public class vj extends pk {
   public int a;
   private pr b;

   public vj(adm var1) {
      super(☃);
      this.k = true;
      this.a(0.98F, 0.98F);
   }

   public vj(adm var1, double var2, double var4, double var6, pr var8) {
      this(☃);
      this.b(☃, ☃, ☃);
      float ☃ = (float)(Math.random() * (float) Math.PI * 2.0);
      this.v = -((float)Math.sin(☃)) * 0.02F;
      this.w = 0.2F;
      this.x = -((float)Math.cos(☃)) * 0.02F;
      this.a = 80;
      this.p = ☃;
      this.q = ☃;
      this.r = ☃;
      this.b = ☃;
   }

   @Override
   protected void h() {
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   public boolean ad() {
      return !this.I;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.w -= 0.04F;
      this.d(this.v, this.w, this.x);
      this.v *= 0.98F;
      this.w *= 0.98F;
      this.x *= 0.98F;
      if (this.C) {
         this.v *= 0.7F;
         this.x *= 0.7F;
         this.w *= -0.5;
      }

      if (this.a-- <= 0) {
         this.J();
         if (!this.o.D) {
            this.l();
         }
      } else {
         this.W();
         this.o.a(cy.l, this.s, this.t + 0.5, this.u, 0.0, 0.0, 0.0);
      }
   }

   private void l() {
      float ☃ = 4.0F;
      this.o.a(this, this.s, this.t + this.K / 16.0F, this.u, ☃, true);
   }

   @Override
   protected void b(dn var1) {
      ☃.a("Fuse", (byte)this.a);
   }

   @Override
   protected void a(dn var1) {
      this.a = ☃.d("Fuse");
   }

   public pr j() {
      return this.b;
   }

   @Override
   public float aS() {
      return 0.0F;
   }
}
