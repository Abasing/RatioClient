public class ajn extends ahj {
   public ajn() {
      super(arm.B, false, arn.c);
      this.a(yz.c);
      this.L = 0.8F;
   }

   @Override
   public adf m() {
      return adf.d;
   }

   @Override
   public void a(adm var1, cj var2, pk var3, float var4) {
      if (☃.av()) {
         super.a(☃, ☃, ☃, ☃);
      } else {
         ☃.e(☃, 0.0F);
      }
   }

   @Override
   public void a(adm var1, pk var2) {
      if (☃.av()) {
         super.a(☃, ☃);
      } else if (☃.w < 0.0) {
         ☃.w = -☃.w;
      }
   }

   @Override
   public void a(adm var1, cj var2, pk var3) {
      if (Math.abs(☃.w) < 0.1 && !☃.av()) {
         double ☃ = 0.4 + Math.abs(☃.w) * 0.2;
         ☃.v *= ☃;
         ☃.x *= ☃;
      }

      super.a(☃, ☃, ☃);
   }
}
