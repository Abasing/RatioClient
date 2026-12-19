import java.util.List;

public class aez extends agr {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amn b = amn.a("damage", 0, 2);

   protected aez() {
      super(arm.g);
      this.j(this.M.b().a(a, cq.c).a(b, 0));
      this.e(0);
      this.a(yz.c);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      cq snowman = snowman.aP().e();
      return super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman).a(a, snowman).a(b, snowman >> 2);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (!snowman.D) {
         snowman.a(new aez.a(snowman, snowman));
      }

      return true;
   }

   @Override
   public int a(alz var1) {
      return snowman.b(b);
   }

   @Override
   public void a(adq var1, cj var2) {
      cq snowman = snowman.p(snowman).b(a);
      if (snowman.k() == cq.a.a) {
         this.a(0.0F, 0.0F, 0.125F, 1.0F, 1.0F, 0.875F);
      } else {
         this.a(0.125F, 0.0F, 0.0F, 0.875F, 1.0F, 1.0F);
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, 0));
      snowman.add(new zx(snowman, 1, 1));
      snowman.add(new zx(snowman, 1, 2));
   }

   @Override
   protected void a(uy var1) {
      snowman.a(true);
   }

   @Override
   public void a_(adm var1, cj var2) {
      snowman.b(1022, snowman, 0);
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return true;
   }

   @Override
   public alz b(alz var1) {
      return this.Q().a(a, cq.d);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, cq.b(snowman & 3)).a(b, (snowman & 15) >> 2);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).b();
      return snowman | snowman.b(b) << 2;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }

   public static class a implements ol {
      private final adm a;
      private final cj b;

      public a(adm var1, cj var2) {
         this.a = snowman;
         this.b = snowman;
      }

      @Override
      public String e_() {
         return "anvil";
      }

      @Override
      public boolean l_() {
         return false;
      }

      @Override
      public eu f_() {
         return new fb(afi.cf.a() + ".name");
      }

      @Override
      public xi a(wm var1, wn var2) {
         return new xk(snowman, this.a, this.b, snowman);
      }

      @Override
      public String k() {
         return "minecraft:anvil";
      }
   }
}
