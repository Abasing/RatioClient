import java.util.Random;

public class akk extends afh {
   public static final amk a = amk.a("up");
   public static final amk b = amk.a("north");
   public static final amk N = amk.a("east");
   public static final amk O = amk.a("south");
   public static final amk P = amk.a("west");
   public static final amk[] Q = new amk[]{a, b, O, P, N};

   public akk() {
      super(arm.l);
      this.j(this.M.b().a(a, false).a(b, false).a(N, false).a(O, false).a(P, false));
      this.a(true);
      this.a(yz.c);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return ☃.a(a, ☃.p(☃.a()).c().u());
   }

   @Override
   public void j() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean a(adm var1, cj var2) {
      return true;
   }

   @Override
   public void a(adq var1, cj var2) {
      float ☃ = 0.0625F;
      float ☃x = 1.0F;
      float ☃xx = 1.0F;
      float ☃xxx = 1.0F;
      float ☃xxxx = 0.0F;
      float ☃xxxxx = 0.0F;
      float ☃xxxxxx = 0.0F;
      boolean ☃xxxxxxx = false;
      if (☃.p(☃).b(P)) {
         ☃xxxx = Math.max(☃xxxx, 0.0625F);
         ☃x = 0.0F;
         ☃xx = 0.0F;
         ☃xxxxx = 1.0F;
         ☃xxx = 0.0F;
         ☃xxxxxx = 1.0F;
         ☃xxxxxxx = true;
      }

      if (☃.p(☃).b(N)) {
         ☃x = Math.min(☃x, 0.9375F);
         ☃xxxx = 1.0F;
         ☃xx = 0.0F;
         ☃xxxxx = 1.0F;
         ☃xxx = 0.0F;
         ☃xxxxxx = 1.0F;
         ☃xxxxxxx = true;
      }

      if (☃.p(☃).b(b)) {
         ☃xxxxxx = Math.max(☃xxxxxx, 0.0625F);
         ☃xxx = 0.0F;
         ☃x = 0.0F;
         ☃xxxx = 1.0F;
         ☃xx = 0.0F;
         ☃xxxxx = 1.0F;
         ☃xxxxxxx = true;
      }

      if (☃.p(☃).b(O)) {
         ☃xxx = Math.min(☃xxx, 0.9375F);
         ☃xxxxxx = 1.0F;
         ☃x = 0.0F;
         ☃xxxx = 1.0F;
         ☃xx = 0.0F;
         ☃xxxxx = 1.0F;
         ☃xxxxxxx = true;
      }

      if (!☃xxxxxxx && this.c(☃.p(☃.a()).c())) {
         ☃xx = Math.min(☃xx, 0.9375F);
         ☃xxxxx = 1.0F;
         ☃x = 0.0F;
         ☃xxxx = 1.0F;
         ☃xxx = 0.0F;
         ☃xxxxxx = 1.0F;
      }

      this.a(☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxx);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public boolean b(adm var1, cj var2, cq var3) {
      switch (☃) {
         case b:
            return this.c(☃.p(☃.a()).c());
         case c:
         case d:
         case f:
         case e:
            return this.c(☃.p(☃.a(☃.d())).c());
         default:
            return false;
      }
   }

   private boolean c(afh var1) {
      return ☃.d() && ☃.J.c();
   }

   private boolean e(adm var1, cj var2, alz var3) {
      alz ☃ = ☃;

      for (cq ☃x : cq.c.a) {
         amk ☃xx = a(☃x);
         if (☃.b(☃xx) && !this.c(☃.p(☃.a(☃x)).c())) {
            alz ☃xxx = ☃.p(☃.a());
            if (☃xxx.c() != this || !☃xxx.b(☃xx)) {
               ☃ = ☃.a(☃xx, false);
            }
         }
      }

      if (d(☃) == 0) {
         return false;
      } else {
         if (☃ != ☃) {
            ☃.a(☃, ☃, 2);
         }

         return true;
      }
   }

   @Override
   public int H() {
      return adj.c();
   }

   @Override
   public int h(alz var1) {
      return adj.c();
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return ☃.b(☃).c(☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!☃.D && !this.e(☃, ☃, ☃)) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D) {
         if (☃.s.nextInt(4) == 0) {
            int ☃ = 4;
            int ☃x = 5;
            boolean ☃xx = false;

            label189:
            for (int ☃xxx = -☃; ☃xxx <= ☃; ☃xxx++) {
               for (int ☃xxxx = -☃; ☃xxxx <= ☃; ☃xxxx++) {
                  for (int ☃xxxxx = -1; ☃xxxxx <= 1; ☃xxxxx++) {
                     if (☃.p(☃.a(☃xxx, ☃xxxxx, ☃xxxx)).c() == this) {
                        if (--☃x <= 0) {
                           ☃xx = true;
                           break label189;
                        }
                     }
                  }
               }
            }

            cq ☃xxx = cq.a(☃);
            cj ☃xxxx = ☃.a();
            if (☃xxx == cq.b && ☃.o() < 255 && ☃.d(☃xxxx)) {
               if (!☃xx) {
                  alz ☃xxxxxx = ☃;

                  for (cq ☃xxxxxxx : cq.c.a) {
                     if (☃.nextBoolean() || !this.c(☃.p(☃xxxx.a(☃xxxxxxx)).c())) {
                        ☃xxxxxx = ☃xxxxxx.a(a(☃xxxxxxx), false);
                     }
                  }

                  if (☃xxxxxx.b(b) || ☃xxxxxx.b(N) || ☃xxxxxx.b(O) || ☃xxxxxx.b(P)) {
                     ☃.a(☃xxxx, ☃xxxxxx, 2);
                  }
               }
            } else if (!☃xxx.k().c() || ☃.b(a(☃xxx))) {
               if (☃.o() > 1) {
                  cj ☃xxxxxx = ☃.b();
                  alz ☃xxxxxxxx = ☃.p(☃xxxxxx);
                  afh ☃xxxxxxxxx = ☃xxxxxxxx.c();
                  if (☃xxxxxxxxx.J == arm.a) {
                     alz ☃xxxxxxxxxx = ☃;

                     for (cq ☃xxxxxxxxxxx : cq.c.a) {
                        if (☃.nextBoolean()) {
                           ☃xxxxxxxxxx = ☃xxxxxxxxxx.a(a(☃xxxxxxxxxxx), false);
                        }
                     }

                     if (☃xxxxxxxxxx.b(b) || ☃xxxxxxxxxx.b(N) || ☃xxxxxxxxxx.b(O) || ☃xxxxxxxxxx.b(P)) {
                        ☃.a(☃xxxxxx, ☃xxxxxxxxxx, 2);
                     }
                  } else if (☃xxxxxxxxx == this) {
                     alz ☃xxxxxxxxxx = ☃xxxxxxxx;

                     for (cq ☃xxxxxxxxxxxx : cq.c.a) {
                        amk ☃xxxxxxxxxxxxx = a(☃xxxxxxxxxxxx);
                        if (☃.nextBoolean() && ☃.b(☃xxxxxxxxxxxxx)) {
                           ☃xxxxxxxxxx = ☃xxxxxxxxxx.a(☃xxxxxxxxxxxxx, true);
                        }
                     }

                     if (☃xxxxxxxxxx.b(b) || ☃xxxxxxxxxx.b(N) || ☃xxxxxxxxxx.b(O) || ☃xxxxxxxxxx.b(P)) {
                        ☃.a(☃xxxxxx, ☃xxxxxxxxxx, 2);
                     }
                  }
               }
            } else if (!☃xx) {
               cj ☃xxxxxx = ☃.a(☃xxx);
               afh ☃xxxxxxxx = ☃.p(☃xxxxxx).c();
               if (☃xxxxxxxx.J == arm.a) {
                  cq ☃xxxxxxxxx = ☃xxx.e();
                  cq ☃xxxxxxxxxx = ☃xxx.f();
                  boolean ☃xxxxxxxxxxxxx = ☃.b(a(☃xxxxxxxxx));
                  boolean ☃xxxxxxxxxxxxxx = ☃.b(a(☃xxxxxxxxxx));
                  cj ☃xxxxxxxxxxxxxxx = ☃xxxxxx.a(☃xxxxxxxxx);
                  cj ☃xxxxxxxxxxxxxxxx = ☃xxxxxx.a(☃xxxxxxxxxx);
                  if (☃xxxxxxxxxxxxx && this.c(☃.p(☃xxxxxxxxxxxxxxx).c())) {
                     ☃.a(☃xxxxxx, this.Q().a(a(☃xxxxxxxxx), true), 2);
                  } else if (☃xxxxxxxxxxxxxx && this.c(☃.p(☃xxxxxxxxxxxxxxxx).c())) {
                     ☃.a(☃xxxxxx, this.Q().a(a(☃xxxxxxxxxx), true), 2);
                  } else if (☃xxxxxxxxxxxxx && ☃.d(☃xxxxxxxxxxxxxxx) && this.c(☃.p(☃.a(☃xxxxxxxxx)).c())) {
                     ☃.a(☃xxxxxxxxxxxxxxx, this.Q().a(a(☃xxx.d()), true), 2);
                  } else if (☃xxxxxxxxxxxxxx && ☃.d(☃xxxxxxxxxxxxxxxx) && this.c(☃.p(☃.a(☃xxxxxxxxxx)).c())) {
                     ☃.a(☃xxxxxxxxxxxxxxxx, this.Q().a(a(☃xxx.d()), true), 2);
                  } else if (this.c(☃.p(☃xxxxxx.a()).c())) {
                     ☃.a(☃xxxxxx, this.Q(), 2);
                  }
               } else if (☃xxxxxxxx.J.k() && ☃xxxxxxxx.d()) {
                  ☃.a(☃, ☃.a(a(☃xxx), true), 2);
               }
            }
         }
      }
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz ☃ = this.Q().a(a, false).a(b, false).a(N, false).a(O, false).a(P, false);
      return ☃.k().c() ? ☃.a(a(☃.d()), true) : ☃;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (!☃.D && ☃.bZ() != null && ☃.bZ().b() == zy.be) {
         ☃.b(na.ab[afh.a(this)]);
         a(☃, ☃, new zx(afi.bn, 1, 0));
      } else {
         super.a(☃, ☃, ☃, ☃, ☃);
      }
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, (☃ & 1) > 0).a(P, (☃ & 2) > 0).a(b, (☃ & 4) > 0).a(N, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      if (☃.b(O)) {
         ☃ |= 1;
      }

      if (☃.b(P)) {
         ☃ |= 2;
      }

      if (☃.b(b)) {
         ☃ |= 4;
      }

      if (☃.b(N)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N, O, P);
   }

   public static amk a(cq var0) {
      switch (☃) {
         case b:
            return a;
         case c:
            return b;
         case d:
            return O;
         case f:
            return N;
         case e:
            return P;
         default:
            throw new IllegalArgumentException(☃ + " is an invalid choice");
      }
   }

   public static int d(alz var0) {
      int ☃ = 0;

      for (amk ☃x : Q) {
         if (☃.b(☃x)) {
            ☃++;
         }
      }

      return ☃;
   }
}
