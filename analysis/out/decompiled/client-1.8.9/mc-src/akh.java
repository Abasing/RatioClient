public class akh extends afh {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amk b = amk.a("open");
   public static final amm<akh.a> N = amm.a("half", akh.a.class);

   protected akh(arm var1) {
      super(☃);
      this.j(this.M.b().a(a, cq.c).a(b, false).a(N, akh.a.b));
      float ☃ = 0.5F;
      float ☃x = 1.0F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      this.a(yz.d);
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
      return !☃.p(☃).b(b);
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a(☃, ☃);
      return super.b(☃, ☃);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(☃, ☃);
      return super.a(☃, ☃, ☃);
   }

   @Override
   public void a(adq var1, cj var2) {
      this.d(☃.p(☃));
   }

   @Override
   public void j() {
      float ☃ = 0.1875F;
      this.a(0.0F, 0.40625F, 0.0F, 1.0F, 0.59375F, 1.0F);
   }

   public void d(alz var1) {
      if (☃.c() == this) {
         boolean ☃ = ☃.b(N) == akh.a.a;
         Boolean ☃x = ☃.b(b);
         cq ☃xx = ☃.b(a);
         float ☃xxx = 0.1875F;
         if (☃) {
            this.a(0.0F, 0.8125F, 0.0F, 1.0F, 1.0F, 1.0F);
         } else {
            this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.1875F, 1.0F);
         }

         if (☃x) {
            if (☃xx == cq.c) {
               this.a(0.0F, 0.0F, 0.8125F, 1.0F, 1.0F, 1.0F);
            }

            if (☃xx == cq.d) {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.1875F);
            }

            if (☃xx == cq.e) {
               this.a(0.8125F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            }

            if (☃xx == cq.f) {
               this.a(0.0F, 0.0F, 0.0F, 0.1875F, 1.0F, 1.0F);
            }
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (this.J == arm.f) {
         return true;
      } else {
         ☃ = ☃.a(b);
         ☃.a(☃, ☃, 2);
         ☃.a(☃, ☃.b(b) ? 1003 : 1006, ☃, 0);
         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!☃.D) {
         cj ☃ = ☃.a(☃.b(a).d());
         if (!c(☃.p(☃).c())) {
            ☃.g(☃);
            this.b(☃, ☃, ☃, 0);
         } else {
            boolean ☃x = ☃.z(☃);
            if (☃x || ☃.i()) {
               boolean ☃xx = ☃.b(b);
               if (☃xx != ☃x) {
                  ☃.a(☃, ☃.a(b, ☃x), 2);
                  ☃.a(null, ☃x ? 1003 : 1006, ☃, 0);
               }
            }
         }
      }
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      this.a(☃, ☃);
      return super.a(☃, ☃, ☃, ☃);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz ☃ = this.Q();
      if (☃.k().c()) {
         ☃ = ☃.a(a, ☃).a(b, false);
         ☃ = ☃.a(N, ☃ > 0.5F ? akh.a.a : akh.a.b);
      }

      return ☃;
   }

   @Override
   public boolean b(adm var1, cj var2, cq var3) {
      return !☃.k().b() && c(☃.p(☃.a(☃.d())).c());
   }

   protected static cq b(int var0) {
      switch (☃ & 3) {
         case 0:
            return cq.c;
         case 1:
            return cq.d;
         case 2:
            return cq.e;
         case 3:
         default:
            return cq.f;
      }
   }

   protected static int a(cq var0) {
      switch (☃) {
         case c:
            return 0;
         case d:
            return 1;
         case e:
            return 2;
         case f:
         default:
            return 3;
      }
   }

   private static boolean c(afh var0) {
      return ☃.J.k() && ☃.d() || ☃ == afi.aX || ☃ instanceof ahh || ☃ instanceof aju;
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, b(☃)).a(b, (☃ & 4) != 0).a(N, (☃ & 8) == 0 ? akh.a.b : akh.a.a);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= a(☃.b(a));
      if (☃.b(b)) {
         ☃ |= 4;
      }

      if (☃.b(N) == akh.a.a) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N);
   }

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
