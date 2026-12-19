import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;

public class blr {
   private bfw a;
   private bni b;
   private String c;
   private final List<bls> d = Lists.newArrayList();
   private final Map<String, bfw> e = Maps.newHashMap();
   private final List<bfw> f = Lists.newArrayList();
   private Matrix4f g;
   private int h;
   private int i;
   private float j;
   private float k;

   public blr(bmj var1, bni var2, bfw var3, jy var4) throws IOException, JsonSyntaxException {
      this.b = ☃;
      this.a = ☃;
      this.j = 0.0F;
      this.k = 0.0F;
      this.h = ☃.c;
      this.i = ☃.d;
      this.c = ☃.toString();
      this.c();
      this.a(☃, ☃);
   }

   public void a(bmj var1, jy var2) throws IOException, JsonSyntaxException {
      JsonParser ☃ = new JsonParser();
      InputStream ☃x = null;

      try {
         bnh ☃xx = this.b.a(☃);
         ☃x = ☃xx.b();
         JsonObject ☃xxx = ☃.parse(IOUtils.toString(☃x, Charsets.UTF_8)).getAsJsonObject();
         if (ni.d(☃xxx, "targets")) {
            JsonArray ☃xxxx = ☃xxx.getAsJsonArray("targets");
            int ☃xxxxx = 0;

            for (JsonElement ☃xxxxxx : ☃xxxx) {
               try {
                  this.a(☃xxxxxx);
               } catch (Exception var19) {
                  kc ☃xxxxxxx = kc.a(var19);
                  ☃xxxxxxx.a("targets[" + ☃xxxxx + "]");
                  throw ☃xxxxxxx;
               }

               ☃xxxxx++;
            }
         }

         if (ni.d(☃xxx, "passes")) {
            JsonArray ☃xxxx = ☃xxx.getAsJsonArray("passes");
            int ☃xxxxx = 0;

            for (JsonElement ☃xxxxxx : ☃xxxx) {
               try {
                  this.a(☃, ☃xxxxxx);
               } catch (Exception var18) {
                  kc ☃xxxxxxx = kc.a(var18);
                  ☃xxxxxxx.a("passes[" + ☃xxxxx + "]");
                  throw ☃xxxxxxx;
               }

               ☃xxxxx++;
            }
         }
      } catch (Exception var20) {
         kc ☃xxxx = kc.a(var20);
         ☃xxxx.b(☃.a());
         throw ☃xxxx;
      } finally {
         IOUtils.closeQuietly(☃x);
      }
   }

   private void a(JsonElement var1) throws kc {
      if (ni.a(☃)) {
         this.a(☃.getAsString(), this.h, this.i);
      } else {
         JsonObject ☃ = ni.l(☃, "target");
         String ☃x = ni.h(☃, "name");
         int ☃xx = ni.a(☃, "width", this.h);
         int ☃xxx = ni.a(☃, "height", this.i);
         if (this.e.containsKey(☃x)) {
            throw new kc(☃x + " is already defined");
         }

         this.a(☃x, ☃xx, ☃xxx);
      }
   }

   private void a(bmj var1, JsonElement var2) throws IOException {
      JsonObject ☃ = ni.l(☃, "pass");
      String ☃x = ni.h(☃, "name");
      String ☃xx = ni.h(☃, "intarget");
      String ☃xxx = ni.h(☃, "outtarget");
      bfw ☃xxxx = this.b(☃xx);
      bfw ☃xxxxx = this.b(☃xxx);
      if (☃xxxx == null) {
         throw new kc("Input target '" + ☃xx + "' does not exist");
      } else if (☃xxxxx == null) {
         throw new kc("Output target '" + ☃xxx + "' does not exist");
      } else {
         bls ☃xxxxxx = this.a(☃x, ☃xxxx, ☃xxxxx);
         JsonArray ☃xxxxxxx = ni.a(☃, "auxtargets", null);
         if (☃xxxxxxx != null) {
            int ☃xxxxxxxx = 0;

            for (JsonElement ☃xxxxxxxxx : ☃xxxxxxx) {
               try {
                  JsonObject ☃xxxxxxxxxx = ni.l(☃xxxxxxxxx, "auxtarget");
                  String ☃xxxxxxxxxxx = ni.h(☃xxxxxxxxxx, "name");
                  String ☃xxxxxxxxxxxx = ni.h(☃xxxxxxxxxx, "id");
                  bfw ☃xxxxxxxxxxxxx = this.b(☃xxxxxxxxxxxx);
                  if (☃xxxxxxxxxxxxx == null) {
                     jy ☃xxxxxxxxxxxxxx = new jy("textures/effect/" + ☃xxxxxxxxxxxx + ".png");

                     try {
                        this.b.a(☃xxxxxxxxxxxxxx);
                     } catch (FileNotFoundException var24) {
                        throw new kc("Render target or texture '" + ☃xxxxxxxxxxxx + "' does not exist");
                     }

                     ☃.a(☃xxxxxxxxxxxxxx);
                     bmk ☃xxxxxxxxxxxxxxx = ☃.b(☃xxxxxxxxxxxxxx);
                     int ☃xxxxxxxxxxxxxxxx = ni.m(☃xxxxxxxxxx, "width");
                     int ☃xxxxxxxxxxxxxxxxx = ni.m(☃xxxxxxxxxx, "height");
                     boolean ☃xxxxxxxxxxxxxxxxxx = ni.i(☃xxxxxxxxxx, "bilinear");
                     if (☃xxxxxxxxxxxxxxxxxx) {
                        GL11.glTexParameteri(3553, 10241, 9729);
                        GL11.glTexParameteri(3553, 10240, 9729);
                     } else {
                        GL11.glTexParameteri(3553, 10241, 9728);
                        GL11.glTexParameteri(3553, 10240, 9728);
                     }

                     ☃xxxxxx.a(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxx.b(), ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx);
                  } else {
                     ☃xxxxxx.a(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxx.a, ☃xxxxxxxxxxxxx.b);
                  }
               } catch (Exception var25) {
                  kc ☃xxxxxxxxxxxxxx = kc.a(var25);
                  ☃xxxxxxxxxxxxxx.a("auxtargets[" + ☃xxxxxxxx + "]");
                  throw ☃xxxxxxxxxxxxxx;
               }

               ☃xxxxxxxx++;
            }
         }

         JsonArray ☃xxxxxxxx = ni.a(☃, "uniforms", null);
         if (☃xxxxxxxx != null) {
            int ☃xxxxxxxxx = 0;

            for (JsonElement ☃xxxxxxxxxx : ☃xxxxxxxx) {
               try {
                  this.b(☃xxxxxxxxxx);
               } catch (Exception var23) {
                  kc ☃xxxxxxxxxxx = kc.a(var23);
                  ☃xxxxxxxxxxx.a("uniforms[" + ☃xxxxxxxxx + "]");
                  throw ☃xxxxxxxxxxx;
               }

               ☃xxxxxxxxx++;
            }
         }
      }
   }

