import java.util.List;
import java.util.Random;

public abstract class akb extends ahh {
   public static final amk b = amk.a("seamless");
   public static final amm<akb.a> N = amm.a("variant", akb.a.class);

   public akb() {
      super(arm.e);
      alz ☃ = this.M.b();
      if (this.l()) {
         ☃ = ☃.a(b, false);
      } else {
         ☃ = ☃.a(a, ahh.a.b);
      }

      this.j(☃.a(N, akb.a.a));
      this.a(yz.b);
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.U);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.U);
   }

   @Override
   public String b(int var1) {
      return super.a() + "." + akb.a.a(☃).d();
   }

   @Override
   public amo<?> n() {
      return N;
   }

   @Override
   public Object a(zx var1) {
      return akb.a.a(☃.i() & 7);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      if (☃ != zw.a(afi.T)) {
         for (akb.a ☃ : akb.a.values()) {
            if (☃ != akb.a.c) {
               ☃.add(new zx(☃, 1, ☃.a()));
            }
         }
      }
   }

   @Override
   public alz a(int var1) {
      alz ☃ = this.Q().a(N, akb.a.a(☃ & 7));
      if (this.l()) {
         ☃ = ☃.a(b, (☃ & 8) != 0);
      } else {
         ☃ = ☃.a(a, (☃ & 8) == 0 ? ahh.a.b : ahh.a.a);
      }

      return ☃;
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(N).a();
      if (this.l()) {
         if (☃.b(b)) {
            ☃ |= 8;
         }
      } else if (☃.b(a) == ahh.a.a) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return this.l() ? new ama(this, b, N) : new ama(this, a, N);
   }

   @Override
   public int a(alz var1) {
      return ☃.b(N).a();
   }

   @Override
   public arn g(alz var1) {
      return ☃.b(N).c();
   }

   public static enum a implements nw {
      a(0, arn.m, "stone"),
      b(1, arn.d, "sandstone", "sand"),
      c(2, arn.o, "wood_old", "wood"),
      d(3, arn.m, "cobblestone", "cobble"),
      e(4, arn.D, "brick"),
      f(5, arn.m, "stone_brick", "smoothStoneBrick"),
      g(6, arn.K, "nether_brick", "netherBrick"),
      h(7, arn.p, "quartz");

      private static final akb.a[] i = new akb.a[values().length];
      private final int j;
      private final arn k;
      private final String l;
      private final String m;

      private a(int var3, arn var4, String var5) {
         this(☃, ☃, ☃, ☃);
      }

      private a(int var3, arn var4, String var5, String var6) {
         this.j = ☃;
         this.k = ☃;
         this.l = ☃;
         this.m = ☃;
      }

      public int a() {
         return this.j;
      }

      public arn c() {
         return this.k;
      }

      @Override
      public String toString() {
         return this.l;
      }

      public static akb.a a(int var0) {
         if (☃ < 0 || ☃ >= i.length) {
            ☃ = 0;
         }

         return i[☃];
      }

      @Override
      public String l() {
         return this.l;
      }

      public String d() {
         return this.m;
      }

      static {
         for (akb.a ☃ : values()) {
            i[☃.a()] = ☃;
         }
      }
   }
}
