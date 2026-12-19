import java.util.List;

public class ajz extends afh {
   public static final amm<ajz.a> a = amm.a("variant", ajz.a.class);
   public static final int b = ajz.a.a.a();
   public static final int N = ajz.a.b.a();
   public static final int O = ajz.a.c.a();
   public static final int P = ajz.a.d.a();

   public ajz() {
      super(arm.e);
      this.j(this.M.b().a(a, ajz.a.a));
      this.a(yz.b);
   }

   @Override
   public int a(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (ajz.a snowman : ajz.a.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ajz.a.a(snowman));
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   public static enum a implements nw {
      a(0, "stonebrick", "default"),
      b(1, "mossy_stonebrick", "mossy"),
      c(2, "cracked_stonebrick", "cracked"),
      d(3, "chiseled_stonebrick", "chiseled");

      private static final ajz.a[] e = new ajz.a[values().length];
      private final int f;
      private final String g;
      private final String h;

      private a(int var3, String var4, String var5) {
         this.f = snowman;
         this.g = snowman;
         this.h = snowman;
      }

      public int a() {
         return this.f;
      }

      @Override
      public String toString() {
         return this.g;
      }

      public static ajz.a a(int var0) {
         if (snowman < 0 || snowman >= e.length) {
            snowman = 0;
         }

         return e[snowman];
      }

      @Override
      public String l() {
         return this.g;
      }

      public String c() {
         return this.h;
      }

      static {
         for (ajz.a snowman : values()) {
            e[snowman.a()] = snowman;
         }
      }
   }
}
