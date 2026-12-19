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
      if (!super.a(☃, ☃)) {
         return false;
      } else {
         zx ☃ = null;

         for (int ☃x = 0; ☃x < ☃.o_() && ☃ == null; ☃x++) {
            zx ☃xx = ☃.a(☃x);
            if (☃xx != null && ☃xx.b() == zy.bd) {
               ☃ = ☃xx;
            }
         }

         if (☃ == null) {
            return false;
         } else {
            atg ☃xx = zy.bd.a(☃, ☃);
            return ☃xx == null ? false : ☃xx.e < 4;
         }
      }
   }

   @Override
   public zx a(xp var1) {
      zx ☃ = null;

      for (int ☃x = 0; ☃x < ☃.o_() && ☃ == null; ☃x++) {
         zx ☃xx = ☃.a(☃x);
         if (☃xx != null && ☃xx.b() == zy.bd) {
            ☃ = ☃xx;
         }
      }

      ☃ = ☃.k();
      ☃.b = 1;
      if (☃.o() == null) {
         ☃.d(new dn());
      }

      ☃.o().a("map_is_scaling", true);
      return ☃;
   }
}
