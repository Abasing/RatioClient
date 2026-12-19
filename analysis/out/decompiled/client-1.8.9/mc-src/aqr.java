import com.google.common.collect.Maps;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aqr {
   private static final Logger a = LogManager.getLogger();
   private static Map<String, Class<? extends aqu>> b = Maps.newHashMap();
   private static Map<Class<? extends aqu>, String> c = Maps.newHashMap();
   private static Map<String, Class<? extends aqt>> d = Maps.newHashMap();
   private static Map<Class<? extends aqt>, String> e = Maps.newHashMap();

   private static void b(Class<? extends aqu> var0, String var1) {
      b.put(☃, ☃);
      c.put(☃, ☃);
   }

   static void a(Class<? extends aqt> var0, String var1) {
      d.put(☃, ☃);
      e.put(☃, ☃);
   }

   public static String a(aqu var0) {
      return c.get(☃.getClass());
   }

   public static String a(aqt var0) {
      return e.get(☃.getClass());
   }

   public static aqu a(dn var0, adm var1) {
      aqu ☃ = null;

      try {
         Class<? extends aqu> ☃x = b.get(☃.j("id"));
         if (☃x != null) {
            ☃ = ☃x.newInstance();
         }
      } catch (Exception var4) {
         a.warn("Failed Start with id " + ☃.j("id"));
         var4.printStackTrace();
      }

      if (☃ != null) {
         ☃.a(☃, ☃);
      } else {
         a.warn("Skipping Structure with id " + ☃.j("id"));
      }

      return ☃;
   }

   public static aqt b(dn var0, adm var1) {
      aqt ☃ = null;

      try {
         Class<? extends aqt> ☃x = d.get(☃.j("id"));
         if (☃x != null) {
            ☃ = ☃x.newInstance();
         }
      } catch (Exception var4) {
         a.warn("Failed Piece with id " + ☃.j("id"));
         var4.printStackTrace();
      }

      if (☃ != null) {
         ☃.a(☃, ☃);
      } else {
         a.warn("Skipping Piece with id " + ☃.j("id"));
      }

      return ☃;
   }

   static {
      b(aqh.class, "Mineshaft");
      b(aqv.a.class, "Village");
      b(aqi.a.class, "Fortress");
      b(aqo.a.class, "Stronghold");
      b(aqm.a.class, "Temple");
      b(aqk.a.class, "Monument");
      aqg.a();
      aqw.a();
      aqj.a();
      aqp.a();
      aqn.a();
      aql.a();
   }
}
