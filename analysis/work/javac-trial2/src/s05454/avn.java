import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.Bidi;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import net.badlion.a.Mx;
import net.badlion.a.aCN;
import net.badlion.a.aOW;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.aCN.a;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aT;
import net.badlion.clientcommon.util.h;
import net.optifine.CustomColors;
import net.optifine.render.GlBlendState;
import net.optifine.util.FontUtils;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;

public class avn implements bnj {
   private static final jy[] c = new jy[256];
   public final int[] d = new int[256];
   public int a = 9;
   public Random b = new Random();
   public byte[] e = new byte[65536];
   private int[] f = new int[32];
   public jy g;
   private final bmj h;
   public float i;
   public float j;
   public boolean k;
   private boolean l;
   private float m;
   private float n;
   private float o;
   private float p;
   private int q;
   private boolean r;
   private boolean s;
   private boolean t;
   private boolean u;
   private boolean v;
   public avh gameSettings;
   public jy locationFontTextureBase;
   public float offsetBold = 1.0F;
   private float[] charWidthFloat = new float[256];
   private boolean blend = false;
   private GlBlendState oldBlendState = new GlBlendState();
   public boolean rendering3D = false;
   private boolean cantUseBidi;

   public avn(avh var1, jy var2, bmj var3, boolean var4) {
      this.gameSettings = var1;
      this.locationFontTextureBase = var2;
      this.g = var2;
      this.h = var3;
      this.k = var4;
      this.g = FontUtils.getHdFontLocation(this.locationFontTextureBase);

      for (int var5 = 0; var5 < 32; var5++) {
         int var6 = (var5 >> 3 & 1) * 85;
         int var7 = (var5 >> 2 & 1) * 170 + var6;
         int var8 = (var5 >> 1 & 1) * 170 + var6;
         int var9 = (var5 >> 0 & 1) * 170 + var6;
         if (var5 == 6) {
            var7 += 85;
         }

         if (var1.e) {
            int var10 = (var7 * 30 + var8 * 59 + var9 * 11) / 100;
            int var11 = (var7 * 30 + var8 * 70) / 100;
            int var12 = (var7 * 30 + var9 * 70) / 100;
            var7 = var10;
            var8 = var11;
            var9 = var12;
         }

         if (var5 >= 16) {
            var7 /= 4;
            var8 /= 4;
            var9 /= 4;
         }

         this.f[var5] = (var7 & 0xFF) << 16 | (var8 & 0xFF) << 8 | var9 & 0xFF;
      }

      this.d();
   }

   public void a(bni var1) {
      this.g = FontUtils.getHdFontLocation(this.locationFontTextureBase);

      for (int var2 = 0; var2 < c.length; var2++) {
         c[var2] = null;
      }

      this.c();
      this.d();
      db.jn.clearCache();
   }

   private void c() {
      aT var1;
      try {
         var1 = ave.A().Q().getResourceImage(this.g).readImageData();
      } catch (IOException var21) {
         throw new RuntimeException(var21);
      }

      Properties var2 = FontUtils.readFontProperties(this.g);
      this.blend = FontUtils.readBoolean(var2, "blend", false);
      int var3 = var1.getWidth();
      int var4 = var1.getHeight();
      int var5 = var3 / 16;
      int var6 = var4 / 16;
      float var7 = var3 / 128.0F;
      float var8 = Config.limit(var7, 1.0F, 2.0F);
      this.offsetBold = 1.0F / var8;
      float var9 = FontUtils.readFloat(var2, "offsetBold", -1.0F);
      if (var9 >= 0.0F) {
         this.offsetBold = var9;
      }

      int[] var10 = var1.bBL();

      for (int var11 = 0; var11 < 256; var11++) {
         int var12 = var11 % 16;
         int var13 = var11 / 16;
         int var14 = 0;

         for (var14 = var5 - 1; var14 >= 0; var14--) {
            int var15 = var12 * var5 + var14;
            boolean var16 = true;

            for (int var17 = 0; var17 < var6 && var16; var17++) {
               int var18 = (var13 * var6 + var17) * var3;
               int var19 = var10[var15 + var18];
               int var20 = var19 >> 24 & 0xFF;
               if (var20 > 16) {
                  var16 = false;
               }
            }

            if (!var16) {
               break;
            }
         }

         if (var11 == 65) {
            var11 = var11;
         }

         if (var11 == 32) {
            if (var5 <= 8) {
               var14 = (int)(2.0F * var7);
            } else {
               var14 = (int)(1.5F * var7);
            }
         }

         this.charWidthFloat[var11] = (var14 + 1) / var7 + 1.0F;
      }

      FontUtils.readCustomCharWidths(var2, this.charWidthFloat);

      for (int var22 = 0; var22 < this.d.length; var22++) {
         this.d[var22] = Math.round(this.charWidthFloat[var22]);
      }
   }

