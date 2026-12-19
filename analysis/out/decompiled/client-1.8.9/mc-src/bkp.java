public class bkp implements blb<bet> {
   private final bln a;

   public bkp(bln var1) {
      this.a = ☃;
   }

   public void a(bet var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (☃.a() && !☃.ax() && ☃.a(wo.a) && ☃.k() != null) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.a.a(☃.k());
         bfl.E();
         bfl.b(0.0F, 0.0F, 0.125F);
         double ☃ = ☃.bq + (☃.bt - ☃.bq) * ☃ - (☃.p + (☃.s - ☃.p) * ☃);
         double ☃x = ☃.br + (☃.bu - ☃.br) * ☃ - (☃.q + (☃.t - ☃.q) * ☃);
         double ☃xx = ☃.bs + (☃.bv - ☃.bs) * ☃ - (☃.r + (☃.u - ☃.r) * ☃);
         float ☃xxx = ☃.aJ + (☃.aI - ☃.aJ) * ☃;
         double ☃xxxx = ns.a(☃xxx * (float) Math.PI / 180.0F);
         double ☃xxxxx = -ns.b(☃xxx * (float) Math.PI / 180.0F);
         float ☃xxxxxx = (float)☃x * 10.0F;
         ☃xxxxxx = ns.a(☃xxxxxx, -6.0F, 32.0F);
         float ☃xxxxxxx = (float)(☃ * ☃xxxx + ☃xx * ☃xxxxx) * 100.0F;
         float ☃xxxxxxxx = (float)(☃ * ☃xxxxx - ☃xx * ☃xxxx) * 100.0F;
         if (☃xxxxxxx < 0.0F) {
            ☃xxxxxxx = 0.0F;
         }

         float ☃xxxxxxxxx = ☃.bn + (☃.bo - ☃.bn) * ☃;
         ☃xxxxxx += ns.a((☃.L + (☃.M - ☃.L) * ☃) * 6.0F) * 32.0F * ☃xxxxxxxxx;
         if (☃.av()) {
            ☃xxxxxx += 25.0F;
         }

         bfl.b(6.0F + ☃xxxxxxx / 2.0F + ☃xxxxxx, 1.0F, 0.0F, 0.0F);
         bfl.b(☃xxxxxxxx / 2.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(-☃xxxxxxxx / 2.0F, 0.0F, 1.0F, 0.0F);
         bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
         this.a.g().c(0.0625F);
         bfl.F();
      }
   }

   @Override
   public boolean b() {
      return false;
   }
}
