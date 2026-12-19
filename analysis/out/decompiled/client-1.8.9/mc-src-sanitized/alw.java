import com.google.common.collect.Lists;
import java.util.List;

public class alw {
   private final adm a;
   private final cj b;
   private final cj c;
   private final cq d;
   private final List<cj> e = Lists.newArrayList();
   private final List<cj> f = Lists.newArrayList();

   public alw(adm var1, cj var2, cq var3, boolean var4) {
      this.a = snowman;
      this.b = snowman;
      if (snowman) {
         this.d = snowman;
         this.c = snowman.a(snowman);
      } else {
         this.d = snowman.d();
         this.c = snowman.a(snowman, 2);
      }
   }

   public boolean a() {
      this.e.clear();
      this.f.clear();
      afh snowman = this.a.p(this.c).c();
      if (!als.a(snowman, this.a, this.c, this.d, false)) {
         if (snowman.k() != 1) {
            return false;
         } else {
            this.f.add(this.c);
            return true;
         }
      } else if (!this.a(this.c)) {
         return false;
      } else {
         for (int snowmanx = 0; snowmanx < this.e.size(); snowmanx++) {
            cj snowmanxx = this.e.get(snowmanx);
            if (this.a.p(snowmanxx).c() == afi.cE && !this.b(snowmanxx)) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean a(cj var1) {
      afh snowman = this.a.p(snowman).c();
      if (snowman.t() == arm.a) {
         return true;
      } else if (!als.a(snowman, this.a, snowman, this.d, false)) {
         return true;
      } else if (snowman.equals(this.b)) {
         return true;
      } else if (this.e.contains(snowman)) {
         return true;
      } else {
         int snowmanx = 1;
         if (snowmanx + this.e.size() > 12) {
            return false;
         } else {
            while (snowman == afi.cE) {
               cj snowmanxx = snowman.a(this.d.d(), snowmanx);
               snowman = this.a.p(snowmanxx).c();
               if (snowman.t() == arm.a || !als.a(snowman, this.a, snowmanxx, this.d, false) || snowmanxx.equals(this.b)) {
                  break;
               }

               if (++snowmanx + this.e.size() > 12) {
                  return false;
               }
            }

            int snowmanxxx = 0;

            for (int snowmanxxxx = snowmanx - 1; snowmanxxxx >= 0; snowmanxxxx--) {
               this.e.add(snowman.a(this.d.d(), snowmanxxxx));
               snowmanxxx++;
            }

            int snowmanxxxx = 1;

            while (true) {
               cj snowmanxxxxx = snowman.a(this.d, snowmanxxxx);
               int snowmanxxxxxx = this.e.indexOf(snowmanxxxxx);
               if (snowmanxxxxxx > -1) {
                  this.a(snowmanxxx, snowmanxxxxxx);

                  for (int snowmanxxxxxxx = 0; snowmanxxxxxxx <= snowmanxxxxxx + snowmanxxx; snowmanxxxxxxx++) {
                     cj snowmanxxxxxxxx = this.e.get(snowmanxxxxxxx);
                     if (this.a.p(snowmanxxxxxxxx).c() == afi.cE && !this.b(snowmanxxxxxxxx)) {
                        return false;
                     }
                  }

                  return true;
               }

               snowman = this.a.p(snowmanxxxxx).c();
               if (snowman.t() == arm.a) {
                  return true;
               }

               if (!als.a(snowman, this.a, snowmanxxxxx, this.d, true) || snowmanxxxxx.equals(this.b)) {
                  return false;
               }

               if (snowman.k() == 1) {
                  this.f.add(snowmanxxxxx);
                  return true;
               }

               if (this.e.size() >= 12) {
                  return false;
               }

               this.e.add(snowmanxxxxx);
               snowmanxxx++;
               snowmanxxxx++;
            }
         }
      }
   }

   private void a(int var1, int var2) {
      List<cj> snowman = Lists.newArrayList();
      List<cj> snowmanx = Lists.newArrayList();
      List<cj> snowmanxx = Lists.newArrayList();
      snowman.addAll(this.e.subList(0, snowman));
      snowmanx.addAll(this.e.subList(this.e.size() - snowman, this.e.size()));
      snowmanxx.addAll(this.e.subList(snowman, this.e.size() - snowman));
      this.e.clear();
      this.e.addAll(snowman);
      this.e.addAll(snowmanx);
      this.e.addAll(snowmanxx);
   }

   private boolean b(cj var1) {
      for (cq snowman : cq.values()) {
         if (snowman.k() != this.d.k() && !this.a(snowman.a(snowman))) {
            return false;
         }
      }

      return true;
   }

   public List<cj> c() {
      return this.e;
   }

   public List<cj> d() {
      return this.f;
   }
}
