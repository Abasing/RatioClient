import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;

public abstract class xi {
   public List<zx> b = Lists.newArrayList();
   public List<yg> c = Lists.newArrayList();
   public int d;
   private short a;
   private int f = -1;
   private int g;
   private final Set<yg> h = Sets.newHashSet();
   protected List<xn> e = Lists.newArrayList();
   private Set<wn> i = Sets.newHashSet();

   protected yg a(yg var1) {
      snowman.e = this.c.size();
      this.c.add(snowman);
      this.b.add(null);
      return snowman;
   }

   public void a(xn var1) {
      if (this.e.contains(snowman)) {
         throw new IllegalArgumentException("Listener already listening");
      } else {
         this.e.add(snowman);
         snowman.a(this, this.a());
         this.b();
      }
   }

   public void b(xn var1) {
      this.e.remove(snowman);
   }

   public List<zx> a() {
      List<zx> snowman = Lists.newArrayList();

      for (int snowmanx = 0; snowmanx < this.c.size(); snowmanx++) {
         snowman.add(this.c.get(snowmanx).d());
      }

      return snowman;
   }

   public void b() {
      for (int snowman = 0; snowman < this.c.size(); snowman++) {
         zx snowmanx = this.c.get(snowman).d();
         zx snowmanxx = this.b.get(snowman);
         if (!zx.b(snowmanxx, snowmanx)) {
            snowmanxx = snowmanx == null ? null : snowmanx.k();
            this.b.set(snowman, snowmanxx);

            for (int snowmanxxx = 0; snowmanxxx < this.e.size(); snowmanxxx++) {
               this.e.get(snowmanxxx).a(this, snowman, snowmanxx);
            }
         }
      }
   }

   public boolean a(wn var1, int var2) {
      return false;
   }

   public yg a(og var1, int var2) {
      for (int snowman = 0; snowman < this.c.size(); snowman++) {
         yg snowmanx = this.c.get(snowman);
         if (snowmanx.a(snowman, snowman)) {
            return snowmanx;
         }
      }

      return null;
   }

   public yg a(int var1) {
      return this.c.get(snowman);
   }

   public zx b(wn var1, int var2) {
      yg snowman = this.c.get(snowman);
      return snowman != null ? snowman.d() : null;
   }

