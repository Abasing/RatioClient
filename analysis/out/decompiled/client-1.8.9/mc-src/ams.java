import com.google.common.collect.Lists;
import java.util.List;

public class ams {
   private final List<amq> a = Lists.newArrayList();
   private double b = 0.0;
   private double c = 0.0;
   private double d = 6.0E7;
   private double e = this.d;
   private long f;
   private long g;
   private int h = 29999984;
   private double i = 0.2;
   private double j = 5.0;
   private int k = 15;
   private int l = 5;

   public boolean a(cj var1) {
      return ☃.n() + 1 > this.b() && ☃.n() < this.d() && ☃.p() + 1 > this.c() && ☃.p() < this.e();
   }

   public boolean a(adg var1) {
      return ☃.e() > this.b() && ☃.c() < this.d() && ☃.f() > this.c() && ☃.d() < this.e();
   }

   public boolean a(aug var1) {
      return ☃.d > this.b() && ☃.a < this.d() && ☃.f > this.c() && ☃.c < this.e();
   }

   public double a(pk var1) {
      return this.b(☃.s, ☃.u);
   }

   public double b(double var1, double var3) {
      double ☃ = ☃ - this.c();
      double ☃x = this.e() - ☃;
      double ☃xx = ☃ - this.b();
      double ☃xxx = this.d() - ☃;
      double ☃xxxx = Math.min(☃xx, ☃xxx);
      ☃xxxx = Math.min(☃xxxx, ☃);
      return Math.min(☃xxxx, ☃x);
   }

   public amr a() {
      if (this.e < this.d) {
         return amr.b;
      } else {
         return this.e > this.d ? amr.a : amr.c;
      }
   }

   public double b() {
      double ☃ = this.f() - this.h() / 2.0;
      if (☃ < -this.h) {
         ☃ = -this.h;
      }

      return ☃;
   }

   public double c() {
      double ☃ = this.g() - this.h() / 2.0;
      if (☃ < -this.h) {
         ☃ = -this.h;
      }

      return ☃;
   }

   public double d() {
      double ☃ = this.f() + this.h() / 2.0;
      if (☃ > this.h) {
         ☃ = this.h;
      }

      return ☃;
   }

   public double e() {
      double ☃ = this.g() + this.h() / 2.0;
      if (☃ > this.h) {
         ☃ = this.h;
      }

      return ☃;
   }

   public double f() {
      return this.b;
   }

   public double g() {
      return this.c;
   }

   public void c(double var1, double var3) {
      this.b = ☃;
      this.c = ☃;

      for (amq ☃ : this.k()) {
         ☃.a(this, ☃, ☃);
      }
   }

   public double h() {
      if (this.a() != amr.c) {
         double ☃ = (float)(System.currentTimeMillis() - this.g) / (float)(this.f - this.g);
         if (!(☃ >= 1.0)) {
            return this.d + (this.e - this.d) * ☃;
         }

         this.a(this.e);
      }

      return this.d;
   }

   public long i() {
      return this.a() != amr.c ? this.f - System.currentTimeMillis() : 0L;
   }

   public double j() {
      return this.e;
   }

   public void a(double var1) {
      this.d = ☃;
      this.e = ☃;
      this.f = System.currentTimeMillis();
      this.g = this.f;

      for (amq ☃ : this.k()) {
         ☃.a(this, ☃);
      }
   }

   public void a(double var1, double var3, long var5) {
      this.d = ☃;
      this.e = ☃;
      this.g = System.currentTimeMillis();
      this.f = this.g + ☃;

      for (amq ☃ : this.k()) {
         ☃.a(this, ☃, ☃, ☃);
      }
   }

   protected List<amq> k() {
      return Lists.newArrayList(this.a);
   }

   public void a(amq var1) {
      this.a.add(☃);
   }

   public void a(int var1) {
      this.h = ☃;
   }

   public int l() {
      return this.h;
   }

   public double m() {
      return this.j;
   }

   public void b(double var1) {
      this.j = ☃;

      for (amq ☃ : this.k()) {
         ☃.c(this, ☃);
      }
   }

   public double n() {
      return this.i;
   }

   public void c(double var1) {
      this.i = ☃;

      for (amq ☃ : this.k()) {
         ☃.b(this, ☃);
      }
   }

   public double o() {
      return this.f == this.g ? 0.0 : Math.abs(this.d - this.e) / (this.f - this.g);
   }

   public int p() {
      return this.k;
   }

   public void b(int var1) {
      this.k = ☃;

      for (amq ☃ : this.k()) {
         ☃.a(this, ☃);
      }
   }

   public int q() {
      return this.l;
   }

   public void c(int var1) {
      this.l = ☃;

      for (amq ☃ : this.k()) {
         ☃.b(this, ☃);
      }
   }
}
