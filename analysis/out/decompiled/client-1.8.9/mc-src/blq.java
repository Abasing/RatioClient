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
      JsonParser ☃ = new JsonParser();
      jy ☃x = new jy("shaders/program/" + ☃ + ".json");
      this.m = ☃;
      InputStream ☃xx = null;

      try {
         ☃xx = ☃.a(☃x).b();
         JsonObject ☃xxx = ☃.parse(IOUtils.toString(☃xx, Charsets.UTF_8)).getAsJsonObject();
         String ☃xxxx = ni.h(☃xxx, "vertex");
         String ☃xxxxx = ni.h(☃xxx, "fragment");
         JsonArray ☃xxxxxx = ni.a(☃xxx, "samplers", null);
         if (☃xxxxxx != null) {
            int ☃xxxxxxx = 0;

            for (JsonElement ☃xxxxxxxx : ☃xxxxxx) {
               try {
                  this.a(☃xxxxxxxx);
               } catch (Exception var25) {
                  kc ☃xxxxxxxxx = kc.a(var25);
                  ☃xxxxxxxxx.a("samplers[" + ☃xxxxxxx + "]");
                  throw ☃xxxxxxxxx;
               }

               ☃xxxxxxx++;
            }
         }

         JsonArray ☃xxxxxxx = ni.a(☃xxx, "attributes", null);
         if (☃xxxxxxx != null) {
            int ☃xxxxxxxx = 0;
            this.q = Lists.newArrayListWithCapacity(☃xxxxxxx.size());
            this.r = Lists.newArrayListWithCapacity(☃xxxxxxx.size());

            for (JsonElement ☃xxxxxxxxx : ☃xxxxxxx) {
               try {
                  this.r.add(ni.a(☃xxxxxxxxx, "attribute"));
               } catch (Exception var24) {
                  kc ☃xxxxxxxxxx = kc.a(var24);
                  ☃xxxxxxxxxx.a("attributes[" + ☃xxxxxxxx + "]");
                  throw ☃xxxxxxxxxx;
               }

               ☃xxxxxxxx++;
            }
         } else {
            this.q = null;
            this.r = null;
         }

         JsonArray ☃xxxxxxxx = ni.a(☃xxx, "uniforms", null);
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

         this.p = blo.a(ni.a(☃xxx, "blend", null));
         this.n = ni.a(☃xxx, "cull", true);
         this.s = blt.a(☃, blt.a.a, ☃xxxx);
         this.t = blt.a(☃, blt.a.b, ☃xxxxx);
         this.l = blu.b().c();
         blu.b().b(this);
         this.i();
         if (this.r != null) {
            for (String ☃xxxxxxxxx : this.r) {
               int ☃xxxxxxxxxx = bqs.b(this.l, ☃xxxxxxxxx);
               this.q.add(☃xxxxxxxxxx);
            }
         }
      } catch (Exception var26) {
         kc ☃xxxxxxxxx = kc.a(var26);
         ☃xxxxxxxxx.b(☃x.a());
         throw ☃xxxxxxxxx;
      } finally {
         IOUtils.closeQuietly(☃xx);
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

      for (int ☃ = 0; ☃ < this.h.size(); ☃++) {
         if (this.f.get(this.g.get(☃)) != null) {
            bfl.g(bqs.q + ☃);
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

      for (int ☃ = 0; ☃ < this.h.size(); ☃++) {
         if (this.f.get(this.g.get(☃)) != null) {
            bfl.g(bqs.q + ☃);
            bfl.w();
            Object ☃x = this.f.get(this.g.get(☃));
            int ☃xx = -1;
            if (☃x instanceof bfw) {
               ☃xx = ((bfw)☃x).g;
            } else if (☃x instanceof bmk) {
               ☃xx = ((bmk)☃x).b();
            } else if (☃x instanceof Integer) {
               ☃xx = (Integer)☃x;
            }

            if (☃xx != -1) {
               bfl.i(☃xx);
               bqs.f(bqs.a(this.l, this.g.get(☃)), ☃);
            }
         }
      }

      for (blv ☃xxx : this.i) {
         ☃xxx.b();
      }
   }

   public void d() {
      this.o = true;
   }

   public blv a(String var1) {
      return this.k.containsKey(☃) ? this.k.get(☃) : null;
   }

   public blv b(String var1) {
      return (blv)(this.k.containsKey(☃) ? this.k.get(☃) : b);
   }

   private void i() {
      int ☃ = 0;

      for (int ☃x = 0; ☃ < this.g.size(); ☃x++) {
         String ☃xx = this.g.get(☃);
         int ☃xxx = bqs.a(this.l, ☃xx);
         if (☃xxx == -1) {
            a.warn("Shader " + this.m + "could not find sampler named " + ☃xx + " in the specified shader program.");
            this.f.remove(☃xx);
            this.g.remove(☃x);
            ☃x--;
         } else {
            this.h.add(☃xxx);
         }

         ☃++;
      }

      for (blv ☃x : this.i) {
         String ☃xx = ☃x.a();
         int ☃xxx = bqs.a(this.l, ☃xx);
         if (☃xxx == -1) {
            a.warn("Could not find uniform named " + ☃xx + " in the specified" + " shader program.");
         } else {
            this.j.add(☃xxx);
            ☃x.b(☃xxx);
            this.k.put(☃xx, ☃x);
         }
      }
   }

   private void a(JsonElement var1) throws kc {
      JsonObject ☃ = ni.l(☃, "sampler");
      String ☃x = ni.h(☃, "name");
      if (!ni.a(☃, "file")) {
         this.f.put(☃x, null);
         this.g.add(☃x);
      } else {
         this.g.add(☃x);
      }
   }

   public void a(String var1, Object var2) {
      if (this.f.containsKey(☃)) {
         this.f.remove(☃);
      }

      this.f.put(☃, ☃);
      this.d();
   }

   private void b(JsonElement var1) throws kc {
      JsonObject ☃ = ni.l(☃, "uniform");
      String ☃x = ni.h(☃, "name");
      int ☃xx = blv.a(ni.h(☃, "type"));
      int ☃xxx = ni.m(☃, "count");
      float[] ☃xxxx = new float[Math.max(☃xxx, 16)];
      JsonArray ☃xxxxx = ni.t(☃, "values");
      if (☃xxxxx.size() != ☃xxx && ☃xxxxx.size() > 1) {
         throw new kc("Invalid amount of values specified (expected " + ☃xxx + ", found " + ☃xxxxx.size() + ")");
      } else {
         int ☃xxxxxx = 0;

         for (JsonElement ☃xxxxxxx : ☃xxxxx) {
            try {
               ☃xxxx[☃xxxxxx] = ni.d(☃xxxxxxx, "value");
            } catch (Exception var13) {
               kc ☃xxxxxxxx = kc.a(var13);
               ☃xxxxxxxx.a("values[" + ☃xxxxxx + "]");
               throw ☃xxxxxxxx;
            }

            ☃xxxxxx++;
         }

         if (☃xxx > 1 && ☃xxxxx.size() == 1) {
            while (☃xxxxxx < ☃xxx) {
               ☃xxxx[☃xxxxxx] = ☃xxxx[0];
               ☃xxxxxx++;
            }
         }

         int ☃xxxxxxx = ☃xxx > 1 && ☃xxx <= 4 && ☃xx < 8 ? ☃xxx - 1 : 0;
         blv ☃xxxxxxxx = new blv(☃x, ☃xx + ☃xxxxxxx, ☃xxx, this);
         if (☃xx <= 3) {
            ☃xxxxxxxx.a((int)☃xxxx[0], (int)☃xxxx[1], (int)☃xxxx[2], (int)☃xxxx[3]);
         } else if (☃xx <= 7) {
            ☃xxxxxxxx.b(☃xxxx[0], ☃xxxx[1], ☃xxxx[2], ☃xxxx[3]);
         } else {
            ☃xxxxxxxx.a(☃xxxx);
         }

         this.i.add(☃xxxxxxxx);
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
