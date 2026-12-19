public class ade {
   private cj a;
   private afh b;
   private int c;
   private int d;

   public ade(cj var1, afh var2, int var3, int var4) {
      this.a = snowman;
      this.c = snowman;
      this.d = snowman;
      this.b = snowman;
   }

   public cj a() {
      return this.a;
   }

   public int b() {
      return this.c;
   }

   public int c() {
      return this.d;
   }

   public afh d() {
      return this.b;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(snowman instanceof ade)) {
         return false;
      } else {
         ade snowman = (ade)snowman;
         return this.a.equals(snowman.a) && this.c == snowman.c && this.d == snowman.d && this.b == snowman.b;
      }
   }

   @Override
   public String toString() {
      return "TE(" + this.a + ")," + this.c + "," + this.d + "," + this.b;
   }
}
