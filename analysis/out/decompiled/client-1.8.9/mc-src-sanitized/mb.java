import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class mb<K, V extends ma<K>> {
   protected static final Logger a = LogManager.getLogger();
   protected final Gson b;
   private final File c;
   private final Map<String, V> d = Maps.newHashMap();
   private boolean e = true;
   private static final ParameterizedType f = new ParameterizedType() {
      @Override
      public Type[] getActualTypeArguments() {
         return new Type[]{ma.class};
      }

      @Override
      public Type getRawType() {
         return List.class;
      }

      @Override
      public Type getOwnerType() {
         return null;
      }
   };

   public mb(File var1) {
      this.c = snowman;
      GsonBuilder snowman = new GsonBuilder().setPrettyPrinting();
      snowman.registerTypeHierarchyAdapter(ma.class, new mb.a());
      this.b = snowman.create();
   }

   public boolean b() {
      return this.e;
   }

   public void a(boolean var1) {
      this.e = snowman;
   }

   public void a(V var1) {
      this.d.put(this.a(snowman.f()), snowman);

      try {
         this.f();
      } catch (IOException var3) {
         a.warn("Could not save the list after adding a user.", var3);
      }
   }

   public V b(K var1) {
      this.h();
      return this.d.get(this.a(snowman));
   }

   public void c(K var1) {
      this.d.remove(this.a(snowman));

      try {
         this.f();
      } catch (IOException var3) {
         a.warn("Could not save the list after removing a user.", var3);
      }
   }

   public String[] a() {
      return this.d.keySet().toArray(new String[this.d.size()]);
   }

   protected String a(K var1) {
      return snowman.toString();
   }

   protected boolean d(K var1) {
      return this.d.containsKey(this.a(snowman));
   }

   private void h() {
      List<K> snowman = Lists.newArrayList();

      for (V snowmanx : this.d.values()) {
         if (snowmanx.e()) {
            snowman.add(snowmanx.f());
         }
      }

      for (K snowmanxx : snowman) {
         this.d.remove(snowmanxx);
      }
   }

   protected ma<K> a(JsonObject var1) {
      return new ma<>(null, snowman);
   }

   protected Map<String, V> e() {
      return this.d;
   }

   public void f() throws IOException {
      Collection<V> snowman = this.d.values();
      String snowmanx = this.b.toJson(snowman);
      BufferedWriter snowmanxx = null;

      try {
         snowmanxx = Files.newWriter(this.c, Charsets.UTF_8);
         snowmanxx.write(snowmanx);
      } finally {
         IOUtils.closeQuietly(snowmanxx);
      }
   }

   class a implements JsonDeserializer<ma<K>>, JsonSerializer<ma<K>> {
      private a() {
      }

      public JsonElement a(ma<K> var1, Type var2, JsonSerializationContext var3) {
         JsonObject snowman = new JsonObject();
         snowman.a(snowman);
         return snowman;
      }

      public ma<K> a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         if (snowman.isJsonObject()) {
            JsonObject snowman = snowman.getAsJsonObject();
            return mb.this.a(snowman);
         } else {
            return null;
         }
      }
   }
}
