public class aaz extends yo {
   private final afh b;
   private String[] c;

   public aaz(afh var1, boolean var2) {
      super(snowman);
      this.b = snowman;
      if (snowman) {
         this.d(0);
         this.a(true);
      }
   }

   @Override
   public int a(zx var1, int var2) {
      return this.b.h(this.b.a(snowman.i()));
   }

   @Override
   public int a(int var1) {
      return snowman;
   }

   public aaz a(String[] var1) {
      this.c = snowman;
      return this;
   }

   @Override
   public String e_(zx var1) {
      if (this.c == null) {
         return super.e_(snowman);
      } else {
         int snowman = snowman.i();
         return snowman >= 0 && snowman < this.c.length ? super.e_(snowman) + "." + this.c[snowman] : super.e_(snowman);
      }
   }
}
