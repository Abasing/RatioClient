import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aoi extends aoh {
   private Random k;
   private adm l;
   private cj m = cj.a;
   int a;
   int b;
   double c = 0.618;
   double d = 0.381;
   double e = 1.0;
   double f = 1.0;
   int g = 1;
   int h = 12;
   int i = 4;
   List<aoi.a> j;

   public aoi(boolean var1) {
      super(☃);
   }

   void a() {
      this.b = (int)(this.a * this.c);
      if (this.b >= this.a) {
         this.b = this.a - 1;
      }

      int ☃ = (int)(1.382 + Math.pow(this.f * this.a / 13.0, 2.0));
      if (☃ < 1) {
         ☃ = 1;
      }

      int ☃x = this.m.o() + this.b;
      int ☃xx = this.a - this.i;
      this.j = Lists.newArrayList();
      this.j.add(new aoi.a(this.m.b(☃xx), ☃x));

      for (; ☃xx >= 0; ☃xx--) {
         float ☃xxx = this.a(☃xx);
         if (!(☃xxx < 0.0F)) {
            for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
               double ☃xxxxx = this.e * ☃xxx * (this.k.nextFloat() + 0.328);
               double ☃xxxxxx = this.k.nextFloat() * 2.0F * Math.PI;
               double ☃xxxxxxx = ☃xxxxx * Math.sin(☃xxxxxx) + 0.5;
               double ☃xxxxxxxx = ☃xxxxx * Math.cos(☃xxxxxx) + 0.5;
               cj ☃xxxxxxxxx = this.m.a(☃xxxxxxx, (double)(☃xx - 1), ☃xxxxxxxx);
               cj ☃xxxxxxxxxx = ☃xxxxxxxxx.b(this.i);
               if (this.a(☃xxxxxxxxx, ☃xxxxxxxxxx) == -1) {
                  int ☃xxxxxxxxxxx = this.m.n() - ☃xxxxxxxxx.n();
                  int ☃xxxxxxxxxxxx = this.m.p() - ☃xxxxxxxxx.p();
                  double ☃xxxxxxxxxxxxx = ☃xxxxxxxxx.o() - Math.sqrt(☃xxxxxxxxxxx * ☃xxxxxxxxxxx + ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx) * this.d;
                  int ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx > ☃x ? ☃x : (int)☃xxxxxxxxxxxxx;
                  cj ☃xxxxxxxxxxxxxxx = new cj(this.m.n(), ☃xxxxxxxxxxxxxx, this.m.p());
                  if (this.a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxx) == -1) {
                     this.j.add(new aoi.a(☃xxxxxxxxx, ☃xxxxxxxxxxxxxxx.o()));
                  }
               }
            }
         }
      }
   }

   void a(cj var1, float var2, alz var3) {
      int ☃ = (int)(☃ + 0.618);

      for (int ☃x = -☃; ☃x <= ☃; ☃x++) {
         for (int ☃xx = -☃; ☃xx <= ☃; ☃xx++) {
            if (Math.pow(Math.abs(☃x) + 0.5, 2.0) + Math.pow(Math.abs(☃xx) + 0.5, 2.0) <= ☃ * ☃) {
               cj ☃xxx = ☃.a(☃x, 0, ☃xx);
               arm ☃xxxx = this.l.p(☃xxx).c().t();
               if (☃xxxx == arm.a || ☃xxxx == arm.j) {
                  this.a(this.l, ☃xxx, ☃);
               }
            }
         }
      }
   }

   float a(int var1) {
      if (☃ < this.a * 0.3F) {
         return -1.0F;
      } else {
         float ☃ = this.a / 2.0F;
         float ☃x = ☃ - ☃;
         float ☃xx = ns.c(☃ * ☃ - ☃x * ☃x);
         if (☃x == 0.0F) {
            ☃xx = ☃;
         } else if (Math.abs(☃x) >= ☃) {
            return 0.0F;
         }

         return ☃xx * 0.5F;
      }
   }

   float b(int var1) {
      if (☃ < 0 || ☃ >= this.i) {
         return -1.0F;
      } else {
         return ☃ != 0 && ☃ != this.i - 1 ? 3.0F : 2.0F;
      }
   }

   void a(cj var1) {
      for (int ☃ = 0; ☃ < this.i; ☃++) {
         this.a(☃.b(☃), this.b(☃), afi.t.Q().a(ahs.b, false));
      }
   }

   void a(cj var1, cj var2, afh var3) {
      cj ☃ = ☃.a(-☃.n(), -☃.o(), -☃.p());
      int ☃x = this.b(☃);
      float ☃xx = (float)☃.n() / ☃x;
      float ☃xxx = (float)☃.o() / ☃x;
      float ☃xxxx = (float)☃.p() / ☃x;

      for (int ☃xxxxx = 0; ☃xxxxx <= ☃x; ☃xxxxx++) {
         cj ☃xxxxxx = ☃.a((double)(0.5F + ☃xxxxx * ☃xx), (double)(0.5F + ☃xxxxx * ☃xxx), (double)(0.5F + ☃xxxxx * ☃xxxx));
         ahw.a ☃xxxxxxx = this.b(☃, ☃xxxxxx);
         this.a(this.l, ☃xxxxxx, ☃.Q().a(ahw.a, ☃xxxxxxx));
      }
   }

   private int b(cj var1) {
      int ☃ = ns.a(☃.n());
      int ☃x = ns.a(☃.o());
      int ☃xx = ns.a(☃.p());
      if (☃xx > ☃ && ☃xx > ☃x) {
         return ☃xx;
      } else {
         return ☃x > ☃ ? ☃x : ☃;
      }
   }

   private ahw.a b(cj var1, cj var2) {
      ahw.a ☃ = ahw.a.b;
      int ☃x = Math.abs(☃.n() - ☃.n());
      int ☃xx = Math.abs(☃.p() - ☃.p());
      int ☃xxx = Math.max(☃x, ☃xx);
      if (☃xxx > 0) {
         if (☃x == ☃xxx) {
            ☃ = ahw.a.a;
         } else if (☃xx == ☃xxx) {
            ☃ = ahw.a.c;
         }
      }

      return ☃;
   }

   void b() {
      for (aoi.a ☃ : this.j) {
         this.a(☃);
      }
   }

   boolean c(int var1) {
      return ☃ >= this.a * 0.2;
   }

   void c() {
      cj ☃ = this.m;
      cj ☃x = this.m.b(this.b);
      afh ☃xx = afi.r;
      this.a(☃, ☃x, ☃xx);
      if (this.g == 2) {
         this.a(☃.f(), ☃x.f(), ☃xx);
         this.a(☃.f().d(), ☃x.f().d(), ☃xx);
         this.a(☃.d(), ☃x.d(), ☃xx);
      }
   }

   void d() {
      for (aoi.a ☃ : this.j) {
         int ☃x = ☃.q();
         cj ☃xx = new cj(this.m.n(), ☃x, this.m.p());
         if (!☃xx.equals(☃) && this.c(☃x - this.m.o())) {
            this.a(☃xx, ☃, afi.r);
         }
      }
   }

   int a(cj var1, cj var2) {
      cj ☃ = ☃.a(-☃.n(), -☃.o(), -☃.p());
      int ☃x = this.b(☃);
      float ☃xx = (float)☃.n() / ☃x;
      float ☃xxx = (float)☃.o() / ☃x;
      float ☃xxxx = (float)☃.p() / ☃x;
      if (☃x == 0) {
         return -1;
      } else {
         for (int ☃xxxxx = 0; ☃xxxxx <= ☃x; ☃xxxxx++) {
            cj ☃xxxxxx = ☃.a((double)(0.5F + ☃xxxxx * ☃xx), (double)(0.5F + ☃xxxxx * ☃xxx), (double)(0.5F + ☃xxxxx * ☃xxxx));
            if (!this.a(this.l.p(☃xxxxxx).c())) {
               return ☃xxxxx;
            }
         }

         return -1;
      }
   }

   @Override
   public void e() {
      this.i = 5;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      this.l = ☃;
      this.m = ☃;
      this.k = new Random(☃.nextLong());
      if (this.a == 0) {
         this.a = 5 + this.k.nextInt(this.h);
      }

      if (!this.f()) {
         return false;
      } else {
         this.a();
         this.b();
         this.c();
         this.d();
         return true;
      }
   }

   private boolean f() {
      afh ☃ = this.l.p(this.m.b()).c();
      if (☃ != afi.d && ☃ != afi.c && ☃ != afi.ak) {
         return false;
      } else {
         int ☃x = this.a(this.m, this.m.b(this.a - 1));
         if (☃x == -1) {
            return true;
         } else if (☃x < 6) {
            return false;
         } else {
            this.a = ☃x;
            return true;
         }
      }
   }

   static class a extends cj {
      private final int c;

      public a(cj var1, int var2) {
         super(☃.n(), ☃.o(), ☃.p());
         this.c = ☃;
      }

      public int q() {
         return this.c;
      }
   }
}
