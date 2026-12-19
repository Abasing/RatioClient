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
      this.a = ☃;
      this.b = ☃;
      if (☃) {
         this.d = ☃;
         this.c = ☃.a(☃);
      } else {
         this.d = ☃.d();
         this.c = ☃.a(☃, 2);
      }
   }

   public boolean a() {
      this.e.clear();
      this.f.clear();
      afh ☃ = this.a.p(this.c).c();
      if (!als.a(☃, this.a, this.c, this.d, false)) {
         if (☃.k() != 1) {
            return false;
         } else {
            this.f.add(this.c);
            return true;
         }
      } else if (!this.a(this.c)) {
         return false;
      } else {
         for (int ☃x = 0; ☃x < this.e.size(); ☃x++) {
            cj ☃xx = this.e.get(☃x);
            if (this.a.p(☃xx).c() == afi.cE && !this.b(☃xx)) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean a(cj var1) {
      afh ☃ = this.a.p(☃).c();
      if (☃.t() == arm.a) {
         return true;
      } else if (!als.a(☃, this.a, ☃, this.d, false)) {
         return true;
      } else if (☃.equals(this.b)) {
         return true;
      } else if (this.e.contains(☃)) {
         return true;
      } else {
         int ☃x = 1;
         if (☃x + this.e.size() > 12) {
            return false;
         } else {
            while (☃ == afi.cE) {
               cj ☃xx = ☃.a(this.d.d(), ☃x);
               ☃ = this.a.p(☃xx).c();
               if (☃.t() == arm.a || !als.a(☃, this.a, ☃xx, this.d, false) || ☃xx.equals(this.b)) {
                  break;
               }

               if (++☃x + this.e.size() > 12) {
                  return false;
               }
            }

            int ☃xxx = 0;

            for (int ☃xxxx = ☃x - 1; ☃xxxx >= 0; ☃xxxx--) {
               this.e.add(☃.a(this.d.d(), ☃xxxx));
               ☃xxx++;
            }

            int ☃xxxx = 1;

            while (true) {
               cj ☃xxxxx = ☃.a(this.d, ☃xxxx);
               int ☃xxxxxx = this.e.indexOf(☃xxxxx);
               if (☃xxxxxx > -1) {
                  this.a(☃xxx, ☃xxxxxx);

                  for (int ☃xxxxxxx = 0; ☃xxxxxxx <= ☃xxxxxx + ☃xxx; ☃xxxxxxx++) {
                     cj ☃xxxxxxxx = this.e.get(☃xxxxxxx);
                     if (this.a.p(☃xxxxxxxx).c() == afi.cE && !this.b(☃xxxxxxxx)) {
                        return false;
                     }
                  }

                  return true;
               }

               ☃ = this.a.p(☃xxxxx).c();
               if (☃.t() == arm.a) {
                  return true;
               }

               if (!als.a(☃, this.a, ☃xxxxx, this.d, true) || ☃xxxxx.equals(this.b)) {
                  return false;
               }

               if (☃.k() == 1) {
                  this.f.add(☃xxxxx);
                  return true;
               }

               if (this.e.size() >= 12) {
                  return false;
               }

               this.e.add(☃xxxxx);
               ☃xxx++;
               ☃xxxx++;
            }
         }
      }
   }

   private void a(int var1, int var2) {
      List<cj> ☃ = Lists.newArrayList();
      List<cj> ☃x = Lists.newArrayList();
      List<cj> ☃xx = Lists.newArrayList();
      ☃.addAll(this.e.subList(0, ☃));
      ☃x.addAll(this.e.subList(this.e.size() - ☃, this.e.size()));
      ☃xx.addAll(this.e.subList(☃, this.e.size() - ☃));
      this.e.clear();
      this.e.addAll(☃);
      this.e.addAll(☃x);
      this.e.addAll(☃xx);
   }

   private boolean b(cj var1) {
      for (cq ☃ : cq.values()) {
         if (☃.k() != this.d.k() && !this.a(☃.a(☃))) {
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
