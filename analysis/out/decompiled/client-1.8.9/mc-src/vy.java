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
      du ☃ = new du();

      for (qc ☃x : ☃.a()) {
         ☃.a(a(☃x));
      }

      return ☃;
   }

   private static dn a(qc var0) {
      dn ☃ = new dn();
      qb ☃x = ☃.a();
      ☃.a("Name", ☃x.a());
      ☃.a("Base", ☃.b());
      Collection<qd> ☃xx = ☃.c();
      if (☃xx != null && !☃xx.isEmpty()) {
         du ☃xxx = new du();

         for (qd ☃xxxx : ☃xx) {
            if (☃xxxx.e()) {
               ☃xxx.a(a(☃xxxx));
            }
         }

         ☃.a("Modifiers", ☃xxx);
      }

      return ☃;
   }

   private static dn a(qd var0) {
      dn ☃ = new dn();
      ☃.a("Name", ☃.b());
      ☃.a("Amount", ☃.d());
      ☃.a("Operation", ☃.c());
      ☃.a("UUIDMost", ☃.a().getMostSignificantBits());
      ☃.a("UUIDLeast", ☃.a().getLeastSignificantBits());
      return ☃;
   }

   public static void a(qf var0, du var1) {
      for (int ☃ = 0; ☃ < ☃.c(); ☃++) {
         dn ☃x = ☃.b(☃);
         qc ☃xx = ☃.a(☃x.j("Name"));
         if (☃xx != null) {
            a(☃xx, ☃x);
         } else {
            f.warn("Ignoring unknown attribute '" + ☃x.j("Name") + "'");
         }
      }
   }

   private static void a(qc var0, dn var1) {
      ☃.a(☃.i("Base"));
      if (☃.b("Modifiers", 9)) {
         du ☃ = ☃.c("Modifiers", 10);

         for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
            qd ☃xx = a(☃.b(☃x));
            if (☃xx != null) {
               qd ☃xxx = ☃.a(☃xx.a());
               if (☃xxx != null) {
                  ☃.c(☃xxx);
               }

               ☃.b(☃xx);
            }
         }
      }
   }

   public static qd a(dn var0) {
      UUID ☃ = new UUID(☃.g("UUIDMost"), ☃.g("UUIDLeast"));

      try {
         return new qd(☃, ☃.j("Name"), ☃.i("Amount"), ☃.f("Operation"));
      } catch (Exception var3) {
         f.warn("Unable to create attribute: " + var3.getMessage());
         return null;
      }
   }
}
