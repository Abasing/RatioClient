public class azj implements awd.a {
   private final azh c;
   protected final ave a;
   protected final bpq.a b;
   private long d = 0L;

   protected azj(azh var1, bpq.a var2) {
      this.c = snowman;
      this.b = snowman;
      this.a = ave.A();
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      this.a.k.a(bnq.a("lanServer.title"), snowman + 32 + 3, snowman + 1, 16777215);
      this.a.k.a(this.b.a(), snowman + 32 + 3, snowman + 12, 8421504);
      if (this.a.t.x) {
         this.a.k.a(bnq.a("selectServer.hiddenAddress"), snowman + 32 + 3, snowman + 12 + 11, 3158064);
      } else {
         this.a.k.a(this.b.b(), snowman + 32 + 3, snowman + 12 + 11, 3158064);
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.c.b(snowman);
      if (ave.J() - this.d < 250L) {
         this.c.f();
      }

      this.d = ave.J();
      return false;
   }

   @Override
   public void a(int var1, int var2, int var3) {
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   public bpq.a a() {
      return this.b;
   }
}
