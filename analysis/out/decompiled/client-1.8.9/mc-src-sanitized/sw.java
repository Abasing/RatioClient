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
      this.b = snowman;
      this.c = snowman;
      this.a = snowman.a(vy.b);
      this.j = this.a();
   }

   protected abstract asy a();

   public void a(double var1) {
      this.e = snowman;
   }

   public float i() {
      return (float)this.a.e();
   }

   public final asx a(double var1, double var3, double var5) {
      return this.a(new cj(ns.c(snowman), (int)snowman, ns.c(snowman)));
   }

   public asx a(cj var1) {
      if (!this.b()) {
         return null;
      } else {
         float snowman = this.i();
         this.c.B.a("pathfind");
         cj snowmanx = new cj(this.b);
         int snowmanxx = (int)(snowman + 8.0F);
         adv snowmanxxx = new adv(this.c, snowmanx.a(-snowmanxx, -snowmanxx, -snowmanxx), snowmanx.a(snowmanxx, snowmanxx, snowmanxx), 0);
         asx snowmanxxxx = this.j.a(snowmanxxx, this.b, snowman, snowman);
         this.c.B.b();
         return snowmanxxxx;
      }
   }

   public boolean a(double var1, double var3, double var5, double var7) {
      asx snowman = this.a(ns.c(snowman), (int)snowman, ns.c(snowman));
      return this.a(snowman, snowman);
   }

   public void a(float var1) {
      this.i = snowman;
   }

   public asx a(pk var1) {
      if (!this.b()) {
         return null;
      } else {
         float snowman = this.i();
         this.c.B.a("pathfind");
         cj snowmanx = new cj(this.b).a();
         int snowmanxx = (int)(snowman + 16.0F);
         adv snowmanxxx = new adv(this.c, snowmanx.a(-snowmanxx, -snowmanxx, -snowmanxx), snowmanx.a(snowmanxx, snowmanxx, snowmanxx), 0);
         asx snowmanxxxx = this.j.a(snowmanxxx, this.b, snowman, snowman);
         this.c.B.b();
         return snowmanxxxx;
      }
   }

   public boolean a(pk var1, double var2) {
      asx snowman = this.a(snowman);
      return snowman != null ? this.a(snowman, snowman) : false;
   }

   public boolean a(asx var1, double var2) {
      if (snowman == null) {
         this.d = null;
         return false;
      } else {
         if (!snowman.a(this.d)) {
            this.d = snowman;
         }

         this.d();
         if (this.d.d() == 0) {
            return false;
         } else {
            this.e = snowman;
            aui snowman = this.c();
            this.g = this.f;
            this.h = snowman;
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
            aui snowman = this.c();
            aui snowmanx = this.d.a(this.b, this.d.e());
            if (snowman.b > snowmanx.b && !this.b.C && ns.c(snowman.a) == ns.c(snowmanx.a) && ns.c(snowman.c) == ns.c(snowmanx.c)) {
               this.d.c(this.d.e() + 1);
            }
         }

         if (!this.m()) {
            aui snowman = this.d.a(this.b);
            if (snowman != null) {
               aug snowmanx = new aug(snowman.a, snowman.b, snowman.c, snowman.a, snowman.b, snowman.c).b(0.5, 0.5, 0.5);
               List<aug> snowmanxx = this.c.a(this.b, snowmanx.a(0.0, -1.0, 0.0));
               double snowmanxxx = -1.0;
               snowmanx = snowmanx.c(0.0, 1.0, 0.0);

               for (aug snowmanxxxx : snowmanxx) {
                  snowmanxxx = snowmanxxxx.b(snowmanx, snowmanxxx);
               }

               this.b.q().a(snowman.a, snowman.b + snowmanxxx, snowman.c, this.e);
            }
         }
      }
   }

   protected void l() {
      aui snowman = this.c();
      int snowmanx = this.d.d();

      for (int snowmanxx = this.d.e(); snowmanxx < this.d.d(); snowmanxx++) {
         if (this.d.a(snowmanxx).b != (int)snowman.b) {
            snowmanx = snowmanxx;
            break;
         }
      }

      float snowmanxxx = this.b.J * this.b.J * this.i;

      for (int snowmanxxxx = this.d.e(); snowmanxxxx < snowmanx; snowmanxxxx++) {
         aui snowmanxxxxx = this.d.a(this.b, snowmanxxxx);
         if (snowman.g(snowmanxxxxx) < snowmanxxx) {
            this.d.c(snowmanxxxx + 1);
         }
      }

      int snowmanxxxxx = ns.f(this.b.J);
      int snowmanxxxxxx = (int)this.b.K + 1;
      int snowmanxxxxxxx = snowmanxxxxx;

      for (int snowmanxxxxxxxx = snowmanx - 1; snowmanxxxxxxxx >= this.d.e(); snowmanxxxxxxxx--) {
         if (this.a(snowman, this.d.a(this.b, snowmanxxxxxxxx), snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx)) {
            this.d.c(snowmanxxxxxxxx);
            break;
         }
      }

      this.a(snowman);
   }

   protected void a(aui var1) {
      if (this.f - this.g > 100) {
         if (snowman.g(this.h) < 2.25) {
            this.n();
         }

         this.g = this.f;
         this.h = snowman;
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
