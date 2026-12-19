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
      this.i = snowman;
      this.r = snowman;
   }

   @Override
   public void b() {
      this.s = new ayi(this, this.j);
      this.n.add(new avs(200, this.l / 2 - 155, this.m - 29, 150, 20, bnq.a("gui.done")));
      this.n.add(this.t = new avs(201, this.l / 2 - 155 + 160, this.m - 29, 150, 20, bnq.a("controls.resetAll")));
      this.a = bnq.a("controls.title");
      int snowman = 0;

      for (avh.a snowmanx : h) {
         if (snowmanx.a()) {
            this.n.add(new awj(snowmanx.c(), this.l / 2 - 155 + snowman % 2 * 160, 18 + 24 * (snowman >> 1), snowmanx));
         } else {
            this.n.add(new awe(snowmanx.c(), this.l / 2 - 155 + snowman % 2 * 160, 18 + 24 * (snowman >> 1), snowmanx, this.r.c(snowmanx)));
         }

         snowman++;
      }
   }

   @Override
   public void k() {
      super.k();
      this.s.p();
   }

   @Override
   protected void a(avs var1) {
      if (snowman.k == 200) {
         this.j.a(this.i);
      } else if (snowman.k == 201) {
         for (avb snowman : this.j.t.ax) {
            snowman.b(snowman.h());
         }

         avb.b();
      } else if (snowman.k < 100 && snowman instanceof awe) {
         this.r.a(((awe)snowman).c(), 1);
         snowman.j = this.r.c(avh.a.a(snowman.k));
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (this.f != null) {
         this.r.a(this.f, -100 + snowman);
         this.f = null;
         avb.b();
      } else if (snowman != 0 || !this.s.b(snowman, snowman, snowman)) {
         super.a(snowman, snowman, snowman);
      }
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      if (snowman != 0 || !this.s.c(snowman, snowman, snowman)) {
         super.b(snowman, snowman, snowman);
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (this.f != null) {
         if (snowman == 1) {
            this.r.a(this.f, 0);
         } else if (snowman != 0) {
            this.r.a(this.f, snowman);
         } else if (snowman > 0) {
            this.r.a(this.f, snowman + 256);
         }

         this.f = null;
         this.g = ave.J();
         avb.b();
      } else {
         super.a(snowman, snowman);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.s.a(snowman, snowman, snowman);
      this.a(this.q, this.a, this.l / 2, 8, 16777215);
      boolean snowman = true;

      for (avb snowmanx : this.r.ax) {
         if (snowmanx.i() != snowmanx.h()) {
            snowman = false;
            break;
         }
      }

      this.t.l = !snowman;
      super.a(snowman, snowman, snowman);
   }
}
