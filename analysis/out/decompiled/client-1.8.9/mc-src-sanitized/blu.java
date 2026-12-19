import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class blu {
   private static final Logger a = LogManager.getLogger();
   private static blu b;

   public static void a() {
      b = new blu();
   }

   public static blu b() {
      return b;
   }

   private blu() {
   }

   public void a(blq var1) {
      snowman.f().b(snowman);
      snowman.e().b(snowman);
      bqs.e(snowman.h());
   }

   public int c() throws kc {
      int snowman = bqs.d();
      if (snowman <= 0) {
         throw new kc("Could not create shader program (returned program ID " + snowman + ")");
      } else {
         return snowman;
      }
   }

   public void b(blq var1) throws IOException {
      snowman.f().a(snowman);
      snowman.e().a(snowman);
      bqs.f(snowman.h());
      int snowman = bqs.a(snowman.h(), bqs.m);
      if (snowman == 0) {
         a.warn("Error encountered when linking program containing VS " + snowman.e().a() + " and FS " + snowman.f().a() + ". Log output:");
         a.warn(bqs.e(snowman.h(), 32768));
      }
   }
}
