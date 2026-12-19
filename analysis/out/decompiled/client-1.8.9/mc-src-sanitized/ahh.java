import java.util.List;
import java.util.Random;

public abstract class ahh extends afh {
   public static final amm<ahh.a> a = amm.a("half", ahh.a.class);

   public ahh(arm var1) {
      super(snowman);
      if (this.l()) {
         this.r = true;
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      }

      this.e(255);
   }

   @Override
   protected boolean I() {
      return false;
   }

   @Override
   public void a(adq var1, cj var2) {
      if (this.l()) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else {
         alz snowman = snowman.p(snowman);
         if (snowman.c() == this) {
            if (snowman.b(a) == ahh.a.a) {
               this.a(0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F);
            } else {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
            }
         }
      }
   }

   @Override
   public void j() {
      if (this.l()) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      this.a(snowman, snowman);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public boolean c() {
      return this.l();
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz snowman = super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman).a(a, ahh.a.b);
      if (this.l()) {
         return snowman;
      } else {
         return snowman != cq.a && (snowman == cq.b || !(snowman > 0.5)) ? snowman : snowman.a(a, ahh.a.a);
      }
   }

   @Override
   public int a(Random var1) {
      return this.l() ? 2 : 1;
   }

   @Override
   public boolean d() {
      return this.l();
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      if (this.l()) {
         return super.a(snowman, snowman, snowman);
      } else if (snowman != cq.b && snowman != cq.a && !super.a(snowman, snowman, snowman)) {
         return false;
      } else {
         cj snowman = snowman.a(snowman.d());
         alz snowmanx = snowman.p(snowman);
         alz snowmanxx = snowman.p(snowman);
         boolean snowmanxxx = c(snowmanx.c()) && snowmanx.b(a) == ahh.a.a;
         boolean snowmanxxxx = c(snowmanxx.c()) && snowmanxx.b(a) == ahh.a.a;
         if (snowmanxxxx) {
            if (snowman == cq.a) {
               return true;
            } else {
               return snowman == cq.b && super.a(snowman, snowman, snowman) ? true : !c(snowmanx.c()) || !snowmanxxx;
            }
         } else if (snowman == cq.b) {
            return true;
         } else {
            return snowman == cq.a && super.a(snowman, snowman, snowman) ? true : !c(snowmanx.c()) || snowmanxxx;
         }
      }
   }

   protected static boolean c(afh var0) {
      return snowman == afi.U || snowman == afi.bM || snowman == afi.cP;
   }

   public abstract String b(int var1);

   @Override
   public int j(adm var1, cj var2) {
      return super.j(snowman, snowman) & 7;
   }

   public abstract boolean l();

   public abstract amo<?> n();

   public abstract Object a(zx var1);

   public static enum a implements nw {
      a("top"),
      b("bottom");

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
