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
      this.g = snowman;
      this.f = new bpx(this, snowman);
   }

   @Override
   public void a(bni var1) {
      this.f.a();
      this.e.a();

      for (String snowman : snowman.a()) {
         try {
            for (bnh snowmanx : snowman.b(new jy(snowman, "sounds.json"))) {
               try {
                  Map<String, bph> snowmanxx = this.a(snowmanx.b());

                  for (Entry<String, bph> snowmanxxx : snowmanxx.entrySet()) {
                     this.a(new jy(snowman, snowmanxxx.getKey()), snowmanxxx.getValue());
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
         var2 = (Map)c.fromJson(new InputStreamReader(snowman), d);
      } finally {
         IOUtils.closeQuietly(snowman);
      }

      return var2;
   }

   private void a(jy var1, bph var2) {
      boolean snowman = !this.e.d(snowman);
      bpy snowmanx;
      if (!snowman && !snowman.b()) {
         snowmanx = this.e.a(snowman);
      } else {
         if (!snowman) {
            b.debug("Replaced sound event location {}", new Object[]{snowman});
         }

         snowmanx = new bpy(snowman, 1.0, 1.0, snowman.c());
         this.e.a(snowmanx);
      }

      for (final bph.a snowmanxx : snowman.a()) {
         String snowmanxxx = snowmanxx.a();
         jy snowmanxxxx = new jy(snowmanxxx);
         final String snowmanxxxxx = snowmanxxx.contains(":") ? snowmanxxxx.b() : snowman.b();
         bqb<bpw> snowmanxxxxxx;
         switch (snowmanxx.e()) {
            case a:
               jy snowmanxxxxxxx = new jy(snowmanxxxxx, "sounds/" + snowmanxxxx.a() + ".ogg");
               InputStream snowmanxxxxxxxx = null;

               try {
                  snowmanxxxxxxxx = this.g.a(snowmanxxxxxxx).b();
               } catch (FileNotFoundException var18) {
                  b.warn("File {} does not exist, cannot add it to event {}", new Object[]{snowmanxxxxxxx, snowman});
                  continue;
               } catch (IOException var19) {
                  b.warn("Could not load sound file " + snowmanxxxxxxx + ", cannot add it to event " + snowman, var19);
                  continue;
               } finally {
                  IOUtils.closeQuietly(snowmanxxxxxxxx);
               }

               snowmanxxxxxx = new bqc(new bpw(snowmanxxxxxxx, snowmanxx.c(), snowmanxx.b(), snowmanxx.f()), snowmanxx.d());
               break;
            case b:
               snowmanxxxxxx = new bqb<bpw>() {
                  final jy a = new jy(snowman, snowman.a());

                  @Override
                  public int a() {
                     bpy snowmanxxxxxxx = bpz.this.e.a(this.a);
                     return snowmanxxxxxxx == null ? 0 : snowmanxxxxxxx.a();
                  }

                  public bpw b() {
                     bpy snowmanxxxxxxx = bpz.this.e.a(this.a);
                     return snowmanxxxxxxx == null ? bpz.a : snowmanxxxxxxx.b();
                  }
               };
               break;
            default:
               throw new IllegalStateException("IN YOU FACE");
         }

         snowmanx.a(snowmanxxxxxx);
      }
   }

   public bpy a(jy var1) {
      return this.e.a(snowman);
   }

   public void a(bpj var1) {
      this.f.c(snowman);
   }

   public void a(bpj var1, int var2) {
      this.f.a(snowman, snowman);
   }

   public void a(wn var1, float var2) {
      this.f.a(snowman, snowman);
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
      if (snowman == bpg.a && snowman <= 0.0F) {
         this.b();
      }

      this.f.a(snowman, snowman);
   }

   public void b(bpj var1) {
      this.f.b(snowman);
   }

   public bpy a(bpg... var1) {
      List<bpy> snowman = Lists.newArrayList();

      for (jy snowmanx : this.e.c()) {
         bpy snowmanxx = this.e.a(snowmanx);
         if (ArrayUtils.contains(snowman, snowmanxx.d())) {
            snowman.add(snowmanxx);
         }
      }

      return snowman.isEmpty() ? null : snowman.get(new Random().nextInt(snowman.size()));
   }

   public boolean c(bpj var1) {
      return this.f.a(snowman);
   }
}
