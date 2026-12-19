import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
import com.mojang.util.UUIDTypeAdapter;
import java.util.Map;
import java.util.UUID;

public class avm {
   private final String a;
   private final String b;
   private final String c;
   private final avm.a d;

   public avm(String var1, String var2, String var3, String var4) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = avm.a.a(snowman);
   }

   public String a() {
      return "token:" + this.c + ":" + this.b;
   }

   public String b() {
      return this.b;
   }

   public String c() {
      return this.a;
   }

   public String d() {
      return this.c;
   }

   public GameProfile e() {
      try {
         UUID snowman = UUIDTypeAdapter.fromString(this.b());
         return new GameProfile(snowman, this.c());
      } catch (IllegalArgumentException var2) {
         return new GameProfile(null, this.c());
      }
   }

   public avm.a f() {
      return this.d;
   }

   public static enum a {
      a("legacy"),
      b("mojang");

      private static final Map<String, avm.a> c = Maps.newHashMap();
      private final String d;

      private a(String var3) {
         this.d = snowman;
      }

      public static avm.a a(String var0) {
         return c.get(snowman.toLowerCase());
      }

      static {
         for (avm.a snowman : values()) {
            c.put(snowman.d, snowman);
         }
      }
   }
}
