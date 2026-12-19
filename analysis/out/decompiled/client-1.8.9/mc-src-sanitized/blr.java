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
      this.b = snowman;
      this.a = snowman;
      this.j = 0.0F;
      this.k = 0.0F;
      this.h = snowman.c;
      this.i = snowman.d;
      this.c = snowman.toString();
      this.c();
      this.a(snowman, snowman);
   }

   public void a(bmj var1, jy var2) throws IOException, JsonSyntaxException {
      JsonParser snowman = new JsonParser();
      InputStream snowmanx = null;

      try {
         bnh snowmanxx = this.b.a(snowman);
         snowmanx = snowmanxx.b();
         JsonObject snowmanxxx = snowman.parse(IOUtils.toString(snowmanx, Charsets.UTF_8)).getAsJsonObject();
         if (ni.d(snowmanxxx, "targets")) {
            JsonArray snowmanxxxx = snowmanxxx.getAsJsonArray("targets");
            int snowmanxxxxx = 0;

            for (JsonElement snowmanxxxxxx : snowmanxxxx) {
               try {
                  this.a(snowmanxxxxxx);
               } catch (Exception var19) {
                  kc snowmanxxxxxxx = kc.a(var19);
                  snowmanxxxxxxx.a("targets[" + snowmanxxxxx + "]");
                  throw snowmanxxxxxxx;
               }

               snowmanxxxxx++;
            }
         }

         if (ni.d(snowmanxxx, "passes")) {
            JsonArray snowmanxxxx = snowmanxxx.getAsJsonArray("passes");
            int snowmanxxxxx = 0;

            for (JsonElement snowmanxxxxxx : snowmanxxxx) {
               try {
                  this.a(snowman, snowmanxxxxxx);
               } catch (Exception var18) {
                  kc snowmanxxxxxxx = kc.a(var18);
                  snowmanxxxxxxx.a("passes[" + snowmanxxxxx + "]");
                  throw snowmanxxxxxxx;
               }

               snowmanxxxxx++;
            }
         }
      } catch (Exception var20) {
         kc snowmanxxxx = kc.a(var20);
         snowmanxxxx.b(snowman.a());
         throw snowmanxxxx;
      } finally {
         IOUtils.closeQuietly(snowmanx);
      }
   }

   private void a(JsonElement var1) throws kc {
      if (ni.a(snowman)) {
         this.a(snowman.getAsString(), this.h, this.i);
      } else {
         JsonObject snowman = ni.l(snowman, "target");
         String snowmanx = ni.h(snowman, "name");
         int snowmanxx = ni.a(snowman, "width", this.h);
         int snowmanxxx = ni.a(snowman, "height", this.i);
         if (this.e.containsKey(snowmanx)) {
            throw new kc(snowmanx + " is already defined");
         }

         this.a(snowmanx, snowmanxx, snowmanxxx);
      }
   }

   private void a(bmj var1, JsonElement var2) throws IOException {
      JsonObject snowman = ni.l(snowman, "pass");
      String snowmanx = ni.h(snowman, "name");
      String snowmanxx = ni.h(snowman, "intarget");
      String snowmanxxx = ni.h(snowman, "outtarget");
      bfw snowmanxxxx = this.b(snowmanxx);
      bfw snowmanxxxxx = this.b(snowmanxxx);
      if (snowmanxxxx == null) {
         throw new kc("Input target '" + snowmanxx + "' does not exist");
      } else if (snowmanxxxxx == null) {
         throw new kc("Output target '" + snowmanxxx + "' does not exist");
      } else {
         bls snowmanxxxxxx = this.a(snowmanx, snowmanxxxx, snowmanxxxxx);
         JsonArray snowmanxxxxxxx = ni.a(snowman, "auxtargets", null);
         if (snowmanxxxxxxx != null) {
            int snowmanxxxxxxxx = 0;

            for (JsonElement snowmanxxxxxxxxx : snowmanxxxxxxx) {
               try {
                  JsonObject snowmanxxxxxxxxxx = ni.l(snowmanxxxxxxxxx, "auxtarget");
                  String snowmanxxxxxxxxxxx = ni.h(snowmanxxxxxxxxxx, "name");
                  String snowmanxxxxxxxxxxxx = ni.h(snowmanxxxxxxxxxx, "id");
                  bfw snowmanxxxxxxxxxxxxx = this.b(snowmanxxxxxxxxxxxx);
                  if (snowmanxxxxxxxxxxxxx == null) {
                     jy snowmanxxxxxxxxxxxxxx = new jy("textures/effect/" + snowmanxxxxxxxxxxxx + ".png");

                     try {
                        this.b.a(snowmanxxxxxxxxxxxxxx);
                     } catch (FileNotFoundException var24) {
                        throw new kc("Render target or texture '" + snowmanxxxxxxxxxxxx + "' does not exist");
                     }

                     snowman.a(snowmanxxxxxxxxxxxxxx);
                     bmk snowmanxxxxxxxxxxxxxxx = snowman.b(snowmanxxxxxxxxxxxxxx);
                     int snowmanxxxxxxxxxxxxxxxx = ni.m(snowmanxxxxxxxxxx, "width");
                     int snowmanxxxxxxxxxxxxxxxxx = ni.m(snowmanxxxxxxxxxx, "height");
                     boolean snowmanxxxxxxxxxxxxxxxxxx = ni.i(snowmanxxxxxxxxxx, "bilinear");
                     if (snowmanxxxxxxxxxxxxxxxxxx) {
                        GL11.glTexParameteri(3553, 10241, 9729);
                        GL11.glTexParameteri(3553, 10240, 9729);
                     } else {
                        GL11.glTexParameteri(3553, 10241, 9728);
                        GL11.glTexParameteri(3553, 10240, 9728);
                     }

                     snowmanxxxxxx.a(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx.b(), snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx);
                  } else {
                     snowmanxxxxxx.a(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx.a, snowmanxxxxxxxxxxxxx.b);
                  }
               } catch (Exception var25) {
                  kc snowmanxxxxxxxxxxxxxx = kc.a(var25);
                  snowmanxxxxxxxxxxxxxx.a("auxtargets[" + snowmanxxxxxxxx + "]");
                  throw snowmanxxxxxxxxxxxxxx;
               }

               snowmanxxxxxxxx++;
            }
         }

         JsonArray snowmanxxxxxxxx = ni.a(snowman, "uniforms", null);
         if (snowmanxxxxxxxx != null) {
            int snowmanxxxxxxxxx = 0;

            for (JsonElement snowmanxxxxxxxxxx : snowmanxxxxxxxx) {
               try {
                  this.b(snowmanxxxxxxxxxx);
               } catch (Exception var23) {
                  kc snowmanxxxxxxxxxxx = kc.a(var23);
                  snowmanxxxxxxxxxxx.a("uniforms[" + snowmanxxxxxxxxx + "]");
                  throw snowmanxxxxxxxxxxx;
               }

               snowmanxxxxxxxxx++;
            }
         }
      }
   }

   private void b(JsonElement var1) throws kc {
      JsonObject snowman = ni.l(snowman, "uniform");
      String snowmanx = ni.h(snowman, "name");
      blv snowmanxx = this.d.get(this.d.size() - 1).c().a(snowmanx);
      if (snowmanxx == null) {
         throw new kc("Uniform '" + snowmanx + "' does not exist");
      } else {
         float[] snowmanxxx = new float[4];
         int snowmanxxxx = 0;

         for (JsonElement snowmanxxxxx : ni.t(snowman, "values")) {
            try {
               snowmanxxx[snowmanxxxx] = ni.d(snowmanxxxxx, "value");
            } catch (Exception var12) {
               kc snowmanxxxxxx = kc.a(var12);
               snowmanxxxxxx.a("values[" + snowmanxxxx + "]");
               throw snowmanxxxxxx;
            }

            snowmanxxxx++;
         }

         switch (snowmanxxxx) {
            case 0:
            default:
               break;
            case 1:
               snowmanxx.a(snowmanxxx[0]);
               break;
            case 2:
               snowmanxx.a(snowmanxxx[0], snowmanxxx[1]);
               break;
            case 3:
               snowmanxx.a(snowmanxxx[0], snowmanxxx[1], snowmanxxx[2]);
               break;
            case 4:
               snowmanxx.a(snowmanxxx[0], snowmanxxx[1], snowmanxxx[2], snowmanxxx[3]);
         }
      }
   }

   public bfw a(String var1) {
      return this.e.get(snowman);
   }

   public void a(String var1, int var2, int var3) {
      bfw snowman = new bfw(snowman, snowman, true);
      snowman.a(0.0F, 0.0F, 0.0F, 0.0F);
      this.e.put(snowman, snowman);
      if (snowman == this.h && snowman == this.i) {
         this.f.add(snowman);
      }
   }

   public void a() {
      for (bfw snowman : this.e.values()) {
         snowman.a();
      }

      for (bls snowman : this.d) {
         snowman.b();
      }

      this.d.clear();
   }

   public bls a(String var1, bfw var2, bfw var3) throws IOException {
      bls snowman = new bls(this.b, snowman, snowman, snowman);
      this.d.add(this.d.size(), snowman);
      return snowman;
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

      for (bls snowman : this.d) {
         snowman.a(this.g);
      }

      for (bfw snowman : this.f) {
         snowman.a(snowman, snowman);
      }
   }

   public void a(float var1) {
      if (snowman < this.k) {
         this.j = this.j + (1.0F - this.k);
         this.j += snowman;
      } else {
         this.j = this.j + (snowman - this.k);
      }

      this.k = snowman;

      while (this.j > 20.0F) {
         this.j -= 20.0F;
      }

      for (bls snowman : this.d) {
         snowman.a(this.j / 20.0F);
      }
   }

   public final String b() {
      return this.c;
   }

   private bfw b(String var1) {
      if (snowman == null) {
         return null;
      } else {
         return snowman.equals("minecraft:main") ? this.a : this.e.get(snowman);
      }
   }
}
