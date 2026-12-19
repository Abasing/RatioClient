public class axx extends axu {
   private final axu a;
   private String f;

   public axx(axu var1) {
      this.a = ☃;
   }

   @Override
   public void b() {
      int ☃ = 0;
      this.f = bnq.a("options.skinCustomisation.title");

      for (wo ☃x : wo.values()) {
         this.n.add(new axx.a(☃x.b(), this.l / 2 - 155 + ☃ % 2 * 160, this.m / 6 + 24 * (☃ >> 1), 150, 20, ☃x));
         ☃++;
      }

      if (☃ % 2 == 1) {
         ☃++;
      }

      this.n.add(new avs(200, this.l / 2 - 100, this.m / 6 + 24 * (☃ >> 1), bnq.a("gui.done")));
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k == 200) {
            this.j.t.b();
            this.j.a(this.a);
         } else if (☃ instanceof axx.a) {
            wo ☃ = ((axx.a)☃).p;
            this.j.t.a(☃);
            ☃.j = this.a(☃);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.f, this.l / 2, 20, 16777215);
      super.a(☃, ☃, ☃);
   }

   private String a(wo var1) {
      String ☃;
      if (this.j.t.d().contains(☃)) {
         ☃ = bnq.a("options.on");
      } else {
         ☃ = bnq.a("options.off");
      }

      return ☃.d().d() + ": " + ☃;
   }

   class a extends avs {
      private final wo p;

      private a(int var2, int var3, int var4, int var5, int var6, wo var7) {
         super(☃, ☃, ☃, ☃, ☃, axx.this.a(☃));
         this.p = ☃;
      }
   }
}
