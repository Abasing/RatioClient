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
      this.g = ☃;
      this.h = ☃;
      this.i = ☃;
      if (☃.n()) {
         dn ☃ = ☃.o();
         this.y = ☃.c("pages", 8);
         if (this.y != null) {
            this.y = (du)this.y.b();
            this.w = this.y.c();
            if (this.w < 1) {
               this.w = 1;
            }
         }
      }

      if (this.y == null && ☃) {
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

      int ☃ = (this.l - this.u) / 2;
      int ☃x = 2;
      this.n.add(this.C = new ayo.a(1, ☃ + 120, ☃x + 154, true));
      this.n.add(this.D = new ayo.a(2, ☃ + 38, ☃x + 154, false));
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
               String ☃ = this.y.f(this.y.c() - 1);
               if (☃.length() != 0) {
                  break;
               }

               this.y.a(this.y.c() - 1);
            }

            if (this.h.n()) {
               dn ☃ = this.h.o();
               ☃.a("pages", this.y);
            } else {
               this.h.a("pages", this.y);
            }

            String ☃ = "MC|BEdit";
            if (☃) {
               ☃ = "MC|BSign";
               this.h.a("author", new ea(this.g.e_()));
               this.h.a("title", new ea(this.z.trim()));

               for (int ☃x = 0; ☃x < this.y.c(); ☃x++) {
                  String ☃xx = this.y.f(☃x);
                  eu ☃xxx = new fa(☃xx);
                  ☃xx = eu.a.a(☃xxx);
                  this.y.a(☃x, new ea(☃xx));
               }

               this.h.a(zy.bN);
            }

            em ☃x = new em(Unpooled.buffer());
            ☃x.a(this.h);
            this.j.u().a(new im(☃, ☃x));
         }
      }
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k == 0) {
            this.j.a(null);
            this.a(false);
         } else if (☃.k == 3 && this.i) {
            this.s = true;
         } else if (☃.k == 1) {
            if (this.x < this.w - 1) {
               this.x++;
            } else if (this.i) {
               this.g();
               if (this.x < this.w - 1) {
                  this.x++;
               }
            }
         } else if (☃.k == 2) {
            if (this.x > 0) {
               this.x--;
            }
         } else if (☃.k == 5 && this.s) {
            this.a(true);
            this.j.a(null);
         } else if (☃.k == 4 && this.s) {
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
      super.a(☃, ☃);
      if (this.i) {
         if (this.s) {
            this.c(☃, ☃);
         } else {
            this.b(☃, ☃);
         }
      }
   }

   private void b(char var1, int var2) {
      if (axu.e(☃)) {
         this.b(axu.o());
      } else {
         switch (☃) {
            case 14:
               String ☃ = this.h();
               if (☃.length() > 0) {
                  this.a(☃.substring(0, ☃.length() - 1));
               }

               return;
            case 28:
            case 156:
               this.b("\n");
               return;
            default:
               if (f.a(☃)) {
                  this.b(Character.toString(☃));
               }
         }
      }
   }

   private void c(char var1, int var2) {
      switch (☃) {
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
            if (this.z.length() < 16 && f.a(☃)) {
               this.z = this.z + Character.toString(☃);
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
         this.y.a(this.x, new ea(☃));
         this.r = true;
      }
   }

   private void b(String var1) {
      String ☃ = this.h();
      String ☃x = ☃ + ☃;
      int ☃xx = this.q.b(☃x + "" + a.a + "_", 118);
      if (☃xx <= 128 && ☃x.length() < 256) {
         this.a(☃x);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(f);
      int ☃ = (this.l - this.u) / 2;
      int ☃x = 2;
      this.b(☃, ☃x, 0, 0, this.u, this.v);
      if (this.s) {
         String ☃xx = this.z;
         if (this.i) {
            if (this.t / 6 % 2 == 0) {
               ☃xx = ☃xx + "" + a.a + "_";
            } else {
               ☃xx = ☃xx + "" + a.h + "_";
            }
         }

         String ☃xxx = bnq.a("book.editTitle");
         int ☃xxxx = this.q.a(☃xxx);
         this.q.a(☃xxx, ☃ + 36 + (116 - ☃xxxx) / 2, ☃x + 16 + 16, 0);
         int ☃xxxxx = this.q.a(☃xx);
         this.q.a(☃xx, ☃ + 36 + (116 - ☃xxxxx) / 2, ☃x + 48, 0);
         String ☃xxxxxx = bnq.a("book.byAuthor", this.g.e_());
         int ☃xxxxxxx = this.q.a(☃xxxxxx);
         this.q.a(a.i + ☃xxxxxx, ☃ + 36 + (116 - ☃xxxxxxx) / 2, ☃x + 48 + 10, 0);
         String ☃xxxxxxxx = bnq.a("book.finalizeWarning");
         this.q.a(☃xxxxxxxx, ☃ + 36, ☃x + 80, 116, 0);
      } else {
         String ☃xx = bnq.a("book.pageIndicator", this.x + 1, this.w);
         String ☃xxx = "";
         if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
            ☃xxx = this.y.f(this.x);
         }

         if (this.i) {
            if (this.q.b()) {
               ☃xxx = ☃xxx + "_";
            } else if (this.t / 6 % 2 == 0) {
               ☃xxx = ☃xxx + "" + a.a + "_";
            } else {
               ☃xxx = ☃xxx + "" + a.h + "_";
            }
         } else if (this.B != this.x) {
            if (abd.b(this.h.o())) {
               try {
                  eu ☃xxxx = eu.a.a(☃xxx);
                  this.A = ☃xxxx != null ? avu.a(☃xxxx, 116, this.q, true, true) : null;
               } catch (JsonParseException var13) {
                  this.A = null;
               }
            } else {
               fa ☃xxxx = new fa(a.e.toString() + "* Invalid book tag *");
               this.A = Lists.newArrayList(☃xxxx);
            }

            this.B = this.x;
         }

         int ☃xxxx = this.q.a(☃xx);
         this.q.a(☃xx, ☃ - ☃xxxx + this.u - 44, ☃x + 16, 0);
         if (this.A == null) {
            this.q.a(☃xxx, ☃ + 36, ☃x + 16 + 16, 116, 0);
         } else {
            int ☃xxxxx = Math.min(128 / this.q.a, this.A.size());

            for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxxx; ☃xxxxxx++) {
               eu ☃xxxxxxx = this.A.get(☃xxxxxx);
               this.q.a(☃xxxxxxx.c(), ☃ + 36, ☃x + 16 + 16 + ☃xxxxxx * this.q.a, 0);
            }

            eu ☃xxxxxx = this.b(☃, ☃);
            if (☃xxxxxx != null) {
               this.a(☃xxxxxx, ☃, ☃);
            }
         }
      }

      super.a(☃, ☃, ☃);
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (☃ == 0) {
         eu ☃ = this.b(☃, ☃);
         if (this.a(☃)) {
            return;
         }
      }

      super.a(☃, ☃, ☃);
   }

   @Override
   protected boolean a(eu var1) {
      et ☃ = ☃ == null ? null : ☃.b().h();
      if (☃ == null) {
         return false;
      } else if (☃.a() == et.a.f) {
         String ☃x = ☃.b();

         try {
            int ☃xx = Integer.parseInt(☃x) - 1;
            if (☃xx >= 0 && ☃xx < this.w && ☃xx != this.x) {
               this.x = ☃xx;
               this.f();
               return true;
            }
         } catch (Throwable var5) {
         }

         return false;
      } else {
         boolean ☃x = super.a(☃);
         if (☃x && ☃.a() == et.a.c) {
            this.j.a(null);
         }

         return ☃x;
      }
   }

   public eu b(int var1, int var2) {
      if (this.A == null) {
         return null;
      } else {
         int ☃ = ☃ - (this.l - this.u) / 2 - 36;
         int ☃x = ☃ - 2 - 16 - 16;
         if (☃ >= 0 && ☃x >= 0) {
            int ☃xx = Math.min(128 / this.q.a, this.A.size());
            if (☃ <= 116 && ☃x < this.j.k.a * ☃xx + ☃xx) {
               int ☃xxx = ☃x / this.j.k.a;
               if (☃xxx >= 0 && ☃xxx < this.A.size()) {
                  eu ☃xxxx = this.A.get(☃xxx);
                  int ☃xxxxx = 0;

                  for (eu ☃xxxxxx : ☃xxxx) {
                     if (☃xxxxxx instanceof fa) {
                        ☃xxxxx += this.j.k.a(((fa)☃xxxxxx).g());
                        if (☃xxxxx > ☃) {
                           return ☃xxxxxx;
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
         super(☃, ☃, ☃, 23, 13, "");
         this.o = ☃;
      }

      @Override
      public void a(ave var1, int var2, int var3) {
         if (this.m) {
            boolean ☃ = ☃ >= this.h && ☃ >= this.i && ☃ < this.h + this.f && ☃ < this.i + this.g;
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            ☃.P().a(ayo.f);
            int ☃x = 0;
            int ☃xx = 192;
            if (☃) {
               ☃x += 23;
            }

            if (!this.o) {
               ☃xx += 13;
            }

            this.b(this.h, this.i, ☃x, ☃xx, 23, 13);
         }
      }
   }
}
