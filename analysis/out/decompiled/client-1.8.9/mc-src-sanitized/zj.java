public class zj extends zw {
   public zj() {
      this.a(yz.f);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      alz snowman = snowman.p(snowman);
      if (!snowman.a(snowman.a(snowman), snowman, snowman) || snowman.c() != afi.bG || snowman.b(ago.b)) {
         return false;
      } else if (snowman.D) {
         return true;
      } else {
         snowman.a(snowman, snowman.a(ago.b, true), 2);
         snowman.e(snowman, afi.bG);
         snowman.b--;

         for (int snowmanx = 0; snowmanx < 16; snowmanx++) {
            double snowmanxx = snowman.n() + (5.0F + g.nextFloat() * 6.0F) / 16.0F;
            double snowmanxxx = snowman.o() + 0.8125F;
            double snowmanxxxx = snowman.p() + (5.0F + g.nextFloat() * 6.0F) / 16.0F;
            double snowmanxxxxx = 0.0;
            double snowmanxxxxxx = 0.0;
            double snowmanxxxxxxx = 0.0;
            snowman.a(cy.l, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
         }

         cq snowmanx = snowman.b(ago.a);
         int snowmanxx = 0;
         int snowmanxxx = 0;
         boolean snowmanxxxx = false;
         boolean snowmanxxxxx = true;
         cq snowmanxxxxxx = snowmanx.e();

         for (int snowmanxxxxxxx = -2; snowmanxxxxxxx <= 2; snowmanxxxxxxx++) {
            cj snowmanxxxxxxxx = snowman.a(snowmanxxxxxx, snowmanxxxxxxx);
            alz snowmanxxxxxxxxx = snowman.p(snowmanxxxxxxxx);
            if (snowmanxxxxxxxxx.c() == afi.bG) {
               if (!snowmanxxxxxxxxx.b(ago.b)) {
                  snowmanxxxxx = false;
                  break;
               }

               snowmanxxx = snowmanxxxxxxx;
               if (!snowmanxxxx) {
                  snowmanxx = snowmanxxxxxxx;
                  snowmanxxxx = true;
               }
            }
         }

         if (snowmanxxxxx && snowmanxxx == snowmanxx + 2) {
            cj snowmanxxxxxxxx = snowman.a(snowmanx, 4);

            for (int snowmanxxxxxxxxx = snowmanxx; snowmanxxxxxxxxx <= snowmanxxx; snowmanxxxxxxxxx++) {
               cj snowmanxxxxxxxxxx = snowmanxxxxxxxx.a(snowmanxxxxxx, snowmanxxxxxxxxx);
               alz snowmanxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxx);
               if (snowmanxxxxxxxxxxx.c() != afi.bG || !snowmanxxxxxxxxxxx.b(ago.b)) {
                  snowmanxxxxx = false;
                  break;
               }
            }

            for (int snowmanxxxxxxxxxx = snowmanxx - 1; snowmanxxxxxxxxxx <= snowmanxxx + 1; snowmanxxxxxxxxxx += 4) {
               snowmanxxxxxxxx = snowman.a(snowmanxxxxxx, snowmanxxxxxxxxxx);

               for (int snowmanxxxxxxxxxxx = 1; snowmanxxxxxxxxxxx <= 3; snowmanxxxxxxxxxxx++) {
                  cj snowmanxxxxxxxxxxxx = snowmanxxxxxxxx.a(snowmanx, snowmanxxxxxxxxxxx);
                  alz snowmanxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxx);
                  if (snowmanxxxxxxxxxxxxx.c() != afi.bG || !snowmanxxxxxxxxxxxxx.b(ago.b)) {
                     snowmanxxxxx = false;
                     break;
                  }
               }
            }

            if (snowmanxxxxx) {
               for (int snowmanxxxxxxxxxx = snowmanxx; snowmanxxxxxxxxxx <= snowmanxxx; snowmanxxxxxxxxxx++) {
                  snowmanxxxxxxxx = snowman.a(snowmanxxxxxx, snowmanxxxxxxxxxx);

                  for (int snowmanxxxxxxxxxxxx = 1; snowmanxxxxxxxxxxxx <= 3; snowmanxxxxxxxxxxxx++) {
                     cj snowmanxxxxxxxxxxxxx = snowmanxxxxxxxx.a(snowmanx, snowmanxxxxxxxxxxxx);
                     snowman.a(snowmanxxxxxxxxxxxxx, afi.bF.Q(), 2);
                  }
               }
            }
         }

         return true;
      }
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      auh snowman = this.a(snowman, snowman, false);
      if (snowman != null && snowman.a == auh.a.b && snowman.p(snowman.a()).c() == afi.bG) {
         return snowman;
      } else {
         if (!snowman.D) {
            cj snowmanx = snowman.a("Stronghold", new cj(snowman));
            if (snowmanx != null) {
               wr snowmanxx = new wr(snowman, snowman.s, snowman.t, snowman.u);
               snowmanxx.a(snowmanx);
               snowman.d(snowmanxx);
               snowman.a((pk)snowman, "random.bow", 0.5F, 0.4F / (g.nextFloat() * 0.4F + 0.8F));
               snowman.a(null, 1002, new cj(snowman), 0);
               if (!snowman.bA.d) {
                  snowman.b--;
               }

               snowman.b(na.ad[zw.b(this)]);
            }
         }

         return snowman;
      }
   }
}
