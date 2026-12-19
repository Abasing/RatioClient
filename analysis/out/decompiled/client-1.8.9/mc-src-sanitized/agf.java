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
      return snowman.b(a).d();
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (snowman.b(a) == agf.a.c) {
         afh snowman = snowman.p(snowman.a()).c();
         snowman = snowman.a(b, snowman == afi.aJ || snowman == afi.aH);
      }

      return snowman;
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(this, 1, agf.a.a.a()));
      snowman.add(new zx(this, 1, agf.a.b.a()));
      snowman.add(new zx(this, 1, agf.a.c.a()));
   }

   @Override
   public int j(adm var1, cj var2) {
      alz snowman = snowman.p(snowman);
      return snowman.c() != this ? 0 : snowman.b(a).a();
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, agf.a.a(snowman));
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }

   @Override
   public int a(alz var1) {
      agf.a snowman = snowman.b(a);
      if (snowman == agf.a.c) {
         snowman = agf.a.a;
      }

      return snowman.a();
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
         this(snowman, snowman, snowman, snowman);
      }

      private a(int var3, String var4, String var5, arn var6) {
         this.e = snowman;
         this.f = snowman;
         this.g = snowman;
         this.h = snowman;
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
         if (snowman < 0 || snowman >= d.length) {
            snowman = 0;
         }

         return d[snowman];
      }

      @Override
      public String l() {
         return this.f;
      }

      static {
         for (agf.a snowman : values()) {
            d[snowman.a()] = snowman;
         }
      }
   }
}
