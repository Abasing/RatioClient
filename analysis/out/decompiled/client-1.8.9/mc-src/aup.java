import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aup extends ate {
   private static final Logger b = LogManager.getLogger();
   private auo c;
   private dn d;

   public aup() {
      this("scoreboard");
   }

   public aup(String var1) {
      super(☃);
   }

   public void a(auo var1) {
      this.c = ☃;
      if (this.d != null) {
         this.a(this.d);
      }
   }

   @Override
   public void a(dn var1) {
      if (this.c == null) {
         this.d = ☃;
      } else {
         this.b(☃.c("Objectives", 10));
         this.c(☃.c("PlayerScores", 10));
         if (☃.b("DisplaySlots", 10)) {
            this.c(☃.m("DisplaySlots"));
         }

         if (☃.b("Teams", 9)) {
            this.a(☃.c("Teams", 10));
         }
      }
   }

   protected void a(du var1) {
      for (int ☃ = 0; ☃ < ☃.c(); ☃++) {
         dn ☃x = ☃.b(☃);
         String ☃xx = ☃x.j("Name");
         if (☃xx.length() > 16) {
            ☃xx = ☃xx.substring(0, 16);
         }

         aul ☃xxx = this.c.e(☃xx);
         String ☃xxxx = ☃x.j("DisplayName");
         if (☃xxxx.length() > 32) {
            ☃xxxx = ☃xxxx.substring(0, 32);
         }

         ☃xxx.a(☃xxxx);
         if (☃x.b("TeamColor", 8)) {
            ☃xxx.a(a.b(☃x.j("TeamColor")));
         }

         ☃xxx.b(☃x.j("Prefix"));
         ☃xxx.c(☃x.j("Suffix"));
         if (☃x.b("AllowFriendlyFire", 99)) {
            ☃xxx.a(☃x.n("AllowFriendlyFire"));
         }

         if (☃x.b("SeeFriendlyInvisibles", 99)) {
            ☃xxx.b(☃x.n("SeeFriendlyInvisibles"));
         }

         if (☃x.b("NameTagVisibility", 8)) {
            auq.a ☃xxxxx = auq.a.a(☃x.j("NameTagVisibility"));
            if (☃xxxxx != null) {
               ☃xxx.a(☃xxxxx);
            }
         }

         if (☃x.b("DeathMessageVisibility", 8)) {
            auq.a ☃xxxxx = auq.a.a(☃x.j("DeathMessageVisibility"));
            if (☃xxxxx != null) {
               ☃xxx.b(☃xxxxx);
            }
         }

         this.a(☃xxx, ☃x.c("Players", 8));
      }
   }

   protected void a(aul var1, du var2) {
      for (int ☃ = 0; ☃ < ☃.c(); ☃++) {
         this.c.a(☃.f(☃), ☃.b());
      }
   }

   protected void c(dn var1) {
      for (int ☃ = 0; ☃ < 19; ☃++) {
         if (☃.b("slot_" + ☃, 8)) {
            String ☃x = ☃.j("slot_" + ☃);
            auk ☃xx = this.c.b(☃x);
            this.c.a(☃, ☃xx);
         }
      }
   }

   protected void b(du var1) {
      for (int ☃ = 0; ☃ < ☃.c(); ☃++) {
         dn ☃x = ☃.b(☃);
         auu ☃xx = auu.a.get(☃x.j("CriteriaName"));
         if (☃xx != null) {
            String ☃xxx = ☃x.j("Name");
            if (☃xxx.length() > 16) {
               ☃xxx = ☃xxx.substring(0, 16);
            }

            auk ☃xxxx = this.c.a(☃xxx, ☃xx);
            ☃xxxx.a(☃x.j("DisplayName"));
            ☃xxxx.a(auu.a.a(☃x.j("RenderType")));
         }
      }
   }

   protected void c(du var1) {
      for (int ☃ = 0; ☃ < ☃.c(); ☃++) {
         dn ☃x = ☃.b(☃);
         auk ☃xx = this.c.b(☃x.j("Objective"));
         String ☃xxx = ☃x.j("Name");
         if (☃xxx.length() > 40) {
            ☃xxx = ☃xxx.substring(0, 40);
         }

         aum ☃xxxx = this.c.c(☃xxx, ☃xx);
         ☃xxxx.c(☃x.f("Score"));
         if (☃x.c("Locked")) {
            ☃xxxx.a(☃x.n("Locked"));
         }
      }
   }

   @Override
   public void b(dn var1) {
      if (this.c == null) {
         b.warn("Tried to save scoreboard without having a scoreboard...");
      } else {
         ☃.a("Objectives", this.b());
         ☃.a("PlayerScores", this.e());
         ☃.a("Teams", this.a());
         this.d(☃);
      }
   }

   protected du a() {
      du ☃ = new du();

      for (aul ☃x : this.c.g()) {
         dn ☃xx = new dn();
         ☃xx.a("Name", ☃x.b());
         ☃xx.a("DisplayName", ☃x.c());
         if (☃x.l().b() >= 0) {
            ☃xx.a("TeamColor", ☃x.l().e());
         }

         ☃xx.a("Prefix", ☃x.e());
         ☃xx.a("Suffix", ☃x.f());
         ☃xx.a("AllowFriendlyFire", ☃x.g());
         ☃xx.a("SeeFriendlyInvisibles", ☃x.h());
         ☃xx.a("NameTagVisibility", ☃x.i().e);
         ☃xx.a("DeathMessageVisibility", ☃x.j().e);
         du ☃xxx = new du();

         for (String ☃xxxx : ☃x.d()) {
            ☃xxx.a(new ea(☃xxxx));
         }

         ☃xx.a("Players", ☃xxx);
         ☃.a(☃xx);
      }

      return ☃;
   }

   protected void d(dn var1) {
      dn ☃ = new dn();
      boolean ☃x = false;

      for (int ☃xx = 0; ☃xx < 19; ☃xx++) {
         auk ☃xxx = this.c.a(☃xx);
         if (☃xxx != null) {
            ☃.a("slot_" + ☃xx, ☃xxx.b());
            ☃x = true;
         }
      }

      if (☃x) {
         ☃.a("DisplaySlots", ☃);
      }
   }

   protected du b() {
      du ☃ = new du();

      for (auk ☃x : this.c.c()) {
         if (☃x.c() != null) {
            dn ☃xx = new dn();
            ☃xx.a("Name", ☃x.b());
            ☃xx.a("CriteriaName", ☃x.c().a());
            ☃xx.a("DisplayName", ☃x.d());
            ☃xx.a("RenderType", ☃x.e().a());
            ☃.a(☃xx);
         }
      }

      return ☃;
   }

   protected du e() {
      du ☃ = new du();

      for (aum ☃x : this.c.e()) {
         if (☃x.d() != null) {
            dn ☃xx = new dn();
            ☃xx.a("Name", ☃x.e());
            ☃xx.a("Objective", ☃x.d().b());
            ☃xx.a("Score", ☃x.c());
            ☃xx.a("Locked", ☃x.g());
            ☃.a(☃xx);
         }
      }

      return ☃;
   }
}
