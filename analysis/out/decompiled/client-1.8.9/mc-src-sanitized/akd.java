import java.util.List;
import java.util.Random;

public class akd extends afh {
   public static final amk b = amk.a("north");
   public static final amk N = amk.a("east");
   public static final amk O = amk.a("south");
   public static final amk P = amk.a("west");
   private final boolean a;

   protected akd(arm var1, boolean var2) {
      super(snowman);
      this.j(this.M.b().a(b, false).a(N, false).a(O, false).a(P, false));
      this.a = snowman;
      this.a(yz.c);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return snowman.a(b, this.c(snowman.p(snowman.c()).c())).a(O, this.c(snowman.p(snowman.d()).c())).a(P, this.c(snowman.p(snowman.e()).c())).a(N, this.c(snowman.p(snowman.f()).c()));
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return !this.a ? null : super.a(snowman, snowman, snowman);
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
      return snowman.p(snowman).c() == this ? false : super.a(snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      boolean snowman = this.c(snowman.p(snowman.c()).c());
      boolean snowmanx = this.c(snowman.p(snowman.d()).c());
      boolean snowmanxx = this.c(snowman.p(snowman.e()).c());
      boolean snowmanxxx = this.c(snowman.p(snowman.f()).c());
      if ((!snowmanxx || !snowmanxxx) && (snowmanxx || snowmanxxx || snowman || snowmanx)) {
         if (snowmanxx) {
            this.a(0.0F, 0.0F, 0.4375F, 0.5F, 1.0F, 0.5625F);
            super.a(snowman, snowman, snowman, snowman, snowman, snowman);
         } else if (snowmanxxx) {
            this.a(0.5F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
            super.a(snowman, snowman, snowman, snowman, snowman, snowman);
         }
      } else {
         this.a(0.0F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }

      if ((!snowman || !snowmanx) && (snowmanxx || snowmanxxx || snowman || snowmanx)) {
         if (snowman) {
            this.a(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 0.5F);
            super.a(snowman, snowman, snowman, snowman, snowman, snowman);
         } else if (snowmanx) {
            this.a(0.4375F, 0.0F, 0.5F, 0.5625F, 1.0F, 1.0F);
            super.a(snowman, snowman, snowman, snowman, snowman, snowman);
         }
      } else {
         this.a(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 1.0F);
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public void j() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void a(adq var1, cj var2) {
      float snowman = 0.4375F;
      float snowmanx = 0.5625F;
      float snowmanxx = 0.4375F;
      float snowmanxxx = 0.5625F;
      boolean snowmanxxxx = this.c(snowman.p(snowman.c()).c());
      boolean snowmanxxxxx = this.c(snowman.p(snowman.d()).c());
      boolean snowmanxxxxxx = this.c(snowman.p(snowman.e()).c());
      boolean snowmanxxxxxxx = this.c(snowman.p(snowman.f()).c());
      if ((!snowmanxxxxxx || !snowmanxxxxxxx) && (snowmanxxxxxx || snowmanxxxxxxx || snowmanxxxx || snowmanxxxxx)) {
         if (snowmanxxxxxx) {
            snowman = 0.0F;
         } else if (snowmanxxxxxxx) {
            snowmanx = 1.0F;
         }
      } else {
         snowman = 0.0F;
         snowmanx = 1.0F;
      }

      if ((!snowmanxxxx || !snowmanxxxxx) && (snowmanxxxxxx || snowmanxxxxxxx || snowmanxxxx || snowmanxxxxx)) {
         if (snowmanxxxx) {
            snowmanxx = 0.0F;
         } else if (snowmanxxxxx) {
            snowmanxxx = 1.0F;
         }
      } else {
         snowmanxx = 0.0F;
         snowmanxxx = 1.0F;
      }

      this.a(snowman, 0.0F, snowmanxx, snowmanx, 1.0F, snowmanxxx);
   }

   public final boolean c(afh var1) {
      return snowman.o() || snowman == this || snowman == afi.w || snowman == afi.cG || snowman == afi.cH || snowman instanceof akd;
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
