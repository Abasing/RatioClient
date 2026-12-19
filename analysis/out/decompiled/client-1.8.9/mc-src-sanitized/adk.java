import java.util.Set;
import java.util.TreeMap;

public class adk {
   private TreeMap<String, adk.a> a = new TreeMap<>();

   public adk() {
      this.a("doFireTick", "true", adk.b.b);
      this.a("mobGriefing", "true", adk.b.b);
      this.a("keepInventory", "false", adk.b.b);
      this.a("doMobSpawning", "true", adk.b.b);
      this.a("doMobLoot", "true", adk.b.b);
      this.a("doTileDrops", "true", adk.b.b);
      this.a("doEntityDrops", "true", adk.b.b);
      this.a("commandBlockOutput", "true", adk.b.b);
      this.a("naturalRegeneration", "true", adk.b.b);
      this.a("doDaylightCycle", "true", adk.b.b);
      this.a("logAdminCommands", "true", adk.b.b);
      this.a("showDeathMessages", "true", adk.b.b);
      this.a("randomTickSpeed", "3", adk.b.c);
      this.a("sendCommandFeedback", "true", adk.b.b);
      this.a("reducedDebugInfo", "false", adk.b.b);
   }

   public void a(String var1, String var2, adk.b var3) {
      this.a.put(snowman, new adk.a(snowman, snowman));
   }

   public void a(String var1, String var2) {
      adk.a snowman = this.a.get(snowman);
      if (snowman != null) {
         snowman.a(snowman);
      } else {
         this.a(snowman, snowman, adk.b.a);
      }
   }

   public String a(String var1) {
      adk.a snowman = this.a.get(snowman);
      return snowman != null ? snowman.a() : "";
   }

   public boolean b(String var1) {
      adk.a snowman = this.a.get(snowman);
      return snowman != null ? snowman.b() : false;
   }

   public int c(String var1) {
      adk.a snowman = this.a.get(snowman);
      return snowman != null ? snowman.c() : 0;
   }

   public dn a() {
      dn snowman = new dn();

      for (String snowmanx : this.a.keySet()) {
         adk.a snowmanxx = this.a.get(snowmanx);
         snowman.a(snowmanx, snowmanxx.a());
      }

      return snowman;
   }

   public void a(dn var1) {
      for (String snowman : snowman.c()) {
         String snowmanx = snowman.j(snowman);
         this.a(snowman, snowmanx);
      }
   }

   public String[] b() {
      Set<String> snowman = this.a.keySet();
      return snowman.toArray(new String[snowman.size()]);
   }

   public boolean e(String var1) {
      return this.a.containsKey(snowman);
   }

   public boolean a(String var1, adk.b var2) {
      adk.a snowman = this.a.get(snowman);
      return snowman != null && (snowman.e() == snowman || snowman == adk.b.a);
   }

   static class a {
      private String a;
      private boolean b;
      private int c;
      private double d;
      private final adk.b e;

      public a(String var1, adk.b var2) {
         this.e = snowman;
         this.a(snowman);
      }

      public void a(String var1) {
         this.a = snowman;
         this.b = Boolean.parseBoolean(snowman);
         this.c = this.b ? 1 : 0;

         try {
            this.c = Integer.parseInt(snowman);
         } catch (NumberFormatException var4) {
         }

         try {
            this.d = Double.parseDouble(snowman);
         } catch (NumberFormatException var3) {
         }
      }

      public String a() {
         return this.a;
      }

      public boolean b() {
         return this.b;
      }

      public int c() {
         return this.c;
      }

      public adk.b e() {
         return this.e;
      }
   }

   public static enum b {
      a,
      b,
      c;
   }
}