   public zx a(int var1, int var2, int var3, wn var4) {
      zx snowman = null;
      wm snowmanx = snowman.bi;
      if (snowman == 5) {
         int snowmanxx = this.g;
         this.g = c(snowman);
         if ((snowmanxx != 1 || this.g != 2) && snowmanxx != this.g) {
            this.d();
         } else if (snowmanx.p() == null) {
            this.d();
         } else if (this.g == 0) {
            this.f = b(snowman);
            if (a(this.f, snowman)) {
               this.g = 1;
               this.h.clear();
            } else {
               this.d();
            }
         } else if (this.g == 1) {
            yg snowmanxxx = this.c.get(snowman);
            if (snowmanxxx != null && a(snowmanxxx, snowmanx.p(), true) && snowmanxxx.a(snowmanx.p()) && snowmanx.p().b > this.h.size() && this.b(snowmanxxx)) {
               this.h.add(snowmanxxx);
            }
         } else if (this.g == 2) {
            if (!this.h.isEmpty()) {
               zx snowmanxxx = snowmanx.p().k();
               int snowmanxxxx = snowmanx.p().b;

               for (yg snowmanxxxxx : this.h) {
                  if (snowmanxxxxx != null && a(snowmanxxxxx, snowmanx.p(), true) && snowmanxxxxx.a(snowmanx.p()) && snowmanx.p().b >= this.h.size() && this.b(snowmanxxxxx)) {
                     zx snowmanxxxxxx = snowmanxxx.k();
                     int snowmanxxxxxxx = snowmanxxxxx.e() ? snowmanxxxxx.d().b : 0;
                     a(this.h, this.f, snowmanxxxxxx, snowmanxxxxxxx);
                     if (snowmanxxxxxx.b > snowmanxxxxxx.c()) {
                        snowmanxxxxxx.b = snowmanxxxxxx.c();
                     }

                     if (snowmanxxxxxx.b > snowmanxxxxx.b(snowmanxxxxxx)) {
                        snowmanxxxxxx.b = snowmanxxxxx.b(snowmanxxxxxx);
                     }

                     snowmanxxxx -= snowmanxxxxxx.b - snowmanxxxxxxx;
                     snowmanxxxxx.d(snowmanxxxxxx);
                  }
               }

               snowmanxxx.b = snowmanxxxx;
               if (snowmanxxx.b <= 0) {
                  snowmanxxx = null;
               }

               snowmanx.b(snowmanxxx);
            }

            this.d();
         } else {
            this.d();
         }
      } else if (this.g != 0) {
         this.d();
      } else if ((snowman == 0 || snowman == 1) && (snowman == 0 || snowman == 1)) {
         if (snowman == -999) {
            if (snowmanx.p() != null) {
               if (snowman == 0) {
                  snowman.a(snowmanx.p(), true);
                  snowmanx.b(null);
               }

               if (snowman == 1) {
                  snowman.a(snowmanx.p().a(1), true);
                  if (snowmanx.p().b == 0) {
                     snowmanx.b(null);
                  }
               }
            }
         } else if (snowman == 1) {
            if (snowman < 0) {
               return null;
            }

            yg snowmanxx = this.c.get(snowman);
            if (snowmanxx != null && snowmanxx.a(snowman)) {
               zx snowmanxxx = this.b(snowman, snowman);
               if (snowmanxxx != null) {
                  zw snowmanxxxx = snowmanxxx.b();
                  snowman = snowmanxxx.k();
                  if (snowmanxx.d() != null && snowmanxx.d().b() == snowmanxxxx) {
                     this.a(snowman, snowman, true, snowman);
                  }
               }
            }
         } else {
            if (snowman < 0) {
               return null;
            }

            yg snowmanxx = this.c.get(snowman);
            if (snowmanxx != null) {
               zx snowmanxxx = snowmanxx.d();
               zx snowmanxxxx = snowmanx.p();
               if (snowmanxxx != null) {
                  snowman = snowmanxxx.k();
               }

               if (snowmanxxx == null) {
                  if (snowmanxxxx != null && snowmanxx.a(snowmanxxxx)) {
                     int snowmanxxxxxxxx = snowman == 0 ? snowmanxxxx.b : 1;
                     if (snowmanxxxxxxxx > snowmanxx.b(snowmanxxxx)) {
                        snowmanxxxxxxxx = snowmanxx.b(snowmanxxxx);
                     }

                     if (snowmanxxxx.b >= snowmanxxxxxxxx) {
                        snowmanxx.d(snowmanxxxx.a(snowmanxxxxxxxx));
                     }

                     if (snowmanxxxx.b == 0) {
                        snowmanx.b(null);
                     }
                  }
               } else if (snowmanxx.a(snowman)) {
                  if (snowmanxxxx == null) {
                     int snowmanxxxxxxxxx = snowman == 0 ? snowmanxxx.b : (snowmanxxx.b + 1) / 2;
                     zx snowmanxxxxxxxxxx = snowmanxx.a(snowmanxxxxxxxxx);
                     snowmanx.b(snowmanxxxxxxxxxx);
                     if (snowmanxxx.b == 0) {
                        snowmanxx.d(null);
                     }

                     snowmanxx.a(snowman, snowmanx.p());
                  } else if (snowmanxx.a(snowmanxxxx)) {
                     if (snowmanxxx.b() == snowmanxxxx.b() && snowmanxxx.i() == snowmanxxxx.i() && zx.a(snowmanxxx, snowmanxxxx)) {
                        int snowmanxxxxxxxxx = snowman == 0 ? snowmanxxxx.b : 1;
                        if (snowmanxxxxxxxxx > snowmanxx.b(snowmanxxxx) - snowmanxxx.b) {
                           snowmanxxxxxxxxx = snowmanxx.b(snowmanxxxx) - snowmanxxx.b;
                        }

                        if (snowmanxxxxxxxxx > snowmanxxxx.c() - snowmanxxx.b) {
                           snowmanxxxxxxxxx = snowmanxxxx.c() - snowmanxxx.b;
                        }

                        snowmanxxxx.a(snowmanxxxxxxxxx);
                        if (snowmanxxxx.b == 0) {
                           snowmanx.b(null);
                        }

                        snowmanxxx.b += snowmanxxxxxxxxx;
                     } else if (snowmanxxxx.b <= snowmanxx.b(snowmanxxxx)) {
                        snowmanxx.d(snowmanxxxx);
                        snowmanx.b(snowmanxxx);
                     }
                  } else if (snowmanxxx.b() == snowmanxxxx.b() && snowmanxxxx.c() > 1 && (!snowmanxxx.f() || snowmanxxx.i() == snowmanxxxx.i()) && zx.a(snowmanxxx, snowmanxxxx)) {
                     int snowmanxxxxxxxxxx = snowmanxxx.b;
                     if (snowmanxxxxxxxxxx > 0 && snowmanxxxxxxxxxx + snowmanxxxx.b <= snowmanxxxx.c()) {
                        snowmanxxxx.b += snowmanxxxxxxxxxx;
                        snowmanxxx = snowmanxx.a(snowmanxxxxxxxxxx);
                        if (snowmanxxx.b == 0) {
                           snowmanxx.d(null);
                        }

                        snowmanxx.a(snowman, snowmanx.p());
                     }
                  }
               }

               snowmanxx.f();
            }
         }
      } else if (snowman == 2 && snowman >= 0 && snowman < 9) {
         yg snowmanxx = this.c.get(snowman);
         if (snowmanxx.a(snowman)) {
            zx snowmanxxxxxxxxxx = snowmanx.a(snowman);
            boolean snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx == null || snowmanxx.d == snowmanx && snowmanxx.a(snowmanxxxxxxxxxx);
            int snowmanxxxxxxxxxxxx = -1;
            if (!snowmanxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxx = snowmanx.j();
               snowmanxxxxxxxxxxx |= snowmanxxxxxxxxxxxx > -1;
            }

            if (snowmanxx.e() && snowmanxxxxxxxxxxx) {
               zx snowmanxxxxxxxxxxxxx = snowmanxx.d();
               snowmanx.a(snowman, snowmanxxxxxxxxxxxxx.k());
               if ((snowmanxx.d != snowmanx || !snowmanxx.a(snowmanxxxxxxxxxx)) && snowmanxxxxxxxxxx != null) {
                  if (snowmanxxxxxxxxxxxx > -1) {
                     snowmanx.a(snowmanxxxxxxxxxx);
                     snowmanxx.a(snowmanxxxxxxxxxxxxx.b);
                     snowmanxx.d(null);
                     snowmanxx.a(snowman, snowmanxxxxxxxxxxxxx);
                  }
               } else {
                  snowmanxx.a(snowmanxxxxxxxxxxxxx.b);
                  snowmanxx.d(snowmanxxxxxxxxxx);
                  snowmanxx.a(snowman, snowmanxxxxxxxxxxxxx);
               }
            } else if (!snowmanxx.e() && snowmanxxxxxxxxxx != null && snowmanxx.a(snowmanxxxxxxxxxx)) {
               snowmanx.a(snowman, null);
               snowmanxx.d(snowmanxxxxxxxxxx);
            }
         }
      } else if (snowman == 3 && snowman.bA.d && snowmanx.p() == null && snowman >= 0) {
         yg snowmanxx = this.c.get(snowman);
         if (snowmanxx != null && snowmanxx.e()) {
            zx snowmanxxxxxxxxxxxxx = snowmanxx.d().k();
            snowmanxxxxxxxxxxxxx.b = snowmanxxxxxxxxxxxxx.c();
            snowmanx.b(snowmanxxxxxxxxxxxxx);
         }
      } else if (snowman == 4 && snowmanx.p() == null && snowman >= 0) {
         yg snowmanxx = this.c.get(snowman);
         if (snowmanxx != null && snowmanxx.e() && snowmanxx.a(snowman)) {
            zx snowmanxxxxxxxxxxxxx = snowmanxx.a(snowman == 0 ? 1 : snowmanxx.d().b);
            snowmanxx.a(snowman, snowmanxxxxxxxxxxxxx);
            snowman.a(snowmanxxxxxxxxxxxxx, true);
         }
      } else if (snowman == 6 && snowman >= 0) {
         yg snowmanxx = this.c.get(snowman);
         zx snowmanxxxxxxxxxxxxx = snowmanx.p();
         if (snowmanxxxxxxxxxxxxx != null && (snowmanxx == null || !snowmanxx.e() || !snowmanxx.a(snowman))) {
            int snowmanxxxxxxxxxxxxxx = snowman == 0 ? 0 : this.c.size() - 1;
            int snowmanxxxxxxxxxxxxxxx = snowman == 0 ? 1 : -1;

            for (int snowmanxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxx < 2; snowmanxxxxxxxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxxxxxx >= 0 && snowmanxxxxxxxxxxxxxxxxx < this.c.size() && snowmanxxxxxxxxxxxxx.b < snowmanxxxxxxxxxxxxx.c();
                  snowmanxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxx
               ) {
                  yg snowmanxxxxxxxxxxxxxxxxxx = this.c.get(snowmanxxxxxxxxxxxxxxxxx);
                  if (snowmanxxxxxxxxxxxxxxxxxx.e()
                     && a(snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, true)
                     && snowmanxxxxxxxxxxxxxxxxxx.a(snowman)
                     && this.a(snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx)
                     && (snowmanxxxxxxxxxxxxxxxx != 0 || snowmanxxxxxxxxxxxxxxxxxx.d().b != snowmanxxxxxxxxxxxxxxxxxx.d().c())) {
                     int snowmanxxxxxxxxxxxxxxxxxxx = Math.min(snowmanxxxxxxxxxxxxx.c() - snowmanxxxxxxxxxxxxx.b, snowmanxxxxxxxxxxxxxxxxxx.d().b);
                     zx snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxxx);
                     snowmanxxxxxxxxxxxxx.b += snowmanxxxxxxxxxxxxxxxxxxx;
                     if (snowmanxxxxxxxxxxxxxxxxxxxx.b <= 0) {
                        snowmanxxxxxxxxxxxxxxxxxx.d(null);
                     }

                     snowmanxxxxxxxxxxxxxxxxxx.a(snowman, snowmanxxxxxxxxxxxxxxxxxxxx);
                  }
               }
            }
         }