   private void d() {
      InputStream var1 = null;

      try {
         var1 = this.getResourceInputStream(new jy("font/glyph_sizes.bin"));
         var1.read(this.e);
      } catch (IOException var6) {
         throw new RuntimeException(var6);
      } finally {
         IOUtils.closeQuietly(var1);
      }
   }

   private float a(char var1, boolean var2) {
      if (var1 != ' ' && var1 != 160) {
         int var3 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         return var3 == -1 || this.k && !net.badlion.clientcommon.util.h.cCx ? this.b(var1, var2) : this.a(var3, var2);
      } else {
         return this.k && !net.badlion.clientcommon.util.h.cCx ? 4.0F : this.charWidthFloat[var1];
      }
   }

   private float a(int var1, boolean var2) {
      int var3 = var1 % 16 * 8;
      int var4 = var1 / 16 * 8;
      int var5 = var2 ? 1 : 0;
      if (db.minecraft.UO().ace()) {
         db.minecraft.UO().abZ();
      } else {
         this.h.a(this.g);
      }

      float var6 = db.minecraft.UO().ace() && var1 <= 126 ? net.badlion.clientcommon.util.h.k((char)var1) : this.charWidthFloat[var1];
      float var7 = 7.99F;
      GL11.glBegin(5);
      GL11.glTexCoord2f(var3 / 128.0F, var4 / 128.0F);
      GL11.glVertex3f(this.i + var5, this.j, 0.0F);
      GL11.glTexCoord2f(var3 / 128.0F, (var4 + 7.99F) / 128.0F);
      GL11.glVertex3f(this.i - var5, this.j + 7.99F, 0.0F);
      GL11.glTexCoord2f((var3 + var7 - 1.0F) / 128.0F, var4 / 128.0F);
      GL11.glVertex3f(this.i + var7 - 1.0F + var5, this.j, 0.0F);
      GL11.glTexCoord2f((var3 + var7 - 1.0F) / 128.0F, (var4 + 7.99F) / 128.0F);
      GL11.glVertex3f(this.i + var7 - 1.0F - var5, this.j + 7.99F, 0.0F);
      GL11.glEnd();
      return var6;
   }

   private jy a(int var1) {
      if (c[var1] == null) {
         c[var1] = new jy(String.format("textures/font/unicode_page_%02x.png", var1));
         c[var1] = FontUtils.getHdFontLocation(c[var1]);
      }

      return c[var1];
   }

   public void b(int var1) {
      this.bindTexture(this.a(var1));
   }

   private float b(char var1, boolean var2) {
      return db.badlionFontRenderer.renderUnicodeCharDefaultFontRenderer(var1, var2);
   }

   public int a(String var1, float var2, float var3, int var4) {
      return this.a(var1, var2, var3, var4, true);
   }

   public int a(String var1, int var2, int var3, int var4) {
      return this.a(var1, (float)var2, (float)var3, var4, false);
   }

