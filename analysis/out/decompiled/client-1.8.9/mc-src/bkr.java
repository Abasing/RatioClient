public class bkr implements blb<vn> {
   private static final jy a = new jy("textures/entity/creeper/creeper_armor.png");
   private final bio b;
   private final bbc c = new bbc(2.0F);

   public bkr(bio var1) {
      this.b = ☃;
   }

   public void a(vn var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (☃.n()) {
         boolean ☃ = ☃.ax();
         bfl.a(!☃);
         this.b.a(a);
         bfl.n(5890);
         bfl.D();
         float ☃x = ☃.W + ☃;
         bfl.b(☃x * 0.01F, ☃x * 0.01F, 0.0F);
         bfl.n(5888);
         bfl.l();
         float ☃xx = 0.5F;
         bfl.c(☃xx, ☃xx, ☃xx, 1.0F);
         bfl.f();
         bfl.b(1, 1);
         this.c.a(this.b.b());
         this.c.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
         bfl.n(5890);
         bfl.D();
         bfl.n(5888);
         bfl.e();
         bfl.k();
         bfl.a(☃);
      }
   }

   @Override
   public boolean b() {
      return false;
   }
}
