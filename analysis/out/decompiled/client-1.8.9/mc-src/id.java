import java.io.IOException;
import org.apache.commons.lang3.StringUtils;

public class id implements ff<ic> {
   private String a;
   private cj b;

   public id() {
   }

   public id(String var1) {
      this(☃, null);
   }

   public id(String var1, cj var2) {
      this.a = ☃;
      this.b = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.c(32767);
      boolean ☃ = ☃.readBoolean();
      if (☃) {
         this.b = ☃.c();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(StringUtils.substring(this.a, 0, 32767));
      boolean ☃ = this.b != null;
      ☃.writeBoolean(☃);
      if (☃) {
         ☃.a(this.b);
      }
   }

   public void a(ic var1) {
      ☃.a(this);
   }

   public String a() {
      return this.a;
   }

   public cj b() {
      return this.b;
   }
}
