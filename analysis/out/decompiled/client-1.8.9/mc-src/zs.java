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
      this.b = ☃;
      this.d = ☃;
      this.c = ☃;
      this.a(yz.h);
   }

   public zs(int var1, boolean var2) {
      this(☃, 0.6F, ☃);
   }

   @Override
   public zx b(zx var1, adm var2, wn var3) {
      ☃.b--;
      ☃.cl().a(this, ☃);
      ☃.a((pk)☃, "random.burp", 0.5F, ☃.s.nextFloat() * 0.1F + 0.9F);
      this.c(☃, ☃, ☃);
      ☃.b(na.ad[zw.b(this)]);
      return ☃;
   }

   protected void c(zx var1, adm var2, wn var3) {
      if (!☃.D && this.l > 0 && ☃.s.nextFloat() < this.o) {
         ☃.c(new pf(this.l, this.m * 20, this.n));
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
      if (☃.j(this.k)) {
         ☃.a(☃, this.d(☃));
      }

      return ☃;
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
      this.l = ☃;
      this.m = ☃;
      this.n = ☃;
      this.o = ☃;
      return this;
   }

   public zs h() {
      this.k = true;
      return this;
   }
}
