public class afy extends afh {
   protected afy() {
      super(arm.d);
      this.a(yz.c);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         snowman.a(new afy.a(snowman, snowman));
         snowman.b(na.Z);
         return true;
      }
   }

   public static class a implements ol {
      private final adm a;
      private final cj b;

      public a(adm var1, cj var2) {
         this.a = snowman;
         this.b = snowman;
      }

      @Override
      public String e_() {
         return null;
      }

      @Override
      public boolean l_() {
         return false;
      }

      @Override
      public eu f_() {
         return new fb(afi.ai.a() + ".name");
      }

      @Override
      public xi a(wm var1, wn var2) {
         return new xq(snowman, this.a, this.b);
      }

      @Override
      public String k() {
         return "minecraft:crafting_table";
      }
   }
}
