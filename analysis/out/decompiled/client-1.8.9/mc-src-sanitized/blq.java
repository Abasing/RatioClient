import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class blq {
   private static final Logger a = LogManager.getLogger();
   private static final blp b = new blp();
   private static blq c = null;
   private static int d = -1;
   private static boolean e = true;
   private final Map<String, Object> f = Maps.newHashMap();
   private final List<String> g = Lists.newArrayList();
   private final List<Integer> h = Lists.newArrayList();
   private final List<blv> i = Lists.newArrayList();
   private final List<Integer> j = Lists.newArrayList();
   private final Map<String, blv> k = Maps.newHashMap();
   private final int l;
   private final String m;
   private final boolean n;
   private boolean o;
   private final blo p;
   private final List<Integer> q;
   private final List<String> r;
   private final blt s;
   private final blt t;

   public blq(bni var1, String var2) throws IOException {
      JsonParser snowman = new JsonParser();
      jy snowmanx = new jy("shaders/program/" + snowman + ".json");
      this.m = snowman;
      InputStream snowmanxx = null;

      try {
         snowmanxx = snowman.a(snowmanx).b();
         JsonObject snowmanxxx = snowman.parse(IOUtils.toString(snowmanxx, Charsets.UTF_8)).getAsJsonObject();
         String snowmanxxxx = ni.h(snowmanxxx, "vertex");
         String snowmanxxxxx = ni.h(snowmanxxx, "fragment");
         JsonArray snowmanxxxxxx = ni.a(snowmanxxx, "samplers", null);
         if (snowmanxxxxxx != null) {
            int snowmanxxxxxxx = 0;

            for (JsonElement snowmanxxxxxxxx : snowmanxxxxxx) {
               try {
                  this.a(snowmanxxxxxxxx);
               } catch (Exception var25) {
                  kc snowmanxxxxxxxxx = kc.a(var25);
                  snowmanxxxxxxxxx.a("samplers[" + snowmanxxxxxxx + "]");
                  throw snowmanxxxxxxxxx;
               }

               snowmanxxxxxxx++;
            }
         }

         JsonArray snowmanxxxxxxx = ni.a(snowmanxxx, "attributes", null);
         if (snowmanxxxxxxx != null) {
            int snowmanxxxxxxxx = 0;
            this.q = Lists.newArrayListWithCapacity(snowmanxxxxxxx.size());
            this.r = Lists.newArrayListWithCapacity(snowmanxxxxxxx.size());

            for (JsonElement snowmanxxxxxxxxx : snowmanxxxxxxx) {
               try {
                  this.r.add(ni.a(snowmanxxxxxxxxx, "attribute"));
               } catch (Exception var24) {
                  kc snowmanxxxxxxxxxx = kc.a(var24);
                  snowmanxxxxxxxxxx.a("attributes[" + snowmanxxxxxxxx + "]");
                  throw snowmanxxxxxxxxxx;
               }

               snowmanxxxxxxxx++;
            }
         } else {
            this.q = null;
            this.r = null;
         }

         JsonArray snowmanxxxxxxxx = ni.a(snowmanxxx, "uniforms", null);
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

         this.p = blo.a(ni.a(snowmanxxx, "blend", null));
         this.n = ni.a(snowmanxxx, "cull", true);
         this.s = blt.a(snowman, blt.a.a, snowmanxxxx);
         this.t = blt.a(snowman, blt.a.b, snowmanxxxxx);
         this.l = blu.b().c();
         blu.b().b(this);
         this.i();
         if (this.r != null) {
            for (String snowmanxxxxxxxxx : this.r) {
               int snowmanxxxxxxxxxx = bqs.b(this.l, snowmanxxxxxxxxx);
               this.q.add(snowmanxxxxxxxxxx);
            }
         }
      } catch (Exception var26) {
         kc snowmanxxxxxxxxx = kc.a(var26);
         snowmanxxxxxxxxx.b(snowmanx.a());
         throw snowmanxxxxxxxxx;
      } finally {
         IOUtils.closeQuietly(snowmanxx);
      }

      this.d();
   }

   public void a() {
      blu.b().a(this);
   }

   public void b() {
      bqs.d(0);
      d = -1;
      c = null;
      e = true;

      for (int snowman = 0; snowman < this.h.size(); snowman++) {
         if (this.f.get(this.g.get(snowman)) != null) {
            bfl.g(bqs.q + snowman);
            bfl.i(0);
         }
      }
   }

   public void c() {
      this.o = false;
      c = this;
      this.p.a();
      if (this.l != d) {
         bqs.d(this.l);
         d = this.l;
      }

      if (this.n) {
         bfl.o();
      } else {
         bfl.p();
      }

      for (int snowman = 0; snowman < this.h.size(); snowman++) {
         if (this.f.get(this.g.get(snowman)) != null) {
            bfl.g(bqs.q + snowman);
            bfl.w();
            Object snowmanx = this.f.get(this.g.get(snowman));
            int snowmanxx = -1;
            if (snowmanx instanceof bfw) {
               snowmanxx = ((bfw)snowmanx).g;
            } else if (snowmanx instanceof bmk) {
               snowmanxx = ((bmk)snowmanx).b();
            } else if (snowmanx instanceof Integer) {
               snowmanxx = (Integer)snowmanx;
            }

            if (snowmanxx != -1) {
               bfl.i(snowmanxx);
               bqs.f(bqs.a(this.l, this.g.get(snowman)), snowman);
            }
         }
      }

      for (blv snowmanxxx : this.i) {
         snowmanxxx.b();
      }
   }

   public void d() {
      this.o = true;
   }

   public blv a(String var1) {
      return this.k.containsKey(snowman) ? this.k.get(snowman) : null;
   }

   public blv b(String var1) {
      return (blv)(this.k.containsKey(snowman) ? this.k.get(snowman) : b);
   }

   private void i() {
      int snowman = 0;

      for (int snowmanx = 0; snowman < this.g.size(); snowmanx++) {
         String snowmanxx = this.g.get(snowman);
         int snowmanxxx = bqs.a(this.l, snowmanxx);
         if (snowmanxxx == -1) {
            a.warn("Shader " + this.m + "could not find sampler named " + snowmanxx + " in the specified shader program.");
            this.f.remove(snowmanxx);
            this.g.remove(snowmanx);
            snowmanx--;
         } else {
            this.h.add(snowmanxxx);
         }

         snowman++;
      }

      for (blv snowmanx : this.i) {
         String snowmanxx = snowmanx.a();
         int snowmanxxx = bqs.a(this.l, snowmanxx);
         if (snowmanxxx == -1) {
            a.warn("Could not find uniform named " + snowmanxx + " in the specified" + " shader program.");
         } else {
            this.j.add(snowmanxxx);
            snowmanx.b(snowmanxxx);
            this.k.put(snowmanxx, snowmanx);
         }
      }
   }

   private void a(JsonElement var1) throws kc {
      JsonObject snowman = ni.l(snowman, "sampler");
      String snowmanx = ni.h(snowman, "name");
      if (!ni.a(snowman, "file")) {
         this.f.put(snowmanx, null);
         this.g.add(snowmanx);
      } else {
         this.g.add(snowmanx);
      }
   }

   public void a(String var1, Object var2) {
      if (this.f.containsKey(snowman)) {
         this.f.remove(snowman);
      }

      this.f.put(snowman, snowman);
      this.d();
   }

   private void b(JsonElement var1) throws kc {
      JsonObject snowman = ni.l(snowman, "uniform");
      String snowmanx = ni.h(snowman, "name");
      int snowmanxx = blv.a(ni.h(snowman, "type"));
      int snowmanxxx = ni.m(snowman, "count");
      float[] snowmanxxxx = new float[Math.max(snowmanxxx, 16)];
      JsonArray snowmanxxxxx = ni.t(snowman, "values");
      if (snowmanxxxxx.size() != snowmanxxx && snowmanxxxxx.size() > 1) {
         throw new kc("Invalid amount of values specified (expected " + snowmanxxx + ", found " + snowmanxxxxx.size() + ")");
      } else {
         int snowmanxxxxxx = 0;

         for (JsonElement snowmanxxxxxxx : snowmanxxxxx) {
            try {
               snowmanxxxx[snowmanxxxxxx] = ni.d(snowmanxxxxxxx, "value");
            } catch (Exception var13) {
               kc snowmanxxxxxxxx = kc.a(var13);
               snowmanxxxxxxxx.a("values[" + snowmanxxxxxx + "]");
               throw snowmanxxxxxxxx;
            }

            snowmanxxxxxx++;
         }

         if (snowmanxxx > 1 && snowmanxxxxx.size() == 1) {
            while (snowmanxxxxxx < snowmanxxx) {
               snowmanxxxx[snowmanxxxxxx] = snowmanxxxx[0];
               snowmanxxxxxx++;
            }
         }

         int snowmanxxxxxxx = snowmanxxx > 1 && snowmanxxx <= 4 && snowmanxx < 8 ? snowmanxxx - 1 : 0;
         blv snowmanxxxxxxxx = new blv(snowmanx, snowmanxx + snowmanxxxxxxx, snowmanxxx, this);
         if (snowmanxx <= 3) {
            snowmanxxxxxxxx.a((int)snowmanxxxx[0], (int)snowmanxxxx[1], (int)snowmanxxxx[2], (int)snowmanxxxx[3]);
         } else if (snowmanxx <= 7) {
            snowmanxxxxxxxx.b(snowmanxxxx[0], snowmanxxxx[1], snowmanxxxx[2], snowmanxxxx[3]);
         } else {
            snowmanxxxxxxxx.a(snowmanxxxx);
         }

         this.i.add(snowmanxxxxxxxx);
      }
   }

   public blt e() {
      return this.s;
   }

   public blt f() {
      return this.t;
   }

   public int h() {
      return this.l;
   }
}
