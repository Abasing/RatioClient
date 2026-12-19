import java.util.List;
import java.util.Random;

public class akd extends afh {
   public static final amk b = amk.a("north");
   public static final amk N = amk.a("east");
   public static final amk O = amk.a("south");
   public static final amk P = amk.a("west");
   private final boolean a;

   protected akd(arm var1, boolean var2) {
      super(☃);
      this.j(this.M.b().a(b, false).a(N, false).a(O, false).a(P, false));
      this.a = ☃;
      this.a(yz.c);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return ☃.a(b, this.c(☃.p(☃.c()).c())).a(O, this.c(☃.p(☃.d()).c())).a(P, this.c(☃.p(☃.e()).c())).a(N, this.c(☃.p(☃.f()).c()));
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return !this.a ? null : super.a(☃, ☃, ☃);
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
   public boolean a(adq var1, cj var2, cq var3) {
      return ☃.p(☃).c() == this ? false : super.a(☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      boolean ☃ = this.c(☃.p(☃.c()).c());
      boolean ☃x = this.c(☃.p(☃.d()).c());
      boolean ☃xx = this.c(☃.p(☃.e()).c());
      boolean ☃xxx = this.c(☃.p(☃.f()).c());
      if ((!☃xx || !☃xxx) && (☃xx || ☃xxx || ☃ || ☃x)) {
         if (☃xx) {
            this.a(0.0F, 0.0F, 0.4375F, 0.5F, 1.0F, 0.5625F);
            super.a(☃, ☃, ☃, ☃, ☃, ☃);
         } else if (☃xxx) {
            this.a(0.5F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
            super.a(☃, ☃, ☃, ☃, ☃, ☃);
         }
      } else {
         this.a(0.0F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }

      if ((!☃ || !☃x) && (☃xx || ☃xxx || ☃ || ☃x)) {
         if (☃) {
            this.a(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 0.5F);
            super.a(☃, ☃, ☃, ☃, ☃, ☃);
         } else if (☃x) {
            this.a(0.4375F, 0.0F, 0.5F, 0.5625F, 1.0F, 1.0F);
            super.a(☃, ☃, ☃, ☃, ☃, ☃);
         }
      } else {
         this.a(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 1.0F);
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   @Override
   public void j() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void a(adq var1, cj var2) {
      float ☃ = 0.4375F;
      float ☃x = 0.5625F;
      float ☃xx = 0.4375F;
      float ☃xxx = 0.5625F;
      boolean ☃xxxx = this.c(☃.p(☃.c()).c());
      boolean ☃xxxxx = this.c(☃.p(☃.d()).c());
      boolean ☃xxxxxx = this.c(☃.p(☃.e()).c());
      boolean ☃xxxxxxx = this.c(☃.p(☃.f()).c());
      if ((!☃xxxxxx || !☃xxxxxxx) && (☃xxxxxx || ☃xxxxxxx || ☃xxxx || ☃xxxxx)) {
         if (☃xxxxxx) {
            ☃ = 0.0F;
         } else if (☃xxxxxxx) {
            ☃x = 1.0F;
         }
      } else {
         ☃ = 0.0F;
         ☃x = 1.0F;
      }

      if ((!☃xxxx || !☃xxxxx) && (☃xxxxxx || ☃xxxxxxx || ☃xxxx || ☃xxxxx)) {
         if (☃xxxx) {
            ☃xx = 0.0F;
         } else if (☃xxxxx) {
            ☃xxx = 1.0F;
         }
      } else {
         ☃xx = 0.0F;
         ☃xxx = 1.0F;
      }

      this.a(☃, 0.0F, ☃xx, ☃x, 1.0F, ☃xxx);
   }

   public final boolean c(afh var1) {
      return ☃.o() || ☃ == this || ☃ == afi.w || ☃ == afi.cG || ☃ == afi.cH || ☃ instanceof akd;
   }

   @Override
   protected boolean I() {
      return true;
   }

   @Override
   public adf m() {
      return adf.b;
   }

   @Override
   public int c(alz var1) {
      return 0;
   }

   @Override
   protected ama e() {
      return new ama(this, b, N, P, O);
   }
}