   private void b(JsonElement var1) throws kc {
      JsonObject ☃ = ni.l(☃, "uniform");
      String ☃x = ni.h(☃, "name");
      blv ☃xx = this.d.get(this.d.size() - 1).c().a(☃x);
      if (☃xx == null) {
         throw new kc("Uniform '" + ☃x + "' does not exist");
      } else {
         float[] ☃xxx = new float[4];
         int ☃xxxx = 0;

         for (JsonElement ☃xxxxx : ni.t(☃, "values")) {
            try {
               ☃xxx[☃xxxx] = ni.d(☃xxxxx, "value");
            } catch (Exception var12) {
               kc ☃xxxxxx = kc.a(var12);
               ☃xxxxxx.a("values[" + ☃xxxx + "]");
               throw ☃xxxxxx;
            }

            ☃xxxx++;
         }

         switch (☃xxxx) {
            case 0:
            default:
               break;
            case 1:
               ☃xx.a(☃xxx[0]);
               break;
            case 2:
               ☃xx.a(☃xxx[0], ☃xxx[1]);
               break;
            case 3:
               ☃xx.a(☃xxx[0], ☃xxx[1], ☃xxx[2]);
               break;
            case 4:
               ☃xx.a(☃xxx[0], ☃xxx[1], ☃xxx[2], ☃xxx[3]);
         }
      }
   }

   public bfw a(String var1) {
      return this.e.get(☃);
   }

   public void a(String var1, int var2, int var3) {
      bfw ☃ = new bfw(☃, ☃, true);
      ☃.a(0.0F, 0.0F, 0.0F, 0.0F);
      this.e.put(☃, ☃);
      if (☃ == this.h && ☃ == this.i) {
         this.f.add(☃);
      }
   }

   public void a() {
      for (bfw ☃ : this.e.values()) {
         ☃.a();
      }

      for (bls ☃ : this.d) {
         ☃.b();
      }

      this.d.clear();
   }

   public bls a(String var1, bfw var2, bfw var3) throws IOException {
      bls ☃ = new bls(this.b, ☃, ☃, ☃);
      this.d.add(this.d.size(), ☃);
      return ☃;
   }

   private void c() {
      this.g = new Matrix4f();
      this.g.setIdentity();
      this.g.m00 = 2.0F / this.a.a;
      this.g.m11 = 2.0F / -this.a.b;
      this.g.m22 = -0.0020001999F;
      this.g.m33 = 1.0F;
      this.g.m03 = -1.0F;
      this.g.m13 = 1.0F;
      this.g.m23 = -1.0001999F;
   }

   public void a(int var1, int var2) {
      this.h = this.a.a;
      this.i = this.a.b;
      this.c();

      for (bls ☃ : this.d) {
         ☃.a(this.g);
      }

      for (bfw ☃ : this.f) {
         ☃.a(☃, ☃);
      }
   }

   public void a(float var1) {
      if (☃ < this.k) {
         this.j = this.j + (1.0F - this.k);
         this.j += ☃;
      } else {
         this.j = this.j + (☃ - this.k);
      }

      this.k = ☃;

      while (this.j > 20.0F) {
         this.j -= 20.0F;
      }

      for (bls ☃ : this.d) {
         ☃.a(this.j / 20.0F);
      }
   }

   public final String b() {
      return this.c;
   }

   private bfw b(String var1) {
      if (☃ == null) {
         return null;
      } else {
         return ☃.equals("minecraft:main") ? this.a : this.e.get(☃);
      }
   }
}
