public class awu extends axu {
   private static final avh.a[] a = new avh.a[]{avh.a.p, avh.a.q, avh.a.r, avh.a.s, avh.a.t, avh.a.z, avh.a.B, avh.a.C, avh.a.A, avh.a.Q};
   private final axu f;
   private final avh g;
   private String h;

   public awu(axu var1, avh var2) {
      this.f = ☃;
      this.g = ☃;
   }

   @Override
   public void b() {
      int ☃ = 0;
      this.h = bnq.a("options.chat.title");

      for (avh.a ☃x : a) {
         if (☃x.a()) {
            this.n.add(new awj(☃x.c(), this.l / 2 - 155 + ☃ % 2 * 160, this.m / 6 + 24 * (☃ >> 1), ☃x));
         } else {
            this.n.add(new awe(☃x.c(), this.l / 2 - 155 + ☃ % 2 * 160, this.m / 6 + 24 * (☃ >> 1), ☃x, this.g.c(☃x)));
         }

         ☃++;
      }

      this.n.add(new avs(200, this.l / 2 - 100, this.m / 6 + 120, bnq.a("gui.done")));
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k < 100 && ☃ instanceof awe) {
            this.g.a(((awe)☃).c(), 1);
            ☃.j = this.g.c(avh.a.a(☃.k));
         }

         if (☃.k == 200) {
            this.j.t.b();
            this.j.a(this.f);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.h, this.l / 2, 20, 16777215);
      super.a(☃, ☃, ☃);
   }
}
