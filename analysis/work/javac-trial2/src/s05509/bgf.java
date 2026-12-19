import java.util.BitSet;
import java.util.List;
import java.util.Map;
import net.badlion.a.R;
import net.badlion.a.aQE;
import net.badlion.a.aQt;
import net.badlion.a.ais;
import net.badlion.a.akC;
import net.badlion.a.bY;
import net.badlion.a.cM;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.aQ;
import net.badlion.clientcommon.util.W;
import net.optifine.BetterSnow;
import net.optifine.CustomColors;
import net.optifine.model.BlockModelCustomizer;
import net.optifine.model.ListQuadsOverlay;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;
import net.optifine.shaders.Shaders;

public class bgf {
   private static float aoLightValueOpaque = 0.2F;
   private static boolean separateAoLightValue = false;
   private static final adf[] OVERLAY_LAYERS = new adf[]{adf.c, adf.b, adf.d};

   public boolean a(adq var1, boq var2, alz var3, cj var4, bfd var5) {
      afh var6 = var3.c();
      var6.a(var1, var4);
      return this.a(var1, var2, var3, var4, var5, true);
   }

   public boolean a(adq var1, boq var2, alz var3, cj var4, bfd var5, boolean var6) {
      if (Wrapper.checkClearglassBlock(var3, var1, var4)) {
         return true;
      } else {
         boolean var7 = ave.x() && var3.c().r() == 0 && var2.b();

         try {
            if (Config.isShaders()) {
               SVertexBuilder.pushEntity(var3, var4, var1, var5);
            }

            RenderEnv var8 = var5.getRenderEnv(var3, var4);
            var2 = BlockModelCustomizer.getRenderModel(var2, var3, var8);
            boolean var13 = var7 ? this.renderModelSmooth(var1, var2, var3, var4, var5, var6) : this.renderModelFlat(var1, var2, var3, var4, var5, var6);
            if (var13) {
               this.renderOverlayModels(var1, var2, var3, var4, var5, var6, 0L, var8, var7);
            }

            if (Config.isShaders()) {
               SVertexBuilder.popEntity(var5);
            }

            return var13;
         } catch (Throwable var11) {
            b var9 = b.a(var11, "Tesselating block model");
            c var10 = var9.a("Block model being tesselated");
            c.a(var10, var4, var3);
            var10.a("Using AO", var7);
            throw new e(var9);
         }
      }
   }

   public boolean a(adq var1, boq var2, afh var3, cj var4, bfd var5, boolean var6) {
      alz var7 = var1.p(var4);
      return this.renderModelSmooth(var1, var2, var7, var4, var5, var6);
   }

   private boolean renderModelSmooth(adq var1, boq var2, alz var3, cj var4, bfd var5, boolean var6) {
      boolean var7 = false;
      afh var8 = var3.c();
      RenderEnv var9 = var5.getRenderEnv(var3, var4);
      adf var10 = var5.getBlockLayer();

      for (cq var14 : cq.n) {
         List var15 = var2.a(var14);
         if (!var15.isEmpty()) {
            cj var16 = var4.a(var14);
            if (!var6 || var8.a(var1, var16, var14)) {
               if (var5 instanceof cM) {
                  ((cM)var5).c(var14);
               }

               var15 = BlockModelCustomizer.getRenderQuads(var15, var1, var3, var4, var14, var10, 0L, var9);
               this.renderQuadsSmooth(var1, var3, var4, var5, var15, var9);
               var7 = true;
            }
         }
      }

      List var17 = var2.a();
      if (var17.size() > 0) {
         var17 = BlockModelCustomizer.getRenderQuads(var17, var1, var3, var4, (cq)null, var10, 0L, var9);
         this.renderQuadsSmooth(var1, var3, var4, var5, var17, var9);
         var7 = true;
      }

      return var7;
   }

   public boolean b(adq var1, boq var2, afh var3, cj var4, bfd var5, boolean var6) {
      alz var7 = var1.p(var4);
      return this.renderModelFlat(var1, var2, var7, var4, var5, var6);
   }

