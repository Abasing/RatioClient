import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class bmf {
   private final int a;
   private final Set<bmf.a> b = Sets.newHashSetWithExpectedSize(256);
   private final List<bmf.b> c = Lists.newArrayListWithCapacity(256);
   private int d;
   private int e;
   private final int f;
   private final int g;
   private final boolean h;
   private final int i;

   public bmf(int var1, int var2, boolean var3, int var4, int var5) {
      this.a = ☃;
      this.f = ☃;
      this.g = ☃;
      this.h = ☃;
      this.i = ☃;
   }

   public int a() {
      return this.d;
   }

   public int b() {
      return this.e;
   }

   public void a(bmi var1) {
      bmf.a ☃ = new bmf.a(☃, this.a);
      if (this.i > 0) {
         ☃.a(this.i);
      }

      this.b.add(☃);
   }

   public void c() {
      bmf.a[] ☃ = this.b.toArray(new bmf.a[this.b.size()]);
      Arrays.sort((Object[])☃);

      for (bmf.a ☃x : ☃) {
         if (!this.a(☃x)) {
            String ☃xx = String.format("Unable to fit: %s - size: %dx%d - Maybe try a lowerresolution resourcepack?", ☃x.a().i(), ☃x.a().c(), ☃x.a().d());
            throw new bmg(☃x, ☃xx);
         }
      }

      if (this.h) {
         this.d = ns.b(this.d);
         this.e = ns.b(this.e);
      }
   }

   public List<bmi> d() {
      List<bmf.b> ☃ = Lists.newArrayList();

      for (bmf.b ☃x : this.c) {
         ☃x.a(☃);
      }

      List<bmi> ☃x = Lists.newArrayList();

      for (bmf.b ☃xx : ☃) {
         bmf.a ☃xxx = ☃xx.a();
         bmi ☃xxxx = ☃xxx.a();
         ☃xxxx.a(this.d, this.e, ☃xx.b(), ☃xx.c(), ☃xxx.e());
         ☃x.add(☃xxxx);
      }

      return ☃x;
   }

   private static int b(int var0, int var1) {
      return (☃ >> ☃) + ((☃ & (1 << ☃) - 1) == 0 ? 0 : 1) << ☃;
   }

   private boolean a(bmf.a var1) {
      for (int ☃ = 0; ☃ < this.c.size(); ☃++) {
         if (this.c.get(☃).a(☃)) {
            return true;
         }

         ☃.d();
         if (this.c.get(☃).a(☃)) {
            return true;
         }

         ☃.d();
      }

      return this.b(☃);
   }

   private boolean b(bmf.a var1) {
      int ☃ = Math.min(☃.b(), ☃.c());
      boolean ☃x = this.d == 0 && this.e == 0;
      boolean ☃xx;
      if (this.h) {
         int ☃xxx = ns.b(this.d);
         int ☃xxxx = ns.b(this.e);
         int ☃xxxxx = ns.b(this.d + ☃);
         int ☃xxxxxx = ns.b(this.e + ☃);
         boolean ☃xxxxxxx = ☃xxxxx <= this.f;
         boolean ☃xxxxxxxx = ☃xxxxxx <= this.g;
         if (!☃xxxxxxx && !☃xxxxxxxx) {
            return false;
         }

         boolean ☃xxxxxxxxx = ☃xxx != ☃xxxxx;
         boolean ☃xxxxxxxxxx = ☃xxxx != ☃xxxxxx;
         if (☃xxxxxxxxx ^ ☃xxxxxxxxxx) {
            ☃xx = !☃xxxxxxxxx;
         } else {
            ☃xx = ☃xxxxxxx && ☃xxx <= ☃xxxx;
         }
      } else {
         boolean ☃xxxxxxxxx = this.d + ☃ <= this.f;
         boolean ☃xxxxxxxxxx = this.e + ☃ <= this.g;
         if (!☃xxxxxxxxx && !☃xxxxxxxxxx) {
            return false;
         }

         ☃xx = ☃xxxxxxxxx && (☃x || this.d <= this.e);
      }

      int ☃xxxxxxxxx = Math.max(☃.b(), ☃.c());
      if (ns.b((☃xx ? this.e : this.d) + ☃xxxxxxxxx) > (☃xx ? this.g : this.f)) {
         return false;
      } else {
         bmf.b ☃xxxxxxxxxx;
         if (☃xx) {
            if (☃.b() > ☃.c()) {
               ☃.d();
            }

            if (this.e == 0) {
               this.e = ☃.c();
            }

            ☃xxxxxxxxxx = new bmf.b(this.d, 0, ☃.b(), this.e);
            this.d = this.d + ☃.b();
         } else {
            ☃xxxxxxxxxx = new bmf.b(0, this.e, this.d, ☃.c());
            this.e = this.e + ☃.c();
         }

         ☃xxxxxxxxxx.a(☃);
         this.c.add(☃xxxxxxxxxx);
         return true;
      }
   }

   public static class a implements Comparable<bmf.a> {
      private final bmi a;
      private final int b;
      private final int c;
      private final int d;
      private boolean e;
      private float f = 1.0F;

      public a(bmi var1, int var2) {
         this.a = ☃;
         this.b = ☃.c();
         this.c = ☃.d();
         this.d = ☃;
         this.e = bmf.b(this.c, ☃) > bmf.b(this.b, ☃);
      }

      public bmi a() {
         return this.a;
      }

      public int b() {
         return this.e ? bmf.b((int)(this.c * this.f), this.d) : bmf.b((int)(this.b * this.f), this.d);
      }

      public int c() {
         return this.e ? bmf.b((int)(this.b * this.f), this.d) : bmf.b((int)(this.c * this.f), this.d);
      }

      public void d() {
         this.e = !this.e;
      }

      public boolean e() {
         return this.e;
      }

      public void a(int var1) {
         if (this.b > ☃ && this.c > ☃) {
            this.f = (float)☃ / Math.min(this.b, this.c);
         }
      }

      @Override
      public String toString() {
         return "Holder{width=" + this.b + ", height=" + this.c + '}';
      }

      public int a(bmf.a var1) {
         int ☃;
         if (this.c() == ☃.c()) {
            if (this.b() == ☃.b()) {
               if (this.a.i() == null) {
                  return ☃.a.i() == null ? 0 : -1;
               }

               return this.a.i().compareTo(☃.a.i());
            }

            ☃ = this.b() < ☃.b() ? 1 : -1;
         } else {
            ☃ = this.c() < ☃.c() ? 1 : -1;
         }

         return ☃;
      }
   }

   public static class b {
      private final int a;
      private final int b;
      private final int c;
      private final int d;
      private List<bmf.b> e;
      private bmf.a f;

      public b(int var1, int var2, int var3, int var4) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
      }

      public bmf.a a() {
         return this.f;
      }

      public int b() {
         return this.a;
      }

      public int c() {
         return this.b;
      }

      public boolean a(bmf.a var1) {
         if (this.f != null) {
            return false;
         } else {
            int ☃ = ☃.b();
            int ☃x = ☃.c();
            if (☃ <= this.c && ☃x <= this.d) {
               if (☃ == this.c && ☃x == this.d) {
                  this.f = ☃;
                  return true;
               } else {
                  if (this.e == null) {
                     this.e = Lists.newArrayListWithCapacity(1);
                     this.e.add(new bmf.b(this.a, this.b, ☃, ☃x));
                     int ☃xx = this.c - ☃;
                     int ☃xxx = this.d - ☃x;
                     if (☃xxx > 0 && ☃xx > 0) {
                        int ☃xxxx = Math.max(this.d, ☃xx);
                        int ☃xxxxx = Math.max(this.c, ☃xxx);
                        if (☃xxxx >= ☃xxxxx) {
                           this.e.add(new bmf.b(this.a, this.b + ☃x, ☃, ☃xxx));
                           this.e.add(new bmf.b(this.a + ☃, this.b, ☃xx, this.d));
                        } else {
                           this.e.add(new bmf.b(this.a + ☃, this.b, ☃xx, ☃x));
                           this.e.add(new bmf.b(this.a, this.b + ☃x, this.c, ☃xxx));
                        }
                     } else if (☃xx == 0) {
                        this.e.add(new bmf.b(this.a, this.b + ☃x, ☃, ☃xxx));
                     } else if (☃xxx == 0) {
                        this.e.add(new bmf.b(this.a + ☃, this.b, ☃xx, ☃x));
                     }
                  }

                  for (bmf.b ☃xx : this.e) {
                     if (☃xx.a(☃)) {
                        return true;
                     }
                  }

                  return false;
               }
            } else {
               return false;
            }
         }
      }

      public void a(List<bmf.b> var1) {
         if (this.f != null) {
            ☃.add(this);
         } else if (this.e != null) {
            for (bmf.b ☃ : this.e) {
               ☃.a(☃);
            }
         }
      }

      @Override
      public String toString() {
         return "Slot{originX="
            + this.a
            + ", originY="
            + this.b
            + ", width="
            + this.c
            + ", height="
            + this.d
            + ", texture="
            + this.f
            + ", subSlots="
            + this.e
            + '}';
      }
   }
}
