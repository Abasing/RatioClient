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
      return snowman.a(a, snowman.p(snowman.a()).c().u());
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
      float snowman = 0.0625F;
      float snowmanx = 1.0F;
      float snowmanxx = 1.0F;
      float snowmanxxx = 1.0F;
      float snowmanxxxx = 0.0F;
      float snowmanxxxxx = 0.0F;
      float snowmanxxxxxx = 0.0F;
      boolean snowmanxxxxxxx = false;
      if (snowman.p(snowman).b(P)) {
         snowmanxxxx = Math.max(snowmanxxxx, 0.0625F);
         snowmanx = 0.0F;
         snowmanxx = 0.0F;
         snowmanxxxxx = 1.0F;
         snowmanxxx = 0.0F;
         snowmanxxxxxx = 1.0F;
         snowmanxxxxxxx = true;
      }

      if (snowman.p(snowman).b(N)) {
         snowmanx = Math.min(snowmanx, 0.9375F);
         snowmanxxxx = 1.0F;
         snowmanxx = 0.0F;
         snowmanxxxxx = 1.0F;
         snowmanxxx = 0.0F;
         snowmanxxxxxx = 1.0F;
         snowmanxxxxxxx = true;
      }

      if (snowman.p(snowman).b(b)) {
         snowmanxxxxxx = Math.max(snowmanxxxxxx, 0.0625F);
         snowmanxxx = 0.0F;
         snowmanx = 0.0F;
         snowmanxxxx = 1.0F;
         snowmanxx = 0.0F;
         snowmanxxxxx = 1.0F;
         snowmanxxxxxxx = true;
      }

      if (snowman.p(snowman).b(O)) {
         snowmanxxx = Math.min(snowmanxxx, 0.9375F);
         snowmanxxxxxx = 1.0F;
         snowmanx = 0.0F;
         snowmanxxxx = 1.0F;
         snowmanxx = 0.0F;
         snowmanxxxxx = 1.0F;
         snowmanxxxxxxx = true;
      }

      if (!snowmanxxxxxxx && this.c(snowman.p(snowman.a()).c())) {
         snowmanxx = Math.min(snowmanxx, 0.9375F);
         snowmanxxxxx = 1.0F;
         snowmanx = 0.0F;
         snowmanxxxx = 1.0F;
         snowmanxxx = 0.0F;
         snowmanxxxxxx = 1.0F;
      }

      this.a(snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public boolean b(adm var1, cj var2, cq var3) {
      switch (snowman) {
         case b:
            return this.c(snowman.p(snowman.a()).c());
         case c:
         case d:
         case f:
         case e:
            return this.c(snowman.p(snowman.a(snowman.d())).c());
         default:
            return false;
      }
   }

   private boolean c(afh var1) {
      return snowman.d() && snowman.J.c();
   }

   private boolean e(adm var1, cj var2, alz var3) {
      alz snowman = snowman;

      for (cq snowmanx : cq.c.a) {
         amk snowmanxx = a(snowmanx);
         if (snowman.b(snowmanxx) && !this.c(snowman.p(snowman.a(snowmanx)).c())) {
            alz snowmanxxx = snowman.p(snowman.a());
            if (snowmanxxx.c() != this || !snowmanxxx.b(snowmanxx)) {
               snowman = snowman.a(snowmanxx, false);
            }
         }
      }

      if (d(snowman) == 0) {
         return false;
      } else {
         if (snowman != snowman) {
            snowman.a(snowman, snowman, 2);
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
      return snowman.b(snowman).c(snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!snowman.D && !this.e(snowman, snowman, snowman)) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         if (snowman.s.nextInt(4) == 0) {
            int snowman = 4;
            int snowmanx = 5;
            boolean snowmanxx = false;

            label189:
            for (int snowmanxxx = -snowman; snowmanxxx <= snowman; snowmanxxx++) {
               for (int snowmanxxxx = -snowman; snowmanxxxx <= snowman; snowmanxxxx++) {
                  for (int snowmanxxxxx = -1; snowmanxxxxx <= 1; snowmanxxxxx++) {
                     if (snowman.p(snowman.a(snowmanxxx, snowmanxxxxx, snowmanxxxx)).c() == this) {
                        if (--snowmanx <= 0) {
                           snowmanxx = true;
                           break label189;
                        }
                     }
                  }
               }
            }

            cq snowmanxxx = cq.a(snowman);
            cj snowmanxxxx = snowman.a();
            if (snowmanxxx == cq.b && snowman.o() < 255 && snowman.d(snowmanxxxx)) {
               if (!snowmanxx) {
                  alz snowmanxxxxxx = snowman;

                  for (cq snowmanxxxxxxx : cq.c.a) {
                     if (snowman.nextBoolean() || !this.c(snowman.p(snowmanxxxx.a(snowmanxxxxxxx)).c())) {
                        snowmanxxxxxx = snowmanxxxxxx.a(a(snowmanxxxxxxx), false);
                     }
                  }

                  if (snowmanxxxxxx.b(b) || snowmanxxxxxx.b(N) || snowmanxxxxxx.b(O) || snowmanxxxxxx.b(P)) {
                     snowman.a(snowmanxxxx, snowmanxxxxxx, 2);
                  }
               }
            } else if (!snowmanxxx.k().c() || snowman.b(a(snowmanxxx))) {
               if (snowman.o() > 1) {
                  cj snowmanxxxxxx = snowman.b();
                  alz snowmanxxxxxxxx = snowman.p(snowmanxxxxxx);
                  afh snowmanxxxxxxxxx = snowmanxxxxxxxx.c();
                  if (snowmanxxxxxxxxx.J == arm.a) {
                     alz snowmanxxxxxxxxxx = snowman;

                     for (cq snowmanxxxxxxxxxxx : cq.c.a) {
                        if (snowman.nextBoolean()) {
                           snowmanxxxxxxxxxx = snowmanxxxxxxxxxx.a(a(snowmanxxxxxxxxxxx), false);
                        }
                     }

                     if (snowmanxxxxxxxxxx.b(b) || snowmanxxxxxxxxxx.b(N) || snowmanxxxxxxxxxx.b(O) || snowmanxxxxxxxxxx.b(P)) {
                        snowman.a(snowmanxxxxxx, snowmanxxxxxxxxxx, 2);
                     }
                  } else if (snowmanxxxxxxxxx == this) {
                     alz snowmanxxxxxxxxxx = snowmanxxxxxxxx;

                     for (cq snowmanxxxxxxxxxxxx : cq.c.a) {
                        amk snowmanxxxxxxxxxxxxx = a(snowmanxxxxxxxxxxxx);
                        if (snowman.nextBoolean() && snowman.b(snowmanxxxxxxxxxxxxx)) {
                           snowmanxxxxxxxxxx = snowmanxxxxxxxxxx.a(snowmanxxxxxxxxxxxxx, true);
                        }
                     }

                     if (snowmanxxxxxxxxxx.b(b) || snowmanxxxxxxxxxx.b(N) || snowmanxxxxxxxxxx.b(O) || snowmanxxxxxxxxxx.b(P)) {
                        snowman.a(snowmanxxxxxx, snowmanxxxxxxxxxx, 2);
                     }
                  }
               }
            } else if (!snowmanxx) {
               cj snowmanxxxxxx = snowman.a(snowmanxxx);
               afh snowmanxxxxxxxx = snowman.p(snowmanxxxxxx).c();
               if (snowmanxxxxxxxx.J == arm.a) {
                  cq snowmanxxxxxxxxx = snowmanxxx.e();
                  cq snowmanxxxxxxxxxx = snowmanxxx.f();
                  boolean snowmanxxxxxxxxxxxxx = snowman.b(a(snowmanxxxxxxxxx));
                  boolean snowmanxxxxxxxxxxxxxx = snowman.b(a(snowmanxxxxxxxxxx));
                  cj snowmanxxxxxxxxxxxxxxx = snowmanxxxxxx.a(snowmanxxxxxxxxx);
                  cj snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxx.a(snowmanxxxxxxxxxx);
                  if (snowmanxxxxxxxxxxxxx && this.c(snowman.p(snowmanxxxxxxxxxxxxxxx).c())) {
                     snowman.a(snowmanxxxxxx, this.Q().a(a(snowmanxxxxxxxxx), true), 2);
                  } else if (snowmanxxxxxxxxxxxxxx && this.c(snowman.p(snowmanxxxxxxxxxxxxxxxx).c())) {
                     snowman.a(snowmanxxxxxx, this.Q().a(a(snowmanxxxxxxxxxx), true), 2);
                  } else if (snowmanxxxxxxxxxxxxx && snowman.d(snowmanxxxxxxxxxxxxxxx) && this.c(snowman.p(snowman.a(snowmanxxxxxxxxx)).c())) {
                     snowman.a(snowmanxxxxxxxxxxxxxxx, this.Q().a(a(snowmanxxx.d()), true), 2);
                  } else if (snowmanxxxxxxxxxxxxxx && snowman.d(snowmanxxxxxxxxxxxxxxxx) && this.c(snowman.p(snowman.a(snowmanxxxxxxxxxx)).c())) {
                     snowman.a(snowmanxxxxxxxxxxxxxxxx, this.Q().a(a(snowmanxxx.d()), true), 2);
                  } else if (this.c(snowman.p(snowmanxxxxxx.a()).c())) {
                     snowman.a(snowmanxxxxxx, this.Q(), 2);
                  }
               } else if (snowmanxxxxxxxx.J.k() && snowmanxxxxxxxx.d()) {
                  snowman.a(snowman, snowman.a(a(snowmanxxx), true), 2);
               }
            }
         }
      }
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz snowman = this.Q().a(a, false).a(b, false).a(N, false).a(O, false).a(P, false);
      return snowman.k().c() ? snowman.a(a(snowman.d()), true) : snowman;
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
      if (!snowman.D && snowman.bZ() != null && snowman.bZ().b() == zy.be) {
         snowman.b(na.ab[afh.a(this)]);
         a(snowman, snowman, new zx(afi.bn, 1, 0));
      } else {
         super.a(snowman, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, (snowman & 1) > 0).a(P, (snowman & 2) > 0).a(b, (snowman & 4) > 0).a(N, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      if (snowman.b(O)) {
         snowman |= 1;
      }

      if (snowman.b(P)) {
         snowman |= 2;
      }

      if (snowman.b(b)) {
         snowman |= 4;
      }

      if (snowman.b(N)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N, O, P);
   }

   public static amk a(cq var0) {
      switch (snowman) {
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
            throw new IllegalArgumentException(snowman + " is an invalid choice");
      }
   }

   public static int d(alz var0) {
      int snowman = 0;

      for (amk snowmanx : Q) {
         if (snowman.b(snowmanx)) {
            snowman++;
         }
      }

      return snowman;
   }
}
