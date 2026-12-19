import java.util.List;

public class agt extends afh {
   public static final amk a = amk.a("north");
   public static final amk b = amk.a("east");
   public static final amk N = amk.a("south");
   public static final amk O = amk.a("west");

   public agt(arm var1) {
      this(☃, ☃.r());
   }

   public agt(arm var1, arn var2) {
      super(☃, ☃);
      this.j(this.M.b().a(a, false).a(b, false).a(N, false).a(O, false));
      this.a(yz.c);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      boolean ☃ = this.e(☃, ☃.c());
      boolean ☃x = this.e(☃, ☃.d());
      boolean ☃xx = this.e(☃, ☃.e());
      boolean ☃xxx = this.e(☃, ☃.f());
      float ☃xxxx = 0.375F;
      float ☃xxxxx = 0.625F;
      float ☃xxxxxx = 0.375F;
      float ☃xxxxxxx = 0.625F;
      if (☃) {
         ☃xxxxxx = 0.0F;
      }

      if (☃x) {
         ☃xxxxxxx = 1.0F;
      }

      if (☃ || ☃x) {
         this.a(☃xxxx, 0.0F, ☃xxxxxx, ☃xxxxx, 1.5F, ☃xxxxxxx);
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }

      ☃xxxxxx = 0.375F;
      ☃xxxxxxx = 0.625F;
      if (☃xx) {
         ☃xxxx = 0.0F;
      }

      if (☃xxx) {
         ☃xxxxx = 1.0F;
      }

      if (☃xx || ☃xxx || !☃ && !☃x) {
         this.a(☃xxxx, 0.0F, ☃xxxxxx, ☃xxxxx, 1.5F, ☃xxxxxxx);
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }

      if (☃) {
         ☃xxxxxx = 0.0F;
      }

      if (☃x) {
         ☃xxxxxxx = 1.0F;
      }

      this.a(☃xxxx, 0.0F, ☃xxxxxx, ☃xxxxx, 1.0F, ☃xxxxxxx);
   }

   @Override
   public void a(adq var1, cj var2) {
      boolean ☃ = this.e(☃, ☃.c());
      boolean ☃x = this.e(☃, ☃.d());
      boolean ☃xx = this.e(☃, ☃.e());
      boolean ☃xxx = this.e(☃, ☃.f());
      float ☃xxxx = 0.375F;
      float ☃xxxxx = 0.625F;
      float ☃xxxxxx = 0.375F;
      float ☃xxxxxxx = 0.625F;
      if (☃) {
         ☃xxxxxx = 0.0F;
      }

      if (☃x) {
         ☃xxxxxxx = 1.0F;
      }

      if (☃xx) {
         ☃xxxx = 0.0F;
      }

      if (☃xxx) {
         ☃xxxxx = 1.0F;
      }

      this.a(☃xxxx, 0.0F, ☃xxxxxx, ☃xxxxx, 1.0F, ☃xxxxxxx);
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
   public boolean b(adq var1, cj var2) {
      return false;
   }

   public boolean e(adq var1, cj var2) {
      afh ☃ = ☃.p(☃).c();
      if (☃ == afi.cv) {
         return false;
      } else if ((!(☃ instanceof agt) || ☃.J != this.J) && !(☃ instanceof agu)) {
         return ☃.J.k() && ☃.d() ? ☃.J != arm.C : false;
      } else {
         return true;
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return true;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      return ☃.D ? true : zz.a(☃, ☃, ☃);
   }

   @Override
   public int c(alz var1) {
      return 0;
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return ☃.a(a, this.e(☃, ☃.c())).a(b, this.e(☃, ☃.f())).a(N, this.e(☃, ☃.d())).a(O, this.e(☃, ☃.e()));
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, O, N);
   }
}
