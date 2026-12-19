import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class pf {
   private static final Logger a = LogManager.getLogger();
   private int b;
   private int c;
   private int d;
   private boolean e;
   private boolean f;
   private boolean g;
   private boolean h;

   public pf(int var1, int var2) {
      this(snowman, snowman, 0);
   }

   public pf(int var1, int var2, int var3) {
      this(snowman, snowman, snowman, false, true);
   }

   public pf(int var1, int var2, int var3, boolean var4, boolean var5) {
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.f = snowman;
      this.h = snowman;
   }

   public pf(pf var1) {
      this.b = snowman.b;
      this.c = snowman.c;
      this.d = snowman.d;
      this.f = snowman.f;
      this.h = snowman.h;
   }

   public void a(pf var1) {
      if (this.b != snowman.b) {
         a.warn("This method should only be called for matching effects!");
      }

      if (snowman.d > this.d) {
         this.d = snowman.d;
         this.c = snowman.c;
      } else if (snowman.d == this.d && this.c < snowman.c) {
         this.c = snowman.c;
      } else if (!snowman.f && this.f) {
         this.f = snowman.f;
      }

      this.h = snowman.h;
   }

   public int a() {
      return this.b;
   }

   public int b() {
      return this.c;
   }

   public int c() {
      return this.d;
   }

   public void a(boolean var1) {
      this.e = snowman;
   }

   public boolean e() {
      return this.f;
   }

   public boolean f() {
      return this.h;
   }

   public boolean a(pr var1) {
      if (this.c > 0) {
         if (pe.a[this.b].a(this.c, this.d)) {
            this.b(snowman);
         }

         this.i();
      }

      return this.c > 0;
   }

   private int i() {
      return --this.c;
   }

   public void b(pr var1) {
      if (this.c > 0) {
         pe.a[this.b].a(snowman, this.d);
      }
   }

   public String g() {
      return pe.a[this.b].a();
   }

   @Override
   public int hashCode() {
      return this.b;
   }

   @Override
   public String toString() {
      String snowman = "";
      if (this.c() > 0) {
         snowman = this.g() + " x " + (this.c() + 1) + ", Duration: " + this.b();
      } else {
         snowman = this.g() + ", Duration: " + this.b();
      }

      if (this.e) {
         snowman = snowman + ", Splash: true";
      }

      if (!this.h) {
         snowman = snowman + ", Particles: false";
      }

      return pe.a[this.b].j() ? "(" + snowman + ")" : snowman;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(snowman instanceof pf)) {
         return false;
      } else {
         pf snowman = (pf)snowman;
         return this.b == snowman.b && this.d == snowman.d && this.c == snowman.c && this.e == snowman.e && this.f == snowman.f;
      }
   }

   public dn a(dn var1) {
      snowman.a("Id", (byte)this.a());
      snowman.a("Amplifier", (byte)this.c());
      snowman.a("Duration", this.b());
      snowman.a("Ambient", this.e());
      snowman.a("ShowParticles", this.f());
      return snowman;
   }

   public static pf b(dn var0) {
      int snowman = snowman.d("Id");
      if (snowman >= 0 && snowman < pe.a.length && pe.a[snowman] != null) {
         int snowmanx = snowman.d("Amplifier");
         int snowmanxx = snowman.f("Duration");
         boolean snowmanxxx = snowman.n("Ambient");
         boolean snowmanxxxx = true;
         if (snowman.b("ShowParticles", 1)) {
            snowmanxxxx = snowman.n("ShowParticles");
         }

         return new pf(snowman, snowmanxx, snowmanx, snowmanxxx, snowmanxxxx);
      } else {
         return null;
      }
   }

   public void b(boolean var1) {
      this.g = snowman;
   }

   public boolean h() {
      return this.g;
   }
}
