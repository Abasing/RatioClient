import java.util.List;
import java.util.Random;

public abstract class afn extends afh {
   public static final aml a = aml.a("facing");
   public static final amk b = amk.a("powered");
   private final boolean N;

   protected afn(boolean var1) {
      super(arm.q);
      this.j(this.M.b().a(a, cq.c).a(b, false));
      this.a(true);
      this.a(yz.d);
      this.N = snowman;
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public int a(adm var1) {
      return this.N ? 30 : 20;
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
      return a(snowman, snowman, snowman.d());
   }

   @Override
   public boolean d(adm var1, cj var2) {
      for (cq snowman : cq.values()) {
         if (a(snowman, snowman, snowman)) {
            return true;
         }
      }

      return false;
   }

   protected static boolean a(adm var0, cj var1, cq var2) {
      cj snowman = snowman.a(snowman);
      return snowman == cq.a ? adm.a(snowman, snowman) : snowman.p(snowman).c().v();
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return a(snowman, snowman, snowman.d()) ? this.Q().a(a, snowman).a(b, false) : this.Q().a(a, cq.a).a(b, false);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (this.e(snowman, snowman, snowman) && !a(snowman, snowman, snowman.b(a).d())) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
      }
   }

   private boolean e(adm var1, cj var2, alz var3) {
      if (this.d(snowman, snowman)) {
         return true;
      } else {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
         return false;
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      this.d(snowman.p(snowman));
   }

   private void d(alz var1) {
      cq snowman = snowman.b(a);
      boolean snowmanx = snowman.b(b);
      float snowmanxx = 0.25F;
      float snowmanxxx = 0.375F;
      float snowmanxxxx = (snowmanx ? 1 : 2) / 16.0F;
      float snowmanxxxxx = 0.125F;
      float snowmanxxxxxx = 0.1875F;
      switch (snowman) {
         case f:
            this.a(0.0F, 0.375F, 0.3125F, snowmanxxxx, 0.625F, 0.6875F);
            break;
         case e:
            this.a(1.0F - snowmanxxxx, 0.375F, 0.3125F, 1.0F, 0.625F, 0.6875F);
            break;
         case d:
            this.a(0.3125F, 0.375F, 0.0F, 0.6875F, 0.625F, snowmanxxxx);
            break;
         case c:
            this.a(0.3125F, 0.375F, 1.0F - snowmanxxxx, 0.6875F, 0.625F, 1.0F);
            break;
         case b:
            this.a(0.3125F, 0.0F, 0.375F, 0.6875F, 0.0F + snowmanxxxx, 0.625F);
            break;
         case a:
            this.a(0.3125F, 1.0F - snowmanxxxx, 0.375F, 0.6875F, 1.0F, 0.625F);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.b(b)) {
         return true;
      } else {
         snowman.a(snowman, snowman.a(b, true), 3);
         snowman.b(snowman, snowman);
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "random.click", 0.3F, 0.6F);
         this.c(snowman, snowman, snowman.b(a));
         snowman.a(snowman, this, this.a(snowman));
         return true;
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (snowman.b(b)) {
         this.c(snowman, snowman, snowman.b(a));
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
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         if (snowman.b(b)) {
            if (this.N) {
               this.f(snowman, snowman, snowman);
            } else {
               snowman.a(snowman, snowman.a(b, false));
               this.c(snowman, snowman, snowman.b(a));
               snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "random.click", 0.3F, 0.5F);
               snowman.b(snowman, snowman);
            }
         }
      }
   }

   @Override
   public void j() {
      float snowman = 0.1875F;
      float snowmanx = 0.125F;
      float snowmanxx = 0.125F;
      this.a(0.5F - snowman, 0.5F - snowmanx, 0.5F - snowmanxx, 0.5F + snowman, 0.5F + snowmanx, 0.5F + snowmanxx);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!snowman.D) {
         if (this.N) {
            if (!snowman.b(b)) {
               this.f(snowman, snowman, snowman);
            }
         }
      }
   }

   private void f(adm var1, cj var2, alz var3) {
      this.d(snowman);
      List<? extends pk> snowman = snowman.a(wq.class, new aug(snowman.n() + this.B, snowman.o() + this.C, snowman.p() + this.D, snowman.n() + this.E, snowman.o() + this.F, snowman.p() + this.G));
      boolean snowmanx = !snowman.isEmpty();
      boolean snowmanxx = snowman.b(b);
      if (snowmanx && !snowmanxx) {
         snowman.a(snowman, snowman.a(b, true));
         this.c(snowman, snowman, snowman.b(a));
         snowman.b(snowman, snowman);
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "random.click", 0.3F, 0.6F);
      }

      if (!snowmanx && snowmanxx) {
         snowman.a(snowman, snowman.a(b, false));
         this.c(snowman, snowman, snowman.b(a));
         snowman.b(snowman, snowman);
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "random.click", 0.3F, 0.5F);
      }

      if (snowmanx) {
         snowman.a(snowman, this, this.a(snowman));
      }
   }

   private void c(adm var1, cj var2, cq var3) {
      snowman.c(snowman, this);
      snowman.c(snowman.a(snowman.d()), this);
   }

   @Override
   public alz a(int var1) {
      cq snowman;
      switch (snowman & 7) {
         case 0:
            snowman = cq.a;
            break;
         case 1:
            snowman = cq.f;
            break;
         case 2:
            snowman = cq.e;
            break;
         case 3:
            snowman = cq.d;
            break;
         case 4:
            snowman = cq.c;
            break;
         case 5:
         default:
            snowman = cq.b;
      }

      return this.Q().a(a, snowman).a(b, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman;
      switch ((cq)snowman.b(a)) {
         case f:
            snowman = 1;
            break;
         case e:
            snowman = 2;
            break;
         case d:
            snowman = 3;
            break;
         case c:
            snowman = 4;
            break;
         case b:
         default:
            snowman = 5;
            break;
         case a:
            snowman = 0;
      }

      if (snowman.b(b)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
