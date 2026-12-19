public class ayb extends axu {
   private axu f;
   protected String a = "Video Settings";
   private avh g;
   private awd h;
   private static final avh.a[] i = new avh.a[]{
      avh.a.l, avh.a.f, avh.a.m, avh.a.i, avh.a.h, avh.a.g, avh.a.n, avh.a.d, avh.a.k, avh.a.o, avh.a.v, avh.a.w, avh.a.D, avh.a.P, avh.a.x, avh.a.R
   };

   public ayb(axu var1, avh var2) {
      this.f = snowman;
      this.g = snowman;
   }

   @Override
   public void b() {
      this.a = bnq.a("options.videoTitle");
      this.n.clear();
      this.n.add(new avs(200, this.l / 2 - 100, this.m - 27, bnq.a("gui.done")));
      if (!bqs.P) {
         avh.a[] snowman = new avh.a[i.length - 1];
         int snowmanx = 0;

         for (avh.a snowmanxx : i) {
            if (snowmanxx == avh.a.x) {
               break;
            }

            snowman[snowmanx] = snowmanxx;
            snowmanx++;
         }

         this.h = new awf(this.j, this.l, this.m, 32, this.m - 32, 25, snowman);
      } else {
         this.h = new awf(this.j, this.l, this.m, 32, this.m - 32, 25, i);
      }
   }

   @Override
   public void k() {
      super.k();
      this.h.p();
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 200) {
            this.j.t.b();
            this.j.a(this.f);
         }
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      int snowman = this.g.aL;
      super.a(snowman, snowman, snowman);
      this.h.b(snowman, snowman, snowman);
      if (this.g.aL != snowman) {
         avr snowmanx = new avr(this.j);
         int snowmanxx = snowmanx.a();
         int snowmanxxx = snowmanx.b();
         this.a(this.j, snowmanxx, snowmanxxx);
      }
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      int snowman = this.g.aL;
      super.b(snowman, snowman, snowman);
      this.h.c(snowman, snowman, snowman);
      if (this.g.aL != snowman) {
         avr snowmanx = new avr(this.j);
         int snowmanxx = snowmanx.a();
         int snowmanxxx = snowmanx.b();
         this.a(this.j, snowmanxx, snowmanxxx);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.h.a(snowman, snowman, snowman);
      this.a(this.q, this.a, this.l / 2, 5, 16777215);
      super.a(snowman, snowman, snowman);
   }
}
