import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bpz implements bnj, km {
   private static final Logger b = LogManager.getLogger();
   private static final Gson c = new GsonBuilder().registerTypeAdapter(bph.class, new bpi()).create();
   private static final ParameterizedType d = new ParameterizedType() {
      @Override
      public Type[] getActualTypeArguments() {
         return new Type[]{String.class, bph.class};
      }

      @Override
      public Type getRawType() {
         return Map.class;
      }

      @Override
      public Type getOwnerType() {
         return null;
      }
   };
   public static final bpw a = new bpw(new jy("meta:missing_sound"), 0.0, 0.0, false);
   private final bqa e = new bqa();
   private final bpx f;
   private final bni g;

   public bpz(bni var1, avh var2) {
      this.g = ☃;
      this.f = new bpx(this, ☃);
   }

   @Override
   public void a(bni var1) {
      this.f.a();
      this.e.a();

      for (String ☃ : ☃.a()) {
         try {
            for (bnh ☃x : ☃.b(new jy(☃, "sounds.json"))) {
               try {
                  Map<String, bph> ☃xx = this.a(☃x.b());

                  for (Entry<String, bph> ☃xxx : ☃xx.entrySet()) {
                     this.a(new jy(☃, ☃xxx.getKey()), ☃xxx.getValue());
                  }
               } catch (RuntimeException var10) {
                  b.warn("Invalid sounds.json", var10);
               }
            }
         } catch (IOException var11) {
         }
      }
   }

   protected Map<String, bph> a(InputStream var1) {
      Map var2;
      try {
         var2 = (Map)c.fromJson(new InputStreamReader(☃), d);
      } finally {
         IOUtils.closeQuietly(☃);
      }

      return var2;
   }

   private void a(jy var1, bph var2) {
      boolean ☃ = !this.e.d(☃);
      bpy ☃x;
      if (!☃ && !☃.b()) {
         ☃x = this.e.a(☃);
      } else {
         if (!☃) {
            b.debug("Replaced sound event location {}", new Object[]{☃});
         }

         ☃x = new bpy(☃, 1.0, 1.0, ☃.c());
         this.e.a(☃x);
      }

      for (final bph.a ☃xx : ☃.a()) {
         String ☃xxx = ☃xx.a();
         jy ☃xxxx = new jy(☃xxx);
         final String ☃xxxxx = ☃xxx.contains(":") ? ☃xxxx.b() : ☃.b();
         bqb<bpw> ☃xxxxxx;
         switch (☃xx.e()) {
            case a:
               jy ☃xxxxxxx = new jy(☃xxxxx, "sounds/" + ☃xxxx.a() + ".ogg");
               InputStream ☃xxxxxxxx = null;

               try {
                  ☃xxxxxxxx = this.g.a(☃xxxxxxx).b();
               } catch (FileNotFoundException var18) {
                  b.warn("File {} does not exist, cannot add it to event {}", new Object[]{☃xxxxxxx, ☃});
                  continue;
               } catch (IOException var19) {
                  b.warn("Could not load sound file " + ☃xxxxxxx + ", cannot add it to event " + ☃, var19);
                  continue;
               } finally {
                  IOUtils.closeQuietly(☃xxxxxxxx);
               }

               ☃xxxxxx = new bqc(new bpw(☃xxxxxxx, ☃xx.c(), ☃xx.b(), ☃xx.f()), ☃xx.d());
               break;
            case b:
               ☃xxxxxx = new bqb<bpw>() {
                  final jy a = new jy(☃, ☃.a());

                  @Override
                  public int a() {
                     bpy ☃xxxxxxx = bpz.this.e.a(this.a);
                     return ☃xxxxxxx == null ? 0 : ☃xxxxxxx.a();
                  }

                  public bpw b() {
                     bpy ☃xxxxxxx = bpz.this.e.a(this.a);
                     return ☃xxxxxxx == null ? bpz.a : ☃xxxxxxx.b();
                  }
               };
               break;
            default:
               throw new IllegalStateException("IN YOU FACE");
         }

         ☃x.a(☃xxxxxx);
      }
   }

   public bpy a(jy var1) {
      return this.e.a(☃);
   }

   public void a(bpj var1) {
      this.f.c(☃);
   }

   public void a(bpj var1, int var2) {
      this.f.a(☃, ☃);
   }

   public void a(wn var1, float var2) {
      this.f.a(☃, ☃);
   }

   public void a() {
      this.f.e();
   }

   public void b() {
      this.f.c();
   }

   public void d() {
      this.f.b();
   }

   @Override
   public void c() {
      this.f.d();
   }

   public void e() {
      this.f.f();
   }

   public void a(bpg var1, float var2) {
      if (☃ == bpg.a && ☃ <= 0.0F) {
         this.b();
      }

      this.f.a(☃, ☃);
   }

   public void b(bpj var1) {
      this.f.b(☃);
   }

   public bpy a(bpg... var1) {
      List<bpy> ☃ = Lists.newArrayList();

      for (jy ☃x : this.e.c()) {
         bpy ☃xx = this.e.a(☃x);
         if (ArrayUtils.contains(☃, ☃xx.d())) {
            ☃.add(☃xx);
         }
      }

      return ☃.isEmpty() ? null : ☃.get(new Random().nextInt(☃.size()));
   }

   public boolean c(bpj var1) {
      return this.f.a(☃);
   }
}
