public class xd extends ws {
   public xd(adm var1) {
      super(☃);
      this.a(0.3125F, 0.3125F);
   }

   public xd(adm var1, pr var2, double var3, double var5, double var7) {
      super(☃, ☃, ☃, ☃, ☃);
      this.a(0.3125F, 0.3125F);
   }

   @Override
   protected float j() {
      return this.l() ? 0.73F : super.j();
   }

   public xd(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.a(0.3125F, 0.3125F);
   }

   @Override
   public boolean at() {
      return false;
   }

   @Override
   public float a(adi var1, adm var2, cj var3, alz var4) {
      float ☃ = super.a(☃, ☃, ☃, ☃);
      afh ☃x = ☃.c();
      if (this.l() && uk.a(☃x)) {
         ☃ = Math.min(0.8F, ☃);
      }

      return ☃;
   }

   @Override
   protected void a(auh var1) {
      if (!this.o.D) {
         if (☃.d != null) {
            if (this.a != null) {
               if (☃.d.a(ow.a(this.a), 8.0F)) {
                  if (!☃.d.ai()) {
                     this.a.h(5.0F);
                  } else {
                     this.a(this.a, ☃.d);
                  }
               }
            } else {
               ☃.d.a(ow.l, 5.0F);
            }

            if (☃.d instanceof pr) {
               int ☃ = 0;
               if (this.o.aa() == oj.c) {
                  ☃ = 10;
               } else if (this.o.aa() == oj.d) {
                  ☃ = 40;
               }

               if (☃ > 0) {
                  ((pr)☃.d).c(new pf(pe.v.H, 20 * ☃, 1));
               }
            }
         }

         this.o.a(this, this.s, this.t, this.u, 1.0F, false, this.o.Q().b("mobGriefing"));
         this.J();
      }
   }

   @Override
   public boolean ad() {
      return false;
   }

   @Override
   public boolean a(ow var1, float var2) {
      return false;
   }

   @Override
   protected void h() {
      this.ac.a(10, Byte.valueOf((byte)0));
   }

   public boolean l() {
      return this.ac.a(10) == 1;
   }

   public void a(boolean var1) {
      this.ac.b(10, Byte.valueOf((byte)(☃ ? 1 : 0)));
   }
}
