import java.util.List;
import java.util.Random;

public class akc extends afm implements afj {
   public static final amm<akc.a> a = amm.a("type", akc.a.class);

   protected akc() {
      super(arm.l);
      this.j(this.M.b().a(a, akc.a.a));
      float snowman = 0.4F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, 0.8F, 0.5F + snowman);
   }

   @Override
   public int H() {
      return adl.a(0.5, 1.0);
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      return this.c(snowman.p(snowman.b()).c());
   }

   @Override
   public boolean a(adm var1, cj var2) {
      return true;
   }

   @Override
   public int h(alz var1) {
      if (snowman.c() != this) {
         return super.h(snowman);
      } else {
         akc.a snowman = snowman.b(a);
         return snowman == akc.a.a ? 16777215 : adl.a(0.5, 1.0);
      }
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return snowman.b(snowman).b(snowman);
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return snowman.nextInt(8) == 0 ? zy.N : null;
   }

   @Override
   public int a(int var1, Random var2) {
      return 1 + snowman.nextInt(snowman * 2 + 1);
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (!snowman.D && snowman.bZ() != null && snowman.bZ().b() == zy.be) {
         snowman.b(na.ab[afh.a(this)]);
         a(snowman, snowman, new zx(afi.H, 1, snowman.b(a).a()));
      } else {
         super.a(snowman, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public int j(adm var1, cj var2) {
      alz snowman = snowman.p(snowman);
      return snowman.c().c(snowman);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (int snowman = 1; snowman < 3; snowman++) {
         snowman.add(new zx(snowman, 1, snowman));
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return snowman.b(a) != akc.a.a;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      agi.b snowman = agi.b.c;
      if (snowman.b(a) == akc.a.c) {
         snowman = agi.b.d;
      }

      if (afi.cF.d(snowman, snowman)) {
         afi.cF.a(snowman, snowman, snowman, 2);
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, akc.a.a(snowman));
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
   public afh.a R() {
      return afh.a.c;
   }

   public static enum a implements nw {
      a(0, "dead_bush"),
      b(1, "tall_grass"),
      c(2, "fern");

      private static final akc.a[] d = new akc.a[values().length];
      private final int e;
      private final String f;

      private a(int var3, String var4) {
         this.e = snowman;
         this.f = snowman;
      }

      public int a() {
         return this.e;
      }

      @Override
      public String toString() {
         return this.f;
      }

      public static akc.a a(int var0) {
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
         for (akc.a snowman : values()) {
            d[snowman.a()] = snowman;
         }
      }
   }
}
