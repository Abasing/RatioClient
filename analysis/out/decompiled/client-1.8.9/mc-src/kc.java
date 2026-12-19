import com.google.common.collect.Lists;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

public class kc extends IOException {
   private final List<kc.a> a = Lists.newArrayList();
   private final String b;

   public kc(String var1) {
      this.a.add(new kc.a());
      this.b = ☃;
   }

   public kc(String var1, Throwable var2) {
      super(☃);
      this.a.add(new kc.a());
      this.b = ☃;
   }

   public void a(String var1) {
      this.a.get(0).a(☃);
   }

   public void b(String var1) {
      this.a.get(0).a = ☃;
      this.a.add(0, new kc.a());
   }

   @Override
   public String getMessage() {
      return "Invalid " + this.a.get(this.a.size() - 1).toString() + ": " + this.b;
   }

   public static kc a(Exception var0) {
      if (☃ instanceof kc) {
         return (kc)☃;
      } else {
         String ☃ = ☃.getMessage();
         if (☃ instanceof FileNotFoundException) {
            ☃ = "File not found";
         }

         return new kc(☃, ☃);
      }
   }

   public static class a {
      private String a = null;
      private final List<String> b = Lists.newArrayList();

      private a() {
      }

      private void a(String var1) {
         this.b.add(0, ☃);
      }

      public String b() {
         return StringUtils.join(this.b, "->");
      }

      @Override
      public String toString() {
         if (this.a != null) {
            return !this.b.isEmpty() ? this.a + " " + this.b() : this.a;
         } else {
            return !this.b.isEmpty() ? "(Unknown file) " + this.b() : "(Unknown file)";
         }
      }
   }
}
