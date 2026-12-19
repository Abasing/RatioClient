import java.util.Random;

public class afa extends afc {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amn b = amn.a("rotation", 0, 15);

   protected afa() {
      super(arm.d);
      float ☃ = 0.25F;
      float ☃x = 1.0F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, ☃x, 0.5F + ☃);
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
      this.a((adq)☃, ☃);
      return super.b(☃, ☃);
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
      akw ☃ = ☃.s(☃);
      if (☃ instanceof aku) {
         zx ☃x = new zx(zy.cE, 1, ((aku)☃).b());
         dn ☃xx = new dn();
         ☃.b(☃xx);
         ☃xx.o("x");
         ☃xx.o("y");
         ☃xx.o("z");
         ☃xx.o("id");
         ☃x.a("BlockEntityTag", ☃xx);
         a(☃, ☃, ☃x);
      } else {
         super.a(☃, ☃, ☃, ☃, ☃);
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return !this.e(☃, ☃) && super.d(☃, ☃);
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (☃ instanceof aku) {
         aku ☃ = (aku)☃;
         zx ☃x = new zx(zy.cE, 1, ((aku)☃).b());
         dn ☃xx = new dn();
         aku.a(☃xx, ☃.b(), ☃.d());
         ☃x.a("BlockEntityTag", ☃xx);
         a(☃, ☃, ☃x);
      } else {
         super.a(☃, ☃, ☃, ☃, null);
      }
   }

   public static class a extends afa {
      public a() {
         this.j(this.M.b().a(b, 0));
      }

      @Override
      public void a(adm var1, cj var2, alz var3, afh var4) {
         if (!☃.p(☃.b()).c().t().a()) {
            this.b(☃, ☃, ☃, 0);
            ☃.g(☃);
         }

         super.a(☃, ☃, ☃, ☃);
      }

      @Override
      public alz a(int var1) {
         return this.Q().a(b, ☃);
      }

      @Override
      public int c(alz var1) {
         return ☃.b(b);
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
         cq ☃ = ☃.p(☃).b(a);
         float ☃x = 0.0F;
         float ☃xx = 0.78125F;
         float ☃xxx = 0.0F;
         float ☃xxxx = 1.0F;
         float ☃xxxxx = 0.125F;
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
         switch (☃) {
            case c:
            default:
               this.a(☃xxx, ☃x, 1.0F - ☃xxxxx, ☃xxxx, ☃xx, 1.0F);
               break;
            case d:
               this.a(☃xxx, ☃x, 0.0F, ☃xxxx, ☃xx, ☃xxxxx);
               break;
            case e:
               this.a(1.0F - ☃xxxxx, ☃x, ☃xxx, 1.0F, ☃xx, ☃xxxx);
               break;
            case f:
               this.a(0.0F, ☃x, ☃xxx, ☃xxxxx, ☃xx, ☃xxxx);
         }
      }

      @Override
      public void a(adm var1, cj var2, alz var3, afh var4) {
         cq ☃ = ☃.b(a);
         if (!☃.p(☃.a(☃.d())).c().t().a()) {
            this.b(☃, ☃, ☃, 0);
            ☃.g(☃);
         }

         super.a(☃, ☃, ☃, ☃);
      }

      @Override
      public alz a(int var1) {
         cq ☃ = cq.a(☃);
         if (☃.k() == cq.a.b) {
            ☃ = cq.c;
         }

         return this.Q().a(a, ☃);
      }

      @Override
      public int c(alz var1) {
         return ☃.b(a).a();
      }

      @Override
      protected ama e() {
         return new ama(this, a);
      }
   }
}
