public class ey extends es {
   private final String b;

   public ey(String var1) {
      this.b = ☃;
   }

   public String g() {
      return this.b;
   }

   @Override
   public String e() {
      return this.b;
   }

   public ey h() {
      ey ☃ = new ey(this.b);
      ☃.a(this.b().m());

      for (eu ☃x : this.a()) {
         ☃.a(☃x.f());
      }

      return ☃;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof ey)) {
         return false;
      } else {
         ey ☃ = (ey)☃;
         return this.b.equals(☃.b) && super.equals(☃);
      }
   }

   @Override
   public String toString() {
      return "SelectorComponent{pattern='" + this.b + '\'' + ", siblings=" + this.a + ", style=" + this.b() + '}';
   }
}
