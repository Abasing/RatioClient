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
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
      this.h = ☃;
      this.g = 0;
      this.f = ☃;
   }

   public void a(int var1, int var2, int var3, int var4) {
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
      this.g = 0;
      this.f = ☃;
   }

   public void b(boolean var1) {
      this.r = ☃;
   }

   protected void a(boolean var1, int var2) {
      this.s = ☃;
      this.t = ☃;
      if (!☃) {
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
      int ☃ = this.g + this.b / 2 - this.c() / 2;
      int ☃x = this.g + this.b / 2 + this.c() / 2;
      int ☃xx = ☃ - this.d - this.t + (int)this.n - 4;
      int ☃xxx = ☃xx / this.h;
      return ☃ < this.d() && ☃ >= ☃ && ☃ <= ☃x && ☃xxx >= 0 && ☃xx >= 0 && ☃xxx < this.b() ? ☃xxx : -1;
   }

   public void d(int var1, int var2) {
      this.u = ☃;
      this.v = ☃;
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
      return ☃ >= this.d && ☃ <= this.e && this.i >= this.g && this.i <= this.f;
   }

   public void h(int var1) {
      this.n += ☃;
      this.l();
      this.l = -2;
   }

   public void a(avs var1) {
      if (☃.l) {
         if (☃.k == this.u) {
            this.n = this.n - this.h * 2 / 3;
            this.l = -2;
            this.l();
         } else if (☃.k == this.v) {
            this.n = this.n + this.h * 2 / 3;
            this.l = -2;
            this.l();
         }
      }
   }

   public void a(int var1, int var2, float var3) {
      if (this.q) {
         this.i = ☃;
         this.j = ☃;
         this.a();
         int ☃ = this.d();
         int ☃x = ☃ + 6;
         this.l();
         bfl.f();
         bfl.n();
         bfx ☃xx = bfx.a();
         bfd ☃xxx = ☃xx.c();
         this.a.P().a(avp.b);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         float ☃xxxx = 32.0F;
         ☃xxx.a(7, bms.i);
         ☃xxx.b((double)this.g, (double)this.e, 0.0).a((double)(this.g / ☃xxxx), (double)((this.e + (int)this.n) / ☃xxxx)).b(32, 32, 32, 255).d();
         ☃xxx.b((double)this.f, (double)this.e, 0.0).a((double)(this.f / ☃xxxx), (double)((this.e + (int)this.n) / ☃xxxx)).b(32, 32, 32, 255).d();
         ☃xxx.b((double)this.f, (double)this.d, 0.0).a((double)(this.f / ☃xxxx), (double)((this.d + (int)this.n) / ☃xxxx)).b(32, 32, 32, 255).d();
         ☃xxx.b((double)this.g, (double)this.d, 0.0).a((double)(this.g / ☃xxxx), (double)((this.d + (int)this.n) / ☃xxxx)).b(32, 32, 32, 255).d();
         ☃xx.b();
         int ☃xxxxx = this.g + this.b / 2 - this.c() / 2 + 2;
         int ☃xxxxxx = this.d + 4 - (int)this.n;
         if (this.s) {
            this.a(☃xxxxx, ☃xxxxxx, ☃xx);
         }

         this.b(☃xxxxx, ☃xxxxxx, ☃, ☃);
         bfl.i();
         int ☃xxxxxxx = 4;
         this.c(0, this.d, 255, 255);
         this.c(this.e, this.c, 255, 255);
         bfl.l();
         bfl.a(770, 771, 0, 1);
         bfl.c();
         bfl.j(7425);
         bfl.x();
         ☃xxx.a(7, bms.i);
         ☃xxx.b((double)this.g, (double)(this.d + ☃xxxxxxx), 0.0).a(0.0, 1.0).b(0, 0, 0, 0).d();
         ☃xxx.b((double)this.f, (double)(this.d + ☃xxxxxxx), 0.0).a(1.0, 1.0).b(0, 0, 0, 0).d();
         ☃xxx.b((double)this.f, (double)this.d, 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
         ☃xxx.b((double)this.g, (double)this.d, 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
         ☃xx.b();
         ☃xxx.a(7, bms.i);
         ☃xxx.b((double)this.g, (double)this.e, 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
         ☃xxx.b((double)this.f, (double)this.e, 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
         ☃xxx.b((double)this.f, (double)(this.e - ☃xxxxxxx), 0.0).a(1.0, 0.0).b(0, 0, 0, 0).d();
         ☃xxx.b((double)this.g, (double)(this.e - ☃xxxxxxx), 0.0).a(0.0, 0.0).b(0, 0, 0, 0).d();
         ☃xx.b();
         int ☃xxxxxxxx = this.m();
         if (☃xxxxxxxx > 0) {
            int ☃xxxxxxxxx = (this.e - this.d) * (this.e - this.d) / this.k();
            ☃xxxxxxxxx = ns.a(☃xxxxxxxxx, 32, this.e - this.d - 8);
            int ☃xxxxxxxxxx = (int)this.n * (this.e - this.d - ☃xxxxxxxxx) / ☃xxxxxxxx + this.d;
            if (☃xxxxxxxxxx < this.d) {
               ☃xxxxxxxxxx = this.d;
            }

            ☃xxx.a(7, bms.i);
            ☃xxx.b((double)☃, (double)this.e, 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxx.b((double)☃x, (double)this.e, 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxx.b((double)☃x, (double)this.d, 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
            ☃xxx.b((double)☃, (double)this.d, 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
            ☃xx.b();
            ☃xxx.a(7, bms.i);
            ☃xxx.b((double)☃, (double)(☃xxxxxxxxxx + ☃xxxxxxxxx), 0.0).a(0.0, 1.0).b(128, 128, 128, 255).d();
            ☃xxx.b((double)☃x, (double)(☃xxxxxxxxxx + ☃xxxxxxxxx), 0.0).a(1.0, 1.0).b(128, 128, 128, 255).d();
            ☃xxx.b((double)☃x, (double)☃xxxxxxxxxx, 0.0).a(1.0, 0.0).b(128, 128, 128, 255).d();
            ☃xxx.b((double)☃, (double)☃xxxxxxxxxx, 0.0).a(0.0, 0.0).b(128, 128, 128, 255).d();
            ☃xx.b();
            ☃xxx.a(7, bms.i);
            ☃xxx.b((double)☃, (double)(☃xxxxxxxxxx + ☃xxxxxxxxx - 1), 0.0).a(0.0, 1.0).b(192, 192, 192, 255).d();
            ☃xxx.b((double)(☃x - 1), (double)(☃xxxxxxxxxx + ☃xxxxxxxxx - 1), 0.0).a(1.0, 1.0).b(192, 192, 192, 255).d();
            ☃xxx.b((double)(☃x - 1), (double)☃xxxxxxxxxx, 0.0).a(1.0, 0.0).b(192, 192, 192, 255).d();
            ☃xxx.b((double)☃, (double)☃xxxxxxxxxx, 0.0).a(0.0, 0.0).b(192, 192, 192, 255).d();
            ☃xx.b();
         }

         this.b(☃, ☃);
         bfl.w();
         bfl.j(7424);
         bfl.d();
         bfl.k();
      }
   }

   public void p() {
      if (this.g(this.j)) {
         if (Mouse.getEventButton() == 0 && Mouse.getEventButtonState() && this.j >= this.d && this.j <= this.e) {
            int ☃ = (this.b - this.c()) / 2;
            int ☃x = (this.b + this.c()) / 2;
            int ☃xx = this.j - this.d - this.t + (int)this.n - 4;
            int ☃xxx = ☃xx / this.h;
            if (☃xxx < this.b() && this.i >= ☃ && this.i <= ☃x && ☃xxx >= 0 && ☃xx >= 0) {
               this.a(☃xxx, false, this.i, this.j);
               this.o = ☃xxx;
            } else if (this.i >= ☃ && this.i <= ☃x && ☃xx < 0) {
               this.a(this.i - ☃, this.j - this.d + (int)this.n - 4);
            }
         }

         if (!Mouse.isButtonDown(0) || !this.q()) {
            this.l = -1;
         } else if (this.l == -1) {
            boolean ☃ = true;
            if (this.j >= this.d && this.j <= this.e) {
               int ☃x = (this.b - this.c()) / 2;
               int ☃xx = (this.b + this.c()) / 2;
               int ☃xxx = this.j - this.d - this.t + (int)this.n - 4;
               int ☃xxxx = ☃xxx / this.h;
               if (☃xxxx < this.b() && this.i >= ☃x && this.i <= ☃xx && ☃xxxx >= 0 && ☃xxx >= 0) {
                  boolean ☃xxxxx = ☃xxxx == this.o && ave.J() - this.p < 250L;
                  this.a(☃xxxx, ☃xxxxx, this.i, this.j);
                  this.o = ☃xxxx;
                  this.p = ave.J();
               } else if (this.i >= ☃x && this.i <= ☃xx && ☃xxx < 0) {
                  this.a(this.i - ☃x, this.j - this.d + (int)this.n - 4);
                  ☃ = false;
               }

               int ☃xxxxx = this.d();
               int ☃xxxxxx = ☃xxxxx + 6;
               if (this.i >= ☃xxxxx && this.i <= ☃xxxxxx) {
                  this.m = -1.0F;
                  int ☃xxxxxxx = this.m();
                  if (☃xxxxxxx < 1) {
                     ☃xxxxxxx = 1;
                  }

                  int ☃xxxxxxxx = (int)((float)((this.e - this.d) * (this.e - this.d)) / this.k());
                  ☃xxxxxxxx = ns.a(☃xxxxxxxx, 32, this.e - this.d - 8);
                  this.m = this.m / ((float)(this.e - this.d - ☃xxxxxxxx) / ☃xxxxxxx);
               } else {
                  this.m = 1.0F;
               }

               if (☃) {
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

         int ☃ = Mouse.getEventDWheel();
         if (☃ != 0) {
            if (☃ > 0) {
               ☃ = -1;
            } else if (☃ < 0) {
               ☃ = 1;
            }

            this.n = this.n + ☃ * this.h / 2;
         }
      }
   }

   public void d(boolean var1) {
      this.w = ☃;
   }

   public boolean q() {
      return this.w;
   }

   public int c() {
      return 220;
   }

   protected void b(int var1, int var2, int var3, int var4) {
      int ☃ = this.b();
      bfx ☃x = bfx.a();
      bfd ☃xx = ☃x.c();

      for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
         int ☃xxxx = ☃ + ☃xxx * this.h + this.t;
         int ☃xxxxx = this.h - 4;
         if (☃xxxx > this.e || ☃xxxx + ☃xxxxx < this.d) {
            this.a(☃xxx, ☃, ☃xxxx);
         }

         if (this.r && this.a(☃xxx)) {
            int ☃xxxxxx = this.g + (this.b / 2 - this.c() / 2);
            int ☃xxxxxxx = this.g + this.b / 2 + this.c() / 2;
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.x();
            ☃xx.a(7, bms.i);
            ☃xx.b((double)☃xxxxxx, (double)(☃xxxx + ☃xxxxx + 2), 0.0).a(0.0, 1.0).b(128, 128, 128, 255).d();
            ☃xx.b((double)☃xxxxxxx, (double)(☃xxxx + ☃xxxxx + 2), 0.0).a(1.0, 1.0).b(128, 128, 128, 255).d();
            ☃xx.b((double)☃xxxxxxx, (double)(☃xxxx - 2), 0.0).a(1.0, 0.0).b(128, 128, 128, 255).d();
            ☃xx.b((double)☃xxxxxx, (double)(☃xxxx - 2), 0.0).a(0.0, 0.0).b(128, 128, 128, 255).d();
            ☃xx.b((double)(☃xxxxxx + 1), (double)(☃xxxx + ☃xxxxx + 1), 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
            ☃xx.b((double)(☃xxxxxxx - 1), (double)(☃xxxx + ☃xxxxx + 1), 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
            ☃xx.b((double)(☃xxxxxxx - 1), (double)(☃xxxx - 1), 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
            ☃xx.b((double)(☃xxxxxx + 1), (double)(☃xxxx - 1), 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
            ☃x.b();
            bfl.w();
         }

         this.a(☃xxx, ☃, ☃xxxx, ☃xxxxx, ☃, ☃);
      }
   }

   protected int d() {
      return this.b / 2 + 124;
   }

   protected void c(int var1, int var2, int var3, int var4) {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      this.a.P().a(avp.b);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float ☃xx = 32.0F;
      ☃x.a(7, bms.i);
      ☃x.b((double)this.g, (double)☃, 0.0).a(0.0, (double)(☃ / 32.0F)).b(64, 64, 64, ☃).d();
      ☃x.b((double)(this.g + this.b), (double)☃, 0.0).a((double)(this.b / 32.0F), (double)(☃ / 32.0F)).b(64, 64, 64, ☃).d();
      ☃x.b((double)(this.g + this.b), (double)☃, 0.0).a((double)(this.b / 32.0F), (double)(☃ / 32.0F)).b(64, 64, 64, ☃).d();
      ☃x.b((double)this.g, (double)☃, 0.0).a(0.0, (double)(☃ / 32.0F)).b(64, 64, 64, ☃).d();
      ☃.b();
   }

   public void i(int var1) {
      this.g = ☃;
      this.f = ☃ + this.b;
   }

   public int r() {
      return this.h;
   }
}
