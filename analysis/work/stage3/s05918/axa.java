package mc;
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
      this.a = var1;
      this.a(var2);
   }

   public String a() {
      return this.f.toString();
   }

   public void a(String var1) {
      this.f = apz.a(var1);
   }

   @Override
   public void b() {
      this.n.clear();
      this.g = bnq.a("createWorld.customize.flat.title", new Object[0]);
      this.h = bnq.a("createWorld.customize.flat.tile", new Object[0]);
      this.i = bnq.a("createWorld.customize.flat.height", new Object[0]);
      this.r = new axa.a();
      this.n.add(this.s = new avs(2, this.l / 2 - 154, this.m - 52, 100, 20, bnq.a("createWorld.customize.flat.addLayer", new Object[0]) + " (NYI)"));
      this.n.add(this.t = new avs(3, this.l / 2 - 50, this.m - 52, 100, 20, bnq.a("createWorld.customize.flat.editLayer", new Object[0]) + " (NYI)"));
      this.n.add(this.u = new avs(4, this.l / 2 - 155, this.m - 52, 150, 20, bnq.a("createWorld.customize.flat.removeLayer", new Object[0])));
      this.n.add(new avs(0, this.l / 2 - 155, this.m - 28, 150, 20, bnq.a("gui.done", new Object[0])));
      this.n.add(new avs(5, this.l / 2 + 5, this.m - 52, 150, 20, bnq.a("createWorld.customize.presets", new Object[0])));
      this.n.add(new avs(1, this.l / 2 + 5, this.m - 28, 150, 20, bnq.a("gui.cancel", new Object[0])));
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
      int var2 = this.f.c().size() - this.r.u - 1;
      if (var1.k == 1) {
         this.j.a(this.a);
      } else if (var1.k == 0) {
         this.a.a = this.a();
         this.j.a(this.a);
      } else if (var1.k == 5) {
         this.j.a(new axq(this));
      } else if (var1.k == 4 && this.g()) {
         this.f.c().remove(var2);
         this.r.u = Math.min(this.r.u, this.f.c().size() - 1);
      }

      this.f.d();
      this.f();
   }

   public void f() {
      boolean var1 = this.g();
      this.u.l = var1;
      this.t.l = var1;
      this.t.l = false;
      this.s.l = false;
   }

   private boolean g() {
      return this.r.u > -1 && this.r.u < this.f.c().size();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.r.a(var1, var2, var3);
      this.a(this.q, this.g, this.l / 2, 8, 16777215);
      int var4 = this.l / 2 - 92 - 16;
      this.c(this.q, this.h, var4, 32, 16777215);
      this.c(this.q, this.i, var4 + 2 + 213 - this.q.a(this.i), 32, 16777215);
      super.a(var1, var2, var3);
   }

   class a extends awi {
      public int u = -1;

      public a() {
         super(axa.this.j, axa.this.l, axa.this.m, 43, axa.this.m - 60, 24);
      }

      private void a(int var1, int var2, zx var3) {
         this.e(var1 + 1, var2 + 1);
         bfl.B();
         if (var3 != null && var3.b() != null) {
            avc.c();
            axa.this.k.a(var3, var1 + 2, var2 + 2);
            avc.a();
         }

         bfl.C();
      }

      private void e(int var1, int var2) {
         this.d(var1, var2, 0, 0);
      }

      private void d(int var1, int var2, int var3, int var4) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.a.P().a(avp.c);
         float var5 = 0.0078125F;
         float var6 = 0.0078125F;
         byte var7 = 18;
         byte var8 = 18;
         bfx var9 = bfx.a();
         bfd var10 = var9.c();
         var10.a(7, bms.g);
         var10.b((double)(var1 + 0), (double)(var2 + 18), (double)axa.this.e).a((double)((var3 + 0) * 0.0078125F), (double)((var4 + 18) * 0.0078125F)).d();
         var10.b((double)(var1 + 18), (double)(var2 + 18), (double)axa.this.e).a((double)((var3 + 18) * 0.0078125F), (double)((var4 + 18) * 0.0078125F)).d();
         var10.b((double)(var1 + 18), (double)(var2 + 0), (double)axa.this.e).a((double)((var3 + 18) * 0.0078125F), (double)((var4 + 0) * 0.0078125F)).d();
         var10.b((double)(var1 + 0), (double)(var2 + 0), (double)axa.this.e).a((double)((var3 + 0) * 0.0078125F), (double)((var4 + 0) * 0.0078125F)).d();
         var9.b();
      }

      @Override
      protected int b() {
         return axa.this.f.c().size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         this.u = var1;
         axa.this.f();
      }

      @Override
      protected boolean a(int var1) {
         return var1 == this.u;
      }

      @Override
      protected void a() {
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         aqa var7 = (aqa)axa.this.f.c().get(axa.this.f.c().size() - var1 - 1);
         alz var8 = var7.c();
         afh var9 = var8.c();
         zw var10 = zw.a(var9);
         zx var11 = var9 != afi.a && var10 != null ? new zx(var10, 1, var9.c(var8)) : null;
         String var12 = var11 == null ? "Air" : var10.a(var11);
         if (var10 == null) {
            if (var9 == afi.j || var9 == afi.i) {
               var10 = zy.ax;
            } else if (var9 == afi.l || var9 == afi.k) {
               var10 = zy.ay;
            }

            if (var10 != null) {
               var11 = new zx(var10, 1, var9.c(var8));
               var12 = var9.f();
            }
         }

         this.a(var2, var3, var11);
         axa.this.q.a(var12, var2 + 18 + 5, var3 + 3, 16777215);
         String var13;
         if (var1 == 0) {
            var13 = bnq.a("createWorld.customize.flat.layer.top", new Object[]{var7.b()});
         } else if (var1 == axa.this.f.c().size() - 1) {
            var13 = bnq.a("createWorld.customize.flat.layer.bottom", new Object[]{var7.b()});
         } else {
            var13 = bnq.a("createWorld.customize.flat.layer", new Object[]{var7.b()});
         }

         axa.this.q.a(var13, var2 + 2 + 213 - axa.this.q.a(var13), var3 + 3, 16777215);
      }

      @Override
      protected int d() {
         return this.b - 70;
      }
   }
}
