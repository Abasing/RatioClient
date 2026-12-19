public class abq extends abv {
   public abq() {
      super(
         3,
         3,
         new zx[]{
            new zx(zy.aK), new zx(zy.aK), new zx(zy.aK), new zx(zy.aK), new zx(zy.bd, 0, 32767), new zx(zy.aK), new zx(zy.aK), new zx(zy.aK), new zx(zy.aK)
         },
         new zx(zy.bV, 0, 0)
      );
   }

   @Override
   public boolean a(xp var1, adm var2) {
      if (!super.a(snowman, snowman)) {
         return false;
      } else {
         zx snowman = null;

         for (int snowmanx = 0; snowmanx < snowman.o_() && snowman == null; snowmanx++) {
            zx snowmanxx = snowman.a(snowmanx);
            if (snowmanxx != null && snowmanxx.b() == zy.bd) {
               snowman = snowmanxx;
            }
         }

         if (snowman == null) {
            return false;
         } else {
            atg snowmanxx = zy.bd.a(snowman, snowman);
            return snowmanxx == null ? false : snowmanxx.e < 4;
         }
      }
   }

   @Override
   public zx a(xp var1) {
      zx snowman = null;

      for (int snowmanx = 0; snowmanx < snowman.o_() && snowman == null; snowmanx++) {
         zx snowmanxx = snowman.a(snowmanx);
         if (snowmanxx != null && snowmanxx.b() == zy.bd) {
            snowman = snowmanxx;
         }
      }

      snowman = snowman.k();
      snowman.b = 1;
      if (snowman.o() == null) {
         snowman.d(new dn());
      }

      snowman.o().a("map_is_scaling", true);
      return snowman;
   }
}
