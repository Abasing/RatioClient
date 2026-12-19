public class biq extends biv<uf> {
   private static final jy a = new jy("textures/entity/endercrystal/endercrystal.png");
   private bbo e = new bcp(0.0F, true);

   public biq(biu var1) {
      super(☃);
      this.c = 0.5F;
   }

   public void a(uf var1, double var2, double var4, double var6, float var8, float var9) {
      float ☃ = ☃.a + ☃;
      bfl.E();
      bfl.b((float)☃, (float)☃, (float)☃);
      this.a(a);
      float ☃x = ns.a(☃ * 0.2F) / 2.0F + 0.5F;
      ☃x = ☃x * ☃x + ☃x;
      this.e.a(☃, 0.0F, ☃ * 3.0F, ☃x * 0.2F, 0.0F, 0.0F, 0.0625F);
      bfl.F();
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(uf var1) {
      return a;
   }
}
