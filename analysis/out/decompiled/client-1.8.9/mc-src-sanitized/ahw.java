public abstract class ahw extends ajg {
   public static final amm<ahw.a> a = amm.a("axis", ahw.a.class);

   public ahw() {
      super(arm.d);
      this.a(yz.b);
      this.c(2.0F);
      this.a(f);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      int snowman = 4;
      int snowmanx = snowman + 1;
      if (snowman.a(snowman.a(-snowmanx, -snowmanx, -snowmanx), snowman.a(snowmanx, snowmanx, snowmanx))) {
         for (cj snowmanxx : cj.a(snowman.a(-snowman, -snowman, -snowman), snowman.a(snowman, snowman, snowman))) {
            alz snowmanxxx = snowman.p(snowmanxx);
            if (snowmanxxx.c().t() == arm.j && !snowmanxxx.b(ahs.b)) {
               snowman.a(snowmanxx, snowmanxxx.a(ahs.b, true), 4);
            }
         }
      }
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman).a(a, ahw.a.a(snowman.k()));
   }

   public static enum a implements nw {
      a("x"),
      b("y"),
      c("z"),
      d("none");

      private final String e;

      private a(String var3) {
         this.e = snowman;
      }

      @Override
      public String toString() {
         return this.e;
      }

      public static ahw.a a(cq.a var0) {
         switch (snowman) {
            case a:
               return a;
            case b:
               return b;
            case c:
               return c;
            default:
               return d;
         }
      }

      @Override
      public String l() {
         return this.e;
      }
   }
}
