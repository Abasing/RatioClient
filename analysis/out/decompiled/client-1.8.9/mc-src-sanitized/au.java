import java.util.List;

public class au extends i {
   @Override
   public String c() {
      return "particle";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.particle.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 8) {
         throw new cf("commands.particle.usage");
      } else {
         boolean snowman = false;
         cy snowmanx = null;

         for (cy snowmanxx : cy.values()) {
            if (snowmanxx.f()) {
               if (snowman[0].startsWith(snowmanxx.b())) {
                  snowman = true;
                  snowmanx = snowmanxx;
                  break;
               }
            } else if (snowman[0].equals(snowmanxx.b())) {
               snowman = true;
               snowmanx = snowmanxx;
               break;
            }
         }

         if (!snowman) {
            throw new bz("commands.particle.notFound", snowman[0]);
         } else {
            String snowmanxxx = snowman[0];
            aui snowmanxxxx = snowman.d();
            double snowmanxxxxx = (float)b(snowmanxxxx.a, snowman[1], true);
            double snowmanxxxxxx = (float)b(snowmanxxxx.b, snowman[2], true);
            double snowmanxxxxxxx = (float)b(snowmanxxxx.c, snowman[3], true);
            double snowmanxxxxxxxx = (float)c(snowman[4]);
            double snowmanxxxxxxxxx = (float)c(snowman[5]);
            double snowmanxxxxxxxxxx = (float)c(snowman[6]);
            double snowmanxxxxxxxxxxx = (float)c(snowman[7]);
            int snowmanxxxxxxxxxxxx = 0;
            if (snowman.length > 8) {
               snowmanxxxxxxxxxxxx = a(snowman[8], 0);
            }

            boolean snowmanxxxxxxxxxxxxx = false;
            if (snowman.length > 9 && "force".equals(snowman[9])) {
               snowmanxxxxxxxxxxxxx = true;
            }

            adm snowmanxxxxxxxxxxxxxx = snowman.e();
            if (snowmanxxxxxxxxxxxxxx instanceof le) {
               le snowmanxxxxxxxxxxxxxxx = (le)snowmanxxxxxxxxxxxxxx;
               int[] snowmanxxxxxxxxxxxxxxxx = new int[snowmanx.d()];
               if (snowmanx.f()) {
                  String[] snowmanxxxxxxxxxxxxxxxxx = snowman[0].split("_", 3);

                  for (int snowmanxxxxxxxxxxxxxxxxxx = 1; snowmanxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxx.length; snowmanxxxxxxxxxxxxxxxxxx++) {
                     try {
                        snowmanxxxxxxxxxxxxxxxx[snowmanxxxxxxxxxxxxxxxxxx - 1] = Integer.parseInt(snowmanxxxxxxxxxxxxxxxxx[snowmanxxxxxxxxxxxxxxxxxx]);
                     } catch (NumberFormatException var29) {
                        throw new bz("commands.particle.notFound", snowman[0]);
                     }
                  }
               }

               snowmanxxxxxxxxxxxxxxx.a(
                  snowmanx, snowmanxxxxxxxxxxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx
               );
               a(snowman, this, "commands.particle.success", new Object[]{snowmanxxx, Math.max(snowmanxxxxxxxxxxxx, 1)});
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, cy.a());
      } else if (snowman.length > 1 && snowman.length <= 4) {
         return a(snowman, 1, snowman);
      } else {
         return snowman.length == 10 ? a(snowman, new String[]{"normal", "force"}) : null;
      }
   }
}
