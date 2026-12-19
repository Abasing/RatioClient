import com.google.common.base.Objects;
import java.util.Random;

public class akj extends afh {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amk b = amk.a("powered");
   public static final amk N = amk.a("attached");
   public static final amk O = amk.a("suspended");

   public akj() {
      super(arm.q);
      this.j(this.M.b().a(a, cq.c).a(b, false).a(N, false).a(O, false));
      this.a(yz.d);
      this.a(true);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return snowman.a(O, !adm.a(snowman, snowman.b()));
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean b(adm var1, cj var2, cq var3) {
      return snowman.k().c() && snowman.p(snowman.a(snowman.d())).c().v();
   }

   @Override
   public boolean d(adm var1, cj var2) {
      for (cq snowman : cq.c.a) {
         if (snowman.p(snowman.a(snowman)).c().v()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz snowman = this.Q().a(b, false).a(N, false).a(O, false);
      if (snowman.k().c()) {
         snowman = snowman.a(a, snowman);
      }

      return snowman;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      this.a(snowman, snowman, snowman, false, false, -1, null);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (snowman != this) {
         if (this.e(snowman, snowman, snowman)) {
            cq snowman = snowman.b(a);
            if (!snowman.p(snowman.a(snowman.d())).c().v()) {
               this.b(snowman, snowman, snowman, 0);
               snowman.g(snowman);
            }
         }
      }
   }

   public void a(adm var1, cj var2, alz var3, boolean var4, boolean var5, int var6, alz var7) {
      cq snowman = snowman.b(a);
      boolean snowmanx = snowman.b(N);
      boolean snowmanxx = snowman.b(b);
      boolean snowmanxxx = !adm.a(snowman, snowman.b());
      boolean snowmanxxxx = !snowman;
      boolean snowmanxxxxx = false;
      int snowmanxxxxxx = 0;
      alz[] snowmanxxxxxxx = new alz[42];

      for (int snowmanxxxxxxxx = 1; snowmanxxxxxxxx < 42; snowmanxxxxxxxx++) {
         cj snowmanxxxxxxxxx = snowman.a(snowman, snowmanxxxxxxxx);
         alz snowmanxxxxxxxxxx = snowman.p(snowmanxxxxxxxxx);
         if (snowmanxxxxxxxxxx.c() == afi.bR) {
            if (snowmanxxxxxxxxxx.b(a) == snowman.d()) {
               snowmanxxxxxx = snowmanxxxxxxxx;
            }
            break;
         }

         if (snowmanxxxxxxxxxx.c() != afi.bS && snowmanxxxxxxxx != snowman) {
            snowmanxxxxxxx[snowmanxxxxxxxx] = null;
            snowmanxxxx = false;
         } else {
            if (snowmanxxxxxxxx == snowman) {
               snowmanxxxxxxxxxx = (alz)Objects.firstNonNull(snowman, snowmanxxxxxxxxxx);
            }

            boolean snowmanxxxxxxxxxxx = !snowmanxxxxxxxxxx.b(aki.O);
            boolean snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx.b(aki.a);
            boolean snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxx.b(aki.b);
            snowmanxxxx &= snowmanxxxxxxxxxxxxx == snowmanxxx;
            snowmanxxxxx |= snowmanxxxxxxxxxxx && snowmanxxxxxxxxxxxx;
            snowmanxxxxxxx[snowmanxxxxxxxx] = snowmanxxxxxxxxxx;
            if (snowmanxxxxxxxx == snowman) {
               snowman.a(snowman, this, this.a(snowman));
               snowmanxxxx &= snowmanxxxxxxxxxxx;
            }
         }
      }

      snowmanxxxx &= snowmanxxxxxx > 1;
      snowmanxxxxx &= snowmanxxxx;
      alz snowmanxxxxxxxx = this.Q().a(N, snowmanxxxx).a(b, snowmanxxxxx);
      if (snowmanxxxxxx > 0) {
         cj snowmanxxxxxxxxxxx = snowman.a(snowman, snowmanxxxxxx);
         cq snowmanxxxxxxxxxxxx = snowman.d();
         snowman.a(snowmanxxxxxxxxxxx, snowmanxxxxxxxx.a(a, snowmanxxxxxxxxxxxx), 3);
         this.a(snowman, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx);
         this.a(snowman, snowmanxxxxxxxxxxx, snowmanxxxx, snowmanxxxxx, snowmanx, snowmanxx);
      }

      this.a(snowman, snowman, snowmanxxxx, snowmanxxxxx, snowmanx, snowmanxx);
      if (!snowman) {
         snowman.a(snowman, snowmanxxxxxxxx.a(a, snowman), 3);
         if (snowman) {
            this.a(snowman, snowman, snowman);
         }
      }

      if (snowmanx != snowmanxxxx) {
         for (int snowmanxxxxxxxxxxx = 1; snowmanxxxxxxxxxxx < snowmanxxxxxx; snowmanxxxxxxxxxxx++) {
            cj snowmanxxxxxxxxxxxx = snowman.a(snowman, snowmanxxxxxxxxxxx);
            alz snowmanxxxxxxxxxxxxx = snowmanxxxxxxx[snowmanxxxxxxxxxxx];
            if (snowmanxxxxxxxxxxxxx != null && snowman.p(snowmanxxxxxxxxxxxx).c() != afi.a) {
               snowman.a(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx.a(N, snowmanxxxx), 3);
            }
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      this.a(snowman, snowman, snowman, false, true, -1, null);
   }

   private void a(adm var1, cj var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      if (snowman && !snowman) {
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.1, snowman.p() + 0.5, "random.click", 0.4F, 0.6F);
      } else if (!snowman && snowman) {
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.1, snowman.p() + 0.5, "random.click", 0.4F, 0.5F);
      } else if (snowman && !snowman) {
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.1, snowman.p() + 0.5, "random.click", 0.4F, 0.7F);
      } else if (!snowman && snowman) {
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.1, snowman.p() + 0.5, "random.bowhit", 0.4F, 1.2F / (snowman.s.nextFloat() * 0.2F + 0.9F));
      }
   }

   private void a(adm var1, cj var2, cq var3) {
      snowman.c(snowman, this);
      snowman.c(snowman.a(snowman.d()), this);
   }

   private boolean e(adm var1, cj var2, alz var3) {
      if (!this.d(snowman, snowman)) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      float snowman = 0.1875F;
      switch ((cq)snowman.p(snowman).b(a)) {
         case f:
            this.a(0.0F, 0.2F, 0.5F - snowman, snowman * 2.0F, 0.8F, 0.5F + snowman);
            break;
         case e:
            this.a(1.0F - snowman * 2.0F, 0.2F, 0.5F - snowman, 1.0F, 0.8F, 0.5F + snowman);
            break;
         case d:
            this.a(0.5F - snowman, 0.2F, 0.0F, 0.5F + snowman, 0.8F, snowman * 2.0F);
            break;
         case c:
            this.a(0.5F - snowman, 0.2F, 1.0F - snowman * 2.0F, 0.5F + snowman, 0.8F, 1.0F);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      boolean snowman = snowman.b(N);
      boolean snowmanx = snowman.b(b);
      if (snowman || snowmanx) {
         this.a(snowman, snowman, snowman, true, false, -1, null);
      }

      if (snowmanx) {
         snowman.c(snowman, this);
         snowman.c(snowman.a(snowman.b(a).d()), this);
      }

      super.b(snowman, snowman, snowman);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return snowman.b(b) ? 15 : 0;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      if (!snowman.b(b)) {
         return 0;
      } else {
         return snowman.b(a) == snowman ? 15 : 0;
      }
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public adf m() {
      return adf.b;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, cq.b(snowman & 3)).a(b, (snowman & 8) > 0).a(N, (snowman & 4) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).b();
      if (snowman.b(b)) {
         snowman |= 8;
      }

      if (snowman.b(N)) {
         snowman |= 4;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N, O);
   }
}
