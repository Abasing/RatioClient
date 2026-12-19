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
      if (☃.length < 8) {
         throw new cf("commands.particle.usage");
      } else {
         boolean ☃ = false;
         cy ☃x = null;

         for (cy ☃xx : cy.values()) {
            if (☃xx.f()) {
               if (☃[0].startsWith(☃xx.b())) {
                  ☃ = true;
                  ☃x = ☃xx;
                  break;
               }
            } else if (☃[0].equals(☃xx.b())) {
               ☃ = true;
               ☃x = ☃xx;
               break;
            }
         }

         if (!☃) {
            throw new bz("commands.particle.notFound", ☃[0]);
         } else {
            String ☃xxx = ☃[0];
            aui ☃xxxx = ☃.d();
            double ☃xxxxx = (float)b(☃xxxx.a, ☃[1], true);
            double ☃xxxxxx = (float)b(☃xxxx.b, ☃[2], true);
            double ☃xxxxxxx = (float)b(☃xxxx.c, ☃[3], true);
            double ☃xxxxxxxx = (float)c(☃[4]);
            double ☃xxxxxxxxx = (float)c(☃[5]);
            double ☃xxxxxxxxxx = (float)c(☃[6]);
            double ☃xxxxxxxxxxx = (float)c(☃[7]);
            int ☃xxxxxxxxxxxx = 0;
            if (☃.length > 8) {
               ☃xxxxxxxxxxxx = a(☃[8], 0);
            }

            boolean ☃xxxxxxxxxxxxx = false;
            if (☃.length > 9 && "force".equals(☃[9])) {
               ☃xxxxxxxxxxxxx = true;
            }

            adm ☃xxxxxxxxxxxxxx = ☃.e();
            if (☃xxxxxxxxxxxxxx instanceof le) {
               le ☃xxxxxxxxxxxxxxx = (le)☃xxxxxxxxxxxxxx;
               int[] ☃xxxxxxxxxxxxxxxx = new int[☃x.d()];
               if (☃x.f()) {
                  String[] ☃xxxxxxxxxxxxxxxxx = ☃[0].split("_", 3);

                  for (int ☃xxxxxxxxxxxxxxxxxx = 1; ☃xxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxx.length; ☃xxxxxxxxxxxxxxxxxx++) {
                     try {
                        ☃xxxxxxxxxxxxxxxx[☃xxxxxxxxxxxxxxxxxx - 1] = Integer.parseInt(☃xxxxxxxxxxxxxxxxx[☃xxxxxxxxxxxxxxxxxx]);
                     } catch (NumberFormatException var29) {
                        throw new bz("commands.particle.notFound", ☃[0]);
                     }
                  }
               }

               ☃xxxxxxxxxxxxxxx.a(
                  ☃x, ☃xxxxxxxxxxxxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx
               );
               a(☃, this, "commands.particle.success", new Object[]{☃xxx, Math.max(☃xxxxxxxxxxxx, 1)});
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, cy.a());
      } else if (☃.length > 1 && ☃.length <= 4) {
         return a(☃, 1, ☃);
      } else {
         return ☃.length == 10 ? a(☃, new String[]{"normal", "force"}) : null;
      }
   }
}
