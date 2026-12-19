public class axk extends awv {
   @Override
   public void b() {
      super.b();
      this.n.add(new avs(1, this.l / 2 - 100, this.m - 40, bnq.a("multiplayer.stopSleeping")));
   }

   @Override
   protected void a(char var1, int var2) {
      if (snowman == 1) {
         this.f();
      } else if (snowman != 28 && snowman != 156) {
         super.a(snowman, snowman);
      } else {
         String snowman = this.a.b().trim();
         if (!snowman.isEmpty()) {
            this.j.h.e(snowman);
         }

         this.a.a("");
         this.j.q.d().d();
      }
   }

   @Override
   protected void a(avs var1) {
      if (snowman.k == 1) {
         this.f();
      } else {
         super.a(snowman);
      }
   }

   private void f() {
      bcy snowman = this.j.h.a;
      snowman.a(new is(this.j.h, is.a.c));
   }
}
