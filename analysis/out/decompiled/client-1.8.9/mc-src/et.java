import com.google.common.collect.Maps;
import java.util.Map;

public class et {
   private final et.a a;
   private final String b;

   public et(et.a var1, String var2) {
      this.a = ☃;
      this.b = ☃;
   }

   public et.a a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (☃ != null && this.getClass() == ☃.getClass()) {
         et ☃ = (et)☃;
         if (this.a != ☃.a) {
            return false;
         } else {
            return this.b != null ? this.b.equals(☃.b) : ☃.b == null;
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
      int ☃ = this.a.hashCode();
      return 31 * ☃ + (this.b != null ? this.b.hashCode() : 0);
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
         this.i = ☃;
         this.h = ☃;
      }

      public boolean a() {
         return this.h;
      }

      public String b() {
         return this.i;
      }

      public static et.a a(String var0) {
         return g.get(☃);
      }

      static {
         for (et.a ☃ : values()) {
            g.put(☃.b(), ☃);
         }
      }
   }
}
