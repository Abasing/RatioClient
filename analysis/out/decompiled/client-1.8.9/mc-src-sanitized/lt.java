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
      this.f = snowman;
      this.g = snowman;
      GsonBuilder snowman = new GsonBuilder();
      snowman.registerTypeHierarchyAdapter(lt.a.class, new lt.b());
      this.b = snowman.create();
      this.b();
   }

   private static GameProfile a(MinecraftServer var0, String var1) {
      final GameProfile[] snowman = new GameProfile[1];
      ProfileLookupCallback snowmanx = new ProfileLookupCallback() {
         public void onProfileLookupSucceeded(GameProfile var1) {
            snowman[0] = snowman;
         }

         public void onProfileLookupFailed(GameProfile var1, Exception var2x) {
            snowman[0] = null;
         }
      };
      snowman.aE().findProfilesByNames(new String[]{snowman}, Agent.MINECRAFT, snowmanx);
      if (!snowman.af() && snowman[0] == null) {
         UUID snowmanxx = wn.a(new GameProfile(null, snowman));
         GameProfile snowmanxxx = new GameProfile(snowmanxx, snowman);
         snowmanx.onProfileLookupSucceeded(snowmanxxx);
      }

      return snowman[0];
   }

   public void a(GameProfile var1) {
      this.a(snowman, null);
   }

   private void a(GameProfile var1, Date var2) {
      UUID snowman = snowman.getId();
      if (snowman == null) {
         Calendar snowmanx = Calendar.getInstance();
         snowmanx.setTime(new Date());
         snowmanx.add(2, 1);
         snowman = snowmanx.getTime();
      }

      String snowmanx = snowman.getName().toLowerCase(Locale.ROOT);
      lt.a snowmanxx = new lt.a(snowman, snowman);
      if (this.d.containsKey(snowman)) {
         lt.a snowmanxxx = this.d.get(snowman);
         this.c.remove(snowmanxxx.a().getName().toLowerCase(Locale.ROOT));
         this.e.remove(snowman);
      }

      this.c.put(snowman.getName().toLowerCase(Locale.ROOT), snowmanxx);
      this.d.put(snowman, snowmanxx);
      this.e.addFirst(snowman);
      this.c();
   }

   public GameProfile a(String var1) {
      String snowman = snowman.toLowerCase(Locale.ROOT);
      lt.a snowmanx = this.c.get(snowman);
      if (snowmanx != null && new Date().getTime() >= snowmanx.c.getTime()) {
         this.d.remove(snowmanx.a().getId());
         this.c.remove(snowmanx.a().getName().toLowerCase(Locale.ROOT));
         this.e.remove(snowmanx.a());
         snowmanx = null;
      }

      if (snowmanx != null) {
         GameProfile snowmanxx = snowmanx.a();
         this.e.remove(snowmanxx);
         this.e.addFirst(snowmanxx);
      } else {
         GameProfile snowmanxx = a(this.f, snowman);
         if (snowmanxx != null) {
            this.a(snowmanxx);
            snowmanx = this.c.get(snowman);
         }
      }

      this.c();
      return snowmanx == null ? null : snowmanx.a();
   }

   public String[] a() {
      List<String> snowman = Lists.newArrayList(this.c.keySet());
      return snowman.toArray(new String[snowman.size()]);
   }

   public GameProfile a(UUID var1) {
      lt.a snowman = this.d.get(snowman);
      return snowman == null ? null : snowman.a();
   }

   private lt.a b(UUID var1) {
      lt.a snowman = this.d.get(snowman);
      if (snowman != null) {
         GameProfile snowmanx = snowman.a();
         this.e.remove(snowmanx);
         this.e.addFirst(snowmanx);
      }

      return snowman;
   }

   public void b() {
      BufferedReader snowman = null;

      try {
         snowman = Files.newReader(this.g, Charsets.UTF_8);
         List<lt.a> snowmanx = (List<lt.a>)this.b.fromJson(snowman, h);
         this.c.clear();
         this.d.clear();
         this.e.clear();

         for (lt.a snowmanxx : Lists.reverse(snowmanx)) {
            if (snowmanxx != null) {
               this.a(snowmanxx.a(), snowmanxx.b());
            }
         }
      } catch (FileNotFoundException var9) {
      } catch (JsonParseException var10) {
      } finally {
         IOUtils.closeQuietly(snowman);
      }
   }

   public void c() {
      String snowman = this.b.toJson(this.a(1000));
      BufferedWriter snowmanx = null;

      try {
         snowmanx = Files.newWriter(this.g, Charsets.UTF_8);
         snowmanx.write(snowman);
         return;
      } catch (FileNotFoundException var8) {
         return;
      } catch (IOException var9) {
      } finally {
         IOUtils.closeQuietly(snowmanx);
      }
   }

   private List<lt.a> a(int var1) {
      ArrayList<lt.a> snowman = Lists.newArrayList();

      for (GameProfile snowmanx : Lists.newArrayList(Iterators.limit(this.e.iterator(), snowman))) {
         lt.a snowmanxx = this.b(snowmanx.getId());
         if (snowmanxx != null) {
            snowman.add(snowmanxx);
         }
      }

      return snowman;
   }

   class a {
      private final GameProfile b;
      private final Date c;

      private a(GameProfile var2, Date var3) {
         this.b = snowman;
         this.c = snowman;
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
         JsonObject snowman = new JsonObject();
         snowman.addProperty("name", snowman.a().getName());
         UUID snowmanx = snowman.a().getId();
         snowman.addProperty("uuid", snowmanx == null ? "" : snowmanx.toString());
         snowman.addProperty("expiresOn", lt.a.format(snowman.b()));
         return snowman;
      }

      public lt.a a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         if (snowman.isJsonObject()) {
            JsonObject snowman = snowman.getAsJsonObject();
            JsonElement snowmanx = snowman.get("name");
            JsonElement snowmanxx = snowman.get("uuid");
            JsonElement snowmanxxx = snowman.get("expiresOn");
            if (snowmanx != null && snowmanxx != null) {
               String snowmanxxxx = snowmanxx.getAsString();
               String snowmanxxxxx = snowmanx.getAsString();
               Date snowmanxxxxxx = null;
               if (snowmanxxx != null) {
                  try {
                     snowmanxxxxxx = lt.a.parse(snowmanxxx.getAsString());
                  } catch (ParseException var14) {
                     snowmanxxxxxx = null;
                  }
               }

               if (snowmanxxxxx != null && snowmanxxxx != null) {
                  UUID snowmanxxxxxxx;
                  try {
                     snowmanxxxxxxx = UUID.fromString(snowmanxxxx);
                  } catch (Throwable var13) {
                     return null;
                  }

                  return lt.this.new a(new GameProfile(snowmanxxxxxxx, snowmanxxxxx), snowmanxxxxxx);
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
