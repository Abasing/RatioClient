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
      this.a = snowman;
      this.a(snowman);
   }

   public String a() {
      return this.f.toString();
   }

   public void a(String var1) {
      this.f = apz.a(snowman);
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
      int snowman = this.f.c().size() - this.r.u - 1;
      if (snowman.k == 1) {
         this.j.a(this.a);
      } else if (snowman.k == 0) {
         this.a.a = this.a();
         this.j.a(this.a);
      } else if (snowman.k == 5) {
         this.j.a(new axq(this));
      } else if (snowman.k == 4 && this.g()) {
         this.f.c().remove(snowman);
         this.r.u = Math.min(this.r.u, this.f.c().size() - 1);
      }

      this.f.d();
      this.f();
   }

   public void f() {
      boolean snowman = this.g();
      this.u.l = snowman;
      this.t.l = snowman;
      this.t.l = false;
      this.s.l = false;
   }

   private boolean g() {
      return this.r.u > -1 && this.r.u < this.f.c().size();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.r.a(snowman, snowman, snowman);
      this.a(this.q, this.g, this.l / 2, 8, 16777215);
      int snowman = this.l / 2 - 92 - 16;
      this.c(this.q, this.h, snowman, 32, 16777215);
      this.c(this.q, this.i, snowman + 2 + 213 - this.q.a(this.i), 32, 16777215);
      super.a(snowman, snowman, snowman);
   }

   class a extends awi {
      public int u = -1;

      public a() {
         super(axa.this.j, axa.this.l, axa.this.m, 43, axa.this.m - 60, 24);
      }

      private void a(int var1, int var2, zx var3) {
         this.e(snowman + 1, snowman + 1);
         bfl.B();
         if (snowman != null && snowman.b() != null) {
            avc.c();
            axa.this.k.a(snowman, snowman + 2, snowman + 2);
            avc.a();
         }

         bfl.C();
      }

      private void e(int var1, int var2) {
         this.d(snowman, snowman, 0, 0);
      }

      private void d(int var1, int var2, int var3, int var4) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.a.P().a(avp.c);
         float snowman = 0.0078125F;
         float snowmanx = 0.0078125F;
         int snowmanxx = 18;
         int snowmanxxx = 18;
         bfx snowmanxxxx = bfx.a();
         bfd snowmanxxxxx = snowmanxxxx.c();
         snowmanxxxxx.a(7, bms.g);
         snowmanxxxxx.b((double)(snowman + 0), (double)(snowman + 18), (double)axa.this.e).a((double)((snowman + 0) * 0.0078125F), (double)((snowman + 18) * 0.0078125F)).d();
         snowmanxxxxx.b((double)(snowman + 18), (double)(snowman + 18), (double)axa.this.e).a((double)((snowman + 18) * 0.0078125F), (double)((snowman + 18) * 0.0078125F)).d();
         snowmanxxxxx.b((double)(snowman + 18), (double)(snowman + 0), (double)axa.this.e).a((double)((snowman + 18) * 0.0078125F), (double)((snowman + 0) * 0.0078125F)).d();
         snowmanxxxxx.b((double)(snowman + 0), (double)(snowman + 0), (double)axa.this.e).a((double)((snowman + 0) * 0.0078125F), (double)((snowman + 0) * 0.0078125F)).d();
         snowmanxxxx.b();
      }

      @Override
      protected int b() {
         return axa.this.f.c().size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         this.u = snowman;
         axa.this.f();
      }

      @Override
      protected boolean a(int var1) {
         return snowman == this.u;
      }

      @Override
      protected void a() {
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         aqa snowman = axa.this.f.c().get(axa.this.f.c().size() - snowman - 1);
         alz snowmanx = snowman.c();
         afh snowmanxx = snowmanx.c();
         zw snowmanxxx = zw.a(snowmanxx);
         zx snowmanxxxx = snowmanxx != afi.a && snowmanxxx != null ? new zx(snowmanxxx, 1, snowmanxx.c(snowmanx)) : null;
         String snowmanxxxxx = snowmanxxxx == null ? "Air" : snowmanxxx.a(snowmanxxxx);
         if (snowmanxxx == null) {
            if (snowmanxx == afi.j || snowmanxx == afi.i) {
               snowmanxxx = zy.ax;
            } else if (snowmanxx == afi.l || snowmanxx == afi.k) {
               snowmanxxx = zy.ay;
            }

            if (snowmanxxx != null) {
               snowmanxxxx = new zx(snowmanxxx, 1, snowmanxx.c(snowmanx));
               snowmanxxxxx = snowmanxx.f();
            }
         }

         this.a(snowman, snowman, snowmanxxxx);
         axa.this.q.a(snowmanxxxxx, snowman + 18 + 5, snowman + 3, 16777215);
         String snowmanxxxxxx;
         if (snowman == 0) {
            snowmanxxxxxx = bnq.a("createWorld.customize.flat.layer.top", snowman.b());
         } else if (snowman == axa.this.f.c().size() - 1) {
            snowmanxxxxxx = bnq.a("createWorld.customize.flat.layer.bottom", snowman.b());
         } else {
            snowmanxxxxxx = bnq.a("createWorld.customize.flat.layer", snowman.b());
         }

         axa.this.q.a(snowmanxxxxxx, snowman + 2 + 213 - axa.this.q.a(snowmanxxxxxx), snowman + 3, 16777215);
      }

      @Override
      protected int d() {
         return this.b - 70;
      }
   }
}
