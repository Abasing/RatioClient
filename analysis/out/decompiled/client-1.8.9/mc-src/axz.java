public class axz extends axu {
   private final axu f;
   private final avh g;
   protected String a = "Options";
   private String h;

   public axz(axu var1, avh var2) {
      this.f = ☃;
      this.g = ☃;
   }

   @Override
   public void b() {
      int ☃ = 0;
      this.a = bnq.a("options.sounds.title");
      this.h = bnq.a("options.off");
      this.n.add(new axz.a(bpg.a.b(), this.l / 2 - 155 + ☃ % 2 * 160, this.m / 6 - 12 + 24 * (☃ >> 1), bpg.a, true));
      ☃ += 2;

      for (bpg ☃x : bpg.values()) {
         if (☃x != bpg.a) {
            this.n.add(new axz.a(☃x.b(), this.l / 2 - 155 + ☃ % 2 * 160, this.m / 6 - 12 + 24 * (☃ >> 1), ☃x, false));
            ☃++;
         }
      }

      this.n.add(new avs(200, this.l / 2 - 100, this.m / 6 + 168, bnq.a("gui.done")));
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k == 200) {
            this.j.t.b();
            this.j.a(this.f);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.a, this.l / 2, 15, 16777215);
      super.a(☃, ☃, ☃);
   }

   protected String a(bpg var1) {
      float ☃ = this.g.a(☃);
      return ☃ == 0.0F ? this.h : (int)(☃ * 100.0F) + "%";
   }

   class a extends avs {
      private final bpg r;
      private final String s;
      public float o = 1.0F;
      public boolean p;

      public a(int var2, int var3, int var4, bpg var5, boolean var6) {
         super(☃, ☃, ☃, ☃ ? 310 : 150, 20, "");
         this.r = ☃;
         this.s = bnq.a("soundCategory." + ☃.a());
         this.j = this.s + ": " + axz.this.a(☃);
         this.o = axz.this.g.a(☃);
      }

      @Override
      protected int a(boolean var1) {
         return 0;
      }

      @Override
      protected void b(ave var1, int var2, int var3) {
         if (this.m) {
            if (this.p) {
               this.o = (float)(☃ - (this.h + 4)) / (this.f - 8);
               this.o = ns.a(this.o, 0.0F, 1.0F);
               ☃.t.a(this.r, this.o);
               ☃.t.b();
               this.j = this.s + ": " + axz.this.a(this.r);
            }

            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            this.b(this.h + (int)(this.o * (this.f - 8)), this.i, 0, 66, 4, 20);
            this.b(this.h + (int)(this.o * (this.f - 8)) + 4, this.i, 196, 66, 4, 20);
         }
      }

      @Override
      public boolean c(ave var1, int var2, int var3) {
         if (super.c(☃, ☃, ☃)) {
            this.o = (float)(☃ - (this.h + 4)) / (this.f - 8);
            this.o = ns.a(this.o, 0.0F, 1.0F);
            ☃.t.a(this.r, this.o);
            ☃.t.b();
            this.j = this.s + ": " + axz.this.a(this.r);
            this.p = true;
            return true;
         } else {
            return false;
         }
      }

      @Override
      public void a(bpz var1) {
      }

      @Override
      public void a(int var1, int var2) {
         if (this.p) {
            if (this.r == bpg.a) {
               float var10000 = 1.0F;
            } else {
               axz.this.g.a(this.r);
            }

            axz.this.j.W().a(bpf.a(new jy("gui.button.press"), 1.0F));
         }

         this.p = false;
      }
   }
}
