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
      this.a = snowman;
      this.f = snowman;
      this.g = snowman;
      this.h = snowman;
      this.i = snowman;
   }

   public int a() {
      return this.d;
   }

   public int b() {
      return this.e;
   }

   public void a(bmi var1) {
      bmf.a snowman = new bmf.a(snowman, this.a);
      if (this.i > 0) {
         snowman.a(this.i);
      }

      this.b.add(snowman);
   }

   public void c() {
      bmf.a[] snowman = this.b.toArray(new bmf.a[this.b.size()]);
      Arrays.sort((Object[])snowman);

      for (bmf.a snowmanx : snowman) {
         if (!this.a(snowmanx)) {
            String snowmanxx = String.format("Unable to fit: %s - size: %dx%d - Maybe try a lowerresolution resourcepack?", snowmanx.a().i(), snowmanx.a().c(), snowmanx.a().d());
            throw new bmg(snowmanx, snowmanxx);
         }
      }

      if (this.h) {
         this.d = ns.b(this.d);
         this.e = ns.b(this.e);
      }
   }

   public List<bmi> d() {
      List<bmf.b> snowman = Lists.newArrayList();

      for (bmf.b snowmanx : this.c) {
         snowmanx.a(snowman);
      }

      List<bmi> snowmanx = Lists.newArrayList();

      for (bmf.b snowmanxx : snowman) {
         bmf.a snowmanxxx = snowmanxx.a();
         bmi snowmanxxxx = snowmanxxx.a();
         snowmanxxxx.a(this.d, this.e, snowmanxx.b(), snowmanxx.c(), snowmanxxx.e());
         snowmanx.add(snowmanxxxx);
      }

      return snowmanx;
   }

   private static int b(int var0, int var1) {
      return (snowman >> snowman) + ((snowman & (1 << snowman) - 1) == 0 ? 0 : 1) << snowman;
   }

   private boolean a(bmf.a var1) {
      for (int snowman = 0; snowman < this.c.size(); snowman++) {
         if (this.c.get(snowman).a(snowman)) {
            return true;
         }

         snowman.d();
         if (this.c.get(snowman).a(snowman)) {
            return true;
         }

         snowman.d();
      }

      return this.b(snowman);
   }

   private boolean b(bmf.a var1) {
      int snowman = Math.min(snowman.b(), snowman.c());
      boolean snowmanx = this.d == 0 && this.e == 0;
      boolean snowmanxx;
      if (this.h) {
         int snowmanxxx = ns.b(this.d);
         int snowmanxxxx = ns.b(this.e);
         int snowmanxxxxx = ns.b(this.d + snowman);
         int snowmanxxxxxx = ns.b(this.e + snowman);
         boolean snowmanxxxxxxx = snowmanxxxxx <= this.f;
         boolean snowmanxxxxxxxx = snowmanxxxxxx <= this.g;
         if (!snowmanxxxxxxx && !snowmanxxxxxxxx) {
            return false;
         }

         boolean snowmanxxxxxxxxx = snowmanxxx != snowmanxxxxx;
         boolean snowmanxxxxxxxxxx = snowmanxxxx != snowmanxxxxxx;
         if (snowmanxxxxxxxxx ^ snowmanxxxxxxxxxx) {
            snowmanxx = !snowmanxxxxxxxxx;
         } else {
            snowmanxx = snowmanxxxxxxx && snowmanxxx <= snowmanxxxx;
         }
      } else {
         boolean snowmanxxxxxxxxx = this.d + snowman <= this.f;
         boolean snowmanxxxxxxxxxx = this.e + snowman <= this.g;
         if (!snowmanxxxxxxxxx && !snowmanxxxxxxxxxx) {
            return false;
         }

         snowmanxx = snowmanxxxxxxxxx && (snowmanx || this.d <= this.e);
      }

      int snowmanxxxxxxxxx = Math.max(snowman.b(), snowman.c());
      if (ns.b((snowmanxx ? this.e : this.d) + snowmanxxxxxxxxx) > (snowmanxx ? this.g : this.f)) {
         return false;
      } else {
         bmf.b snowmanxxxxxxxxxx;
         if (snowmanxx) {
            if (snowman.b() > snowman.c()) {
               snowman.d();
            }

            if (this.e == 0) {
               this.e = snowman.c();
            }

            snowmanxxxxxxxxxx = new bmf.b(this.d, 0, snowman.b(), this.e);
            this.d = this.d + snowman.b();
         } else {
            snowmanxxxxxxxxxx = new bmf.b(0, this.e, this.d, snowman.c());
            this.e = this.e + snowman.c();
         }

         snowmanxxxxxxxxxx.a(snowman);
         this.c.add(snowmanxxxxxxxxxx);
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
         this.a = snowman;
         this.b = snowman.c();
         this.c = snowman.d();
         this.d = snowman;
         this.e = bmf.b(this.c, snowman) > bmf.b(this.b, snowman);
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
         if (this.b > snowman && this.c > snowman) {
            this.f = (float)snowman / Math.min(this.b, this.c);
         }
      }

      @Override
      public String toString() {
         return "Holder{width=" + this.b + ", height=" + this.c + '}';
      }

      public int a(bmf.a var1) {
         int snowman;
         if (this.c() == snowman.c()) {
            if (this.b() == snowman.b()) {
               if (this.a.i() == null) {
                  return snowman.a.i() == null ? 0 : -1;
               }

               return this.a.i().compareTo(snowman.a.i());
            }

            snowman = this.b() < snowman.b() ? 1 : -1;
         } else {
            snowman = this.c() < snowman.c() ? 1 : -1;
         }

         return snowman;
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
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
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
            int snowman = snowman.b();
            int snowmanx = snowman.c();
            if (snowman <= this.c && snowmanx <= this.d) {
               if (snowman == this.c && snowmanx == this.d) {
                  this.f = snowman;
                  return true;
               } else {
                  if (this.e == null) {
                     this.e = Lists.newArrayListWithCapacity(1);
                     this.e.add(new bmf.b(this.a, this.b, snowman, snowmanx));
                     int snowmanxx = this.c - snowman;
                     int snowmanxxx = this.d - snowmanx;
                     if (snowmanxxx > 0 && snowmanxx > 0) {
                        int snowmanxxxx = Math.max(this.d, snowmanxx);
                        int snowmanxxxxx = Math.max(this.c, snowmanxxx);
                        if (snowmanxxxx >= snowmanxxxxx) {
                           this.e.add(new bmf.b(this.a, this.b + snowmanx, snowman, snowmanxxx));
                           this.e.add(new bmf.b(this.a + snowman, this.b, snowmanxx, this.d));
                        } else {
                           this.e.add(new bmf.b(this.a + snowman, this.b, snowmanxx, snowmanx));
                           this.e.add(new bmf.b(this.a, this.b + snowmanx, this.c, snowmanxxx));
                        }
                     } else if (snowmanxx == 0) {
                        this.e.add(new bmf.b(this.a, this.b + snowmanx, snowman, snowmanxxx));
                     } else if (snowmanxxx == 0) {
                        this.e.add(new bmf.b(this.a + snowman, this.b, snowmanxx, snowmanx));
                     }
                  }

                  for (bmf.b snowmanxx : this.e) {
                     if (snowmanxx.a(snowman)) {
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
            snowman.add(this);
         } else if (this.e != null) {
            for (bmf.b snowman : this.e) {
               snowman.a(snowman);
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
