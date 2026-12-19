import java.util.List;

public class yq extends zw {
   public yq() {
      this.h = 1;
      this.a(yz.e);
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      float snowman = 1.0F;
      float snowmanx = snowman.B + (snowman.z - snowman.B) * snowman;
      float snowmanxx = snowman.A + (snowman.y - snowman.A) * snowman;
      double snowmanxxx = snowman.p + (snowman.s - snowman.p) * snowman;
      double snowmanxxxx = snowman.q + (snowman.t - snowman.q) * snowman + snowman.aS();
      double snowmanxxxxx = snowman.r + (snowman.u - snowman.r) * snowman;
      aui snowmanxxxxxx = new aui(snowmanxxx, snowmanxxxx, snowmanxxxxx);
      float snowmanxxxxxxx = ns.b(-snowmanxx * (float) (Math.PI / 180.0) - (float) Math.PI);
      float snowmanxxxxxxxx = ns.a(-snowmanxx * (float) (Math.PI / 180.0) - (float) Math.PI);
      float snowmanxxxxxxxxx = -ns.b(-snowmanx * (float) (Math.PI / 180.0));
      float snowmanxxxxxxxxxx = ns.a(-snowmanx * (float) (Math.PI / 180.0));
      float snowmanxxxxxxxxxxx = snowmanxxxxxxxx * snowmanxxxxxxxxx;
      float snowmanxxxxxxxxxxxx = snowmanxxxxxxx * snowmanxxxxxxxxx;
      double snowmanxxxxxxxxxxxxx = 5.0;
      aui snowmanxxxxxxxxxxxxxx = snowmanxxxxxx.b(snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxx * snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx);
      auh snowmanxxxxxxxxxxxxxxx = snowman.a(snowmanxxxxxx, snowmanxxxxxxxxxxxxxx, true);
      if (snowmanxxxxxxxxxxxxxxx == null) {
         return snowman;
      } else {
         aui snowmanxxxxxxxxxxxxxxxx = snowman.d(snowman);
         boolean snowmanxxxxxxxxxxxxxxxxx = false;
         float snowmanxxxxxxxxxxxxxxxxxx = 1.0F;
         List<pk> snowmanxxxxxxxxxxxxxxxxxxx = snowman.b(
            snowman,
            snowman.aR()
               .a(snowmanxxxxxxxxxxxxxxxx.a * snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx.b * snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx.c * snowmanxxxxxxxxxxxxx)
               .b(snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx)
         );

         for (int snowmanxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxx.size(); snowmanxxxxxxxxxxxxxxxxxxxx++) {
            pk snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx.get(snowmanxxxxxxxxxxxxxxxxxxxx);
            if (snowmanxxxxxxxxxxxxxxxxxxxxx.ad()) {
               float snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.ao();
               aug snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.aR().b(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx);
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxx)) {
                  snowmanxxxxxxxxxxxxxxxxx = true;
               }
            }
         }

         if (snowmanxxxxxxxxxxxxxxxxx) {
            return snowman;
         } else {
            if (snowmanxxxxxxxxxxxxxxx.a == auh.a.b) {
               cj snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.a();
               if (snowman.p(snowmanxxxxxxxxxxxxxxxxxxxxx).c() == afi.aH) {
                  snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.b();
               }

               ux snowmanxxxxxxxxxxxxxxxxxxxxxx = new ux(snowman, snowmanxxxxxxxxxxxxxxxxxxxxx.n() + 0.5F, snowmanxxxxxxxxxxxxxxxxxxxxx.o() + 1.0F, snowmanxxxxxxxxxxxxxxxxxxxxx.p() + 0.5F);
               snowmanxxxxxxxxxxxxxxxxxxxxxx.y = ((ns.c(snowman.y * 4.0F / 360.0F + 0.5) & 3) - 1) * 90;
               if (!snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx.aR().b(-0.1, -0.1, -0.1)).isEmpty()) {
                  return snowman;
               }

               if (!snowman.D) {
                  snowman.d(snowmanxxxxxxxxxxxxxxxxxxxxxx);
               }

               if (!snowman.bA.d) {
                  snowman.b--;
               }

               snowman.b(na.ad[zw.b(this)]);
            }

            return snowman;
         }
      }
   }
}
