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
      super(new ayu.a(snowman));
      snowman.bk = this.h;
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
      boolean snowman = snowman == 1;
      snowman = snowman == -999 && snowman == 0 ? 4 : snowman;
      if (snowman == null && w != yz.m.a() && snowman != 5) {
         wm snowmanx = this.j.h.bi;
         if (snowmanx.p() != null) {
            if (snowman == 0) {
               this.j.h.a(snowmanx.p(), true);
               this.j.c.a(snowmanx.p());
               snowmanx.b(null);
            }

            if (snowman == 1) {
               zx snowmanxx = snowmanx.p().a(1);
               this.j.h.a(snowmanxx, true);
               this.j.c.a(snowmanxx);
               if (snowmanx.p().b == 0) {
                  snowmanx.b(null);
               }
            }
         }
      } else if (snowman == this.C && snowman) {
         for (int snowmanx = 0; snowmanx < this.j.h.bj.a().size(); snowmanx++) {
            this.j.c.a(null, snowmanx);
         }
      } else if (w == yz.m.a()) {
         if (snowman == this.C) {
            this.j.h.bi.b(null);
         } else if (snowman == 4 && snowman != null && snowman.e()) {
            zx snowmanx = snowman.a(snowman == 0 ? 1 : snowman.d().c());
            this.j.h.a(snowmanx, true);
            this.j.c.a(snowmanx);
         } else if (snowman == 4 && this.j.h.bi.p() != null) {
            this.j.h.a(this.j.h.bi.p(), true);
            this.j.c.a(this.j.h.bi.p());
            this.j.h.bi.b(null);
         } else {
            this.j.h.bj.a(snowman == null ? snowman : ((ayu.b)snowman).b.e, snowman, snowman, this.j.h);
            this.j.h.bj.b();
         }
      } else if (snowman != 5 && snowman.d == v) {
         wm snowmanx = this.j.h.bi;
         zx snowmanxx = snowmanx.p();
         zx snowmanxxx = snowman.d();
         if (snowman == 2) {
            if (snowmanxxx != null && snowman >= 0 && snowman < 9) {
               zx snowmanxxxx = snowmanxxx.k();
               snowmanxxxx.b = snowmanxxxx.c();
               this.j.h.bi.a(snowman, snowmanxxxx);
               this.j.h.bj.b();
            }

            return;
         }

         if (snowman == 3) {
            if (snowmanx.p() == null && snowman.e()) {
               zx snowmanxxxx = snowman.d().k();
               snowmanxxxx.b = snowmanxxxx.c();
               snowmanx.b(snowmanxxxx);
            }

            return;
         }

         if (snowman == 4) {
            if (snowmanxxx != null) {
               zx snowmanxxxx = snowmanxxx.k();
               snowmanxxxx.b = snowman == 0 ? 1 : snowmanxxxx.c();
               this.j.h.a(snowmanxxxx, true);
               this.j.c.a(snowmanxxxx);
            }

            return;
         }

         if (snowmanxx != null && snowmanxxx != null && snowmanxx.a(snowmanxxx)) {
            if (snowman == 0) {
               if (snowman) {
                  snowmanxx.b = snowmanxx.c();
               } else if (snowmanxx.b < snowmanxx.c()) {
                  snowmanxx.b++;
               }
            } else if (snowmanxx.b <= 1) {
               snowmanx.b(null);
            } else {
               snowmanxx.b--;
            }
         } else if (snowmanxxx != null && snowmanxx == null) {
            snowmanx.b(zx.b(snowmanxxx));
            snowmanxx = snowmanx.p();
            if (snowman) {
               snowmanxx.b = snowmanxx.c();
            }
         } else {
            snowmanx.b(null);
         }
      } else {
         this.h.a(snowman == null ? snowman : snowman.e, snowman, snowman, this.j.h);
         if (xi.c(snowman) == 2) {
            for (int snowmanxxxx = 0; snowmanxxxx < 9; snowmanxxxx++) {
               this.j.c.a(this.h.a(45 + snowmanxxxx).d(), 36 + snowmanxxxx);
            }
         } else if (snowman != null) {
            zx snowmanxxxx = this.h.a(snowman.e).d();
            this.j.c.a(snowmanxxxx, snowman.e - this.h.c.size() + 9 + 36);
         }
      }
   }

   @Override
   protected void a() {
      int snowman = this.i;
      super.a();
      if (this.A != null && this.i != snowman) {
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
         int snowman = w;
         w = -1;
         this.b(yz.a[snowman]);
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
            super.a(snowman, snowman);
         }
      } else {
         if (this.D) {
            this.D = false;
            this.A.a("");
         }

         if (!this.b(snowman)) {
            if (this.A.a(snowman, snowman)) {
               this.h();
            } else {
               super.a(snowman, snowman);
            }
         }
      }
   }

   private void h() {
      ayu.a snowman = (ayu.a)this.h;
      snowman.a.clear();

      for (zw snowmanx : zw.e) {
         if (snowmanx != null && snowmanx.c() != null) {
            snowmanx.a(snowmanx, null, snowman.a);
         }
      }

      for (aci snowmanxx : aci.b) {
         if (snowmanxx != null && snowmanxx.C != null) {
            zy.cd.a(snowmanxx, snowman.a);
         }
      }

      Iterator<zx> snowmanxxx = snowman.a.iterator();
      String snowmanxxxx = this.A.b().toLowerCase();

      while (snowmanxxx.hasNext()) {
         zx snowmanxxxxx = snowmanxxx.next();
         boolean snowmanxxxxxx = false;

         for (String snowmanxxxxxxx : snowmanxxxxx.a(this.j.h, this.j.t.y)) {
            if (a.a(snowmanxxxxxxx).toLowerCase().contains(snowmanxxxx)) {
               snowmanxxxxxx = true;
               break;
            }
         }

         if (!snowmanxxxxxx) {
            snowmanxxx.remove();
         }
      }

      this.x = 0.0F;
      snowman.a(0.0F);
   }

   @Override
   protected void b(int var1, int var2) {
      yz snowman = yz.a[w];
      if (snowman.h()) {
         bfl.k();
         this.q.a(bnq.a(snowman.c()), 8, 6, 4210752);
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (snowman == 0) {
         int snowman = snowman - this.i;
         int snowmanx = snowman - this.r;

         for (yz snowmanxx : yz.a) {
            if (this.a(snowmanxx, snowman, snowmanx)) {
               return;
            }
         }
      }

      super.a(snowman, snowman, snowman);
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      if (snowman == 0) {
         int snowman = snowman - this.i;
         int snowmanx = snowman - this.r;

         for (yz snowmanxx : yz.a) {
            if (this.a(snowmanxx, snowman, snowmanx)) {
               this.b(snowmanxx);
               return;
            }
         }
      }

      super.b(snowman, snowman, snowman);
   }

   private boolean i() {
      return w != yz.m.a() && yz.a[w].j() && ((ayu.a)this.h).e();
   }

   private void b(yz var1) {
      int snowman = w;
      w = snowman.a();
      ayu.a snowmanx = (ayu.a)this.h;
      this.s.clear();
      snowmanx.a.clear();
      snowman.a(snowmanx.a);
      if (snowman == yz.m) {
         xi snowmanxx = this.j.h.bj;
         if (this.B == null) {
            this.B = snowmanx.c;
         }

         snowmanx.c = Lists.newArrayList();

         for (int snowmanxxx = 0; snowmanxxx < snowmanxx.c.size(); snowmanxxx++) {
            yg snowmanxxxx = new ayu.b(snowmanxx.c.get(snowmanxxx), snowmanxxx);
            snowmanx.c.add(snowmanxxxx);
            if (snowmanxxx >= 5 && snowmanxxx < 9) {
               int snowmanxxxxx = snowmanxxx - 5;
               int snowmanxxxxxx = snowmanxxxxx / 2;
               int snowmanxxxxxxx = snowmanxxxxx % 2;
               snowmanxxxx.f = 9 + snowmanxxxxxx * 54;
               snowmanxxxx.g = 6 + snowmanxxxxxxx * 27;
            } else if (snowmanxxx >= 0 && snowmanxxx < 5) {
               snowmanxxxx.g = -2000;
               snowmanxxxx.f = -2000;
            } else if (snowmanxxx < snowmanxx.c.size()) {
               int snowmanxxxxx = snowmanxxx - 9;
               int snowmanxxxxxx = snowmanxxxxx % 9;
               int snowmanxxxxxxx = snowmanxxxxx / 9;
               snowmanxxxx.f = 9 + snowmanxxxxxx * 18;
               if (snowmanxxx >= 36) {
                  snowmanxxxx.g = 112;
               } else {
                  snowmanxxxx.g = 54 + snowmanxxxxxxx * 18;
               }
            }
         }

         this.C = new yg(v, 0, 173, 112);
         snowmanx.c.add(this.C);
      } else if (snowman == yz.m.a()) {
         snowmanx.c = this.B;
         this.B = null;
      }

      if (this.A != null) {
         if (snowman == yz.g) {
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
      snowmanx.a(0.0F);
   }

   @Override
   public void k() {
      super.k();
      int snowman = Mouse.getEventDWheel();
      if (snowman != 0 && this.i()) {
         int snowmanx = ((ayu.a)this.h).a.size() / 9 - 5;
         if (snowman > 0) {
            snowman = 1;
         }

         if (snowman < 0) {
            snowman = -1;
         }

         this.x = (float)(this.x - (double)snowman / snowmanx);
         this.x = ns.a(this.x, 0.0F, 1.0F);
         ((ayu.a)this.h).a(this.x);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      boolean snowman = Mouse.isButtonDown(0);
      int snowmanx = this.i;
      int snowmanxx = this.r;
      int snowmanxxx = snowmanx + 175;
      int snowmanxxxx = snowmanxx + 18;
      int snowmanxxxxx = snowmanxxx + 14;
      int snowmanxxxxxx = snowmanxxxx + 112;
      if (!this.z && snowman && snowman >= snowmanxxx && snowman >= snowmanxxxx && snowman < snowmanxxxxx && snowman < snowmanxxxxxx) {
         this.y = this.i();
      }

      if (!snowman) {
         this.y = false;
      }

      this.z = snowman;
      if (this.y) {
         this.x = (snowman - snowmanxxxx - 7.5F) / (snowmanxxxxxx - snowmanxxxx - 15.0F);
         this.x = ns.a(this.x, 0.0F, 1.0F);
         ((ayu.a)this.h).a(this.x);
      }

      super.a(snowman, snowman, snowman);

      for (yz snowmanxxxxxxx : yz.a) {
         if (this.b(snowmanxxxxxxx, snowman, snowman)) {
            break;
         }
      }

      if (this.C != null && w == yz.m.a() && this.c(this.C.f, this.C.g, 16, 16, snowman, snowman)) {
         this.a(bnq.a("inventory.binSlot"), snowman, snowman);
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.f();
   }

   @Override
   protected void a(zx var1, int var2, int var3) {
      if (w == yz.g.a()) {
         List<String> snowman = snowman.a(this.j.h, this.j.t.y);
         yz snowmanx = snowman.b().c();
         if (snowmanx == null && snowman.b() == zy.cd) {
            Map<Integer, Integer> snowmanxx = ack.a(snowman);
            if (snowmanxx.size() == 1) {
               aci snowmanxxx = aci.c(snowmanxx.keySet().iterator().next());

               for (yz snowmanxxxx : yz.a) {
                  if (snowmanxxxx.a(snowmanxxx.C)) {
                     snowmanx = snowmanxxxx;
                     break;
                  }
               }
            }
         }

         if (snowmanx != null) {
            snowman.add(1, "" + a.r + a.j + bnq.a(snowmanx.c()));
         }

         for (int snowmanxx = 0; snowmanxx < snowman.size(); snowmanxx++) {
            if (snowmanxx == 0) {
               snowman.set(snowmanxx, snowman.u().e + snowman.get(snowmanxx));
            } else {
               snowman.set(snowmanxx, a.h + snowman.get(snowmanxx));
            }
         }

         this.a(snowman, snowman, snowman);
      } else {
         super.a(snowman, snowman, snowman);
      }
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      avc.c();
      yz snowman = yz.a[w];

      for (yz snowmanx : yz.a) {
         this.j.P().a(u);
         if (snowmanx.a() != w) {
            this.a(snowmanx);
         }
      }

      this.j.P().a(new jy("textures/gui/container/creative_inventory/tab_" + snowman.g()));
      this.b(this.i, this.r, 0, 0, this.f, this.g);
      this.A.g();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      int snowmanxx = this.i + 175;
      int snowmanxxx = this.r + 18;
      int snowmanxxxx = snowmanxxx + 112;
      this.j.P().a(u);
      if (snowman.j()) {
         this.b(snowmanxx, snowmanxxx + (int)((snowmanxxxx - snowmanxxx - 17) * this.x), 232 + (this.i() ? 0 : 12), 0, 12, 15);
      }

      this.a(snowman);
      if (snowman == yz.m) {
         azc.a(this.i + 43, this.r + 45, 20, this.i + 43 - snowman, this.r + 45 - 30 - snowman, this.j.h);
      }
   }

   protected boolean a(yz var1, int var2, int var3) {
      int snowman = snowman.l();
      int snowmanx = 28 * snowman;
      int snowmanxx = 0;
      if (snowman == 5) {
         snowmanx = this.f - 28 + 2;
      } else if (snowman > 0) {
         snowmanx += snowman;
      }

      if (snowman.m()) {
         snowmanxx -= 32;
      } else {
         snowmanxx += this.g;
      }

      return snowman >= snowmanx && snowman <= snowmanx + 28 && snowman >= snowmanxx && snowman <= snowmanxx + 32;
   }

   protected boolean b(yz var1, int var2, int var3) {
      int snowman = snowman.l();
      int snowmanx = 28 * snowman;
      int snowmanxx = 0;
      if (snowman == 5) {
         snowmanx = this.f - 28 + 2;
      } else if (snowman > 0) {
         snowmanx += snowman;
      }

      if (snowman.m()) {
         snowmanxx -= 32;
      } else {
         snowmanxx += this.g;
      }

      if (this.c(snowmanx + 3, snowmanxx + 3, 23, 27, snowman, snowman)) {
         this.a(bnq.a(snowman.c()), snowman, snowman);
         return true;
      } else {
         return false;
      }
   }

   protected void a(yz var1) {
      boolean snowman = snowman.a() == w;
      boolean snowmanx = snowman.m();
      int snowmanxx = snowman.l();
      int snowmanxxx = snowmanxx * 28;
      int snowmanxxxx = 0;
      int snowmanxxxxx = this.i + 28 * snowmanxx;
      int snowmanxxxxxx = this.r;
      int snowmanxxxxxxx = 32;
      if (snowman) {
         snowmanxxxx += 32;
      }

      if (snowmanxx == 5) {
         snowmanxxxxx = this.i + this.f - 28;
      } else if (snowmanxx > 0) {
         snowmanxxxxx += snowmanxx;
      }

      if (snowmanx) {
         snowmanxxxxxx -= 28;
      } else {
         snowmanxxxx += 64;
         snowmanxxxxxx += this.g - 4;
      }

      bfl.f();
      this.b(snowmanxxxxx, snowmanxxxxxx, snowmanxxx, snowmanxxxx, 28, snowmanxxxxxxx);
      this.e = 100.0F;
      this.k.a = 100.0F;
      snowmanxxxxx += 6;
      snowmanxxxxxx += 8 + (snowmanx ? 1 : -1);
      bfl.e();
      bfl.B();
      zx snowmanxxxxxxxx = snowman.d();
      this.k.b(snowmanxxxxxxxx, snowmanxxxxx, snowmanxxxxxx);
      this.k.a(this.q, snowmanxxxxxxxx, snowmanxxxxx, snowmanxxxxxx);
      bfl.f();
      this.k.a = 0.0F;
      this.e = 0.0F;
   }

   @Override
   protected void a(avs var1) {
      if (snowman.k == 0) {
         this.j.a(new aye(this, this.j.h.x()));
      }

      if (snowman.k == 1) {
         this.j.a(new ayf(this, this.j.h.x()));
      }
   }

   public int f() {
      return w;
   }

   static class a extends xi {
      public List<zx> a = Lists.newArrayList();

      public a(wn var1) {
         wm snowman = snowman.bi;

         for (int snowmanx = 0; snowmanx < 5; snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < 9; snowmanxx++) {
               this.a(new yg(ayu.v, snowmanx * 9 + snowmanxx, 9 + snowmanxx * 18, 18 + snowmanx * 18));
            }
         }

         for (int snowmanx = 0; snowmanx < 9; snowmanx++) {
            this.a(new yg(snowman, snowmanx, 9 + snowmanx * 18, 112));
         }

         this.a(0.0F);
      }

      @Override
      public boolean a(wn var1) {
         return true;
      }

      public void a(float var1) {
         int snowman = (this.a.size() + 9 - 1) / 9 - 5;
         int snowmanx = (int)(snowman * snowman + 0.5);
         if (snowmanx < 0) {
            snowmanx = 0;
         }

         for (int snowmanxx = 0; snowmanxx < 5; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx < 9; snowmanxxx++) {
               int snowmanxxxx = snowmanxxx + (snowmanxx + snowmanx) * 9;
               if (snowmanxxxx >= 0 && snowmanxxxx < this.a.size()) {
                  ayu.v.a(snowmanxxx + snowmanxx * 9, this.a.get(snowmanxxxx));
               } else {
                  ayu.v.a(snowmanxxx + snowmanxx * 9, null);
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
         if (snowman >= this.c.size() - 9 && snowman < this.c.size()) {
            yg snowman = this.c.get(snowman);
            if (snowman != null && snowman.e()) {
               snowman.d(null);
            }
         }

         return null;
      }

      @Override
      public boolean a(zx var1, yg var2) {
         return snowman.g > 90;
      }

      @Override
      public boolean b(yg var1) {
         return snowman.d instanceof wm || snowman.g > 90 && snowman.f <= 162;
      }
   }

   class b extends yg {
      private final yg b;

      public b(yg var2, int var3) {
         super(snowman.d, snowman, 0, 0);
         this.b = snowman;
      }

      @Override
      public void a(wn var1, zx var2) {
         this.b.a(snowman, snowman);
      }

      @Override
      public boolean a(zx var1) {
         return this.b.a(snowman);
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
         this.b.d(snowman);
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
         return this.b.b(snowman);
      }

      @Override
      public String c() {
         return this.b.c();
      }

      @Override
      public zx a(int var1) {
         return this.b.a(snowman);
      }

      @Override
      public boolean a(og var1, int var2) {
         return this.b.a(snowman, snowman);
      }
   }
}
