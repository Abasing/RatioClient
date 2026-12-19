import java.util.List;
import java.util.Random;

public abstract class aih extends ahh {
   public static final amk b = amk.a("seamless");
   public static final amm<aih.a> N = amm.a("variant", aih.a.class);

   public aih() {
      super(arm.e);
      alz ☃ = this.M.b();
      if (this.l()) {
         ☃ = ☃.a(b, false);
      } else {
         ☃ = ☃.a(a, ahh.a.b);
      }

      this.j(☃.a(N, aih.a.a));
      this.a(yz.b);
   }

   @Override
   public String f() {
      return di.a(this.a() + ".red_sandstone.name");
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.cP);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.cP);
   }

   @Override
   public String b(int var1) {
      return super.a() + "." + aih.a.a(☃).d();
   }

   @Override
   public amo<?> n() {
      return N;
   }

   @Override
   public Object a(zx var1) {
      return aih.a.a(☃.i() & 7);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      if (☃ != zw.a(afi.cO)) {
         for (aih.a ☃ : aih.a.values()) {
            ☃.add(new zx(☃, 1, ☃.a()));
         }
      }
   }

   @Override
   public alz a(int var1) {
      alz ☃ = this.Q().a(N, aih.a.a(☃ & 7));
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
   public arn g(alz var1) {
      return ☃.b(N).c();
   }

   @Override
   public int a(alz var1) {
      return ☃.b(N).a();
   }

   public static enum a implements nw {
      a(0, "red_sandstone", ajh.a.b.c());

      private static final aih.a[] b = new aih.a[values().length];
      private final int c;
      private final String d;
      private final arn e;

      private a(int var3, String var4, arn var5) {
         this.c = ☃;
         this.d = ☃;
         this.e = ☃;
      }

      public int a() {
         return this.c;
      }

      public arn c() {
         return this.e;
      }

      @Override
      public String toString() {
         return this.d;
      }

      public static aih.a a(int var0) {
         if (☃ < 0 || ☃ >= b.length) {
            ☃ = 0;
         }

         return b[☃];
      }

      @Override
      public String l() {
         return this.d;
      }

      public String d() {
         return this.d;
      }

      static {
         for (aih.a ☃ : values()) {
            b[☃.a()] = ☃;
         }
      }
   }
}