   public int a(String var1, float var2, float var3, int var4, boolean var5) {
      if (aF.cFR) {
         GL11.glPushMatrix();
         Mx.Ok().Oe();
      }

      int var6 = db.customFontManager.drawMCString(var2, var3, var1, var4);
      if (var6 != -1) {
         if (aF.cFR) {
            GL11.glPopMatrix();
         }

         return var6;
      } else {
         this.enableAlpha();
         if (this.blend) {
            bfl.getBlendState(this.oldBlendState);
            bfl.l();
            bfl.b(770, 771);
         }

         this.e();
         int var8;
         if (var5) {
            var8 = this.b(var1, var2 + 1.0F, var3 + 1.0F, var4, true);
            this.e();
            var8 = Math.max(var8, this.b(var1, var2, var3, var4, false));
         } else {
            var8 = this.b(var1, var2, var3, var4, false);
         }

         if (this.blend) {
            bfl.setBlendState(this.oldBlendState);
         }

         if (aF.cFR) {
            GL11.glPopMatrix();
         }

         return var8;
      }
   }

   private String c(String var1) {
      if (this.cantUseBidi) {
         return var1;
      } else {
         try {
            Bidi var2 = new Bidi(new ArabicShaping(8).shape(var1), 127);
            var2.setReorderingMode(0);
            return var2.writeReordered(2);
         } catch (Throwable var3) {
            this.cantUseBidi = true;
            return var1;
         }
      }
   }

   private void e() {
      this.r = false;
      this.s = false;
      this.t = false;
      this.u = false;
      this.v = false;
   }

   public void a(String var1, boolean var2) {
      K var3 = ais.bhm;
      Map var4 = null;
      boolean var5 = false;
      if (var3.boY) {
         var4 = var3.n(var1, true);
      }

      db.iW.adZ();

      for (int var6 = 0; var6 < var1.length(); var6++) {
         if (var3.boY && var6 == var3.bpb) {
            var5 = false;
            W.a(var3.boZ);
         }

         char var7 = var1.charAt(var6);
         if (var7 == 167 && var6 + 1 < var1.length()) {
            int var14 = "0123456789abcdefklmnor".indexOf(Character.toLowerCase(var1.charAt(var6 + 1)));
            if (var14 < 16) {
               this.r = false;
               this.s = false;
               this.v = false;
               this.u = false;
               this.t = false;
               if (var14 < 0 || var14 > 15) {
                  var14 = 15;
               }

               if (var2) {
                  var14 += 16;
               }

               int var18 = this.f[var14];
               if (Config.isCustomColors()) {
                  var18 = CustomColors.getTextColor(var14, var18);
               }

               this.q = var18;
               U var21 = new U(var18 >> 16, var18 >> 8 & 0xFF, var18 & 0xFF, (int)(this.p * 255.0F));
               var3.boZ = var21;
               W.a(var21);
            } else if (var14 == 16) {
               this.r = true;
            } else if (var14 == 17) {
               this.s = true;
            } else if (var14 == 18) {
               this.v = true;
            } else if (var14 == 19) {
               this.u = true;
            } else if (var14 == 20) {
               this.t = true;
            } else if (var14 == 21) {
               this.r = false;
               this.s = false;
               this.v = false;
               this.u = false;
               this.t = false;
               this.setColor(this.m, this.n, this.o, this.p);
            }

            var6++;
         } else {
            if (var4 != null) {
               Pair var8 = (Pair)var4.get(var6);
               if (var8 != null) {
                  aCN var9 = (aCN)var8.getA();
                  var3.bpa = var9;
                  var3.bpb = (Integer)var8.getB();
                  if (var9.bqU() == net.badlion.a.aCN.a.CHROMA) {
                     var5 = true;
                  } else {
                     U var10 = new U(var9.Ay());
                     if (var2) {
                        var10.set(var10.getRed() / 4, var10.getGreen() / 4, var10.getBlue() / 4, var10.getAlpha());
                     }

                     W.a(var10);
                  }
               }
            }

            if (aOW.cUI != null || var5) {
               aCN var12 = aOW.cUI;
               if (var5 && aOW.cUI == null && var3.bpa != null) {
                  aOW.cUI = var3.bpa;
               }

               U var15 = new U();
               if (aOW.cUI.bqU() == net.badlion.a.aCN.a.GRADIENT) {
                  var15.set(aOW.cUI.Y(var6, var1.length() - 1));
               } else {
                  var15.set(W.getChromaColor(aOW.cUI.brd(), (int)this.i, (int)this.j));
               }

               if (var2) {
                  var15.set(var15.getRed() / 4, var15.getGreen() / 4, var15.getBlue() / 4, var15.getAlpha());
               }

               W.a(var15);
               aOW.cUI = var12;
            }

            int var13 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
               .indexOf(var7);
            if (this.r && var13 != -1) {
               int var16 = this.a(var7);

               char var19;
               do {
                  var13 = this.b
                     .nextInt(
                        "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                           .length()
                     );
                  var19 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                     .charAt(var13);
               } while (var16 != this.a(var19));

               var7 = var19;
            }

            float var17 = var13 != -1 && !this.k ? this.offsetBold - 0.01F : 0.5F;
            boolean var20 = (var7 == 0 || var13 == -1 || this.k) && var2;
            if (var20) {
               this.i -= var17;
               this.j -= var17;
            }

            float var11 = this.a(var7, this.t);
            if (var20) {
               this.i += var17;
               this.j += var17;
            }

            if (this.s) {
               this.i += var17;
               if (var20) {
                  this.i -= var17;
                  this.j -= var17;
               }

               this.a(var7, this.t);
               this.i -= var17;
               if (var20) {
                  this.i += var17;
                  this.j += var17;
               }

               var11 += var17;
            }

            this.doDraw(var11);
         }
      }

      db.iW.aea();
   }

