public class zk extends zw {
   public zk() {
      this.h = 16;
      this.a(yz.f);
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (snowman.bA.d) {
         return snowman;
      } else {
         snowman.b--;
         snowman.a((pk)snowman, "random.bow", 0.5F, 0.4F / (g.nextFloat() * 0.4F + 0.8F));
         if (!snowman.D) {
            snowman.d(new xa(snowman, snowman));
         }

         snowman.b(na.ad[zw.b(this)]);
         return snowman;
      }
   }
}
