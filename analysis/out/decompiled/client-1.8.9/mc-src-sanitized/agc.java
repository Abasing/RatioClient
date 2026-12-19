import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;

public class agc extends afe {
   public static final amm<afe.b> b = amm.a("shape", afe.b.class, new Predicate<afe.b>() {
      public boolean a(afe.b var1) {
         return snowman != afe.b.j && snowman != afe.b.i && snowman != afe.b.g && snowman != afe.b.h;
      }
   });
   public static final amk N = amk.a("powered");

   public agc() {
      super(true);
      this.j(this.M.b().a(N, false).a(b, afe.b.a));
      this.a(true);
   }

   @Override
   public int a(adm var1) {
      return 20;
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!snowman.D) {
         if (!snowman.b(N)) {
            this.e(snowman, snowman, snowman);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D && snowman.b(N)) {
         this.e(snowman, snowman, snowman);
      }
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return snowman.b(N) ? 15 : 0;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      if (!snowman.b(N)) {
         return 0;
      } else {
         return snowman == cq.b ? 15 : 0;
      }
   }

   private void e(adm var1, cj var2, alz var3) {
      boolean snowman = snowman.b(N);
      boolean snowmanx = false;
      List<va> snowmanxx = this.a(snowman, snowman, va.class);
      if (!snowmanxx.isEmpty()) {
         snowmanx = true;
      }

      if (snowmanx && !snowman) {
         snowman.a(snowman, snowman.a(N, true), 3);
         snowman.c(snowman, this);
         snowman.c(snowman.b(), this);
         snowman.b(snowman, snowman);
      }

      if (!snowmanx && snowman) {
         snowman.a(snowman, snowman.a(N, false), 3);
         snowman.c(snowman, this);
         snowman.c(snowman.b(), this);
         snowman.b(snowman, snowman);
      }

      if (snowmanx) {
         snowman.a(snowman, this, this.a(snowman));
      }

      snowman.e(snowman, this);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      super.c(snowman, snowman, snowman);
      this.e(snowman, snowman, snowman);
   }

   @Override
   public amo<afe.b> n() {
      return b;
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      if (snowman.p(snowman).b(N)) {
         List<vc> snowman = this.a(snowman, snowman, vc.class);
         if (!snowman.isEmpty()) {
            return snowman.get(0).j().j();
         }

         List<va> snowmanx = this.a(snowman, snowman, va.class, po.c);
         if (!snowmanx.isEmpty()) {
            return xi.b((og)snowmanx.get(0));
         }
      }

      return 0;
   }

   protected <T extends va> List<T> a(adm var1, cj var2, Class<T> var3, Predicate<pk>... var4) {
      aug snowman = this.a(snowman);
      return snowman.length != 1 ? snowman.a(snowman, snowman) : snowman.a(snowman, snowman, snowman[0]);
   }

   private aug a(cj var1) {
      float snowman = 0.2F;
      return new aug(snowman.n() + 0.2F, snowman.o(), snowman.p() + 0.2F, snowman.n() + 1 - 0.2F, snowman.o() + 1 - 0.2F, snowman.p() + 1 - 0.2F);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(b, afe.b.a(snowman & 7)).a(N, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(b).a();
      if (snowman.b(N)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, b, N);
   }
}
