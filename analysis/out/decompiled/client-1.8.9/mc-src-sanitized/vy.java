import java.util.Collection;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class vy {
   private static final Logger f = LogManager.getLogger();
   public static final qb a = new qj(null, "generic.maxHealth", 20.0, 0.0, 1024.0).a("Max Health").a(true);
   public static final qb b = new qj(null, "generic.followRange", 32.0, 0.0, 2048.0).a("Follow Range");
   public static final qb c = new qj(null, "generic.knockbackResistance", 0.0, 0.0, 1.0).a("Knockback Resistance");
   public static final qb d = new qj(null, "generic.movementSpeed", 0.7F, 0.0, 1024.0).a("Movement Speed").a(true);
   public static final qb e = new qj(null, "generic.attackDamage", 2.0, 0.0, 2048.0);

   public static du a(qf var0) {
      du snowman = new du();

      for (qc snowmanx : snowman.a()) {
         snowman.a(a(snowmanx));
      }

      return snowman;
   }

   private static dn a(qc var0) {
      dn snowman = new dn();
      qb snowmanx = snowman.a();
      snowman.a("Name", snowmanx.a());
      snowman.a("Base", snowman.b());
      Collection<qd> snowmanxx = snowman.c();
      if (snowmanxx != null && !snowmanxx.isEmpty()) {
         du snowmanxxx = new du();

         for (qd snowmanxxxx : snowmanxx) {
            if (snowmanxxxx.e()) {
               snowmanxxx.a(a(snowmanxxxx));
            }
         }

         snowman.a("Modifiers", snowmanxxx);
      }

      return snowman;
   }

   private static dn a(qd var0) {
      dn snowman = new dn();
      snowman.a("Name", snowman.b());
      snowman.a("Amount", snowman.d());
      snowman.a("Operation", snowman.c());
      snowman.a("UUIDMost", snowman.a().getMostSignificantBits());
      snowman.a("UUIDLeast", snowman.a().getLeastSignificantBits());
      return snowman;
   }

   public static void a(qf var0, du var1) {
      for (int snowman = 0; snowman < snowman.c(); snowman++) {
         dn snowmanx = snowman.b(snowman);
         qc snowmanxx = snowman.a(snowmanx.j("Name"));
         if (snowmanxx != null) {
            a(snowmanxx, snowmanx);
         } else {
            f.warn("Ignoring unknown attribute '" + snowmanx.j("Name") + "'");
         }
      }
   }

   private static void a(qc var0, dn var1) {
      snowman.a(snowman.i("Base"));
      if (snowman.b("Modifiers", 9)) {
         du snowman = snowman.c("Modifiers", 10);

         for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
            qd snowmanxx = a(snowman.b(snowmanx));
            if (snowmanxx != null) {
               qd snowmanxxx = snowman.a(snowmanxx.a());
               if (snowmanxxx != null) {
                  snowman.c(snowmanxxx);
               }

               snowman.b(snowmanxx);
            }
         }
      }
   }

   public static qd a(dn var0) {
      UUID snowman = new UUID(snowman.g("UUIDMost"), snowman.g("UUIDLeast"));

      try {
         return new qd(snowman, snowman.j("Name"), snowman.i("Amount"), snowman.f("Operation"));
      } catch (Exception var3) {
         f.warn("Unable to create attribute: " + var3.getMessage());
         return null;
      }
   }
}
