public class ey extends es {
   private final String b;

   public ey(String var1) {
      this.b = snowman;
   }

   public String g() {
      return this.b;
   }

   @Override
   public String e() {
      return this.b;
   }

   public ey h() {
      ey snowman = new ey(this.b);
      snowman.a(this.b().m());

      for (eu snowmanx : this.a()) {
         snowman.a(snowmanx.f());
      }

      return snowman;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof ey)) {
         return false;
      } else {
         ey snowman = (ey)snowman;
         return this.b.equals(snowman.b) && super.equals(snowman);
      }
   }

   @Override
   public String toString() {
      return "SelectorComponent{pattern='" + this.b + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
   }
}
