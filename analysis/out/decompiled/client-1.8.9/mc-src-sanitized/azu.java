import java.util.List;

public abstract class azu extends awd {
   protected final ave u;
   protected final List<azp> v;

   public azu(ave var1, int var2, int var3, List<azp> var4) {
      super(snowman, snowman, snowman, 32, snowman - 55 + 4, 36);
      this.u = snowman;
      this.v = snowman;
      this.k = false;
      this.a(true, (int)(snowman.k.a * 1.5F));
   }

   @Override
   protected void a(int var1, int var2, bfx var3) {
      String snowman = a.t + "" + a.r + this.e();
      this.u.k.a(snowman, snowman + this.b / 2 - this.u.k.a(snowman) / 2, Math.min(this.d + 3, snowman), 16777215);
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
      return this.f().get(snowman);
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
