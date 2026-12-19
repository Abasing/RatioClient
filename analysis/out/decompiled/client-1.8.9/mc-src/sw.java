import java.util.List;

public abstract class sw {
   protected ps b;
   protected adm c;
   protected asx d;
   protected double e;
   private final qc a;
   private int f;
   private int g;
   private aui h = new aui(0.0, 0.0, 0.0);
   private float i = 1.0F;
   private final asy j;

   public sw(ps var1, adm var2) {
      this.b = ☃;
      this.c = ☃;
      this.a = ☃.a(vy.b);
      this.j = this.a();
   }

   protected abstract asy a();

   public void a(double var1) {
      this.e = ☃;
   }

   public float i() {
      return (float)this.a.e();
   }

   public final asx a(double var1, double var3, double var5) {
      return this.a(new cj(ns.c(☃), (int)☃, ns.c(☃)));
   }

   public asx a(cj var1) {
      if (!this.b()) {
         return null;
      } else {
         float ☃ = this.i();
         this.c.B.a("pathfind");
         cj ☃x = new cj(this.b);
         int ☃xx = (int)(☃ + 8.0F);
         adv ☃xxx = new adv(this.c, ☃x.a(-☃xx, -☃xx, -☃xx), ☃x.a(☃xx, ☃xx, ☃xx), 0);
         asx ☃xxxx = this.j.a(☃xxx, this.b, ☃, ☃);
         this.c.B.b();
         return ☃xxxx;
      }
   }

   public boolean a(double var1, double var3, double var5, double var7) {
      asx ☃ = this.a(ns.c(☃), (int)☃, ns.c(☃));
      return this.a(☃, ☃);
   }

   public void a(float var1) {
      this.i = ☃;
   }

   public asx a(pk var1) {
      if (!this.b()) {
         return null;
      } else {
         float ☃ = this.i();
         this.c.B.a("pathfind");
         cj ☃x = new cj(this.b).a();
         int ☃xx = (int)(☃ + 16.0F);
         adv ☃xxx = new adv(this.c, ☃x.a(-☃xx, -☃xx, -☃xx), ☃x.a(☃xx, ☃xx, ☃xx), 0);
         asx ☃xxxx = this.j.a(☃xxx, this.b, ☃, ☃);
         this.c.B.b();
         return ☃xxxx;
      }
   }

   public boolean a(pk var1, double var2) {
      asx ☃ = this.a(☃);
      return ☃ != null ? this.a(☃, ☃) : false;
   }

   public boolean a(asx var1, double var2) {
      if (☃ == null) {
         this.d = null;
         return false;
      } else {
         if (!☃.a(this.d)) {
            this.d = ☃;
         }

         this.d();
         if (this.d.d() == 0) {
            return false;
         } else {
            this.e = ☃;
            aui ☃ = this.c();
            this.g = this.f;
            this.h = ☃;
            return true;
         }
      }
   }

   public asx j() {
      return this.d;
   }

   public void k() {
      this.f++;
      if (!this.m()) {
         if (this.b()) {
            this.l();
         } else if (this.d != null && this.d.e() < this.d.d()) {
            aui ☃ = this.c();
            aui ☃x = this.d.a(this.b, this.d.e());
            if (☃.b > ☃x.b && !this.b.C && ns.c(☃.a) == ns.c(☃x.a) && ns.c(☃.c) == ns.c(☃x.c)) {
               this.d.c(this.d.e() + 1);
            }
         }

         if (!this.m()) {
            aui ☃ = this.d.a(this.b);
            if (☃ != null) {
               aug ☃x = new aug(☃.a, ☃.b, ☃.c, ☃.a, ☃.b, ☃.c).b(0.5, 0.5, 0.5);
               List<aug> ☃xx = this.c.a(this.b, ☃x.a(0.0, -1.0, 0.0));
               double ☃xxx = -1.0;
               ☃x = ☃x.c(0.0, 1.0, 0.0);

               for (aug ☃xxxx : ☃xx) {
                  ☃xxx = ☃xxxx.b(☃x, ☃xxx);
               }

               this.b.q().a(☃.a, ☃.b + ☃xxx, ☃.c, this.e);
            }
         }
      }
   }

   protected void l() {
      aui ☃ = this.c();
      int ☃x = this.d.d();

      for (int ☃xx = this.d.e(); ☃xx < this.d.d(); ☃xx++) {
         if (this.d.a(☃xx).b != (int)☃.b) {
            ☃x = ☃xx;
            break;
         }
      }

      float ☃xxx = this.b.J * this.b.J * this.i;

      for (int ☃xxxx = this.d.e(); ☃xxxx < ☃x; ☃xxxx++) {
         aui ☃xxxxx = this.d.a(this.b, ☃xxxx);
         if (☃.g(☃xxxxx) < ☃xxx) {
            this.d.c(☃xxxx + 1);
         }
      }

      int ☃xxxxx = ns.f(this.b.J);
      int ☃xxxxxx = (int)this.b.K + 1;
      int ☃xxxxxxx = ☃xxxxx;

      for (int ☃xxxxxxxx = ☃x - 1; ☃xxxxxxxx >= this.d.e(); ☃xxxxxxxx--) {
         if (this.a(☃, this.d.a(this.b, ☃xxxxxxxx), ☃xxxxx, ☃xxxxxx, ☃xxxxxxx)) {
            this.d.c(☃xxxxxxxx);
            break;
         }
      }

      this.a(☃);
   }

   protected void a(aui var1) {
      if (this.f - this.g > 100) {
         if (☃.g(this.h) < 2.25) {
            this.n();
         }

         this.g = this.f;
         this.h = ☃;
      }
   }

   public boolean m() {
      return this.d == null || this.d.b();
   }

   public void n() {
      this.d = null;
   }

   protected abstract aui c();

   protected abstract boolean b();

   protected boolean o() {
      return this.b.V() || this.b.ab();
   }

   protected void d() {
   }

   protected abstract boolean a(aui var1, aui var2, int var3, int var4, int var5);
}
