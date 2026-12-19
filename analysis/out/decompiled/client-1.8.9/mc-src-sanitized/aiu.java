import java.util.List;

public class aiu extends afh {
   public static final amm<aiu.a> a = amm.a("variant", aiu.a.class);
   public static final int b = aiu.a.a.a();
   public static final int N = aiu.a.b.a();
   public static final int O = aiu.a.c.a();

   public aiu() {
      super(arm.e);
      this.j(this.M.b().a(a, aiu.a.a));
      this.a(yz.b);
   }

   @Override
   public String f() {
      return di.a(this.a() + "." + aiu.a.a.c() + ".name");
   }

   @Override
   public arn g(alz var1) {
      return snowman.b(a) == aiu.a.a ? arn.y : arn.G;
   }

   @Override
   public int a(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, aiu.a.a(snowman));
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, b));
      snowman.add(new zx(snowman, 1, N));
      snowman.add(new zx(snowman, 1, O));
   }

   public static enum a implements nw {
      a(0, "prismarine", "rough"),
      b(1, "prismarine_bricks", "bricks"),
      c(2, "dark_prismarine", "dark");

      private static final aiu.a[] d = new aiu.a[values().length];
      private final int e;
      private final String f;
      private final String g;

      private a(int var3, String var4, String var5) {
         this.e = snowman;
         this.f = snowman;
         this.g = snowman;
      }

      public int a() {
         return this.e;
      }

      @Override
      public String toString() {
         return this.f;
      }

      public static aiu.a a(int var0) {
         if (snowman < 0 || snowman >= d.length) {
            snowman = 0;
         }

         return d[snowman];
      }

      @Override
      public String l() {
         return this.f;
      }

      public String c() {
         return this.g;
      }

      static {
         for (aiu.a snowman : values()) {
            d[snowman.a()] = snowman;
         }
      }
   }
}
