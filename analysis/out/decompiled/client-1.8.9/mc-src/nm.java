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
      ☃ ^= ☃ >>> 20 ^ ☃ >>> 12;
      return ☃ ^ ☃ >>> 7 ^ ☃ >>> 4;
   }

   private static int a(int var0, int var1) {
      return ☃ & ☃ - 1;
   }

   public V a(int var1) {
      int ☃ = g(☃);

      for (nm.a<V> ☃x = this.a[a(☃, this.a.length)]; ☃x != null; ☃x = ☃x.c) {
         if (☃x.a == ☃) {
            return ☃x.b;
         }
      }

      return null;
   }

   public boolean b(int var1) {
      return this.c(☃) != null;
   }

   final nm.a<V> c(int var1) {
      int ☃ = g(☃);

      for (nm.a<V> ☃x = this.a[a(☃, this.a.length)]; ☃x != null; ☃x = ☃x.c) {
         if (☃x.a == ☃) {
            return ☃x;
         }
      }

      return null;
   }

   public void a(int var1, V var2) {
      int ☃ = g(☃);
      int ☃x = a(☃, this.a.length);

      for (nm.a<V> ☃xx = this.a[☃x]; ☃xx != null; ☃xx = ☃xx.c) {
         if (☃xx.a == ☃) {
            ☃xx.b = ☃;
            return;
         }
      }

      this.a(☃, ☃, ☃, ☃x);
   }

   private void h(int var1) {
      nm.a<V>[] ☃ = this.a;
      int ☃x = ☃.length;
      if (☃x == 1073741824) {
         this.c = Integer.MAX_VALUE;
      } else {
         nm.a<V>[] ☃xx = new nm.a[☃];
         this.a(☃xx);
         this.a = ☃xx;
         this.c = (int)(☃ * this.d);
      }
   }

   private void a(nm.a<V>[] var1) {
      nm.a<V>[] ☃ = this.a;
      int ☃x = ☃.length;

      for (int ☃xx = 0; ☃xx < ☃.length; ☃xx++) {
         nm.a<V> ☃xxx = ☃[☃xx];
         if (☃xxx != null) {
            ☃[☃xx] = null;

            while (true) {
               nm.a<V> ☃xxxx = ☃xxx.c;
               int ☃xxxxx = a(☃xxx.d, ☃x);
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

   public V d(int var1) {
      nm.a<V> ☃ = this.e(☃);
      return ☃ == null ? null : ☃.b;
   }

   final nm.a<V> e(int var1) {
      int ☃ = g(☃);
      int ☃x = a(☃, this.a.length);
      nm.a<V> ☃xx = this.a[☃x];
      nm.a<V> ☃xxx = ☃xx;

      while (☃xxx != null) {
         nm.a<V> ☃xxxx = ☃xxx.c;
         if (☃xxx.a == ☃) {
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

   public void c() {
      nm.a<V>[] ☃ = this.a;

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         ☃[☃x] = null;
      }

      this.b = 0;
   }

   private void a(int var1, int var2, V var3, int var4) {
      nm.a<V> ☃ = this.a[☃];
      this.a[☃] = new nm.a<>(☃, ☃, ☃, ☃);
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
         this.b = ☃;
         this.c = ☃;
         this.a = ☃;
         this.d = ☃;
      }

      public final int a() {
         return this.a;
      }

      public final V b() {
         return this.b;
      }

      @Override
      public final boolean equals(Object var1) {
         if (!(☃ instanceof nm.a)) {
            return false;
         } else {
            nm.a<V> ☃ = (nm.a<V>)☃;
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
         return nm.g(this.a);
      }

      @Override
      public final String toString() {
         return this.a() + "=" + this.b();
      }
   }
}
