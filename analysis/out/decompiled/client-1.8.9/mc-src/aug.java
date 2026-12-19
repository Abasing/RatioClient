public class aug {
   public final double a;
   public final double b;
   public final double c;
   public final double d;
   public final double e;
   public final double f;

   public aug(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.a = Math.min(☃, ☃);
      this.b = Math.min(☃, ☃);
      this.c = Math.min(☃, ☃);
      this.d = Math.max(☃, ☃);
      this.e = Math.max(☃, ☃);
      this.f = Math.max(☃, ☃);
   }

   public aug(cj var1, cj var2) {
      this.a = ☃.n();
      this.b = ☃.o();
      this.c = ☃.p();
      this.d = ☃.n();
      this.e = ☃.o();
      this.f = ☃.p();
   }

   public aug a(double var1, double var3, double var5) {
      double ☃ = this.a;
      double ☃x = this.b;
      double ☃xx = this.c;
      double ☃xxx = this.d;
      double ☃xxxx = this.e;
      double ☃xxxxx = this.f;
      if (☃ < 0.0) {
         ☃ += ☃;
      } else if (☃ > 0.0) {
         ☃xxx += ☃;
      }

      if (☃ < 0.0) {
         ☃x += ☃;
      } else if (☃ > 0.0) {
         ☃xxxx += ☃;
      }

      if (☃ < 0.0) {
         ☃xx += ☃;
      } else if (☃ > 0.0) {
         ☃xxxxx += ☃;
      }

      return new aug(☃, ☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx);
   }

   public aug b(double var1, double var3, double var5) {
      double ☃ = this.a - ☃;
      double ☃x = this.b - ☃;
      double ☃xx = this.c - ☃;
      double ☃xxx = this.d + ☃;
      double ☃xxxx = this.e + ☃;
      double ☃xxxxx = this.f + ☃;
      return new aug(☃, ☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx);
   }

   public aug a(aug var1) {
      double ☃ = Math.min(this.a, ☃.a);
      double ☃x = Math.min(this.b, ☃.b);
      double ☃xx = Math.min(this.c, ☃.c);
      double ☃xxx = Math.max(this.d, ☃.d);
      double ☃xxxx = Math.max(this.e, ☃.e);
      double ☃xxxxx = Math.max(this.f, ☃.f);
      return new aug(☃, ☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx);
   }

   public static aug a(double var0, double var2, double var4, double var6, double var8, double var10) {
      double ☃ = Math.min(☃, ☃);
      double ☃x = Math.min(☃, ☃);
      double ☃xx = Math.min(☃, ☃);
      double ☃xxx = Math.max(☃, ☃);
      double ☃xxxx = Math.max(☃, ☃);
      double ☃xxxxx = Math.max(☃, ☃);
      return new aug(☃, ☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx);
   }

   public aug c(double var1, double var3, double var5) {
      return new aug(this.a + ☃, this.b + ☃, this.c + ☃, this.d + ☃, this.e + ☃, this.f + ☃);
   }

   public double a(aug var1, double var2) {
      if (!(☃.e <= this.b) && !(☃.b >= this.e) && !(☃.f <= this.c) && !(☃.c >= this.f)) {
         if (☃ > 0.0 && ☃.d <= this.a) {
            double ☃ = this.a - ☃.d;
            if (☃ < ☃) {
               ☃ = ☃;
            }
         } else if (☃ < 0.0 && ☃.a >= this.d) {
            double ☃ = this.d - ☃.a;
            if (☃ > ☃) {
               ☃ = ☃;
            }
         }

         return ☃;
      } else {
         return ☃;
      }
   }

   public double b(aug var1, double var2) {
      if (!(☃.d <= this.a) && !(☃.a >= this.d) && !(☃.f <= this.c) && !(☃.c >= this.f)) {
         if (☃ > 0.0 && ☃.e <= this.b) {
            double ☃ = this.b - ☃.e;
            if (☃ < ☃) {
               ☃ = ☃;
            }
         } else if (☃ < 0.0 && ☃.b >= this.e) {
            double ☃ = this.e - ☃.b;
            if (☃ > ☃) {
               ☃ = ☃;
            }
         }

         return ☃;
      } else {
         return ☃;
      }
   }

   public double c(aug var1, double var2) {
      if (!(☃.d <= this.a) && !(☃.a >= this.d) && !(☃.e <= this.b) && !(☃.b >= this.e)) {
         if (☃ > 0.0 && ☃.f <= this.c) {
            double ☃ = this.c - ☃.f;
            if (☃ < ☃) {
               ☃ = ☃;
            }
         } else if (☃ < 0.0 && ☃.c >= this.f) {
            double ☃ = this.f - ☃.c;
            if (☃ > ☃) {
               ☃ = ☃;
            }
         }

         return ☃;
      } else {
         return ☃;
      }
   }

   public boolean b(aug var1) {
      if (☃.d <= this.a || ☃.a >= this.d) {
         return false;
      } else {
         return ☃.e <= this.b || ☃.b >= this.e ? false : !(☃.f <= this.c) && !(☃.c >= this.f);
      }
   }

   public boolean a(aui var1) {
      if (☃.a <= this.a || ☃.a >= this.d) {
         return false;
      } else {
         return ☃.b <= this.b || ☃.b >= this.e ? false : !(☃.c <= this.c) && !(☃.c >= this.f);
      }
   }

   public double a() {
      double ☃ = this.d - this.a;
      double ☃x = this.e - this.b;
      double ☃xx = this.f - this.c;
      return (☃ + ☃x + ☃xx) / 3.0;
   }

   public aug d(double var1, double var3, double var5) {
      double ☃ = this.a + ☃;
      double ☃x = this.b + ☃;
      double ☃xx = this.c + ☃;
      double ☃xxx = this.d - ☃;
      double ☃xxxx = this.e - ☃;
      double ☃xxxxx = this.f - ☃;
      return new aug(☃, ☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx);
   }

   public auh a(aui var1, aui var2) {
      aui ☃ = ☃.a(☃, this.a);
      aui ☃x = ☃.a(☃, this.d);
      aui ☃xx = ☃.b(☃, this.b);
      aui ☃xxx = ☃.b(☃, this.e);
      aui ☃xxxx = ☃.c(☃, this.c);
      aui ☃xxxxx = ☃.c(☃, this.f);
      if (!this.b(☃)) {
         ☃ = null;
      }

      if (!this.b(☃x)) {
         ☃x = null;
      }

      if (!this.c(☃xx)) {
         ☃xx = null;
      }

      if (!this.c(☃xxx)) {
         ☃xxx = null;
      }

      if (!this.d(☃xxxx)) {
         ☃xxxx = null;
      }

      if (!this.d(☃xxxxx)) {
         ☃xxxxx = null;
      }

      aui ☃xxxxxx = null;
      if (☃ != null) {
         ☃xxxxxx = ☃;
      }

      if (☃x != null && (☃xxxxxx == null || ☃.g(☃x) < ☃.g(☃xxxxxx))) {
         ☃xxxxxx = ☃x;
      }

      if (☃xx != null && (☃xxxxxx == null || ☃.g(☃xx) < ☃.g(☃xxxxxx))) {
         ☃xxxxxx = ☃xx;
      }

      if (☃xxx != null && (☃xxxxxx == null || ☃.g(☃xxx) < ☃.g(☃xxxxxx))) {
         ☃xxxxxx = ☃xxx;
      }

      if (☃xxxx != null && (☃xxxxxx == null || ☃.g(☃xxxx) < ☃.g(☃xxxxxx))) {
         ☃xxxxxx = ☃xxxx;
      }

      if (☃xxxxx != null && (☃xxxxxx == null || ☃.g(☃xxxxx) < ☃.g(☃xxxxxx))) {
         ☃xxxxxx = ☃xxxxx;
      }

      if (☃xxxxxx == null) {
         return null;
      } else {
         cq ☃xxxxxxx = null;
         if (☃xxxxxx == ☃) {
            ☃xxxxxxx = cq.e;
         } else if (☃xxxxxx == ☃x) {
            ☃xxxxxxx = cq.f;
         } else if (☃xxxxxx == ☃xx) {
            ☃xxxxxxx = cq.a;
         } else if (☃xxxxxx == ☃xxx) {
            ☃xxxxxxx = cq.b;
         } else if (☃xxxxxx == ☃xxxx) {
            ☃xxxxxxx = cq.c;
         } else {
            ☃xxxxxxx = cq.d;
         }

         return new auh(☃xxxxxx, ☃xxxxxxx);
      }
   }

   private boolean b(aui var1) {
      return ☃ == null ? false : ☃.b >= this.b && ☃.b <= this.e && ☃.c >= this.c && ☃.c <= this.f;
   }

   private boolean c(aui var1) {
      return ☃ == null ? false : ☃.a >= this.a && ☃.a <= this.d && ☃.c >= this.c && ☃.c <= this.f;
   }

   private boolean d(aui var1) {
      return ☃ == null ? false : ☃.a >= this.a && ☃.a <= this.d && ☃.b >= this.b && ☃.b <= this.e;
   }

   @Override
   public String toString() {
      return "box[" + this.a + ", " + this.b + ", " + this.c + " -> " + this.d + ", " + this.e + ", " + this.f + "]";
   }

   public boolean b() {
      return Double.isNaN(this.a) || Double.isNaN(this.b) || Double.isNaN(this.c) || Double.isNaN(this.d) || Double.isNaN(this.e) || Double.isNaN(this.f);
   }
}
