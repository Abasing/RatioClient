import com.google.common.base.Charsets;
import com.google.common.collect.Iterators;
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
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;

public class lt {
   public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
   private final Map<String, lt.a> c = Maps.newHashMap();
   private final Map<UUID, lt.a> d = Maps.newHashMap();
   private final LinkedList<GameProfile> e = Lists.newLinkedList();
   private final MinecraftServer f;
   protected final Gson b;
   private final File g;
   private static final ParameterizedType h = new ParameterizedType() {
      @Override
      public Type[] getActualTypeArguments() {
         return new Type[]{lt.a.class};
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

   public lt(MinecraftServer var1, File var2) {
      this.f = ☃;
      this.g = ☃;
      GsonBuilder ☃ = new GsonBuilder();
      ☃.registerTypeHierarchyAdapter(lt.a.class, new lt.b());
      this.b = ☃.create();
      this.b();
   }

   private static GameProfile a(MinecraftServer var0, String var1) {
      final GameProfile[] ☃ = new GameProfile[1];
      ProfileLookupCallback ☃x = new ProfileLookupCallback() {
         public void onProfileLookupSucceeded(GameProfile var1) {
            ☃[0] = ☃;
         }

         public void onProfileLookupFailed(GameProfile var1, Exception var2x) {
            ☃[0] = null;
         }
      };
      ☃.aE().findProfilesByNames(new String[]{☃}, Agent.MINECRAFT, ☃x);
      if (!☃.af() && ☃[0] == null) {
         UUID ☃xx = wn.a(new GameProfile(null, ☃));
         GameProfile ☃xxx = new GameProfile(☃xx, ☃);
         ☃x.onProfileLookupSucceeded(☃xxx);
      }

      return ☃[0];
   }

   public void a(GameProfile var1) {
      this.a(☃, null);
   }

   private void a(GameProfile var1, Date var2) {
      UUID ☃ = ☃.getId();
      if (☃ == null) {
         Calendar ☃x = Calendar.getInstance();
         ☃x.setTime(new Date());
         ☃x.add(2, 1);
         ☃ = ☃x.getTime();
      }

      String ☃x = ☃.getName().toLowerCase(Locale.ROOT);
      lt.a ☃xx = new lt.a(☃, ☃);
      if (this.d.containsKey(☃)) {
         lt.a ☃xxx = this.d.get(☃);
         this.c.remove(☃xxx.a().getName().toLowerCase(Locale.ROOT));
         this.e.remove(☃);
      }

      this.c.put(☃.getName().toLowerCase(Locale.ROOT), ☃xx);
      this.d.put(☃, ☃xx);
      this.e.addFirst(☃);
      this.c();
   }

   public GameProfile a(String var1) {
      String ☃ = ☃.toLowerCase(Locale.ROOT);
      lt.a ☃x = this.c.get(☃);
      if (☃x != null && new Date().getTime() >= ☃x.c.getTime()) {
         this.d.remove(☃x.a().getId());
         this.c.remove(☃x.a().getName().toLowerCase(Locale.ROOT));
         this.e.remove(☃x.a());
         ☃x = null;
      }

      if (☃x != null) {
         GameProfile ☃xx = ☃x.a();
         this.e.remove(☃xx);
         this.e.addFirst(☃xx);
      } else {
         GameProfile ☃xx = a(this.f, ☃);
         if (☃xx != null) {
            this.a(☃xx);
            ☃x = this.c.get(☃);
         }
      }

      this.c();
      return ☃x == null ? null : ☃x.a();
   }

   public String[] a() {
      List<String> ☃ = Lists.newArrayList(this.c.keySet());
      return ☃.toArray(new String[☃.size()]);
   }

   public GameProfile a(UUID var1) {
      lt.a ☃ = this.d.get(☃);
      return ☃ == null ? null : ☃.a();
   }

   private lt.a b(UUID var1) {
      lt.a ☃ = this.d.get(☃);
      if (☃ != null) {
         GameProfile ☃x = ☃.a();
         this.e.remove(☃x);
         this.e.addFirst(☃x);
      }

      return ☃;
   }

   public void b() {
      BufferedReader ☃ = null;

      try {
         ☃ = Files.newReader(this.g, Charsets.UTF_8);
         List<lt.a> ☃x = (List<lt.a>)this.b.fromJson(☃, h);
         this.c.clear();
         this.d.clear();
         this.e.clear();

         for (lt.a ☃xx : Lists.reverse(☃x)) {
            if (☃xx != null) {
               this.a(☃xx.a(), ☃xx.b());
            }
         }
      } catch (FileNotFoundException var9) {
      } catch (JsonParseException var10) {
      } finally {
         IOUtils.closeQuietly(☃);
      }
   }

   public void c() {
      String ☃ = this.b.toJson(this.a(1000));
      BufferedWriter ☃x = null;

      try {
         ☃x = Files.newWriter(this.g, Charsets.UTF_8);
         ☃x.write(☃);
         return;
      } catch (FileNotFoundException var8) {
         return;
      } catch (IOException var9) {
      } finally {
         IOUtils.closeQuietly(☃x);
      }
   }

   private List<lt.a> a(int var1) {
      ArrayList<lt.a> ☃ = Lists.newArrayList();

      for (GameProfile ☃x : Lists.newArrayList(Iterators.limit(this.e.iterator(), ☃))) {
         lt.a ☃xx = this.b(☃x.getId());
         if (☃xx != null) {
            ☃.add(☃xx);
         }
      }

      return ☃;
   }

   class a {
      private final GameProfile b;
      private final Date c;

      private a(GameProfile var2, Date var3) {
         this.b = ☃;
         this.c = ☃;
      }

      public GameProfile a() {
         return this.b;
      }

      public Date b() {
         return this.c;
      }
   }

   class b implements JsonDeserializer<lt.a>, JsonSerializer<lt.a> {
      private b() {
      }

      public JsonElement a(lt.a var1, Type var2, JsonSerializationContext var3) {
         JsonObject ☃ = new JsonObject();
         ☃.addProperty("name", ☃.a().getName());
         UUID ☃x = ☃.a().getId();
         ☃.addProperty("uuid", ☃x == null ? "" : ☃x.toString());
         ☃.addProperty("expiresOn", lt.a.format(☃.b()));
         return ☃;
      }

      public lt.a a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         if (☃.isJsonObject()) {
            JsonObject ☃ = ☃.getAsJsonObject();
            JsonElement ☃x = ☃.get("name");
            JsonElement ☃xx = ☃.get("uuid");
            JsonElement ☃xxx = ☃.get("expiresOn");
            if (☃x != null && ☃xx != null) {
               String ☃xxxx = ☃xx.getAsString();
               String ☃xxxxx = ☃x.getAsString();
               Date ☃xxxxxx = null;
               if (☃xxx != null) {
                  try {
                     ☃xxxxxx = lt.a.parse(☃xxx.getAsString());
                  } catch (ParseException var14) {
                     ☃xxxxxx = null;
                  }
               }

               if (☃xxxxx != null && ☃xxxx != null) {
                  UUID ☃xxxxxxx;
                  try {
                     ☃xxxxxxx = UUID.fromString(☃xxxx);
                  } catch (Throwable var13) {
                     return null;
                  }

                  return lt.this.new a(new GameProfile(☃xxxxxxx, ☃xxxxx), ☃xxxxxx);
               } else {
                  return null;
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      }
   }
}