   public boolean renderModelFlat(adq var1, boq var2, alz var3, cj var4, bfd var5, boolean var6) {
      boolean var7 = false;
      afh var8 = var3.c();
      RenderEnv var9 = var5.getRenderEnv(var3, var4);
      adf var10 = var5.getBlockLayer();

      for (cq var14 : cq.n) {
         List var15 = var2.a(var14);
         if (!var15.isEmpty()) {
            cj var16 = var4.a(var14);
            if (!var6 || var8.a(var1, var16, var14)) {
               if (var5 instanceof cM) {
                  ((cM)var5).c(var14);
               }

               int var17 = var8.c(var1, var16);
               var15 = BlockModelCustomizer.getRenderQuads(var15, var1, var3, var4, var14, var10, 0L, var9);
               this.renderQuadsFlat(var1, var3, var4, var14, var17, false, var5, var15, var9);
               var7 = true;
            }
         }
      }

      List var18 = var2.a();
      if (var18.size() > 0) {
         var18 = BlockModelCustomizer.getRenderQuads(var18, var1, var3, var4, (cq)null, var10, 0L, var9);
         this.renderQuadsFlat(var1, var3, var4, (cq)null, -1, true, var5, var18, var9);
         var7 = true;
      }

      return var7;
   }

   private void renderQuadsSmooth(adq var1, alz var2, cj var3, bfd var4, List<bgg> var5, RenderEnv var6) {
      afh var7 = var2.c();
      float[] var8 = var6.getQuadBounds();
      BitSet var9 = var6.getBoundsFlags();
      bgf.b var10 = var6.getAoFace();
      double var11 = var3.n();
      double var13 = var3.o();
      double var15 = var3.p();
      afh.a var17 = var7.R();
      if (var17 != afh.a.a) {
         long var18 = ns.a(var3);
         var11 += ((float)(var18 >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         var15 += ((float)(var18 >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (var17 == afh.a.c) {
            var13 += ((float)(var18 >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      int var28 = 0;

      for (int var19 = var5.size(); var28 < var19; var28++) {
         bgg var20 = (bgg)var5.get(var28);
         if (var20.getSprite() != null) {
            if (var4 instanceof cM) {
               ((cM)var4).c(var20.d());
            }

            this.a(var7, var20.a(), var20.d(), var8, var9);
            var10.a(var1, var7, var3, var20.d(), var8, var9);
            if (var20.getSprite().isEmissive) {
               var10.setMaxBlockLight();
            }

            if (var4.isMultiTexture()) {
               var4.a(var20.getVertexDataSingle());
            } else {
               var4.a(var20.a());
            }

            var4.putSprite(var20.getSprite());
            var4.a(var10.c[0], var10.c[1], var10.c[2], var10.c[3]);
            int var21 = CustomColors.getColorMultiplier(var20, var2, var1, var3, var6);
            if (!var20.b() && var21 == -1) {
               if (separateAoLightValue) {
                  var4.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, var10.b[0], 4);
                  var4.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, var10.b[1], 3);
                  var4.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, var10.b[2], 2);
                  var4.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, var10.b[3], 1);
               } else {
                  int var29 = -1;
                  aQ var30 = db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay();
                  if (var30 != null && var30.beE()) {
                     String var31 = "none";
                     if (var7 instanceof afv) {
                        Map var33 = ((ama.a)var1.p(var3)).getHashProperties();
                        Object var26 = var33.get(afv.a);
                        if (var26 != null) {
                           var31 = ((zd)afv.a.b().cast(var26)).l();
                        }
                     }

                     var29 = net.badlion.clientcommon.hooks.c.a(new aQt(new cj(var3.n(), var3.o(), var3.p())), var31, ((jy)afh.c.c(var7)).a());
                     if (var29 != -1) {
                        float var34 = W.getRed(var29) / 255.0F;
                        float var36 = W.getGreen(var29) / 255.0F;
                        float var27 = W.getBlue(var29) / 255.0F;
                        var4.a(var34, var36, var27, 4);
                        var4.a(var34, var36, var27, 3);
                        var4.a(var34, var36, var27, 2);
                        var4.a(var34, var36, var27, 1);
                     }
                  }

                  if (var29 == -1) {
                     var4.a(var10.b[0], var10.b[0], var10.b[0], 4);
                     var4.a(var10.b[1], var10.b[1], var10.b[1], 3);
                     var4.a(var10.b[2], var10.b[2], var10.b[2], 2);
                     var4.a(var10.b[3], var10.b[3], var10.b[3], 1);
                     ais var32 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                     if (var32.aDe() && (var2.c() instanceof agg || var2.c() instanceof ajz)) {
                        int var35 = 0;
                        if (var2.c() instanceof ajz) {
                           amo var37 = bY.a(var2, "variant");
                           if (var37 != null && var2.b(var37) == ajz.a.c) {
                              var35 = W.c(var32.cracakedStoneBrickColor.Ay());
                           }
                        } else {
                           var35 = W.c(var32.dispenserColor.Ay());
                        }

                        if (var35 != 0) {
                           var4.a(var35);
                        }
                     }
                  }
               }
            } else {
               int var22;
               if (var21 != -1) {
                  var22 = var21;
               } else {
                  var22 = var7.a(var1, var3, var20.c());
               }

               if (bfk.a) {
                  var22 = bml.c(var22);
               }

               float var23 = (var22 >> 16 & 0xFF) / 255.0F;
               float var24 = (var22 >> 8 & 0xFF) / 255.0F;
               float var25 = (var22 & 0xFF) / 255.0F;
               if (separateAoLightValue) {
                  var4.putColorMultiplierRgba(var23, var24, var25, var10.b[0], 4);
                  var4.putColorMultiplierRgba(var23, var24, var25, var10.b[1], 3);
                  var4.putColorMultiplierRgba(var23, var24, var25, var10.b[2], 2);
                  var4.putColorMultiplierRgba(var23, var24, var25, var10.b[3], 1);
               } else if (R.applyBiomeBlockBlending(var7, var1, var3, var4, var23, var24, var25, var10.b)) {
                  var4.a(var10.b[0] * var23, var10.b[0] * var24, var10.b[0] * var25, 4);
                  var4.a(var10.b[1] * var23, var10.b[1] * var24, var10.b[1] * var25, 3);
                  var4.a(var10.b[2] * var23, var10.b[2] * var24, var10.b[2] * var25, 2);
                  var4.a(var10.b[3] * var23, var10.b[3] * var24, var10.b[3] * var25, 1);
               }
            }

            var4.a(var11, var13, var15);
         }
      }
   }

   private void a(afh var1, int[] var2, cq var3, float[] var4, BitSet var5) {
      float var6 = 32.0F;
      float var7 = 32.0F;
      float var8 = 32.0F;
      float var9 = -32.0F;
      float var10 = -32.0F;
      float var11 = -32.0F;
      int var12 = var2.length / 4;

      for (int var13 = 0; var13 < 4; var13++) {
         float var14 = Float.intBitsToFloat(var2[var13 * var12]);
         float var15 = Float.intBitsToFloat(var2[var13 * var12 + 1]);
         float var16 = Float.intBitsToFloat(var2[var13 * var12 + 2]);
         var6 = Math.min(var6, var14);
         var7 = Math.min(var7, var15);
         var8 = Math.min(var8, var16);
         var9 = Math.max(var9, var14);
         var10 = Math.max(var10, var15);
         var11 = Math.max(var11, var16);
      }

      if (var4 != null) {
         var4[cq.e.a()] = var6;
         var4[cq.f.a()] = var9;
         var4[cq.a.a()] = var7;
         var4[cq.b.a()] = var10;
         var4[cq.c.a()] = var8;
         var4[cq.d.a()] = var11;
         int var17 = cq.n.length;
         var4[cq.e.a() + var17] = 1.0F - var6;
         var4[cq.f.a() + var17] = 1.0F - var9;
         var4[cq.a.a() + var17] = 1.0F - var7;
         var4[cq.b.a() + var17] = 1.0F - var10;
         var4[cq.c.a() + var17] = 1.0F - var8;
         var4[cq.d.a() + var17] = 1.0F - var11;
      }

      float var18 = 1.0E-4F;
      float var19 = 0.9999F;
      switch (var3) {
         case a:
            var5.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var7 < 1.0E-4F || var1.d()) && var7 == var10);
            break;
         case b:
            var5.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var10 > 0.9999F || var1.d()) && var7 == var10);
            break;
         case c:
            var5.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
            var5.set(0, (var8 < 1.0E-4F || var1.d()) && var8 == var11);
            break;
         case d:
            var5.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
            var5.set(0, (var11 > 0.9999F || var1.d()) && var8 == var11);
            break;
         case e:
            var5.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var6 < 1.0E-4F || var1.d()) && var6 == var9);
            break;
         case f:
            var5.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var9 > 0.9999F || var1.d()) && var6 == var9);
      }
   }

   private void renderQuadsFlat(adq var1, alz var2, cj var3, cq var4, int var5, boolean var6, bfd var7, List<bgg> var8, RenderEnv var9) {
      afh var10 = var2.c();
      BitSet var11 = var9.getBoundsFlags();
      double var12 = var3.n();
      double var14 = var3.o();
      double var16 = var3.p();
      afh.a var18 = var10.R();
      if (var18 != afh.a.a) {
         int var19 = var3.n();
         int var20 = var3.p();
         long var21 = var19 * 3129871 ^ var20 * 116129781L;
         var21 = var21 * var21 * 42317861L + var21 * 11L;
         var12 += ((float)(var21 >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         var16 += ((float)(var21 >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (var18 == afh.a.c) {
            var14 += ((float)(var21 >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      int var30 = 0;

      for (int var31 = var8.size(); var30 < var31; var30++) {
         bgg var33 = (bgg)var8.get(var30);
         if (var33.getSprite() != null) {
            if (var7 instanceof cM) {
               if (var33.isDiagonal()) {
                  ((cM)var7).c(null);
               } else {
                  ((cM)var7).c(var33.d());
               }
            }

            if (var6) {
               this.a(var10, var33.a(), var33.d(), (float[])null, var11);
               var5 = var11.get(0) ? var10.c(var1, var3.a(var33.d())) : var10.c(var1, var3);
            }

            if (var33.getSprite().isEmissive) {
               var5 |= 240;
            }

            if (var7.isMultiTexture()) {
               var7.a(var33.getVertexDataSingle());
            } else {
               var7.a(var33.a());
            }

            var7.putSprite(var33.getSprite());
            var7.a(var5, var5, var5, var5);
            int var22 = CustomColors.getColorMultiplier(var33, var2, var1, var3, var9);
            int var23 = -1;
            aQ var24 = db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay();
            if (var24 != null && var24.beE()) {
               String var25 = "none";
               if (var10 instanceof afv) {
                  Map var26 = ((ama.a)var1.p(var3)).getHashProperties();
                  Object var27 = var26.get(afv.a);
                  if (var27 != null) {
                     var25 = ((zd)afv.a.b().cast(var27)).l();
                  }
               }

               var23 = net.badlion.clientcommon.hooks.c.a(new aQt(new cj(var3.n(), var3.o(), var3.p())), var25, ((jy)afh.c.c(var10)).a());
            }

            ais var34 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (var34.aDe() && (var2.c() instanceof agg || var2.c() instanceof ajz)) {
               if (var2.c() instanceof ajz) {
                  amo var35 = bY.a(var2, "variant");
                  if (var35 != null && var2.b(var35) == ajz.a.c) {
                     var23 = W.c(var34.cracakedStoneBrickColor.Ay());
                  }
               } else {
                  var23 = W.c(var34.dispenserColor.Ay());
               }
            }

            if (var33.b() || var22 != -1 || var23 != -1) {
               int var36;
               if (var22 != -1) {
                  var36 = var22;
               } else {
                  var36 = var10.a(var1, var3, var33.c());
               }

               if (bfk.a) {
                  var36 = bml.c(var36);
               }

               if (var23 != -1 && !var33.b()) {
                  var36 = var23;
               }

               float var38 = (var36 >> 16 & 0xFF) / 255.0F;
               float var28 = (var36 >> 8 & 0xFF) / 255.0F;
               float var29 = (var36 & 0xFF) / 255.0F;
               if (R.applyBiomeBlockBlending(var10, var1, var3, var7, var38, var28, var29, null)) {
                  var7.a(var38, var28, var29, 4);
                  var7.a(var38, var28, var29, 3);
                  var7.a(var38, var28, var29, 2);
                  var7.a(var38, var28, var29, 1);
               }
            }

            if (var34.aDe() && var10 instanceof aki) {
               amo var37 = bY.a(var2, "attached");
               if ((Boolean)var2.b(var37)) {
                  long var39 = var3.g();
                  if (akC.aJz().get(var39) == null) {
                     akC.aJz().put(var39, new aQE(var2));
                  }
               }
            }

            var7.a(var12, var14, var16);
         }
      }
   }

   public void a(boq var1, float var2, float var3, float var4, float var5) {
      for (cq var9 : cq.n) {
         this.a(var2, var3, var4, var5, var1.a(var9));
      }

      this.a(var2, var3, var4, var5, var1.a());
   }

   public void a(boq var1, alz var2, float var3, boolean var4) {
      afh var5 = var2.c();
      var5.j();
      bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
      int var6 = var5.h(var5.b(var2));
      if (bfk.a) {
         var6 = bml.c(var6);
      }

      float var7 = (var6 >> 16 & 0xFF) / 255.0F;
      float var8 = (var6 >> 8 & 0xFF) / 255.0F;
      float var9 = (var6 & 0xFF) / 255.0F;
      if (!var4) {
         bfl.c(var3, var3, var3, 1.0F);
      }

      this.a(var1, var3, var7, var8, var9);
   }

   private void a(float var1, float var2, float var3, float var4, List<bgg> var5) {
      bfx var6 = bfx.a();
      bfd var7 = var6.c();

      for (bgg var9 : var5) {
         var7.a(7, bms.b);
         var7.a(var9.a());
         var7.putSprite(var9.getSprite());
         if (var9.b()) {
            var7.d(var2 * var1, var3 * var1, var4 * var1);
         } else {
            var7.d(var1, var1, var1);
         }

         df var10 = var9.d().m();
         var7.b((float)var10.n(), (float)var10.o(), (float)var10.p());
         var6.b();
      }
   }

   public static float fixAoLightValue(float var0) {
      return var0 == 0.2F ? aoLightValueOpaque : var0;
   }

   public static void updateAoLightValue() {
      aoLightValueOpaque = 1.0F - Config.getAmbientOcclusionLevel() * 0.8F;
      separateAoLightValue = Config.isShaders() && Shaders.isSeparateAo();
   }

   private void renderOverlayModels(adq var1, boq var2, alz var3, cj var4, bfd var5, boolean var6, long var7, RenderEnv var9, boolean var10) {
      if (var9.isOverlaysRendered()) {
         for (int var11 = 0; var11 < OVERLAY_LAYERS.length; var11++) {
            adf var12 = OVERLAY_LAYERS[var11];
            ListQuadsOverlay var13 = var9.getListQuadsOverlay(var12);
            if (var13.size() > 0) {
               bfg var14 = var9.getRegionRenderCacheBuilder();
               if (var14 != null) {
                  bfd var15 = var14.a(var12);
                  if (!var15.isDrawing()) {
                     var15.a(7, bms.a);
                     var15.c(var5.getXOffset(), var5.getYOffset(), var5.getZOffset());
                  }

                  for (int var16 = 0; var16 < var13.size(); var16++) {
                     bgg var17 = var13.getQuad(var16);
                     List var18 = var13.getListQuadsSingle(var17);
                     alz var19 = var13.getBlockState(var16);
                     if (var17.getQuadEmissive() != null) {
                        var13.addQuad(var17.getQuadEmissive(), var19);
                     }

                     var9.reset(var19, var4);
                     if (var10) {
                        this.renderQuadsSmooth(var1, var19, var4, var15, var18, var9);
                     } else {
                        int var20 = var19.c().c(var1, var4.a(var17.d()));
                        this.renderQuadsFlat(var1, var19, var4, var17.d(), var20, false, var15, var18, var9);
                     }
                  }
               }

               var13.clear();
            }
         }
      }

      if (Config.isBetterSnow() && !var9.isBreakingAnimation() && BetterSnow.shouldRender(var1, var3, var4)) {
         boq var21 = BetterSnow.getModelSnowLayer();
         alz var22 = BetterSnow.getStateSnowLayer();
         this.a(var1, var21, var22, var4, var5, var6);
      }
   }

   public static enum a {
      a(new cq[]{cq.e, cq.f, cq.c, cq.d}, 0.5F, false, new bgf.d[0], new bgf.d[0], new bgf.d[0], new bgf.d[0]),
      b(new cq[]{cq.f, cq.e, cq.c, cq.d}, 1.0F, false, new bgf.d[0], new bgf.d[0], new bgf.d[0], new bgf.d[0]),
      c(
         new cq[]{cq.b, cq.a, cq.f, cq.e},
         0.8F,
         true,
         new bgf.d[]{bgf.d.b, bgf.d.k, bgf.d.b, bgf.d.e, bgf.d.h, bgf.d.e, bgf.d.h, bgf.d.k},
         new bgf.d[]{bgf.d.b, bgf.d.l, bgf.d.b, bgf.d.f, bgf.d.h, bgf.d.f, bgf.d.h, bgf.d.l},
         new bgf.d[]{bgf.d.a, bgf.d.l, bgf.d.a, bgf.d.f, bgf.d.g, bgf.d.f, bgf.d.g, bgf.d.l},
         new bgf.d[]{bgf.d.a, bgf.d.k, bgf.d.a, bgf.d.e, bgf.d.g, bgf.d.e, bgf.d.g, bgf.d.k}
      ),
      d(
         new cq[]{cq.e, cq.f, cq.a, cq.b},
         0.8F,
         true,
         new bgf.d[]{bgf.d.b, bgf.d.k, bgf.d.h, bgf.d.k, bgf.d.h, bgf.d.e, bgf.d.b, bgf.d.e},
         new bgf.d[]{bgf.d.a, bgf.d.k, bgf.d.g, bgf.d.k, bgf.d.g, bgf.d.e, bgf.d.a, bgf.d.e},
         new bgf.d[]{bgf.d.a, bgf.d.l, bgf.d.g, bgf.d.l, bgf.d.g, bgf.d.f, bgf.d.a, bgf.d.f},
         new bgf.d[]{bgf.d.b, bgf.d.l, bgf.d.h, bgf.d.l, bgf.d.h, bgf.d.f, bgf.d.b, bgf.d.f}
      ),
      e(
         new cq[]{cq.b, cq.a, cq.c, cq.d},
         0.6F,
         true,
         new bgf.d[]{bgf.d.b, bgf.d.d, bgf.d.b, bgf.d.j, bgf.d.h, bgf.d.j, bgf.d.h, bgf.d.d},
         new bgf.d[]{bgf.d.b, bgf.d.c, bgf.d.b, bgf.d.i, bgf.d.h, bgf.d.i, bgf.d.h, bgf.d.c},
         new bgf.d[]{bgf.d.a, bgf.d.c, bgf.d.a, bgf.d.i, bgf.d.g, bgf.d.i, bgf.d.g, bgf.d.c},
         new bgf.d[]{bgf.d.a, bgf.d.d, bgf.d.a, bgf.d.j, bgf.d.g, bgf.d.j, bgf.d.g, bgf.d.d}
      ),
      f(
         new cq[]{cq.a, cq.b, cq.c, cq.d},
         0.6F,
         true,
         new bgf.d[]{bgf.d.g, bgf.d.d, bgf.d.g, bgf.d.j, bgf.d.a, bgf.d.j, bgf.d.a, bgf.d.d},
         new bgf.d[]{bgf.d.g, bgf.d.c, bgf.d.g, bgf.d.i, bgf.d.a, bgf.d.i, bgf.d.a, bgf.d.c},
         new bgf.d[]{bgf.d.h, bgf.d.c, bgf.d.h, bgf.d.i, bgf.d.b, bgf.d.i, bgf.d.b, bgf.d.c},
         new bgf.d[]{bgf.d.h, bgf.d.d, bgf.d.h, bgf.d.j, bgf.d.b, bgf.d.j, bgf.d.b, bgf.d.d}
      );

      protected final cq[] g;
      protected final float h;
      protected final boolean i;
      protected final bgf.d[] j;
      protected final bgf.d[] k;
      protected final bgf.d[] l;
      protected final bgf.d[] m;
      private static final bgf.a[] n = new bgf.a[6];

      private a(cq[] var3, float var4, boolean var5, bgf.d[] var6, bgf.d[] var7, bgf.d[] var8, bgf.d[] var9) {
         this.g = var3;
         this.h = var4;
         this.i = var5;
         this.j = var6;
         this.k = var7;
         this.l = var8;
         this.m = var9;
      }

      public static bgf.a a(cq var0) {
         return n[var0.a()];
      }

      static {
         n[cq.a.a()] = a;
         n[cq.b.a()] = b;
         n[cq.c.a()] = c;
         n[cq.d.a()] = d;
         n[cq.e.a()] = e;
         n[cq.f.a()] = f;
      }
   }

   public static class b {
      private final float[] b = new float[4];
      private final int[] c = new int[4];

      public b() {
         this((bgf)null);
      }

      public b(bgf var1) {
      }

      public void setMaxBlockLight() {
         short var1 = 240;
         this.c[0] = this.c[0] | var1;
         this.c[1] = this.c[1] | var1;
         this.c[2] = this.c[2] | var1;
         this.c[3] = this.c[3] | var1;
         this.b[0] = 1.0F;
         this.b[1] = 1.0F;
         this.b[2] = 1.0F;
         this.b[3] = 1.0F;
      }

      public void a(adq var1, afh var2, cj var3, cq var4, float[] var5, BitSet var6) {
         cj var7 = var6.get(0) ? var3.a(var4) : var3;
         bgf.a var8 = bgf.a.a(var4);
         cj var9 = var7.a(var8.g[0]);
         cj var10 = var7.a(var8.g[1]);
         cj var11 = var7.a(var8.g[2]);
         cj var12 = var7.a(var8.g[3]);
         int var13 = var2.c(var1, var9);
         int var14 = var2.c(var1, var10);
         int var15 = var2.c(var1, var11);
         int var16 = var2.c(var1, var12);
         float var17 = bgf.fixAoLightValue(var1.p(var9).c().h());
         float var18 = bgf.fixAoLightValue(var1.p(var10).c().h());
         float var19 = bgf.fixAoLightValue(var1.p(var11).c().h());
         float var20 = bgf.fixAoLightValue(var1.p(var12).c().h());
         boolean var21 = var1.p(var9.a(var4)).c().q();
         boolean var22 = var1.p(var10.a(var4)).c().q();
         boolean var23 = var1.p(var11.a(var4)).c().q();
         boolean var24 = var1.p(var12.a(var4)).c().q();
         float var25;
         int var26;
         if (!var23 && !var21) {
            var25 = var17;
            var26 = var13;
         } else {
            cj var27 = var9.a(var8.g[2]);
            var25 = bgf.fixAoLightValue(var1.p(var27).c().h());
            var26 = var2.c(var1, var27);
         }

         float var28;
         int var60;
         if (!var24 && !var21) {
            var28 = var17;
            var60 = var13;
         } else {
            cj var29 = var9.a(var8.g[3]);
            var28 = bgf.fixAoLightValue(var1.p(var29).c().h());
            var60 = var2.c(var1, var29);
         }

         float var30;
         int var61;
         if (!var23 && !var22) {
            var30 = var18;
            var61 = var14;
         } else {
            cj var31 = var10.a(var8.g[2]);
            var30 = bgf.fixAoLightValue(var1.p(var31).c().h());
            var61 = var2.c(var1, var31);
         }

         float var32;
         int var62;
         if (!var24 && !var22) {
            var32 = var18;
            var62 = var14;
         } else {
            cj var33 = var10.a(var8.g[3]);
            var32 = bgf.fixAoLightValue(var1.p(var33).c().h());
            var62 = var2.c(var1, var33);
         }

         int var63 = var2.c(var1, var3);
         if (var6.get(0) || !var1.p(var3.a(var4)).c().c()) {
            var63 = var2.c(var1, var3.a(var4));
         }

         float var34 = var6.get(0) ? var1.p(var7).c().h() : var1.p(var3).c().h();
         var34 = bgf.fixAoLightValue(var34);
         bgf.c var35 = bgf.c.a(var4);
         if (var6.get(1) && var8.i) {
            float var65 = (var20 + var17 + var28 + var34) * 0.25F;
            float var66 = (var19 + var17 + var25 + var34) * 0.25F;
            float var67 = (var19 + var18 + var30 + var34) * 0.25F;
            float var68 = (var20 + var18 + var32 + var34) * 0.25F;
            float var40 = var5[var8.j[0].m] * var5[var8.j[1].m];
            float var41 = var5[var8.j[2].m] * var5[var8.j[3].m];
            float var42 = var5[var8.j[4].m] * var5[var8.j[5].m];
            float var43 = var5[var8.j[6].m] * var5[var8.j[7].m];
            float var44 = var5[var8.k[0].m] * var5[var8.k[1].m];
            float var45 = var5[var8.k[2].m] * var5[var8.k[3].m];
            float var46 = var5[var8.k[4].m] * var5[var8.k[5].m];
            float var47 = var5[var8.k[6].m] * var5[var8.k[7].m];
            float var48 = var5[var8.l[0].m] * var5[var8.l[1].m];
            float var49 = var5[var8.l[2].m] * var5[var8.l[3].m];
            float var50 = var5[var8.l[4].m] * var5[var8.l[5].m];
            float var51 = var5[var8.l[6].m] * var5[var8.l[7].m];
            float var52 = var5[var8.m[0].m] * var5[var8.m[1].m];
            float var53 = var5[var8.m[2].m] * var5[var8.m[3].m];
            float var54 = var5[var8.m[4].m] * var5[var8.m[5].m];
            float var55 = var5[var8.m[6].m] * var5[var8.m[7].m];
            this.b[var35.g] = var65 * var40 + var66 * var41 + var67 * var42 + var68 * var43;
            this.b[var35.h] = var65 * var44 + var66 * var45 + var67 * var46 + var68 * var47;
            this.b[var35.i] = var65 * var48 + var66 * var49 + var67 * var50 + var68 * var51;
            this.b[var35.j] = var65 * var52 + var66 * var53 + var67 * var54 + var68 * var55;
            int var56 = this.a(var16, var13, var60, var63);
            int var57 = this.a(var15, var13, var26, var63);
            int var58 = this.a(var15, var14, var61, var63);
            int var59 = this.a(var16, var14, var62, var63);
            this.c[var35.g] = this.a(var56, var57, var58, var59, var40, var41, var42, var43);
            this.c[var35.h] = this.a(var56, var57, var58, var59, var44, var45, var46, var47);
            this.c[var35.i] = this.a(var56, var57, var58, var59, var48, var49, var50, var51);
            this.c[var35.j] = this.a(var56, var57, var58, var59, var52, var53, var54, var55);
         } else {
            float var36 = (var20 + var17 + var28 + var34) * 0.25F;
            float var37 = (var19 + var17 + var25 + var34) * 0.25F;
            float var38 = (var19 + var18 + var30 + var34) * 0.25F;
            float var39 = (var20 + var18 + var32 + var34) * 0.25F;
            this.c[var35.g] = this.a(var16, var13, var60, var63);
            this.c[var35.h] = this.a(var15, var13, var26, var63);
            this.c[var35.i] = this.a(var15, var14, var61, var63);
            this.c[var35.j] = this.a(var16, var14, var62, var63);
            this.b[var35.g] = var36;
            this.b[var35.h] = var37;
            this.b[var35.i] = var38;
            this.b[var35.j] = var39;
         }
      }

      private int a(int var1, int var2, int var3, int var4) {
         if (var1 == 0) {
            var1 = var4;
         }

         if (var2 == 0) {
            var2 = var4;
         }

         if (var3 == 0) {
            var3 = var4;
         }

         return var1 + var2 + var3 + var4 >> 2 & 16711935;
      }

      private int a(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8) {
         int var9 = (int)((var1 >> 16 & 0xFF) * var5 + (var2 >> 16 & 0xFF) * var6 + (var3 >> 16 & 0xFF) * var7 + (var4 >> 16 & 0xFF) * var8) & 0xFF;
         int var10 = (int)((var1 & 0xFF) * var5 + (var2 & 0xFF) * var6 + (var3 & 0xFF) * var7 + (var4 & 0xFF) * var8) & 0xFF;
         return var9 << 16 | var10;
      }
   }

   static enum c {
      a(0, 1, 2, 3),
      b(2, 3, 0, 1),
      c(3, 0, 1, 2),
      d(0, 1, 2, 3),
      e(3, 0, 1, 2),
      f(1, 2, 3, 0);

      private final int g;
      private final int h;
      private final int i;
      private final int j;
      private static final bgf.c[] k = new bgf.c[6];

      private c(int var3, int var4, int var5, int var6) {
         this.g = var3;
         this.h = var4;
         this.i = var5;
         this.j = var6;
      }

      public static bgf.c a(cq var0) {
         return k[var0.a()];
      }

      static {
         k[cq.a.a()] = a;
         k[cq.b.a()] = b;
         k[cq.c.a()] = c;
         k[cq.d.a()] = d;
         k[cq.e.a()] = e;
         k[cq.f.a()] = f;
      }
   }

   public static enum d {
      a(cq.a, false),
      b(cq.b, false),
      c(cq.c, false),
      d(cq.d, false),
      e(cq.e, false),
      f(cq.f, false),
      g(cq.a, true),
      h(cq.b, true),
      i(cq.c, true),
      j(cq.d, true),
      k(cq.e, true),
      l(cq.f, true);

      protected final int m;

      private d(cq var3, boolean var4) {
         this.m = var3.a() + (var4 ? cq.values().length : 0);
      }
   }
}
