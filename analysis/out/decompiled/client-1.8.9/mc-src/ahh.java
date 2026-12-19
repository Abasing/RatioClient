import java.util.List;
import java.util.Random;

public abstract class ahh extends afh {
   public static final amm<ahh.a> a = amm.a("half", ahh.a.class);

   public ahh(arm var1) {
      super(☃);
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
         alz ☃ = ☃.p(☃);
         if (☃.c() == this) {
            if (☃.b(a) == ahh.a.a) {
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
      this.a(☃, ☃);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   @Override
   public boolean c() {
      return this.l();
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz ☃ = super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃).a(a, ahh.a.b);
      if (this.l()) {
         return ☃;
      } else {
         return ☃ != cq.a && (☃ == cq.b || !(☃ > 0.5)) ? ☃ : ☃.a(a, ahh.a.a);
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
         return super.a(☃, ☃, ☃);
      } else if (☃ != cq.b && ☃ != cq.a && !super.a(☃, ☃, ☃)) {
         return false;
      } else {
         cj ☃ = ☃.a(☃.d());
         alz ☃x = ☃.p(☃);
         alz ☃xx = ☃.p(☃);
         boolean ☃xxx = c(☃x.c()) && ☃x.b(a) == ahh.a.a;
         boolean ☃xxxx = c(☃xx.c()) && ☃xx.b(a) == ahh.a.a;
         if (☃xxxx) {
            if (☃ == cq.a) {
               return true;
            } else {
               return ☃ == cq.b && super.a(☃, ☃, ☃) ? true : !c(☃x.c()) || !☃xxx;
            }
         } else if (☃ == cq.b) {
            return true;
         } else {
            return ☃ == cq.a && super.a(☃, ☃, ☃) ? true : !c(☃x.c()) || ☃xxx;
         }
      }
   }

   protected static boolean c(afh var0) {
      return ☃ == afi.U || ☃ == afi.bM || ☃ == afi.cP;
   }

   public abstract String b(int var1);

   @Override
   public int j(adm var1, cj var2) {
      return super.j(☃, ☃) & 7;
   }

   public abstract boolean l();

   public abstract amo<?> n();

   public abstract Object a(zx var1);

   public static enum a implements nw {
      a("top"),
      b("bottom");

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
