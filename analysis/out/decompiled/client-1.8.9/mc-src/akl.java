import java.util.List;

public class akl extends afh {
   public static final amk a = amk.a("up");
   public static final amk b = amk.a("north");
   public static final amk N = amk.a("east");
   public static final amk O = amk.a("south");
   public static final amk P = amk.a("west");
   public static final amm<akl.a> Q = amm.a("variant", akl.a.class);

   public akl(afh var1) {
      super(☃.J);
      this.j(this.M.b().a(a, false).a(b, false).a(N, false).a(O, false).a(P, false).a(Q, akl.a.a));
      this.c(☃.w);
      this.b(☃.x / 3.0F);
      this.a(☃.H);
      this.a(yz.b);
   }

   @Override
   public String f() {
      return di.a(this.a() + "." + akl.a.a.c() + ".name");
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean b(adq var1, cj var2) {
      return false;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public void a(adq var1, cj var2) {
      boolean ☃ = this.e(☃, ☃.c());
      boolean ☃x = this.e(☃, ☃.d());
      boolean ☃xx = this.e(☃, ☃.e());
      boolean ☃xxx = this.e(☃, ☃.f());
      float ☃xxxx = 0.25F;
      float ☃xxxxx = 0.75F;
      float ☃xxxxxx = 0.25F;
      float ☃xxxxxxx = 0.75F;
      float ☃xxxxxxxx = 1.0F;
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

      if (☃ && ☃x && !☃xx && !☃xxx) {
         ☃xxxxxxxx = 0.8125F;
         ☃xxxx = 0.3125F;
         ☃xxxxx = 0.6875F;
      } else if (!☃ && !☃x && ☃xx && ☃xxx) {
         ☃xxxxxxxx = 0.8125F;
         ☃xxxxxx = 0.3125F;
         ☃xxxxxxx = 0.6875F;
      }

      this.a(☃xxxx, 0.0F, ☃xxxxxx, ☃xxxxx, ☃xxxxxxxx, ☃xxxxxxx);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(☃, ☃);
      this.F = 1.5;
      return super.a(☃, ☃, ☃);
   }

   public boolean e(adq var1, cj var2) {
      afh ☃ = ☃.p(☃).c();
      if (☃ == afi.cv) {
         return false;
      } else if (☃ == this || ☃ instanceof agu) {
         return true;
      } else {
         return ☃.J.k() && ☃.d() ? ☃.J != arm.C : false;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (akl.a ☃ : akl.a.values()) {
         ☃.add(new zx(☃, 1, ☃.a()));
      }
   }

   @Override
   public int a(alz var1) {
      return ☃.b(Q).a();
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return ☃ == cq.a ? super.a(☃, ☃, ☃) : true;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(Q, akl.a.a(☃));
   }

   @Override
   public int c(alz var1) {
      return ☃.b(Q).a();
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return ☃.a(a, !☃.d(☃.a())).a(b, this.e(☃, ☃.c())).a(N, this.e(☃, ☃.f())).a(O, this.e(☃, ☃.d())).a(P, this.e(☃, ☃.e()));
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N, P, O, Q);
   }

   public static enum a implements nw {
      a(0, "cobblestone", "normal"),
      b(1, "mossy_cobblestone", "mossy");

      private static final akl.a[] c = new akl.a[values().length];
      private final int d;
      private final String e;
      private String f;

      private a(int var3, String var4, String var5) {
         this.d = ☃;
         this.e = ☃;
         this.f = ☃;
      }

      public int a() {
         return this.d;
      }

      @Override
      public String toString() {
         return this.e;
      }

      public static akl.a a(int var0) {
         if (☃ < 0 || ☃ >= c.length) {
            ☃ = 0;
         }

         return c[☃];
      }

      @Override
      public String l() {
         return this.e;
      }

      public String c() {
         return this.f;
      }

      static {
         for (akl.a ☃ : values()) {
            c[☃.a()] = ☃;
         }
      }
   }
}
