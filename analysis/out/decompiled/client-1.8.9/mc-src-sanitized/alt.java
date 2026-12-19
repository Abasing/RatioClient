import java.util.List;
import java.util.Random;

public class alt extends afh {
   public static final aml a = aml.a("facing");
   public static final amm<alt.a> b = amm.a("type", alt.a.class);
   public static final amk N = amk.a("short");

   public alt() {
      super(arm.H);
      this.j(this.M.b().a(a, cq.c).a(b, alt.a.a).a(N, false));
      this.a(i);
      this.c(0.5F);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      if (snowman.bA.d) {
         cq snowman = snowman.b(a);
         if (snowman != null) {
            cj snowmanx = snowman.a(snowman.d());
            afh snowmanxx = snowman.p(snowmanx).c();
            if (snowmanxx == afi.J || snowmanxx == afi.F) {
               snowman.g(snowmanx);
            }
         }
      }

      super.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      super.b(snowman, snowman, snowman);
      cq snowman = snowman.b(a).d();
      snowman = snowman.a(snowman);
      alz snowmanx = snowman.p(snowman);
      if ((snowmanx.c() == afi.J || snowmanx.c() == afi.F) && snowmanx.b(als.b)) {
         snowmanx.c().b(snowman, snowman, snowmanx, 0);
         snowman.g(snowman);
      }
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
   public boolean d(adm var1, cj var2) {
      return false;
   }

   @Override
   public boolean b(adm var1, cj var2, cq var3) {
      return false;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      this.d(snowman);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.e(snowman);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   private void e(alz var1) {
      float snowman = 0.25F;
      float snowmanx = 0.375F;
      float snowmanxx = 0.625F;
      float snowmanxxx = 0.25F;
      float snowmanxxxx = 0.75F;
      switch ((cq)snowman.b(a)) {
         case a:
            this.a(0.375F, 0.25F, 0.375F, 0.625F, 1.0F, 0.625F);
            break;
         case b:
            this.a(0.375F, 0.0F, 0.375F, 0.625F, 0.75F, 0.625F);
            break;
         case c:
            this.a(0.25F, 0.375F, 0.25F, 0.75F, 0.625F, 1.0F);
            break;
         case d:
            this.a(0.25F, 0.375F, 0.0F, 0.75F, 0.625F, 0.75F);
            break;
         case e:
            this.a(0.375F, 0.25F, 0.25F, 0.625F, 0.75F, 1.0F);
            break;
         case f:
            this.a(0.0F, 0.375F, 0.25F, 0.75F, 0.625F, 0.75F);
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      this.d(snowman.p(snowman));
   }

   public void d(alz var1) {
      float snowman = 0.25F;
      cq snowmanx = snowman.b(a);
      if (snowmanx != null) {
         switch (snowmanx) {
            case a:
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.25F, 1.0F);
               break;
            case b:
               this.a(0.0F, 0.75F, 0.0F, 1.0F, 1.0F, 1.0F);
               break;
            case c:
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.25F);
               break;
            case d:
               this.a(0.0F, 0.0F, 0.75F, 1.0F, 1.0F, 1.0F);
               break;
            case e:
               this.a(0.0F, 0.0F, 0.0F, 0.25F, 1.0F, 1.0F);
               break;
            case f:
               this.a(0.75F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      cq snowman = snowman.b(a);
      cj snowmanx = snowman.a(snowman.d());
      alz snowmanxx = snowman.p(snowmanx);
      if (snowmanxx.c() != afi.J && snowmanxx.c() != afi.F) {
         snowman.g(snowman);
      } else {
         snowmanxx.c().a(snowman, snowmanx, snowmanxx, snowman);
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return true;
   }

   public static cq b(int var0) {
      int snowman = snowman & 7;
      return snowman > 5 ? null : cq.a(snowman);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return snowman.p(snowman).b(b) == alt.a.b ? zw.a(afi.F) : zw.a(afi.J);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, b(snowman)).a(b, (snowman & 8) > 0 ? alt.a.b : alt.a.a);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).a();
      if (snowman.b(b) == alt.a.b) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N);
   }

   public static enum a implements nw {
      a("normal"),
      b("sticky");

      private final String c;

      private a(String var3) {
         this.c = snowman;
      }

      @Override
      public String toString() {
         return this.c;
      }

      @Override
      public String l() {
         return this.c;
      }
   }
}
