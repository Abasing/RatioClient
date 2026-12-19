public class mq extends mw {
   public final int a;
   public final int b;
   public final mq c;
   private final String k;
   private ms l;
   public final zx d;
   private boolean m;

   public mq(String var1, String var2, int var3, int var4, zw var5, mq var6) {
      this(☃, ☃, ☃, ☃, new zx(☃), ☃);
   }

   public mq(String var1, String var2, int var3, int var4, afh var5, mq var6) {
      this(☃, ☃, ☃, ☃, new zx(☃), ☃);
   }

   public mq(String var1, String var2, int var3, int var4, zx var5, mq var6) {
      super(☃, new fb("achievement." + ☃));
      this.d = ☃;
      this.k = "achievement." + ☃ + ".desc";
      this.a = ☃;
      this.b = ☃;
      if (☃ < mr.a) {
         a = ☃;
      }

      if (☃ < mr.b) {
         b = ☃;
      }

      if (☃ > mr.c) {
         mr.c = ☃;
      }

      if (☃ > mr.d) {
         mr.d = ☃;
      }

      this.c = ☃;
   }

   public mq a() {
      this.f = true;
      return this;
   }

   public mq b() {
      this.m = true;
      return this;
   }

   public mq c() {
      super.h();
      mr.e.add(this);
      return this;
   }

   @Override
   public boolean d() {
      return true;
   }

   @Override
   public eu e() {
      eu ☃ = super.e();
      ☃.b().a(this.g() ? a.f : a.k);
      return ☃;
   }

   public mq a(Class<? extends mz> var1) {
      return (mq)super.b(☃);
   }

   public String f() {
      return this.l != null ? this.l.a(di.a(this.k)) : di.a(this.k);
   }

   public mq a(ms var1) {
      this.l = ☃;
      return this;
   }

   public boolean g() {
      return this.m;
   }
}
