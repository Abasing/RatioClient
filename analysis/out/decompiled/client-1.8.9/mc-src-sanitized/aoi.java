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
      super(snowman);
   }

   void a() {
      this.b = (int)(this.a * this.c);
      if (this.b >= this.a) {
         this.b = this.a - 1;
      }

      int snowman = (int)(1.382 + Math.pow(this.f * this.a / 13.0, 2.0));
      if (snowman < 1) {
         snowman = 1;
      }

      int snowmanx = this.m.o() + this.b;
      int snowmanxx = this.a - this.i;
      this.j = Lists.newArrayList();
      this.j.add(new aoi.a(this.m.b(snowmanxx), snowmanx));

      for (; snowmanxx >= 0; snowmanxx--) {
         float snowmanxxx = this.a(snowmanxx);
         if (!(snowmanxxx < 0.0F)) {
            for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
               double snowmanxxxxx = this.e * snowmanxxx * (this.k.nextFloat() + 0.328);
               double snowmanxxxxxx = this.k.nextFloat() * 2.0F * Math.PI;
               double snowmanxxxxxxx = snowmanxxxxx * Math.sin(snowmanxxxxxx) + 0.5;
               double snowmanxxxxxxxx = snowmanxxxxx * Math.cos(snowmanxxxxxx) + 0.5;
               cj snowmanxxxxxxxxx = this.m.a(snowmanxxxxxxx, (double)(snowmanxx - 1), snowmanxxxxxxxx);
               cj snowmanxxxxxxxxxx = snowmanxxxxxxxxx.b(this.i);
               if (this.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx) == -1) {
                  int snowmanxxxxxxxxxxx = this.m.n() - snowmanxxxxxxxxx.n();
                  int snowmanxxxxxxxxxxxx = this.m.p() - snowmanxxxxxxxxx.p();
                  double snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxx.o() - Math.sqrt(snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx) * this.d;
                  int snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx > snowmanx ? snowmanx : (int)snowmanxxxxxxxxxxxxx;
                  cj snowmanxxxxxxxxxxxxxxx = new cj(this.m.n(), snowmanxxxxxxxxxxxxxx, this.m.p());
                  if (this.a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxx) == -1) {
                     this.j.add(new aoi.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxxxxxxx.o()));
                  }
               }
            }
         }
      }
   }

   void a(cj var1, float var2, alz var3) {
      int snowman = (int)(snowman + 0.618);

      for (int snowmanx = -snowman; snowmanx <= snowman; snowmanx++) {
         for (int snowmanxx = -snowman; snowmanxx <= snowman; snowmanxx++) {
            if (Math.pow(Math.abs(snowmanx) + 0.5, 2.0) + Math.pow(Math.abs(snowmanxx) + 0.5, 2.0) <= snowman * snowman) {
               cj snowmanxxx = snowman.a(snowmanx, 0, snowmanxx);
               arm snowmanxxxx = this.l.p(snowmanxxx).c().t();
               if (snowmanxxxx == arm.a || snowmanxxxx == arm.j) {
                  this.a(this.l, snowmanxxx, snowman);
               }
            }
         }
      }
   }

   float a(int var1) {
      if (snowman < this.a * 0.3F) {
         return -1.0F;
      } else {
         float snowman = this.a / 2.0F;
         float snowmanx = snowman - snowman;
         float snowmanxx = ns.c(snowman * snowman - snowmanx * snowmanx);
         if (snowmanx == 0.0F) {
            snowmanxx = snowman;
         } else if (Math.abs(snowmanx) >= snowman) {
            return 0.0F;
         }

         return snowmanxx * 0.5F;
      }
   }

   float b(int var1) {
      if (snowman < 0 || snowman >= this.i) {
         return -1.0F;
      } else {
         return snowman != 0 && snowman != this.i - 1 ? 3.0F : 2.0F;
      }
   }

   void a(cj var1) {
      for (int snowman = 0; snowman < this.i; snowman++) {
         this.a(snowman.b(snowman), this.b(snowman), afi.t.Q().a(ahs.b, false));
      }
   }

   void a(cj var1, cj var2, afh var3) {
      cj snowman = snowman.a(-snowman.n(), -snowman.o(), -snowman.p());
      int snowmanx = this.b(snowman);
      float snowmanxx = (float)snowman.n() / snowmanx;
      float snowmanxxx = (float)snowman.o() / snowmanx;
      float snowmanxxxx = (float)snowman.p() / snowmanx;

      for (int snowmanxxxxx = 0; snowmanxxxxx <= snowmanx; snowmanxxxxx++) {
         cj snowmanxxxxxx = snowman.a((double)(0.5F + snowmanxxxxx * snowmanxx), (double)(0.5F + snowmanxxxxx * snowmanxxx), (double)(0.5F + snowmanxxxxx * snowmanxxxx));
         ahw.a snowmanxxxxxxx = this.b(snowman, snowmanxxxxxx);
         this.a(this.l, snowmanxxxxxx, snowman.Q().a(ahw.a, snowmanxxxxxxx));
      }
   }

   private int b(cj var1) {
      int snowman = ns.a(snowman.n());
      int snowmanx = ns.a(snowman.o());
      int snowmanxx = ns.a(snowman.p());
      if (snowmanxx > snowman && snowmanxx > snowmanx) {
         return snowmanxx;
      } else {
         return snowmanx > snowman ? snowmanx : snowman;
      }
   }

   private ahw.a b(cj var1, cj var2) {
      ahw.a snowman = ahw.a.b;
      int snowmanx = Math.abs(snowman.n() - snowman.n());
      int snowmanxx = Math.abs(snowman.p() - snowman.p());
      int snowmanxxx = Math.max(snowmanx, snowmanxx);
      if (snowmanxxx > 0) {
         if (snowmanx == snowmanxxx) {
            snowman = ahw.a.a;
         } else if (snowmanxx == snowmanxxx) {
            snowman = ahw.a.c;
         }
      }

      return snowman;
   }

   void b() {
      for (aoi.a snowman : this.j) {
         this.a(snowman);
      }
   }

   boolean c(int var1) {
      return snowman >= this.a * 0.2;
   }

   void c() {
      cj snowman = this.m;
      cj snowmanx = this.m.b(this.b);
      afh snowmanxx = afi.r;
      this.a(snowman, snowmanx, snowmanxx);
      if (this.g == 2) {
         this.a(snowman.f(), snowmanx.f(), snowmanxx);
         this.a(snowman.f().d(), snowmanx.f().d(), snowmanxx);
         this.a(snowman.d(), snowmanx.d(), snowmanxx);
      }
   }

   void d() {
      for (aoi.a snowman : this.j) {
         int snowmanx = snowman.q();
         cj snowmanxx = new cj(this.m.n(), snowmanx, this.m.p());
         if (!snowmanxx.equals(snowman) && this.c(snowmanx - this.m.o())) {
            this.a(snowmanxx, snowman, afi.r);
         }
      }
   }

   int a(cj var1, cj var2) {
      cj snowman = snowman.a(-snowman.n(), -snowman.o(), -snowman.p());
      int snowmanx = this.b(snowman);
      float snowmanxx = (float)snowman.n() / snowmanx;
      float snowmanxxx = (float)snowman.o() / snowmanx;
      float snowmanxxxx = (float)snowman.p() / snowmanx;
      if (snowmanx == 0) {
         return -1;
      } else {
         for (int snowmanxxxxx = 0; snowmanxxxxx <= snowmanx; snowmanxxxxx++) {
            cj snowmanxxxxxx = snowman.a((double)(0.5F + snowmanxxxxx * snowmanxx), (double)(0.5F + snowmanxxxxx * snowmanxxx), (double)(0.5F + snowmanxxxxx * snowmanxxxx));
            if (!this.a(this.l.p(snowmanxxxxxx).c())) {
               return snowmanxxxxx;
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
      this.l = snowman;
      this.m = snowman;
      this.k = new Random(snowman.nextLong());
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
      afh snowman = this.l.p(this.m.b()).c();
      if (snowman != afi.d && snowman != afi.c && snowman != afi.ak) {
         return false;
      } else {
         int snowmanx = this.a(this.m, this.m.b(this.a - 1));
         if (snowmanx == -1) {
            return true;
         } else if (snowmanx < 6) {
            return false;
         } else {
            this.a = snowmanx;
            return true;
         }
      }
   }

   static class a extends cj {
      private final int c;

      public a(cj var1, int var2) {
         super(snowman.n(), snowman.o(), snowman.p());
         this.c = snowman;
      }

      public int q() {
         return this.c;
      }
   }
}
