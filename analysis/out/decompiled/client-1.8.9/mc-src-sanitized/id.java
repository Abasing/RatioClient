import java.io.IOException;
import org.apache.commons.lang3.StringUtils;

public class id implements ff<ic> {
   private String a;
   private cj b;

   public id() {
   }

   public id(String var1) {
      this(snowman, null);
   }

   public id(String var1, cj var2) {
      this.a = snowman;
      this.b = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c(32767);
      boolean snowman = snowman.readBoolean();
      if (snowman) {
         this.b = snowman.c();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(StringUtils.substring(this.a, 0, 32767));
      boolean snowman = this.b != null;
      snowman.writeBoolean(snowman);
      if (snowman) {
         snowman.a(this.b);
      }
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   public String a() {
      return this.a;
   }

   public cj b() {
      return this.b;
   }
}
