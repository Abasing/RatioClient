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
      return a((int)(snowman ^ snowman >>> 32));
   }

   private static int a(int var0) {
      snowman ^= snowman >>> 20 ^ snowman >>> 12;
      return snowman ^ snowman >>> 7 ^ snowman >>> 4;
   }

   private static int a(int var0, int var1) {
      return snowman & snowman;
   }

   public int a() {
      return this.b;
   }

   public V a(long var1) {
      int snowman = g(snowman);

      for (nq.a<V> snowmanx = this.a[a(snowman, this.c)]; snowmanx != null; snowmanx = snowmanx.c) {
         if (snowmanx.a == snowman) {
            return snowmanx.b;
         }
      }

      return null;
   }

   public boolean b(long var1) {
      return this.c(snowman) != null;
   }

   final nq.a<V> c(long var1) {
      int snowman = g(snowman);

      for (nq.a<V> snowmanx = this.a[a(snowman, this.c)]; snowmanx != null; snowmanx = snowmanx.c) {
         if (snowmanx.a == snowman) {
            return snowmanx;
         }
      }

      return null;
   }

   public void a(long var1, V var3) {
      int snowman = g(snowman);
      int snowmanx = a(snowman, this.c);

      for (nq.a<V> snowmanxx = this.a[snowmanx]; snowmanxx != null; snowmanxx = snowmanxx.c) {
         if (snowmanxx.a == snowman) {
            snowmanxx.b = snowman;
            return;
         }
      }

      this.f++;
      this.a(snowman, snowman, snowman, snowmanx);
   }

   private void b(int var1) {
      nq.a<V>[] snowman = this.a;
      int snowmanx = snowman.length;
      if (snowmanx == 1073741824) {
         this.d = Integer.MAX_VALUE;
      } else {
         nq.a<V>[] snowmanxx = new nq.a[snowman];
         this.a(snowmanxx);
         this.a = snowmanxx;
         this.c = this.a.length - 1;
         this.d = (int)(snowman * this.e);
      }
   }

   private void a(nq.a<V>[] var1) {
      nq.a<V>[] snowman = this.a;
      int snowmanx = snowman.length;

      for (int snowmanxx = 0; snowmanxx < snowman.length; snowmanxx++) {
         nq.a<V> snowmanxxx = snowman[snowmanxx];
         if (snowmanxxx != null) {
            snowman[snowmanxx] = null;

            while (true) {
               nq.a<V> snowmanxxxx = snowmanxxx.c;
               int snowmanxxxxx = a(snowmanxxx.d, snowmanx - 1);
               snowmanxxx.c = snowman[snowmanxxxxx];
               snowman[snowmanxxxxx] = snowmanxxx;
               snowmanxxx = snowmanxxxx;
               if (snowmanxxxx == null) {
                  break;
               }
            }
         }
      }
   }

   public V d(long var1) {
      nq.a<V> snowman = this.e(snowman);
      return snowman == null ? null : snowman.b;
   }

   final nq.a<V> e(long var1) {
      int snowman = g(snowman);
      int snowmanx = a(snowman, this.c);
      nq.a<V> snowmanxx = this.a[snowmanx];
      nq.a<V> snowmanxxx = snowmanxx;

      while (snowmanxxx != null) {
         nq.a<V> snowmanxxxx = snowmanxxx.c;
         if (snowmanxxx.a == snowman) {
            this.f++;
            this.b--;
            if (snowmanxx == snowmanxxx) {
               this.a[snowmanx] = snowmanxxxx;
            } else {
               snowmanxx.c = snowmanxxxx;
            }

            return snowmanxxx;
         }

         snowmanxx = snowmanxxx;
         snowmanxxx = snowmanxxxx;
      }

      return snowmanxxx;
   }

   private void a(int var1, long var2, V var4, int var5) {
      nq.a<V> snowman = this.a[snowman];
      this.a[snowman] = new nq.a<>(snowman, snowman, snowman, snowman);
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
         this.b = snowman;
         this.c = snowman;
         this.a = snowman;
         this.d = snowman;
      }

      public final long a() {
         return this.a;
      }

      public final V b() {
         return this.b;
      }

      @Override
      public final boolean equals(Object var1) {
         if (!(snowman instanceof nq.a)) {
            return false;
         } else {
            nq.a<V> snowman = (nq.a<V>)snowman;
            Object snowmanx = this.a();
            Object snowmanxx = snowman.a();
            if (snowmanx == snowmanxx || snowmanx != null && snowmanx.equals(snowmanxx)) {
               Object snowmanxxx = this.b();
               Object snowmanxxxx = snowman.b();
               if (snowmanxxx == snowmanxxxx || snowmanxxx != null && snowmanxxx.equals(snowmanxxxx)) {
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
