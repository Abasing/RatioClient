import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Random;

public class ajr extends afh {
   public static final amk a = amk.a("wet");

   protected ajr() {
      super(arm.m);
      this.j(this.M.b().a(a, false));
      this.a(yz.b);
   }

   @Override
   public String f() {
      return di.a(this.a() + ".dry.name");
   }

   @Override
   public int a(alz var1) {
      return ☃.b(a) ? 1 : 0;
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(☃, ☃, ☃);
      super.a(☃, ☃, ☃, ☃);
   }

   protected void e(adm var1, cj var2, alz var3) {
      if (!☃.b(a) && this.e(☃, ☃)) {
         ☃.a(☃, ☃.a(a, true), 2);
         ☃.b(2001, ☃, afh.a(afi.j));
      }
   }

   private boolean e(adm var1, cj var2) {
      Queue<nz<cj, Integer>> ☃ = Lists.newLinkedList();
      ArrayList<cj> ☃x = Lists.newArrayList();
      ☃.add(new nz<>(☃, 0));
      int ☃xx = 0;

      while (!☃.isEmpty()) {
         nz<cj, Integer> ☃xxx = ☃.poll();
         cj ☃xxxx = ☃xxx.a();
         int ☃xxxxx = ☃xxx.b();

         for (cq ☃xxxxxx : cq.values()) {
            cj ☃xxxxxxx = ☃xxxx.a(☃xxxxxx);
            if (☃.p(☃xxxxxxx).c().t() == arm.h) {
               ☃.a(☃xxxxxxx, afi.a.Q(), 2);
               ☃x.add(☃xxxxxxx);
               ☃xx++;
               if (☃xxxxx < 6) {
                  ☃.add(new nz<>(☃xxxxxxx, ☃xxxxx + 1));
               }
            }
         }

         if (☃xx > 64) {
            break;
         }
      }

      for (cj ☃xxx : ☃x) {
         ☃.c(☃xxx, afi.a);
      }

      return ☃xx > 0;
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      ☃.add(new zx(☃, 1, 0));
      ☃.add(new zx(☃, 1, 1));
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (☃ & 1) == 1);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a) ? 1 : 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (☃.b(a)) {
         cq ☃ = cq.a(☃);
         if (☃ != cq.b && !adm.a(☃, ☃.a(☃))) {
            double ☃x = ☃.n();
            double ☃xx = ☃.o();
            double ☃xxx = ☃.p();
            if (☃ == cq.a) {
               ☃xx -= 0.05;
               ☃x += ☃.nextDouble();
               ☃xxx += ☃.nextDouble();
            } else {
               ☃xx += ☃.nextDouble() * 0.8;
               if (☃.k() == cq.a.a) {
                  ☃xxx += ☃.nextDouble();
                  if (☃ == cq.f) {
                     ☃x++;
                  } else {
                     ☃x += 0.05;
                  }
               } else {
                  ☃x += ☃.nextDouble();
                  if (☃ == cq.d) {
                     ☃xxx++;
                  } else {
                     ☃xxx += 0.05;
                  }
               }
            }

            ☃.a(cy.s, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
         }
      }
   }
}
