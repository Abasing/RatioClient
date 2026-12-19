import com.google.common.collect.Maps;
import java.util.Map;

public class ew {
   private final ew.a a;
   private final eu b;

   public ew(ew.a var1, eu var2) {
      this.a = snowman;
      this.b = snowman;
   }

   public ew.a a() {
      return this.a;
   }

   public eu b() {
      return this.b;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (snowman != null && this.getClass() == snowman.getClass()) {
         ew snowman = (ew)snowman;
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
      return "HoverEvent{action=" + this.a + ", value='" + this.b + '\'' + '}';
   }

   @Override
   public int hashCode() {
      int snowman = this.a.hashCode();
      return 31 * snowman + (this.b != null ? this.b.hashCode() : 0);
   }

   public static enum a {
      a("show_text", true),
      b("show_achievement", true),
      c("show_item", true),
      d("show_entity", true);

      private static final Map<String, ew.a> e = Maps.newHashMap();
      private final boolean f;
      private final String g;

      private a(String var3, boolean var4) {
         this.g = snowman;
         this.f = snowman;
      }

      public boolean a() {
         return this.f;
      }

      public String b() {
         return this.g;
      }

      public static ew.a a(String var0) {
         return e.get(snowman);
      }

      static {
         for (ew.a snowman : values()) {
            e.put(snowman.b(), snowman);
         }
      }
   }
}
