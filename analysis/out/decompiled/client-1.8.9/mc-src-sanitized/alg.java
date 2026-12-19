public class alg extends akw {
   private zw a;
   private int f;

   public alg() {
   }

   public alg(zw var1, int var2) {
      this.a = snowman;
      this.f = snowman;
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      jy snowman = zw.e.c(this.a);
      snowman.a("Item", snowman == null ? "" : snowman.toString());
      snowman.a("Data", this.f);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      if (snowman.b("Item", 8)) {
         this.a = zw.d(snowman.j("Item"));
      } else {
         this.a = zw.b(snowman.f("Item"));
      }

      this.f = snowman.f("Data");
   }

   @Override
   public ff y_() {
      dn snowman = new dn();
      this.b(snowman);
      snowman.o("Item");
      snowman.a("Item", zw.b(this.a));
      return new ft(this.c, 5, snowman);
   }

   public void a(zw var1, int var2) {
      this.a = snowman;
      this.f = snowman;
   }

   public zw b() {
      return this.a;
   }

   public int c() {
      return this.f;
   }
}
