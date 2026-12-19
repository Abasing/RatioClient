import com.google.common.collect.Maps;
import java.util.Map;

public class ew {
   private final ew.a a;
   private final eu b;

   public ew(ew.a var1, eu var2) {
      this.a = ☃;
      this.b = ☃;
   }

   public ew.a a() {
      return this.a;
   }

   public eu b() {
      return this.b;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (☃ != null && this.getClass() == ☃.getClass()) {
         ew ☃ = (ew)☃;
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
      return "HoverEvent{action=" + this.a + ", value='" + this.b + '\'' + '}';
   }

   @Override
   public int hashCode() {
      int ☃ = this.a.hashCode();
      return 31 * ☃ + (this.b != null ? this.b.hashCode() : 0);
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
         this.g = ☃;
         this.f = ☃;
      }

      public boolean a() {
         return this.f;
      }

      public String b() {
         return this.g;
      }

      public static ew.a a(String var0) {
         return e.get(☃);
      }

      static {
         for (ew.a ☃ : values()) {
            e.put(☃.b(), ☃);
         }
      }
   }
}
