public class blc implements blb<tv> {
   private static final jy a = new jy("textures/entity/sheep/sheep_fur.png");
   private final bjv b;
   private final bbv c = new bbv();

   public blc(bjv var1) {
      this.b = ☃;
   }

   public void a(tv var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!☃.cm() && !☃.ax()) {
         this.b.a(a);
         if (☃.l_() && "jeb_".equals(☃.aM())) {
            int ☃ = 25;
            int ☃x = ☃.W / 25 + ☃.F();
            int ☃xx = zd.values().length;
            int ☃xxx = ☃x % ☃xx;
            int ☃xxxx = (☃x + 1) % ☃xx;
            float ☃xxxxx = (☃.W % 25 + ☃) / 25.0F;
            float[] ☃xxxxxx = tv.a(zd.b(☃xxx));
            float[] ☃xxxxxxx = tv.a(zd.b(☃xxxx));
            bfl.c(
               ☃xxxxxx[0] * (1.0F - ☃xxxxx) + ☃xxxxxxx[0] * ☃xxxxx,
               ☃xxxxxx[1] * (1.0F - ☃xxxxx) + ☃xxxxxxx[1] * ☃xxxxx,
               ☃xxxxxx[2] * (1.0F - ☃xxxxx) + ☃xxxxxxx[2] * ☃xxxxx
            );
         } else {
            float[] ☃ = tv.a(☃.cl());
            bfl.c(☃[0], ☃[1], ☃[2]);
         }

         this.c.a(this.b.b());
         this.c.a(☃, ☃, ☃, ☃);
         this.c.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   @Override
   public boolean b() {
      return true;
   }
}
