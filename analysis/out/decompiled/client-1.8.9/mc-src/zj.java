public class zj extends zw {
   public zj() {
      this.a(yz.f);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      alz ☃ = ☃.p(☃);
      if (!☃.a(☃.a(☃), ☃, ☃) || ☃.c() != afi.bG || ☃.b(ago.b)) {
         return false;
      } else if (☃.D) {
         return true;
      } else {
         ☃.a(☃, ☃.a(ago.b, true), 2);
         ☃.e(☃, afi.bG);
         ☃.b--;

         for (int ☃x = 0; ☃x < 16; ☃x++) {
            double ☃xx = ☃.n() + (5.0F + g.nextFloat() * 6.0F) / 16.0F;
            double ☃xxx = ☃.o() + 0.8125F;
            double ☃xxxx = ☃.p() + (5.0F + g.nextFloat() * 6.0F) / 16.0F;
            double ☃xxxxx = 0.0;
            double ☃xxxxxx = 0.0;
            double ☃xxxxxxx = 0.0;
            ☃.a(cy.l, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
         }

         cq ☃x = ☃.b(ago.a);
         int ☃xx = 0;
         int ☃xxx = 0;
         boolean ☃xxxx = false;
         boolean ☃xxxxx = true;
         cq ☃xxxxxx = ☃x.e();

         for (int ☃xxxxxxx = -2; ☃xxxxxxx <= 2; ☃xxxxxxx++) {
            cj ☃xxxxxxxx = ☃.a(☃xxxxxx, ☃xxxxxxx);
            alz ☃xxxxxxxxx = ☃.p(☃xxxxxxxx);
            if (☃xxxxxxxxx.c() == afi.bG) {
               if (!☃xxxxxxxxx.b(ago.b)) {
                  ☃xxxxx = false;
                  break;
               }

               ☃xxx = ☃xxxxxxx;
               if (!☃xxxx) {
                  ☃xx = ☃xxxxxxx;
                  ☃xxxx = true;
               }
            }
         }

         if (☃xxxxx && ☃xxx == ☃xx + 2) {
            cj ☃xxxxxxxx = ☃.a(☃x, 4);

            for (int ☃xxxxxxxxx = ☃xx; ☃xxxxxxxxx <= ☃xxx; ☃xxxxxxxxx++) {
               cj ☃xxxxxxxxxx = ☃xxxxxxxx.a(☃xxxxxx, ☃xxxxxxxxx);
               alz ☃xxxxxxxxxxx = ☃.p(☃xxxxxxxxxx);
               if (☃xxxxxxxxxxx.c() != afi.bG || !☃xxxxxxxxxxx.b(ago.b)) {
                  ☃xxxxx = false;
                  break;
               }
            }

            for (int ☃xxxxxxxxxx = ☃xx - 1; ☃xxxxxxxxxx <= ☃xxx + 1; ☃xxxxxxxxxx += 4) {
               ☃xxxxxxxx = ☃.a(☃xxxxxx, ☃xxxxxxxxxx);

               for (int ☃xxxxxxxxxxx = 1; ☃xxxxxxxxxxx <= 3; ☃xxxxxxxxxxx++) {
                  cj ☃xxxxxxxxxxxx = ☃xxxxxxxx.a(☃x, ☃xxxxxxxxxxx);
                  alz ☃xxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxx);
                  if (☃xxxxxxxxxxxxx.c() != afi.bG || !☃xxxxxxxxxxxxx.b(ago.b)) {
                     ☃xxxxx = false;
                     break;
                  }
               }
            }

            if (☃xxxxx) {
               for (int ☃xxxxxxxxxx = ☃xx; ☃xxxxxxxxxx <= ☃xxx; ☃xxxxxxxxxx++) {
                  ☃xxxxxxxx = ☃.a(☃xxxxxx, ☃xxxxxxxxxx);

                  for (int ☃xxxxxxxxxxxx = 1; ☃xxxxxxxxxxxx <= 3; ☃xxxxxxxxxxxx++) {
                     cj ☃xxxxxxxxxxxxx = ☃xxxxxxxx.a(☃x, ☃xxxxxxxxxxxx);
                     ☃.a(☃xxxxxxxxxxxxx, afi.bF.Q(), 2);
                  }
               }
            }
         }

         return true;
      }
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      auh ☃ = this.a(☃, ☃, false);
      if (☃ != null && ☃.a == auh.a.b && ☃.p(☃.a()).c() == afi.bG) {
         return ☃;
      } else {
         if (!☃.D) {
            cj ☃x = ☃.a("Stronghold", new cj(☃));
            if (☃x != null) {
               wr ☃xx = new wr(☃, ☃.s, ☃.t, ☃.u);
               ☃xx.a(☃x);
               ☃.d(☃xx);
               ☃.a((pk)☃, "random.bow", 0.5F, 0.4F / (g.nextFloat() * 0.4F + 0.8F));
               ☃.a(null, 1002, new cj(☃), 0);
               if (!☃.bA.d) {
                  ☃.b--;
               }

               ☃.b(na.ad[zw.b(this)]);
            }
         }

         return ☃;
      }
   }
}
