import org.lwjgl.input.Mouse;

public abstract class awi {
   protected final ave a;
   protected int b;
   protected int c;
   protected int d;
   protected int e;
   protected int f;
   protected int g;
   protected final int h;
   private int u;
   private int v;
   protected int i;
   protected int j;
   protected boolean k = true;
   protected int l = -2;
   protected float m;
   protected float n;
   protected int o = -1;
   protected long p;
   protected boolean q = true;
   protected boolean r = true;
   protected boolean s;
   protected int t;
   private boolean w = true;

   public awi(ave var1, int var2, int var3, int var4, int var5, int var6) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.h = snowman;
      this.g = 0;
      this.f = snowman;
   }

   public void a(int var1, int var2, int var3, int var4) {
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.g = 0;
      this.f = snowman;
   }

   public void b(boolean var1) {
      this.r = snowman;
   }

   protected void a(boolean var1, int var2) {
      this.s = snowman;
      this.t = snowman;
      if (!snowman) {
         this.t = 0;
      }
   }

   protected abstract int b();

   protected abstract void a(int var1, boolean var2, int var3, int var4);

   protected abstract boolean a(int var1);

   protected int k() {
      return this.b() * this.h + this.t;
   }

   protected abstract void a();

   protected void a(int var1, int var2, int var3) {
   }

   protected abstract void a(int var1, int var2, int var3, int var4, int var5, int var6);

   protected void a(int var1, int var2, bfx var3) {
   }

   protected void a(int var1, int var2) {
   }

   protected void b(int var1, int var2) {
   }

   public int c(int var1, int var2) {
      int snowman = this.g + this.b / 2 - this.c() / 2;
      int snowmanx = this.g + this.b / 2 + this.c() / 2;
      int snowmanxx = snowman - this.d - this.t + (int)this.n - 4;
      int snowmanxxx = snowmanxx / this.h;
      return snowman < this.d() && snowman >= snowman && snowman <= snowmanx && snowmanxxx >= 0 && snowmanxx >= 0 && snowmanxxx < this.b() ? snowmanxxx : -1;
   }

   public void d(int var1, int var2) {
      this.u = snowman;
      this.v = snowman;
   }

   protected void l() {
      this.n = ns.a(this.n, 0.0F, (float)this.m());
   }

   public int m() {
      return Math.max(0, this.k() - (this.e - this.d - 4));
   }

   public int n() {
      return (int)this.n;
   }

   public boolean g(int var1) {
      return snowman >= this.d && snowman <= this.e && this.i >= this.g && this.i <= this.f;
   }

   public void h(int var1) {
      this.n += snowman;
      this.l();
      this.l = -2;
   }

   public void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == this.u) {
            this.n = this.n - this.h * 2 / 3;
            this.l = -2;
            this.l();
         } else if (snowman.k == this.v) {
            this.n = this.n + this.h * 2 / 3;
            this.l = -2;
            this.l();
         }
      }
   }

   public void a(int var1, int var2, float var3) {
      if (this.q) {
         this.i = snowman;
         this.j = snowman;
         this.a();
         int snowman = this.d();
         int snowmanx = snowman + 6;
         this.l();
         bfl.f();
         bfl.n();
         bfx snowmanxx = bfx.a();
         bfd snowmanxxx = snowmanxx.c();
         this.a.P().a(avp.b);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         float snowmanxxxx = 32.0F;
         snowmanxxx.a(7, bms.i);
         snowmanxxx.b((double)this.g, (double)this.e, 0.0).a((double)(this.g / snowmanxxxx), (double)((this.e + (int)this.n) / snowmanxxxx)).b(32, 32, 32, 255).d();
         snowmanxxx.b((double)this.f, (double)this.e, 0.0).a((double)(this.f / snowmanxxxx), (double)((this.e + (int)this.n) / snowmanxxxx)).b(32, 32, 32, 255).d();
         snowmanxxx.b((double)this.f, (double)this.d, 0.0).a((double)(this.f / snowmanxxxx), (double)((this.d + (int)this.n) / snowmanxxxx)).b(32, 32, 32, 255).d();
         snowmanxxx.b((double)this.g, (double)this.d, 0.0).a((double)(this.g / snowmanxxxx), (double)((this.d + (int)this.n) / snowmanxxxx)).b(32, 32, 32, 255).d();
         snowmanxx.b();
         int snowmanxxxxx = this.g + this.b / 2 - this.c() / 2 + 2;
         int snowmanxxxxxx = this.d + 4 - (int)this.n;
         if (this.s) {
            this.a(snowmanxxxxx, snowmanxxxxxx, snowmanxx);
         }

         this.b(snowmanxxxxx, snowmanxxxxxx, snowman, snowman);
         bfl.i();
         int snowmanxxxxxxx = 4;
         this.c(0, this.d, 255, 255);
         this.c(this.e, this.c, 255, 255);
         bfl.l();
         bfl.a(770, 771, 0, 1);
         bfl.c();
         bfl.j(7425);
         bfl.x();
         snowmanxxx.a(7, bms.i);
         snowmanxxx.b((double)this.g, (double)(this.d + snowmanxxxxxxx), 0.0).a(0.0, 1.0).b(0, 0, 0, 0).d();
         snowmanxxx.b((double)this.f, (double)(this.d + snowmanxxxxxxx), 0.0).a(1.0, 1.0).b(0, 0, 0, 0).d();
         snowmanxxx.b((double)this.f, (double)this.d, 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
         snowmanxxx.b((double)this.g, (double)this.d, 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
         snowmanxx.b();
         snowmanxxx.a(7, bms.i);
         snowmanxxx.b((double)this.g, (double)this.e, 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
         snowmanxxx.b((double)this.f, (double)this.e, 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
         snowmanxxx.b((double)this.f, (double)(this.e - snowmanxxxxxxx), 0.0).a(1.0, 0.0).b(0, 0, 0, 0).d();
         snowmanxxx.b((double)this.g, (double)(this.e - snowmanxxxxxxx), 0.0).a(0.0, 0.0).b(0, 0, 0, 0).d();
         snowmanxx.b();
         int snowmanxxxxxxxx = this.m();
         if (snowmanxxxxxxxx > 0) {
            int snowmanxxxxxxxxx = (this.e - this.d) * (this.e - this.d) / this.k();
            snowmanxxxxxxxxx = ns.a(snowmanxxxxxxxxx, 32, this.e - this.d - 8);
            int snowmanxxxxxxxxxx = (int)this.n * (this.e - this.d - snowmanxxxxxxxxx) / snowmanxxxxxxxx + this.d;
            if (snowmanxxxxxxxxxx < this.d) {
               snowmanxxxxxxxxxx = this.d;
            }

            snowmanxxx.a(7, bms.i);
            snowmanxxx.b((double)snowman, (double)this.e, 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxx.b((double)snowmanx, (double)this.e, 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxx.b((double)snowmanx, (double)this.d, 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
            snowmanxxx.b((double)snowman, (double)this.d, 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
            snowmanxx.b();
            snowmanxxx.a(7, bms.i);
            snowmanxxx.b((double)snowman, (double)(snowmanxxxxxxxxxx + snowmanxxxxxxxxx), 0.0).a(0.0, 1.0).b(128, 128, 128, 255).d();
            snowmanxxx.b((double)snowmanx, (double)(snowmanxxxxxxxxxx + snowmanxxxxxxxxx), 0.0).a(1.0, 1.0).b(128, 128, 128, 255).d();
            snowmanxxx.b((double)snowmanx, (double)snowmanxxxxxxxxxx, 0.0).a(1.0, 0.0).b(128, 128, 128, 255).d();
            snowmanxxx.b((double)snowman, (double)snowmanxxxxxxxxxx, 0.0).a(0.0, 0.0).b(128, 128, 128, 255).d();
            snowmanxx.b();
            snowmanxxx.a(7, bms.i);
            snowmanxxx.b((double)snowman, (double)(snowmanxxxxxxxxxx + snowmanxxxxxxxxx - 1), 0.0).a(0.0, 1.0).b(192, 192, 192, 255).d();
            snowmanxxx.b((double)(snowmanx - 1), (double)(snowmanxxxxxxxxxx + snowmanxxxxxxxxx - 1), 0.0).a(1.0, 1.0).b(192, 192, 192, 255).d();
            snowmanxxx.b((double)(snowmanx - 1), (double)snowmanxxxxxxxxxx, 0.0).a(1.0, 0.0).b(192, 192, 192, 255).d();
            snowmanxxx.b((double)snowman, (double)snowmanxxxxxxxxxx, 0.0).a(0.0, 0.0).b(192, 192, 192, 255).d();
            snowmanxx.b();
         }

         this.b(snowman, snowman);
         bfl.w();
         bfl.j(7424);
         bfl.d();
         bfl.k();
      }
   }

   public void p() {
      if (this.g(this.j)) {
         if (Mouse.getEventButton() == 0 && Mouse.getEventButtonState() && this.j >= this.d && this.j <= this.e) {
            int snowman = (this.b - this.c()) / 2;
            int snowmanx = (this.b + this.c()) / 2;
            int snowmanxx = this.j - this.d - this.t + (int)this.n - 4;
            int snowmanxxx = snowmanxx / this.h;
            if (snowmanxxx < this.b() && this.i >= snowman && this.i <= snowmanx && snowmanxxx >= 0 && snowmanxx >= 0) {
               this.a(snowmanxxx, false, this.i, this.j);
               this.o = snowmanxxx;
            } else if (this.i >= snowman && this.i <= snowmanx && snowmanxx < 0) {
               this.a(this.i - snowman, this.j - this.d + (int)this.n - 4);
            }
         }

         if (!Mouse.isButtonDown(0) || !this.q()) {
            this.l = -1;
         } else if (this.l == -1) {
            boolean snowman = true;
            if (this.j >= this.d && this.j <= this.e) {
               int snowmanx = (this.b - this.c()) / 2;
               int snowmanxx = (this.b + this.c()) / 2;
               int snowmanxxx = this.j - this.d - this.t + (int)this.n - 4;
               int snowmanxxxx = snowmanxxx / this.h;
               if (snowmanxxxx < this.b() && this.i >= snowmanx && this.i <= snowmanxx && snowmanxxxx >= 0 && snowmanxxx >= 0) {
                  boolean snowmanxxxxx = snowmanxxxx == this.o && ave.J() - this.p < 250L;
                  this.a(snowmanxxxx, snowmanxxxxx, this.i, this.j);
                  this.o = snowmanxxxx;
                  this.p = ave.J();
               } else if (this.i >= snowmanx && this.i <= snowmanxx && snowmanxxx < 0) {
                  this.a(this.i - snowmanx, this.j - this.d + (int)this.n - 4);
                  snowman = false;
               }

               int snowmanxxxxx = this.d();
               int snowmanxxxxxx = snowmanxxxxx + 6;
               if (this.i >= snowmanxxxxx && this.i <= snowmanxxxxxx) {
                  this.m = -1.0F;
                  int snowmanxxxxxxx = this.m();
                  if (snowmanxxxxxxx < 1) {
                     snowmanxxxxxxx = 1;
                  }

                  int snowmanxxxxxxxx = (int)((float)((this.e - this.d) * (this.e - this.d)) / this.k());
                  snowmanxxxxxxxx = ns.a(snowmanxxxxxxxx, 32, this.e - this.d - 8);
                  this.m = this.m / ((float)(this.e - this.d - snowmanxxxxxxxx) / snowmanxxxxxxx);
               } else {
                  this.m = 1.0F;
               }

               if (snowman) {
                  this.l = this.j;
               } else {
                  this.l = -2;
               }
            } else {
               this.l = -2;
            }
         } else if (this.l >= 0) {
            this.n = this.n - (this.j - this.l) * this.m;
            this.l = this.j;
         }

         int snowman = Mouse.getEventDWheel();
         if (snowman != 0) {
            if (snowman > 0) {
               snowman = -1;
            } else if (snowman < 0) {
               snowman = 1;
            }

            this.n = this.n + snowman * this.h / 2;
         }
      }
   }

   public void d(boolean var1) {
      this.w = snowman;
   }

   public boolean q() {
      return this.w;
   }

   public int c() {
      return 220;
   }

   protected void b(int var1, int var2, int var3, int var4) {
      int snowman = this.b();
      bfx snowmanx = bfx.a();
      bfd snowmanxx = snowmanx.c();

      for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
         int snowmanxxxx = snowman + snowmanxxx * this.h + this.t;
         int snowmanxxxxx = this.h - 4;
         if (snowmanxxxx > this.e || snowmanxxxx + snowmanxxxxx < this.d) {
            this.a(snowmanxxx, snowman, snowmanxxxx);
         }

         if (this.r && this.a(snowmanxxx)) {
            int snowmanxxxxxx = this.g + (this.b / 2 - this.c() / 2);
            int snowmanxxxxxxx = this.g + this.b / 2 + this.c() / 2;
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.x();
            snowmanxx.a(7, bms.i);
            snowmanxx.b((double)snowmanxxxxxx, (double)(snowmanxxxx + snowmanxxxxx + 2), 0.0).a(0.0, 1.0).b(128, 128, 128, 255).d();
            snowmanxx.b((double)snowmanxxxxxxx, (double)(snowmanxxxx + snowmanxxxxx + 2), 0.0).a(1.0, 1.0).b(128, 128, 128, 255).d();
            snowmanxx.b((double)snowmanxxxxxxx, (double)(snowmanxxxx - 2), 0.0).a(1.0, 0.0).b(128, 128, 128, 255).d();
            snowmanxx.b((double)snowmanxxxxxx, (double)(snowmanxxxx - 2), 0.0).a(0.0, 0.0).b(128, 128, 128, 255).d();
            snowmanxx.b((double)(snowmanxxxxxx + 1), (double)(snowmanxxxx + snowmanxxxxx + 1), 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxx.b((double)(snowmanxxxxxxx - 1), (double)(snowmanxxxx + snowmanxxxxx + 1), 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxx.b((double)(snowmanxxxxxxx - 1), (double)(snowmanxxxx - 1), 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
            snowmanxx.b((double)(snowmanxxxxxx + 1), (double)(snowmanxxxx - 1), 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
            snowmanx.b();
            bfl.w();
         }

         this.a(snowmanxxx, snowman, snowmanxxxx, snowmanxxxxx, snowman, snowman);
      }
   }

   protected int d() {
      return this.b / 2 + 124;
   }

   protected void c(int var1, int var2, int var3, int var4) {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      this.a.P().a(avp.b);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float snowmanxx = 32.0F;
      snowmanx.a(7, bms.i);
      snowmanx.b((double)this.g, (double)snowman, 0.0).a(0.0, (double)(snowman / 32.0F)).b(64, 64, 64, snowman).d();
      snowmanx.b((double)(this.g + this.b), (double)snowman, 0.0).a((double)(this.b / 32.0F), (double)(snowman / 32.0F)).b(64, 64, 64, snowman).d();
      snowmanx.b((double)(this.g + this.b), (double)snowman, 0.0).a((double)(this.b / 32.0F), (double)(snowman / 32.0F)).b(64, 64, 64, snowman).d();
      snowmanx.b((double)this.g, (double)snowman, 0.0).a(0.0, (double)(snowman / 32.0F)).b(64, 64, 64, snowman).d();
      snowman.b();
   }

   public void i(int var1) {
      this.g = snowman;
      this.f = snowman + this.b;
   }

   public int r() {
      return this.h;
   }
}
