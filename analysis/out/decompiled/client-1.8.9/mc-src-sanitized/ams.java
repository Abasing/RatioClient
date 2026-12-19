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
      return snowman.n() + 1 > this.b() && snowman.n() < this.d() && snowman.p() + 1 > this.c() && snowman.p() < this.e();
   }

   public boolean a(adg var1) {
      return snowman.e() > this.b() && snowman.c() < this.d() && snowman.f() > this.c() && snowman.d() < this.e();
   }

   public boolean a(aug var1) {
      return snowman.d > this.b() && snowman.a < this.d() && snowman.f > this.c() && snowman.c < this.e();
   }

   public double a(pk var1) {
      return this.b(snowman.s, snowman.u);
   }

   public double b(double var1, double var3) {
      double snowman = snowman - this.c();
      double snowmanx = this.e() - snowman;
      double snowmanxx = snowman - this.b();
      double snowmanxxx = this.d() - snowman;
      double snowmanxxxx = Math.min(snowmanxx, snowmanxxx);
      snowmanxxxx = Math.min(snowmanxxxx, snowman);
      return Math.min(snowmanxxxx, snowmanx);
   }

   public amr a() {
      if (this.e < this.d) {
         return amr.b;
      } else {
         return this.e > this.d ? amr.a : amr.c;
      }
   }

   public double b() {
      double snowman = this.f() - this.h() / 2.0;
      if (snowman < -this.h) {
         snowman = -this.h;
      }

      return snowman;
   }

   public double c() {
      double snowman = this.g() - this.h() / 2.0;
      if (snowman < -this.h) {
         snowman = -this.h;
      }

      return snowman;
   }

   public double d() {
      double snowman = this.f() + this.h() / 2.0;
      if (snowman > this.h) {
         snowman = this.h;
      }

      return snowman;
   }

   public double e() {
      double snowman = this.g() + this.h() / 2.0;
      if (snowman > this.h) {
         snowman = this.h;
      }

      return snowman;
   }

   public double f() {
      return this.b;
   }

   public double g() {
      return this.c;
   }

   public void c(double var1, double var3) {
      this.b = snowman;
      this.c = snowman;

      for (amq snowman : this.k()) {
         snowman.a(this, snowman, snowman);
      }
   }

   public double h() {
      if (this.a() != amr.c) {
         double snowman = (float)(System.currentTimeMillis() - this.g) / (float)(this.f - this.g);
         if (!(snowman >= 1.0)) {
            return this.d + (this.e - this.d) * snowman;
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
      this.d = snowman;
      this.e = snowman;
      this.f = System.currentTimeMillis();
      this.g = this.f;

      for (amq snowman : this.k()) {
         snowman.a(this, snowman);
      }
   }

   public void a(double var1, double var3, long var5) {
      this.d = snowman;
      this.e = snowman;
      this.g = System.currentTimeMillis();
      this.f = this.g + snowman;

      for (amq snowman : this.k()) {
         snowman.a(this, snowman, snowman, snowman);
      }
   }

   protected List<amq> k() {
      return Lists.newArrayList(this.a);
   }

   public void a(amq var1) {
      this.a.add(snowman);
   }

   public void a(int var1) {
      this.h = snowman;
   }

   public int l() {
      return this.h;
   }

   public double m() {
      return this.j;
   }

   public void b(double var1) {
      this.j = snowman;

      for (amq snowman : this.k()) {
         snowman.c(this, snowman);
      }
   }

   public double n() {
      return this.i;
   }

   public void c(double var1) {
      this.i = snowman;

      for (amq snowman : this.k()) {
         snowman.b(this, snowman);
      }
   }

   public double o() {
      return this.f == this.g ? 0.0 : Math.abs(this.d - this.e) / (this.f - this.g);
   }

   public int p() {
      return this.k;
   }

   public void b(int var1) {
      this.k = snowman;

      for (amq snowman : this.k()) {
         snowman.a(this, snowman);
      }
   }

   public int q() {
      return this.l;
   }

   public void c(int var1) {
      this.l = snowman;

      for (amq snowman : this.k()) {
         snowman.b(this, snowman);
      }
   }
}