   protected void doDraw(float var1) {
      if (this.v) {
         bfx var2 = bfx.a();
         bfd var3 = var2.c();
         bfl.x();
         var3.a(7, bms.e);
         var3.b((double)this.i, (double)(this.j + this.a / 2), 0.0).d();
         var3.b((double)(this.i + var1), (double)(this.j + this.a / 2), 0.0).d();
         var3.b((double)(this.i + var1), (double)(this.j + this.a / 2 - 1.0F), 0.0).d();
         var3.b((double)this.i, (double)(this.j + this.a / 2 - 1.0F), 0.0).d();
         var2.b();
         bfl.w();
      }

      if (this.u) {
         bfx var5 = bfx.a();
         bfd var6 = var5.c();
         bfl.x();
         var6.a(7, bms.e);
         int var4 = this.u ? -1 : 0;
         var6.b((double)(this.i + var4), (double)(this.j + this.a), 0.0).d();
         var6.b((double)(this.i + var1), (double)(this.j + this.a), 0.0).d();
         var6.b((double)(this.i + var1), (double)(this.j + this.a - 1.0F), 0.0).d();
         var6.b((double)(this.i + var4), (double)(this.j + this.a - 1.0F), 0.0).d();
         var5.b();
         bfl.w();
      }

      this.i += var1;
   }

   private int a(String var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (this.l) {
         int var7 = this.a(this.c(var1));
         var2 = var2 + var4 - var7;
      }

      return this.b(var1, var2, var3, var5, var6);
   }

   private int b(String var1, float var2, float var3, int var4, boolean var5) {
      if (var1 == null) {
         return 0;
      } else {
         if (this.l) {
            var1 = this.c(var1);
         }

         if ((var4 & -67108864) == 0) {
            var4 |= -16777216;
         }

         if (var5) {
            var4 = (var4 & 16579836) >> 2 | var4 & 0xFF000000;
         }

         this.m = (var4 >> 16 & 0xFF) / 255.0F;
         this.n = (var4 >> 8 & 0xFF) / 255.0F;
         this.o = (var4 & 0xFF) / 255.0F;
         this.p = (var4 >> 24 & 0xFF) / 255.0F;
         this.setColor(this.m, this.n, this.o, this.p);
         this.i = var2;
         this.j = var3;
         if (var5 && this.rendering3D) {
            db.iW.s(0.0F, 0.0F, 0.01F);
         }

         this.a(var1, var5);
         if (var5 && this.rendering3D) {
            db.iW.s(0.0F, 0.0F, -0.01F);
         }

         return (int)this.i;
      }
   }

