import io.netty.buffer.Unpooled;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ayn extends ayl {
   private static final Logger u = LogManager.getLogger();
   private static final jy v = new jy("textures/gui/container/beacon.png");
   private og w;
   private ayn.b x;
   private boolean y;

   public ayn(wm var1, og var2) {
      super(new xl(☃, ☃));
      this.w = ☃;
      this.f = 230;
      this.g = 219;
   }

   @Override
   public void b() {
      super.b();
      this.n.add(this.x = new ayn.b(-1, this.i + 164, this.r + 107));
      this.n.add(new ayn.a(-2, this.i + 190, this.r + 107));
      this.y = true;
      this.x.l = false;
   }

   @Override
   public void e() {
      super.e();
      int ☃ = this.w.a_(0);
      int ☃x = this.w.a_(1);
      int ☃xx = this.w.a_(2);
      if (this.y && ☃ >= 0) {
         this.y = false;

         for (int ☃xxx = 0; ☃xxx <= 2; ☃xxx++) {
            int ☃xxxx = akv.a[☃xxx].length;
            int ☃xxxxx = ☃xxxx * 22 + (☃xxxx - 1) * 2;

            for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxx; ☃xxxxxx++) {
               int ☃xxxxxxx = akv.a[☃xxx][☃xxxxxx].H;
               ayn.c ☃xxxxxxxx = new ayn.c(☃xxx << 8 | ☃xxxxxxx, this.i + 76 + ☃xxxxxx * 24 - ☃xxxxx / 2, this.r + 22 + ☃xxx * 25, ☃xxxxxxx, ☃xxx);
               this.n.add(☃xxxxxxxx);
               if (☃xxx >= ☃) {
                  ☃xxxxxxxx.l = false;
               } else if (☃xxxxxxx == ☃x) {
                  ☃xxxxxxxx.b(true);
               }
            }
         }

         int ☃xxx = 3;
         int ☃xxxx = akv.a[☃xxx].length + 1;
         int ☃xxxxx = ☃xxxx * 22 + (☃xxxx - 1) * 2;

         for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃xxxx - 1; ☃xxxxxxx++) {
            int ☃xxxxxxxx = akv.a[☃xxx][☃xxxxxxx].H;
            ayn.c ☃xxxxxxxxx = new ayn.c(☃xxx << 8 | ☃xxxxxxxx, this.i + 167 + ☃xxxxxxx * 24 - ☃xxxxx / 2, this.r + 47, ☃xxxxxxxx, ☃xxx);
            this.n.add(☃xxxxxxxxx);
            if (☃xxx >= ☃) {
               ☃xxxxxxxxx.l = false;
            } else if (☃xxxxxxxx == ☃xx) {
               ☃xxxxxxxxx.b(true);
            }
         }

         if (☃x > 0) {
            ayn.c ☃xxxxxxxx = new ayn.c(☃xxx << 8 | ☃x, this.i + 167 + (☃xxxx - 1) * 24 - ☃xxxxx / 2, this.r + 47, ☃x, ☃xxx);
            this.n.add(☃xxxxxxxx);
            if (☃xxx >= ☃) {
               ☃xxxxxxxx.l = false;
            } else if (☃x == ☃xx) {
               ☃xxxxxxxx.b(true);
            }
         }
      }

      this.x.l = this.w.a(0) != null && ☃x > 0;
   }

   @Override
   protected void a(avs var1) {
      if (☃.k == -2) {
         this.j.a(null);
      } else if (☃.k == -1) {
         String ☃ = "MC|Beacon";
         em ☃x = new em(Unpooled.buffer());
         ☃x.writeInt(this.w.a_(1));
         ☃x.writeInt(this.w.a_(2));
         this.j.u().a(new im(☃, ☃x));
         this.j.a(null);
      } else if (☃ instanceof ayn.c) {
         if (((ayn.c)☃).c()) {
            return;
         }

         int ☃ = ☃.k;
         int ☃x = ☃ & 0xFF;
         int ☃xx = ☃ >> 8;
         if (☃xx < 3) {
            this.w.b(1, ☃x);
         } else {
            this.w.b(2, ☃x);
         }

         this.n.clear();
         this.b();
         this.e();
      }
   }

   @Override
   protected void b(int var1, int var2) {
      avc.a();
      this.a(this.q, bnq.a("tile.beacon.primary"), 62, 10, 14737632);
      this.a(this.q, bnq.a("tile.beacon.secondary"), 169, 10, 14737632);

      for (avs ☃ : this.n) {
         if (☃.a()) {
            ☃.b(☃ - this.i, ☃ - this.r);
            break;
         }
      }

      avc.c();
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(v);
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;
      this.b(☃, ☃x, 0, 0, this.f, this.g);
      this.k.a = 100.0F;
      this.k.b(new zx(zy.bO), ☃ + 42, ☃x + 109);
      this.k.b(new zx(zy.i), ☃ + 42 + 22, ☃x + 109);
      this.k.b(new zx(zy.k), ☃ + 42 + 44, ☃x + 109);
      this.k.b(new zx(zy.j), ☃ + 42 + 66, ☃x + 109);
      this.k.a = 0.0F;
   }

   class a extends ayn.d {
      public a(int var2, int var3, int var4) {
         super(☃, ☃, ☃, ayn.v, 112, 220);
      }

      @Override
      public void b(int var1, int var2) {
         ayn.this.a(bnq.a("gui.cancel"), ☃, ☃);
      }
   }

   class b extends ayn.d {
      public b(int var2, int var3, int var4) {
         super(☃, ☃, ☃, ayn.v, 90, 220);
      }

      @Override
      public void b(int var1, int var2) {
         ayn.this.a(bnq.a("gui.done"), ☃, ☃);
      }
   }

   class c extends ayn.d {
      private final int p;
      private final int q;

      public c(int var2, int var3, int var4, int var5, int var6) {
         super(☃, ☃, ☃, ayl.a, 0 + pe.a[☃].f() % 8 * 18, 198 + pe.a[☃].f() / 8 * 18);
         this.p = ☃;
         this.q = ☃;
      }

      @Override
      public void b(int var1, int var2) {
         String ☃ = bnq.a(pe.a[this.p].a());
         if (this.q >= 3 && this.p != pe.l.H) {
            ☃ = ☃ + " II";
         }

         ayn.this.a(☃, ☃, ☃);
      }
   }

   static class d extends avs {
      private final jy o;
      private final int p;
      private final int q;
      private boolean r;

      protected d(int var1, int var2, int var3, jy var4, int var5, int var6) {
         super(☃, ☃, ☃, 22, 22, "");
         this.o = ☃;
         this.p = ☃;
         this.q = ☃;
      }

      @Override
      public void a(ave var1, int var2, int var3) {
         if (this.m) {
            ☃.P().a(ayn.v);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            this.n = ☃ >= this.h && ☃ >= this.i && ☃ < this.h + this.f && ☃ < this.i + this.g;
            int ☃ = 219;
            int ☃x = 0;
            if (!this.l) {
               ☃x += this.f * 2;
            } else if (this.r) {
               ☃x += this.f * 1;
            } else if (this.n) {
               ☃x += this.f * 3;
            }

            this.b(this.h, this.i, ☃x, ☃, this.f, this.g);
            if (!ayn.v.equals(this.o)) {
               ☃.P().a(this.o);
            }

            this.b(this.h + 2, this.i + 2, this.p, this.q, 18, 18);
         }
      }

      public boolean c() {
         return this.r;
      }

      public void b(boolean var1) {
         this.r = ☃;
      }
   }
}
