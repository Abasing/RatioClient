public class axn extends axu implements awx {
   private static final avh.a[] f = new avh.a[]{avh.a.c};
   private final axu g;
   private final avh h;
   private avs i;
   private awc r;
   protected String a = "Options";

   public axn(axu var1, avh var2) {
      this.g = ☃;
      this.h = ☃;
   }

   @Override
   public void b() {
      int ☃ = 0;
      this.a = bnq.a("options.title");

      for (avh.a ☃x : f) {
         if (☃x.a()) {
            this.n.add(new awj(☃x.c(), this.l / 2 - 155 + ☃ % 2 * 160, this.m / 6 - 12 + 24 * (☃ >> 1), ☃x));
         } else {
            awe ☃xx = new awe(☃x.c(), this.l / 2 - 155 + ☃ % 2 * 160, this.m / 6 - 12 + 24 * (☃ >> 1), ☃x, this.h.c(☃x));
            this.n.add(☃xx);
         }

         ☃++;
      }

      if (this.j.f != null) {
         oj ☃x = this.j.f.aa();
         this.i = new avs(108, this.l / 2 - 155 + ☃ % 2 * 160, this.m / 6 - 12 + 24 * (☃ >> 1), 150, 20, this.a(☃x));
         this.n.add(this.i);
         if (this.j.F() && !this.j.f.P().t()) {
            this.i.a(this.i.b() - 20);
            this.r = new awc(109, this.i.h + this.i.b(), this.i.i);
            this.n.add(this.r);
            this.r.b(this.j.f.P().z());
            this.r.l = !this.r.c();
            this.i.l = !this.r.c();
         } else {
            this.i.l = false;
         }
      } else {
         awe ☃x = new awe(avh.a.S.c(), this.l / 2 - 155 + ☃ % 2 * 160, this.m / 6 - 12 + 24 * (☃ >> 1), avh.a.S, this.h.c(avh.a.S));
         this.n.add(☃x);
      }

      this.n.add(new avs(110, this.l / 2 - 155, this.m / 6 + 48 - 6, 150, 20, bnq.a("options.skinCustomisation")));
      this.n.add(new avs(8675309, this.l / 2 + 5, this.m / 6 + 48 - 6, 150, 20, "Super Secret Settings...") {
         @Override
         public void a(bpz var1) {
            bpy ☃x = ☃.a(bpg.g, bpg.e, bpg.f, bpg.h, bpg.d);
            if (☃x != null) {
               ☃.a(bpf.a(☃x.c(), 0.5F));
            }
         }
      });
      this.n.add(new avs(106, this.l / 2 - 155, this.m / 6 + 72 - 6, 150, 20, bnq.a("options.sounds")));
      this.n.add(new avs(107, this.l / 2 + 5, this.m / 6 + 72 - 6, 150, 20, bnq.a("options.stream")));
      this.n.add(new avs(101, this.l / 2 - 155, this.m / 6 + 96 - 6, 150, 20, bnq.a("options.video")));
      this.n.add(new avs(100, this.l / 2 + 5, this.m / 6 + 96 - 6, 150, 20, bnq.a("options.controls")));
      this.n.add(new avs(102, this.l / 2 - 155, this.m / 6 + 120 - 6, 150, 20, bnq.a("options.language")));
      this.n.add(new avs(103, this.l / 2 + 5, this.m / 6 + 120 - 6, 150, 20, bnq.a("options.chat.title")));
      this.n.add(new avs(105, this.l / 2 - 155, this.m / 6 + 144 - 6, 150, 20, bnq.a("options.resourcepack")));
      this.n.add(new avs(104, this.l / 2 + 5, this.m / 6 + 144 - 6, 150, 20, bnq.a("options.snooper.view")));
      this.n.add(new avs(200, this.l / 2 - 100, this.m / 6 + 168, bnq.a("gui.done")));
   }

   public String a(oj var1) {
      eu ☃ = new fa("");
      ☃.a(new fb("options.difficulty"));
      ☃.a(": ");
      ☃.a(new fb(☃.b()));
      return ☃.d();
   }

   @Override
   public void a(boolean var1, int var2) {
      this.j.a(this);
      if (☃ == 109 && ☃ && this.j.f != null) {
         this.j.f.P().e(true);
         this.r.b(true);
         this.r.l = false;
         this.i.l = false;
      }
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k < 100 && ☃ instanceof awe) {
            avh.a ☃ = ((awe)☃).c();
            this.h.a(☃, 1);
            ☃.j = this.h.c(avh.a.a(☃.k));
         }

         if (☃.k == 108) {
            this.j.f.P().a(oj.a(this.j.f.aa().a() + 1));
            this.i.j = this.a(this.j.f.aa());
         }

         if (☃.k == 109) {
            this.j.a(new awy(this, new fb("difficulty.lock.title").d(), new fb("difficulty.lock.question", new fb(this.j.f.P().y().b())).d(), 109));
         }

         if (☃.k == 110) {
            this.j.t.b();
            this.j.a(new axx(this));
         }

         if (☃.k == 8675309) {
            this.j.o.d();
         }

         if (☃.k == 101) {
            this.j.t.b();
            this.j.a(new ayb(this, this.h));
         }

         if (☃.k == 100) {
            this.j.t.b();
            this.j.a(new ayj(this, this.h));
         }

         if (☃.k == 102) {
            this.j.t.b();
            this.j.a(new axl(this, this.h, this.j.S()));
         }

         if (☃.k == 103) {
            this.j.t.b();
            this.j.a(new awu(this, this.h));
         }

         if (☃.k == 104) {
            this.j.t.b();
            this.j.a(new axy(this, this.h));
         }

         if (☃.k == 200) {
            this.j.t.b();
            this.j.a(this.g);
         }

         if (☃.k == 105) {
            this.j.t.b();
            this.j.a(new azo(this));
         }

         if (☃.k == 106) {
            this.j.t.b();
            this.j.a(new axz(this, this.h));
         }

         if (☃.k == 107) {
            this.j.t.b();
            bqm ☃ = this.j.Y();
            if (☃.i() && ☃.A()) {
               this.j.a(new azz(this, this.h));
            } else {
               baa.a(this);
            }
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.a, this.l / 2, 15, 16777215);
      super.a(☃, ☃, ☃);
   }
}
