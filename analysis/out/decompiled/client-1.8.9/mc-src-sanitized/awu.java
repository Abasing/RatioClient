public class awu extends axu {
   private static final avh.a[] a = new avh.a[]{avh.a.p, avh.a.q, avh.a.r, avh.a.s, avh.a.t, avh.a.z, avh.a.B, avh.a.C, avh.a.A, avh.a.Q};
   private final axu f;
   private final avh g;
   private String h;

   public awu(axu var1, avh var2) {
      this.f = snowman;
      this.g = snowman;
   }

   @Override
   public void b() {
      int snowman = 0;
      this.h = bnq.a("options.chat.title");

      for (avh.a snowmanx : a) {
         if (snowmanx.a()) {
            this.n.add(new awj(snowmanx.c(), this.l / 2 - 155 + snowman % 2 * 160, this.m / 6 + 24 * (snowman >> 1), snowmanx));
         } else {
            this.n.add(new awe(snowmanx.c(), this.l / 2 - 155 + snowman % 2 * 160, this.m / 6 + 24 * (snowman >> 1), snowmanx, this.g.c(snowmanx)));
         }

         snowman++;
      }

      this.n.add(new avs(200, this.l / 2 - 100, this.m / 6 + 120, bnq.a("gui.done")));
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k < 100 && snowman instanceof awe) {
            this.g.a(((awe)snowman).c(), 1);
            snowman.j = this.g.c(avh.a.a(snowman.k));
         }

         if (snowman.k == 200) {
            this.j.t.b();
            this.j.a(this.f);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.h, this.l / 2, 20, 16777215);
      super.a(snowman, snowman, snowman);
   }
}
