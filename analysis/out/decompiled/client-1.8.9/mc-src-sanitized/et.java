import com.google.common.collect.Maps;
import java.util.Map;

public class et {
   private final et.a a;
   private final String b;

   public et(et.a var1, String var2) {
      this.a = snowman;
      this.b = snowman;
   }

   public et.a a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (snowman != null && this.getClass() == snowman.getClass()) {
         et snowman = (et)snowman;
         if (this.a != snowman.a) {
            return false;
         } else {
            return this.b != null ? this.b.equals(snowman.b) : snowman.b == null;
         }
      } else {
         return false;
      }
   }

   @Override
   public String toString() {
      return "ClickEvent{action=" + this.a + ", value='" + this.b + '\'' + '}';
   }

   @Override
   public int hashCode() {
      int snowman = this.a.hashCode();
      return 31 * snowman + (this.b != null ? this.b.hashCode() : 0);
   }

   public static enum a {
      a("open_url", true),
      b("open_file", false),
      c("run_command", true),
      d("twitch_user_info", false),
      e("suggest_command", true),
      f("change_page", true);

      private static final Map<String, et.a> g = Maps.newHashMap();
      private final boolean h;
      private final String i;

      private a(String var3, boolean var4) {
         this.i = snowman;
         this.h = snowman;
      }

      public boolean a() {
         return this.h;
      }

      public String b() {
         return this.i;
      }

      public static et.a a(String var0) {
         return g.get(snowman);
      }

      static {
         for (et.a snowman : values()) {
            g.put(snowman.b(), snowman);
         }
      }
   }
}
