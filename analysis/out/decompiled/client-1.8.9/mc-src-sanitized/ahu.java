public class ahu extends afh {
   public static final amm<ahu.a> a = amm.a("facing", ahu.a.class);
   public static final amk b = amk.a("powered");

   protected ahu() {
      super(arm.q);
      this.j(this.M.b().a(a, ahu.a.e).a(b, false));
      this.a(yz.d);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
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
   public boolean b(adm var1, cj var2, cq var3) {
      return a(snowman, snowman, snowman.d());
   }

   @Override
   public boolean d(adm var1, cj var2) {
      for (cq snowman : cq.values()) {
         if (a(snowman, snowman, snowman)) {
            return true;
         }
      }

      return false;
   }

   protected static boolean a(adm var0, cj var1, cq var2) {
      return afn.a(snowman, snowman, snowman);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz snowman = this.Q().a(b, false);
      if (a(snowman, snowman, snowman.d())) {
         return snowman.a(a, ahu.a.a(snowman, snowman.aP()));
      } else {
         for (cq snowmanx : cq.c.a) {
            if (snowmanx != snowman && a(snowman, snowman, snowmanx.d())) {
               return snowman.a(a, ahu.a.a(snowmanx, snowman.aP()));
            }
         }

         return adm.a(snowman, snowman.b()) ? snowman.a(a, ahu.a.a(cq.b, snowman.aP())) : snowman;
      }
   }

   public static int a(cq var0) {
      switch (snowman) {
         case a:
            return 0;
         case b:
            return 5;
         case c:
            return 4;
         case d:
            return 3;
         case e:
            return 2;
         case f:
            return 1;
         default:
            return -1;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (this.e(snowman, snowman, snowman) && !a(snowman, snowman, snowman.b(a).c().d())) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
      }
   }

   private boolean e(adm var1, cj var2, alz var3) {
      if (this.d(snowman, snowman)) {
         return true;
      } else {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
         return false;
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      float snowman = 0.1875F;
      switch ((ahu.a)snowman.p(snowman).b(a)) {
         case b:
            this.a(0.0F, 0.2F, 0.5F - snowman, snowman * 2.0F, 0.8F, 0.5F + snowman);
            break;
         case c:
            this.a(1.0F - snowman * 2.0F, 0.2F, 0.5F - snowman, 1.0F, 0.8F, 0.5F + snowman);
            break;
         case d:
            this.a(0.5F - snowman, 0.2F, 0.0F, 0.5F + snowman, 0.8F, snowman * 2.0F);
            break;
         case e:
            this.a(0.5F - snowman, 0.2F, 1.0F - snowman * 2.0F, 0.5F + snowman, 0.8F, 1.0F);
            break;
         case f:
         case g:
            snowman = 0.25F;
            this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, 0.6F, 0.5F + snowman);
            break;
         case a:
         case h:
            snowman = 0.25F;
            this.a(0.5F - snowman, 0.4F, 0.5F - snowman, 0.5F + snowman, 1.0F, 0.5F + snowman);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         snowman = snowman.a(b);
         snowman.a(snowman, snowman, 3);
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "random.click", 0.3F, snowman.b(b) ? 0.6F : 0.5F);
         snowman.c(snowman, this);
         cq snowman = snowman.b(a).c();
         snowman.c(snowman.a(snowman.d()), this);
         return true;
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (snowman.b(b)) {
         snowman.c(snowman, this);
         cq snowman = snowman.b(a).c();
         snowman.c(snowman.a(snowman.d()), this);
      }

      super.b(snowman, snowman, snowman);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return snowman.b(b) ? 15 : 0;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      if (!snowman.b(b)) {
         return 0;
      } else {
         return snowman.b(a).c() == snowman ? 15 : 0;
      }
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ahu.a.a(snowman & 7)).a(b, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).a();
      if (snowman.b(b)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }

   public static enum a implements nw {
      a(0, "down_x", cq.a),
      b(1, "east", cq.f),
      c(2, "west", cq.e),
      d(3, "south", cq.d),
      e(4, "north", cq.c),
      f(5, "up_z", cq.b),
      g(6, "up_x", cq.b),
      h(7, "down_z", cq.a);

      private static final ahu.a[] i = new ahu.a[values().length];
      private final int j;
      private final String k;
      private final cq l;

      private a(int var3, String var4, cq var5) {
         this.j = snowman;
         this.k = snowman;
         this.l = snowman;
      }

      public int a() {
         return this.j;
      }

      public cq c() {
         return this.l;
      }

      @Override
      public String toString() {
         return this.k;
      }

      public static ahu.a a(int var0) {
         if (snowman < 0 || snowman >= i.length) {
            snowman = 0;
         }

         return i[snowman];
      }

      public static ahu.a a(cq var0, cq var1) {
         switch (snowman) {
            case a:
               switch (snowman.k()) {
                  case a:
                     return a;
                  case c:
                     return h;
                  default:
                     throw new IllegalArgumentException("Invalid entityFacing " + snowman + " for facing " + snowman);
               }
            case b:
               switch (snowman.k()) {
                  case a:
                     return g;
                  case c:
                     return f;
                  default:
                     throw new IllegalArgumentException("Invalid entityFacing " + snowman + " for facing " + snowman);
               }
            case c:
               return e;
            case d:
               return d;
            case e:
               return c;
            case f:
               return b;
            default:
               throw new IllegalArgumentException("Invalid facing: " + snowman);
         }
      }

      @Override
      public String l() {
         return this.k;
      }

      static {
         for (ahu.a snowman : values()) {
            i[snowman.a()] = snowman;
         }
      }
   }
}
