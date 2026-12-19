public class blc implements blb<tv> {
   private static final jy a = new jy("textures/entity/sheep/sheep_fur.png");
   private final bjv b;
   private final bbv c = new bbv();

   public blc(bjv var1) {
      this.b = snowman;
   }

   public void a(tv var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!snowman.cm() && !snowman.ax()) {
         this.b.a(a);
         if (snowman.l_() && "jeb_".equals(snowman.aM())) {
            int snowman = 25;
            int snowmanx = snowman.W / 25 + snowman.F();
            int snowmanxx = zd.values().length;
            int snowmanxxx = snowmanx % snowmanxx;
            int snowmanxxxx = (snowmanx + 1) % snowmanxx;
            float snowmanxxxxx = (snowman.W % 25 + snowman) / 25.0F;
            float[] snowmanxxxxxx = tv.a(zd.b(snowmanxxx));
            float[] snowmanxxxxxxx = tv.a(zd.b(snowmanxxxx));
            bfl.c(
               snowmanxxxxxx[0] * (1.0F - snowmanxxxxx) + snowmanxxxxxxx[0] * snowmanxxxxx,
               snowmanxxxxxx[1] * (1.0F - snowmanxxxxx) + snowmanxxxxxxx[1] * snowmanxxxxx,
               snowmanxxxxxx[2] * (1.0F - snowmanxxxxx) + snowmanxxxxxxx[2] * snowmanxxxxx
            );
         } else {
            float[] snowman = tv.a(snowman.cl());
            bfl.c(snowman[0], snowman[1], snowman[2]);
         }

         this.c.a(this.b.b());
         this.c.a(snowman, snowman, snowman, snowman);
         this.c.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public boolean b() {
      return true;
   }
}
