public class axa extends axu {
   private final axb a;
   private apz f = apz.e();
   private String g;
   private String h;
   private String i;
   private axa.a r;
   private avs s;
   private avs t;
   private avs u;

   public axa(axb var1, String var2) {
      this.a = ☃;
      this.a(☃);
   }

   public String a() {
      return this.f.toString();
   }

   public void a(String var1) {
      this.f = apz.a(☃);
   }

   @Override
   public void b() {
      this.n.clear();
      this.g = bnq.a("createWorld.customize.flat.title");
      this.h = bnq.a("createWorld.customize.flat.tile");
      this.i = bnq.a("createWorld.customize.flat.height");
      this.r = new axa.a();
      this.n.add(this.s = new avs(2, this.l / 2 - 154, this.m - 52, 100, 20, bnq.a("createWorld.customize.flat.addLayer") + " (NYI)"));
      this.n.add(this.t = new avs(3, this.l / 2 - 50, this.m - 52, 100, 20, bnq.a("createWorld.customize.flat.editLayer") + " (NYI)"));
      this.n.add(this.u = new avs(4, this.l / 2 - 155, this.m - 52, 150, 20, bnq.a("createWorld.customize.flat.removeLayer")));
      this.n.add(new avs(0, this.l / 2 - 155, this.m - 28, 150, 20, bnq.a("gui.done")));
      this.n.add(new avs(5, this.l / 2 + 5, this.m - 52, 150, 20, bnq.a("createWorld.customize.presets")));
      this.n.add(new avs(1, this.l / 2 + 5, this.m - 28, 150, 20, bnq.a("gui.cancel")));
      this.s.m = this.t.m = false;
      this.f.d();
      this.f();
   }

   @Override
   public void k() {
      super.k();
      this.r.p();
   }

   @Override
   protected void a(avs var1) {
      int ☃ = this.f.c().size() - this.r.u - 1;
      if (☃.k == 1) {
         this.j.a(this.a);
      } else if (☃.k == 0) {
         this.a.a = this.a();
         this.j.a(this.a);
      } else if (☃.k == 5) {
         this.j.a(new axq(this));
      } else if (☃.k == 4 && this.g()) {
         this.f.c().remove(☃);
         this.r.u = Math.min(this.r.u, this.f.c().size() - 1);
      }

      this.f.d();
      this.f();
   }

   public void f() {
      boolean ☃ = this.g();
      this.u.l = ☃;
      this.t.l = ☃;
      this.t.l = false;
      this.s.l = false;
   }

   private boolean g() {
      return this.r.u > -1 && this.r.u < this.f.c().size();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.r.a(☃, ☃, ☃);
      this.a(this.q, this.g, this.l / 2, 8, 16777215);
      int ☃ = this.l / 2 - 92 - 16;
      this.c(this.q, this.h, ☃, 32, 16777215);
      this.c(this.q, this.i, ☃ + 2 + 213 - this.q.a(this.i), 32, 16777215);
      super.a(☃, ☃, ☃);
   }

   class a extends awi {
      public int u = -1;

      public a() {
         super(axa.this.j, axa.this.l, axa.this.m, 43, axa.this.m - 60, 24);
      }

      private void a(int var1, int var2, zx var3) {
         this.e(☃ + 1, ☃ + 1);
         bfl.B();
         if (☃ != null && ☃.b() != null) {
            avc.c();
            axa.this.k.a(☃, ☃ + 2, ☃ + 2);
            avc.a();
         }

         bfl.C();
      }

      private void e(int var1, int var2) {
         this.d(☃, ☃, 0, 0);
      }

      private void d(int var1, int var2, int var3, int var4) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.a.P().a(avp.c);
         float ☃ = 0.0078125F;
         float ☃x = 0.0078125F;
         int ☃xx = 18;
         int ☃xxx = 18;
         bfx ☃xxxx = bfx.a();
         bfd ☃xxxxx = ☃xxxx.c();
         ☃xxxxx.a(7, bms.g);
         ☃xxxxx.b((double)(☃ + 0), (double)(☃ + 18), (double)axa.this.e).a((double)((☃ + 0) * 0.0078125F), (double)((☃ + 18) * 0.0078125F)).d();
         ☃xxxxx.b((double)(☃ + 18), (double)(☃ + 18), (double)axa.this.e).a((double)((☃ + 18) * 0.0078125F), (double)((☃ + 18) * 0.0078125F)).d();
         ☃xxxxx.b((double)(☃ + 18), (double)(☃ + 0), (double)axa.this.e).a((double)((☃ + 18) * 0.0078125F), (double)((☃ + 0) * 0.0078125F)).d();
         ☃xxxxx.b((double)(☃ + 0), (double)(☃ + 0), (double)axa.this.e).a((double)((☃ + 0) * 0.0078125F), (double)((☃ + 0) * 0.0078125F)).d();
         ☃xxxx.b();
      }

      @Override
      protected int b() {
         return axa.this.f.c().size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         this.u = ☃;
         axa.this.f();
      }

      @Override
      protected boolean a(int var1) {
         return ☃ == this.u;
      }

      @Override
      protected void a() {
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         aqa ☃ = axa.this.f.c().get(axa.this.f.c().size() - ☃ - 1);
         alz ☃x = ☃.c();
         afh ☃xx = ☃x.c();
         zw ☃xxx = zw.a(☃xx);
         zx ☃xxxx = ☃xx != afi.a && ☃xxx != null ? new zx(☃xxx, 1, ☃xx.c(☃x)) : null;
         String ☃xxxxx = ☃xxxx == null ? "Air" : ☃xxx.a(☃xxxx);
         if (☃xxx == null) {
            if (☃xx == afi.j || ☃xx == afi.i) {
               ☃xxx = zy.ax;
            } else if (☃xx == afi.l || ☃xx == afi.k) {
               ☃xxx = zy.ay;
            }

            if (☃xxx != null) {
               ☃xxxx = new zx(☃xxx, 1, ☃xx.c(☃x));
               ☃xxxxx = ☃xx.f();
            }
         }

         this.a(☃, ☃, ☃xxxx);
         axa.this.q.a(☃xxxxx, ☃ + 18 + 5, ☃ + 3, 16777215);
         String ☃xxxxxx;
         if (☃ == 0) {
            ☃xxxxxx = bnq.a("createWorld.customize.flat.layer.top", ☃.b());
         } else if (☃ == axa.this.f.c().size() - 1) {
            ☃xxxxxx = bnq.a("createWorld.customize.flat.layer.bottom", ☃.b());
         } else {
            ☃xxxxxx = bnq.a("createWorld.customize.flat.layer", ☃.b());
         }

         axa.this.q.a(☃xxxxxx, ☃ + 2 + 213 - axa.this.q.a(☃xxxxxx), ☃ + 3, 16777215);
      }

      @Override
      protected int d() {
         return this.b - 70;
      }
   }
}
