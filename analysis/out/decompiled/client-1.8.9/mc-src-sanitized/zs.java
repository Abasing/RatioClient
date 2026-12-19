public class zs extends zw {
   public final int a = 32;
   private final int b;
   private final float c;
   private final boolean d;
   private boolean k;
   private int l;
   private int m;
   private int n;
   private float o;

   public zs(int var1, float var2, boolean var3) {
      this.b = snowman;
      this.d = snowman;
      this.c = snowman;
      this.a(yz.h);
   }

   public zs(int var1, boolean var2) {
      this(snowman, 0.6F, snowman);
   }

   @Override
   public zx b(zx var1, adm var2, wn var3) {
      snowman.b--;
      snowman.cl().a(this, snowman);
      snowman.a((pk)snowman, "random.burp", 0.5F, snowman.s.nextFloat() * 0.1F + 0.9F);
      this.c(snowman, snowman, snowman);
      snowman.b(na.ad[zw.b(this)]);
      return snowman;
   }

   protected void c(zx var1, adm var2, wn var3) {
      if (!snowman.D && this.l > 0 && snowman.s.nextFloat() < this.o) {
         snowman.c(new pf(this.l, this.m * 20, this.n));
      }
   }

   @Override
   public int d(zx var1) {
      return 32;
   }

   @Override
   public aba e(zx var1) {
      return aba.b;
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (snowman.j(this.k)) {
         snowman.a(snowman, this.d(snowman));
      }

      return snowman;
   }

   public int h(zx var1) {
      return this.b;
   }

   public float i(zx var1) {
      return this.c;
   }

   public boolean g() {
      return this.d;
   }

   public zs a(int var1, int var2, int var3, float var4) {
      this.l = snowman;
      this.m = snowman;
      this.n = snowman;
      this.o = snowman;
      return this;
   }

   public zs h() {
      this.k = true;
      return this;
   }
}
