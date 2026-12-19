public class nm<V> {
   private transient nm.a<V>[] a;
   private transient int b;
   private int c;
   private final float d = 0.75F;

   public nm() {
      this.c = 12;
      this.a = new nm.a[16];
   }

   private static int g(int var0) {
      snowman ^= snowman >>> 20 ^ snowman >>> 12;
      return snowman ^ snowman >>> 7 ^ snowman >>> 4;
   }

   private static int a(int var0, int var1) {
      return snowman & snowman - 1;
   }

   public V a(int var1) {
      int snowman = g(snowman);

      for (nm.a<V> snowmanx = this.a[a(snowman, this.a.length)]; snowmanx != null; snowmanx = snowmanx.c) {
         if (snowmanx.a == snowman) {
            return snowmanx.b;
         }
      }

      return null;
   }

   public boolean b(int var1) {
      return this.c(snowman) != null;
   }

   final nm.a<V> c(int var1) {
      int snowman = g(snowman);

      for (nm.a<V> snowmanx = this.a[a(snowman, this.a.length)]; snowmanx != null; snowmanx = snowmanx.c) {
         if (snowmanx.a == snowman) {
            return snowmanx;
         }
      }

      return null;
   }

   public void a(int var1, V var2) {
      int snowman = g(snowman);
      int snowmanx = a(snowman, this.a.length);

      for (nm.a<V> snowmanxx = this.a[snowmanx]; snowmanxx != null; snowmanxx = snowmanxx.c) {
         if (snowmanxx.a == snowman) {
            snowmanxx.b = snowman;
            return;
         }
      }

      this.a(snowman, snowman, snowman, snowmanx);
   }

   private void h(int var1) {
      nm.a<V>[] snowman = this.a;
      int snowmanx = snowman.length;
      if (snowmanx == 1073741824) {
         this.c = Integer.MAX_VALUE;
      } else {
         nm.a<V>[] snowmanxx = new nm.a[snowman];
         this.a(snowmanxx);
         this.a = snowmanxx;
         this.c = (int)(snowman * this.d);
      }
   }

   private void a(nm.a<V>[] var1) {
      nm.a<V>[] snowman = this.a;
      int snowmanx = snowman.length;

      for (int snowmanxx = 0; snowmanxx < snowman.length; snowmanxx++) {
         nm.a<V> snowmanxxx = snowman[snowmanxx];
         if (snowmanxxx != null) {
            snowman[snowmanxx] = null;

            while (true) {
               nm.a<V> snowmanxxxx = snowmanxxx.c;
               int snowmanxxxxx = a(snowmanxxx.d, snowmanx);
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

   public V d(int var1) {
      nm.a<V> snowman = this.e(snowman);
      return snowman == null ? null : snowman.b;
   }

   final nm.a<V> e(int var1) {
      int snowman = g(snowman);
      int snowmanx = a(snowman, this.a.length);
      nm.a<V> snowmanxx = this.a[snowmanx];
      nm.a<V> snowmanxxx = snowmanxx;

      while (snowmanxxx != null) {
         nm.a<V> snowmanxxxx = snowmanxxx.c;
         if (snowmanxxx.a == snowman) {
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

   public void c() {
      nm.a<V>[] snowman = this.a;

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         snowman[snowmanx] = null;
      }

      this.b = 0;
   }

   private void a(int var1, int var2, V var3, int var4) {
      nm.a<V> snowman = this.a[snowman];
      this.a[snowman] = new nm.a<>(snowman, snowman, snowman, snowman);
      if (this.b++ >= this.c) {
         this.h(2 * this.a.length);
      }
   }

   static class a<V> {
      final int a;
      V b;
      nm.a<V> c;
      final int d;

      a(int var1, int var2, V var3, nm.a<V> var4) {
         this.b = snowman;
         this.c = snowman;
         this.a = snowman;
         this.d = snowman;
      }

      public final int a() {
         return this.a;
      }

      public final V b() {
         return this.b;
      }

      @Override
      public final boolean equals(Object var1) {
         if (!(snowman instanceof nm.a)) {
            return false;
         } else {
            nm.a<V> snowman = (nm.a<V>)snowman;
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
         return nm.g(this.a);
      }

      @Override
      public final String toString() {
         return this.a() + "=" + this.b();
      }
   }
}
