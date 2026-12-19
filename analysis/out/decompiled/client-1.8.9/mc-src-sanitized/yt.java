public class yt extends zw {
   public static final String[] a = new String[]{"pulling_0", "pulling_1", "pulling_2"};

   public yt() {
      this.h = 1;
      this.d(384);
      this.a(yz.j);
   }

   @Override
   public void a(zx var1, adm var2, wn var3, int var4) {
      boolean snowman = snowman.bA.d || ack.a(aci.y.B, snowman) > 0;
      if (snowman || snowman.bi.b(zy.g)) {
         int snowmanx = this.d(snowman) - snowman;
         float snowmanxx = snowmanx / 20.0F;
         snowmanxx = (snowmanxx * snowmanxx + snowmanxx * 2.0F) / 3.0F;
         if (snowmanxx < 0.1) {
            return;
         }

         if (snowmanxx > 1.0F) {
            snowmanxx = 1.0F;
         }

         wq snowmanxxx = new wq(snowman, snowman, snowmanxx * 2.0F);
         if (snowmanxx == 1.0F) {
            snowmanxxx.a(true);
         }

         int snowmanxxxx = ack.a(aci.v.B, snowman);
         if (snowmanxxxx > 0) {
            snowmanxxx.b(snowmanxxx.j() + snowmanxxxx * 0.5 + 0.5);
         }

         int snowmanxxxxx = ack.a(aci.w.B, snowman);
         if (snowmanxxxxx > 0) {
            snowmanxxx.a(snowmanxxxxx);
         }

         if (ack.a(aci.x.B, snowman) > 0) {
            snowmanxxx.e(100);
         }

         snowman.a(1, snowman);
         snowman.a((pk)snowman, "random.bow", 1.0F, 1.0F / (g.nextFloat() * 0.4F + 1.2F) + snowmanxx * 0.5F);
         if (snowman) {
            snowmanxxx.a = 2;
         } else {
            snowman.bi.a(zy.g);
         }

         snowman.b(na.ad[zw.b(this)]);
         if (!snowman.D) {
            snowman.d(snowmanxxx);
         }
      }
   }

   @Override
   public zx b(zx var1, adm var2, wn var3) {
      return snowman;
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
      if (snowman.bA.d || snowman.bi.b(zy.g)) {
         snowman.a(snowman, this.d(snowman));
      }

      return snowman;
   }

   @Override
   public int b() {
      return 1;
   }
}
