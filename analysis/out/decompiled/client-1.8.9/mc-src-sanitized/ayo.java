import com.google.common.collect.Lists;
import com.google.gson.JsonParseException;
import io.netty.buffer.Unpooled;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

public class ayo extends axu {
   private static final Logger a = LogManager.getLogger();
   private static final jy f = new jy("textures/gui/book.png");
   private final wn g;
   private final zx h;
   private final boolean i;
   private boolean r;
   private boolean s;
   private int t;
   private int u = 192;
   private int v = 192;
   private int w = 1;
   private int x;
   private du y;
   private String z = "";
   private List<eu> A;
   private int B = -1;
   private ayo.a C;
   private ayo.a D;
   private avs E;
   private avs F;
   private avs G;
   private avs H;

   public ayo(wn var1, zx var2, boolean var3) {
      this.g = snowman;
      this.h = snowman;
      this.i = snowman;
      if (snowman.n()) {
         dn snowman = snowman.o();
         this.y = snowman.c("pages", 8);
         if (this.y != null) {
            this.y = (du)this.y.b();
            this.w = this.y.c();
            if (this.w < 1) {
               this.w = 1;
            }
         }
      }

      if (this.y == null && snowman) {
         this.y = new du();
         this.y.a(new ea(""));
         this.w = 1;
      }
   }

   @Override
   public void e() {
      super.e();
      this.t++;
   }

   @Override
   public void b() {
      this.n.clear();
      Keyboard.enableRepeatEvents(true);
      if (this.i) {
         this.n.add(this.F = new avs(3, this.l / 2 - 100, 4 + this.v, 98, 20, bnq.a("book.signButton")));
         this.n.add(this.E = new avs(0, this.l / 2 + 2, 4 + this.v, 98, 20, bnq.a("gui.done")));
         this.n.add(this.G = new avs(5, this.l / 2 - 100, 4 + this.v, 98, 20, bnq.a("book.finalizeButton")));
         this.n.add(this.H = new avs(4, this.l / 2 + 2, 4 + this.v, 98, 20, bnq.a("gui.cancel")));
      } else {
         this.n.add(this.E = new avs(0, this.l / 2 - 100, 4 + this.v, 200, 20, bnq.a("gui.done")));
      }

      int snowman = (this.l - this.u) / 2;
      int snowmanx = 2;
      this.n.add(this.C = new ayo.a(1, snowman + 120, snowmanx + 154, true));
      this.n.add(this.D = new ayo.a(2, snowman + 38, snowmanx + 154, false));
      this.f();
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
   }

   private void f() {
      this.C.m = !this.s && (this.x < this.w - 1 || this.i);
      this.D.m = !this.s && this.x > 0;
      this.E.m = !this.i || !this.s;
      if (this.i) {
         this.F.m = !this.s;
         this.H.m = this.s;
         this.G.m = this.s;
         this.G.l = this.z.trim().length() > 0;
      }
   }

   private void a(boolean var1) {
      if (this.i && this.r) {
         if (this.y != null) {
            while (this.y.c() > 1) {
               String snowman = this.y.f(this.y.c() - 1);
               if (snowman.length() != 0) {
                  break;
               }

               this.y.a(this.y.c() - 1);
            }

            if (this.h.n()) {
               dn snowman = this.h.o();
               snowman.a("pages", this.y);
            } else {
               this.h.a("pages", this.y);
            }

            String snowman = "MC|BEdit";
            if (snowman) {
               snowman = "MC|BSign";
               this.h.a("author", new ea(this.g.e_()));
               this.h.a("title", new ea(this.z.trim()));

               for (int snowmanx = 0; snowmanx < this.y.c(); snowmanx++) {
                  String snowmanxx = this.y.f(snowmanx);
                  eu snowmanxxx = new fa(snowmanxx);
                  snowmanxx = eu.a.a(snowmanxxx);
                  this.y.a(snowmanx, new ea(snowmanxx));
               }

               this.h.a(zy.bN);
            }

            em snowmanx = new em(Unpooled.buffer());
            snowmanx.a(this.h);
            this.j.u().a(new im(snowman, snowmanx));
         }
      }
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 0) {
            this.j.a(null);
            this.a(false);
         } else if (snowman.k == 3 && this.i) {
            this.s = true;
         } else if (snowman.k == 1) {
            if (this.x < this.w - 1) {
               this.x++;
            } else if (this.i) {
               this.g();
               if (this.x < this.w - 1) {
                  this.x++;
               }
            }
         } else if (snowman.k == 2) {
            if (this.x > 0) {
               this.x--;
            }
         } else if (snowman.k == 5 && this.s) {
            this.a(true);
            this.j.a(null);
         } else if (snowman.k == 4 && this.s) {
            this.s = false;
         }

