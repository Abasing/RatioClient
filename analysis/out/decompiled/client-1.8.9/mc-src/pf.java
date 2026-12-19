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
      this(☃, ☃, 0);
   }

   public pf(int var1, int var2, int var3) {
      this(☃, ☃, ☃, false, true);
   }

   public pf(int var1, int var2, int var3, boolean var4, boolean var5) {
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.f = ☃;
      this.h = ☃;
   }

   public pf(pf var1) {
      this.b = ☃.b;
      this.c = ☃.c;
      this.d = ☃.d;
      this.f = ☃.f;
      this.h = ☃.h;
   }

   public void a(pf var1) {
      if (this.b != ☃.b) {
         a.warn("This method should only be called for matching effects!");
      }

      if (☃.d > this.d) {
         this.d = ☃.d;
         this.c = ☃.c;
      } else if (☃.d == this.d && this.c < ☃.c) {
         this.c = ☃.c;
      } else if (!☃.f && this.f) {
         this.f = ☃.f;
      }

      this.h = ☃.h;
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
      this.e = ☃;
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
            this.b(☃);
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
         pe.a[this.b].a(☃, this.d);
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
      String ☃ = "";
      if (this.c() > 0) {
         ☃ = this.g() + " x " + (this.c() + 1) + ", Duration: " + this.b();
      } else {
         ☃ = this.g() + ", Duration: " + this.b();
      }

      if (this.e) {
         ☃ = ☃ + ", Splash: true";
      }

      if (!this.h) {
         ☃ = ☃ + ", Particles: false";
      }

      return pe.a[this.b].j() ? "(" + ☃ + ")" : ☃;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(☃ instanceof pf)) {
         return false;
      } else {
         pf ☃ = (pf)☃;
         return this.b == ☃.b && this.d == ☃.d && this.c == ☃.c && this.e == ☃.e && this.f == ☃.f;
      }
   }

   public dn a(dn var1) {
      ☃.a("Id", (byte)this.a());
      ☃.a("Amplifier", (byte)this.c());
      ☃.a("Duration", this.b());
      ☃.a("Ambient", this.e());
      ☃.a("ShowParticles", this.f());
      return ☃;
   }

   public static pf b(dn var0) {
      int ☃ = ☃.d("Id");
      if (☃ >= 0 && ☃ < pe.a.length && pe.a[☃] != null) {
         int ☃x = ☃.d("Amplifier");
         int ☃xx = ☃.f("Duration");
         boolean ☃xxx = ☃.n("Ambient");
         boolean ☃xxxx = true;
         if (☃.b("ShowParticles", 1)) {
            ☃xxxx = ☃.n("ShowParticles");
         }

         return new pf(☃, ☃xx, ☃x, ☃xxx, ☃xxxx);
      } else {
         return null;
      }
   }

   public void b(boolean var1) {
      this.g = ☃;
   }

   public boolean h() {
      return this.g;
   }
}
