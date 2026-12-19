package mc;
import net.badlion.a.R;
import net.badlion.a.abq;
import net.badlion.a.cM;
import net.badlion.client.Wrapper;

public class bge {
   private bmi[] a = new bmi[2];
   private bmi[] b = new bmi[2];

   public bge() {
      this.a();
   }

   protected void a() {
      bmh var1 = ave.A().T();
      this.a[0] = var1.a("minecraft:blocks/lava_still");
      this.a[1] = var1.a("minecraft:blocks/lava_flow");
      this.b[0] = var1.a("minecraft:blocks/water_still");
      this.b[1] = var1.a("minecraft:blocks/water_flow");
   }

   public boolean a(adq var1, alz var2, cj var3, bfd var4) {
      var4.currentFluid = var3;
      ahv var5 = (ahv)var2.c();
      var5.a(var1, var3);
      bmi[] var6 = var5.t() == arm.i ? this.a : this.b;
      int var7 = var5.d(var1, var3);
      float var8 = (var7 >> 16 & 0xFF) / 255.0F;
      float var9 = (var7 >> 8 & 0xFF) / 255.0F;
      float var10 = (var7 & 0xFF) / 255.0F;
      boolean var11 = var5.a(var1, var3.a(), cq.b);
      boolean var12 = var5.a(var1, var3.b(), cq.a);
      boolean[] var13 = new boolean[]{var5.a(var1, var3.c(), cq.c), var5.a(var1, var3.d(), cq.d), var5.a(var1, var3.e(), cq.e), var5.a(var1, var3.f(), cq.f)};
      if (!var11 && !var12 && !var13[0] && !var13[1] && !var13[2] && !var13[3]) {
         return false;
      } else {
         if (var4 instanceof cM) {
            ((cM)var4).c(null);
         }

         boolean var14 = false;
         float var15 = 0.5F;
         float var16 = 1.0F;
         float var17 = 0.8F;
         float var18 = 0.6F;
         arm var19 = var5.t();
         float var20 = this.a(var1, var3, var19);
         float var21 = this.a(var1, var3.d(), var19);
         float var22 = this.a(var1, var3.f().d(), var19);
         float var23 = this.a(var1, var3.f(), var19);
         double var24 = var3.n();
         double var26 = var3.o();
         double var28 = var3.p();
         float var30 = 0.001F;
         float var31 = 1.0F;
         abq var32 = Wrapper.getInstance().getActiveModProfile().getPackTweaks();
         if (var19 != arm.i && var32.isEnabled()) {
            var31 = var32.arq();
         }

         if (var11) {
            var14 = true;
            bmi var33 = var6[0];
            float var34 = (float)ahv.a(var1, var3, var19);
            if (var34 > -999.0F) {
               var33 = var6[1];
            }

            var20 -= var30;
            var21 -= var30;
            var22 -= var30;
            var23 -= var30;
            float var35;
            float var36;
            float var37;
            float var38;
            float var39;
            float var40;
            float var41;
            float var42;
            if (var34 < -999.0F) {
               var35 = var33.a(0.0);
               var39 = var33.b(0.0);
               var36 = var35;
               var40 = var33.b(16.0);
               var37 = var33.a(16.0);
               var41 = var40;
               var38 = var37;
               var42 = var39;
            } else {
               float var43 = ns.a(var34) * 0.25F;
               float var44 = ns.b(var34) * 0.25F;
               float var45 = 8.0F;
               var35 = var33.a((double)(8.0F + (-var44 - var43) * 16.0F));
               var39 = var33.b((double)(8.0F + (-var44 + var43) * 16.0F));
               var36 = var33.a((double)(8.0F + (-var44 + var43) * 16.0F));
               var40 = var33.b((double)(8.0F + (var44 + var43) * 16.0F));
               var37 = var33.a((double)(8.0F + (var44 + var43) * 16.0F));
               var41 = var33.b((double)(8.0F + (var44 - var43) * 16.0F));
               var38 = var33.a((double)(8.0F + (var44 - var43) * 16.0F));
               var42 = var33.b((double)(8.0F + (-var44 - var43) * 16.0F));
            }

            int var76 = var5.c(var1, var3);
            int var77 = var76 >> 16 & 65535;
            int var79 = var76 & 65535;
            float var46 = var16 * var8;
            float var47 = var16 * var9;
            float var48 = var16 * var10;
            if (R.applyBiomeLiquidBlending(
               var5,
               var1,
               var3,
               var4,
               var8,
               var9,
               var10,
               var24,
               var26,
               var20,
               var21,
               var22,
               var23,
               var31,
               var35,
               var36,
               var37,
               var38,
               var39,
               var40,
               var41,
               var42,
               var77,
               var79,
               var28
            )) {
               var4.b(var24 + 0.0, var26 + var20, var28 + 0.0).a(var46, var47, var48, var31).a((double)var35, (double)var39).a(var77, var79).d();
               var4.b(var24 + 0.0, var26 + var21, var28 + 1.0).a(var46, var47, var48, var31).a((double)var36, (double)var40).a(var77, var79).d();
               var4.b(var24 + 1.0, var26 + var22, var28 + 1.0).a(var46, var47, var48, var31).a((double)var37, (double)var41).a(var77, var79).d();
               var4.b(var24 + 1.0, var26 + var23, var28 + 0.0).a(var46, var47, var48, var31).a((double)var38, (double)var42).a(var77, var79).d();
               if (var5.g(var1, var3.a())) {
                  var4.b(var24 + 0.0, var26 + var20, var28 + 0.0).a(var46, var47, var48, var31).a((double)var35, (double)var39).a(var77, var79).d();
                  var4.b(var24 + 1.0, var26 + var23, var28 + 0.0).a(var46, var47, var48, var31).a((double)var38, (double)var42).a(var77, var79).d();
                  var4.b(var24 + 1.0, var26 + var22, var28 + 1.0).a(var46, var47, var48, var31).a((double)var37, (double)var41).a(var77, var79).d();
                  var4.b(var24 + 0.0, var26 + var21, var28 + 1.0).a(var46, var47, var48, var31).a((double)var36, (double)var40).a(var77, var79).d();
               }
            }
         }

         if (var12) {
            float var60 = var6[0].e();
            float var62 = var6[0].f();
            float var64 = var6[0].g();
            float var66 = var6[0].h();
            int var68 = var5.c(var1, var3.b());
            int var70 = var68 >> 16 & 65535;
            int var72 = var68 & 65535;
            var4.b(var24, var26, var28 + 1.0).a(var15, var15, var15, var31).a((double)var60, (double)var66).a(var70, var72).d();
            var4.b(var24, var26, var28).a(var15, var15, var15, var31).a((double)var60, (double)var64).a(var70, var72).d();
            var4.b(var24 + 1.0, var26, var28).a(var15, var15, var15, var31).a((double)var62, (double)var64).a(var70, var72).d();
            var4.b(var24 + 1.0, var26, var28 + 1.0).a(var15, var15, var15, var31).a((double)var62, (double)var66).a(var70, var72).d();
            var14 = true;
         }

         for (int var61 = 0; var61 < 4; var61++) {
            int var63 = 0;
            int var65 = 0;
            if (var61 == 0) {
               var65--;
            }

            if (var61 == 1) {
               var65++;
            }

            if (var61 == 2) {
               var63--;
            }

            if (var61 == 3) {
               var63++;
            }

            cj var67 = var3.a(var63, 0, var65);
            bmi var69 = var6[1];
            if (var13[var61]) {
               float var71;
               float var73;
               double var74;
               double var75;
               double var78;
               double var80;
               if (var61 == 0) {
                  var71 = var20;
                  var73 = var23;
                  var74 = var24;
                  var78 = var24 + 1.0;
                  var75 = var28 + var30;
                  var80 = var28 + var30;
               } else if (var61 == 1) {
                  var71 = var22;
                  var73 = var21;
                  var74 = var24 + 1.0;
                  var78 = var24;
                  var75 = var28 + 1.0 - var30;
                  var80 = var28 + 1.0 - var30;
               } else if (var61 == 2) {
                  var71 = var21;
                  var73 = var20;
                  var74 = var24 + var30;
                  var78 = var24 + var30;
                  var75 = var28 + 1.0;
                  var80 = var28;
               } else {
                  var71 = var23;
                  var73 = var22;
                  var74 = var24 + 1.0 - var30;
                  var78 = var24 + 1.0 - var30;
                  var75 = var28;
                  var80 = var28 + 1.0;
               }

               var14 = true;
               float var81 = var69.a(0.0);
               float var49 = var69.a(8.0);
               float var50 = var69.b((double)((1.0F - var71) * 16.0F * 0.5F));
               float var51 = var69.b((double)((1.0F - var73) * 16.0F * 0.5F));
               float var52 = var69.b(8.0);
               int var53 = var5.c(var1, var67);
               int var54 = var53 >> 16 & 65535;
               int var55 = var53 & 65535;
               float var56 = var61 < 2 ? var17 : var18;
               float var57 = var16 * var56 * var8;
               float var58 = var16 * var56 * var9;
               float var59 = var16 * var56 * var10;
               var4.b(var74, var26 + var71, var75).a(var57, var58, var59, var31).a((double)var81, (double)var50).a(var54, var55).d();
               var4.b(var78, var26 + var73, var80).a(var57, var58, var59, var31).a((double)var49, (double)var51).a(var54, var55).d();
               var4.b(var78, var26 + 0.0, var80).a(var57, var58, var59, var31).a((double)var49, (double)var52).a(var54, var55).d();
               var4.b(var74, var26 + 0.0, var75).a(var57, var58, var59, var31).a((double)var81, (double)var52).a(var54, var55).d();
               var4.b(var74, var26 + 0.0, var75).a(var57, var58, var59, var31).a((double)var81, (double)var52).a(var54, var55).d();
               var4.b(var78, var26 + 0.0, var80).a(var57, var58, var59, var31).a((double)var49, (double)var52).a(var54, var55).d();
               var4.b(var78, var26 + var73, var80).a(var57, var58, var59, var31).a((double)var49, (double)var51).a(var54, var55).d();
               var4.b(var74, var26 + var71, var75).a(var57, var58, var59, var31).a((double)var81, (double)var50).a(var54, var55).d();
            }
         }

         return var14;
      }
   }

   private float a(adq var1, cj var2, arm var3) {
      int var4 = 0;
      float var5 = 0.0F;

      for (int var6 = 0; var6 < 4; var6++) {
         cj var7 = var2.a(-(var6 & 1), 0, -(var6 >> 1 & 1));
         if (var1.p(var7.a()).c().t() == var3) {
            return 1.0F;
         }

         alz var8 = var1.p(var7);
         arm var9 = var8.c().t();
         if (var9 != var3) {
            if (!var9.a()) {
               var5++;
               var4++;
            }
         } else {
            int var10 = (Integer)var8.b(ahv.b);
            if (var10 >= 8 || var10 == 0) {
               var5 += ahv.b(var10) * 10.0F;
               var4 += 10;
            }

            var5 += ahv.b(var10);
            var4++;
         }
      }

      return 1.0F - var5 / var4;
   }
}
