import cj.a;
import net.badlion.a.R;
import net.badlion.a.aQG;
import net.badlion.a.abq;
import net.badlion.a.cM;
import net.badlion.a.cX;
import net.badlion.client.Wrapper;
import net.optifine.CustomColors;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;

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
      boolean var5;
      try {
         if (Config.isShaders()) {
            SVertexBuilder.pushEntity(var2, var3, var1, var4);
         }

         ahv var6 = (ahv)var2.c();
         var6.a(var1, var3);
         bmi[] var7 = var6.t() == arm.i ? this.a : this.b;
         RenderEnv var8 = var4.getRenderEnv(var2, var3);
         int var9 = CustomColors.getFluidColor(var1, var2, var3, var8);
         float var10 = (var9 >> 16 & 0xFF) / 255.0F;
         float var11 = (var9 >> 8 & 0xFF) / 255.0F;
         float var12 = (var9 & 0xFF) / 255.0F;
         int var13 = var3.n();
         int var14 = var3.o();
         int var15 = var3.p();
         a var16 = aQG.av(var13, var14, var15);
         boolean var17 = var6.a(var1, cX.a(var16), cq.b);
         boolean var18 = var6.a(var1, cX.b(var16.c(var13, var14, var15)), cq.a);
         boolean[] var19 = var8.getBorderFlags();
         var19[0] = var6.a(var1, cX.c(var16.c(var13, var14, var15)), cq.c);
         var19[1] = var6.a(var1, cX.d(var16.c(var13, var14, var15)), cq.d);
         var19[2] = var6.a(var1, cX.e(var16.c(var13, var14, var15)), cq.e);
         var19[3] = var6.a(var1, cX.f(var16.c(var13, var14, var15)), cq.f);
         if (var17 || var18 || var19[0] || var19[1] || var19[2] || var19[3]) {
            if (var4 instanceof cM) {
               ((cM)var4).c(null);
            }

            var5 = false;
            float var20 = 0.5F;
            float var21 = 1.0F;
            float var22 = 0.8F;
            float var23 = 0.6F;
            arm var24 = var6.t();
            float var25 = this.a(var1, var3, var24);
            float var26 = this.a(var1, cX.d(var16.c(var13, var14, var15)), var24);
            float var27 = this.a(var1, cX.d(cX.f(var16.c(var13, var14, var15))), var24);
            float var28 = this.a(var1, cX.f(var16.c(var13, var14, var15)), var24);
            double var29 = var3.n();
            double var31 = var3.o();
            double var33 = var3.p();
            float var35 = 0.001F;
            float var36 = 1.0F;
            abq var37 = Wrapper.getInstance().getActiveModProfile().getPackTweaks();
            if (var24 != arm.i && var37.isEnabled()) {
               var36 = var37.arq();
            }

            if (var17) {
               var5 = true;
               bmi var38 = var7[0];
               float var39 = (float)ahv.a(var1, var3, var24);
               if (var39 > -999.0F) {
                  var38 = var7[1];
               }

               var4.setSprite(var38);
               var25 -= var35;
               var26 -= var35;
               var27 -= var35;
               var28 -= var35;
               float var40;
               float var41;
               float var42;
               float var43;
               float var44;
               float var45;
               float var46;
               float var47;
               if (var39 < -999.0F) {
                  var40 = var38.a(0.0);
                  var44 = var38.b(0.0);
                  var41 = var40;
                  var45 = var38.b(16.0);
                  var42 = var38.a(16.0);
                  var46 = var45;
                  var43 = var42;
                  var47 = var44;
               } else {
                  float var48 = ns.a(var39) * 0.25F;
                  float var49 = ns.b(var39) * 0.25F;
                  float var50 = 8.0F;
                  var40 = var38.a((double)(8.0F + (-var49 - var48) * 16.0F));
                  var44 = var38.b((double)(8.0F + (-var49 + var48) * 16.0F));
                  var41 = var38.a((double)(8.0F + (-var49 + var48) * 16.0F));
                  var45 = var38.b((double)(8.0F + (var49 + var48) * 16.0F));
                  var42 = var38.a((double)(8.0F + (var49 + var48) * 16.0F));
                  var46 = var38.b((double)(8.0F + (var49 - var48) * 16.0F));
                  var43 = var38.a((double)(8.0F + (var49 - var48) * 16.0F));
                  var47 = var38.b((double)(8.0F + (-var49 - var48) * 16.0F));
               }

               int var87 = var6.c(var1, var3);
               int var88 = var87 >> 16 & 65535;
               int var90 = var87 & 65535;
               float var51 = var21 * var10;
               float var52 = var21 * var11;
               float var53 = var21 * var12;
               if (R.applyBiomeLiquidBlending(
                  var6,
                  var1,
                  var3,
                  var4,
                  var10,
                  var11,
                  var12,
                  var29,
                  var31,
                  var25,
                  var26,
                  var27,
                  var28,
                  var36,
                  var40,
                  var41,
                  var42,
                  var43,
                  var44,
                  var45,
                  var46,
                  var47,
                  var88,
                  var90,
                  var33
               )) {
                  var4.b(var29 + 0.0, var31 + var25, var33 + 0.0).a(var51, var52, var53, var36).a((double)var40, (double)var44).a(var88, var90).d();
                  var4.b(var29 + 0.0, var31 + var26, var33 + 1.0).a(var51, var52, var53, var36).a((double)var41, (double)var45).a(var88, var90).d();
                  var4.b(var29 + 1.0, var31 + var27, var33 + 1.0).a(var51, var52, var53, var36).a((double)var42, (double)var46).a(var88, var90).d();
                  var4.b(var29 + 1.0, var31 + var28, var33 + 0.0).a(var51, var52, var53, var36).a((double)var43, (double)var47).a(var88, var90).d();
                  if (var6.g(var1, var3.a())) {
                     var4.b(var29 + 0.0, var31 + var25, var33 + 0.0).a(var51, var52, var53, var36).a((double)var40, (double)var44).a(var88, var90).d();
                     var4.b(var29 + 1.0, var31 + var28, var33 + 0.0).a(var51, var52, var53, var36).a((double)var43, (double)var47).a(var88, var90).d();
                     var4.b(var29 + 1.0, var31 + var27, var33 + 1.0).a(var51, var52, var53, var36).a((double)var42, (double)var46).a(var88, var90).d();
                     var4.b(var29 + 0.0, var31 + var26, var33 + 1.0).a(var51, var52, var53, var36).a((double)var41, (double)var45).a(var88, var90).d();
                  }
               }
            }

            if (var18) {
               var4.setSprite(var7[0]);
               float var69 = var7[0].e();
               float var71 = var7[0].f();
               float var74 = var7[0].g();
               float var76 = var7[0].h();
               int var78 = var6.c(var1, cX.b(var16.c(var13, var14, var15)));
               int var80 = var78 >> 16 & 65535;
               int var82 = var78 & 65535;
               float var84 = bgo.b(cq.a);
               var4.b(var29, var31, var33 + 1.0).a(var10 * var84, var11 * var84, var12 * var84, var36).a((double)var69, (double)var76).a(var80, var82).d();
               var4.b(var29, var31, var33).a(var10 * var84, var11 * var84, var12 * var84, var36).a((double)var69, (double)var74).a(var80, var82).d();
               var4.b(var29 + 1.0, var31, var33).a(var10 * var84, var11 * var84, var12 * var84, var36).a((double)var71, (double)var74).a(var80, var82).d();
               var4.b(var29 + 1.0, var31, var33 + 1.0)
                  .a(var10 * var84, var11 * var84, var12 * var84, var36)
                  .a((double)var71, (double)var76)
                  .a(var80, var82)
                  .d();
               var5 = true;
            }

            for (int var70 = 0; var70 < 4; var70++) {
               int var72 = 0;
               int var75 = 0;
               if (var70 == 0) {
                  var75--;
               }

               if (var70 == 1) {
                  var75++;
               }

               if (var70 == 2) {
                  var72--;
               }

               if (var70 == 3) {
                  var72++;
               }

               a var77 = var16.c(var13 + var72, var14, var15 + var75);
               bmi var79 = var7[1];
               var4.setSprite(var79);
               if (var19[var70]) {
                  float var81;
                  float var83;
                  double var85;
                  double var86;
                  double var89;
                  double var91;
                  if (var70 == 0) {
                     var81 = var25;
                     var83 = var28;
                     var85 = var29;
                     var89 = var29 + 1.0;
                     var86 = var33 + var35;
                     var91 = var33 + var35;
                  } else if (var70 == 1) {
                     var81 = var27;
                     var83 = var26;
                     var85 = var29 + 1.0;
                     var89 = var29;
                     var86 = var33 + 1.0 - var35;
                     var91 = var33 + 1.0 - var35;
                  } else if (var70 == 2) {
                     var81 = var26;
                     var83 = var25;
                     var85 = var29 + var35;
                     var89 = var29 + var35;
                     var86 = var33 + 1.0;
                     var91 = var33;
                  } else {
                     var81 = var28;
                     var83 = var27;
                     var85 = var29 + 1.0 - var35;
                     var89 = var29 + 1.0 - var35;
                     var86 = var33;
                     var91 = var33 + 1.0;
                  }

                  var5 = true;
                  float var92 = var79.a(0.0);
                  float var54 = var79.a(8.0);
                  float var55 = var79.b((double)((1.0F - var81) * 16.0F * 0.5F));
                  float var56 = var79.b((double)((1.0F - var83) * 16.0F * 0.5F));
                  float var57 = var79.b(8.0);
                  int var58 = var6.c(var1, var77);
                  int var59 = var58 >> 16 & 65535;
                  int var60 = var58 & 65535;
                  float var61 = var70 < 2 ? bgo.b(cq.c) : bgo.b(cq.e);
                  float var62 = var21 * var61 * var10;
                  float var63 = var21 * var61 * var11;
                  float var64 = var21 * var61 * var12;
                  var4.b(var85, var31 + var81, var86).a(var62, var63, var64, var36).a((double)var92, (double)var55).a(var59, var60).d();
                  var4.b(var89, var31 + var83, var91).a(var62, var63, var64, var36).a((double)var54, (double)var56).a(var59, var60).d();
                  var4.b(var89, var31 + 0.0, var91).a(var62, var63, var64, var36).a((double)var54, (double)var57).a(var59, var60).d();
                  var4.b(var85, var31 + 0.0, var86).a(var62, var63, var64, var36).a((double)var92, (double)var57).a(var59, var60).d();
                  var4.b(var85, var31 + 0.0, var86).a(var62, var63, var64, var36).a((double)var92, (double)var57).a(var59, var60).d();
                  var4.b(var89, var31 + 0.0, var91).a(var62, var63, var64, var36).a((double)var54, (double)var57).a(var59, var60).d();
                  var4.b(var89, var31 + var83, var91).a(var62, var63, var64, var36).a((double)var54, (double)var56).a(var59, var60).d();
                  var4.b(var85, var31 + var81, var86).a(var62, var63, var64, var36).a((double)var92, (double)var55).a(var59, var60).d();
               }
            }

            var4.setSprite((bmi)null);
            return var5;
         }

         var5 = false;
      } finally {
         if (Config.isShaders()) {
            SVertexBuilder.popEntity(var4);
         }
      }

      return var5;
   }

   private float a(adq var1, cj var2, arm var3) {
      int var4 = 0;
      float var5 = 0.0F;
      int var6 = var2.n();
      int var7 = var2.o();
      int var8 = var2.p();
      a var9 = aQG.av(var6, var7, var8);

      for (int var10 = 0; var10 < 4; var10++) {
         int var11 = var6 - (var10 & 1);
         int var12 = var8 - (var10 >> 1 & 1);
         if (var1.p(var9.c(var11, var7 + 1, var12)).c().t() == var3) {
            return 1.0F;
         }

         a var13 = var9.c(var11, var7, var12);
         alz var14 = var1.p(var13);
         arm var15 = var14.c().t();
         if (var15 != var3) {
            if (!var15.a()) {
               var5++;
               var4++;
            }
         } else {
            int var16 = (Integer)var14.b(ahv.b);
            if (var16 >= 8 || var16 == 0) {
               var5 += ahv.b(var16) * 10.0F;
               var4 += 10;
            }

            var5 += ahv.b(var16);
            var4++;
         }
      }

      return 1.0F - var5 / var4;
   }
}
