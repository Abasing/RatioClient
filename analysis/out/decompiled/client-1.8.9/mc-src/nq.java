public class nq<V> {
   private transient nq.a<V>[] a;
   private transient int b;
   private int c;
   private int d;
   private final float e = 0.75F;
   private transient volatile int f;

   public nq() {
      this.d = 3072;
      this.a = new nq.a[4096];
      this.c = this.a.length - 1;
   }

   private static int g(long var0) {
      return a((int)(☃ ^ ☃ >>> 32));
   }

   private static int a(int var0) {
      ☃ ^= ☃ >>> 20 ^ ☃ >>> 12;
      return ☃ ^ ☃ >>> 7 ^ ☃ >>> 4;
   }

   private static int a(int var0, int var1) {
      return ☃ & ☃;
   }

   public int a() {
      return this.b;
   }

   public V a(long var1) {
      int ☃ = g(☃);

      for (nq.a<V> ☃x = this.a[a(☃, this.c)]; ☃x != null; ☃x = ☃x.c) {
         if (☃x.a == ☃) {
            return ☃x.b;
         }
      }

      return null;
   }

   public boolean b(long var1) {
      return this.c(☃) != null;
   }

   final nq.a<V> c(long var1) {
      int ☃ = g(☃);

      for (nq.a<V> ☃x = this.a[a(☃, this.c)]; ☃x != null; ☃x = ☃x.c) {
         if (☃x.a == ☃) {
            return ☃x;
         }
      }

      return null;
   }

   public void a(long var1, V var3) {
      int ☃ = g(☃);
      int ☃x = a(☃, this.c);

      for (nq.a<V> ☃xx = this.a[☃x]; ☃xx != null; ☃xx = ☃xx.c) {
         if (☃xx.a == ☃) {
            ☃xx.b = ☃;
            return;
         }
      }

      this.f++;
      this.a(☃, ☃, ☃, ☃x);
   }

   private void b(int var1) {
      nq.a<V>[] ☃ = this.a;
      int ☃x = ☃.length;
      if (☃x == 1073741824) {
         this.d = Integer.MAX_VALUE;
      } else {
         nq.a<V>[] ☃xx = new nq.a[☃];
         this.a(☃xx);
         this.a = ☃xx;
         this.c = this.a.length - 1;
         this.d = (int)(☃ * this.e);
      }
   }

   private void a(nq.a<V>[] var1) {
      nq.a<V>[] ☃ = this.a;
      int ☃x = ☃.length;

      for (int ☃xx = 0; ☃xx < ☃.length; ☃xx++) {
         nq.a<V> ☃xxx = ☃[☃xx];
         if (☃xxx != null) {
            ☃[☃xx] = null;

            while (true) {
               nq.a<V> ☃xxxx = ☃xxx.c;
               int ☃xxxxx = a(☃xxx.d, ☃x - 1);
               ☃xxx.c = ☃[☃xxxxx];
               ☃[☃xxxxx] = ☃xxx;
               ☃xxx = ☃xxxx;
               if (☃xxxx == null) {
                  break;
               }
            }
         }
      }
   }

   public V d(long var1) {
      nq.a<V> ☃ = this.e(☃);
      return ☃ == null ? null : ☃.b;
   }

   final nq.a<V> e(long var1) {
      int ☃ = g(☃);
      int ☃x = a(☃, this.c);
      nq.a<V> ☃xx = this.a[☃x];
      nq.a<V> ☃xxx = ☃xx;

      while (☃xxx != null) {
         nq.a<V> ☃xxxx = ☃xxx.c;
         if (☃xxx.a == ☃) {
            this.f++;
            this.b--;
            if (☃xx == ☃xxx) {
               this.a[☃x] = ☃xxxx;
            } else {
               ☃xx.c = ☃xxxx;
            }

            return ☃xxx;
         }

         ☃xx = ☃xxx;
         ☃xxx = ☃xxxx;
      }

      return ☃xxx;
   }

   private void a(int var1, long var2, V var4, int var5) {
      nq.a<V> ☃ = this.a[☃];
      this.a[☃] = new nq.a<>(☃, ☃, ☃, ☃);
      if (this.b++ >= this.d) {
         this.b(2 * this.a.length);
      }
   }

   static class a<V> {
      final long a;
      V b;
      nq.a<V> c;
      final int d;

      a(int var1, long var2, V var4, nq.a<V> var5) {
         this.b = ☃;
         this.c = ☃;
         this.a = ☃;
         this.d = ☃;
      }

      public final long a() {
         return this.a;
      }

      public final V b() {
         return this.b;
      }

      @Override
      public final boolean equals(Object var1) {
         if (!(☃ instanceof nq.a)) {
            return false;
         } else {
            nq.a<V> ☃ = (nq.a<V>)☃;
            Object ☃x = this.a();
            Object ☃xx = ☃.a();
            if (☃x == ☃xx || ☃x != null && ☃x.equals(☃xx)) {
               Object ☃xxx = this.b();
               Object ☃xxxx = ☃.b();
               if (☃xxx == ☃xxxx || ☃xxx != null && ☃xxx.equals(☃xxxx)) {
                  return true;
               }
            }

            return false;
         }
      }

      @Override
      public final int hashCode() {
         return nq.g(this.a);
      }

      @Override
      public final String toString() {
         return this.a() + "=" + this.b();
      }
   }
}
