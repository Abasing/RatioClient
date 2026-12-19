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
      b.put(snowman, snowman);
      c.put(snowman, snowman);
   }

   static void a(Class<? extends aqt> var0, String var1) {
      d.put(snowman, snowman);
      e.put(snowman, snowman);
   }

   public static String a(aqu var0) {
      return c.get(snowman.getClass());
   }

   public static String a(aqt var0) {
      return e.get(snowman.getClass());
   }

   public static aqu a(dn var0, adm var1) {
      aqu snowman = null;

      try {
         Class<? extends aqu> snowmanx = b.get(snowman.j("id"));
         if (snowmanx != null) {
            snowman = snowmanx.newInstance();
         }
      } catch (Exception var4) {
         a.warn("Failed Start with id " + snowman.j("id"));
         var4.printStackTrace();
      }

      if (snowman != null) {
         snowman.a(snowman, snowman);
      } else {
         a.warn("Skipping Structure with id " + snowman.j("id"));
      }

      return snowman;
   }

   public static aqt b(dn var0, adm var1) {
      aqt snowman = null;

      try {
         Class<? extends aqt> snowmanx = d.get(snowman.j("id"));
         if (snowmanx != null) {
            snowman = snowmanx.newInstance();
         }
      } catch (Exception var4) {
         a.warn("Failed Piece with id " + snowman.j("id"));
         var4.printStackTrace();
      }

      if (snowman != null) {
         snowman.a(snowman, snowman);
      } else {
         a.warn("Skipping Piece with id " + snowman.j("id"));
      }

      return snowman;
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
