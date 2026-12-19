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
      ☃.e = this.c.size();
      this.c.add(☃);
      this.b.add(null);
      return ☃;
   }

   public void a(xn var1) {
      if (this.e.contains(☃)) {
         throw new IllegalArgumentException("Listener already listening");
      } else {
         this.e.add(☃);
         ☃.a(this, this.a());
         this.b();
      }
   }

   public void b(xn var1) {
      this.e.remove(☃);
   }

   public List<zx> a() {
      List<zx> ☃ = Lists.newArrayList();

      for (int ☃x = 0; ☃x < this.c.size(); ☃x++) {
         ☃.add(this.c.get(☃x).d());
      }

      return ☃;
   }

   public void b() {
      for (int ☃ = 0; ☃ < this.c.size(); ☃++) {
         zx ☃x = this.c.get(☃).d();
         zx ☃xx = this.b.get(☃);
         if (!zx.b(☃xx, ☃x)) {
            ☃xx = ☃x == null ? null : ☃x.k();
            this.b.set(☃, ☃xx);

            for (int ☃xxx = 0; ☃xxx < this.e.size(); ☃xxx++) {
               this.e.get(☃xxx).a(this, ☃, ☃xx);
            }
         }
      }
   }

   public boolean a(wn var1, int var2) {
      return false;
   }

   public yg a(og var1, int var2) {
      for (int ☃ = 0; ☃ < this.c.size(); ☃++) {
         yg ☃x = this.c.get(☃);
         if (☃x.a(☃, ☃)) {
            return ☃x;
         }
      }

      return null;
   }

   public yg a(int var1) {
      return this.c.get(☃);
   }

   public zx b(wn var1, int var2) {
      yg ☃ = this.c.get(☃);
      return ☃ != null ? ☃.d() : null;
   }

   public zx a(int var1, int var2, int var3, wn var4) {
      zx ☃ = null;
      wm ☃x = ☃.bi;
      if (☃ == 5) {
         int ☃xx = this.g;
         this.g = c(☃);
         if ((☃xx != 1 || this.g != 2) && ☃xx != this.g) {
            this.d();
         } else if (☃x.p() == null) {
            this.d();
         } else if (this.g == 0) {
            this.f = b(☃);
            if (a(this.f, ☃)) {
               this.g = 1;
               this.h.clear();
            } else {
               this.d();
            }
         } else if (this.g == 1) {
            yg ☃xxx = this.c.get(☃);
            if (☃xxx != null && a(☃xxx, ☃x.p(), true) && ☃xxx.a(☃x.p()) && ☃x.p().b > this.h.size() && this.b(☃xxx)) {
               this.h.add(☃xxx);
            }
         } else if (this.g == 2) {
            if (!this.h.isEmpty()) {
               zx ☃xxx = ☃x.p().k();
               int ☃xxxx = ☃x.p().b;

               for (yg ☃xxxxx : this.h) {
                  if (☃xxxxx != null && a(☃xxxxx, ☃x.p(), true) && ☃xxxxx.a(☃x.p()) && ☃x.p().b >= this.h.size() && this.b(☃xxxxx)) {
                     zx ☃xxxxxx = ☃xxx.k();
                     int ☃xxxxxxx = ☃xxxxx.e() ? ☃xxxxx.d().b : 0;
                     a(this.h, this.f, ☃xxxxxx, ☃xxxxxxx);
                     if (☃xxxxxx.b > ☃xxxxxx.c()) {
                        ☃xxxxxx.b = ☃xxxxxx.c();
                     }

                     if (☃xxxxxx.b > ☃xxxxx.b(☃xxxxxx)) {
                        ☃xxxxxx.b = ☃xxxxx.b(☃xxxxxx);
                     }

                     ☃xxxx -= ☃xxxxxx.b - ☃xxxxxxx;
                     ☃xxxxx.d(☃xxxxxx);
                  }
               }

               ☃xxx.b = ☃xxxx;
               if (☃xxx.b <= 0) {
                  ☃xxx = null;
               }

               ☃x.b(☃xxx);
            }

            this.d();
         } else {
            this.d();
         }
      } else if (this.g != 0) {
         this.d();
      } else if ((☃ == 0 || ☃ == 1) && (☃ == 0 || ☃ == 1)) {
         if (☃ == -999) {
            if (☃x.p() != null) {
               if (☃ == 0) {
                  ☃.a(☃x.p(), true);
                  ☃x.b(null);
               }

               if (☃ == 1) {
                  ☃.a(☃x.p().a(1), true);
                  if (☃x.p().b == 0) {
                     ☃x.b(null);
                  }
               }
            }
         } else if (☃ == 1) {
            if (☃ < 0) {
               return null;
            }

            yg ☃xx = this.c.get(☃);
            if (☃xx != null && ☃xx.a(☃)) {
               zx ☃xxx = this.b(☃, ☃);
               if (☃xxx != null) {
                  zw ☃xxxx = ☃xxx.b();
                  ☃ = ☃xxx.k();
                  if (☃xx.d() != null && ☃xx.d().b() == ☃xxxx) {
                     this.a(☃, ☃, true, ☃);
                  }
               }
            }
         } else {
            if (☃ < 0) {
               return null;
            }

            yg ☃xx = this.c.get(☃);
            if (☃xx != null) {
               zx ☃xxx = ☃xx.d();
               zx ☃xxxx = ☃x.p();
               if (☃xxx != null) {
                  ☃ = ☃xxx.k();
               }

               if (☃xxx == null) {
                  if (☃xxxx != null && ☃xx.a(☃xxxx)) {
                     int ☃xxxxxxxx = ☃ == 0 ? ☃xxxx.b : 1;
                     if (☃xxxxxxxx > ☃xx.b(☃xxxx)) {
                        ☃xxxxxxxx = ☃xx.b(☃xxxx);
                     }

                     if (☃xxxx.b >= ☃xxxxxxxx) {
                        ☃xx.d(☃xxxx.a(☃xxxxxxxx));
                     }

                     if (☃xxxx.b == 0) {
                        ☃x.b(null);
                     }
                  }
               } else if (☃xx.a(☃)) {
                  if (☃xxxx == null) {
                     int ☃xxxxxxxxx = ☃ == 0 ? ☃xxx.b : (☃xxx.b + 1) / 2;
                     zx ☃xxxxxxxxxx = ☃xx.a(☃xxxxxxxxx);
                     ☃x.b(☃xxxxxxxxxx);
                     if (☃xxx.b == 0) {
                        ☃xx.d(null);
                     }

                     ☃xx.a(☃, ☃x.p());
                  } else if (☃xx.a(☃xxxx)) {
                     if (☃xxx.b() == ☃xxxx.b() && ☃xxx.i() == ☃xxxx.i() && zx.a(☃xxx, ☃xxxx)) {
                        int ☃xxxxxxxxx = ☃ == 0 ? ☃xxxx.b : 1;
                        if (☃xxxxxxxxx > ☃xx.b(☃xxxx) - ☃xxx.b) {
                           ☃xxxxxxxxx = ☃xx.b(☃xxxx) - ☃xxx.b;
                        }

                        if (☃xxxxxxxxx > ☃xxxx.c() - ☃xxx.b) {
                           ☃xxxxxxxxx = ☃xxxx.c() - ☃xxx.b;
                        }

                        ☃xxxx.a(☃xxxxxxxxx);
                        if (☃xxxx.b == 0) {
                           ☃x.b(null);
                        }

                        ☃xxx.b += ☃xxxxxxxxx;
                     } else if (☃xxxx.b <= ☃xx.b(☃xxxx)) {
                        ☃xx.d(☃xxxx);
                        ☃x.b(☃xxx);
                     }
                  } else if (☃xxx.b() == ☃xxxx.b() && ☃xxxx.c() > 1 && (!☃xxx.f() || ☃xxx.i() == ☃xxxx.i()) && zx.a(☃xxx, ☃xxxx)) {
                     int ☃xxxxxxxxxx = ☃xxx.b;
                     if (☃xxxxxxxxxx > 0 && ☃xxxxxxxxxx + ☃xxxx.b <= ☃xxxx.c()) {
                        ☃xxxx.b += ☃xxxxxxxxxx;
                        ☃xxx = ☃xx.a(☃xxxxxxxxxx);
                        if (☃xxx.b == 0) {
                           ☃xx.d(null);
                        }

                        ☃xx.a(☃, ☃x.p());
                     }
                  }
               }

               ☃xx.f();
            }
         }
      } else if (☃ == 2 && ☃ >= 0 && ☃ < 9) {
         yg ☃xx = this.c.get(☃);
         if (☃xx.a(☃)) {
            zx ☃xxxxxxxxxx = ☃x.a(☃);
            boolean ☃xxxxxxxxxxx = ☃xxxxxxxxxx == null || ☃xx.d == ☃x && ☃xx.a(☃xxxxxxxxxx);
            int ☃xxxxxxxxxxxx = -1;
            if (!☃xxxxxxxxxxx) {
               ☃xxxxxxxxxxxx = ☃x.j();
               ☃xxxxxxxxxxx |= ☃xxxxxxxxxxxx > -1;
            }

            if (☃xx.e() && ☃xxxxxxxxxxx) {
               zx ☃xxxxxxxxxxxxx = ☃xx.d();
               ☃x.a(☃, ☃xxxxxxxxxxxxx.k());
               if ((☃xx.d != ☃x || !☃xx.a(☃xxxxxxxxxx)) && ☃xxxxxxxxxx != null) {
                  if (☃xxxxxxxxxxxx > -1) {
                     ☃x.a(☃xxxxxxxxxx);
                     ☃xx.a(☃xxxxxxxxxxxxx.b);
                     ☃xx.d(null);
                     ☃xx.a(☃, ☃xxxxxxxxxxxxx);
                  }
               } else {
                  ☃xx.a(☃xxxxxxxxxxxxx.b);
                  ☃xx.d(☃xxxxxxxxxx);
                  ☃xx.a(☃, ☃xxxxxxxxxxxxx);
               }
            } else if (!☃xx.e() && ☃xxxxxxxxxx != null && ☃xx.a(☃xxxxxxxxxx)) {
               ☃x.a(☃, null);
               ☃xx.d(☃xxxxxxxxxx);
            }
         }
      } else if (☃ == 3 && ☃.bA.d && ☃x.p() == null && ☃ >= 0) {
         yg ☃xx = this.c.get(☃);
         if (☃xx != null && ☃xx.e()) {
            zx ☃xxxxxxxxxxxxx = ☃xx.d().k();
            ☃xxxxxxxxxxxxx.b = ☃xxxxxxxxxxxxx.c();
            ☃x.b(☃xxxxxxxxxxxxx);
         }
      } else if (☃ == 4 && ☃x.p() == null && ☃ >= 0) {
         yg ☃xx = this.c.get(☃);
         if (☃xx != null && ☃xx.e() && ☃xx.a(☃)) {
            zx ☃xxxxxxxxxxxxx = ☃xx.a(☃ == 0 ? 1 : ☃xx.d().b);
            ☃xx.a(☃, ☃xxxxxxxxxxxxx);
            ☃.a(☃xxxxxxxxxxxxx, true);
         }
      } else if (☃ == 6 && ☃ >= 0) {
         yg ☃xx = this.c.get(☃);
         zx ☃xxxxxxxxxxxxx = ☃x.p();
         if (☃xxxxxxxxxxxxx != null && (☃xx == null || !☃xx.e() || !☃xx.a(☃))) {
            int ☃xxxxxxxxxxxxxx = ☃ == 0 ? 0 : this.c.size() - 1;
            int ☃xxxxxxxxxxxxxxx = ☃ == 0 ? 1 : -1;

            for (int ☃xxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxx < 2; ☃xxxxxxxxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxx >= 0 && ☃xxxxxxxxxxxxxxxxx < this.c.size() && ☃xxxxxxxxxxxxx.b < ☃xxxxxxxxxxxxx.c();
                  ☃xxxxxxxxxxxxxxxxx += ☃xxxxxxxxxxxxxxx
               ) {
                  yg ☃xxxxxxxxxxxxxxxxxx = this.c.get(☃xxxxxxxxxxxxxxxxx);
                  if (☃xxxxxxxxxxxxxxxxxx.e()
                     && a(☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx, true)
                     && ☃xxxxxxxxxxxxxxxxxx.a(☃)
                     && this.a(☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx)
                     && (☃xxxxxxxxxxxxxxxx != 0 || ☃xxxxxxxxxxxxxxxxxx.d().b != ☃xxxxxxxxxxxxxxxxxx.d().c())) {
                     int ☃xxxxxxxxxxxxxxxxxxx = Math.min(☃xxxxxxxxxxxxx.c() - ☃xxxxxxxxxxxxx.b, ☃xxxxxxxxxxxxxxxxxx.d().b);
                     zx ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxxx);
                     ☃xxxxxxxxxxxxx.b += ☃xxxxxxxxxxxxxxxxxxx;
                     if (☃xxxxxxxxxxxxxxxxxxxx.b <= 0) {
                        ☃xxxxxxxxxxxxxxxxxx.d(null);
                     }

                     ☃xxxxxxxxxxxxxxxxxx.a(☃, ☃xxxxxxxxxxxxxxxxxxxx);
                  }
               }
            }
         }

         this.b();
      }

      return ☃;
   }

   public boolean a(zx var1, yg var2) {
      return true;
   }

   protected void a(int var1, int var2, boolean var3, wn var4) {
      this.a(☃, ☃, 1, ☃);
   }

   public void b(wn var1) {
      wm ☃ = ☃.bi;
      if (☃.p() != null) {
         ☃.a(☃.p(), false);
         ☃.b(null);
      }
   }

   public void a(og var1) {
      this.b();
   }

   public void a(int var1, zx var2) {
      this.a(☃).d(☃);
   }

   public void a(zx[] var1) {
      for (int ☃ = 0; ☃ < ☃.length; ☃++) {
         this.a(☃).d(☃[☃]);
      }
   }

   public void b(int var1, int var2) {
   }

   public short a(wm var1) {
      this.a++;
      return this.a;
   }

   public boolean c(wn var1) {
      return !this.i.contains(☃);
   }

   public void a(wn var1, boolean var2) {
      if (☃) {
         this.i.remove(☃);
      } else {
         this.i.add(☃);
      }
   }

   public abstract boolean a(wn var1);

   protected boolean a(zx var1, int var2, int var3, boolean var4) {
      boolean ☃ = false;
      int ☃x = ☃;
      if (☃) {
         ☃x = ☃ - 1;
      }

      if (☃.d()) {
         while (☃.b > 0 && (!☃ && ☃x < ☃ || ☃ && ☃x >= ☃)) {
            yg ☃xx = this.c.get(☃x);
            zx ☃xxx = ☃xx.d();
            if (☃xxx != null && ☃xxx.b() == ☃.b() && (!☃.f() || ☃.i() == ☃xxx.i()) && zx.a(☃, ☃xxx)) {
               int ☃xxxx = ☃xxx.b + ☃.b;
               if (☃xxxx <= ☃.c()) {
                  ☃.b = 0;
                  ☃xxx.b = ☃xxxx;
                  ☃xx.f();
                  ☃ = true;
               } else if (☃xxx.b < ☃.c()) {
                  ☃.b = ☃.b - (☃.c() - ☃xxx.b);
                  ☃xxx.b = ☃.c();
                  ☃xx.f();
                  ☃ = true;
               }
            }

            if (☃) {
               ☃x--;
            } else {
               ☃x++;
            }
         }
      }

      if (☃.b > 0) {
         if (☃) {
            ☃x = ☃ - 1;
         } else {
            ☃x = ☃;
         }

         while (!☃ && ☃x < ☃ || ☃ && ☃x >= ☃) {
            yg ☃xxxx = this.c.get(☃x);
            zx ☃xxxxx = ☃xxxx.d();
            if (☃xxxxx == null) {
               ☃xxxx.d(☃.k());
               ☃xxxx.f();
               ☃.b = 0;
               ☃ = true;
               break;
            }

            if (☃) {
               ☃x--;
            } else {
               ☃x++;
            }
         }
      }

      return ☃;
   }

   public static int b(int var0) {
      return ☃ >> 2 & 3;
   }

   public static int c(int var0) {
      return ☃ & 3;
   }

   public static int d(int var0, int var1) {
      return ☃ & 3 | (☃ & 3) << 2;
   }

   public static boolean a(int var0, wn var1) {
      if (☃ == 0) {
         return true;
      } else {
         return ☃ == 1 ? true : ☃ == 2 && ☃.bA.d;
      }
   }

   protected void d() {
      this.g = 0;
      this.h.clear();
   }

   public static boolean a(yg var0, zx var1, boolean var2) {
      boolean ☃ = ☃ == null || !☃.e();
      if (☃ != null && ☃.e() && ☃ != null && ☃.a(☃.d()) && zx.a(☃.d(), ☃)) {
         int var10002 = ☃ ? 0 : ☃.b;
         ☃ |= ☃.d().b + var10002 <= ☃.c();
      }

      return ☃;
   }

   public static void a(Set<yg> var0, int var1, zx var2, int var3) {
      switch (☃) {
         case 0:
            ☃.b = ns.d((float)☃.b / ☃.size());
            break;
         case 1:
            ☃.b = 1;
            break;
         case 2:
            ☃.b = ☃.b().j();
      }

      ☃.b += ☃;
   }

   public boolean b(yg var1) {
      return true;
   }

   public static int a(akw var0) {
      return ☃ instanceof og ? b((og)☃) : 0;
   }

   public static int b(og var0) {
      if (☃ == null) {
         return 0;
      } else {
         int ☃ = 0;
         float ☃x = 0.0F;

         for (int ☃xx = 0; ☃xx < ☃.o_(); ☃xx++) {
            zx ☃xxx = ☃.a(☃xx);
            if (☃xxx != null) {
               ☃x += (float)☃xxx.b / Math.min(☃.q_(), ☃xxx.c());
               ☃++;
            }
         }

         ☃x /= ☃.o_();
         return ns.d(☃x * 14.0F) + (☃ > 0 ? 1 : 0);
      }
   }
}
