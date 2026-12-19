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
      this(snowman, snowman, cj.a, snowman);
   }

   public xk(wm var1, final adm var2, final cj var3, wn var4) {
      this.j = snowman;
      this.i = snowman;
      this.m = snowman;
      this.a(new yg(this.h, 0, 27, 47));
      this.a(new yg(this.h, 1, 76, 47));
      this.a(new yg(this.g, 2, 134, 47) {
         @Override
         public boolean a(zx var1) {
            return false;
         }

         @Override
         public boolean a(wn var1) {
            return (snowman.bA.d || snowman.bB >= xk.this.a) && xk.this.a > 0 && this.e();
         }

         @Override
         public void a(wn var1, zx var2x) {
            if (!snowman.bA.d) {
               snowman.a(-xk.this.a);
            }

            xk.this.h.a(0, null);
            if (xk.this.k > 0) {
               zx snowman = xk.this.h.a(1);
               if (snowman != null && snowman.b > xk.this.k) {
                  snowman.b = snowman.b - xk.this.k;
                  xk.this.h.a(1, snowman);
               } else {
                  xk.this.h.a(1, null);
               }
            } else {
               xk.this.h.a(1, null);
            }

            xk.this.a = 0;
            alz snowman = snowman.p(snowman);
            if (!snowman.bA.d && !snowman.D && snowman.c() == afi.cf && snowman.bc().nextFloat() < 0.12F) {
               int snowmanx = snowman.b(aez.b);
               if (++snowmanx > 2) {
                  snowman.g(snowman);
                  snowman.b(1020, snowman, 0);
               } else {
                  snowman.a(snowman, snowman.a(aez.b, snowmanx), 2);
                  snowman.b(1021, snowman, 0);
               }
            } else if (!snowman.D) {
               snowman.b(1021, snowman, 0);
            }
         }
      });

      for (int snowman = 0; snowman < 3; snowman++) {
         for (int snowmanx = 0; snowmanx < 9; snowmanx++) {
            this.a(new yg(snowman, snowmanx + snowman * 9 + 9, 8 + snowmanx * 18, 84 + snowman * 18));
         }
      }

      for (int snowman = 0; snowman < 9; snowman++) {
         this.a(new yg(snowman, snowman, 8 + snowman * 18, 142));
      }
   }

   @Override
   public void a(og var1) {
      super.a(snowman);
      if (snowman == this.h) {
         this.e();
      }
   }

   public void e() {
      int snowman = 0;
      int snowmanx = 1;
      int snowmanxx = 1;
      int snowmanxxx = 1;
      int snowmanxxxx = 2;
      int snowmanxxxxx = 1;
      int snowmanxxxxxx = 1;
      zx snowmanxxxxxxx = this.h.a(0);
      this.a = 1;
      int snowmanxxxxxxxx = 0;
      int snowmanxxxxxxxxx = 0;
      int snowmanxxxxxxxxxx = 0;
      if (snowmanxxxxxxx == null) {
         this.g.a(0, null);
         this.a = 0;
      } else {
         zx snowmanxxxxxxxxxxx = snowmanxxxxxxx.k();
         zx snowmanxxxxxxxxxxxx = this.h.a(1);
         Map<Integer, Integer> snowmanxxxxxxxxxxxxx = ack.a(snowmanxxxxxxxxxxx);
         boolean snowmanxxxxxxxxxxxxxx = false;
         snowmanxxxxxxxxx += snowmanxxxxxxx.A() + (snowmanxxxxxxxxxxxx == null ? 0 : snowmanxxxxxxxxxxxx.A());
         this.k = 0;
         if (snowmanxxxxxxxxxxxx != null) {
            snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.b() == zy.cd && zy.cd.h(snowmanxxxxxxxxxxxx).c() > 0;
            if (snowmanxxxxxxxxxxx.e() && snowmanxxxxxxxxxxx.b().a(snowmanxxxxxxx, snowmanxxxxxxxxxxxx)) {
               int snowmanxxxxxxxxxxxxxxx = Math.min(snowmanxxxxxxxxxxx.h(), snowmanxxxxxxxxxxx.j() / 4);
               if (snowmanxxxxxxxxxxxxxxx <= 0) {
                  this.g.a(0, null);
                  this.a = 0;
                  return;
               }

               int snowmanxxxxxxxxxxxxxxxx;
               for (snowmanxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxx > 0 && snowmanxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxx.b; snowmanxxxxxxxxxxxxxxxx++) {
                  int snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.h() - snowmanxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxx.b(snowmanxxxxxxxxxxxxxxxxx);
                  snowmanxxxxxxxx++;
                  snowmanxxxxxxxxxxxxxxx = Math.min(snowmanxxxxxxxxxxx.h(), snowmanxxxxxxxxxxx.j() / 4);
               }

               this.k = snowmanxxxxxxxxxxxxxxxx;
            } else {
               if (!snowmanxxxxxxxxxxxxxx && (snowmanxxxxxxxxxxx.b() != snowmanxxxxxxxxxxxx.b() || !snowmanxxxxxxxxxxx.e())) {
                  this.g.a(0, null);
                  this.a = 0;
                  return;
               }

               if (snowmanxxxxxxxxxxx.e() && !snowmanxxxxxxxxxxxxxx) {
                  int snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxx.j() - snowmanxxxxxxx.h();
                  int snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.j() - snowmanxxxxxxxxxxxx.h();
                  int snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxx.j() * 12 / 100;
                  int snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx;
                  int snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.j() - snowmanxxxxxxxxxxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxxxxxxxxxxx < 0) {
                     snowmanxxxxxxxxxxxxxxxxxxxx = 0;
                  }

                  if (snowmanxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxx.i()) {
                     snowmanxxxxxxxxxxx.b(snowmanxxxxxxxxxxxxxxxxxxxx);
                     snowmanxxxxxxxx += 2;
                  }
               }

               Map<Integer, Integer> snowmanxxxxxxxxxxxxxxxxxxxxx = ack.a(snowmanxxxxxxxxxxxx);

               for (int snowmanxxxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxxxxxxxxx.keySet()) {
                  aci snowmanxxxxxxxxxxxxxxxxxxxxxxx = aci.c(snowmanxxxxxxxxxxxxxxxxxxxxxx);
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxx != null) {
                     int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.containsKey(snowmanxxxxxxxxxxxxxxxxxxxxxx) ? snowmanxxxxxxxxxxxxx.get(snowmanxxxxxxxxxxxxxxxxxxxxxx) : 0;
                     int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.get(snowmanxxxxxxxxxxxxxxxxxxxxxx);
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxx == snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                        ? ++snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                        : Math.max(snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx);
                     boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxx);
                     if (this.m.bA.d || snowmanxxxxxxx.b() == zy.cd) {
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = true;
                     }

                     for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxx.keySet()) {
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxxxxxxx && !snowmanxxxxxxxxxxxxxxxxxxxxxxx.a(aci.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx))) {
                           snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = false;
                           snowmanxxxxxxxx++;
                        }
                     }

                     if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx > snowmanxxxxxxxxxxxxxxxxxxxxxxx.b()) {
                           snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx.b();
                        }

                        snowmanxxxxxxxxxxxxx.put(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx);
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                        switch (snowmanxxxxxxxxxxxxxxxxxxxxxxx.d()) {
                           case 1:
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8;
                              break;
                           case 2:
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 4;
                           case 3:
                           case 4:
                           case 6:
                           case 7:
                           case 8:
                           case 9:
                           default:
                              break;
                           case 5:
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 2;
                              break;
                           case 10:
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1;
                        }

                        if (snowmanxxxxxxxxxxxxxx) {
                           snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.max(1, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx / 2);
                        }

                        snowmanxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
                     }
                  }
               }
            }
         }

         if (StringUtils.isBlank(this.l)) {
            if (snowmanxxxxxxx.s()) {
               snowmanxxxxxxxxxx = 1;
               snowmanxxxxxxxx += snowmanxxxxxxxxxx;
               snowmanxxxxxxxxxxx.r();
            }
         } else if (!this.l.equals(snowmanxxxxxxx.q())) {
            snowmanxxxxxxxxxx = 1;
            snowmanxxxxxxxx += snowmanxxxxxxxxxx;
            snowmanxxxxxxxxxxx.c(this.l);
         }

         this.a = snowmanxxxxxxxxx + snowmanxxxxxxxx;
         if (snowmanxxxxxxxx <= 0) {
            snowmanxxxxxxxxxxx = null;
         }

         if (snowmanxxxxxxxxxx == snowmanxxxxxxxx && snowmanxxxxxxxxxx > 0 && this.a >= 40) {
            this.a = 39;
         }

         if (this.a >= 40 && !this.m.bA.d) {
            snowmanxxxxxxxxxxx = null;
         }

         if (snowmanxxxxxxxxxxx != null) {
            int snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.A();
            if (snowmanxxxxxxxxxxxx != null && snowmanxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxx.A()) {
               snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.A();
            }

            snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx * 2 + 1;
            snowmanxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxxxxxx);
            ack.a(snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxx);
         }

         this.g.a(0, snowmanxxxxxxxxxxx);
         this.b();
      }
   }

   @Override
   public void a(xn var1) {
      super.a(snowman);
      snowman.a(this, 0, this.a);
   }

   @Override
   public void b(int var1, int var2) {
      if (snowman == 0) {
         this.a = snowman;
      }
   }

   @Override
   public void b(wn var1) {
      super.b(snowman);
      if (!this.i.D) {
         for (int snowman = 0; snowman < this.h.o_(); snowman++) {
            zx snowmanx = this.h.b(snowman);
            if (snowmanx != null) {
               snowman.a(snowmanx, false);
            }
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return this.i.p(this.j).c() != afi.cf ? false : !(snowman.e(this.j.n() + 0.5, this.j.o() + 0.5, this.j.p() + 0.5) > 64.0);
   }

   @Override
   public zx b(wn var1, int var2) {
      zx snowman = null;
      yg snowmanx = this.c.get(snowman);
      if (snowmanx != null && snowmanx.e()) {
         zx snowmanxx = snowmanx.d();
         snowman = snowmanxx.k();
         if (snowman == 2) {
            if (!this.a(snowmanxx, 3, 39, true)) {
               return null;
            }

            snowmanx.a(snowmanxx, snowman);
         } else if (snowman != 0 && snowman != 1) {
            if (snowman >= 3 && snowman < 39 && !this.a(snowmanxx, 0, 2, false)) {
               return null;
            }
         } else if (!this.a(snowmanxx, 3, 39, false)) {
            return null;
         }

         if (snowmanxx.b == 0) {
            snowmanx.d(null);
         } else {
            snowmanx.f();
         }

         if (snowmanxx.b == snowman.b) {
            return null;
         }

         snowmanx.a(snowman, snowmanxx);
      }

      return snowman;
   }

   public void a(String var1) {
      this.l = snowman;
      if (this.a(2).e()) {
         zx snowman = this.a(2).d();
         if (StringUtils.isBlank(snowman)) {
            snowman.r();
         } else {
            snowman.c(this.l);
         }
      }

      this.e();
   }
}
