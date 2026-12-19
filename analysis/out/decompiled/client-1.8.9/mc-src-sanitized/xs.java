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
      this(snowman, snowman, cj.a);
   }

   public xs(wm var1, adm var2, cj var3) {
      this.i = snowman;
      this.j = snowman;
      this.f = snowman.d.cj();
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
            return snowman.b() == zy.aW && zd.a(snowman.i()) == zd.l;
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
   public void a(xn var1) {
      super.a(snowman);
      snowman.a(this, 0, this.g[0]);
      snowman.a(this, 1, this.g[1]);
      snowman.a(this, 2, this.g[2]);
      snowman.a(this, 3, this.f & -16);
      snowman.a(this, 4, this.h[0]);
      snowman.a(this, 5, this.h[1]);
      snowman.a(this, 6, this.h[2]);
   }

   @Override
   public void b() {
      super.b();

      for (int snowman = 0; snowman < this.e.size(); snowman++) {
         xn snowmanx = this.e.get(snowman);
         snowmanx.a(this, 0, this.g[0]);
         snowmanx.a(this, 1, this.g[1]);
         snowmanx.a(this, 2, this.g[2]);
         snowmanx.a(this, 3, this.f & -16);
         snowmanx.a(this, 4, this.h[0]);
         snowmanx.a(this, 5, this.h[1]);
         snowmanx.a(this, 6, this.h[2]);
      }
   }

   @Override
   public void b(int var1, int var2) {
      if (snowman >= 0 && snowman <= 2) {
         this.g[snowman] = snowman;
      } else if (snowman == 3) {
         this.f = snowman;
      } else if (snowman >= 4 && snowman <= 6) {
         this.h[snowman - 4] = snowman;
      } else {
         super.b(snowman, snowman);
      }
   }

   @Override
   public void a(og var1) {
      if (snowman == this.a) {
         zx snowman = snowman.a(0);
         if (snowman != null && snowman.v()) {
            if (!this.i.D) {
               int snowmanx = 0;

               for (int snowmanxx = -1; snowmanxx <= 1; snowmanxx++) {
                  for (int snowmanxxx = -1; snowmanxxx <= 1; snowmanxxx++) {
                     if ((snowmanxx != 0 || snowmanxxx != 0) && this.i.d(this.j.a(snowmanxxx, 0, snowmanxx)) && this.i.d(this.j.a(snowmanxxx, 1, snowmanxx))) {
                        if (this.i.p(this.j.a(snowmanxxx * 2, 0, snowmanxx * 2)).c() == afi.X) {
                           snowmanx++;
                        }

                        if (this.i.p(this.j.a(snowmanxxx * 2, 1, snowmanxx * 2)).c() == afi.X) {
                           snowmanx++;
                        }

                        if (snowmanxxx != 0 && snowmanxx != 0) {
                           if (this.i.p(this.j.a(snowmanxxx * 2, 0, snowmanxx)).c() == afi.X) {
                              snowmanx++;
                           }

                           if (this.i.p(this.j.a(snowmanxxx * 2, 1, snowmanxx)).c() == afi.X) {
                              snowmanx++;
                           }

                           if (this.i.p(this.j.a(snowmanxxx, 0, snowmanxx * 2)).c() == afi.X) {
                              snowmanx++;
                           }

                           if (this.i.p(this.j.a(snowmanxxx, 1, snowmanxx * 2)).c() == afi.X) {
                              snowmanx++;
                           }
                        }
                     }
                  }
               }

               this.k.setSeed(this.f);

               for (int snowmanxx = 0; snowmanxx < 3; snowmanxx++) {
                  this.g[snowmanxx] = ack.a(this.k, snowmanxx, snowmanx, snowman);
                  this.h[snowmanxx] = -1;
                  if (this.g[snowmanxx] < snowmanxx + 1) {
                     this.g[snowmanxx] = 0;
                  }
               }

               for (int snowmanxxxx = 0; snowmanxxxx < 3; snowmanxxxx++) {
                  if (this.g[snowmanxxxx] > 0) {
                     List<acl> snowmanxxxxx = this.a(snowman, snowmanxxxx, this.g[snowmanxxxx]);
                     if (snowmanxxxxx != null && !snowmanxxxxx.isEmpty()) {
                        acl snowmanxxxxxx = snowmanxxxxx.get(this.k.nextInt(snowmanxxxxx.size()));
                        this.h[snowmanxxxx] = snowmanxxxxxx.b.B | snowmanxxxxxx.c << 8;
                     }
                  }
               }

               this.b();
            }
         } else {
            for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
               this.g[snowmanx] = 0;
               this.h[snowmanx] = -1;
            }
         }
      }
   }

   @Override
   public boolean a(wn var1, int var2) {
      zx snowman = this.a.a(0);
      zx snowmanx = this.a.a(1);
      int snowmanxx = snowman + 1;
      if ((snowmanx == null || snowmanx.b < snowmanxx) && !snowman.bA.d) {
         return false;
      } else if (this.g[snowman] > 0 && snowman != null && (snowman.bB >= snowmanxx && snowman.bB >= this.g[snowman] || snowman.bA.d)) {
         if (!this.i.D) {
            List<acl> snowmanxxx = this.a(snowman, snowman, this.g[snowman]);
            boolean snowmanxxxx = snowman.b() == zy.aL;
            if (snowmanxxx != null) {
               snowman.b(snowmanxx);
               if (snowmanxxxx) {
                  snowman.a(zy.cd);
               }

               for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxx.size(); snowmanxxxxx++) {
                  acl snowmanxxxxxx = snowmanxxx.get(snowmanxxxxx);
                  if (snowmanxxxx) {
                     zy.cd.a(snowman, snowmanxxxxxx);
                  } else {
                     snowman.a(snowmanxxxxxx.b, snowmanxxxxxx.c);
                  }
               }

               if (!snowman.bA.d) {
                  snowmanx.b -= snowmanxx;
                  if (snowmanx.b <= 0) {
                     this.a.a(1, null);
                  }
               }

               snowman.b(na.W);
               this.a.p_();
               this.f = snowman.cj();
               this.a(this.a);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private List<acl> a(zx var1, int var2, int var3) {
      this.k.setSeed(this.f + snowman);
      List<acl> snowman = ack.b(this.k, snowman, snowman);
      if (snowman.b() == zy.aL && snowman != null && snowman.size() > 1) {
         snowman.remove(this.k.nextInt(snowman.size()));
      }

      return snowman;
   }

   public int e() {
      zx snowman = this.a.a(1);
      return snowman == null ? 0 : snowman.b;
   }

   @Override
   public void b(wn var1) {
      super.b(snowman);
      if (!this.i.D) {
         for (int snowman = 0; snowman < this.a.o_(); snowman++) {
            zx snowmanx = this.a.b(snowman);
            if (snowmanx != null) {
               snowman.a(snowmanx, false);
            }
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return this.i.p(this.j).c() != afi.bC ? false : !(snowman.e(this.j.n() + 0.5, this.j.o() + 0.5, this.j.p() + 0.5) > 64.0);
   }

   @Override
   public zx b(wn var1, int var2) {
      zx snowman = null;
      yg snowmanx = this.c.get(snowman);
      if (snowmanx != null && snowmanx.e()) {
         zx snowmanxx = snowmanx.d();
         snowman = snowmanxx.k();
         if (snowman == 0) {
            if (!this.a(snowmanxx, 2, 38, true)) {
               return null;
            }
         } else if (snowman == 1) {
            if (!this.a(snowmanxx, 2, 38, true)) {
               return null;
            }
         } else if (snowmanxx.b() == zy.aW && zd.a(snowmanxx.i()) == zd.l) {
            if (!this.a(snowmanxx, 1, 2, true)) {
               return null;
            }
         } else {
            if (this.c.get(0).e() || !this.c.get(0).a(snowmanxx)) {
               return null;
            }

            if (snowmanxx.n() && snowmanxx.b == 1) {
               this.c.get(0).d(snowmanxx.k());
               snowmanxx.b = 0;
            } else if (snowmanxx.b >= 1) {
               this.c.get(0).d(new zx(snowmanxx.b(), 1, snowmanxx.i()));
               snowmanxx.b--;
            }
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
}
