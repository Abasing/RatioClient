public class alm extends akw {
   public byte a;
   public boolean f;

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("note", this.a);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.a = snowman.d("note");
      this.a = (byte)ns.a(this.a, 0, 24);
   }

   public void b() {
      this.a = (byte)((this.a + 1) % 25);
      this.p_();
   }

   public void a(adm var1, cj var2) {
      if (snowman.p(snowman.a()).c().t() == arm.a) {
         arm snowman = snowman.p(snowman.b()).c().t();
         int snowmanx = 0;
         if (snowman == arm.e) {
            snowmanx = 1;
         }

         if (snowman == arm.p) {
            snowmanx = 2;
         }

         if (snowman == arm.s) {
            snowmanx = 3;
         }

         if (snowman == arm.d) {
            snowmanx = 4;
         }

         snowman.c(snowman, afi.B, snowmanx, this.a);
      }
   }
}
