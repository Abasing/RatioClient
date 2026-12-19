import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;
import com.ibm.icu.text.Bidi;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;

public class avn implements bnj {
   private static final jy[] c = new jy[256];
   private int[] d = new int[256];
   public int a = 9;
   public Random b = new Random();
   private byte[] e = new byte[65536];
   private int[] f = new int[32];
   private final jy g;
   private final bmj h;
   private float i;
   private float j;
   private boolean k;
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

   public avn(avh var1, jy var2, bmj var3, boolean var4) {
      this.g = snowman;
      this.h = snowman;
      this.k = snowman;
      snowman.a(this.g);

      for (int snowman = 0; snowman < 32; snowman++) {
         int snowmanx = (snowman >> 3 & 1) * 85;
         int snowmanxx = (snowman >> 2 & 1) * 170 + snowmanx;
         int snowmanxxx = (snowman >> 1 & 1) * 170 + snowmanx;
         int snowmanxxxx = (snowman >> 0 & 1) * 170 + snowmanx;
         if (snowman == 6) {
            snowmanxx += 85;
         }

         if (snowman.e) {
            int snowmanxxxxx = (snowmanxx * 30 + snowmanxxx * 59 + snowmanxxxx * 11) / 100;
            int snowmanxxxxxx = (snowmanxx * 30 + snowmanxxx * 70) / 100;
            int snowmanxxxxxxx = (snowmanxx * 30 + snowmanxxxx * 70) / 100;
            snowmanxx = snowmanxxxxx;
            snowmanxxx = snowmanxxxxxx;
            snowmanxxxx = snowmanxxxxxxx;
         }

         if (snowman >= 16) {
            snowmanxx /= 4;
            snowmanxxx /= 4;
            snowmanxxxx /= 4;
         }

         this.f[snowman] = (snowmanxx & 0xFF) << 16 | (snowmanxxx & 0xFF) << 8 | snowmanxxxx & 0xFF;
      }

      this.d();
   }

   @Override
   public void a(bni var1) {
      this.c();
   }

   private void c() {
      BufferedImage snowman;
      try {
         snowman = bml.a(ave.A().Q().a(this.g).b());
      } catch (IOException var17) {
         throw new RuntimeException(var17);
      }

      int snowmanx = snowman.getWidth();
      int snowmanxx = snowman.getHeight();
      int[] snowmanxxx = new int[snowmanx * snowmanxx];
      snowman.getRGB(0, 0, snowmanx, snowmanxx, snowmanxxx, 0, snowmanx);
      int snowmanxxxx = snowmanxx / 16;
      int snowmanxxxxx = snowmanx / 16;
      int snowmanxxxxxx = 1;
      float snowmanxxxxxxx = 8.0F / snowmanxxxxx;

      for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < 256; snowmanxxxxxxxx++) {
         int snowmanxxxxxxxxx = snowmanxxxxxxxx % 16;
         int snowmanxxxxxxxxxx = snowmanxxxxxxxx / 16;
         if (snowmanxxxxxxxx == 32) {
            this.d[snowmanxxxxxxxx] = 3 + snowmanxxxxxx;
         }

         int snowmanxxxxxxxxxxx;
         for (snowmanxxxxxxxxxxx = snowmanxxxxx - 1; snowmanxxxxxxxxxxx >= 0; snowmanxxxxxxxxxxx--) {
            int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxx * snowmanxxxxx + snowmanxxxxxxxxxxx;
            boolean snowmanxxxxxxxxxxxxx = true;

            for (int snowmanxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxx < snowmanxxxx && snowmanxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxx++) {
               int snowmanxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxx * snowmanxxxxx + snowmanxxxxxxxxxxxxxx) * snowmanx;
               if ((snowmanxxx[snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxx] >> 24 & 0xFF) != 0) {
                  snowmanxxxxxxxxxxxxx = false;
               }
            }

            if (!snowmanxxxxxxxxxxxxx) {
               break;
            }
         }

