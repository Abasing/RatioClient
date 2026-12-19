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
      super(☃.c().J);
      this.j(this.M.b().a(a, cq.c).a(b, aju.a.b).a(N, aju.b.a));
      this.P = ☃.c();
      this.Q = ☃;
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
      if (☃.p(☃).b(b) == aju.a.a) {
         this.a(0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      }
   }

   public static boolean c(afh var0) {
      return ☃ instanceof aju;
   }

   public static boolean a(adq var0, cj var1, alz var2) {
      alz ☃ = ☃.p(☃);
      afh ☃x = ☃.c();
      return c(☃x) && ☃.b(b) == ☃.b(b) && ☃.b(a) == ☃.b(a);
   }

   public int f(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      cq ☃x = ☃.b(a);
      aju.a ☃xx = ☃.b(b);
      boolean ☃xxx = ☃xx == aju.a.a;
      if (☃x == cq.f) {
         alz ☃xxxx = ☃.p(☃.f());
         afh ☃xxxxx = ☃xxxx.c();
         if (c(☃xxxxx) && ☃xx == ☃xxxx.b(b)) {
            cq ☃xxxxxx = ☃xxxx.b(a);
            if (☃xxxxxx == cq.c && !a(☃, ☃.d(), ☃)) {
               return ☃xxx ? 1 : 2;
            }

            if (☃xxxxxx == cq.d && !a(☃, ☃.c(), ☃)) {
               return ☃xxx ? 2 : 1;
            }
         }
      } else if (☃x == cq.e) {
         alz ☃xxxx = ☃.p(☃.e());
         afh ☃xxxxx = ☃xxxx.c();
         if (c(☃xxxxx) && ☃xx == ☃xxxx.b(b)) {
            cq ☃xxxxxxx = ☃xxxx.b(a);
            if (☃xxxxxxx == cq.c && !a(☃, ☃.d(), ☃)) {
               return ☃xxx ? 2 : 1;
            }

            if (☃xxxxxxx == cq.d && !a(☃, ☃.c(), ☃)) {
               return ☃xxx ? 1 : 2;
            }
         }
      } else if (☃x == cq.d) {
         alz ☃xxxx = ☃.p(☃.d());
         afh ☃xxxxx = ☃xxxx.c();
         if (c(☃xxxxx) && ☃xx == ☃xxxx.b(b)) {
            cq ☃xxxxxxxx = ☃xxxx.b(a);
            if (☃xxxxxxxx == cq.e && !a(☃, ☃.f(), ☃)) {
               return ☃xxx ? 2 : 1;
            }

            if (☃xxxxxxxx == cq.f && !a(☃, ☃.e(), ☃)) {
               return ☃xxx ? 1 : 2;
            }
         }
      } else if (☃x == cq.c) {
         alz ☃xxxx = ☃.p(☃.c());
         afh ☃xxxxx = ☃xxxx.c();
         if (c(☃xxxxx) && ☃xx == ☃xxxx.b(b)) {
            cq ☃xxxxxxxxx = ☃xxxx.b(a);
            if (☃xxxxxxxxx == cq.e && !a(☃, ☃.f(), ☃)) {
               return ☃xxx ? 1 : 2;
            }

            if (☃xxxxxxxxx == cq.f && !a(☃, ☃.e(), ☃)) {
               return ☃xxx ? 2 : 1;
            }
         }
      }

      return 0;
   }

   public int g(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      cq ☃x = ☃.b(a);
      aju.a ☃xx = ☃.b(b);
      boolean ☃xxx = ☃xx == aju.a.a;
      if (☃x == cq.f) {
         alz ☃xxxx = ☃.p(☃.e());
         afh ☃xxxxx = ☃xxxx.c();
         if (c(☃xxxxx) && ☃xx == ☃xxxx.b(b)) {
            cq ☃xxxxxx = ☃xxxx.b(a);
            if (☃xxxxxx == cq.c && !a(☃, ☃.c(), ☃)) {
               return ☃xxx ? 1 : 2;
            }

            if (☃xxxxxx == cq.d && !a(☃, ☃.d(), ☃)) {
               return ☃xxx ? 2 : 1;
            }
         }
      } else if (☃x == cq.e) {
         alz ☃xxxx = ☃.p(☃.f());
         afh ☃xxxxx = ☃xxxx.c();
         if (c(☃xxxxx) && ☃xx == ☃xxxx.b(b)) {
            cq ☃xxxxxxx = ☃xxxx.b(a);
            if (☃xxxxxxx == cq.c && !a(☃, ☃.c(), ☃)) {
               return ☃xxx ? 2 : 1;
            }

            if (☃xxxxxxx == cq.d && !a(☃, ☃.d(), ☃)) {
               return ☃xxx ? 1 : 2;
            }
         }
      } else if (☃x == cq.d) {
         alz ☃xxxx = ☃.p(☃.c());
         afh ☃xxxxx = ☃xxxx.c();
         if (c(☃xxxxx) && ☃xx == ☃xxxx.b(b)) {
            cq ☃xxxxxxxx = ☃xxxx.b(a);
            if (☃xxxxxxxx == cq.e && !a(☃, ☃.e(), ☃)) {
               return ☃xxx ? 2 : 1;
            }

            if (☃xxxxxxxx == cq.f && !a(☃, ☃.f(), ☃)) {
               return ☃xxx ? 1 : 2;
            }
         }
      } else if (☃x == cq.c) {
         alz ☃xxxx = ☃.p(☃.d());
         afh ☃xxxxx = ☃xxxx.c();
         if (c(☃xxxxx) && ☃xx == ☃xxxx.b(b)) {
            cq ☃xxxxxxxxx = ☃xxxx.b(a);
            if (☃xxxxxxxxx == cq.e && !a(☃, ☃.e(), ☃)) {
               return ☃xxx ? 1 : 2;
            }

            if (☃xxxxxxxxx == cq.f && !a(☃, ☃.f(), ☃)) {
               return ☃xxx ? 2 : 1;
            }
         }
      }

      return 0;
   }

   public boolean h(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      cq ☃x = ☃.b(a);
      aju.a ☃xx = ☃.b(b);
      boolean ☃xxx = ☃xx == aju.a.a;
      float ☃xxxx = 0.5F;
      float ☃xxxxx = 1.0F;
      if (☃xxx) {
         ☃xxxx = 0.0F;
         ☃xxxxx = 0.5F;
      }

      float ☃xxxxxx = 0.0F;
      float ☃xxxxxxx = 1.0F;
      float ☃xxxxxxxx = 0.0F;
      float ☃xxxxxxxxx = 0.5F;
      boolean ☃xxxxxxxxxx = true;
      if (☃x == cq.f) {
         ☃xxxxxx = 0.5F;
         ☃xxxxxxxxx = 1.0F;
         alz ☃xxxxxxxxxxx = ☃.p(☃.f());
         afh ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.c();
         if (c(☃xxxxxxxxxxxx) && ☃xx == ☃xxxxxxxxxxx.b(b)) {
            cq ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b(a);
            if (☃xxxxxxxxxxxxx == cq.c && !a(☃, ☃.d(), ☃)) {
               ☃xxxxxxxxx = 0.5F;
               ☃xxxxxxxxxx = false;
            } else if (☃xxxxxxxxxxxxx == cq.d && !a(☃, ☃.c(), ☃)) {
               ☃xxxxxxxx = 0.5F;
               ☃xxxxxxxxxx = false;
            }
         }
      } else if (☃x == cq.e) {
         ☃xxxxxxx = 0.5F;
         ☃xxxxxxxxx = 1.0F;
         alz ☃xxxxxxxxxxx = ☃.p(☃.e());
         afh ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.c();
         if (c(☃xxxxxxxxxxxx) && ☃xx == ☃xxxxxxxxxxx.b(b)) {
            cq ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b(a);
            if (☃xxxxxxxxxxxxx == cq.c && !a(☃, ☃.d(), ☃)) {
               ☃xxxxxxxxx = 0.5F;
               ☃xxxxxxxxxx = false;
            } else if (☃xxxxxxxxxxxxx == cq.d && !a(☃, ☃.c(), ☃)) {
               ☃xxxxxxxx = 0.5F;
               ☃xxxxxxxxxx = false;
            }
         }
      } else if (☃x == cq.d) {
         ☃xxxxxxxx = 0.5F;
         ☃xxxxxxxxx = 1.0F;
         alz ☃xxxxxxxxxxx = ☃.p(☃.d());
         afh ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.c();
         if (c(☃xxxxxxxxxxxx) && ☃xx == ☃xxxxxxxxxxx.b(b)) {
            cq ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b(a);
            if (☃xxxxxxxxxxxxx == cq.e && !a(☃, ☃.f(), ☃)) {
               ☃xxxxxxx = 0.5F;
               ☃xxxxxxxxxx = false;
            } else if (☃xxxxxxxxxxxxx == cq.f && !a(☃, ☃.e(), ☃)) {
               ☃xxxxxx = 0.5F;
               ☃xxxxxxxxxx = false;
            }
         }
      } else if (☃x == cq.c) {
         alz ☃xxxxxxxxxxx = ☃.p(☃.c());
         afh ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.c();
         if (c(☃xxxxxxxxxxxx) && ☃xx == ☃xxxxxxxxxxx.b(b)) {
            cq ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b(a);
            if (☃xxxxxxxxxxxxx == cq.e && !a(☃, ☃.f(), ☃)) {
               ☃xxxxxxx = 0.5F;
               ☃xxxxxxxxxx = false;
            } else if (☃xxxxxxxxxxxxx == cq.f && !a(☃, ☃.e(), ☃)) {
               ☃xxxxxx = 0.5F;
               ☃xxxxxxxxxx = false;
            }
         }
      }

      this.a(☃xxxxxx, ☃xxxx, ☃xxxxxxxx, ☃xxxxxxx, ☃xxxxx, ☃xxxxxxxxx);
      return ☃xxxxxxxxxx;
   }

   public boolean i(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      cq ☃x = ☃.b(a);
      aju.a ☃xx = ☃.b(b);
      boolean ☃xxx = ☃xx == aju.a.a;
      float ☃xxxx = 0.5F;
      float ☃xxxxx = 1.0F;
      if (☃xxx) {
         ☃xxxx = 0.0F;
         ☃xxxxx = 0.5F;
      }

      float ☃xxxxxx = 0.0F;
      float ☃xxxxxxx = 0.5F;
      float ☃xxxxxxxx = 0.5F;
      float ☃xxxxxxxxx = 1.0F;
      boolean ☃xxxxxxxxxx = false;
      if (☃x == cq.f) {
         alz ☃xxxxxxxxxxx = ☃.p(☃.e());
         afh ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.c();
         if (c(☃xxxxxxxxxxxx) && ☃xx == ☃xxxxxxxxxxx.b(b)) {
            cq ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b(a);
            if (☃xxxxxxxxxxxxx == cq.c && !a(☃, ☃.c(), ☃)) {
               ☃xxxxxxxx = 0.0F;
               ☃xxxxxxxxx = 0.5F;
               ☃xxxxxxxxxx = true;
            } else if (☃xxxxxxxxxxxxx == cq.d && !a(☃, ☃.d(), ☃)) {
               ☃xxxxxxxx = 0.5F;
               ☃xxxxxxxxx = 1.0F;
               ☃xxxxxxxxxx = true;
            }
         }
      } else if (☃x == cq.e) {
         alz ☃xxxxxxxxxxx = ☃.p(☃.f());
         afh ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.c();
         if (c(☃xxxxxxxxxxxx) && ☃xx == ☃xxxxxxxxxxx.b(b)) {
            ☃xxxxxx = 0.5F;
            ☃xxxxxxx = 1.0F;
            cq ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b(a);
            if (☃xxxxxxxxxxxxx == cq.c && !a(☃, ☃.c(), ☃)) {
               ☃xxxxxxxx = 0.0F;
               ☃xxxxxxxxx = 0.5F;
               ☃xxxxxxxxxx = true;
            } else if (☃xxxxxxxxxxxxx == cq.d && !a(☃, ☃.d(), ☃)) {
               ☃xxxxxxxx = 0.5F;
               ☃xxxxxxxxx = 1.0F;
               ☃xxxxxxxxxx = true;
            }
         }
      } else if (☃x == cq.d) {
         alz ☃xxxxxxxxxxx = ☃.p(☃.c());
         afh ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.c();
         if (c(☃xxxxxxxxxxxx) && ☃xx == ☃xxxxxxxxxxx.b(b)) {
            ☃xxxxxxxx = 0.0F;
            ☃xxxxxxxxx = 0.5F;
            cq ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b(a);
            if (☃xxxxxxxxxxxxx == cq.e && !a(☃, ☃.e(), ☃)) {
               ☃xxxxxxxxxx = true;
            } else if (☃xxxxxxxxxxxxx == cq.f && !a(☃, ☃.f(), ☃)) {
               ☃xxxxxx = 0.5F;
               ☃xxxxxxx = 1.0F;
               ☃xxxxxxxxxx = true;
            }
         }
      } else if (☃x == cq.c) {
         alz ☃xxxxxxxxxxx = ☃.p(☃.d());
         afh ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.c();
         if (c(☃xxxxxxxxxxxx) && ☃xx == ☃xxxxxxxxxxx.b(b)) {
            cq ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.b(a);
            if (☃xxxxxxxxxxxxx == cq.e && !a(☃, ☃.e(), ☃)) {
               ☃xxxxxxxxxx = true;
            } else if (☃xxxxxxxxxxxxx == cq.f && !a(☃, ☃.f(), ☃)) {
               ☃xxxxxx = 0.5F;
               ☃xxxxxxx = 1.0F;
               ☃xxxxxxxxxx = true;
            }
         }
      }

      if (☃xxxxxxxxxx) {
         this.a(☃xxxxxx, ☃xxxx, ☃xxxxxxxx, ☃xxxxxxx, ☃xxxxx, ☃xxxxxxxxx);
      }

      return ☃xxxxxxxxxx;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      this.e(☃, ☃);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      boolean ☃ = this.h(☃, ☃);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      if (☃ && this.i(☃, ☃)) {
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }

      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      this.P.c(☃, ☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      this.P.a(☃, ☃, ☃);
   }

   @Override
   public void d(adm var1, cj var2, alz var3) {
      this.P.d(☃, ☃, ☃);
   }

   @Override
   public int c(adq var1, cj var2) {
      return this.P.c(☃, ☃);
   }

   @Override
   public float a(pk var1) {
      return this.P.a(☃);
   }

   @Override
   public adf m() {
      return this.P.m();
   }

   @Override
   public int a(adm var1) {
      return this.P.a(☃);
   }

   @Override
   public aug b(adm var1, cj var2) {
      return this.P.b(☃, ☃);
   }

   @Override
   public aui a(adm var1, cj var2, pk var3, aui var4) {
      return this.P.a(☃, ☃, ☃, ☃);
   }

   @Override
   public boolean A() {
      return this.P.A();
   }

   @Override
   public boolean a(alz var1, boolean var2) {
      return this.P.a(☃, ☃);
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return this.P.d(☃, ☃);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.a(☃, ☃, this.Q, afi.a);
      this.P.c(☃, ☃, this.Q);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      this.P.b(☃, ☃, this.Q);
   }

   @Override
   public void a(adm var1, cj var2, pk var3) {
      this.P.a(☃, ☃, ☃);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      this.P.b(☃, ☃, ☃, ☃);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      return this.P.a(☃, ☃, this.Q, ☃, cq.a, 0.0F, 0.0F, 0.0F);
   }

   @Override
   public void a(adm var1, cj var2, adi var3) {
      this.P.a(☃, ☃, ☃);
   }

   @Override
   public arn g(alz var1) {
      return this.P.g(this.Q);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      alz ☃ = super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      ☃ = ☃.a(a, ☃.aP()).a(N, aju.b.a);
      return ☃ != cq.a && (☃ == cq.b || !(☃ > 0.5)) ? ☃.a(b, aju.a.b) : ☃.a(b, aju.a.a);
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      auh[] ☃ = new auh[8];
      alz ☃x = ☃.p(☃);
      int ☃xx = ☃x.b(a).b();
      boolean ☃xxx = ☃x.b(b) == aju.a.a;
      int[] ☃xxxx = O[☃xx + (☃xxx ? 4 : 0)];
      this.R = true;

      for (int ☃xxxxx = 0; ☃xxxxx < 8; ☃xxxxx++) {
         this.S = ☃xxxxx;
         if (Arrays.binarySearch(☃xxxx, ☃xxxxx) < 0) {
            ☃[☃xxxxx] = super.a(☃, ☃, ☃, ☃);
         }
      }

      for (int ☃xxxxxx : ☃xxxx) {
         ☃[☃xxxxxx] = null;
      }

      auh ☃xxxxxx = null;
      double ☃xxxxxxx = 0.0;

      for (auh ☃xxxxxxxx : ☃) {
         if (☃xxxxxxxx != null) {
            double ☃xxxxxxxxx = ☃xxxxxxxx.c.g(☃);
            if (☃xxxxxxxxx > ☃xxxxxxx) {
               ☃xxxxxx = ☃xxxxxxxx;
               ☃xxxxxxx = ☃xxxxxxxxx;
            }
         }
      }

      return ☃xxxxxx;
   }

   @Override
   public alz a(int var1) {
      alz ☃ = this.Q().a(b, (☃ & 4) > 0 ? aju.a.a : aju.a.b);
      return ☃.a(a, cq.a(5 - (☃ & 3)));
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      if (☃.b(b) == aju.a.a) {
         ☃ |= 4;
      }

      return ☃ | 5 - ☃.b(a).a();
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (this.h(☃, ☃)) {
         switch (this.g(☃, ☃)) {
            case 0:
               ☃ = ☃.a(N, aju.b.a);
               break;
            case 1:
               ☃ = ☃.a(N, aju.b.c);
               break;
            case 2:
               ☃ = ☃.a(N, aju.b.b);
         }
      } else {
         switch (this.f(☃, ☃)) {
            case 0:
               ☃ = ☃.a(N, aju.b.a);
               break;
            case 1:
               ☃ = ☃.a(N, aju.b.e);
               break;
            case 2:
               ☃ = ☃.a(N, aju.b.d);
         }
      }

      return ☃;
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
         this.c = ☃;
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
         this.f = ☃;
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
