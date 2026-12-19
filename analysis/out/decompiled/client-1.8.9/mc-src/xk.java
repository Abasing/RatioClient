import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class xk extends xi {
   private static final Logger f = LogManager.getLogger();
   private og g = new ye();
   private og h = new oq("Repair", true, 2) {
      @Override
      public void p_() {
         super.p_();
         xk.this.a(this);
      }
   };
   private adm i;
   private cj j;
   public int a;
   private int k;
   private String l;
   private final wn m;

   public xk(wm var1, adm var2, wn var3) {
      this(☃, ☃, cj.a, ☃);
   }

   public xk(wm var1, final adm var2, final cj var3, wn var4) {
      this.j = ☃;
      this.i = ☃;
      this.m = ☃;
      this.a(new yg(this.h, 0, 27, 47));
      this.a(new yg(this.h, 1, 76, 47));
      this.a(new yg(this.g, 2, 134, 47) {
         @Override
         public boolean a(zx var1) {
            return false;
         }

         @Override
         public boolean a(wn var1) {
            return (☃.bA.d || ☃.bB >= xk.this.a) && xk.this.a > 0 && this.e();
         }

         @Override
         public void a(wn var1, zx var2x) {
            if (!☃.bA.d) {
               ☃.a(-xk.this.a);
            }

            xk.this.h.a(0, null);
            if (xk.this.k > 0) {
               zx ☃ = xk.this.h.a(1);
               if (☃ != null && ☃.b > xk.this.k) {
                  ☃.b = ☃.b - xk.this.k;
                  xk.this.h.a(1, ☃);
               } else {
                  xk.this.h.a(1, null);
               }
            } else {
               xk.this.h.a(1, null);
            }

            xk.this.a = 0;
            alz ☃ = ☃.p(☃);
            if (!☃.bA.d && !☃.D && ☃.c() == afi.cf && ☃.bc().nextFloat() < 0.12F) {
               int ☃x = ☃.b(aez.b);
               if (++☃x > 2) {
                  ☃.g(☃);
                  ☃.b(1020, ☃, 0);
               } else {
                  ☃.a(☃, ☃.a(aez.b, ☃x), 2);
                  ☃.b(1021, ☃, 0);
               }
            } else if (!☃.D) {
               ☃.b(1021, ☃, 0);
            }
         }
      });

      for (int ☃ = 0; ☃ < 3; ☃++) {
         for (int ☃x = 0; ☃x < 9; ☃x++) {
            this.a(new yg(☃, ☃x + ☃ * 9 + 9, 8 + ☃x * 18, 84 + ☃ * 18));
         }
      }

      for (int ☃ = 0; ☃ < 9; ☃++) {
         this.a(new yg(☃, ☃, 8 + ☃ * 18, 142));
      }
   }

   @Override
   public void a(og var1) {
      super.a(☃);
      if (☃ == this.h) {
         this.e();
      }
   }

   public void e() {
      int ☃ = 0;
      int ☃x = 1;
      int ☃xx = 1;
      int ☃xxx = 1;
      int ☃xxxx = 2;
      int ☃xxxxx = 1;
      int ☃xxxxxx = 1;
      zx ☃xxxxxxx = this.h.a(0);
      this.a = 1;
      int ☃xxxxxxxx = 0;
      int ☃xxxxxxxxx = 0;
      int ☃xxxxxxxxxx = 0;
      if (☃xxxxxxx == null) {
         this.g.a(0, null);
         this.a = 0;
      } else {
         zx ☃xxxxxxxxxxx = ☃xxxxxxx.k();
         zx ☃xxxxxxxxxxxx = this.h.a(1);
         Map<Integer, Integer> ☃xxxxxxxxxxxxx = ack.a(☃xxxxxxxxxxx);
         boolean ☃xxxxxxxxxxxxxx = false;
         ☃xxxxxxxxx += ☃xxxxxxx.A() + (☃xxxxxxxxxxxx == null ? 0 : ☃xxxxxxxxxxxx.A());
         this.k = 0;
         if (☃xxxxxxxxxxxx != null) {
            ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxx.b() == zy.cd && zy.cd.h(☃xxxxxxxxxxxx).c() > 0;
            if (☃xxxxxxxxxxx.e() && ☃xxxxxxxxxxx.b().a(☃xxxxxxx, ☃xxxxxxxxxxxx)) {
               int ☃xxxxxxxxxxxxxxx = Math.min(☃xxxxxxxxxxx.h(), ☃xxxxxxxxxxx.j() / 4);
               if (☃xxxxxxxxxxxxxxx <= 0) {
                  this.g.a(0, null);
                  this.a = 0;
                  return;
               }

               int ☃xxxxxxxxxxxxxxxx;
               for (☃xxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxx > 0 && ☃xxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxx.b; ☃xxxxxxxxxxxxxxxx++) {
                  int ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx.h() - ☃xxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxx.b(☃xxxxxxxxxxxxxxxxx);
                  ☃xxxxxxxx++;
                  ☃xxxxxxxxxxxxxxx = Math.min(☃xxxxxxxxxxx.h(), ☃xxxxxxxxxxx.j() / 4);
               }

               this.k = ☃xxxxxxxxxxxxxxxx;
            } else {
               if (!☃xxxxxxxxxxxxxx && (☃xxxxxxxxxxx.b() != ☃xxxxxxxxxxxx.b() || !☃xxxxxxxxxxx.e())) {
                  this.g.a(0, null);
                  this.a = 0;
                  return;
               }

               if (☃xxxxxxxxxxx.e() && !☃xxxxxxxxxxxxxx) {
                  int ☃xxxxxxxxxxxxxxxx = ☃xxxxxxx.j() - ☃xxxxxxx.h();
                  int ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx.j() - ☃xxxxxxxxxxxx.h();
                  int ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxx.j() * 12 / 100;
                  int ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx;
                  int ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx.j() - ☃xxxxxxxxxxxxxxxxxxx;
                  if (☃xxxxxxxxxxxxxxxxxxxx < 0) {
                     ☃xxxxxxxxxxxxxxxxxxxx = 0;
                  }

                  if (☃xxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxx.i()) {
                     ☃xxxxxxxxxxx.b(☃xxxxxxxxxxxxxxxxxxxx);
                     ☃xxxxxxxx += 2;
                  }
               }

               Map<Integer, Integer> ☃xxxxxxxxxxxxxxxxxxxxx = ack.a(☃xxxxxxxxxxxx);

               for (int ☃xxxxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxxxxxxxxx.keySet()) {
                  aci ☃xxxxxxxxxxxxxxxxxxxxxxx = aci.c(☃xxxxxxxxxxxxxxxxxxxxxx);
                  if (☃xxxxxxxxxxxxxxxxxxxxxxx != null) {
                     int ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.containsKey(☃xxxxxxxxxxxxxxxxxxxxxx) ? ☃xxxxxxxxxxxxx.get(☃xxxxxxxxxxxxxxxxxxxxxx) : 0;
                     int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.get(☃xxxxxxxxxxxxxxxxxxxxxx);
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxx == ☃xxxxxxxxxxxxxxxxxxxxxxxxx
                        ? ++☃xxxxxxxxxxxxxxxxxxxxxxxxx
                        : Math.max(☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx);
                     boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.a(☃xxxxxxx);
                     if (this.m.bA.d || ☃xxxxxxx.b() == zy.cd) {
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = true;
                     }

                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxx.keySet()) {
                        if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxxxxxxx && !☃xxxxxxxxxxxxxxxxxxxxxxx.a(aci.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxx))) {
                           ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = false;
                           ☃xxxxxxxx++;
                        }
                     }

                     if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx) {
                        if (☃xxxxxxxxxxxxxxxxxxxxxxxxx > ☃xxxxxxxxxxxxxxxxxxxxxxx.b()) {
                           ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.b();
                        }

                        ☃xxxxxxxxxxxxx.put(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx);
                        int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                        switch (☃xxxxxxxxxxxxxxxxxxxxxxx.d()) {
                           case 1:
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8;
                              break;
                           case 2:
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 4;
                           case 3:
                           case 4:
                           case 6:
                           case 7:
                           case 8:
                           case 9:
                           default:
                              break;
                           case 5:
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 2;
                              break;
                           case 10:
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1;
                        }

                        if (☃xxxxxxxxxxxxxx) {
                           ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.max(1, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx / 2);
                        }

                        ☃xxxxxxxx += ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
                     }
                  }
               }
            }
         }

         if (StringUtils.isBlank(this.l)) {
            if (☃xxxxxxx.s()) {
               ☃xxxxxxxxxx = 1;
               ☃xxxxxxxx += ☃xxxxxxxxxx;
               ☃xxxxxxxxxxx.r();
            }
         } else if (!this.l.equals(☃xxxxxxx.q())) {
            ☃xxxxxxxxxx = 1;
            ☃xxxxxxxx += ☃xxxxxxxxxx;
            ☃xxxxxxxxxxx.c(this.l);
         }

         this.a = ☃xxxxxxxxx + ☃xxxxxxxx;
         if (☃xxxxxxxx <= 0) {
            ☃xxxxxxxxxxx = null;
         }

         if (☃xxxxxxxxxx == ☃xxxxxxxx && ☃xxxxxxxxxx > 0 && this.a >= 40) {
            this.a = 39;
         }

         if (this.a >= 40 && !this.m.bA.d) {
            ☃xxxxxxxxxxx = null;
         }

         if (☃xxxxxxxxxxx != null) {
            int ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx.A();
            if (☃xxxxxxxxxxxx != null && ☃xxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxx.A()) {
               ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx.A();
            }

            ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx * 2 + 1;
            ☃xxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxxxxxx);
            ack.a(☃xxxxxxxxxxxxx, ☃xxxxxxxxxxx);
         }

         this.g.a(0, ☃xxxxxxxxxxx);
         this.b();
      }
   }

   @Override
   public void a(xn var1) {
      super.a(☃);
      ☃.a(this, 0, this.a);
   }

   @Override
   public void b(int var1, int var2) {
      if (☃ == 0) {
         this.a = ☃;
      }
   }

   @Override
   public void b(wn var1) {
      super.b(☃);
      if (!this.i.D) {
         for (int ☃ = 0; ☃ < this.h.o_(); ☃++) {
            zx ☃x = this.h.b(☃);
            if (☃x != null) {
               ☃.a(☃x, false);
            }
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return this.i.p(this.j).c() != afi.cf ? false : !(☃.e(this.j.n() + 0.5, this.j.o() + 0.5, this.j.p() + 0.5) > 64.0);
   }

   @Override
   public zx b(wn var1, int var2) {
      zx ☃ = null;
      yg ☃x = this.c.get(☃);
      if (☃x != null && ☃x.e()) {
         zx ☃xx = ☃x.d();
         ☃ = ☃xx.k();
         if (☃ == 2) {
            if (!this.a(☃xx, 3, 39, true)) {
               return null;
            }

            ☃x.a(☃xx, ☃);
         } else if (☃ != 0 && ☃ != 1) {
            if (☃ >= 3 && ☃ < 39 && !this.a(☃xx, 0, 2, false)) {
               return null;
            }
         } else if (!this.a(☃xx, 3, 39, false)) {
            return null;
         }

         if (☃xx.b == 0) {
            ☃x.d(null);
         } else {
            ☃x.f();
         }

         if (☃xx.b == ☃.b) {
            return null;
         }

         ☃x.a(☃, ☃xx);
      }

      return ☃;
   }

   public void a(String var1) {
      this.l = ☃;
      if (this.a(2).e()) {
         zx ☃ = this.a(2).d();
         if (StringUtils.isBlank(☃)) {
            ☃.r();
         } else {
            ☃.c(this.l);
         }
      }

      this.e();
   }
}
