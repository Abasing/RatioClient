import java.util.List;

public class agf extends afh {
   public static final amm<agf.a> a = amm.a("variant", agf.a.class);
   public static final amk b = amk.a("snowy");

   protected agf() {
      super(arm.c);
      this.j(this.M.b().a(a, agf.a.a).a(b, false));
      this.a(yz.b);
   }

   @Override
   public arn g(alz var1) {
      return ☃.b(a).d();
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (☃.b(a) == agf.a.c) {
         afh ☃ = ☃.p(☃.a()).c();
         ☃ = ☃.a(b, ☃ == afi.aJ || ☃ == afi.aH);
      }

      return ☃;
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      ☃.add(new zx(this, 1, agf.a.a.a()));
      ☃.add(new zx(this, 1, agf.a.b.a()));
      ☃.add(new zx(this, 1, agf.a.c.a()));
   }

   @Override
   public int j(adm var1, cj var2) {
      alz ☃ = ☃.p(☃);
      return ☃.c() != this ? 0 : ☃.b(a).a();
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, agf.a.a(☃));
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }

   @Override
   public int a(alz var1) {
      agf.a ☃ = ☃.b(a);
      if (☃ == agf.a.c) {
         ☃ = agf.a.a;
      }

      return ☃.a();
   }

   public static enum a implements nw {
      a(0, "dirt", "default", arn.l),
      b(1, "coarse_dirt", "coarse", arn.l),
      c(2, "podzol", arn.J);

      private static final agf.a[] d = new agf.a[values().length];
      private final int e;
      private final String f;
      private final String g;
      private final arn h;

      private a(int var3, String var4, arn var5) {
         this(☃, ☃, ☃, ☃);
      }

      private a(int var3, String var4, String var5, arn var6) {
         this.e = ☃;
         this.f = ☃;
         this.g = ☃;
         this.h = ☃;
      }

      public int a() {
         return this.e;
      }

      public String c() {
         return this.g;
      }

      public arn d() {
         return this.h;
      }

      @Override
      public String toString() {
         return this.f;
      }

      public static agf.a a(int var0) {
         if (☃ < 0 || ☃ >= d.length) {
            ☃ = 0;
         }

         return d[☃];
      }

      @Override
      public String l() {
         return this.f;
      }

      static {
         for (agf.a ☃ : values()) {
            d[☃.a()] = ☃;
         }
      }
   }
}
