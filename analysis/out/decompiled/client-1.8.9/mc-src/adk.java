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
      this.a.put(☃, new adk.a(☃, ☃));
   }

   public void a(String var1, String var2) {
      adk.a ☃ = this.a.get(☃);
      if (☃ != null) {
         ☃.a(☃);
      } else {
         this.a(☃, ☃, adk.b.a);
      }
   }

   public String a(String var1) {
      adk.a ☃ = this.a.get(☃);
      return ☃ != null ? ☃.a() : "";
   }

   public boolean b(String var1) {
      adk.a ☃ = this.a.get(☃);
      return ☃ != null ? ☃.b() : false;
   }

   public int c(String var1) {
      adk.a ☃ = this.a.get(☃);
      return ☃ != null ? ☃.c() : 0;
   }

   public dn a() {
      dn ☃ = new dn();

      for (String ☃x : this.a.keySet()) {
         adk.a ☃xx = this.a.get(☃x);
         ☃.a(☃x, ☃xx.a());
      }

      return ☃;
   }

   public void a(dn var1) {
      for (String ☃ : ☃.c()) {
         String ☃x = ☃.j(☃);
         this.a(☃, ☃x);
      }
   }

   public String[] b() {
      Set<String> ☃ = this.a.keySet();
      return ☃.toArray(new String[☃.size()]);
   }

   public boolean e(String var1) {
      return this.a.containsKey(☃);
   }

   public boolean a(String var1, adk.b var2) {
      adk.a ☃ = this.a.get(☃);
      return ☃ != null && (☃.e() == ☃ || ☃ == adk.b.a);
   }

   static class a {
      private String a;
      private boolean b;
      private int c;
      private double d;
      private final adk.b e;

      public a(String var1, adk.b var2) {
         this.e = ☃;
         this.a(☃);
      }

      public void a(String var1) {
         this.a = ☃;
         this.b = Boolean.parseBoolean(☃);
         this.c = this.b ? 1 : 0;

         try {
            this.c = Integer.parseInt(☃);
         } catch (NumberFormatException var4) {
         }

         try {
            this.d = Double.parseDouble(☃);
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