         this.b();
      }

      return snowman;
   }

   public boolean a(zx var1, yg var2) {
      return true;
   }

   protected void a(int var1, int var2, boolean var3, wn var4) {
      this.a(snowman, snowman, 1, snowman);
   }

   public void b(wn var1) {
      wm snowman = snowman.bi;
      if (snowman.p() != null) {
         snowman.a(snowman.p(), false);
         snowman.b(null);
      }
   }

   public void a(og var1) {
      this.b();
   }

   public void a(int var1, zx var2) {
      this.a(snowman).d(snowman);
   }

   public void a(zx[] var1) {
      for (int snowman = 0; snowman < snowman.length; snowman++) {
         this.a(snowman).d(snowman[snowman]);
      }
   }

   public void b(int var1, int var2) {
   }

   public short a(wm var1) {
      this.a++;
      return this.a;
   }

   public boolean c(wn var1) {
      return !this.i.contains(snowman);
   }

   public void a(wn var1, boolean var2) {
      if (snowman) {
         this.i.remove(snowman);
      } else {
         this.i.add(snowman);
      }
   }

   public abstract boolean a(wn var1);

   protected boolean a(zx var1, int var2, int var3, boolean var4) {
      boolean snowman = false;
      int snowmanx = snowman;
      if (snowman) {
         snowmanx = snowman - 1;
      }

      if (snowman.d()) {
         while (snowman.b > 0 && (!snowman && snowmanx < snowman || snowman && snowmanx >= snowman)) {
            yg snowmanxx = this.c.get(snowmanx);
            zx snowmanxxx = snowmanxx.d();
            if (snowmanxxx != null && snowmanxxx.b() == snowman.b() && (!snowman.f() || snowman.i() == snowmanxxx.i()) && zx.a(snowman, snowmanxxx)) {
               int snowmanxxxx = snowmanxxx.b + snowman.b;
               if (snowmanxxxx <= snowman.c()) {
                  snowman.b = 0;
                  snowmanxxx.b = snowmanxxxx;
                  snowmanxx.f();
                  snowman = true;
               } else if (snowmanxxx.b < snowman.c()) {
                  snowman.b = snowman.b - (snowman.c() - snowmanxxx.b);
                  snowmanxxx.b = snowman.c();
                  snowmanxx.f();
                  snowman = true;
               }
            }

            if (snowman) {
               snowmanx--;
            } else {
               snowmanx++;
            }
         }
      }

      if (snowman.b > 0) {
         if (snowman) {
            snowmanx = snowman - 1;
         } else {
            snowmanx = snowman;
         }

         while (!snowman && snowmanx < snowman || snowman && snowmanx >= snowman) {
            yg snowmanxxxx = this.c.get(snowmanx);
            zx snowmanxxxxx = snowmanxxxx.d();
            if (snowmanxxxxx == null) {
               snowmanxxxx.d(snowman.k());
               snowmanxxxx.f();
               snowman.b = 0;
               snowman = true;
               break;
            }

            if (snowman) {
               snowmanx--;
            } else {
               snowmanx++;
            }
         }
      }

      return snowman;
   }

   public static int b(int var0) {
      return snowman >> 2 & 3;
   }

   public static int c(int var0) {
      return snowman & 3;
   }

   public static int d(int var0, int var1) {
      return snowman & 3 | (snowman & 3) << 2;
   }

   public static boolean a(int var0, wn var1) {
      if (snowman == 0) {
         return true;
      } else {
         return snowman == 1 ? true : snowman == 2 && snowman.bA.d;
      }
   }

   protected void d() {
      this.g = 0;
      this.h.clear();
   }

   public static boolean a(yg var0, zx var1, boolean var2) {
      boolean snowman = snowman == null || !snowman.e();
      if (snowman != null && snowman.e() && snowman != null && snowman.a(snowman.d()) && zx.a(snowman.d(), snowman)) {
         int var10002 = snowman ? 0 : snowman.b;
         snowman |= snowman.d().b + var10002 <= snowman.c();
      }

      return snowman;
   }

   public static void a(Set<yg> var0, int var1, zx var2, int var3) {
      switch (snowman) {
         case 0:
            snowman.b = ns.d((float)snowman.b / snowman.size());
            break;
         case 1:
            snowman.b = 1;
            break;
         case 2:
            snowman.b = snowman.b().j();
      }

      snowman.b += snowman;
   }

   public boolean b(yg var1) {
      return true;
   }

   public static int a(akw var0) {
      return snowman instanceof og ? b((og)snowman) : 0;
   }

   public static int b(og var0) {
      if (snowman == null) {
         return 0;
      } else {
         int snowman = 0;
         float snowmanx = 0.0F;

         for (int snowmanxx = 0; snowmanxx < snowman.o_(); snowmanxx++) {
            zx snowmanxxx = snowman.a(snowmanxx);
            if (snowmanxxx != null) {
               snowmanx += (float)snowmanxxx.b / Math.min(snowman.q_(), snowmanxxx.c());
               snowman++;
            }
         }

         snowmanx /= snowman.o_();
         return ns.d(snowmanx * 14.0F) + (snowman > 0 ? 1 : 0);
      }
   }
}
