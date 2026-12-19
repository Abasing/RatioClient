public class aug {
   public final double a;
   public final double b;
   public final double c;
   public final double d;
   public final double e;
   public final double f;

   public aug(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.a = Math.min(snowman, snowman);
      this.b = Math.min(snowman, snowman);
      this.c = Math.min(snowman, snowman);
      this.d = Math.max(snowman, snowman);
      this.e = Math.max(snowman, snowman);
      this.f = Math.max(snowman, snowman);
   }

   public aug(cj var1, cj var2) {
      this.a = snowman.n();
      this.b = snowman.o();
      this.c = snowman.p();
      this.d = snowman.n();
      this.e = snowman.o();
      this.f = snowman.p();
   }

   public aug a(double var1, double var3, double var5) {
      double snowman = this.a;
      double snowmanx = this.b;
      double snowmanxx = this.c;
      double snowmanxxx = this.d;
      double snowmanxxxx = this.e;
      double snowmanxxxxx = this.f;
      if (snowman < 0.0) {
         snowman += snowman;
      } else if (snowman > 0.0) {
         snowmanxxx += snowman;
      }

      if (snowman < 0.0) {
         snowmanx += snowman;
      } else if (snowman > 0.0) {
         snowmanxxxx += snowman;
      }

      if (snowman < 0.0) {
         snowmanxx += snowman;
      } else if (snowman > 0.0) {
         snowmanxxxxx += snowman;
      }

      return new aug(snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx);
   }

   public aug b(double var1, double var3, double var5) {
      double snowman = this.a - snowman;
      double snowmanx = this.b - snowman;
      double snowmanxx = this.c - snowman;
      double snowmanxxx = this.d + snowman;
      double snowmanxxxx = this.e + snowman;
      double snowmanxxxxx = this.f + snowman;
      return new aug(snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx);
   }

   public aug a(aug var1) {
      double snowman = Math.min(this.a, snowman.a);
      double snowmanx = Math.min(this.b, snowman.b);
      double snowmanxx = Math.min(this.c, snowman.c);
      double snowmanxxx = Math.max(this.d, snowman.d);
      double snowmanxxxx = Math.max(this.e, snowman.e);
      double snowmanxxxxx = Math.max(this.f, snowman.f);
      return new aug(snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx);
   }

   public static aug a(double var0, double var2, double var4, double var6, double var8, double var10) {
      double snowman = Math.min(snowman, snowman);
      double snowmanx = Math.min(snowman, snowman);
      double snowmanxx = Math.min(snowman, snowman);
      double snowmanxxx = Math.max(snowman, snowman);
      double snowmanxxxx = Math.max(snowman, snowman);
      double snowmanxxxxx = Math.max(snowman, snowman);
      return new aug(snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx);
   }

   public aug c(double var1, double var3, double var5) {
      return new aug(this.a + snowman, this.b + snowman, this.c + snowman, this.d + snowman, this.e + snowman, this.f + snowman);
   }

   public double a(aug var1, double var2) {
      if (!(snowman.e <= this.b) && !(snowman.b >= this.e) && !(snowman.f <= this.c) && !(snowman.c >= this.f)) {
         if (snowman > 0.0 && snowman.d <= this.a) {
            double snowman = this.a - snowman.d;
            if (snowman < snowman) {
               snowman = snowman;
            }
         } else if (snowman < 0.0 && snowman.a >= this.d) {
            double snowman = this.d - snowman.a;
            if (snowman > snowman) {
               snowman = snowman;
            }
         }

         return snowman;
      } else {
         return snowman;
      }
   }

   public double b(aug var1, double var2) {
      if (!(snowman.d <= this.a) && !(snowman.a >= this.d) && !(snowman.f <= this.c) && !(snowman.c >= this.f)) {
         if (snowman > 0.0 && snowman.e <= this.b) {
            double snowman = this.b - snowman.e;
            if (snowman < snowman) {
               snowman = snowman;
            }
         } else if (snowman < 0.0 && snowman.b >= this.e) {
            double snowman = this.e - snowman.b;
            if (snowman > snowman) {
               snowman = snowman;
            }
         }

         return snowman;
      } else {
         return snowman;
      }
   }

   public double c(aug var1, double var2) {
      if (!(snowman.d <= this.a) && !(snowman.a >= this.d) && !(snowman.e <= this.b) && !(snowman.b >= this.e)) {
         if (snowman > 0.0 && snowman.f <= this.c) {
            double snowman = this.c - snowman.f;
            if (snowman < snowman) {
               snowman = snowman;
            }
         } else if (snowman < 0.0 && snowman.c >= this.f) {
            double snowman = this.f - snowman.c;
            if (snowman > snowman) {
               snowman = snowman;
            }
         }

         return snowman;
      } else {
         return snowman;
      }
   }

   public boolean b(aug var1) {
      if (snowman.d <= this.a || snowman.a >= this.d) {
         return false;
      } else {
         return snowman.e <= this.b || snowman.b >= this.e ? false : !(snowman.f <= this.c) && !(snowman.c >= this.f);
      }
   }

   public boolean a(aui var1) {
      if (snowman.a <= this.a || snowman.a >= this.d) {
         return false;
      } else {
         return snowman.b <= this.b || snowman.b >= this.e ? false : !(snowman.c <= this.c) && !(snowman.c >= this.f);
      }
   }

   public double a() {
      double snowman = this.d - this.a;
      double snowmanx = this.e - this.b;
      double snowmanxx = this.f - this.c;
      return (snowman + snowmanx + snowmanxx) / 3.0;
   }

   public aug d(double var1, double var3, double var5) {
      double snowman = this.a + snowman;
      double snowmanx = this.b + snowman;
      double snowmanxx = this.c + snowman;
      double snowmanxxx = this.d - snowman;
      double snowmanxxxx = this.e - snowman;
      double snowmanxxxxx = this.f - snowman;
      return new aug(snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx);
   }

   public auh a(aui var1, aui var2) {
      aui snowman = snowman.a(snowman, this.a);
      aui snowmanx = snowman.a(snowman, this.d);
      aui snowmanxx = snowman.b(snowman, this.b);
      aui snowmanxxx = snowman.b(snowman, this.e);
      aui snowmanxxxx = snowman.c(snowman, this.c);
      aui snowmanxxxxx = snowman.c(snowman, this.f);
      if (!this.b(snowman)) {
         snowman = null;
      }

      if (!this.b(snowmanx)) {
         snowmanx = null;
      }

      if (!this.c(snowmanxx)) {
         snowmanxx = null;
      }

      if (!this.c(snowmanxxx)) {
         snowmanxxx = null;
      }

      if (!this.d(snowmanxxxx)) {
         snowmanxxxx = null;
      }

      if (!this.d(snowmanxxxxx)) {
         snowmanxxxxx = null;
      }

      aui snowmanxxxxxx = null;
      if (snowman != null) {
         snowmanxxxxxx = snowman;
      }

      if (snowmanx != null && (snowmanxxxxxx == null || snowman.g(snowmanx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanx;
      }

      if (snowmanxx != null && (snowmanxxxxxx == null || snowman.g(snowmanxx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanxx;
      }

      if (snowmanxxx != null && (snowmanxxxxxx == null || snowman.g(snowmanxxx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanxxx;
      }

      if (snowmanxxxx != null && (snowmanxxxxxx == null || snowman.g(snowmanxxxx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanxxxx;
      }

      if (snowmanxxxxx != null && (snowmanxxxxxx == null || snowman.g(snowmanxxxxx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanxxxxx;
      }

      if (snowmanxxxxxx == null) {
         return null;
      } else {
         cq snowmanxxxxxxx = null;
         if (snowmanxxxxxx == snowman) {
            snowmanxxxxxxx = cq.e;
         } else if (snowmanxxxxxx == snowmanx) {
            snowmanxxxxxxx = cq.f;
         } else if (snowmanxxxxxx == snowmanxx) {
            snowmanxxxxxxx = cq.a;
         } else if (snowmanxxxxxx == snowmanxxx) {
            snowmanxxxxxxx = cq.b;
         } else if (snowmanxxxxxx == snowmanxxxx) {
            snowmanxxxxxxx = cq.c;
         } else {
            snowmanxxxxxxx = cq.d;
         }

         return new auh(snowmanxxxxxx, snowmanxxxxxxx);
      }
   }

   private boolean b(aui var1) {
      return snowman == null ? false : snowman.b >= this.b && snowman.b <= this.e && snowman.c >= this.c && snowman.c <= this.f;
   }

   private boolean c(aui var1) {
      return snowman == null ? false : snowman.a >= this.a && snowman.a <= this.d && snowman.c >= this.c && snowman.c <= this.f;
   }

   private boolean d(aui var1) {
      return snowman == null ? false : snowman.a >= this.a && snowman.a <= this.d && snowman.b >= this.b && snowman.b <= this.e;
   }

   @Override
   public String toString() {
      return "box[" + this.a + ", " + this.b + ", " + this.c + " -> " + this.d + ", " + this.e + ", " + this.f + "]";
   }

   public boolean b() {
      return Double.isNaN(this.a) || Double.isNaN(this.b) || Double.isNaN(this.c) || Double.isNaN(this.d) || Double.isNaN(this.e) || Double.isNaN(this.f);
   }
}
