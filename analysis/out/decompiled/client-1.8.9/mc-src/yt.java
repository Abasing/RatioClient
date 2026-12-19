public class yt extends zw {
   public static final String[] a = new String[]{"pulling_0", "pulling_1", "pulling_2"};

   public yt() {
      this.h = 1;
      this.d(384);
      this.a(yz.j);
   }

   @Override
   public void a(zx var1, adm var2, wn var3, int var4) {
      boolean ☃ = ☃.bA.d || ack.a(aci.y.B, ☃) > 0;
      if (☃ || ☃.bi.b(zy.g)) {
         int ☃x = this.d(☃) - ☃;
         float ☃xx = ☃x / 20.0F;
         ☃xx = (☃xx * ☃xx + ☃xx * 2.0F) / 3.0F;
         if (☃xx < 0.1) {
            return;
         }

         if (☃xx > 1.0F) {
            ☃xx = 1.0F;
         }

         wq ☃xxx = new wq(☃, ☃, ☃xx * 2.0F);
         if (☃xx == 1.0F) {
            ☃xxx.a(true);
         }

         int ☃xxxx = ack.a(aci.v.B, ☃);
         if (☃xxxx > 0) {
            ☃xxx.b(☃xxx.j() + ☃xxxx * 0.5 + 0.5);
         }

         int ☃xxxxx = ack.a(aci.w.B, ☃);
         if (☃xxxxx > 0) {
            ☃xxx.a(☃xxxxx);
         }

         if (ack.a(aci.x.B, ☃) > 0) {
            ☃xxx.e(100);
         }

         ☃.a(1, ☃);
         ☃.a((pk)☃, "random.bow", 1.0F, 1.0F / (g.nextFloat() * 0.4F + 1.2F) + ☃xx * 0.5F);
         if (☃) {
            ☃xxx.a = 2;
         } else {
            ☃.bi.a(zy.g);
         }

         ☃.b(na.ad[zw.b(this)]);
         if (!☃.D) {
            ☃.d(☃xxx);
         }
      }
   }

   @Override
   public zx b(zx var1, adm var2, wn var3) {
      return ☃;
   }

   @Override
   public int d(zx var1) {
      return 72000;
   }

   @Override
   public aba e(zx var1) {
      return aba.e;
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (☃.bA.d || ☃.bi.b(zy.g)) {
         ☃.a(☃, this.d(☃));
      }

      return ☃;
   }

   @Override
   public int b() {
      return 1;
   }
}
