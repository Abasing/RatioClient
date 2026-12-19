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
      return snowman.b(a) ? 1 : 0;
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(snowman, snowman, snowman);
      super.a(snowman, snowman, snowman, snowman);
   }

   protected void e(adm var1, cj var2, alz var3) {
      if (!snowman.b(a) && this.e(snowman, snowman)) {
         snowman.a(snowman, snowman.a(a, true), 2);
         snowman.b(2001, snowman, afh.a(afi.j));
      }
   }

   private boolean e(adm var1, cj var2) {
      Queue<nz<cj, Integer>> snowman = Lists.newLinkedList();
      ArrayList<cj> snowmanx = Lists.newArrayList();
      snowman.add(new nz<>(snowman, 0));
      int snowmanxx = 0;

      while (!snowman.isEmpty()) {
         nz<cj, Integer> snowmanxxx = snowman.poll();
         cj snowmanxxxx = snowmanxxx.a();
         int snowmanxxxxx = snowmanxxx.b();

         for (cq snowmanxxxxxx : cq.values()) {
            cj snowmanxxxxxxx = snowmanxxxx.a(snowmanxxxxxx);
            if (snowman.p(snowmanxxxxxxx).c().t() == arm.h) {
               snowman.a(snowmanxxxxxxx, afi.a.Q(), 2);
               snowmanx.add(snowmanxxxxxxx);
               snowmanxx++;
               if (snowmanxxxxx < 6) {
                  snowman.add(new nz<>(snowmanxxxxxxx, snowmanxxxxx + 1));
               }
            }
         }

         if (snowmanxx > 64) {
            break;
         }
      }

      for (cj snowmanxxx : snowmanx) {
         snowman.c(snowmanxxx, afi.a);
      }

      return snowmanxx > 0;
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, 0));
      snowman.add(new zx(snowman, 1, 1));
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (snowman & 1) == 1);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a) ? 1 : 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.b(a)) {
         cq snowman = cq.a(snowman);
         if (snowman != cq.b && !adm.a(snowman, snowman.a(snowman))) {
            double snowmanx = snowman.n();
            double snowmanxx = snowman.o();
            double snowmanxxx = snowman.p();
            if (snowman == cq.a) {
               snowmanxx -= 0.05;
               snowmanx += snowman.nextDouble();
               snowmanxxx += snowman.nextDouble();
            } else {
               snowmanxx += snowman.nextDouble() * 0.8;
               if (snowman.k() == cq.a.a) {
                  snowmanxxx += snowman.nextDouble();
                  if (snowman == cq.f) {
                     snowmanx++;
                  } else {
                     snowmanx += 0.05;
                  }
               } else {
                  snowmanx += snowman.nextDouble();
                  if (snowman == cq.d) {
                     snowmanxxx++;
                  } else {
                     snowmanxxx += 0.05;
                  }
               }
            }

            snowman.a(cy.s, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
         }
      }
   }
}
