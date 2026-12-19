import java.util.List;

public class yq extends zw {
   public yq() {
      this.h = 1;
      this.a(yz.e);
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      float ☃ = 1.0F;
      float ☃x = ☃.B + (☃.z - ☃.B) * ☃;
      float ☃xx = ☃.A + (☃.y - ☃.A) * ☃;
      double ☃xxx = ☃.p + (☃.s - ☃.p) * ☃;
      double ☃xxxx = ☃.q + (☃.t - ☃.q) * ☃ + ☃.aS();
      double ☃xxxxx = ☃.r + (☃.u - ☃.r) * ☃;
      aui ☃xxxxxx = new aui(☃xxx, ☃xxxx, ☃xxxxx);
      float ☃xxxxxxx = ns.b(-☃xx * (float) (Math.PI / 180.0) - (float) Math.PI);
      float ☃xxxxxxxx = ns.a(-☃xx * (float) (Math.PI / 180.0) - (float) Math.PI);
      float ☃xxxxxxxxx = -ns.b(-☃x * (float) (Math.PI / 180.0));
      float ☃xxxxxxxxxx = ns.a(-☃x * (float) (Math.PI / 180.0));
      float ☃xxxxxxxxxxx = ☃xxxxxxxx * ☃xxxxxxxxx;
      float ☃xxxxxxxxxxxx = ☃xxxxxxx * ☃xxxxxxxxx;
      double ☃xxxxxxxxxxxxx = 5.0;
      aui ☃xxxxxxxxxxxxxx = ☃xxxxxx.b(☃xxxxxxxxxxx * ☃xxxxxxxxxxxxx, ☃xxxxxxxxxx * ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxxx);
      auh ☃xxxxxxxxxxxxxxx = ☃.a(☃xxxxxx, ☃xxxxxxxxxxxxxx, true);
      if (☃xxxxxxxxxxxxxxx == null) {
         return ☃;
      } else {
         aui ☃xxxxxxxxxxxxxxxx = ☃.d(☃);
         boolean ☃xxxxxxxxxxxxxxxxx = false;
         float ☃xxxxxxxxxxxxxxxxxx = 1.0F;
         List<pk> ☃xxxxxxxxxxxxxxxxxxx = ☃.b(
            ☃,
            ☃.aR()
               .a(☃xxxxxxxxxxxxxxxx.a * ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx.b * ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx.c * ☃xxxxxxxxxxxxx)
               .b(☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx)
         );

         for (int ☃xxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxx.size(); ☃xxxxxxxxxxxxxxxxxxxx++) {
            pk ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx.get(☃xxxxxxxxxxxxxxxxxxxx);
            if (☃xxxxxxxxxxxxxxxxxxxxx.ad()) {
               float ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.ao();
               aug ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.aR().b(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx);
               if (☃xxxxxxxxxxxxxxxxxxxxxxx.a(☃xxxxxx)) {
                  ☃xxxxxxxxxxxxxxxxx = true;
               }
            }
         }

         if (☃xxxxxxxxxxxxxxxxx) {
            return ☃;
         } else {
            if (☃xxxxxxxxxxxxxxx.a == auh.a.b) {
               cj ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.a();
               if (☃.p(☃xxxxxxxxxxxxxxxxxxxxx).c() == afi.aH) {
                  ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.b();
               }

               ux ☃xxxxxxxxxxxxxxxxxxxxxx = new ux(☃, ☃xxxxxxxxxxxxxxxxxxxxx.n() + 0.5F, ☃xxxxxxxxxxxxxxxxxxxxx.o() + 1.0F, ☃xxxxxxxxxxxxxxxxxxxxx.p() + 0.5F);
               ☃xxxxxxxxxxxxxxxxxxxxxx.y = ((ns.c(☃.y * 4.0F / 360.0F + 0.5) & 3) - 1) * 90;
               if (!☃.a(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx.aR().b(-0.1, -0.1, -0.1)).isEmpty()) {
                  return ☃;
               }

               if (!☃.D) {
                  ☃.d(☃xxxxxxxxxxxxxxxxxxxxxx);
               }

               if (!☃.bA.d) {
                  ☃.b--;
               }

               ☃.b(na.ad[zw.b(this)]);
            }

            return ☃;
         }
      }
   }
}
