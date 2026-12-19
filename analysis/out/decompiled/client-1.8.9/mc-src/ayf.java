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
      this.a = ☃;
      this.s = ☃;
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
      avs ☃;
      this.n.add(☃ = new avs(2, this.l / 2 - 80, this.m - 52, 80, 20, bnq.a("stat.blocksButton")));
      avs ☃x;
      this.n.add(☃x = new avs(3, this.l / 2, this.m - 52, 80, 20, bnq.a("stat.itemsButton")));
      avs ☃xx;
      this.n.add(☃xx = new avs(4, this.l / 2 + 80, this.m - 52, 80, 20, bnq.a("stat.mobsButton")));
      if (this.i.b() == 0) {
         ☃.l = false;
      }

      if (this.h.b() == 0) {
         ☃x.l = false;
      }

      if (this.r.b() == 0) {
         ☃xx.l = false;
      }
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k == 0) {
            this.j.a(this.a);
         } else if (☃.k == 1) {
            this.t = this.g;
         } else if (☃.k == 3) {
            this.t = this.h;
         } else if (☃.k == 2) {
            this.t = this.i;
         } else if (☃.k == 4) {
            this.t = this.r;
         } else {
            this.t.a(☃);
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
         this.t.a(☃, ☃, ☃);
         this.a(this.q, this.f, this.l / 2, 20, 16777215);
         super.a(☃, ☃, ☃);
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
      this.b(☃ + 1, ☃ + 1);
      bfl.B();
      avc.c();
      this.k.a(new zx(☃, 1, 0), ☃ + 2, ☃ + 2);
      avc.a();
      bfl.C();
   }

   private void b(int var1, int var2) {
      this.c(☃, ☃, 0, 0);
   }

   private void c(int var1, int var2, int var3, int var4) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(c);
      float ☃ = 0.0078125F;
      float ☃x = 0.0078125F;
      int ☃xx = 18;
      int ☃xxx = 18;
      bfx ☃xxxx = bfx.a();
      bfd ☃xxxxx = ☃xxxx.c();
      ☃xxxxx.a(7, bms.g);
      ☃xxxxx.b((double)(☃ + 0), (double)(☃ + 18), (double)this.e).a((double)((☃ + 0) * 0.0078125F), (double)((☃ + 18) * 0.0078125F)).d();
      ☃xxxxx.b((double)(☃ + 18), (double)(☃ + 18), (double)this.e).a((double)((☃ + 18) * 0.0078125F), (double)((☃ + 18) * 0.0078125F)).d();
      ☃xxxxx.b((double)(☃ + 18), (double)(☃ + 0), (double)this.e).a((double)((☃ + 18) * 0.0078125F), (double)((☃ + 0) * 0.0078125F)).d();
      ☃xxxxx.b((double)(☃ + 0), (double)(☃ + 0), (double)this.e).a((double)((☃ + 0) * 0.0078125F), (double)((☃ + 0) * 0.0078125F)).d();
      ☃xxxx.b();
   }

   class a extends ayf.e {
      public a(ave var2) {
         super(☃);
         this.w = Lists.newArrayList();

         for (mu ☃ : na.e) {
            boolean ☃x = false;
            int ☃xx = zw.b(☃.a());
            if (ayf.this.s.a(☃) > 0) {
               ☃x = true;
            } else if (na.ad[☃xx] != null && ayf.this.s.a(na.ad[☃xx]) > 0) {
               ☃x = true;
            } else if (na.ac[☃xx] != null && ayf.this.s.a(na.ac[☃xx]) > 0) {
               ☃x = true;
            }

            if (☃x) {
               this.w.add(☃);
            }
         }

         this.x = new Comparator<mu>() {
            public int a(mu var1, mu var2x) {
               int ☃ = zw.b(☃.a());
               int ☃x = zw.b(var2x.a());
               mw ☃xx = null;
               mw ☃xxx = null;
               if (a.this.y == 2) {
                  ☃xx = na.ab[☃];
                  ☃xxx = na.ab[☃x];
               } else if (a.this.y == 0) {
                  ☃xx = na.ac[☃];
                  ☃xxx = na.ac[☃x];
               } else if (a.this.y == 1) {
                  ☃xx = na.ad[☃];
                  ☃xxx = na.ad[☃x];
               }

               if (☃xx != null || ☃xxx != null) {
                  if (☃xx == null) {
                     return 1;
                  }

                  if (☃xxx == null) {
                     return -1;
                  }

                  int ☃xxxx = ayf.this.s.a(☃xx);
                  int ☃xxxxx = ayf.this.s.a(☃xxx);
                  if (☃xxxx != ☃xxxxx) {
                     return (☃xxxx - ☃xxxxx) * a.this.z;
                  }
               }

               return ☃ - ☃x;
            }
         };
      }

      @Override
      protected void a(int var1, int var2, bfx var3) {
         super.a(☃, ☃, ☃);
         if (this.v == 0) {
            ayf.this.c(☃ + 115 - 18 + 1, ☃ + 1 + 1, 18, 18);
         } else {
            ayf.this.c(☃ + 115 - 18, ☃ + 1, 18, 18);
         }

         if (this.v == 1) {
            ayf.this.c(☃ + 165 - 18 + 1, ☃ + 1 + 1, 36, 18);
         } else {
            ayf.this.c(☃ + 165 - 18, ☃ + 1, 36, 18);
         }

         if (this.v == 2) {
            ayf.this.c(☃ + 215 - 18 + 1, ☃ + 1 + 1, 54, 18);
         } else {
            ayf.this.c(☃ + 215 - 18, ☃ + 1, 54, 18);
         }
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         mu ☃ = this.c(☃);
         zw ☃x = ☃.a();
         ayf.this.a(☃ + 40, ☃, ☃x);
         int ☃xx = zw.b(☃x);
         this.a(na.ac[☃xx], ☃ + 115, ☃, ☃ % 2 == 0);
         this.a(na.ad[☃xx], ☃ + 165, ☃, ☃ % 2 == 0);
         this.a(☃, ☃ + 215, ☃, ☃ % 2 == 0);
      }

      @Override
      protected String b(int var1) {
         if (☃ == 0) {
            return "stat.crafted";
         } else {
            return ☃ == 1 ? "stat.used" : "stat.mined";
         }
      }
   }

   class b extends awi {
      public b(ave var2) {
         super(☃, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, 10);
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
         mw ☃ = na.c.get(☃);
         ayf.this.c(ayf.this.q, ☃.e().c(), ☃ + 2, ☃ + 1, ☃ % 2 == 0 ? 16777215 : 9474192);
         String ☃x = ☃.a(ayf.this.s.a(☃));
         ayf.this.c(ayf.this.q, ☃x, ☃ + 2 + 213 - ayf.this.q.a(☃x), ☃ + 1, ☃ % 2 == 0 ? 16777215 : 9474192);
      }
   }

   class c extends ayf.e {
      public c(ave var2) {
         super(☃);
         this.w = Lists.newArrayList();

         for (mu ☃ : na.d) {
            boolean ☃x = false;
            int ☃xx = zw.b(☃.a());
            if (ayf.this.s.a(☃) > 0) {
               ☃x = true;
            } else if (na.ae[☃xx] != null && ayf.this.s.a(na.ae[☃xx]) > 0) {
               ☃x = true;
            } else if (na.ac[☃xx] != null && ayf.this.s.a(na.ac[☃xx]) > 0) {
               ☃x = true;
            }

            if (☃x) {
               this.w.add(☃);
            }
         }

         this.x = new Comparator<mu>() {
            public int a(mu var1, mu var2x) {
               int ☃ = zw.b(☃.a());
               int ☃x = zw.b(var2x.a());
               mw ☃xx = null;
               mw ☃xxx = null;
               if (c.this.y == 0) {
                  ☃xx = na.ae[☃];
                  ☃xxx = na.ae[☃x];
               } else if (c.this.y == 1) {
                  ☃xx = na.ac[☃];
                  ☃xxx = na.ac[☃x];
               } else if (c.this.y == 2) {
                  ☃xx = na.ad[☃];
                  ☃xxx = na.ad[☃x];
               }

               if (☃xx != null || ☃xxx != null) {
                  if (☃xx == null) {
                     return 1;
                  }

                  if (☃xxx == null) {
                     return -1;
                  }

                  int ☃xxxx = ayf.this.s.a(☃xx);
                  int ☃xxxxx = ayf.this.s.a(☃xxx);
                  if (☃xxxx != ☃xxxxx) {
                     return (☃xxxx - ☃xxxxx) * c.this.z;
                  }
               }

               return ☃ - ☃x;
            }
         };
      }

      @Override
      protected void a(int var1, int var2, bfx var3) {
         super.a(☃, ☃, ☃);
         if (this.v == 0) {
            ayf.this.c(☃ + 115 - 18 + 1, ☃ + 1 + 1, 72, 18);
         } else {
            ayf.this.c(☃ + 115 - 18, ☃ + 1, 72, 18);
         }

         if (this.v == 1) {
            ayf.this.c(☃ + 165 - 18 + 1, ☃ + 1 + 1, 18, 18);
         } else {
            ayf.this.c(☃ + 165 - 18, ☃ + 1, 18, 18);
         }

         if (this.v == 2) {
            ayf.this.c(☃ + 215 - 18 + 1, ☃ + 1 + 1, 36, 18);
         } else {
            ayf.this.c(☃ + 215 - 18, ☃ + 1, 36, 18);
         }
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         mu ☃ = this.c(☃);
         zw ☃x = ☃.a();
         ayf.this.a(☃ + 40, ☃, ☃x);
         int ☃xx = zw.b(☃x);
         this.a(na.ae[☃xx], ☃ + 115, ☃, ☃ % 2 == 0);
         this.a(na.ac[☃xx], ☃ + 165, ☃, ☃ % 2 == 0);
         this.a(☃, ☃ + 215, ☃, ☃ % 2 == 0);
      }

      @Override
      protected String b(int var1) {
         if (☃ == 1) {
            return "stat.crafted";
         } else {
            return ☃ == 2 ? "stat.used" : "stat.depleted";
         }
      }
   }

   class d extends awi {
      private final List<pm.a> v = Lists.newArrayList();

      public d(ave var2) {
         super(☃, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, ayf.this.q.a * 4);
         this.b(false);

         for (pm.a ☃ : pm.a.values()) {
            if (ayf.this.s.a(☃.d) > 0 || ayf.this.s.a(☃.e) > 0) {
               this.v.add(☃);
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
         pm.a ☃ = this.v.get(☃);
         String ☃x = bnq.a("entity." + pm.b(☃.a) + ".name");
         int ☃xx = ayf.this.s.a(☃.d);
         int ☃xxx = ayf.this.s.a(☃.e);
         String ☃xxxx = bnq.a("stat.entityKills", ☃xx, ☃x);
         String ☃xxxxx = bnq.a("stat.entityKilledBy", ☃x, ☃xxx);
         if (☃xx == 0) {
            ☃xxxx = bnq.a("stat.entityKills.none", ☃x);
         }

         if (☃xxx == 0) {
            ☃xxxxx = bnq.a("stat.entityKilledBy.none", ☃x);
         }

         ayf.this.c(ayf.this.q, ☃x, ☃ + 2 - 10, ☃ + 1, 16777215);
         ayf.this.c(ayf.this.q, ☃xxxx, ☃ + 2, ☃ + 1 + ayf.this.q.a, ☃xx == 0 ? 6316128 : 9474192);
         ayf.this.c(ayf.this.q, ☃xxxxx, ☃ + 2, ☃ + 1 + ayf.this.q.a * 2, ☃xxx == 0 ? 6316128 : 9474192);
      }
   }

   abstract class e extends awi {
      protected int v = -1;
      protected List<mu> w;
      protected Comparator<mu> x;
      protected int y = -1;
      protected int z;

      protected e(ave var2) {
         super(☃, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, 20);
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
            ayf.this.c(☃ + 115 - 18, ☃ + 1, 0, 0);
         } else {
            ayf.this.c(☃ + 115 - 18, ☃ + 1, 0, 18);
         }

         if (this.v == 1) {
            ayf.this.c(☃ + 165 - 18, ☃ + 1, 0, 0);
         } else {
            ayf.this.c(☃ + 165 - 18, ☃ + 1, 0, 18);
         }

         if (this.v == 2) {
            ayf.this.c(☃ + 215 - 18, ☃ + 1, 0, 0);
         } else {
            ayf.this.c(☃ + 215 - 18, ☃ + 1, 0, 18);
         }

         if (this.y != -1) {
            int ☃ = 79;
            int ☃x = 18;
            if (this.y == 1) {
               ☃ = 129;
            } else if (this.y == 2) {
               ☃ = 179;
            }

            if (this.z == 1) {
               ☃x = 36;
            }

            ayf.this.c(☃ + ☃, ☃ + 1, ☃x, 0);
         }
      }

      @Override
      protected void a(int var1, int var2) {
         this.v = -1;
         if (☃ >= 79 && ☃ < 115) {
            this.v = 0;
         } else if (☃ >= 129 && ☃ < 165) {
            this.v = 1;
         } else if (☃ >= 179 && ☃ < 215) {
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
         return this.w.get(☃);
      }

      protected abstract String b(int var1);

      protected void a(mw var1, int var2, int var3, boolean var4) {
         if (☃ != null) {
            String ☃ = ☃.a(ayf.this.s.a(☃));
            ayf.this.c(ayf.this.q, ☃, ☃ - ayf.this.q.a(☃), ☃ + 5, ☃ ? 16777215 : 9474192);
         } else {
            String ☃ = "-";
            ayf.this.c(ayf.this.q, ☃, ☃ - ayf.this.q.a(☃), ☃ + 5, ☃ ? 16777215 : 9474192);
         }
      }

      @Override
      protected void b(int var1, int var2) {
         if (☃ >= this.d && ☃ <= this.e) {
            int ☃ = this.c(☃, ☃);
            int ☃x = this.b / 2 - 92 - 16;
            if (☃ >= 0) {
               if (☃ < ☃x + 40 || ☃ > ☃x + 40 + 20) {
                  return;
               }

               mu ☃xx = this.c(☃);
               this.a(☃xx, ☃, ☃);
            } else {
               String ☃xx = "";
               if (☃ >= ☃x + 115 - 18 && ☃ <= ☃x + 115) {
                  ☃xx = this.b(0);
               } else if (☃ >= ☃x + 165 - 18 && ☃ <= ☃x + 165) {
                  ☃xx = this.b(1);
               } else {
                  if (☃ < ☃x + 215 - 18 || ☃ > ☃x + 215) {
                     return;
                  }

                  ☃xx = this.b(2);
               }

               ☃xx = ("" + bnq.a(☃xx)).trim();
               if (☃xx.length() > 0) {
                  int ☃xxx = ☃ + 12;
                  int ☃xxxx = ☃ - 12;
                  int ☃xxxxx = ayf.this.q.a(☃xx);
                  ayf.this.a(☃xxx - 3, ☃xxxx - 3, ☃xxx + ☃xxxxx + 3, ☃xxxx + 8 + 3, -1073741824, -1073741824);
                  ayf.this.q.a(☃xx, (float)☃xxx, (float)☃xxxx, -1);
               }
            }
         }
      }

      protected void a(mu var1, int var2, int var3) {
         if (☃ != null) {
            zw ☃ = ☃.a();
            zx ☃x = new zx(☃);
            String ☃xx = ☃x.a();
            String ☃xxx = ("" + bnq.a(☃xx + ".name")).trim();
            if (☃xxx.length() > 0) {
               int ☃xxxx = ☃ + 12;
               int ☃xxxxx = ☃ - 12;
               int ☃xxxxxx = ayf.this.q.a(☃xxx);
               ayf.this.a(☃xxxx - 3, ☃xxxxx - 3, ☃xxxx + ☃xxxxxx + 3, ☃xxxxx + 8 + 3, -1073741824, -1073741824);
               ayf.this.q.a(☃xxx, (float)☃xxxx, (float)☃xxxxx, -1);
            }
         }
      }

      protected void d(int var1) {
         if (☃ != this.y) {
            this.y = ☃;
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
