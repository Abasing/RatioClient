public class akh extends afh {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amk b = amk.a("open");
   public static final amm<akh.a> N = amm.a("half", akh.a.class);

   protected akh(arm var1) {
      super(snowman);
      this.j(this.M.b().a(a, cq.c).a(b, false).a(N, akh.a.b));
      float snowman = 0.5F;
      float snowmanx = 1.0F;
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
      return !snowman.p(snowman).b(b);
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a(snowman, snowman);
      return super.b(snowman, snowman);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(snowman, snowman);
      return super.a(snowman, snowman, snowman);
   }

   @Override
   public void a(adq var1, cj var2) {
      this.d(snowman.p(snowman));
   }

   @Override
   public void j() {
      float snowman = 0.1875F;
      this.a(0.0F, 0.40625F, 0.0F, 1.0F, 0.59375F, 1.0F);
   }

   public void d(alz var1) {
      if (snowman.c() == this) {
         boolean snowman = snowman.b(N) == akh.a.a;
         Boolean snowmanx = snowman.b(b);
         cq snowmanxx = snowman.b(a);
         float snowmanxxx = 0.1875F;
         if (snowman) {
            this.a(0.0F, 0.8125F, 0.0F, 1.0F, 1.0F, 1.0F);
         } else {
            this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.1875F, 1.0F);
         }

         if (snowmanx) {
            if (snowmanxx == cq.c) {
               this.a(0.0F, 0.0F, 0.8125F, 1.0F, 1.0F, 1.0F);
            }

            if (snowmanxx == cq.d) {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.1875F);
            }

            if (snowmanxx == cq.e) {
               this.a(0.8125F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            }

            if (snowmanxx == cq.f) {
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
         snowman = snowman.a(b);
         snowman.a(snowman, snowman, 2);
         snowman.a(snowman, snowman.b(b) ? 1003 : 1006, snowman, 0);
         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!snowman.D) {
         cj snowman = snowman.a(snowman.b(a).d());
         if (!c(snowman.p(snowman).c())) {
            snowman.g(snowman);
            this.b(snowman, snowman, snowman, 0);
         } else {
            boolean snowmanx = snowman.z(snowman);
            if (snowmanx || snowman.i()) {
               boolean snowmanxx = snowman.b(b);
               if (snowmanxx != snowmanx) {
                  snowman.a(snowman, snowman.a(b, snowmanx), 2);
                  snowman.a(null, snowmanx ? 1003 : 1006, snowman, 0);
               }
            }
         }
      }
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      this.a(snowman, snowman);
      return super.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz snowman = this.Q();
      if (snowman.k().c()) {
         snowman = snowman.a(a, snowman).a(b, false);
         snowman = snowman.a(N, snowman > 0.5F ? akh.a.a : akh.a.b);
      }

      return snowman;
   }

   @Override
   public boolean b(adm var1, cj var2, cq var3) {
      return !snowman.k().b() && c(snowman.p(snowman.a(snowman.d())).c());
   }

   protected static cq b(int var0) {
      switch (snowman & 3) {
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
      switch (snowman) {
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
      return snowman.J.k() && snowman.d() || snowman == afi.aX || snowman instanceof ahh || snowman instanceof aju;
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, b(snowman)).a(b, (snowman & 4) != 0).a(N, (snowman & 8) == 0 ? akh.a.b : akh.a.a);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= a(snowman.b(a));
      if (snowman.b(b)) {
         snowman |= 4;
      }

      if (snowman.b(N) == akh.a.a) {
         snowman |= 8;
      }

      return snowman;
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
