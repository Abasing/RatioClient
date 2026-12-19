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
      super(☃, ☃, ☃);
   }

   public cj(double var1, double var3, double var5) {
      super(☃, ☃, ☃);
   }

   public cj(pk var1) {
      this(☃.s, ☃.t, ☃.u);
   }

   public cj(aui var1) {
      this(☃.a, ☃.b, ☃.c);
   }

   public cj(df var1) {
      this(☃.n(), ☃.o(), ☃.p());
   }

   public cj a(double var1, double var3, double var5) {
      return ☃ == 0.0 && ☃ == 0.0 && ☃ == 0.0 ? this : new cj(this.n() + ☃, this.o() + ☃, this.p() + ☃);
   }

   public cj a(int var1, int var2, int var3) {
      return ☃ == 0 && ☃ == 0 && ☃ == 0 ? this : new cj(this.n() + ☃, this.o() + ☃, this.p() + ☃);
   }

   public cj a(df var1) {
      return ☃.n() == 0 && ☃.o() == 0 && ☃.p() == 0 ? this : new cj(this.n() + ☃.n(), this.o() + ☃.o(), this.p() + ☃.p());
   }

   public cj b(df var1) {
      return ☃.n() == 0 && ☃.o() == 0 && ☃.p() == 0 ? this : new cj(this.n() - ☃.n(), this.o() - ☃.o(), this.p() - ☃.p());
   }

   public cj a() {
      return this.b(1);
   }

   public cj b(int var1) {
      return this.a(cq.b, ☃);
   }

   public cj b() {
      return this.c(1);
   }

   public cj c(int var1) {
      return this.a(cq.a, ☃);
   }

   public cj c() {
      return this.d(1);
   }

   public cj d(int var1) {
      return this.a(cq.c, ☃);
   }

   public cj d() {
      return this.e(1);
   }

   public cj e(int var1) {
      return this.a(cq.d, ☃);
   }

   public cj e() {
      return this.f(1);
   }

   public cj f(int var1) {
      return this.a(cq.e, ☃);
   }

   public cj f() {
      return this.g(1);
   }

   public cj g(int var1) {
      return this.a(cq.f, ☃);
   }

   public cj a(cq var1) {
      return this.a(☃, 1);
   }

   public cj a(cq var1, int var2) {
      return ☃ == 0 ? this : new cj(this.n() + ☃.g() * ☃, this.o() + ☃.h() * ☃, this.p() + ☃.i() * ☃);
   }

   public cj c(df var1) {
      return new cj(this.o() * ☃.p() - this.p() * ☃.o(), this.p() * ☃.n() - this.n() * ☃.p(), this.n() * ☃.o() - this.o() * ☃.n());
   }

   public long g() {
      return (this.n() & h) << g | (this.o() & i) << f | (this.p() & j) << 0;
   }

   public static cj a(long var0) {
      int ☃ = (int)(☃ << 64 - g - c >> 64 - c);
      int ☃x = (int)(☃ << 64 - f - e >> 64 - e);
      int ☃xx = (int)(☃ << 64 - d >> 64 - d);
      return new cj(☃, ☃x, ☃xx);
   }

   public static Iterable<cj> a(cj var0, cj var1) {
      final cj ☃ = new cj(Math.min(☃.n(), ☃.n()), Math.min(☃.o(), ☃.o()), Math.min(☃.p(), ☃.p()));
      final cj ☃x = new cj(Math.max(☃.n(), ☃.n()), Math.max(☃.o(), ☃.o()), Math.max(☃.p(), ☃.p()));
      return new Iterable<cj>() {
         @Override
         public Iterator<cj> iterator() {
            return new AbstractIterator<cj>() {
               private cj b = null;

               protected cj a() {
                  if (this.b == null) {
                     this.b = ☃;
                     return this.b;
                  } else if (this.b.equals(☃)) {
                     return (cj)this.endOfData();
                  } else {
                     int ☃xx = this.b.n();
                     int ☃x = this.b.o();
                     int ☃xx = this.b.p();
                     if (☃xx < ☃.n()) {
                        ☃xx++;
                     } else if (☃x < ☃.o()) {
                        ☃xx = ☃.n();
                        ☃x++;
                     } else if (☃xx < ☃.p()) {
                        ☃xx = ☃.n();
                        ☃x = ☃.o();
                        ☃xx++;
                     }

                     this.b = new cj(☃xx, ☃x, ☃xx);
                     return this.b;
                  }
               }
            };
         }
      };
   }

   public static Iterable<cj.a> b(cj var0, cj var1) {
      final cj ☃ = new cj(Math.min(☃.n(), ☃.n()), Math.min(☃.o(), ☃.o()), Math.min(☃.p(), ☃.p()));
      final cj ☃x = new cj(Math.max(☃.n(), ☃.n()), Math.max(☃.o(), ☃.o()), Math.max(☃.p(), ☃.p()));
      return new Iterable<cj.a>() {
         @Override
         public Iterator<cj.a> iterator() {
            return new AbstractIterator<cj.a>() {
               private cj.a b = null;

               protected cj.a a() {
                  if (this.b == null) {
                     this.b = new cj.a(☃.n(), ☃.o(), ☃.p());
                     return this.b;
                  } else if (this.b.equals(☃)) {
                     return (cj.a)this.endOfData();
                  } else {
                     int ☃xx = this.b.n();
                     int ☃x = this.b.o();
                     int ☃xx = this.b.p();
                     if (☃xx < ☃.n()) {
                        ☃xx++;
                     } else if (☃x < ☃.o()) {
                        ☃xx = ☃.n();
                        ☃x++;
                     } else if (☃xx < ☃.p()) {
                        ☃xx = ☃.n();
                        ☃x = ☃.o();
                        ☃xx++;
                     }

                     this.b.c = ☃xx;
                     this.b.d = ☃x;
                     this.b.e = ☃xx;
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
         this.c = ☃;
         this.d = ☃;
         this.e = ☃;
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
         this.c = ☃;
         this.d = ☃;
         this.e = ☃;
         return this;
      }
   }
}
