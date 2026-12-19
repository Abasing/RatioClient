import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class aju extends afh {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amm<aju.a> b = amm.a("half", aju.a.class);
   public static final amm<aju.b> N = amm.a("shape", aju.b.class);
   private static final int[][] O = new int[][]{{4, 5}, {5, 7}, {6, 7}, {4, 6}, {0, 1}, {1, 3}, {2, 3}, {0, 2}};
   private final afh P;
   private final alz Q;
   private boolean R;
   private int S;

   protected aju(alz var1) {
      super(snowman.c().J);
      this.j(this.M.b().a(a, cq.c).a(b, aju.a.b).a(N, aju.b.a));
      this.P = snowman.c();
      this.Q = snowman;
      this.c(this.P.w);
      this.b(this.P.x / 3.0F);
      this.a(this.P.H);
      this.e(255);
      this.a(yz.b);
   }

   @Override
   public void a(adq var1, cj var2) {
      if (this.R) {
         this.a(
            0.5F * (this.S % 2),
            0.5F * (this.S / 4 % 2),
            0.5F * (this.S / 2 % 2),
            0.5F + 0.5F * (this.S % 2),
            0.5F + 0.5F * (this.S / 4 % 2),
            0.5F + 0.5F * (this.S / 2 % 2)
         );
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   public void e(adq var1, cj var2) {
      if (snowman.p(snowman).b(b) == aju.a.a) {
         this.a(0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      }
   }

   public static boolean c(afh var0) {
      return snowman instanceof aju;
   }

   public static boolean a(adq var0, cj var1, alz var2) {
      alz snowman = snowman.p(snowman);
      afh snowmanx = snowman.c();
      return c(snowmanx) && snowman.b(b) == snowman.b(b) && snowman.b(a) == snowman.b(a);
   }

   public int f(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      cq snowmanx = snowman.b(a);
      aju.a snowmanxx = snowman.b(b);
      boolean snowmanxxx = snowmanxx == aju.a.a;
      if (snowmanx == cq.f) {
         alz snowmanxxxx = snowman.p(snowman.f());
         afh snowmanxxxxx = snowmanxxxx.c();
         if (c(snowmanxxxxx) && snowmanxx == snowmanxxxx.b(b)) {
            cq snowmanxxxxxx = snowmanxxxx.b(a);
            if (snowmanxxxxxx == cq.c && !a(snowman, snowman.d(), snowman)) {
               return snowmanxxx ? 1 : 2;
            }

            if (snowmanxxxxxx == cq.d && !a(snowman, snowman.c(), snowman)) {
               return snowmanxxx ? 2 : 1;
            }
         }
      } else if (snowmanx == cq.e) {
         alz snowmanxxxx = snowman.p(snowman.e());
         afh snowmanxxxxx = snowmanxxxx.c();
         if (c(snowmanxxxxx) && snowmanxx == snowmanxxxx.b(b)) {
            cq snowmanxxxxxxx = snowmanxxxx.b(a);
            if (snowmanxxxxxxx == cq.c && !a(snowman, snowman.d(), snowman)) {
               return snowmanxxx ? 2 : 1;
            }

            if (snowmanxxxxxxx == cq.d && !a(snowman, snowman.c(), snowman)) {
               return snowmanxxx ? 1 : 2;
            }
         }
      } else if (snowmanx == cq.d) {
         alz snowmanxxxx = snowman.p(snowman.d());
         afh snowmanxxxxx = snowmanxxxx.c();
         if (c(snowmanxxxxx) && snowmanxx == snowmanxxxx.b(b)) {
            cq snowmanxxxxxxxx = snowmanxxxx.b(a);
            if (snowmanxxxxxxxx == cq.e && !a(snowman, snowman.f(), snowman)) {
               return snowmanxxx ? 2 : 1;
            }

            if (snowmanxxxxxxxx == cq.f && !a(snowman, snowman.e(), snowman)) {
               return snowmanxxx ? 1 : 2;
            }
         }
      } else if (snowmanx == cq.c) {
         alz snowmanxxxx = snowman.p(snowman.c());
         afh snowmanxxxxx = snowmanxxxx.c();
         if (c(snowmanxxxxx) && snowmanxx == snowmanxxxx.b(b)) {
            cq snowmanxxxxxxxxx = snowmanxxxx.b(a);
            if (snowmanxxxxxxxxx == cq.e && !a(snowman, snowman.f(), snowman)) {
               return snowmanxxx ? 1 : 2;
            }

            if (snowmanxxxxxxxxx == cq.f && !a(snowman, snowman.e(), snowman)) {
               return snowmanxxx ? 2 : 1;
            }
         }
      }

      return 0;
   }

   public int g(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      cq snowmanx = snowman.b(a);
      aju.a snowmanxx = snowman.b(b);
      boolean snowmanxxx = snowmanxx == aju.a.a;
      if (snowmanx == cq.f) {
         alz snowmanxxxx = snowman.p(snowman.e());
         afh snowmanxxxxx = snowmanxxxx.c();
         if (c(snowmanxxxxx) && snowmanxx == snowmanxxxx.b(b)) {
            cq snowmanxxxxxx = snowmanxxxx.b(a);
            if (snowmanxxxxxx == cq.c && !a(snowman, snowman.c(), snowman)) {
               return snowmanxxx ? 1 : 2;
            }

            if (snowmanxxxxxx == cq.d && !a(snowman, snowman.d(), snowman)) {
               return snowmanxxx ? 2 : 1;
            }
         }
      } else if (snowmanx == cq.e) {
         alz snowmanxxxx = snowman.p(snowman.f());
         afh snowmanxxxxx = snowmanxxxx.c();
         if (c(snowmanxxxxx) && snowmanxx == snowmanxxxx.b(b)) {
            cq snowmanxxxxxxx = snowmanxxxx.b(a);
            if (snowmanxxxxxxx == cq.c && !a(snowman, snowman.c(), snowman)) {
               return snowmanxxx ? 2 : 1;
            }

            if (snowmanxxxxxxx == cq.d && !a(snowman, snowman.d(), snowman)) {
               return snowmanxxx ? 1 : 2;
            }
         }
      } else if (snowmanx == cq.d) {
         alz snowmanxxxx = snowman.p(snowman.c());
         afh snowmanxxxxx = snowmanxxxx.c();
         if (c(snowmanxxxxx) && snowmanxx == snowmanxxxx.b(b)) {
            cq snowmanxxxxxxxx = snowmanxxxx.b(a);
            if (snowmanxxxxxxxx == cq.e && !a(snowman, snowman.e(), snowman)) {
               return snowmanxxx ? 2 : 1;
            }

            if (snowmanxxxxxxxx == cq.f && !a(snowman, snowman.f(), snowman)) {
               return snowmanxxx ? 1 : 2;
            }
         }
      } else if (snowmanx == cq.c) {
         alz snowmanxxxx = snowman.p(snowman.d());
         afh snowmanxxxxx = snowmanxxxx.c();
         if (c(snowmanxxxxx) && snowmanxx == snowmanxxxx.b(b)) {
            cq snowmanxxxxxxxxx = snowmanxxxx.b(a);
            if (snowmanxxxxxxxxx == cq.e && !a(snowman, snowman.e(), snowman)) {
               return snowmanxxx ? 1 : 2;
            }

            if (snowmanxxxxxxxxx == cq.f && !a(snowman, snowman.f(), snowman)) {
               return snowmanxxx ? 2 : 1;
            }
         }
      }

      return 0;
   }

   public boolean h(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      cq snowmanx = snowman.b(a);
      aju.a snowmanxx = snowman.b(b);
      boolean snowmanxxx = snowmanxx == aju.a.a;
      float snowmanxxxx = 0.5F;
      float snowmanxxxxx = 1.0F;
      if (snowmanxxx) {
         snowmanxxxx = 0.0F;
         snowmanxxxxx = 0.5F;
      }

      float snowmanxxxxxx = 0.0F;
      float snowmanxxxxxxx = 1.0F;
      float snowmanxxxxxxxx = 0.0F;
      float snowmanxxxxxxxxx = 0.5F;
      boolean snowmanxxxxxxxxxx = true;
      if (snowmanx == cq.f) {
         snowmanxxxxxx = 0.5F;
         snowmanxxxxxxxxx = 1.0F;
         alz snowmanxxxxxxxxxxx = snowman.p(snowman.f());
         afh snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.c();
         if (c(snowmanxxxxxxxxxxxx) && snowmanxx == snowmanxxxxxxxxxxx.b(b)) {
            cq snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(a);
            if (snowmanxxxxxxxxxxxxx == cq.c && !a(snowman, snowman.d(), snowman)) {
               snowmanxxxxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = false;
            } else if (snowmanxxxxxxxxxxxxx == cq.d && !a(snowman, snowman.c(), snowman)) {
               snowmanxxxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = false;
            }
         }
      } else if (snowmanx == cq.e) {
         snowmanxxxxxxx = 0.5F;
         snowmanxxxxxxxxx = 1.0F;
         alz snowmanxxxxxxxxxxx = snowman.p(snowman.e());
         afh snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.c();
         if (c(snowmanxxxxxxxxxxxx) && snowmanxx == snowmanxxxxxxxxxxx.b(b)) {
            cq snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(a);
            if (snowmanxxxxxxxxxxxxx == cq.c && !a(snowman, snowman.d(), snowman)) {
               snowmanxxxxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = false;
            } else if (snowmanxxxxxxxxxxxxx == cq.d && !a(snowman, snowman.c(), snowman)) {
               snowmanxxxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = false;
            }
         }
      } else if (snowmanx == cq.d) {
         snowmanxxxxxxxx = 0.5F;
         snowmanxxxxxxxxx = 1.0F;
         alz snowmanxxxxxxxxxxx = snowman.p(snowman.d());
         afh snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.c();
         if (c(snowmanxxxxxxxxxxxx) && snowmanxx == snowmanxxxxxxxxxxx.b(b)) {
            cq snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(a);
            if (snowmanxxxxxxxxxxxxx == cq.e && !a(snowman, snowman.f(), snowman)) {
               snowmanxxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = false;
            } else if (snowmanxxxxxxxxxxxxx == cq.f && !a(snowman, snowman.e(), snowman)) {
               snowmanxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = false;
            }
         }
      } else if (snowmanx == cq.c) {
         alz snowmanxxxxxxxxxxx = snowman.p(snowman.c());
         afh snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.c();
         if (c(snowmanxxxxxxxxxxxx) && snowmanxx == snowmanxxxxxxxxxxx.b(b)) {
            cq snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(a);
            if (snowmanxxxxxxxxxxxxx == cq.e && !a(snowman, snowman.f(), snowman)) {
               snowmanxxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = false;
            } else if (snowmanxxxxxxxxxxxxx == cq.f && !a(snowman, snowman.e(), snowman)) {
               snowmanxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = false;
            }
         }
      }

      this.a(snowmanxxxxxx, snowmanxxxx, snowmanxxxxxxxx, snowmanxxxxxxx, snowmanxxxxx, snowmanxxxxxxxxx);
      return snowmanxxxxxxxxxx;
   }

   public boolean i(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      cq snowmanx = snowman.b(a);
      aju.a snowmanxx = snowman.b(b);
      boolean snowmanxxx = snowmanxx == aju.a.a;
      float snowmanxxxx = 0.5F;
      float snowmanxxxxx = 1.0F;
      if (snowmanxxx) {
         snowmanxxxx = 0.0F;
         snowmanxxxxx = 0.5F;
      }

      float snowmanxxxxxx = 0.0F;
      float snowmanxxxxxxx = 0.5F;
      float snowmanxxxxxxxx = 0.5F;
      float snowmanxxxxxxxxx = 1.0F;
      boolean snowmanxxxxxxxxxx = false;
      if (snowmanx == cq.f) {
         alz snowmanxxxxxxxxxxx = snowman.p(snowman.e());
         afh snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.c();
         if (c(snowmanxxxxxxxxxxxx) && snowmanxx == snowmanxxxxxxxxxxx.b(b)) {
            cq snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(a);
            if (snowmanxxxxxxxxxxxxx == cq.c && !a(snowman, snowman.c(), snowman)) {
               snowmanxxxxxxxx = 0.0F;
               snowmanxxxxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = true;
            } else if (snowmanxxxxxxxxxxxxx == cq.d && !a(snowman, snowman.d(), snowman)) {
               snowmanxxxxxxxx = 0.5F;
               snowmanxxxxxxxxx = 1.0F;
               snowmanxxxxxxxxxx = true;
            }
         }
      } else if (snowmanx == cq.e) {
         alz snowmanxxxxxxxxxxx = snowman.p(snowman.f());
         afh snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.c();
         if (c(snowmanxxxxxxxxxxxx) && snowmanxx == snowmanxxxxxxxxxxx.b(b)) {
            snowmanxxxxxx = 0.5F;
            snowmanxxxxxxx = 1.0F;
            cq snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(a);
            if (snowmanxxxxxxxxxxxxx == cq.c && !a(snowman, snowman.c(), snowman)) {
               snowmanxxxxxxxx = 0.0F;
               snowmanxxxxxxxxx = 0.5F;
               snowmanxxxxxxxxxx = true;
            } else if (snowmanxxxxxxxxxxxxx == cq.d && !a(snowman, snowman.d(), snowman)) {
               snowmanxxxxxxxx = 0.5F;
               snowmanxxxxxxxxx = 1.0F;
               snowmanxxxxxxxxxx = true;
            }
         }
      } else if (snowmanx == cq.d) {
         alz snowmanxxxxxxxxxxx = snowman.p(snowman.c());
         afh snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.c();
         if (c(snowmanxxxxxxxxxxxx) && snowmanxx == snowmanxxxxxxxxxxx.b(b)) {
            snowmanxxxxxxxx = 0.0F;
            snowmanxxxxxxxxx = 0.5F;
            cq snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(a);
            if (snowmanxxxxxxxxxxxxx == cq.e && !a(snowman, snowman.e(), snowman)) {
               snowmanxxxxxxxxxx = true;
            } else if (snowmanxxxxxxxxxxxxx == cq.f && !a(snowman, snowman.f(), snowman)) {
               snowmanxxxxxx = 0.5F;
               snowmanxxxxxxx = 1.0F;
               snowmanxxxxxxxxxx = true;
            }
         }
      } else if (snowmanx == cq.c) {
         alz snowmanxxxxxxxxxxx = snowman.p(snowman.d());
         afh snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.c();
         if (c(snowmanxxxxxxxxxxxx) && snowmanxx == snowmanxxxxxxxxxxx.b(b)) {
            cq snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.b(a);
            if (snowmanxxxxxxxxxxxxx == cq.e && !a(snowman, snowman.e(), snowman)) {
               snowmanxxxxxxxxxx = true;
            } else if (snowmanxxxxxxxxxxxxx == cq.f && !a(snowman, snowman.f(), snowman)) {
               snowmanxxxxxx = 0.5F;
               snowmanxxxxxxx = 1.0F;
               snowmanxxxxxxxxxx = true;
            }
         }
      }

      if (snowmanxxxxxxxxxx) {
         this.a(snowmanxxxxxx, snowmanxxxx, snowmanxxxxxxxx, snowmanxxxxxxx, snowmanxxxxx, snowmanxxxxxxxxx);
      }

      return snowmanxxxxxxxxxx;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      this.e(snowman, snowman);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      boolean snowman = this.h(snowman, snowman);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      if (snowman && this.i(snowman, snowman)) {
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }

      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      this.P.c(snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      this.P.a(snowman, snowman, snowman);
   }

   @Override
   public void d(adm var1, cj var2, alz var3) {
      this.P.d(snowman, snowman, snowman);
   }

   @Override
   public int c(adq var1, cj var2) {
      return this.P.c(snowman, snowman);
   }

   @Override
   public float a(pk var1) {
      return this.P.a(snowman);
   }

   @Override
   public adf m() {
      return this.P.m();
   }

   @Override
   public int a(adm var1) {
      return this.P.a(snowman);
   }

   @Override
   public aug b(adm var1, cj var2) {
      return this.P.b(snowman, snowman);
   }

   @Override
   public aui a(adm var1, cj var2, pk var3, aui var4) {
      return this.P.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public boolean A() {
      return this.P.A();
   }

   @Override
   public boolean a(alz var1, boolean var2) {
      return this.P.a(snowman, snowman);
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return this.P.d(snowman, snowman);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.a(snowman, snowman, this.Q, afi.a);
      this.P.c(snowman, snowman, this.Q);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      this.P.b(snowman, snowman, this.Q);
   }

   @Override
   public void a(adm var1, cj var2, pk var3) {
      this.P.a(snowman, snowman, snowman);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      this.P.b(snowman, snowman, snowman, snowman);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      return this.P.a(snowman, snowman, this.Q, snowman, cq.a, 0.0F, 0.0F, 0.0F);
   }

   @Override
   public void a(adm var1, cj var2, adi var3) {
      this.P.a(snowman, snowman, snowman);
   }

   @Override
   public arn g(alz var1) {
      return this.P.g(this.Q);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz snowman = super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      snowman = snowman.a(a, snowman.aP()).a(N, aju.b.a);
      return snowman != cq.a && (snowman == cq.b || !(snowman > 0.5)) ? snowman.a(b, aju.a.b) : snowman.a(b, aju.a.a);
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      auh[] snowman = new auh[8];
      alz snowmanx = snowman.p(snowman);
      int snowmanxx = snowmanx.b(a).b();
      boolean snowmanxxx = snowmanx.b(b) == aju.a.a;
      int[] snowmanxxxx = O[snowmanxx + (snowmanxxx ? 4 : 0)];
      this.R = true;

      for (int snowmanxxxxx = 0; snowmanxxxxx < 8; snowmanxxxxx++) {
         this.S = snowmanxxxxx;
         if (Arrays.binarySearch(snowmanxxxx, snowmanxxxxx) < 0) {
            snowman[snowmanxxxxx] = super.a(snowman, snowman, snowman, snowman);
         }
      }

      for (int snowmanxxxxxx : snowmanxxxx) {
         snowman[snowmanxxxxxx] = null;
      }

      auh snowmanxxxxxx = null;
      double snowmanxxxxxxx = 0.0;

      for (auh snowmanxxxxxxxx : snowman) {
         if (snowmanxxxxxxxx != null) {
            double snowmanxxxxxxxxx = snowmanxxxxxxxx.c.g(snowman);
            if (snowmanxxxxxxxxx > snowmanxxxxxxx) {
               snowmanxxxxxx = snowmanxxxxxxxx;
               snowmanxxxxxxx = snowmanxxxxxxxxx;
            }
         }
      }

      return snowmanxxxxxx;
   }

   @Override
   public alz a(int var1) {
      alz snowman = this.Q().a(b, (snowman & 4) > 0 ? aju.a.a : aju.a.b);
      return snowman.a(a, cq.a(5 - (snowman & 3)));
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      if (snowman.b(b) == aju.a.a) {
         snowman |= 4;
      }

      return snowman | 5 - snowman.b(a).a();
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (this.h(snowman, snowman)) {
         switch (this.g(snowman, snowman)) {
            case 0:
               snowman = snowman.a(N, aju.b.a);
               break;
            case 1:
               snowman = snowman.a(N, aju.b.c);
               break;
            case 2:
               snowman = snowman.a(N, aju.b.b);
         }
      } else {
         switch (this.f(snowman, snowman)) {
            case 0:
               snowman = snowman.a(N, aju.b.a);
               break;
            case 1:
               snowman = snowman.a(N, aju.b.e);
               break;
            case 2:
               snowman = snowman.a(N, aju.b.d);
         }
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N);
   }

   public static enum a implements nw {
      a("top"),
      b("bottom");

      private final String c;

      private a(String var3) {
         this.c = snowman;
      }

      @Override
      public String toString() {
         return this.c;
      }

      @Override
      public String l() {
         return this.c;
      }
   }

   public static enum b implements nw {
      a("straight"),
      b("inner_left"),
      c("inner_right"),
      d("outer_left"),
      e("outer_right");

      private final String f;

      private b(String var3) {
         this.f = snowman;
      }

      @Override
      public String toString() {
         return this.f;
      }

      @Override
      public String l() {
         return this.f;
      }
   }
}
