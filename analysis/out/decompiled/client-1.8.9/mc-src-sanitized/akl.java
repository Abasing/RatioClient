import java.util.List;

public class akl extends afh {
   public static final amk a = amk.a("up");
   public static final amk b = amk.a("north");
   public static final amk N = amk.a("east");
   public static final amk O = amk.a("south");
   public static final amk P = amk.a("west");
   public static final amm<akl.a> Q = amm.a("variant", akl.a.class);

   public akl(afh var1) {
      super(snowman.J);
      this.j(this.M.b().a(a, false).a(b, false).a(N, false).a(O, false).a(P, false).a(Q, akl.a.a));
      this.c(snowman.w);
      this.b(snowman.x / 3.0F);
      this.a(snowman.H);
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
      boolean snowman = this.e(snowman, snowman.c());
      boolean snowmanx = this.e(snowman, snowman.d());
      boolean snowmanxx = this.e(snowman, snowman.e());
      boolean snowmanxxx = this.e(snowman, snowman.f());
      float snowmanxxxx = 0.25F;
      float snowmanxxxxx = 0.75F;
      float snowmanxxxxxx = 0.25F;
      float snowmanxxxxxxx = 0.75F;
      float snowmanxxxxxxxx = 1.0F;
      if (snowman) {
         snowmanxxxxxx = 0.0F;
      }

      if (snowmanx) {
         snowmanxxxxxxx = 1.0F;
      }

      if (snowmanxx) {
         snowmanxxxx = 0.0F;
      }

      if (snowmanxxx) {
         snowmanxxxxx = 1.0F;
      }

      if (snowman && snowmanx && !snowmanxx && !snowmanxxx) {
         snowmanxxxxxxxx = 0.8125F;
         snowmanxxxx = 0.3125F;
         snowmanxxxxx = 0.6875F;
      } else if (!snowman && !snowmanx && snowmanxx && snowmanxxx) {
         snowmanxxxxxxxx = 0.8125F;
         snowmanxxxxxx = 0.3125F;
         snowmanxxxxxxx = 0.6875F;
      }

      this.a(snowmanxxxx, 0.0F, snowmanxxxxxx, snowmanxxxxx, snowmanxxxxxxxx, snowmanxxxxxxx);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(snowman, snowman);
      this.F = 1.5;
      return super.a(snowman, snowman, snowman);
   }

   public boolean e(adq var1, cj var2) {
      afh snowman = snowman.p(snowman).c();
      if (snowman == afi.cv) {
         return false;
      } else if (snowman == this || snowman instanceof agu) {
         return true;
      } else {
         return snowman.J.k() && snowman.d() ? snowman.J != arm.C : false;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (akl.a snowman : akl.a.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public int a(alz var1) {
      return snowman.b(Q).a();
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return snowman == cq.a ? super.a(snowman, snowman, snowman) : true;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(Q, akl.a.a(snowman));
   }

   @Override
   public int c(alz var1) {
      return snowman.b(Q).a();
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return snowman.a(a, !snowman.d(snowman.a())).a(b, this.e(snowman, snowman.c())).a(N, this.e(snowman, snowman.f())).a(O, this.e(snowman, snowman.d())).a(P, this.e(snowman, snowman.e()));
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
         this.d = snowman;
         this.e = snowman;
         this.f = snowman;
      }

      public int a() {
         return this.d;
      }

      @Override
      public String toString() {
         return this.e;
      }

      public static akl.a a(int var0) {
         if (snowman < 0 || snowman >= c.length) {
            snowman = 0;
         }

         return c[snowman];
      }

      @Override
      public String l() {
         return this.e;
      }

      public String c() {
         return this.f;
      }

      static {
         for (akl.a snowman : values()) {
            c[snowman.a()] = snowman;
         }
      }
   }
}
