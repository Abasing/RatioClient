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
      if (☃.bA.d) {
         cq ☃ = ☃.b(a);
         if (☃ != null) {
            cj ☃x = ☃.a(☃.d());
            afh ☃xx = ☃.p(☃x).c();
            if (☃xx == afi.J || ☃xx == afi.F) {
               ☃.g(☃x);
            }
         }
      }

      super.a(☃, ☃, ☃, ☃);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      super.b(☃, ☃, ☃);
      cq ☃ = ☃.b(a).d();
      ☃ = ☃.a(☃);
      alz ☃x = ☃.p(☃);
      if ((☃x.c() == afi.J || ☃x.c() == afi.F) && ☃x.b(als.b)) {
         ☃x.c().b(☃, ☃, ☃x, 0);
         ☃.g(☃);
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
      this.d(☃);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.e(☃);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   private void e(alz var1) {
      float ☃ = 0.25F;
      float ☃x = 0.375F;
      float ☃xx = 0.625F;
      float ☃xxx = 0.25F;
      float ☃xxxx = 0.75F;
      switch ((cq)☃.b(a)) {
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
      this.d(☃.p(☃));
   }

   public void d(alz var1) {
      float ☃ = 0.25F;
      cq ☃x = ☃.b(a);
      if (☃x != null) {
         switch (☃x) {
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
      cq ☃ = ☃.b(a);
      cj ☃x = ☃.a(☃.d());
      alz ☃xx = ☃.p(☃x);
      if (☃xx.c() != afi.J && ☃xx.c() != afi.F) {
         ☃.g(☃);
      } else {
         ☃xx.c().a(☃, ☃x, ☃xx, ☃);
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return true;
   }

   public static cq b(int var0) {
      int ☃ = ☃ & 7;
      return ☃ > 5 ? null : cq.a(☃);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return ☃.p(☃).b(b) == alt.a.b ? zw.a(afi.F) : zw.a(afi.J);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, b(☃)).a(b, (☃ & 8) > 0 ? alt.a.b : alt.a.a);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(a).a();
      if (☃.b(b) == alt.a.b) {
         ☃ |= 8;
      }

      return ☃;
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
         this.c = ☃;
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
