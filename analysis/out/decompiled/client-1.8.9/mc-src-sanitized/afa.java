import java.util.Random;

public class afa extends afc {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amn b = amn.a("rotation", 0, 15);

   protected afa() {
      super(arm.d);
      float snowman = 0.25F;
      float snowmanx = 1.0F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, snowmanx, 0.5F + snowman);
   }

   @Override
   public String f() {
      return di.a("item.banner.white.name");
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a((adq)snowman, snowman);
      return super.b(snowman, snowman);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean b(adq var1, cj var2) {
      return true;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean g() {
      return true;
   }

   @Override
   public akw a(adm var1, int var2) {
      return new aku();
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.cE;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.cE;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      akw snowman = snowman.s(snowman);
      if (snowman instanceof aku) {
         zx snowmanx = new zx(zy.cE, 1, ((aku)snowman).b());
         dn snowmanxx = new dn();
         snowman.b(snowmanxx);
         snowmanxx.o("x");
         snowmanxx.o("y");
         snowmanxx.o("z");
         snowmanxx.o("id");
         snowmanx.a("BlockEntityTag", snowmanxx);
         a(snowman, snowman, snowmanx);
      } else {
         super.a(snowman, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return !this.e(snowman, snowman) && super.d(snowman, snowman);
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (snowman instanceof aku) {
         aku snowman = (aku)snowman;
         zx snowmanx = new zx(zy.cE, 1, ((aku)snowman).b());
         dn snowmanxx = new dn();
         aku.a(snowmanxx, snowman.b(), snowman.d());
         snowmanx.a("BlockEntityTag", snowmanxx);
         a(snowman, snowman, snowmanx);
      } else {
         super.a(snowman, snowman, snowman, snowman, null);
      }
   }

   public static class a extends afa {
      public a() {
         this.j(this.M.b().a(b, 0));
      }

      @Override
      public void a(adm var1, cj var2, alz var3, afh var4) {
         if (!snowman.p(snowman.b()).c().t().a()) {
            this.b(snowman, snowman, snowman, 0);
            snowman.g(snowman);
         }

         super.a(snowman, snowman, snowman, snowman);
      }

      @Override
      public alz a(int var1) {
         return this.Q().a(b, snowman);
      }

      @Override
      public int c(alz var1) {
         return snowman.b(b);
      }

      @Override
      protected ama e() {
         return new ama(this, b);
      }
   }

   public static class b extends afa {
      public b() {
         this.j(this.M.b().a(a, cq.c));
      }

      @Override
      public void a(adq var1, cj var2) {
         cq snowman = snowman.p(snowman).b(a);
         float snowmanx = 0.0F;
         float snowmanxx = 0.78125F;
         float snowmanxxx = 0.0F;
         float snowmanxxxx = 1.0F;
         float snowmanxxxxx = 0.125F;
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
         switch (snowman) {
            case c:
            default:
               this.a(snowmanxxx, snowmanx, 1.0F - snowmanxxxxx, snowmanxxxx, snowmanxx, 1.0F);
               break;
            case d:
               this.a(snowmanxxx, snowmanx, 0.0F, snowmanxxxx, snowmanxx, snowmanxxxxx);
               break;
            case e:
               this.a(1.0F - snowmanxxxxx, snowmanx, snowmanxxx, 1.0F, snowmanxx, snowmanxxxx);
               break;
            case f:
               this.a(0.0F, snowmanx, snowmanxxx, snowmanxxxxx, snowmanxx, snowmanxxxx);
         }
      }

      @Override
      public void a(adm var1, cj var2, alz var3, afh var4) {
         cq snowman = snowman.b(a);
         if (!snowman.p(snowman.a(snowman.d())).c().t().a()) {
            this.b(snowman, snowman, snowman, 0);
            snowman.g(snowman);
         }

         super.a(snowman, snowman, snowman, snowman);
      }

      @Override
      public alz a(int var1) {
         cq snowman = cq.a(snowman);
         if (snowman.k() == cq.a.b) {
            snowman = cq.c;
         }

         return this.Q().a(a, snowman);
      }

      @Override
      public int c(alz var1) {
         return snowman.b(a).a();
      }

      @Override
      protected ama e() {
         return new ama(this, a);
      }
   }
}
