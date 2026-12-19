public class fa extends es {
   private final String b;

   public fa(String var1) {
      this.b = snowman;
   }

   public String g() {
      return this.b;
   }

   @Override
   public String e() {
      return this.b;
   }

   public fa h() {
      fa snowman = new fa(this.b);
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
      } else if (!(snowman instanceof fa)) {
         return false;
      } else {
         fa snowman = (fa)snowman;
         return this.b.equals(snowman.g()) && super.equals(snowman);
      }
   }

   @Override
   public String toString() {
      return "TextComponent{text='" + this.b + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
   }
}
