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
      return a(☃, ☃, ☃.d());
   }

   @Override
   public boolean d(adm var1, cj var2) {
      for (cq ☃ : cq.values()) {
         if (a(☃, ☃, ☃)) {
            return true;
         }
      }

      return false;
   }

   protected static boolean a(adm var0, cj var1, cq var2) {
      return afn.a(☃, ☃, ☃);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz ☃ = this.Q().a(b, false);
      if (a(☃, ☃, ☃.d())) {
         return ☃.a(a, ahu.a.a(☃, ☃.aP()));
      } else {
         for (cq ☃x : cq.c.a) {
            if (☃x != ☃ && a(☃, ☃, ☃x.d())) {
               return ☃.a(a, ahu.a.a(☃x, ☃.aP()));
            }
         }

         return adm.a(☃, ☃.b()) ? ☃.a(a, ahu.a.a(cq.b, ☃.aP())) : ☃;
      }
   }

   public static int a(cq var0) {
      switch (☃) {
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
      if (this.e(☃, ☃, ☃) && !a(☃, ☃, ☃.b(a).c().d())) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
      }
   }

   private boolean e(adm var1, cj var2, alz var3) {
      if (this.d(☃, ☃)) {
         return true;
      } else {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
         return false;
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      float ☃ = 0.1875F;
      switch ((ahu.a)☃.p(☃).b(a)) {
         case b:
            this.a(0.0F, 0.2F, 0.5F - ☃, ☃ * 2.0F, 0.8F, 0.5F + ☃);
            break;
         case c:
            this.a(1.0F - ☃ * 2.0F, 0.2F, 0.5F - ☃, 1.0F, 0.8F, 0.5F + ☃);
            break;
         case d:
            this.a(0.5F - ☃, 0.2F, 0.0F, 0.5F + ☃, 0.8F, ☃ * 2.0F);
            break;
         case e:
            this.a(0.5F - ☃, 0.2F, 1.0F - ☃ * 2.0F, 0.5F + ☃, 0.8F, 1.0F);
            break;
         case f:
         case g:
            ☃ = 0.25F;
            this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, 0.6F, 0.5F + ☃);
            break;
         case a:
         case h:
            ☃ = 0.25F;
            this.a(0.5F - ☃, 0.4F, 0.5F - ☃, 0.5F + ☃, 1.0F, 0.5F + ☃);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         ☃ = ☃.a(b);
         ☃.a(☃, ☃, 3);
         ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "random.click", 0.3F, ☃.b(b) ? 0.6F : 0.5F);
         ☃.c(☃, this);
         cq ☃ = ☃.b(a).c();
         ☃.c(☃.a(☃.d()), this);
         return true;
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (☃.b(b)) {
         ☃.c(☃, this);
         cq ☃ = ☃.b(a).c();
         ☃.c(☃.a(☃.d()), this);
      }

      super.b(☃, ☃, ☃);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return ☃.b(b) ? 15 : 0;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      if (!☃.b(b)) {
         return 0;
      } else {
         return ☃.b(a).c() == ☃ ? 15 : 0;
      }
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ahu.a.a(☃ & 7)).a(b, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(a).a();
      if (☃.b(b)) {
         ☃ |= 8;
      }

      return ☃;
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
         this.j = ☃;
         this.k = ☃;
         this.l = ☃;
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
         if (☃ < 0 || ☃ >= i.length) {
            ☃ = 0;
         }

         return i[☃];
      }

      public static ahu.a a(cq var0, cq var1) {
         switch (☃) {
            case a:
               switch (☃.k()) {
                  case a:
                     return a;
                  case c:
                     return h;
                  default:
                     throw new IllegalArgumentException("Invalid entityFacing " + ☃ + " for facing " + ☃);
               }
            case b:
               switch (☃.k()) {
                  case a:
                     return g;
                  case c:
                     return f;
                  default:
                     throw new IllegalArgumentException("Invalid entityFacing " + ☃ + " for facing " + ☃);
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
               throw new IllegalArgumentException("Invalid facing: " + ☃);
         }
      }

      @Override
      public String l() {
         return this.k;
      }

      static {
         for (ahu.a ☃ : values()) {
            i[☃.a()] = ☃;
         }
      }
   }
}
