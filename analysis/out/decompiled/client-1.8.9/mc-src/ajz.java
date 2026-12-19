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
      return ☃.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (ajz.a ☃ : ajz.a.values()) {
         ☃.add(new zx(☃, 1, ☃.a()));
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ajz.a.a(☃));
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a).a();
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
         this.f = ☃;
         this.g = ☃;
         this.h = ☃;
      }

      public int a() {
         return this.f;
      }

      @Override
      public String toString() {
         return this.g;
      }

      public static ajz.a a(int var0) {
         if (☃ < 0 || ☃ >= e.length) {
            ☃ = 0;
         }

         return e[☃];
      }

      @Override
      public String l() {
         return this.g;
      }

      public String c() {
         return this.h;
      }

      static {
         for (ajz.a ☃ : values()) {
            e[☃.a()] = ☃;
         }
      }
   }
}
