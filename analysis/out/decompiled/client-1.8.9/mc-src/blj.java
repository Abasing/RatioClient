public class blj implements blb<uk> {
   private static final jy a = new jy("textures/entity/wither/wither_armor.png");
   private final bkj b;
   private final bcl c = new bcl(0.5F);

   public blj(bkj var1) {
      this.b = ☃;
   }

   public void a(uk var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (☃.cm()) {
         bfl.a(!☃.ax());
         this.b.a(a);
         bfl.n(5890);
         bfl.D();
         float ☃ = ☃.W + ☃;
         float ☃x = ns.b(☃ * 0.02F) * 3.0F;
         float ☃xx = ☃ * 0.01F;
         bfl.b(☃x, ☃xx, 0.0F);
         bfl.n(5888);
         bfl.l();
         float ☃xxx = 0.5F;
         bfl.c(☃xxx, ☃xxx, ☃xxx, 1.0F);
         bfl.f();
         bfl.b(1, 1);
         this.c.a(☃, ☃, ☃, ☃);
         this.c.a(this.b.b());
         this.c.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
         bfl.n(5890);
         bfl.D();
         bfl.n(5888);
         bfl.e();
         bfl.k();
      }
   }

   @Override
   public boolean b() {
      return false;
   }
}
