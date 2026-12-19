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
      super(snowman);
   }

   public void a(auo var1) {
      this.c = snowman;
      if (this.d != null) {
         this.a(this.d);
      }
   }

   @Override
   public void a(dn var1) {
      if (this.c == null) {
         this.d = snowman;
      } else {
         this.b(snowman.c("Objectives", 10));
         this.c(snowman.c("PlayerScores", 10));
         if (snowman.b("DisplaySlots", 10)) {
            this.c(snowman.m("DisplaySlots"));
         }

         if (snowman.b("Teams", 9)) {
            this.a(snowman.c("Teams", 10));
         }
      }
   }

   protected void a(du var1) {
      for (int snowman = 0; snowman < snowman.c(); snowman++) {
         dn snowmanx = snowman.b(snowman);
         String snowmanxx = snowmanx.j("Name");
         if (snowmanxx.length() > 16) {
            snowmanxx = snowmanxx.substring(0, 16);
         }

         aul snowmanxxx = this.c.e(snowmanxx);
         String snowmanxxxx = snowmanx.j("DisplayName");
         if (snowmanxxxx.length() > 32) {
            snowmanxxxx = snowmanxxxx.substring(0, 32);
         }

         snowmanxxx.a(snowmanxxxx);
         if (snowmanx.b("TeamColor", 8)) {
            snowmanxxx.a(a.b(snowmanx.j("TeamColor")));
         }

         snowmanxxx.b(snowmanx.j("Prefix"));
         snowmanxxx.c(snowmanx.j("Suffix"));
         if (snowmanx.b("AllowFriendlyFire", 99)) {
            snowmanxxx.a(snowmanx.n("AllowFriendlyFire"));
         }

         if (snowmanx.b("SeeFriendlyInvisibles", 99)) {
            snowmanxxx.b(snowmanx.n("SeeFriendlyInvisibles"));
         }

         if (snowmanx.b("NameTagVisibility", 8)) {
            auq.a snowmanxxxxx = auq.a.a(snowmanx.j("NameTagVisibility"));
            if (snowmanxxxxx != null) {
               snowmanxxx.a(snowmanxxxxx);
            }
         }

         if (snowmanx.b("DeathMessageVisibility", 8)) {
            auq.a snowmanxxxxx = auq.a.a(snowmanx.j("DeathMessageVisibility"));
            if (snowmanxxxxx != null) {
               snowmanxxx.b(snowmanxxxxx);
            }
         }

         this.a(snowmanxxx, snowmanx.c("Players", 8));
      }
   }

   protected void a(aul var1, du var2) {
      for (int snowman = 0; snowman < snowman.c(); snowman++) {
         this.c.a(snowman.f(snowman), snowman.b());
      }
   }

   protected void c(dn var1) {
      for (int snowman = 0; snowman < 19; snowman++) {
         if (snowman.b("slot_" + snowman, 8)) {
            String snowmanx = snowman.j("slot_" + snowman);
            auk snowmanxx = this.c.b(snowmanx);
            this.c.a(snowman, snowmanxx);
         }
      }
   }

   protected void b(du var1) {
      for (int snowman = 0; snowman < snowman.c(); snowman++) {
         dn snowmanx = snowman.b(snowman);
         auu snowmanxx = auu.a.get(snowmanx.j("CriteriaName"));
         if (snowmanxx != null) {
            String snowmanxxx = snowmanx.j("Name");
            if (snowmanxxx.length() > 16) {
               snowmanxxx = snowmanxxx.substring(0, 16);
            }

            auk snowmanxxxx = this.c.a(snowmanxxx, snowmanxx);
            snowmanxxxx.a(snowmanx.j("DisplayName"));
            snowmanxxxx.a(auu.a.a(snowmanx.j("RenderType")));
         }
      }
   }

   protected void c(du var1) {
      for (int snowman = 0; snowman < snowman.c(); snowman++) {
         dn snowmanx = snowman.b(snowman);
         auk snowmanxx = this.c.b(snowmanx.j("Objective"));
         String snowmanxxx = snowmanx.j("Name");
         if (snowmanxxx.length() > 40) {
            snowmanxxx = snowmanxxx.substring(0, 40);
         }

         aum snowmanxxxx = this.c.c(snowmanxxx, snowmanxx);
         snowmanxxxx.c(snowmanx.f("Score"));
         if (snowmanx.c("Locked")) {
            snowmanxxxx.a(snowmanx.n("Locked"));
         }
      }
   }

   @Override
   public void b(dn var1) {
      if (this.c == null) {
         b.warn("Tried to save scoreboard without having a scoreboard...");
      } else {
         snowman.a("Objectives", this.b());
         snowman.a("PlayerScores", this.e());
         snowman.a("Teams", this.a());
         this.d(snowman);
      }
   }

   protected du a() {
      du snowman = new du();

      for (aul snowmanx : this.c.g()) {
         dn snowmanxx = new dn();
         snowmanxx.a("Name", snowmanx.b());
         snowmanxx.a("DisplayName", snowmanx.c());
         if (snowmanx.l().b() >= 0) {
            snowmanxx.a("TeamColor", snowmanx.l().e());
         }

         snowmanxx.a("Prefix", snowmanx.e());
         snowmanxx.a("Suffix", snowmanx.f());
         snowmanxx.a("AllowFriendlyFire", snowmanx.g());
         snowmanxx.a("SeeFriendlyInvisibles", snowmanx.h());
         snowmanxx.a("NameTagVisibility", snowmanx.i().e);
         snowmanxx.a("DeathMessageVisibility", snowmanx.j().e);
         du snowmanxxx = new du();

         for (String snowmanxxxx : snowmanx.d()) {
            snowmanxxx.a(new ea(snowmanxxxx));
         }

         snowmanxx.a("Players", snowmanxxx);
         snowman.a(snowmanxx);
      }

      return snowman;
   }

   protected void d(dn var1) {
      dn snowman = new dn();
      boolean snowmanx = false;

      for (int snowmanxx = 0; snowmanxx < 19; snowmanxx++) {
         auk snowmanxxx = this.c.a(snowmanxx);
         if (snowmanxxx != null) {
            snowman.a("slot_" + snowmanxx, snowmanxxx.b());
            snowmanx = true;
         }
      }

      if (snowmanx) {
         snowman.a("DisplaySlots", snowman);
      }
   }

   protected du b() {
      du snowman = new du();

      for (auk snowmanx : this.c.c()) {
         if (snowmanx.c() != null) {
            dn snowmanxx = new dn();
            snowmanxx.a("Name", snowmanx.b());
            snowmanxx.a("CriteriaName", snowmanx.c().a());
            snowmanxx.a("DisplayName", snowmanx.d());
            snowmanxx.a("RenderType", snowmanx.e().a());
            snowman.a(snowmanxx);
         }
      }

      return snowman;
   }

   protected du e() {
      du snowman = new du();

      for (aum snowmanx : this.c.e()) {
         if (snowmanx.d() != null) {
            dn snowmanxx = new dn();
            snowmanxx.a("Name", snowmanx.e());
            snowmanxx.a("Objective", snowmanx.d().b());
            snowmanxx.a("Score", snowmanx.c());
            snowmanxx.a("Locked", snowmanx.g());
            snowman.a(snowmanxx);
         }
      }

      return snowman;
   }
}
