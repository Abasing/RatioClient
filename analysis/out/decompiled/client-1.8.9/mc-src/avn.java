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
      this.g = ☃;
      this.h = ☃;
      this.k = ☃;
      ☃.a(this.g);

      for (int ☃ = 0; ☃ < 32; ☃++) {
         int ☃x = (☃ >> 3 & 1) * 85;
         int ☃xx = (☃ >> 2 & 1) * 170 + ☃x;
         int ☃xxx = (☃ >> 1 & 1) * 170 + ☃x;
         int ☃xxxx = (☃ >> 0 & 1) * 170 + ☃x;
         if (☃ == 6) {
            ☃xx += 85;
         }

         if (☃.e) {
            int ☃xxxxx = (☃xx * 30 + ☃xxx * 59 + ☃xxxx * 11) / 100;
            int ☃xxxxxx = (☃xx * 30 + ☃xxx * 70) / 100;
            int ☃xxxxxxx = (☃xx * 30 + ☃xxxx * 70) / 100;
            ☃xx = ☃xxxxx;
            ☃xxx = ☃xxxxxx;
            ☃xxxx = ☃xxxxxxx;
         }

         if (☃ >= 16) {
            ☃xx /= 4;
            ☃xxx /= 4;
            ☃xxxx /= 4;
         }

         this.f[☃] = (☃xx & 0xFF) << 16 | (☃xxx & 0xFF) << 8 | ☃xxxx & 0xFF;
      }

      this.d();
   }

   @Override
   public void a(bni var1) {
      this.c();
   }

   private void c() {
      BufferedImage ☃;
      try {
         ☃ = bml.a(ave.A().Q().a(this.g).b());
      } catch (IOException var17) {
         throw new RuntimeException(var17);
      }

      int ☃x = ☃.getWidth();
      int ☃xx = ☃.getHeight();
      int[] ☃xxx = new int[☃x * ☃xx];
      ☃.getRGB(0, 0, ☃x, ☃xx, ☃xxx, 0, ☃x);
      int ☃xxxx = ☃xx / 16;
      int ☃xxxxx = ☃x / 16;
      int ☃xxxxxx = 1;
      float ☃xxxxxxx = 8.0F / ☃xxxxx;

      for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < 256; ☃xxxxxxxx++) {
         int ☃xxxxxxxxx = ☃xxxxxxxx % 16;
         int ☃xxxxxxxxxx = ☃xxxxxxxx / 16;
         if (☃xxxxxxxx == 32) {
            this.d[☃xxxxxxxx] = 3 + ☃xxxxxx;
         }

         int ☃xxxxxxxxxxx;
         for (☃xxxxxxxxxxx = ☃xxxxx - 1; ☃xxxxxxxxxxx >= 0; ☃xxxxxxxxxxx--) {
            int ☃xxxxxxxxxxxx = ☃xxxxxxxxx * ☃xxxxx + ☃xxxxxxxxxxx;
            boolean ☃xxxxxxxxxxxxx = true;

            for (int ☃xxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxx < ☃xxxx && ☃xxxxxxxxxxxxx; ☃xxxxxxxxxxxxxx++) {
               int ☃xxxxxxxxxxxxxxx = (☃xxxxxxxxxx * ☃xxxxx + ☃xxxxxxxxxxxxxx) * ☃x;
               if ((☃xxx[☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxx] >> 24 & 0xFF) != 0) {
                  ☃xxxxxxxxxxxxx = false;
               }
            }

            if (!☃xxxxxxxxxxxxx) {
               break;
            }
         }

         this.d[☃xxxxxxxx] = (int)(0.5 + ++☃xxxxxxxxxxx * ☃xxxxxxx) + ☃xxxxxx;
      }
   }

   private void d() {
      InputStream ☃ = null;

      try {
         ☃ = ave.A().Q().a(new jy("font/glyph_sizes.bin")).b();
         ☃.read(this.e);
      } catch (IOException var6) {
         throw new RuntimeException(var6);
      } finally {
         IOUtils.closeQuietly(☃);
      }
   }

   private float a(char var1, boolean var2) {
      if (☃ == ' ') {
         return 4.0F;
      } else {
         int ☃ = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(☃);
         return ☃ != -1 && !this.k ? this.a(☃, ☃) : this.b(☃, ☃);
      }
   }

   private float a(int var1, boolean var2) {
      int ☃ = ☃ % 16 * 8;
      int ☃x = ☃ / 16 * 8;
      int ☃xx = ☃ ? 1 : 0;
      this.h.a(this.g);
      int ☃xxx = this.d[☃];
      float ☃xxxx = ☃xxx - 0.01F;
      GL11.glBegin(5);
      GL11.glTexCoord2f(☃ / 128.0F, ☃x / 128.0F);
      GL11.glVertex3f(this.i + ☃xx, this.j, 0.0F);
      GL11.glTexCoord2f(☃ / 128.0F, (☃x + 7.99F) / 128.0F);
      GL11.glVertex3f(this.i - ☃xx, this.j + 7.99F, 0.0F);
      GL11.glTexCoord2f((☃ + ☃xxxx - 1.0F) / 128.0F, ☃x / 128.0F);
      GL11.glVertex3f(this.i + ☃xxxx - 1.0F + ☃xx, this.j, 0.0F);
      GL11.glTexCoord2f((☃ + ☃xxxx - 1.0F) / 128.0F, (☃x + 7.99F) / 128.0F);
      GL11.glVertex3f(this.i + ☃xxxx - 1.0F - ☃xx, this.j + 7.99F, 0.0F);
      GL11.glEnd();
      return ☃xxx;
   }

   private jy a(int var1) {
      if (c[☃] == null) {
         c[☃] = new jy(String.format("textures/font/unicode_page_%02x.png", ☃));
      }

      return c[☃];
   }

   private void b(int var1) {
      this.h.a(this.a(☃));
   }

   private float b(char var1, boolean var2) {
      if (this.e[☃] == 0) {
         return 0.0F;
      } else {
         int ☃ = ☃ / 256;
         this.b(☃);
         int ☃x = this.e[☃] >>> 4;
         int ☃xx = this.e[☃] & 15;
         float ☃xxx = ☃x;
         float ☃xxxx = ☃xx + 1;
         float ☃xxxxx = ☃ % 16 * 16 + ☃xxx;
         float ☃xxxxxx = (☃ & 255) / 16 * 16;
         float ☃xxxxxxx = ☃xxxx - ☃xxx - 0.02F;
         float ☃xxxxxxxx = ☃ ? 1.0F : 0.0F;
         GL11.glBegin(5);
         GL11.glTexCoord2f(☃xxxxx / 256.0F, ☃xxxxxx / 256.0F);
         GL11.glVertex3f(this.i + ☃xxxxxxxx, this.j, 0.0F);
         GL11.glTexCoord2f(☃xxxxx / 256.0F, (☃xxxxxx + 15.98F) / 256.0F);
         GL11.glVertex3f(this.i - ☃xxxxxxxx, this.j + 7.99F, 0.0F);
         GL11.glTexCoord2f((☃xxxxx + ☃xxxxxxx) / 256.0F, ☃xxxxxx / 256.0F);
         GL11.glVertex3f(this.i + ☃xxxxxxx / 2.0F + ☃xxxxxxxx, this.j, 0.0F);
         GL11.glTexCoord2f((☃xxxxx + ☃xxxxxxx) / 256.0F, (☃xxxxxx + 15.98F) / 256.0F);
         GL11.glVertex3f(this.i + ☃xxxxxxx / 2.0F - ☃xxxxxxxx, this.j + 7.99F, 0.0F);
         GL11.glEnd();
         return (☃xxxx - ☃xxx) / 2.0F + 1.0F;
      }
   }

   public int a(String var1, float var2, float var3, int var4) {
      return this.a(☃, ☃, ☃, ☃, true);
   }

   public int a(String var1, int var2, int var3, int var4) {
      return this.a(☃, (float)☃, (float)☃, ☃, false);
   }

   public int a(String var1, float var2, float var3, int var4, boolean var5) {
      bfl.d();
      this.e();
      int ☃;
      if (☃) {
         ☃ = this.b(☃, ☃ + 1.0F, ☃ + 1.0F, ☃, true);
         ☃ = Math.max(☃, this.b(☃, ☃, ☃, ☃, false));
      } else {
         ☃ = this.b(☃, ☃, ☃, ☃, false);
      }

      return ☃;
   }

   private String c(String var1) {
      try {
         Bidi ☃ = new Bidi(new ArabicShaping(8).shape(☃), 127);
         ☃.setReorderingMode(0);
         return ☃.writeReordered(2);
      } catch (ArabicShapingException var3) {
         return ☃;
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
      for (int ☃ = 0; ☃ < ☃.length(); ☃++) {
         char ☃x = ☃.charAt(☃);
         if (☃x == 167 && ☃ + 1 < ☃.length()) {
            int ☃xx = "0123456789abcdefklmnor".indexOf(☃.toLowerCase(Locale.ENGLISH).charAt(☃ + 1));
            if (☃xx < 16) {
               this.r = false;
               this.s = false;
               this.v = false;
               this.u = false;
               this.t = false;
               if (☃xx < 0 || ☃xx > 15) {
                  ☃xx = 15;
               }

               if (☃) {
                  ☃xx += 16;
               }

               int ☃xxx = this.f[☃xx];
               this.q = ☃xxx;
               bfl.c((☃xxx >> 16) / 255.0F, (☃xxx >> 8 & 0xFF) / 255.0F, (☃xxx & 0xFF) / 255.0F, this.p);
            } else if (☃xx == 16) {
               this.r = true;
            } else if (☃xx == 17) {
               this.s = true;
            } else if (☃xx == 18) {
               this.v = true;
            } else if (☃xx == 19) {
               this.u = true;
            } else if (☃xx == 20) {
               this.t = true;
            } else if (☃xx == 21) {
               this.r = false;
               this.s = false;
               this.v = false;
               this.u = false;
               this.t = false;
               bfl.c(this.m, this.n, this.o, this.p);
            }

            ☃++;
         } else {
            int ☃xx = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
               .indexOf(☃x);
            if (this.r && ☃xx != -1) {
               int ☃xxx = this.a(☃x);

               char ☃xxxx;
               do {
                  ☃xx = this.b
                     .nextInt(
                        "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                           .length()
                     );
                  ☃xxxx = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                     .charAt(☃xx);
               } while (☃xxx != this.a(☃xxxx));

               ☃x = ☃xxxx;
            }

            float ☃xxx = this.k ? 0.5F : 1.0F;
            boolean ☃xxxx = (☃x == 0 || ☃xx == -1 || this.k) && ☃;
            if (☃xxxx) {
               this.i -= ☃xxx;
               this.j -= ☃xxx;
            }

            float ☃xxxxx = this.a(☃x, this.t);
            if (☃xxxx) {
               this.i += ☃xxx;
               this.j += ☃xxx;
            }

            if (this.s) {
               this.i += ☃xxx;
               if (☃xxxx) {
                  this.i -= ☃xxx;
                  this.j -= ☃xxx;
               }

               this.a(☃x, this.t);
               this.i -= ☃xxx;
               if (☃xxxx) {
                  this.i += ☃xxx;
                  this.j += ☃xxx;
               }

               ☃xxxxx++;
            }

            if (this.v) {
               bfx ☃xxxxxx = bfx.a();
               bfd ☃xxxxxxx = ☃xxxxxx.c();
               bfl.x();
               ☃xxxxxxx.a(7, bms.e);
               ☃xxxxxxx.b((double)this.i, (double)(this.j + this.a / 2), 0.0).d();
               ☃xxxxxxx.b((double)(this.i + ☃xxxxx), (double)(this.j + this.a / 2), 0.0).d();
               ☃xxxxxxx.b((double)(this.i + ☃xxxxx), (double)(this.j + this.a / 2 - 1.0F), 0.0).d();
               ☃xxxxxxx.b((double)this.i, (double)(this.j + this.a / 2 - 1.0F), 0.0).d();
               ☃xxxxxx.b();
               bfl.w();
            }

            if (this.u) {
               bfx ☃xxxxxx = bfx.a();
               bfd ☃xxxxxxx = ☃xxxxxx.c();
               bfl.x();
               ☃xxxxxxx.a(7, bms.e);
               int ☃xxxxxxxx = this.u ? -1 : 0;
               ☃xxxxxxx.b((double)(this.i + ☃xxxxxxxx), (double)(this.j + this.a), 0.0).d();
               ☃xxxxxxx.b((double)(this.i + ☃xxxxx), (double)(this.j + this.a), 0.0).d();
               ☃xxxxxxx.b((double)(this.i + ☃xxxxx), (double)(this.j + this.a - 1.0F), 0.0).d();
               ☃xxxxxxx.b((double)(this.i + ☃xxxxxxxx), (double)(this.j + this.a - 1.0F), 0.0).d();
               ☃xxxxxx.b();
               bfl.w();
            }

            this.i += (int)☃xxxxx;
         }
      }
   }

   private int a(String var1, int var2, int var3, int var4, int var5, boolean var6) {
      if (this.l) {
         int ☃ = this.a(this.c(☃));
         ☃ = ☃ + ☃ - ☃;
      }

      return this.b(☃, ☃, ☃, ☃, ☃);
   }

   private int b(String var1, float var2, float var3, int var4, boolean var5) {
      if (☃ == null) {
         return 0;
      } else {
         if (this.l) {
            ☃ = this.c(☃);
         }

         if ((☃ & -67108864) == 0) {
            ☃ |= -16777216;
         }

         if (☃) {
            ☃ = (☃ & 16579836) >> 2 | ☃ & 0xFF000000;
         }

         this.m = (☃ >> 16 & 0xFF) / 255.0F;
         this.n = (☃ >> 8 & 0xFF) / 255.0F;
         this.o = (☃ & 0xFF) / 255.0F;
         this.p = (☃ >> 24 & 0xFF) / 255.0F;
         bfl.c(this.m, this.n, this.o, this.p);
         this.i = ☃;
         this.j = ☃;
         this.a(☃, ☃);
         return (int)this.i;
      }
   }

   public int a(String var1) {
      if (☃ == null) {
         return 0;
      } else {
         int ☃ = 0;
         boolean ☃x = false;

         for (int ☃xx = 0; ☃xx < ☃.length(); ☃xx++) {
            char ☃xxx = ☃.charAt(☃xx);
            int ☃xxxx = this.a(☃xxx);
            if (☃xxxx < 0 && ☃xx < ☃.length() - 1) {
               ☃xxx = ☃.charAt(++☃xx);
               if (☃xxx == 'l' || ☃xxx == 'L') {
                  ☃x = true;
               } else if (☃xxx == 'r' || ☃xxx == 'R') {
                  ☃x = false;
               }

               ☃xxxx = 0;
            }

            ☃ += ☃xxxx;
            if (☃x && ☃xxxx > 0) {
               ☃++;
            }
         }

         return ☃;
      }
   }

   public int a(char var1) {
      if (☃ == 167) {
         return -1;
      } else if (☃ == ' ') {
         return 4;
      } else {
         int ☃ = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(☃);
         if (☃ > 0 && ☃ != -1 && !this.k) {
            return this.d[☃];
         } else if (this.e[☃] != 0) {
            int ☃x = this.e[☃] >>> 4;
            int ☃xx = this.e[☃] & 15;
            if (☃xx > 7) {
               ☃xx = 15;
               ☃x = 0;
            }

            ☃xx++;
            return (☃xx - ☃x) / 2 + 1;
         } else {
            return 0;
         }
      }
   }

   public String a(String var1, int var2) {
      return this.a(☃, ☃, false);
   }

   public String a(String var1, int var2, boolean var3) {
      StringBuilder ☃ = new StringBuilder();
      int ☃x = 0;
      int ☃xx = ☃ ? ☃.length() - 1 : 0;
      int ☃xxx = ☃ ? -1 : 1;
      boolean ☃xxxx = false;
      boolean ☃xxxxx = false;

      for (int ☃xxxxxx = ☃xx; ☃xxxxxx >= 0 && ☃xxxxxx < ☃.length() && ☃x < ☃; ☃xxxxxx += ☃xxx) {
         char ☃xxxxxxx = ☃.charAt(☃xxxxxx);
         int ☃xxxxxxxx = this.a(☃xxxxxxx);
         if (☃xxxx) {
            ☃xxxx = false;
            if (☃xxxxxxx == 'l' || ☃xxxxxxx == 'L') {
               ☃xxxxx = true;
            } else if (☃xxxxxxx == 'r' || ☃xxxxxxx == 'R') {
               ☃xxxxx = false;
            }
         } else if (☃xxxxxxxx < 0) {
            ☃xxxx = true;
         } else {
            ☃x += ☃xxxxxxxx;
            if (☃xxxxx) {
               ☃x++;
            }
         }

         if (☃x > ☃) {
            break;
         }

         if (☃) {
            ☃.insert(0, ☃xxxxxxx);
         } else {
            ☃.append(☃xxxxxxx);
         }
      }

      return ☃.toString();
   }

   private String d(String var1) {
      while (☃ != null && ☃.endsWith("\n")) {
         ☃ = ☃.substring(0, ☃.length() - 1);
      }

      return ☃;
   }

   public void a(String var1, int var2, int var3, int var4, int var5) {
      this.e();
      this.q = ☃;
      ☃ = this.d(☃);
      this.a(☃, ☃, ☃, ☃, false);
   }

   private void a(String var1, int var2, int var3, int var4, boolean var5) {
      for (String ☃ : this.c(☃, ☃)) {
         this.a(☃, ☃, ☃, ☃, this.q, ☃);
         ☃ += this.a;
      }
   }

   public int b(String var1, int var2) {
      return this.a * this.c(☃, ☃).size();
   }

   public void a(boolean var1) {
      this.k = ☃;
   }

   public boolean a() {
      return this.k;
   }

   public void b(boolean var1) {
      this.l = ☃;
   }

   public List<String> c(String var1, int var2) {
      return Arrays.asList(this.d(☃, ☃).split("\n"));
   }

   String d(String var1, int var2) {
      int ☃ = this.e(☃, ☃);
      if (☃.length() <= ☃) {
         return ☃;
      } else {
         String ☃x = ☃.substring(0, ☃);
         char ☃xx = ☃.charAt(☃);
         boolean ☃xxx = ☃xx == ' ' || ☃xx == '\n';
         String ☃xxxx = b(☃x) + ☃.substring(☃ + (☃xxx ? 1 : 0));
         return ☃x + "\n" + this.d(☃xxxx, ☃);
      }
   }

   private int e(String var1, int var2) {
      int ☃ = ☃.length();
      int ☃x = 0;
      int ☃xx = 0;
      int ☃xxx = -1;

      for (boolean ☃xxxx = false; ☃xx < ☃; ☃xx++) {
         char ☃xxxxx = ☃.charAt(☃xx);
         switch (☃xxxxx) {
            case '\n':
               ☃xx--;
               break;
            case ' ':
               ☃xxx = ☃xx;
            default:
               ☃x += this.a(☃xxxxx);
               if (☃xxxx) {
                  ☃x++;
               }
               break;
            case '§':
               if (☃xx < ☃ - 1) {
                  char ☃xxxxxx = ☃.charAt(++☃xx);
                  if (☃xxxxxx == 'l' || ☃xxxxxx == 'L') {
                     ☃xxxx = true;
                  } else if (☃xxxxxx == 'r' || ☃xxxxxx == 'R' || c(☃xxxxxx)) {
                     ☃xxxx = false;
                  }
               }
         }

         if (☃xxxxx == '\n') {
            ☃xxx = ++☃xx;
            break;
         }

         if (☃x > ☃) {
            break;
         }
      }

      return ☃xx != ☃ && ☃xxx != -1 && ☃xxx < ☃xx ? ☃xxx : ☃xx;
   }

   private static boolean c(char var0) {
      return ☃ >= '0' && ☃ <= '9' || ☃ >= 'a' && ☃ <= 'f' || ☃ >= 'A' && ☃ <= 'F';
   }

   private static boolean d(char var0) {
      return ☃ >= 'k' && ☃ <= 'o' || ☃ >= 'K' && ☃ <= 'O' || ☃ == 'r' || ☃ == 'R';
   }

   public static String b(String var0) {
      String ☃ = "";
      int ☃x = -1;
      int ☃xx = ☃.length();

      while ((☃x = ☃.indexOf(167, ☃x + 1)) != -1) {
         if (☃x < ☃xx - 1) {
            char ☃xxx = ☃.charAt(☃x + 1);
            if (c(☃xxx)) {
               ☃ = "§" + ☃xxx;
            } else if (d(☃xxx)) {
               ☃ = ☃ + "§" + ☃xxx;
            }
         }
      }

      return ☃;
   }

   public boolean b() {
      return this.l;
   }

   public int b(char var1) {
      return this.f["0123456789abcdef".indexOf(☃)];
   }
}
