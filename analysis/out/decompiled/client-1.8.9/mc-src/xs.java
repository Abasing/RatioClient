import java.util.List;
import java.util.Random;

public class xs extends xi {
   public og a = new oq("Enchant", true, 2) {
      @Override
      public int q_() {
         return 64;
      }

      @Override
      public void p_() {
         super.p_();
         xs.this.a(this);
      }
   };
   private adm i;
   private cj j;
   private Random k = new Random();
   public int f;
   public int[] g = new int[3];
   public int[] h = new int[]{-1, -1, -1};

   public xs(wm var1, adm var2) {
      this(☃, ☃, cj.a);
   }

   public xs(wm var1, adm var2, cj var3) {
      this.i = ☃;
      this.j = ☃;
      this.f = ☃.d.cj();
      this.a(new yg(this.a, 0, 15, 47) {
         @Override
         public boolean a(zx var1) {
            return true;
         }

         @Override
         public int a() {
            return 1;
         }
      });
      this.a(new yg(this.a, 1, 35, 47) {
         @Override
         public boolean a(zx var1) {
            return ☃.b() == zy.aW && zd.a(☃.i()) == zd.l;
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
   public void a(xn var1) {
      super.a(☃);
      ☃.a(this, 0, this.g[0]);
      ☃.a(this, 1, this.g[1]);
      ☃.a(this, 2, this.g[2]);
      ☃.a(this, 3, this.f & -16);
      ☃.a(this, 4, this.h[0]);
      ☃.a(this, 5, this.h[1]);
      ☃.a(this, 6, this.h[2]);
   }

   @Override
   public void b() {
      super.b();

      for (int ☃ = 0; ☃ < this.e.size(); ☃++) {
         xn ☃x = this.e.get(☃);
         ☃x.a(this, 0, this.g[0]);
         ☃x.a(this, 1, this.g[1]);
         ☃x.a(this, 2, this.g[2]);
         ☃x.a(this, 3, this.f & -16);
         ☃x.a(this, 4, this.h[0]);
         ☃x.a(this, 5, this.h[1]);
         ☃x.a(this, 6, this.h[2]);
      }
   }

   @Override
   public void b(int var1, int var2) {
      if (☃ >= 0 && ☃ <= 2) {
         this.g[☃] = ☃;
      } else if (☃ == 3) {
         this.f = ☃;
      } else if (☃ >= 4 && ☃ <= 6) {
         this.h[☃ - 4] = ☃;
      } else {
         super.b(☃, ☃);
      }
   }

   @Override
   public void a(og var1) {
      if (☃ == this.a) {
         zx ☃ = ☃.a(0);
         if (☃ != null && ☃.v()) {
            if (!this.i.D) {
               int ☃x = 0;

               for (int ☃xx = -1; ☃xx <= 1; ☃xx++) {
                  for (int ☃xxx = -1; ☃xxx <= 1; ☃xxx++) {
                     if ((☃xx != 0 || ☃xxx != 0) && this.i.d(this.j.a(☃xxx, 0, ☃xx)) && this.i.d(this.j.a(☃xxx, 1, ☃xx))) {
                        if (this.i.p(this.j.a(☃xxx * 2, 0, ☃xx * 2)).c() == afi.X) {
                           ☃x++;
                        }

                        if (this.i.p(this.j.a(☃xxx * 2, 1, ☃xx * 2)).c() == afi.X) {
                           ☃x++;
                        }

                        if (☃xxx != 0 && ☃xx != 0) {
                           if (this.i.p(this.j.a(☃xxx * 2, 0, ☃xx)).c() == afi.X) {
                              ☃x++;
                           }

                           if (this.i.p(this.j.a(☃xxx * 2, 1, ☃xx)).c() == afi.X) {
                              ☃x++;
                           }

                           if (this.i.p(this.j.a(☃xxx, 0, ☃xx * 2)).c() == afi.X) {
                              ☃x++;
                           }

                           if (this.i.p(this.j.a(☃xxx, 1, ☃xx * 2)).c() == afi.X) {
                              ☃x++;
                           }
                        }
                     }
                  }
               }

               this.k.setSeed(this.f);

               for (int ☃xx = 0; ☃xx < 3; ☃xx++) {
                  this.g[☃xx] = ack.a(this.k, ☃xx, ☃x, ☃);
                  this.h[☃xx] = -1;
                  if (this.g[☃xx] < ☃xx + 1) {
                     this.g[☃xx] = 0;
                  }
               }

               for (int ☃xxxx = 0; ☃xxxx < 3; ☃xxxx++) {
                  if (this.g[☃xxxx] > 0) {
                     List<acl> ☃xxxxx = this.a(☃, ☃xxxx, this.g[☃xxxx]);
                     if (☃xxxxx != null && !☃xxxxx.isEmpty()) {
                        acl ☃xxxxxx = ☃xxxxx.get(this.k.nextInt(☃xxxxx.size()));
                        this.h[☃xxxx] = ☃xxxxxx.b.B | ☃xxxxxx.c << 8;
                     }
                  }
               }

               this.b();
            }
         } else {
            for (int ☃x = 0; ☃x < 3; ☃x++) {
               this.g[☃x] = 0;
               this.h[☃x] = -1;
            }
         }
      }
   }

   @Override
   public boolean a(wn var1, int var2) {
      zx ☃ = this.a.a(0);
      zx ☃x = this.a.a(1);
      int ☃xx = ☃ + 1;
      if ((☃x == null || ☃x.b < ☃xx) && !☃.bA.d) {
         return false;
      } else if (this.g[☃] > 0 && ☃ != null && (☃.bB >= ☃xx && ☃.bB >= this.g[☃] || ☃.bA.d)) {
         if (!this.i.D) {
            List<acl> ☃xxx = this.a(☃, ☃, this.g[☃]);
            boolean ☃xxxx = ☃.b() == zy.aL;
            if (☃xxx != null) {
               ☃.b(☃xx);
               if (☃xxxx) {
                  ☃.a(zy.cd);
               }

               for (int ☃xxxxx = 0; ☃xxxxx < ☃xxx.size(); ☃xxxxx++) {
                  acl ☃xxxxxx = ☃xxx.get(☃xxxxx);
                  if (☃xxxx) {
                     zy.cd.a(☃, ☃xxxxxx);
                  } else {
                     ☃.a(☃xxxxxx.b, ☃xxxxxx.c);
                  }
               }

               if (!☃.bA.d) {
                  ☃x.b -= ☃xx;
                  if (☃x.b <= 0) {
                     this.a.a(1, null);
                  }
               }

               ☃.b(na.W);
               this.a.p_();
               this.f = ☃.cj();
               this.a(this.a);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private List<acl> a(zx var1, int var2, int var3) {
      this.k.setSeed(this.f + ☃);
      List<acl> ☃ = ack.b(this.k, ☃, ☃);
      if (☃.b() == zy.aL && ☃ != null && ☃.size() > 1) {
         ☃.remove(this.k.nextInt(☃.size()));
      }

      return ☃;
   }

   public int e() {
      zx ☃ = this.a.a(1);
      return ☃ == null ? 0 : ☃.b;
   }

   @Override
   public void b(wn var1) {
      super.b(☃);
      if (!this.i.D) {
         for (int ☃ = 0; ☃ < this.a.o_(); ☃++) {
            zx ☃x = this.a.b(☃);
            if (☃x != null) {
               ☃.a(☃x, false);
            }
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return this.i.p(this.j).c() != afi.bC ? false : !(☃.e(this.j.n() + 0.5, this.j.o() + 0.5, this.j.p() + 0.5) > 64.0);
   }

   @Override
   public zx b(wn var1, int var2) {
      zx ☃ = null;
      yg ☃x = this.c.get(☃);
      if (☃x != null && ☃x.e()) {
         zx ☃xx = ☃x.d();
         ☃ = ☃xx.k();
         if (☃ == 0) {
            if (!this.a(☃xx, 2, 38, true)) {
               return null;
            }
         } else if (☃ == 1) {
            if (!this.a(☃xx, 2, 38, true)) {
               return null;
            }
         } else if (☃xx.b() == zy.aW && zd.a(☃xx.i()) == zd.l) {
            if (!this.a(☃xx, 1, 2, true)) {
               return null;
            }
         } else {
            if (this.c.get(0).e() || !this.c.get(0).a(☃xx)) {
               return null;
            }

            if (☃xx.n() && ☃xx.b == 1) {
               this.c.get(0).d(☃xx.k());
               ☃xx.b = 0;
            } else if (☃xx.b >= 1) {
               this.c.get(0).d(new zx(☃xx.b(), 1, ☃xx.i()));
               ☃xx.b--;
            }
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
}