         this.d[snowmanxxxxxxxx] = (int)(0.5 + ++snowmanxxxxxxxxxxx * snowmanxxxxxxx) + snowmanxxxxxx;
      }
   }

   private void d() {
      InputStream snowman = null;

      try {
         snowman = ave.A().Q().a(new jy("font/glyph_sizes.bin")).b();
         snowman.read(this.e);
      } catch (IOException var6) {
         throw new RuntimeException(var6);
      } finally {
         IOUtils.closeQuietly(snowman);
      }
   }

   private float a(char var1, boolean var2) {
      if (snowman == ' ') {
         return 4.0F;
      } else {
         int snowman = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(snowman);
         return snowman != -1 && !this.k ? this.a(snowman, snowman) : this.b(snowman, snowman);
      }
   }

   private float a(int var1, boolean var2) {
      int snowman = snowman % 16 * 8;
      int snowmanx = snowman / 16 * 8;
      int snowmanxx = snowman ? 1 : 0;
      this.h.a(this.g);
      int snowmanxxx = this.d[snowman];
      float snowmanxxxx = snowmanxxx - 0.01F;
      GL11.glBegin(5);
      GL11.glTexCoord2f(snowman / 128.0F, snowmanx / 128.0F);
      GL11.glVertex3f(this.i + snowmanxx, this.j, 0.0F);
      GL11.glTexCoord2f(snowman / 128.0F, (snowmanx + 7.99F) / 128.0F);
      GL11.glVertex3f(this.i - snowmanxx, this.j + 7.99F, 0.0F);
      GL11.glTexCoord2f((snowman + snowmanxxxx - 1.0F) / 128.0F, snowmanx / 128.0F);
      GL11.glVertex3f(this.i + snowmanxxxx - 1.0F + snowmanxx, this.j, 0.0F);
      GL11.glTexCoord2f((snowman + snowmanxxxx - 1.0F) / 128.0F, (snowmanx + 7.99F) / 128.0F);
      GL11.glVertex3f(this.i + snowmanxxxx - 1.0F - snowmanxx, this.j + 7.99F, 0.0F);
      GL11.glEnd();
      return snowmanxxx;
   }

   private jy a(int var1) {
      if (c[snowman] == null) {
         c[snowman] = new jy(String.format("textures/font/unicode_page_%02x.png", snowman));
      }

      return c[snowman];
   }

   private void b(int var1) {
      this.h.a(this.a(snowman));
   }

   private float b(char var1, boolean var2) {
      if (this.e[snowman] == 0) {
         return 0.0F;
      } else {
         int snowman = snowman / 256;
         this.b(snowman);
         int snowmanx = this.e[snowman] >>> 4;
         int snowmanxx = this.e[snowman] & 15;
         float snowmanxxx = snowmanx;
         float snowmanxxxx = snowmanxx + 1;
         float snowmanxxxxx = snowman % 16 * 16 + snowmanxxx;
         float snowmanxxxxxx = (snowman & 255) / 16 * 16;
         float snowmanxxxxxxx = snowmanxxxx - snowmanxxx - 0.02F;
         float snowmanxxxxxxxx = snowman ? 1.0F : 0.0F;
         GL11.glBegin(5);
         GL11.glTexCoord2f(snowmanxxxxx / 256.0F, snowmanxxxxxx / 256.0F);
         GL11.glVertex3f(this.i + snowmanxxxxxxxx, this.j, 0.0F);
         GL11.glTexCoord2f(snowmanxxxxx / 256.0F, (snowmanxxxxxx + 15.98F) / 256.0F);
         GL11.glVertex3f(this.i - snowmanxxxxxxxx, this.j + 7.99F, 0.0F);
         GL11.glTexCoord2f((snowmanxxxxx + snowmanxxxxxxx) / 256.0F, snowmanxxxxxx / 256.0F);
         GL11.glVertex3f(this.i + snowmanxxxxxxx / 2.0F + snowmanxxxxxxxx, this.j, 0.0F);
         GL11.glTexCoord2f((snowmanxxxxx + snowmanxxxxxxx) / 256.0F, (snowmanxxxxxx + 15.98F) / 256.0F);
         GL11.glVertex3f(this.i + snowmanxxxxxxx / 2.0F - snowmanxxxxxxxx, this.j + 7.99F, 0.0F);
         GL11.glEnd();
         return (snowmanxxxx - snowmanxxx) / 2.0F + 1.0F;
      }
   }

   public int a(String var1, float var2, float var3, int var4) {
      return this.a(snowman, snowman, snowman, snowman, true);
   }

   public int a(String var1, int var2, int var3, int var4) {
      return this.a(snowman, (float)snowman, (float)snowman, snowman, false);
   }

   public int a(String var1, float var2, float var3, int var4, boolean var5) {
      bfl.d();
      this.e();
      int snowman;
      if (snowman) {
         snowman = this.b(snowman, snowman + 1.0F, snowman + 1.0F, snowman, true);
         snowman = Math.max(snowman, this.b(snowman, snowman, snowman, snowman, false));
      } else {
         snowman = this.b(snowman, snowman, snowman, snowman, false);
      }

      return snowman;
   }

   private String c(String var1) {
      try {
         Bidi snowman = new Bidi(new ArabicShaping(8).shape(snowman), 127);
         snowman.setReorderingMode(0);
         return snowman.writeReordered(2);
      } catch (ArabicShapingException var3) {
         return snowman;
      }
   }

   private void e() {
      this.r = false;
      this.s = false;
      this.t = false;
      this.u = false;
      this.v = false;
   }

   private void a(String var1, boolean var2) {
      for (int snowman = 0; snowman < snowman.length(); snowman++) {
         char snowmanx = snowman.charAt(snowman);
         if (snowmanx == 167 && snowman + 1 < snowman.length()) {
            int snowmanxx = "0123456789abcdefklmnor".indexOf(snowman.toLowerCase(Locale.ENGLISH).charAt(snowman + 1));
            if (snowmanxx < 16) {
               this.r = false;
               this.s = false;
               this.v = false;
               this.u = false;
               this.t = false;
               if (snowmanxx < 0 || snowmanxx > 15) {
                  snowmanxx = 15;
               }

               if (snowman) {
                  snowmanxx += 16;
               }

               int snowmanxxx = this.f[snowmanxx];
               this.q = snowmanxxx;
               bfl.c((snowmanxxx >> 16) / 255.0F, (snowmanxxx >> 8 & 0xFF) / 255.0F, (snowmanxxx & 0xFF) / 255.0F, this.p);
            } else if (snowmanxx == 16) {
               this.r = true;
            } else if (snowmanxx == 17) {
               this.s = true;
            } else if (snowmanxx == 18) {
               this.v = true;
            } else if (snowmanxx == 19) {
               this.u = true;
            } else if (snowmanxx == 20) {
               this.t = true;
            } else if (snowmanxx == 21) {
               this.r = false;
               this.s = false;
               this.v = false;
               this.u = false;
               this.t = false;
               bfl.c(this.m, this.n, this.o, this.p);
            }

            snowman++;
         } else {
            int snowmanxx = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
               .indexOf(snowmanx);
            if (this.r && snowmanxx != -1) {
               int snowmanxxx = this.a(snowmanx);

               char snowmanxxxx;
               do {
                  snowmanxx = this.b
                     .nextInt(
                        "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                           .length()
                     );
                  snowmanxxxx = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                     .charAt(snowmanxx);
               } while (snowmanxxx != this.a(snowmanxxxx));

               snowmanx = snowmanxxxx;
            }

            float snowmanxxx = this.k ? 0.5F : 1.0F;
            boolean snowmanxxxx = (snowmanx == 0 || snowmanxx == -1 || this.k) && snowman;
            if (snowmanxxxx) {
               this.i -= snowmanxxx;
               this.j -= snowmanxxx;
            }

            float snowmanxxxxx = this.a(snowmanx, this.t);
            if (snowmanxxxx) {
               this.i += snowmanxxx;
               this.j += snowmanxxx;
            }

            if (this.s) {
               this.i += snowmanxxx;
               if (snowmanxxxx) {
                  this.i -= snowmanxxx;
                  this.j -= snowmanxxx;
               }

               this.a(snowmanx, this.t);
               this.i -= snowmanxxx;
               if (snowmanxxxx) {
                  this.i += snowmanxxx;
                  this.j += snowmanxxx;
               }

               snowmanxxxxx++;
            }

            if (this.v) {
               bfx snowmanxxxxxx = bfx.a();
               bfd snowmanxxxxxxx = snowmanxxxxxx.c();
               bfl.x();
               snowmanxxxxxxx.a(7, bms.e);
               snowmanxxxxxxx.b((double)this.i, (double)(this.j + this.a / 2), 0.0).d();
               snowmanxxxxxxx.b((double)(this.i + snowmanxxxxx), (double)(this.j + this.a / 2), 0.0).d();
               snowmanxxxxxxx.b((double)(this.i + snowmanxxxxx), (double)(this.j + this.a / 2 - 1.0F), 0.0).d();
               snowmanxxxxxxx.b((double)this.i, (double)(this.j + this.a / 2 - 1.0F), 0.0).d();
               snowmanxxxxxx.b();
               bfl.w();
            }

            if (this.u) {
               bfx snowmanxxxxxx = bfx.a();
               bfd snowmanxxxxxxx = snowmanxxxxxx.c();
               bfl.x();
               snowmanxxxxxxx.a(7, bms.e);
               int snowmanxxxxxxxx = this.u ? -1 : 0;
               snowmanxxxxxxx.b((double)(this.i + snowmanxxxxxxxx), (double)(this.j + this.a), 0.0).d();
               snowmanxxxxxxx.b((double)(this.i + snowmanxxxxx), (double)(this.j + this.a), 0.0).d();
               snowmanxxxxxxx.b((double)(this.i + snowmanxxxxx), (double)(this.j + this.a - 1.0F), 0.0).d();
               snowmanxxxxxxx.b((double)(this.i + snowmanxxxxxxxx), (double)(this.j + this.a - 1.0F), 0.0).d();
               snowmanxxxxxx.b();
               bfl.w();
            }

            this.i += (int)snowmanxxxxx;
         }
      }
   }

   private int a(String var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (this.l) {
         int snowman = this.a(this.c(snowman));
         snowman = snowman + snowman - snowman;
      }

      return this.b(snowman, snowman, snowman, snowman, snowman);
   }

   private int b(String var1, float var2, float var3, int var4, boolean var5) {
      if (snowman == null) {
         return 0;
      } else {
         if (this.l) {
            snowman = this.c(snowman);
         }

         if ((snowman & -67108864) == 0) {
            snowman |= -16777216;
         }

         if (snowman) {
            snowman = (snowman & 16579836) >> 2 | snowman & 0xFF000000;
         }

         this.m = (snowman >> 16 & 0xFF) / 255.0F;
         this.n = (snowman >> 8 & 0xFF) / 255.0F;
         this.o = (snowman & 0xFF) / 255.0F;
         this.p = (snowman >> 24 & 0xFF) / 255.0F;
         bfl.c(this.m, this.n, this.o, this.p);
         this.i = snowman;
         this.j = snowman;
         this.a(snowman, snowman);
         return (int)this.i;
      }
   }

   public int a(String var1) {
      if (snowman == null) {
         return 0;
      } else {
         int snowman = 0;
         boolean snowmanx = false;

         for (int snowmanxx = 0; snowmanxx < snowman.length(); snowmanxx++) {
            char snowmanxxx = snowman.charAt(snowmanxx);
            int snowmanxxxx = this.a(snowmanxxx);
            if (snowmanxxxx < 0 && snowmanxx < snowman.length() - 1) {
               snowmanxxx = snowman.charAt(++snowmanxx);
               if (snowmanxxx == 'l' || snowmanxxx == 'L') {
                  snowmanx = true;
               } else if (snowmanxxx == 'r' || snowmanxxx == 'R') {
                  snowmanx = false;
               }

               snowmanxxxx = 0;
            }

            snowman += snowmanxxxx;
            if (snowmanx && snowmanxxxx > 0) {
               snowman++;
            }
         }

         return snowman;
      }
   }

   public int a(char var1) {
      if (snowman == 167) {
         return -1;
      } else if (snowman == ' ') {
         return 4;
      } else {
         int snowman = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(snowman);
         if (snowman > 0 && snowman != -1 && !this.k) {
            return this.d[snowman];
         } else if (this.e[snowman] != 0) {
            int snowmanx = this.e[snowman] >>> 4;
            int snowmanxx = this.e[snowman] & 15;
            if (snowmanxx > 7) {
               snowmanxx = 15;
               snowmanx = 0;
            }

            snowmanxx++;
            return (snowmanxx - snowmanx) / 2 + 1;
         } else {
            return 0;
         }
      }
   }

   public String a(String var1, int var2) {
      return this.a(snowman, snowman, false);
   }

   public String a(String var1, int var2, boolean var3) {
      StringBuilder snowman = new StringBuilder();
      int snowmanx = 0;
      int snowmanxx = snowman ? snowman.length() - 1 : 0;
      int snowmanxxx = snowman ? -1 : 1;
      boolean snowmanxxxx = false;
      boolean snowmanxxxxx = false;

      for (int snowmanxxxxxx = snowmanxx; snowmanxxxxxx >= 0 && snowmanxxxxxx < snowman.length() && snowmanx < snowman; snowmanxxxxxx += snowmanxxx) {
         char snowmanxxxxxxx = snowman.charAt(snowmanxxxxxx);
         int snowmanxxxxxxxx = this.a(snowmanxxxxxxx);
         if (snowmanxxxx) {
            snowmanxxxx = false;
            if (snowmanxxxxxxx == 'l' || snowmanxxxxxxx == 'L') {
               snowmanxxxxx = true;
            } else if (snowmanxxxxxxx == 'r' || snowmanxxxxxxx == 'R') {
               snowmanxxxxx = false;
            }
         } else if (snowmanxxxxxxxx < 0) {
            snowmanxxxx = true;
         } else {
            snowmanx += snowmanxxxxxxxx;
            if (snowmanxxxxx) {
               snowmanx++;
            }
         }

         if (snowmanx > snowman) {
            break;
         }

         if (snowman) {
            snowman.insert(0, snowmanxxxxxxx);
         } else {
            snowman.append(snowmanxxxxxxx);
         }
      }

      return snowman.toString();
   }

   private String d(String var1) {
      while (snowman != null && snowman.endsWith("\n")) {
         snowman = snowman.substring(0, snowman.length() - 1);
      }

      return snowman;
   }

   public void a(String var1, int var2, int var3, int var4, int var5) {
      this.e();
      this.q = snowman;
      snowman = this.d(snowman);
      this.a(snowman, snowman, snowman, snowman, false);
   }

   private void a(String var1, int var2, int var3, int var4, boolean var5) {
      for (String snowman : this.c(snowman, snowman)) {
         this.a(snowman, snowman, snowman, snowman, this.q, snowman);
         snowman += this.a;
      }
   }

   public int b(String var1, int var2) {
      return this.a * this.c(snowman, snowman).size();
   }

   public void a(boolean var1) {
      this.k = snowman;
   }

   public boolean a() {
      return this.k;
   }

   public void b(boolean var1) {
      this.l = snowman;
   }

   public List<String> c(String var1, int var2) {
      return Arrays.asList(this.d(snowman, snowman).split("\n"));
   }

   String d(String var1, int var2) {
      int snowman = this.e(snowman, snowman);
      if (snowman.length() <= snowman) {
         return snowman;
      } else {
         String snowmanx = snowman.substring(0, snowman);
         char snowmanxx = snowman.charAt(snowman);
         boolean snowmanxxx = snowmanxx == ' ' || snowmanxx == '\n';
         String snowmanxxxx = b(snowmanx) + snowman.substring(snowman + (snowmanxxx ? 1 : 0));
         return snowmanx + "\n" + this.d(snowmanxxxx, snowman);
      }
   }

   private int e(String var1, int var2) {
      int snowman = snowman.length();
      int snowmanx = 0;
      int snowmanxx = 0;
      int snowmanxxx = -1;

      for (boolean snowmanxxxx = false; snowmanxx < snowman; snowmanxx++) {
         char snowmanxxxxx = snowman.charAt(snowmanxx);
         switch (snowmanxxxxx) {
            case '\n':
               snowmanxx--;
               break;
            case ' ':
               snowmanxxx = snowmanxx;
            default:
               snowmanx += this.a(snowmanxxxxx);
               if (snowmanxxxx) {
                  snowmanx++;
               }
               break;
            case '§':
               if (snowmanxx < snowman - 1) {
                  char snowmanxxxxxx = snowman.charAt(++snowmanxx);
                  if (snowmanxxxxxx == 'l' || snowmanxxxxxx == 'L') {
                     snowmanxxxx = true;
                  } else if (snowmanxxxxxx == 'r' || snowmanxxxxxx == 'R' || c(snowmanxxxxxx)) {
                     snowmanxxxx = false;
                  }
               }
         }

         if (snowmanxxxxx == '\n') {
            snowmanxxx = ++snowmanxx;
            break;
         }

         if (snowmanx > snowman) {
            break;
         }
      }

      return snowmanxx != snowman && snowmanxxx != -1 && snowmanxxx < snowmanxx ? snowmanxxx : snowmanxx;
   }

   private static boolean c(char var0) {
      return snowman >= '0' && snowman <= '9' || snowman >= 'a' && snowman <= 'f' || snowman >= 'A' && snowman <= 'F';
   }

   private static boolean d(char var0) {
      return snowman >= 'k' && snowman <= 'o' || snowman >= 'K' && snowman <= 'O' || snowman == 'r' || snowman == 'R';
   }

   public static String b(String var0) {
      String snowman = "";
      int snowmanx = -1;
      int snowmanxx = snowman.length();

      while ((snowmanx = snowman.indexOf(167, snowmanx + 1)) != -1) {
         if (snowmanx < snowmanxx - 1) {
            char snowmanxxx = snowman.charAt(snowmanx + 1);
            if (c(snowmanxxx)) {
               snowman = "§" + snowmanxxx;
            } else if (d(snowmanxxx)) {
               snowman = snowman + "§" + snowmanxxx;
            }
         }
      }

      return snowman;
   }

   public boolean b() {
      return this.l;
   }

   public int b(char var1) {
      return this.f["0123456789abcdef".indexOf(snowman)];
   }
}
