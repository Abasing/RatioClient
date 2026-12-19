import java.util.List;

public class ev {
   public static eu a(m var0, eu var1, pk var2) throws bz {
      eu ☃ = null;
      if (☃ instanceof ex) {
         ex ☃x = (ex)☃;
         String ☃xx = ☃x.g();
         if (o.b(☃xx)) {
            List<pk> ☃xxx = o.b(☃, ☃xx, pk.class);
            if (☃xxx.size() != 1) {
               throw new ca();
            }

            ☃xx = ☃xxx.get(0).e_();
         }

         ☃ = ☃ != null && ☃xx.equals("*") ? new ex(☃.e_(), ☃x.h()) : new ex(☃xx, ☃x.h());
         ((ex)☃).b(☃x.e());
      } else if (☃ instanceof ey) {
         String ☃x = ((ey)☃).g();
         ☃ = o.b(☃, ☃x);
         if (☃ == null) {
            ☃ = new fa("");
         }
      } else if (☃ instanceof fa) {
         ☃ = new fa(((fa)☃).g());
      } else {
         if (!(☃ instanceof fb)) {
            return ☃;
         }

         Object[] ☃x = ((fb)☃).j();

         for (int ☃xx = 0; ☃xx < ☃x.length; ☃xx++) {
            Object ☃xxx = ☃x[☃xx];
            if (☃xxx instanceof eu) {
               ☃x[☃xx] = a(☃, (eu)☃xxx, ☃);
            }
         }

         ☃ = new fb(((fb)☃).i(), ☃x);
      }

      ez ☃x = ☃.b();
      if (☃x != null) {
         ☃.a(☃x.m());
      }

      for (eu ☃xxx : ☃.a()) {
         ☃.a(a(☃, ☃xxx, ☃));
      }

      return ☃;
   }
}
