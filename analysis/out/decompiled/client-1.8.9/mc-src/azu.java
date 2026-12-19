import java.util.List;

public abstract class azu extends awd {
   protected final ave u;
   protected final List<azp> v;

   public azu(ave var1, int var2, int var3, List<azp> var4) {
      super(☃, ☃, ☃, 32, ☃ - 55 + 4, 36);
      this.u = ☃;
      this.v = ☃;
      this.k = false;
      this.a(true, (int)(☃.k.a * 1.5F));
   }

   @Override
   protected void a(int var1, int var2, bfx var3) {
      String ☃ = a.t + "" + a.r + this.e();
      this.u.k.a(☃, ☃ + this.b / 2 - this.u.k.a(☃) / 2, Math.min(this.d + 3, ☃), 16777215);
   }

   protected abstract String e();

   public List<azp> f() {
      return this.v;
   }

   @Override
   protected int b() {
      return this.f().size();
   }

   public azp c(int var1) {
      return this.f().get(☃);
   }

   @Override
   public int c() {
      return this.b;
   }

   @Override
   protected int d() {
      return this.f - 6;
   }
}