   public int a(String var1) {
      int var2 = db.customFontManager.getMCStringWidth(var1);
      if (var2 != -1) {
         return var2;
      } else if (var1 == null) {
         return 0;
      } else {
         float var7 = 0.0F;
         boolean var3 = false;

         for (int var4 = 0; var4 < var1.length(); var4++) {
            char var5 = var1.charAt(var4);
            float var6 = this.getCharWidthFloat(var5);
            if (var6 < 0.0F && var4 < var1.length() - 1) {
               var5 = var1.charAt(++var4);
               if (var5 == 'l' || var5 == 'L') {
                  var3 = true;
               } else if (var5 == 'r' || var5 == 'R') {
                  var3 = false;
               }

               var6 = 0.0F;
            }

            var7 += var6;
            if (var3 && var6 > 0.0F) {
               var7 += this.k ? 1.0F : this.offsetBold;
            }
         }

         return Math.round(var7);
      }
   }

   public int a(char var1) {
      return db.badlionFontRenderer.getCharWidthDefaultFontRendererInt(var1);
   }

   private float getCharWidthFloat(char var1) {
      if (db.minecraft.UO().ace() && var1 <= '~') {
         return net.badlion.clientcommon.util.h.k(var1);
      } else if (var1 == 167) {
         return -1.0F;
      } else if (var1 != ' ' && var1 != 160) {
         int var2 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         if (var1 <= 0 || var2 == -1 || this.k && !net.badlion.clientcommon.util.h.cCx) {
            if (this.e[var1] != 0) {
               int var3 = this.e[var1] >>> 4;
               int var4 = this.e[var1] & 15;
               var4++;
               return (var4 - var3) / 2 + 1;
            } else {
               return 0.0F;
            }
         } else {
            return this.charWidthFloat[var2];
         }
      } else {
         return this.charWidthFloat[32];
      }
   }

   public String a(String var1, int var2) {
      return this.a(var1, var2, false);
   }

   public String a(String var1, int var2, boolean var3) {
      StringBuilder var4 = new StringBuilder();
      float var5 = 0.0F;
      int var6 = var3 ? var1.length() - 1 : 0;
      int var7 = var3 ? -1 : 1;
      boolean var8 = false;
      boolean var9 = false;

      for (int var10 = var6; var10 >= 0 && var10 < var1.length() && var5 < var2; var10 += var7) {
         char var11 = var1.charAt(var10);
         float var12 = this.getCharWidthFloat(var11);
         if (var8) {
            var8 = false;
            if (var11 == 'l' || var11 == 'L') {
               var9 = true;
            } else if (var11 == 'r' || var11 == 'R') {
               var9 = false;
            }
         } else if (var12 < 0.0F) {
            var8 = true;
         } else {
            var5 += var12;
            if (var9) {
               var5++;
            }
         }

         if (var5 > var2) {
            break;
         }

         if (var3) {
            var4.insert(0, var11);
         } else {
            var4.append(var11);
         }
      }

      return var4.toString();
   }

   private String d(String var1) {
      while (var1 != null && var1.endsWith("\n")) {
         var1 = var1.substring(0, var1.length() - 1);
      }

      return var1;
   }

   public void a(String var1, int var2, int var3, int var4, int var5) {
      if (this.blend) {
         bfl.getBlendState(this.oldBlendState);
         bfl.l();
         bfl.b(770, 771);
      }

      this.e();
      this.q = var5;
      var1 = this.d(var1);
      this.a(var1, var2, var3, var4, false);
      if (this.blend) {
         bfl.setBlendState(this.oldBlendState);
      }
   }

