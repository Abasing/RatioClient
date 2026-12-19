import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.lwjgl.input.Mouse;

public class ayf extends axu implements ayg {
   protected axu a;
   protected String f = "Select world";
   private ayf.b g;
   private ayf.c h;
   private ayf.a i;
   private ayf.d r;
   private nb s;
   private awi t;
   private boolean u = true;

   public ayf(axu var1, nb var2) {
      this.a = snowman;
      this.s = snowman;
   }

   @Override
   public void b() {
      this.f = bnq.a("gui.stats");
      this.u = true;
      this.j.u().a(new ig(ig.a.b));
   }

   @Override
   public void k() {
      super.k();
      if (this.t != null) {
         this.t.p();
      }
   }

   public void f() {
      this.g = new ayf.b(this.j);
      this.g.d(1, 1);
      this.h = new ayf.c(this.j);
      this.h.d(1, 1);
      this.i = new ayf.a(this.j);
      this.i.d(1, 1);
      this.r = new ayf.d(this.j);
      this.r.d(1, 1);
   }

   public void g() {
      this.n.add(new avs(0, this.l / 2 + 4, this.m - 28, 150, 20, bnq.a("gui.done")));
      this.n.add(new avs(1, this.l / 2 - 160, this.m - 52, 80, 20, bnq.a("stat.generalButton")));
      avs snowman;
      this.n.add(snowman = new avs(2, this.l / 2 - 80, this.m - 52, 80, 20, bnq.a("stat.blocksButton")));
      avs snowmanx;
      this.n.add(snowmanx = new avs(3, this.l / 2, this.m - 52, 80, 20, bnq.a("stat.itemsButton")));
      avs snowmanxx;
      this.n.add(snowmanxx = new avs(4, this.l / 2 + 80, this.m - 52, 80, 20, bnq.a("stat.mobsButton")));
      if (this.i.b() == 0) {
         snowman.l = false;
      }

      if (this.h.b() == 0) {
         snowmanx.l = false;
      }

      if (this.r.b() == 0) {
         snowmanxx.l = false;
      }
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 0) {
            this.j.a(this.a);
         } else if (snowman.k == 1) {
            this.t = this.g;
         } else if (snowman.k == 3) {
            this.t = this.h;
         } else if (snowman.k == 2) {
            this.t = this.i;
         } else if (snowman.k == 4) {
            this.t = this.r;
         } else {
            this.t.a(snowman);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (this.u) {
         this.c();
         this.a(this.q, bnq.a("multiplayer.downloadingStats"), this.l / 2, this.m / 2, 16777215);
         this.a(this.q, c_[(int)(ave.J() / 150L % c_.length)], this.l / 2, this.m / 2 + this.q.a * 2, 16777215);
      } else {
         this.t.a(snowman, snowman, snowman);
         this.a(this.q, this.f, this.l / 2, 20, 16777215);
         super.a(snowman, snowman, snowman);
      }
   }

   @Override
   public void a() {
      if (this.u) {
         this.f();
         this.g();
         this.t = this.g;
         this.u = false;
      }
   }

   @Override
   public boolean d() {
      return !this.u;
   }

   private void a(int var1, int var2, zw var3) {
      this.b(snowman + 1, snowman + 1);
      bfl.B();
      avc.c();
      this.k.a(new zx(snowman, 1, 0), snowman + 2, snowman + 2);
      avc.a();
      bfl.C();
   }

   private void b(int var1, int var2) {
      this.c(snowman, snowman, 0, 0);
   }

