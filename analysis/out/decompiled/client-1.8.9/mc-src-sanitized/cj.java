import com.google.common.collect.AbstractIterator;
import java.util.Iterator;

public class cj extends df {
   public static final cj a = new cj(0, 0, 0);
   private static final int c = 1 + ns.c(ns.b(30000000));
   private static final int d = c;
   private static final int e = 64 - c - d;
   private static final int f = 0 + d;
   private static final int g = f + e;
   private static final long h = (1L << c) - 1L;
   private static final long i = (1L << e) - 1L;
   private static final long j = (1L << d) - 1L;

   public cj(int var1, int var2, int var3) {
      super(snowman, snowman, snowman);
   }

   public cj(double var1, double var3, double var5) {
      super(snowman, snowman, snowman);
   }

   public cj(pk var1) {
      this(snowman.s, snowman.t, snowman.u);
   }

   public cj(aui var1) {
      this(snowman.a, snowman.b, snowman.c);
   }

   public cj(df var1) {
      this(snowman.n(), snowman.o(), snowman.p());
   }

   public cj a(double var1, double var3, double var5) {
      return snowman == 0.0 && snowman == 0.0 && snowman == 0.0 ? this : new cj(this.n() + snowman, this.o() + snowman, this.p() + snowman);
   }

   public cj a(int var1, int var2, int var3) {
      return snowman == 0 && snowman == 0 && snowman == 0 ? this : new cj(this.n() + snowman, this.o() + snowman, this.p() + snowman);
   }

   public cj a(df var1) {
      return snowman.n() == 0 && snowman.o() == 0 && snowman.p() == 0 ? this : new cj(this.n() + snowman.n(), this.o() + snowman.o(), this.p() + snowman.p());
   }

   public cj b(df var1) {
      return snowman.n() == 0 && snowman.o() == 0 && snowman.p() == 0 ? this : new cj(this.n() - snowman.n(), this.o() - snowman.o(), this.p() - snowman.p());
   }

   public cj a() {
      return this.b(1);
   }

   public cj b(int var1) {
      return this.a(cq.b, snowman);
   }

   public cj b() {
      return this.c(1);
   }

   public cj c(int var1) {
      return this.a(cq.a, snowman);
   }

   public cj c() {
      return this.d(1);
   }

   public cj d(int var1) {
      return this.a(cq.c, snowman);
   }

   public cj d() {
      return this.e(1);
   }

   public cj e(int var1) {
      return this.a(cq.d, snowman);
   }

   public cj e() {
      return this.f(1);
   }

   public cj f(int var1) {
      return this.a(cq.e, snowman);
   }

   public cj f() {
      return this.g(1);
   }

   public cj g(int var1) {
      return this.a(cq.f, snowman);
   }

   public cj a(cq var1) {
      return this.a(snowman, 1);
   }

   public cj a(cq var1, int var2) {
      return snowman == 0 ? this : new cj(this.n() + snowman.g() * snowman, this.o() + snowman.h() * snowman, this.p() + snowman.i() * snowman);
   }

   public cj c(df var1) {
      return new cj(this.o() * snowman.p() - this.p() * snowman.o(), this.p() * snowman.n() - this.n() * snowman.p(), this.n() * snowman.o() - this.o() * snowman.n());
   }

   public long g() {
      return (this.n() & h) << g | (this.o() & i) << f | (this.p() & j) << 0;
   }

   public static cj a(long var0) {
      int snowman = (int)(snowman << 64 - g - c >> 64 - c);
      int snowmanx = (int)(snowman << 64 - f - e >> 64 - e);
      int snowmanxx = (int)(snowman << 64 - d >> 64 - d);
      return new cj(snowman, snowmanx, snowmanxx);
   }

   public static Iterable<cj> a(cj var0, cj var1) {
      final cj snowman = new cj(Math.min(snowman.n(), snowman.n()), Math.min(snowman.o(), snowman.o()), Math.min(snowman.p(), snowman.p()));
      final cj snowmanx = new cj(Math.max(snowman.n(), snowman.n()), Math.max(snowman.o(), snowman.o()), Math.max(snowman.p(), snowman.p()));
      return new Iterable<cj>() {
         @Override
         public Iterator<cj> iterator() {
            return new AbstractIterator<cj>() {
               private cj b = null;

               protected cj a() {
                  if (this.b == null) {
                     this.b = snowman;
                     return this.b;
                  } else if (this.b.equals(snowman)) {
                     return (cj)this.endOfData();
                  } else {
                     int snowmanxx = this.b.n();
                     int snowmanx = this.b.o();
                     int snowmanxx = this.b.p();
                     if (snowmanxx < snowman.n()) {
                        snowmanxx++;
                     } else if (snowmanx < snowman.o()) {
                        snowmanxx = snowman.n();
                        snowmanx++;
                     } else if (snowmanxx < snowman.p()) {
                        snowmanxx = snowman.n();
                        snowmanx = snowman.o();
                        snowmanxx++;
                     }

                     this.b = new cj(snowmanxx, snowmanx, snowmanxx);
                     return this.b;
                  }
               }
            };
         }
      };
   }

   public static Iterable<cj.a> b(cj var0, cj var1) {
      final cj snowman = new cj(Math.min(snowman.n(), snowman.n()), Math.min(snowman.o(), snowman.o()), Math.min(snowman.p(), snowman.p()));
      final cj snowmanx = new cj(Math.max(snowman.n(), snowman.n()), Math.max(snowman.o(), snowman.o()), Math.max(snowman.p(), snowman.p()));
      return new Iterable<cj.a>() {
         @Override
         public Iterator<cj.a> iterator() {
            return new AbstractIterator<cj.a>() {
               private cj.a b = null;

               protected cj.a a() {
                  if (this.b == null) {
                     this.b = new cj.a(snowman.n(), snowman.o(), snowman.p());
                     return this.b;
                  } else if (this.b.equals(snowman)) {
                     return (cj.a)this.endOfData();
                  } else {
                     int snowmanxx = this.b.n();
                     int snowmanx = this.b.o();
                     int snowmanxx = this.b.p();
                     if (snowmanxx < snowman.n()) {
                        snowmanxx++;
                     } else if (snowmanx < snowman.o()) {
                        snowmanxx = snowman.n();
                        snowmanx++;
                     } else if (snowmanxx < snowman.p()) {
                        snowmanxx = snowman.n();
                        snowmanx = snowman.o();
                        snowmanxx++;
                     }

                     this.b.c = snowmanxx;
                     this.b.d = snowmanx;
                     this.b.e = snowmanxx;
                     return this.b;
                  }
               }
            };
         }
      };
   }

   public static final class a extends cj {
      private int c;
      private int d;
      private int e;

      public a() {
         this(0, 0, 0);
      }

      public a(int var1, int var2, int var3) {
         super(0, 0, 0);
         this.c = snowman;
         this.d = snowman;
         this.e = snowman;
      }

      @Override
      public int n() {
         return this.c;
      }

      @Override
      public int o() {
         return this.d;
      }

      @Override
      public int p() {
         return this.e;
      }

      public cj.a c(int var1, int var2, int var3) {
         this.c = snowman;
         this.d = snowman;
         this.e = snowman;
         return this;
      }
   }
}