   private void a(String var1, int var2, int var3, int var4, boolean var5) {
      for (String var7 : this.c(var1, var4)) {
         this.a(var7, var2, var3, var4, this.q, var5);
         var3 += this.a;
      }
   }

   public int b(String var1, int var2) {
      return this.a * this.c(var1, var2).size();
   }

   public void a(boolean var1) {
      this.k = var1;
   }

   public boolean a() {
      return this.k;
   }

   public void b(boolean var1) {
      this.l = var1;
   }

   public List<String> c(String var1, int var2) {
      return Arrays.asList(this.d(var1, var2).split("\n"));
   }

   String d(String var1, int var2) {
      if (var1.length() <= 1) {
         return var1;
      } else {
         int var3 = this.e(var1, var2);
         if (var1.length() <= var3) {
            return var1;
         } else {
            String var4 = var1.substring(0, var3);
            char var5 = var1.charAt(var3);
            boolean var6 = var5 == ' ' || var5 == '\n';
            String var7 = b(var4) + var1.substring(var3 + (var6 ? 1 : 0));
            return var4 + "\n" + this.d(var7, var2);
         }
      }
   }

   private int e(String var1, int var2) {
      int var3 = var1.length();
      float var4 = 0.0F;
      int var5 = 0;
      int var6 = -1;

      for (boolean var7 = false; var5 < var3; var5++) {
         char var8 = var1.charAt(var5);
         switch (var8) {
            case '\n':
               var5--;
               break;
            case ' ':
               var6 = var5;
            default:
               var4 += this.a(var8);
               if (var7) {
                  var4++;
               }
               break;
            case '§':
               if (var5 < var3 - 1) {
                  char var9 = var1.charAt(++var5);
                  if (var9 == 'l' || var9 == 'L') {
                     var7 = true;
                  } else if (var9 == 'r' || var9 == 'R' || c(var9)) {
                     var7 = false;
                  }
               }
         }

         if (var8 == '\n') {
            var6 = ++var5;
            break;
         }

         if (Math.round(var4) > var2) {
            break;
         }
      }

      return var5 != var3 && var6 != -1 && var6 < var5 ? var6 : var5;
   }

   private static boolean c(char var0) {
      return var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'f' || var0 >= 'A' && var0 <= 'F';
   }

   private static boolean d(char var0) {
      return var0 >= 'k' && var0 <= 'o' || var0 >= 'K' && var0 <= 'O' || var0 == 'r' || var0 == 'R';
   }

   public static String b(String var0) {
      String var1 = "";
      int var2 = -1;
      int var3 = var0.length();

      while ((var2 = var0.indexOf(167, var2 + 1)) != -1) {
         if (var2 < var3 - 1) {
            char var4 = var0.charAt(var2 + 1);
            if (c(var4)) {
               var1 = "§" + var4;
            } else if (d(var4)) {
               var1 = var1 + "§" + var4;
            }
         }
      }

      return var1;
   }

   public boolean b() {
      return this.l;
   }

   public int b(char var1) {
      int var2 = "0123456789abcdef".indexOf(var1);
      if (var2 >= 0 && var2 < this.f.length) {
         int var3 = this.f[var2];
         if (Config.isCustomColors()) {
            var3 = CustomColors.getTextColor(var2, var3);
         }

         return var3;
      } else {
         return 16777215;
      }
   }

   protected void setColor(float var1, float var2, float var3, float var4) {
      bfl.c(var1, var2, var3, var4);
   }

   protected void enableAlpha() {
      bfl.d();
   }

   protected void bindTexture(jy var1) {
      this.h.a(var1);
   }

   protected InputStream getResourceInputStream(jy var1) {
      return ave.A().Q().a(var1).b();
   }
}
