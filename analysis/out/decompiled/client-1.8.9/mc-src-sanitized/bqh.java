import com.google.common.base.Objects;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import java.util.Map;

public class bqh {
   private static final Gson a = new Gson();
   private final String b;
   private String c;
   private Map<String, String> d;

   public bqh(String var1, String var2) {
      this.b = snowman;
      this.c = snowman;
   }

   public bqh(String var1) {
      this(snowman, null);
   }

   public void a(String var1) {
      this.c = snowman;
   }

   public String a() {
      return this.c == null ? this.b : this.c;
   }

   public void a(String var1, String var2) {
      if (this.d == null) {
         this.d = Maps.newHashMap();
      }

      if (this.d.size() > 50) {
         throw new IllegalArgumentException("Metadata payload is full, cannot add more to it!");
      } else if (snowman == null) {
         throw new IllegalArgumentException("Metadata payload key cannot be null!");
      } else if (snowman.length() > 255) {
         throw new IllegalArgumentException("Metadata payload key is too long!");
      } else if (snowman == null) {
         throw new IllegalArgumentException("Metadata payload value cannot be null!");
      } else if (snowman.length() > 255) {
         throw new IllegalArgumentException("Metadata payload value is too long!");
      } else {
         this.d.put(snowman, snowman);
      }
   }

   public String b() {
      return this.d != null && !this.d.isEmpty() ? a.toJson(this.d) : null;
   }

   public String c() {
      return this.b;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("name", this.b).add("description", this.c).add("data", this.b()).toString();
   }
}
