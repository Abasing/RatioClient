import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ayu extends ayw {
   private static final jy u = new jy("textures/gui/container/creative_inventory/tabs.png");
   private static oq v = new oq("tmp", true, 45);
   private static int w = yz.b.a();
   private float x;
   private boolean y;
   private boolean z;
   private avw A;
   private List<yg> B;
   private yg C;
   private boolean D;
   private ayt E;

   public ayu(wn var1) {
      super(new ayu.a(☃));
      ☃.bk = this.h;
      this.p = true;
      this.g = 136;
      this.f = 195;
   }

   @Override
   public void e() {
      if (!this.j.c.h()) {
         this.j.a(new azc(this.j.h));
      }

      this.a();
   }

   @Override
   protected void a(yg var1, int var2, int var3, int var4) {
      this.D = true;
      boolean ☃ = ☃ == 1;
      ☃ = ☃ == -999 && ☃ == 0 ? 4 : ☃;
      if (☃ == null && w != yz.m.a() && ☃ != 5) {
         wm ☃x = this.j.h.bi;
         if (☃x.p() != null) {
            if (☃ == 0) {
               this.j.h.a(☃x.p(), true);
               this.j.c.a(☃x.p());
               ☃x.b(null);
            }

            if (☃ == 1) {
               zx ☃xx = ☃x.p().a(1);
               this.j.h.a(☃xx, true);
               this.j.c.a(☃xx);
               if (☃x.p().b == 0) {
                  ☃x.b(null);
               }
            }
         }
      } else if (☃ == this.C && ☃) {
         for (int ☃x = 0; ☃x < this.j.h.bj.a().size(); ☃x++) {
            this.j.c.a(null, ☃x);
         }
      } else if (w == yz.m.a()) {
         if (☃ == this.C) {
            this.j.h.bi.b(null);
         } else if (☃ == 4 && ☃ != null && ☃.e()) {
            zx ☃x = ☃.a(☃ == 0 ? 1 : ☃.d().c());
            this.j.h.a(☃x, true);
            this.j.c.a(☃x);
         } else if (☃ == 4 && this.j.h.bi.p() != null) {
            this.j.h.a(this.j.h.bi.p(), true);
            this.j.c.a(this.j.h.bi.p());
            this.j.h.bi.b(null);
         } else {
            this.j.h.bj.a(☃ == null ? ☃ : ((ayu.b)☃).b.e, ☃, ☃, this.j.h);
            this.j.h.bj.b();
         }
      } else if (☃ != 5 && ☃.d == v) {
         wm ☃x = this.j.h.bi;
         zx ☃xx = ☃x.p();
         zx ☃xxx = ☃.d();
         if (☃ == 2) {
            if (☃xxx != null && ☃ >= 0 && ☃ < 9) {
               zx ☃xxxx = ☃xxx.k();
               ☃xxxx.b = ☃xxxx.c();
               this.j.h.bi.a(☃, ☃xxxx);
               this.j.h.bj.b();
            }

            return;
         }

         if (☃ == 3) {
            if (☃x.p() == null && ☃.e()) {
               zx ☃xxxx = ☃.d().k();
               ☃xxxx.b = ☃xxxx.c();
               ☃x.b(☃xxxx);
            }

            return;
         }

         if (☃ == 4) {
            if (☃xxx != null) {
               zx ☃xxxx = ☃xxx.k();
               ☃xxxx.b = ☃ == 0 ? 1 : ☃xxxx.c();
               this.j.h.a(☃xxxx, true);
               this.j.c.a(☃xxxx);
            }

            return;
         }

         if (☃xx != null && ☃xxx != null && ☃xx.a(☃xxx)) {
            if (☃ == 0) {
               if (☃) {
                  ☃xx.b = ☃xx.c();
               } else if (☃xx.b < ☃xx.c()) {
                  ☃xx.b++;
               }
            } else if (☃xx.b <= 1) {
               ☃x.b(null);
            } else {
               ☃xx.b--;
            }
         } else if (☃xxx != null && ☃xx == null) {
            ☃x.b(zx.b(☃xxx));
            ☃xx = ☃x.p();
            if (☃) {
               ☃xx.b = ☃xx.c();
            }
         } else {
            ☃x.b(null);
         }
      } else {
         this.h.a(☃ == null ? ☃ : ☃.e, ☃, ☃, this.j.h);
         if (xi.c(☃) == 2) {
            for (int ☃xxxx = 0; ☃xxxx < 9; ☃xxxx++) {
               this.j.c.a(this.h.a(45 + ☃xxxx).d(), 36 + ☃xxxx);
            }
         } else if (☃ != null) {
            zx ☃xxxx = this.h.a(☃.e).d();
            this.j.c.a(☃xxxx, ☃.e - this.h.c.size() + 9 + 36);
         }
      }
   }

   @Override
   protected void a() {
      int ☃ = this.i;
      super.a();
      if (this.A != null && this.i != ☃) {
         this.A.a = this.i + 82;
      }
   }

   @Override
   public void b() {
      if (this.j.c.h()) {
         super.b();
         this.n.clear();
         Keyboard.enableRepeatEvents(true);
         this.A = new avw(0, this.q, this.i + 82, this.r + 6, 89, this.q.a);
         this.A.f(15);
         this.A.a(false);
         this.A.e(false);
         this.A.g(16777215);
         int ☃ = w;
         w = -1;
         this.b(yz.a[☃]);
         this.E = new ayt(this.j);
         this.j.h.bj.a(this.E);
      } else {
         this.j.a(new azc(this.j.h));
      }
   }

   @Override
   public void m() {
      super.m();
      if (this.j.h != null && this.j.h.bi != null) {
         this.j.h.bj.b(this.E);
      }

      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void a(char var1, int var2) {
      if (w != yz.g.a()) {
         if (avh.a(this.j.t.ak)) {
            this.b(yz.g);
         } else {
            super.a(☃, ☃);
         }
      } else {
         if (this.D) {
            this.D = false;
            this.A.a("");
         }

         if (!this.b(☃)) {
            if (this.A.a(☃, ☃)) {
               this.h();
            } else {
               super.a(☃, ☃);
            }
         }
      }
   }

   private void h() {
      ayu.a ☃ = (ayu.a)this.h;
      ☃.a.clear();

      for (zw ☃x : zw.e) {
         if (☃x != null && ☃x.c() != null) {
            ☃x.a(☃x, null, ☃.a);
         }
      }

      for (aci ☃xx : aci.b) {
         if (☃xx != null && ☃xx.C != null) {
            zy.cd.a(☃xx, ☃.a);
         }
      }

      Iterator<zx> ☃xxx = ☃.a.iterator();
      String ☃xxxx = this.A.b().toLowerCase();

      while (☃xxx.hasNext()) {
         zx ☃xxxxx = ☃xxx.next();
         boolean ☃xxxxxx = false;

         for (String ☃xxxxxxx : ☃xxxxx.a(this.j.h, this.j.t.y)) {
            if (a.a(☃xxxxxxx).toLowerCase().contains(☃xxxx)) {
               ☃xxxxxx = true;
               break;
            }
         }

         if (!☃xxxxxx) {
            ☃xxx.remove();
         }
      }

      this.x = 0.0F;
      ☃.a(0.0F);
   }

   @Override
   protected void b(int var1, int var2) {
      yz ☃ = yz.a[w];
      if (☃.h()) {
         bfl.k();
         this.q.a(bnq.a(☃.c()), 8, 6, 4210752);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (☃ == 0) {
         int ☃ = ☃ - this.i;
         int ☃x = ☃ - this.r;

         for (yz ☃xx : yz.a) {
            if (this.a(☃xx, ☃, ☃x)) {
               return;
            }
         }
      }

      super.a(☃, ☃, ☃);
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      if (☃ == 0) {
         int ☃ = ☃ - this.i;
         int ☃x = ☃ - this.r;

         for (yz ☃xx : yz.a) {
            if (this.a(☃xx, ☃, ☃x)) {
               this.b(☃xx);
               return;
            }
         }
      }

      super.b(☃, ☃, ☃);
   }

   private boolean i() {
      return w != yz.m.a() && yz.a[w].j() && ((ayu.a)this.h).e();
   }

   private void b(yz var1) {
      int ☃ = w;
      w = ☃.a();
      ayu.a ☃x = (ayu.a)this.h;
      this.s.clear();
      ☃x.a.clear();
      ☃.a(☃x.a);
      if (☃ == yz.m) {
         xi ☃xx = this.j.h.bj;
         if (this.B == null) {
            this.B = ☃x.c;
         }

         ☃x.c = Lists.newArrayList();

         for (int ☃xxx = 0; ☃xxx < ☃xx.c.size(); ☃xxx++) {
            yg ☃xxxx = new ayu.b(☃xx.c.get(☃xxx), ☃xxx);
            ☃x.c.add(☃xxxx);
            if (☃xxx >= 5 && ☃xxx < 9) {
               int ☃xxxxx = ☃xxx - 5;
               int ☃xxxxxx = ☃xxxxx / 2;
               int ☃xxxxxxx = ☃xxxxx % 2;
               ☃xxxx.f = 9 + ☃xxxxxx * 54;
               ☃xxxx.g = 6 + ☃xxxxxxx * 27;
            } else if (☃xxx >= 0 && ☃xxx < 5) {
               ☃xxxx.g = -2000;
               ☃xxxx.f = -2000;
            } else if (☃xxx < ☃xx.c.size()) {
               int ☃xxxxx = ☃xxx - 9;
               int ☃xxxxxx = ☃xxxxx % 9;
               int ☃xxxxxxx = ☃xxxxx / 9;
               ☃xxxx.f = 9 + ☃xxxxxx * 18;
               if (☃xxx >= 36) {
                  ☃xxxx.g = 112;
               } else {
                  ☃xxxx.g = 54 + ☃xxxxxxx * 18;
               }
            }
         }

         this.C = new yg(v, 0, 173, 112);
         ☃x.c.add(this.C);
      } else if (☃ == yz.m.a()) {
         ☃x.c = this.B;
         this.B = null;
      }

      if (this.A != null) {
         if (☃ == yz.g) {
            this.A.e(true);
            this.A.d(false);
            this.A.b(true);
            this.A.a("");
            this.h();
         } else {
            this.A.e(false);
            this.A.d(true);
            this.A.b(false);
         }
      }

      this.x = 0.0F;
      ☃x.a(0.0F);
   }

   @Override
   public void k() {
      super.k();
      int ☃ = Mouse.getEventDWheel();
      if (☃ != 0 && this.i()) {
         int ☃x = ((ayu.a)this.h).a.size() / 9 - 5;
         if (☃ > 0) {
            ☃ = 1;
         }

         if (☃ < 0) {
            ☃ = -1;
         }

         this.x = (float)(this.x - (double)☃ / ☃x);
         this.x = ns.a(this.x, 0.0F, 1.0F);
         ((ayu.a)this.h).a(this.x);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      boolean ☃ = Mouse.isButtonDown(0);
      int ☃x = this.i;
      int ☃xx = this.r;
      int ☃xxx = ☃x + 175;
      int ☃xxxx = ☃xx + 18;
      int ☃xxxxx = ☃xxx + 14;
      int ☃xxxxxx = ☃xxxx + 112;
      if (!this.z && ☃ && ☃ >= ☃xxx && ☃ >= ☃xxxx && ☃ < ☃xxxxx && ☃ < ☃xxxxxx) {
         this.y = this.i();
      }

      if (!☃) {
         this.y = false;
      }

      this.z = ☃;
      if (this.y) {
         this.x = (☃ - ☃xxxx - 7.5F) / (☃xxxxxx - ☃xxxx - 15.0F);
         this.x = ns.a(this.x, 0.0F, 1.0F);
         ((ayu.a)this.h).a(this.x);
      }

      super.a(☃, ☃, ☃);

      for (yz ☃xxxxxxx : yz.a) {
         if (this.b(☃xxxxxxx, ☃, ☃)) {
            break;
         }
      }

      if (this.C != null && w == yz.m.a() && this.c(this.C.f, this.C.g, 16, 16, ☃, ☃)) {
         this.a(bnq.a("inventory.binSlot"), ☃, ☃);
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.f();
   }

   @Override
   protected void a(zx var1, int var2, int var3) {
      if (w == yz.g.a()) {
         List<String> ☃ = ☃.a(this.j.h, this.j.t.y);
         yz ☃x = ☃.b().c();
         if (☃x == null && ☃.b() == zy.cd) {
            Map<Integer, Integer> ☃xx = ack.a(☃);
            if (☃xx.size() == 1) {
               aci ☃xxx = aci.c(☃xx.keySet().iterator().next());

               for (yz ☃xxxx : yz.a) {
                  if (☃xxxx.a(☃xxx.C)) {
                     ☃x = ☃xxxx;
                     break;
                  }
               }
            }
         }

         if (☃x != null) {
            ☃.add(1, "" + a.r + a.j + bnq.a(☃x.c()));
         }

         for (int ☃xx = 0; ☃xx < ☃.size(); ☃xx++) {
            if (☃xx == 0) {
               ☃.set(☃xx, ☃.u().e + ☃.get(☃xx));
            } else {
               ☃.set(☃xx, a.h + ☃.get(☃xx));
            }
         }

         this.a(☃, ☃, ☃);
      } else {
         super.a(☃, ☃, ☃);
      }
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      avc.c();
      yz ☃ = yz.a[w];

      for (yz ☃x : yz.a) {
         this.j.P().a(u);
         if (☃x.a() != w) {
            this.a(☃x);
         }
      }

      this.j.P().a(new jy("textures/gui/container/creative_inventory/tab_" + ☃.g()));
      this.b(this.i, this.r, 0, 0, this.f, this.g);
      this.A.g();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      int ☃xx = this.i + 175;
      int ☃xxx = this.r + 18;
      int ☃xxxx = ☃xxx + 112;
      this.j.P().a(u);
      if (☃.j()) {
         this.b(☃xx, ☃xxx + (int)((☃xxxx - ☃xxx - 17) * this.x), 232 + (this.i() ? 0 : 12), 0, 12, 15);
      }

      this.a(☃);
      if (☃ == yz.m) {
         azc.a(this.i + 43, this.r + 45, 20, this.i + 43 - ☃, this.r + 45 - 30 - ☃, this.j.h);
      }
   }

   protected boolean a(yz var1, int var2, int var3) {
      int ☃ = ☃.l();
      int ☃x = 28 * ☃;
      int ☃xx = 0;
      if (☃ == 5) {
         ☃x = this.f - 28 + 2;
      } else if (☃ > 0) {
         ☃x += ☃;
      }

      if (☃.m()) {
         ☃xx -= 32;
      } else {
         ☃xx += this.g;
      }

      return ☃ >= ☃x && ☃ <= ☃x + 28 && ☃ >= ☃xx && ☃ <= ☃xx + 32;
   }

   protected boolean b(yz var1, int var2, int var3) {
      int ☃ = ☃.l();
      int ☃x = 28 * ☃;
      int ☃xx = 0;
      if (☃ == 5) {
         ☃x = this.f - 28 + 2;
      } else if (☃ > 0) {
         ☃x += ☃;
      }

      if (☃.m()) {
         ☃xx -= 32;
      } else {
         ☃xx += this.g;
      }

      if (this.c(☃x + 3, ☃xx + 3, 23, 27, ☃, ☃)) {
         this.a(bnq.a(☃.c()), ☃, ☃);
         return true;
      } else {
         return false;
      }
   }

   protected void a(yz var1) {
      boolean ☃ = ☃.a() == w;
      boolean ☃x = ☃.m();
      int ☃xx = ☃.l();
      int ☃xxx = ☃xx * 28;
      int ☃xxxx = 0;
      int ☃xxxxx = this.i + 28 * ☃xx;
      int ☃xxxxxx = this.r;
      int ☃xxxxxxx = 32;
      if (☃) {
         ☃xxxx += 32;
      }

      if (☃xx == 5) {
         ☃xxxxx = this.i + this.f - 28;
      } else if (☃xx > 0) {
         ☃xxxxx += ☃xx;
      }

      if (☃x) {
         ☃xxxxxx -= 28;
      } else {
         ☃xxxx += 64;
         ☃xxxxxx += this.g - 4;
      }

      bfl.f();
      this.b(☃xxxxx, ☃xxxxxx, ☃xxx, ☃xxxx, 28, ☃xxxxxxx);
      this.e = 100.0F;
      this.k.a = 100.0F;
      ☃xxxxx += 6;
      ☃xxxxxx += 8 + (☃x ? 1 : -1);
      bfl.e();
      bfl.B();
      zx ☃xxxxxxxx = ☃.d();
      this.k.b(☃xxxxxxxx, ☃xxxxx, ☃xxxxxx);
      this.k.a(this.q, ☃xxxxxxxx, ☃xxxxx, ☃xxxxxx);
      bfl.f();
      this.k.a = 0.0F;
      this.e = 0.0F;
   }

   @Override
   protected void a(avs var1) {
      if (☃.k == 0) {
         this.j.a(new aye(this, this.j.h.x()));
      }

      if (☃.k == 1) {
         this.j.a(new ayf(this, this.j.h.x()));
      }
   }

   public int f() {
      return w;
   }

   static class a extends xi {
      public List<zx> a = Lists.newArrayList();

      public a(wn var1) {
         wm ☃ = ☃.bi;

         for (int ☃x = 0; ☃x < 5; ☃x++) {
            for (int ☃xx = 0; ☃xx < 9; ☃xx++) {
               this.a(new yg(ayu.v, ☃x * 9 + ☃xx, 9 + ☃xx * 18, 18 + ☃x * 18));
            }
         }

         for (int ☃x = 0; ☃x < 9; ☃x++) {
            this.a(new yg(☃, ☃x, 9 + ☃x * 18, 112));
         }

         this.a(0.0F);
      }

      @Override
      public boolean a(wn var1) {
         return true;
      }

      public void a(float var1) {
         int ☃ = (this.a.size() + 9 - 1) / 9 - 5;
         int ☃x = (int)(☃ * ☃ + 0.5);
         if (☃x < 0) {
            ☃x = 0;
         }

         for (int ☃xx = 0; ☃xx < 5; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx < 9; ☃xxx++) {
               int ☃xxxx = ☃xxx + (☃xx + ☃x) * 9;
               if (☃xxxx >= 0 && ☃xxxx < this.a.size()) {
                  ayu.v.a(☃xxx + ☃xx * 9, this.a.get(☃xxxx));
               } else {
                  ayu.v.a(☃xxx + ☃xx * 9, null);
               }
            }
         }
      }

      public boolean e() {
         return this.a.size() > 45;
      }

      @Override
      protected void a(int var1, int var2, boolean var3, wn var4) {
      }

      @Override
      public zx b(wn var1, int var2) {
         if (☃ >= this.c.size() - 9 && ☃ < this.c.size()) {
            yg ☃ = this.c.get(☃);
            if (☃ != null && ☃.e()) {
               ☃.d(null);
            }
         }

         return null;
      }

      @Override
      public boolean a(zx var1, yg var2) {
         return ☃.g > 90;
      }

      @Override
      public boolean b(yg var1) {
         return ☃.d instanceof wm || ☃.g > 90 && ☃.f <= 162;
      }
   }

   class b extends yg {
      private final yg b;

      public b(yg var2, int var3) {
         super(☃.d, ☃, 0, 0);
         this.b = ☃;
      }

      @Override
      public void a(wn var1, zx var2) {
         this.b.a(☃, ☃);
      }

      @Override
      public boolean a(zx var1) {
         return this.b.a(☃);
      }

      @Override
      public zx d() {
         return this.b.d();
      }

      @Override
      public boolean e() {
         return this.b.e();
      }

      @Override
      public void d(zx var1) {
         this.b.d(☃);
      }

      @Override
      public void f() {
         this.b.f();
      }

      @Override
      public int a() {
         return this.b.a();
      }

      @Override
      public int b(zx var1) {
         return this.b.b(☃);
      }

      @Override
      public String c() {
         return this.b.c();
      }

      @Override
      public zx a(int var1) {
         return this.b.a(☃);
      }

      @Override
      public boolean a(og var1, int var2) {
         return this.b.a(☃, ☃);
      }
   }
}
