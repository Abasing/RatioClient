public class mq extends mw {
   public final int a;
   public final int b;
   public final mq c;
   private final String k;
   private ms l;
   public final zx d;
   private boolean m;

   public mq(String var1, String var2, int var3, int var4, zw var5, mq var6) {
      this(snowman, snowman, snowman, snowman, new zx(snowman), snowman);
   }

   public mq(String var1, String var2, int var3, int var4, afh var5, mq var6) {
      this(snowman, snowman, snowman, snowman, new zx(snowman), snowman);
   }

   public mq(String var1, String var2, int var3, int var4, zx var5, mq var6) {
      super(snowman, new fb("achievement." + snowman));
      this.d = snowman;
      this.k = "achievement." + snowman + ".desc";
      this.a = snowman;
      this.b = snowman;
      if (snowman < mr.a) {
         a = snowman;
      }

      if (snowman < mr.b) {
         b = snowman;
      }

      if (snowman > mr.c) {
         mr.c = snowman;
      }

      if (snowman > mr.d) {
         mr.d = snowman;
      }

      this.c = snowman;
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
      eu snowman = super.e();
      snowman.b().a(this.g() ? a.f : a.k);
      return snowman;
   }

   public mq a(Class<? extends mz> var1) {
      return (mq)super.b(snowman);
   }

   public String f() {
      return this.l != null ? this.l.a(di.a(this.k)) : di.a(this.k);
   }

   public mq a(ms var1) {
      this.l = snowman;
      return this;
   }

   public boolean g() {
      return this.m;
   }
}