         this.f();
      }
   }

   private void g() {
      if (this.y != null && this.y.c() < 50) {
         this.y.a(new ea(""));
         this.w++;
         this.r = true;
      }
   }

   @Override
   protected void a(char var1, int var2) {
      super.a(snowman, snowman);
      if (this.i) {
         if (this.s) {
            this.c(snowman, snowman);
         } else {
            this.b(snowman, snowman);
         }
      }
   }

   private void b(char var1, int var2) {
      if (axu.e(snowman)) {
         this.b(axu.o());
      } else {
         switch (snowman) {
            case 14:
               String snowman = this.h();
               if (snowman.length() > 0) {
                  this.a(snowman.substring(0, snowman.length() - 1));
               }

               return;
            case 28:
            case 156:
               this.b("\n");
               return;
            default:
               if (f.a(snowman)) {
                  this.b(Character.toString(snowman));
               }
         }
      }
   }

   private void c(char var1, int var2) {
      switch (snowman) {
         case 14:
            if (!this.z.isEmpty()) {
               this.z = this.z.substring(0, this.z.length() - 1);
               this.f();
            }

            return;
         case 28:
         case 156:
            if (!this.z.isEmpty()) {
               this.a(true);
               this.j.a(null);
            }

            return;
         default:
            if (this.z.length() < 16 && f.a(snowman)) {
               this.z = this.z + Character.toString(snowman);
               this.f();
               this.r = true;
            }
      }
   }

   private String h() {
      return this.y != null && this.x >= 0 && this.x < this.y.c() ? this.y.f(this.x) : "";
   }

   private void a(String var1) {
      if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
         this.y.a(this.x, new ea(snowman));
         this.r = true;
      }
   }

   private void b(String var1) {
      String snowman = this.h();
      String snowmanx = snowman + snowman;
      int snowmanxx = this.q.b(snowmanx + "" + a.a + "_", 118);
      if (snowmanxx <= 128 && snowmanx.length() < 256) {
         this.a(snowmanx);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(f);
      int snowman = (this.l - this.u) / 2;
      int snowmanx = 2;
      this.b(snowman, snowmanx, 0, 0, this.u, this.v);
      if (this.s) {
         String snowmanxx = this.z;
         if (this.i) {
            if (this.t / 6 % 2 == 0) {
               snowmanxx = snowmanxx + "" + a.a + "_";
            } else {
               snowmanxx = snowmanxx + "" + a.h + "_";
            }
         }

         String snowmanxxx = bnq.a("book.editTitle");
         int snowmanxxxx = this.q.a(snowmanxxx);
         this.q.a(snowmanxxx, snowman + 36 + (116 - snowmanxxxx) / 2, snowmanx + 16 + 16, 0);
         int snowmanxxxxx = this.q.a(snowmanxx);
         this.q.a(snowmanxx, snowman + 36 + (116 - snowmanxxxxx) / 2, snowmanx + 48, 0);
         String snowmanxxxxxx = bnq.a("book.byAuthor", this.g.e_());
         int snowmanxxxxxxx = this.q.a(snowmanxxxxxx);
         this.q.a(a.i + snowmanxxxxxx, snowman + 36 + (116 - snowmanxxxxxxx) / 2, snowmanx + 48 + 10, 0);
         String snowmanxxxxxxxx = bnq.a("book.finalizeWarning");
         this.q.a(snowmanxxxxxxxx, snowman + 36, snowmanx + 80, 116, 0);
      } else {
         String snowmanxx = bnq.a("book.pageIndicator", this.x + 1, this.w);
         String snowmanxxx = "";
         if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
            snowmanxxx = this.y.f(this.x);
         }

         if (this.i) {
            if (this.q.b()) {
               snowmanxxx = snowmanxxx + "_";
            } else if (this.t / 6 % 2 == 0) {
               snowmanxxx = snowmanxxx + "" + a.a + "_";
            } else {
               snowmanxxx = snowmanxxx + "" + a.h + "_";
            }
         } else if (this.B != this.x) {
            if (abd.b(this.h.o())) {
               try {
                  eu snowmanxxxx = eu.a.a(snowmanxxx);
                  this.A = snowmanxxxx != null ? avu.a(snowmanxxxx, 116, this.q, true, true) : null;
               } catch (JsonParseException var13) {
                  this.A = null;
               }
            } else {
               fa snowmanxxxx = new fa(a.e.toString() + "* Invalid book tag *");
               this.A = Lists.newArrayList(snowmanxxxx);
            }

            this.B = this.x;
         }

         int snowmanxxxx = this.q.a(snowmanxx);
         this.q.a(snowmanxx, snowman - snowmanxxxx + this.u - 44, snowmanx + 16, 0);
         if (this.A == null) {
            this.q.a(snowmanxxx, snowman + 36, snowmanx + 16 + 16, 116, 0);
         } else {
            int snowmanxxxxx = Math.min(128 / this.q.a, this.A.size());

            for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxxx; snowmanxxxxxx++) {
               eu snowmanxxxxxxx = this.A.get(snowmanxxxxxx);
               this.q.a(snowmanxxxxxxx.c(), snowman + 36, snowmanx + 16 + 16 + snowmanxxxxxx * this.q.a, 0);
            }

            eu snowmanxxxxxx = this.b(snowman, snowman);
            if (snowmanxxxxxx != null) {
               this.a(snowmanxxxxxx, snowman, snowman);
            }
         }
      }

      super.a(snowman, snowman, snowman);
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (snowman == 0) {
         eu snowman = this.b(snowman, snowman);
         if (this.a(snowman)) {
            return;
         }
      }

      super.a(snowman, snowman, snowman);
   }

   @Override
   protected boolean a(eu var1) {
      et snowman = snowman == null ? null : snowman.b().h();
      if (snowman == null) {
         return false;
      } else if (snowman.a() == et.a.f) {
         String snowmanx = snowman.b();

         try {
            int snowmanxx = Integer.parseInt(snowmanx) - 1;
            if (snowmanxx >= 0 && snowmanxx < this.w && snowmanxx != this.x) {
               this.x = snowmanxx;
               this.f();
               return true;
            }
         } catch (Throwable var5) {
         }

         return false;
      } else {
         boolean snowmanx = super.a(snowman);
         if (snowmanx && snowman.a() == et.a.c) {
            this.j.a(null);
         }

         return snowmanx;
      }
   }

   public eu b(int var1, int var2) {
      if (this.A == null) {
         return null;
      } else {
         int snowman = snowman - (this.l - this.u) / 2 - 36;
         int snowmanx = snowman - 2 - 16 - 16;
         if (snowman >= 0 && snowmanx >= 0) {
            int snowmanxx = Math.min(128 / this.q.a, this.A.size());
            if (snowman <= 116 && snowmanx < this.j.k.a * snowmanxx + snowmanxx) {
               int snowmanxxx = snowmanx / this.j.k.a;
               if (snowmanxxx >= 0 && snowmanxxx < this.A.size()) {
                  eu snowmanxxxx = this.A.get(snowmanxxx);
                  int snowmanxxxxx = 0;

                  for (eu snowmanxxxxxx : snowmanxxxx) {
                     if (snowmanxxxxxx instanceof fa) {
                        snowmanxxxxx += this.j.k.a(((fa)snowmanxxxxxx).g());
                        if (snowmanxxxxx > snowman) {
                           return snowmanxxxxxx;
                        }
                     }
                  }
               }

               return null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      }
   }

   static class a extends avs {
      private final boolean o;

      public a(int var1, int var2, int var3, boolean var4) {
         super(snowman, snowman, snowman, 23, 13, "");
         this.o = snowman;
      }

      @Override
      public void a(ave var1, int var2, int var3) {
         if (this.m) {
            boolean snowman = snowman >= this.h && snowman >= this.i && snowman < this.h + this.f && snowman < this.i + this.g;
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            snowman.P().a(ayo.f);
            int snowmanx = 0;
            int snowmanxx = 192;
            if (snowman) {
               snowmanx += 23;
            }

            if (!this.o) {
               snowmanxx += 13;
            }

            this.b(this.h, this.i, snowmanx, snowmanxx, 23, 13);
         }
      }
   }
}
