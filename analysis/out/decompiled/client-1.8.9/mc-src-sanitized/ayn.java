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
      super(new xl(snowman, snowman));
      this.w = snowman;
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
      int snowman = this.w.a_(0);
      int snowmanx = this.w.a_(1);
      int snowmanxx = this.w.a_(2);
      if (this.y && snowman >= 0) {
         this.y = false;

         for (int snowmanxxx = 0; snowmanxxx <= 2; snowmanxxx++) {
            int snowmanxxxx = akv.a[snowmanxxx].length;
            int snowmanxxxxx = snowmanxxxx * 22 + (snowmanxxxx - 1) * 2;

            for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxx; snowmanxxxxxx++) {
               int snowmanxxxxxxx = akv.a[snowmanxxx][snowmanxxxxxx].H;
               ayn.c snowmanxxxxxxxx = new ayn.c(snowmanxxx << 8 | snowmanxxxxxxx, this.i + 76 + snowmanxxxxxx * 24 - snowmanxxxxx / 2, this.r + 22 + snowmanxxx * 25, snowmanxxxxxxx, snowmanxxx);
               this.n.add(snowmanxxxxxxxx);
               if (snowmanxxx >= snowman) {
                  snowmanxxxxxxxx.l = false;
               } else if (snowmanxxxxxxx == snowmanx) {
                  snowmanxxxxxxxx.b(true);
               }
            }
         }

         int snowmanxxx = 3;
         int snowmanxxxx = akv.a[snowmanxxx].length + 1;
         int snowmanxxxxx = snowmanxxxx * 22 + (snowmanxxxx - 1) * 2;

         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowmanxxxx - 1; snowmanxxxxxxx++) {
            int snowmanxxxxxxxx = akv.a[snowmanxxx][snowmanxxxxxxx].H;
            ayn.c snowmanxxxxxxxxx = new ayn.c(snowmanxxx << 8 | snowmanxxxxxxxx, this.i + 167 + snowmanxxxxxxx * 24 - snowmanxxxxx / 2, this.r + 47, snowmanxxxxxxxx, snowmanxxx);
            this.n.add(snowmanxxxxxxxxx);
            if (snowmanxxx >= snowman) {
               snowmanxxxxxxxxx.l = false;
            } else if (snowmanxxxxxxxx == snowmanxx) {
               snowmanxxxxxxxxx.b(true);
            }
         }

         if (snowmanx > 0) {
            ayn.c snowmanxxxxxxxx = new ayn.c(snowmanxxx << 8 | snowmanx, this.i + 167 + (snowmanxxxx - 1) * 24 - snowmanxxxxx / 2, this.r + 47, snowmanx, snowmanxxx);
            this.n.add(snowmanxxxxxxxx);
            if (snowmanxxx >= snowman) {
               snowmanxxxxxxxx.l = false;
            } else if (snowmanx == snowmanxx) {
               snowmanxxxxxxxx.b(true);
            }
         }
      }

      this.x.l = this.w.a(0) != null && snowmanx > 0;
   }

   @Override
   protected void a(avs var1) {
      if (snowman.k == -2) {
         this.j.a(null);
      } else if (snowman.k == -1) {
         String snowman = "MC|Beacon";
         em snowmanx = new em(Unpooled.buffer());
         snowmanx.writeInt(this.w.a_(1));
         snowmanx.writeInt(this.w.a_(2));
         this.j.u().a(new im(snowman, snowmanx));
         this.j.a(null);
      } else if (snowman instanceof ayn.c) {
         if (((ayn.c)snowman).c()) {
            return;
         }

         int snowman = snowman.k;
         int snowmanx = snowman & 0xFF;
         int snowmanxx = snowman >> 8;
         if (snowmanxx < 3) {
            this.w.b(1, snowmanx);
         } else {
            this.w.b(2, snowmanx);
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

      for (avs snowman : this.n) {
         if (snowman.a()) {
            snowman.b(snowman - this.i, snowman - this.r);
            break;
         }
      }

      avc.c();
   }

   @Override
   protected void a(float var1, int var2, int var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(v);
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.b(snowman, snowmanx, 0, 0, this.f, this.g);
      this.k.a = 100.0F;
      this.k.b(new zx(zy.bO), snowman + 42, snowmanx + 109);
      this.k.b(new zx(zy.i), snowman + 42 + 22, snowmanx + 109);
      this.k.b(new zx(zy.k), snowman + 42 + 44, snowmanx + 109);
      this.k.b(new zx(zy.j), snowman + 42 + 66, snowmanx + 109);
      this.k.a = 0.0F;
   }

   class a extends ayn.d {
      public a(int var2, int var3, int var4) {
         super(snowman, snowman, snowman, ayn.v, 112, 220);
      }

      @Override
      public void b(int var1, int var2) {
         ayn.this.a(bnq.a("gui.cancel"), snowman, snowman);
      }
   }

   class b extends ayn.d {
      public b(int var2, int var3, int var4) {
         super(snowman, snowman, snowman, ayn.v, 90, 220);
      }

      @Override
      public void b(int var1, int var2) {
         ayn.this.a(bnq.a("gui.done"), snowman, snowman);
      }
   }

   class c extends ayn.d {
      private final int p;
      private final int q;

      public c(int var2, int var3, int var4, int var5, int var6) {
         super(snowman, snowman, snowman, ayl.a, 0 + pe.a[snowman].f() % 8 * 18, 198 + pe.a[snowman].f() / 8 * 18);
         this.p = snowman;
         this.q = snowman;
      }

      @Override
      public void b(int var1, int var2) {
         String snowman = bnq.a(pe.a[this.p].a());
         if (this.q >= 3 && this.p != pe.l.H) {
            snowman = snowman + " II";
         }

         ayn.this.a(snowman, snowman, snowman);
      }
   }

   static class d extends avs {
      private final jy o;
      private final int p;
      private final int q;
      private boolean r;

      protected d(int var1, int var2, int var3, jy var4, int var5, int var6) {
         super(snowman, snowman, snowman, 22, 22, "");
         this.o = snowman;
         this.p = snowman;
         this.q = snowman;
      }

      @Override
      public void a(ave var1, int var2, int var3) {
         if (this.m) {
            snowman.P().a(ayn.v);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            this.n = snowman >= this.h && snowman >= this.i && snowman < this.h + this.f && snowman < this.i + this.g;
            int snowman = 219;
            int snowmanx = 0;
            if (!this.l) {
               snowmanx += this.f * 2;
            } else if (this.r) {
               snowmanx += this.f * 1;
            } else if (this.n) {
               snowmanx += this.f * 3;
            }

            this.b(this.h, this.i, snowmanx, snowman, this.f, this.g);
            if (!ayn.v.equals(this.o)) {
               snowman.P().a(this.o);
            }

            this.b(this.h + 2, this.i + 2, this.p, this.q, 18, 18);
         }
      }

      public boolean c() {
         return this.r;
      }

      public void b(boolean var1) {
         this.r = snowman;
      }
   }
}
