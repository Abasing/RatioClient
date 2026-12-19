public class ayj extends axu {
   private static final avh.a[] h = new avh.a[]{avh.a.a, avh.a.b, avh.a.y};
   private axu i;
   protected String a = "Controls";
   private avh r;
   public avb f = null;
   public long g;
   private ayi s;
   private avs t;

   public ayj(axu var1, avh var2) {
      this.i = ☃;
      this.r = ☃;
   }

   @Override
   public void b() {
      this.s = new ayi(this, this.j);
      this.n.add(new avs(200, this.l / 2 - 155, this.m - 29, 150, 20, bnq.a("gui.done")));
      this.n.add(this.t = new avs(201, this.l / 2 - 155 + 160, this.m - 29, 150, 20, bnq.a("controls.resetAll")));
      this.a = bnq.a("controls.title");
      int ☃ = 0;

      for (avh.a ☃x : h) {
         if (☃x.a()) {
            this.n.add(new awj(☃x.c(), this.l / 2 - 155 + ☃ % 2 * 160, 18 + 24 * (☃ >> 1), ☃x));
         } else {
            this.n.add(new awe(☃x.c(), this.l / 2 - 155 + ☃ % 2 * 160, 18 + 24 * (☃ >> 1), ☃x, this.r.c(☃x)));
         }

         ☃++;
      }
   }

   @Override
   public void k() {
      super.k();
      this.s.p();
   }

   @Override
   protected void a(avs var1) {
      if (☃.k == 200) {
         this.j.a(this.i);
      } else if (☃.k == 201) {
         for (avb ☃ : this.j.t.ax) {
            ☃.b(☃.h());
         }

         avb.b();
      } else if (☃.k < 100 && ☃ instanceof awe) {
         this.r.a(((awe)☃).c(), 1);
         ☃.j = this.r.c(avh.a.a(☃.k));
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (this.f != null) {
         this.r.a(this.f, -100 + ☃);
         this.f = null;
         avb.b();
      } else if (☃ != 0 || !this.s.b(☃, ☃, ☃)) {
         super.a(☃, ☃, ☃);
      }
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      if (☃ != 0 || !this.s.c(☃, ☃, ☃)) {
         super.b(☃, ☃, ☃);
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (this.f != null) {
         if (☃ == 1) {
            this.r.a(this.f, 0);
         } else if (☃ != 0) {
            this.r.a(this.f, ☃);
         } else if (☃ > 0) {
            this.r.a(this.f, ☃ + 256);
         }

         this.f = null;
         this.g = ave.J();
         avb.b();
      } else {
         super.a(☃, ☃);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.s.a(☃, ☃, ☃);
      this.a(this.q, this.a, this.l / 2, 8, 16777215);
      boolean ☃ = true;

      for (avb ☃x : this.r.ax) {
         if (☃x.i() != ☃x.h()) {
            ☃ = false;
            break;
         }
      }

      this.t.l = !☃;
      super.a(☃, ☃, ☃);
   }
}
