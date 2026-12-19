public class acp extends aci {
   protected acp(int var1, jy var2, int var3, acj var4) {
      super(☃, ☃, ☃, ☃);
      if (☃ == acj.h) {
         this.c("lootBonusDigger");
      } else if (☃ == acj.i) {
         this.c("lootBonusFishing");
      } else {
         this.c("lootBonus");
      }
   }

   @Override
   public int a(int var1) {
      return 15 + (☃ - 1) * 9;
   }

   @Override
   public int b(int var1) {
      return super.a(☃) + 50;
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public boolean a(aci var1) {
      return super.a(☃) && ☃.B != s.B;
   }
}
