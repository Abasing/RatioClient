public class aqa {
   private final int a;
   private alz b;
   private int c = 1;
   private int d;

   public aqa(int var1, afh var2) {
      this(3, snowman, snowman);
   }

   public aqa(int var1, int var2, afh var3) {
      this.a = snowman;
      this.c = snowman;
      this.b = snowman.Q();
   }

   public aqa(int var1, int var2, afh var3, int var4) {
      this(snowman, snowman, snowman);
      this.b = snowman.a(snowman);
   }

   public int b() {
      return this.c;
   }

   public alz c() {
      return this.b;
   }

   private afh e() {
      return this.b.c();
   }

   private int f() {
      return this.b.c().c(this.b);
   }

   public int d() {
      return this.d;
   }

   public void b(int var1) {
      this.d = snowman;
   }

   @Override
   public String toString() {
      String snowman;
      if (this.a >= 3) {
         jy snowmanx = afh.c.c(this.e());
         snowman = snowmanx == null ? "null" : snowmanx.toString();
         if (this.c > 1) {
            snowman = this.c + "*" + snowman;
         }
      } else {
         snowman = Integer.toString(afh.a(this.e()));
         if (this.c > 1) {
            snowman = this.c + "x" + snowman;
         }
      }

      int snowmanx = this.f();
      if (snowmanx > 0) {
         snowman = snowman + ":" + snowmanx;
      }

      return snowman;
   }
}
