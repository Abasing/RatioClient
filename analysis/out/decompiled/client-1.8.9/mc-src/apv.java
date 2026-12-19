import java.util.Random;

public class apv extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.a);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.a).a(ahs.b, false);
   private final int c;
   private final boolean d;
   private final alz e;
   private final alz f;

   public apv(boolean var1) {
      this(☃, 4, a, b, false);
   }

   public apv(boolean var1, int var2, alz var3, alz var4, boolean var5) {
      super(☃);
      this.c = ☃;
      this.e = ☃;
      this.f = ☃;
      this.d = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = ☃.nextInt(3) + this.c;
      boolean ☃x = true;
      if (☃.o() >= 1 && ☃.o() + ☃ + 1 <= 256) {
         for (int ☃xx = ☃.o(); ☃xx <= ☃.o() + 1 + ☃; ☃xx++) {
            int ☃xxx = 1;
            if (☃xx == ☃.o()) {
               ☃xxx = 0;
            }

            if (☃xx >= ☃.o() + 1 + ☃ - 2) {
               ☃xxx = 2;
            }

            cj.a ☃xxxx = new cj.a();

            for (int ☃xxxxx = ☃.n() - ☃xxx; ☃xxxxx <= ☃.n() + ☃xxx && ☃x; ☃xxxxx++) {
               for (int ☃xxxxxx = ☃.p() - ☃xxx; ☃xxxxxx <= ☃.p() + ☃xxx && ☃x; ☃xxxxxx++) {
                  if (☃xx < 0 || ☃xx >= 256) {
                     ☃x = false;
                  } else if (!this.a(☃.p(☃xxxx.c(☃xxxxx, ☃xx, ☃xxxxxx)).c())) {
                     ☃x = false;
                  }
               }
            }
         }

         if (!☃x) {
            return false;
         } else {
            afh ☃xx = ☃.p(☃.b()).c();
            if ((☃xx == afi.c || ☃xx == afi.d || ☃xx == afi.ak) && ☃.o() < 256 - ☃ - 1) {
               this.a(☃, ☃.b());
               int ☃xxxx = 3;
               int ☃xxxxx = 0;

               for (int ☃xxxxxxx = ☃.o() - ☃xxxx + ☃; ☃xxxxxxx <= ☃.o() + ☃; ☃xxxxxxx++) {
                  int ☃xxxxxxxx = ☃xxxxxxx - (☃.o() + ☃);
                  int ☃xxxxxxxxx = ☃xxxxx + 1 - ☃xxxxxxxx / 2;

                  for (int ☃xxxxxxxxxx = ☃.n() - ☃xxxxxxxxx; ☃xxxxxxxxxx <= ☃.n() + ☃xxxxxxxxx; ☃xxxxxxxxxx++) {
                     int ☃xxxxxxxxxxx = ☃xxxxxxxxxx - ☃.n();

                     for (int ☃xxxxxxxxxxxx = ☃.p() - ☃xxxxxxxxx; ☃xxxxxxxxxxxx <= ☃.p() + ☃xxxxxxxxx; ☃xxxxxxxxxxxx++) {
                        int ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxx - ☃.p();
                        if (Math.abs(☃xxxxxxxxxxx) != ☃xxxxxxxxx || Math.abs(☃xxxxxxxxxxxxx) != ☃xxxxxxxxx || ☃.nextInt(2) != 0 && ☃xxxxxxxx != 0) {
                           cj ☃xxxxxxxxxxxxxx = new cj(☃xxxxxxxxxx, ☃xxxxxxx, ☃xxxxxxxxxxxx);
                           afh ☃xxxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxxx).c();
                           if (☃xxxxxxxxxxxxxxx.t() == arm.a || ☃xxxxxxxxxxxxxxx.t() == arm.j || ☃xxxxxxxxxxxxxxx.t() == arm.l) {
                              this.a(☃, ☃xxxxxxxxxxxxxx, this.f);
                           }
                        }
                     }
                  }
               }

               for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃; ☃xxxxxxx++) {
                  afh ☃xxxxxxxx = ☃.p(☃.b(☃xxxxxxx)).c();
                  if (☃xxxxxxxx.t() == arm.a || ☃xxxxxxxx.t() == arm.j || ☃xxxxxxxx.t() == arm.l) {
                     this.a(☃, ☃.b(☃xxxxxxx), this.e);
                     if (this.d && ☃xxxxxxx > 0) {
                        if (☃.nextInt(3) > 0 && ☃.d(☃.a(-1, ☃xxxxxxx, 0))) {
                           this.a(☃, ☃.a(-1, ☃xxxxxxx, 0), akk.N);
                        }

                        if (☃.nextInt(3) > 0 && ☃.d(☃.a(1, ☃xxxxxxx, 0))) {
                           this.a(☃, ☃.a(1, ☃xxxxxxx, 0), akk.P);
                        }

                        if (☃.nextInt(3) > 0 && ☃.d(☃.a(0, ☃xxxxxxx, -1))) {
                           this.a(☃, ☃.a(0, ☃xxxxxxx, -1), akk.O);
                        }

                        if (☃.nextInt(3) > 0 && ☃.d(☃.a(0, ☃xxxxxxx, 1))) {
                           this.a(☃, ☃.a(0, ☃xxxxxxx, 1), akk.b);
                        }
                     }
                  }
               }

               if (this.d) {
                  for (int ☃xxxxxxxx = ☃.o() - 3 + ☃; ☃xxxxxxxx <= ☃.o() + ☃; ☃xxxxxxxx++) {
                     int ☃xxxxxxxxx = ☃xxxxxxxx - (☃.o() + ☃);
                     int ☃xxxxxxxxxx = 2 - ☃xxxxxxxxx / 2;
                     cj.a ☃xxxxxxxxxxx = new cj.a();

                     for (int ☃xxxxxxxxxxxxx = ☃.n() - ☃xxxxxxxxxx; ☃xxxxxxxxxxxxx <= ☃.n() + ☃xxxxxxxxxx; ☃xxxxxxxxxxxxx++) {
                        for (int ☃xxxxxxxxxxxxxx = ☃.p() - ☃xxxxxxxxxx; ☃xxxxxxxxxxxxxx <= ☃.p() + ☃xxxxxxxxxx; ☃xxxxxxxxxxxxxx++) {
                           ☃xxxxxxxxxxx.c(☃xxxxxxxxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxxxxxxx);
                           if (☃.p(☃xxxxxxxxxxx).c().t() == arm.j) {
                              cj ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxx.e();
                              cj ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx.f();
                              cj ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx.c();
                              cj ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx.d();
                              if (☃.nextInt(4) == 0 && ☃.p(☃xxxxxxxxxxxxxxx).c().t() == arm.a) {
                                 this.b(☃, ☃xxxxxxxxxxxxxxx, akk.N);
                              }

                              if (☃.nextInt(4) == 0 && ☃.p(☃xxxxxxxxxxxxxxxx).c().t() == arm.a) {
                                 this.b(☃, ☃xxxxxxxxxxxxxxxx, akk.P);
                              }

                              if (☃.nextInt(4) == 0 && ☃.p(☃xxxxxxxxxxxxxxxxx).c().t() == arm.a) {
                                 this.b(☃, ☃xxxxxxxxxxxxxxxxx, akk.O);
                              }

                              if (☃.nextInt(4) == 0 && ☃.p(☃xxxxxxxxxxxxxxxxxx).c().t() == arm.a) {
                                 this.b(☃, ☃xxxxxxxxxxxxxxxxxx, akk.b);
                              }
                           }
                        }
                     }
                  }

                  if (☃.nextInt(5) == 0 && ☃ > 5) {
                     for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < 2; ☃xxxxxxxx++) {
                        for (cq ☃xxxxxxxxx : cq.c.a) {
                           if (☃.nextInt(4 - ☃xxxxxxxx) == 0) {
                              cq ☃xxxxxxxxxx = ☃xxxxxxxxx.d();
                              this.a(☃, ☃.nextInt(3), ☃.a(☃xxxxxxxxxx.g(), ☃ - 5 + ☃xxxxxxxx, ☃xxxxxxxxxx.i()), ☃xxxxxxxxx);
                           }
                        }
                     }
                  }
               }

               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void a(adm var1, int var2, cj var3, cq var4) {
      this.a(☃, ☃, afi.bN.Q().a(afu.a, ☃).a(afu.O, ☃));
   }

   private void a(adm var1, cj var2, amk var3) {
      this.a(☃, ☃, afi.bn.Q().a(☃, true));
   }

   private void b(adm var1, cj var2, amk var3) {
      this.a(☃, ☃, ☃);
      int ☃ = 4;

      for (cj var5 = ☃.b(); ☃.p(var5).c().t() == arm.a && ☃ > 0; ☃--) {
         this.a(☃, var5, ☃);
         var5 = var5.b();
      }
   }
}