   private void c(int var1, int var2, int var3, int var4) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(c);
      float snowman = 0.0078125F;
      float snowmanx = 0.0078125F;
      int snowmanxx = 18;
      int snowmanxxx = 18;
      bfx snowmanxxxx = bfx.a();
      bfd snowmanxxxxx = snowmanxxxx.c();
      snowmanxxxxx.a(7, bms.g);
      snowmanxxxxx.b((double)(snowman + 0), (double)(snowman + 18), (double)this.e).a((double)((snowman + 0) * 0.0078125F), (double)((snowman + 18) * 0.0078125F)).d();
      snowmanxxxxx.b((double)(snowman + 18), (double)(snowman + 18), (double)this.e).a((double)((snowman + 18) * 0.0078125F), (double)((snowman + 18) * 0.0078125F)).d();
      snowmanxxxxx.b((double)(snowman + 18), (double)(snowman + 0), (double)this.e).a((double)((snowman + 18) * 0.0078125F), (double)((snowman + 0) * 0.0078125F)).d();
      snowmanxxxxx.b((double)(snowman + 0), (double)(snowman + 0), (double)this.e).a((double)((snowman + 0) * 0.0078125F), (double)((snowman + 0) * 0.0078125F)).d();
      snowmanxxxx.b();
   }

   class a extends ayf.e {
      public a(ave var2) {
         super(snowman);
         this.w = Lists.newArrayList();

         for (mu snowman : na.e) {
            boolean snowmanx = false;
            int snowmanxx = zw.b(snowman.a());
            if (ayf.this.s.a(snowman) > 0) {
               snowmanx = true;
            } else if (na.ad[snowmanxx] != null && ayf.this.s.a(na.ad[snowmanxx]) > 0) {
               snowmanx = true;
            } else if (na.ac[snowmanxx] != null && ayf.this.s.a(na.ac[snowmanxx]) > 0) {
               snowmanx = true;
            }

            if (snowmanx) {
               this.w.add(snowman);
            }
         }

         this.x = new Comparator<mu>() {
            public int a(mu var1, mu var2x) {
               int snowman = zw.b(snowman.a());
               int snowmanx = zw.b(var2x.a());
               mw snowmanxx = null;
               mw snowmanxxx = null;
               if (a.this.y == 2) {
                  snowmanxx = na.ab[snowman];
                  snowmanxxx = na.ab[snowmanx];
               } else if (a.this.y == 0) {
                  snowmanxx = na.ac[snowman];
                  snowmanxxx = na.ac[snowmanx];
               } else if (a.this.y == 1) {
                  snowmanxx = na.ad[snowman];
                  snowmanxxx = na.ad[snowmanx];
               }

               if (snowmanxx != null || snowmanxxx != null) {
                  if (snowmanxx == null) {
                     return 1;
                  }

                  if (snowmanxxx == null) {
                     return -1;
                  }

                  int snowmanxxxx = ayf.this.s.a(snowmanxx);
                  int snowmanxxxxx = ayf.this.s.a(snowmanxxx);
                  if (snowmanxxxx != snowmanxxxxx) {
                     return (snowmanxxxx - snowmanxxxxx) * a.this.z;
                  }
               }

               return snowman - snowmanx;
            }
         };
      }

      @Override
      protected void a(int var1, int var2, bfx var3) {
         super.a(snowman, snowman, snowman);
         if (this.v == 0) {
            ayf.this.c(snowman + 115 - 18 + 1, snowman + 1 + 1, 18, 18);
         } else {
            ayf.this.c(snowman + 115 - 18, snowman + 1, 18, 18);
         }

         if (this.v == 1) {
            ayf.this.c(snowman + 165 - 18 + 1, snowman + 1 + 1, 36, 18);
         } else {
            ayf.this.c(snowman + 165 - 18, snowman + 1, 36, 18);
         }

         if (this.v == 2) {
            ayf.this.c(snowman + 215 - 18 + 1, snowman + 1 + 1, 54, 18);
         } else {
            ayf.this.c(snowman + 215 - 18, snowman + 1, 54, 18);
         }
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         mu snowman = this.c(snowman);
         zw snowmanx = snowman.a();
         ayf.this.a(snowman + 40, snowman, snowmanx);
         int snowmanxx = zw.b(snowmanx);
         this.a(na.ac[snowmanxx], snowman + 115, snowman, snowman % 2 == 0);
         this.a(na.ad[snowmanxx], snowman + 165, snowman, snowman % 2 == 0);
         this.a(snowman, snowman + 215, snowman, snowman % 2 == 0);
      }

      @Override
      protected String b(int var1) {
         if (snowman == 0) {
            return "stat.crafted";
         } else {
            return snowman == 1 ? "stat.used" : "stat.mined";
         }
      }
   }

   class b extends awi {
      public b(ave var2) {
         super(snowman, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, 10);
         this.b(false);
      }

      @Override
      protected int b() {
         return na.c.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
      }

      @Override
      protected boolean a(int var1) {
         return false;
      }

      @Override
      protected int k() {
         return this.b() * 10;
      }

      @Override
      protected void a() {
         ayf.this.c();
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         mw snowman = na.c.get(snowman);
         ayf.this.c(ayf.this.q, snowman.e().c(), snowman + 2, snowman + 1, snowman % 2 == 0 ? 16777215 : 9474192);
         String snowmanx = snowman.a(ayf.this.s.a(snowman));
         ayf.this.c(ayf.this.q, snowmanx, snowman + 2 + 213 - ayf.this.q.a(snowmanx), snowman + 1, snowman % 2 == 0 ? 16777215 : 9474192);
      }
   }

   class c extends ayf.e {
      public c(ave var2) {
         super(snowman);
         this.w = Lists.newArrayList();

         for (mu snowman : na.d) {
            boolean snowmanx = false;
            int snowmanxx = zw.b(snowman.a());
            if (ayf.this.s.a(snowman) > 0) {
               snowmanx = true;
            } else if (na.ae[snowmanxx] != null && ayf.this.s.a(na.ae[snowmanxx]) > 0) {
               snowmanx = true;
            } else if (na.ac[snowmanxx] != null && ayf.this.s.a(na.ac[snowmanxx]) > 0) {
               snowmanx = true;
            }

            if (snowmanx) {
               this.w.add(snowman);
            }
         }

         this.x = new Comparator<mu>() {
            public int a(mu var1, mu var2x) {
               int snowman = zw.b(snowman.a());
               int snowmanx = zw.b(var2x.a());
               mw snowmanxx = null;
               mw snowmanxxx = null;
               if (c.this.y == 0) {
                  snowmanxx = na.ae[snowman];
                  snowmanxxx = na.ae[snowmanx];
               } else if (c.this.y == 1) {
                  snowmanxx = na.ac[snowman];
                  snowmanxxx = na.ac[snowmanx];
               } else if (c.this.y == 2) {
                  snowmanxx = na.ad[snowman];
                  snowmanxxx = na.ad[snowmanx];
               }

               if (snowmanxx != null || snowmanxxx != null) {
                  if (snowmanxx == null) {
                     return 1;
                  }

                  if (snowmanxxx == null) {
                     return -1;
                  }

                  int snowmanxxxx = ayf.this.s.a(snowmanxx);
                  int snowmanxxxxx = ayf.this.s.a(snowmanxxx);
                  if (snowmanxxxx != snowmanxxxxx) {
                     return (snowmanxxxx - snowmanxxxxx) * c.this.z;
                  }
               }

               return snowman - snowmanx;
            }
         };
      }

      @Override
      protected void a(int var1, int var2, bfx var3) {
         super.a(snowman, snowman, snowman);
         if (this.v == 0) {
            ayf.this.c(snowman + 115 - 18 + 1, snowman + 1 + 1, 72, 18);
         } else {
            ayf.this.c(snowman + 115 - 18, snowman + 1, 72, 18);
         }

         if (this.v == 1) {
            ayf.this.c(snowman + 165 - 18 + 1, snowman + 1 + 1, 18, 18);
         } else {
            ayf.this.c(snowman + 165 - 18, snowman + 1, 18, 18);
         }

         if (this.v == 2) {
            ayf.this.c(snowman + 215 - 18 + 1, snowman + 1 + 1, 36, 18);
         } else {
            ayf.this.c(snowman + 215 - 18, snowman + 1, 36, 18);
         }
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         mu snowman = this.c(snowman);
         zw snowmanx = snowman.a();
         ayf.this.a(snowman + 40, snowman, snowmanx);
         int snowmanxx = zw.b(snowmanx);
         this.a(na.ae[snowmanxx], snowman + 115, snowman, snowman % 2 == 0);
         this.a(na.ac[snowmanxx], snowman + 165, snowman, snowman % 2 == 0);
         this.a(snowman, snowman + 215, snowman, snowman % 2 == 0);
      }

      @Override
      protected String b(int var1) {
         if (snowman == 1) {
            return "stat.crafted";
         } else {
            return snowman == 2 ? "stat.used" : "stat.depleted";
         }
      }
   }

   class d extends awi {
      private final List<pm.a> v = Lists.newArrayList();

      public d(ave var2) {
         super(snowman, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, ayf.this.q.a * 4);
         this.b(false);

         for (pm.a snowman : pm.a.values()) {
            if (ayf.this.s.a(snowman.d) > 0 || ayf.this.s.a(snowman.e) > 0) {
               this.v.add(snowman);
            }
         }
      }

      @Override
      protected int b() {
         return this.v.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
      }

      @Override
      protected boolean a(int var1) {
         return false;
      }

      @Override
      protected int k() {
         return this.b() * ayf.this.q.a * 4;
      }

      @Override
      protected void a() {
         ayf.this.c();
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         pm.a snowman = this.v.get(snowman);
         String snowmanx = bnq.a("entity." + pm.b(snowman.a) + ".name");
         int snowmanxx = ayf.this.s.a(snowman.d);
         int snowmanxxx = ayf.this.s.a(snowman.e);
         String snowmanxxxx = bnq.a("stat.entityKills", snowmanxx, snowmanx);
         String snowmanxxxxx = bnq.a("stat.entityKilledBy", snowmanx, snowmanxxx);
         if (snowmanxx == 0) {
            snowmanxxxx = bnq.a("stat.entityKills.none", snowmanx);
         }

         if (snowmanxxx == 0) {
            snowmanxxxxx = bnq.a("stat.entityKilledBy.none", snowmanx);
         }

         ayf.this.c(ayf.this.q, snowmanx, snowman + 2 - 10, snowman + 1, 16777215);
         ayf.this.c(ayf.this.q, snowmanxxxx, snowman + 2, snowman + 1 + ayf.this.q.a, snowmanxx == 0 ? 6316128 : 9474192);
         ayf.this.c(ayf.this.q, snowmanxxxxx, snowman + 2, snowman + 1 + ayf.this.q.a * 2, snowmanxxx == 0 ? 6316128 : 9474192);
      }
   }

   abstract class e extends awi {
      protected int v = -1;
      protected List<mu> w;
      protected Comparator<mu> x;
      protected int y = -1;
      protected int z;

      protected e(ave var2) {
         super(snowman, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, 20);
         this.b(false);
         this.a(true, 20);
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
      }

      @Override
      protected boolean a(int var1) {
         return false;
      }

      @Override
      protected void a() {
         ayf.this.c();
      }

      @Override
      protected void a(int var1, int var2, bfx var3) {
         if (!Mouse.isButtonDown(0)) {
            this.v = -1;
         }

         if (this.v == 0) {
            ayf.this.c(snowman + 115 - 18, snowman + 1, 0, 0);
         } else {
            ayf.this.c(snowman + 115 - 18, snowman + 1, 0, 18);
         }

         if (this.v == 1) {
            ayf.this.c(snowman + 165 - 18, snowman + 1, 0, 0);
         } else {
            ayf.this.c(snowman + 165 - 18, snowman + 1, 0, 18);
         }

         if (this.v == 2) {
            ayf.this.c(snowman + 215 - 18, snowman + 1, 0, 0);
         } else {
            ayf.this.c(snowman + 215 - 18, snowman + 1, 0, 18);
         }

         if (this.y != -1) {
            int snowman = 79;
            int snowmanx = 18;
            if (this.y == 1) {
               snowman = 129;
            } else if (this.y == 2) {
               snowman = 179;
            }

            if (this.z == 1) {
               snowmanx = 36;
            }

            ayf.this.c(snowman + snowman, snowman + 1, snowmanx, 0);
         }
      }

      @Override
      protected void a(int var1, int var2) {
         this.v = -1;
         if (snowman >= 79 && snowman < 115) {
            this.v = 0;
         } else if (snowman >= 129 && snowman < 165) {
            this.v = 1;
         } else if (snowman >= 179 && snowman < 215) {
            this.v = 2;
         }

         if (this.v >= 0) {
            this.d(this.v);
            this.a.W().a(bpf.a(new jy("gui.button.press"), 1.0F));
         }
      }

      @Override
      protected final int b() {
         return this.w.size();
      }

      protected final mu c(int var1) {
         return this.w.get(snowman);
      }

      protected abstract String b(int var1);

      protected void a(mw var1, int var2, int var3, boolean var4) {
         if (snowman != null) {
            String snowman = snowman.a(ayf.this.s.a(snowman));
            ayf.this.c(ayf.this.q, snowman, snowman - ayf.this.q.a(snowman), snowman + 5, snowman ? 16777215 : 9474192);
         } else {
            String snowman = "-";
            ayf.this.c(ayf.this.q, snowman, snowman - ayf.this.q.a(snowman), snowman + 5, snowman ? 16777215 : 9474192);
         }
      }

      @Override
      protected void b(int var1, int var2) {
         if (snowman >= this.d && snowman <= this.e) {
            int snowman = this.c(snowman, snowman);
            int snowmanx = this.b / 2 - 92 - 16;
            if (snowman >= 0) {
               if (snowman < snowmanx + 40 || snowman > snowmanx + 40 + 20) {
                  return;
               }

               mu snowmanxx = this.c(snowman);
               this.a(snowmanxx, snowman, snowman);
            } else {
               String snowmanxx = "";
               if (snowman >= snowmanx + 115 - 18 && snowman <= snowmanx + 115) {
                  snowmanxx = this.b(0);
               } else if (snowman >= snowmanx + 165 - 18 && snowman <= snowmanx + 165) {
                  snowmanxx = this.b(1);
               } else {
                  if (snowman < snowmanx + 215 - 18 || snowman > snowmanx + 215) {
                     return;
                  }

                  snowmanxx = this.b(2);
               }

               snowmanxx = ("" + bnq.a(snowmanxx)).trim();
               if (snowmanxx.length() > 0) {
                  int snowmanxxx = snowman + 12;
                  int snowmanxxxx = snowman - 12;
                  int snowmanxxxxx = ayf.this.q.a(snowmanxx);
                  ayf.this.a(snowmanxxx - 3, snowmanxxxx - 3, snowmanxxx + snowmanxxxxx + 3, snowmanxxxx + 8 + 3, -1073741824, -1073741824);
                  ayf.this.q.a(snowmanxx, (float)snowmanxxx, (float)snowmanxxxx, -1);
               }
            }
         }
      }

      protected void a(mu var1, int var2, int var3) {
         if (snowman != null) {
            zw snowman = snowman.a();
            zx snowmanx = new zx(snowman);
            String snowmanxx = snowmanx.a();
            String snowmanxxx = ("" + bnq.a(snowmanxx + ".name")).trim();
            if (snowmanxxx.length() > 0) {
               int snowmanxxxx = snowman + 12;
               int snowmanxxxxx = snowman - 12;
               int snowmanxxxxxx = ayf.this.q.a(snowmanxxx);
               ayf.this.a(snowmanxxxx - 3, snowmanxxxxx - 3, snowmanxxxx + snowmanxxxxxx + 3, snowmanxxxxx + 8 + 3, -1073741824, -1073741824);
               ayf.this.q.a(snowmanxxx, (float)snowmanxxxx, (float)snowmanxxxxx, -1);
            }
         }
      }

      protected void d(int var1) {
         if (snowman != this.y) {
            this.y = snowman;
            this.z = -1;
         } else if (this.z == -1) {
            this.z = 1;
         } else {
            this.y = -1;
            this.z = 0;
         }

         Collections.sort(this.w, this.x);
      }
   }
}
