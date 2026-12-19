import java.util.Random;

public class agx extends afc {
   public static final amn a = amn.a("legacy_data", 0, 15);
   public static final amm<agx.a> b = amm.a("contents", agx.a.class);

   public agx() {
      super(arm.q);
      this.j(this.M.b().a(b, agx.a.a).a(a, 0));
      this.j();
   }

   @Override
   public String f() {
      return di.a("item.flowerPot.name");
   }

   @Override
   public void j() {
      float ☃ = 0.375F;
      float ☃x = ☃ / 2.0F;
      this.a(0.5F - ☃x, 0.0F, 0.5F - ☃x, 0.5F + ☃x, ☃, 0.5F + ☃x);
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof alg) {
         zw ☃x = ((alg)☃).b();
         if (☃x instanceof yo) {
            return afh.a(☃x).a(☃, ☃, ☃);
         }
      }

      return 16777215;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      zx ☃ = ☃.bi.h();
      if (☃ != null && ☃.b() instanceof yo) {
         alg ☃x = this.f(☃, ☃);
         if (☃x == null) {
            return false;
         } else if (☃x.b() != null) {
            return false;
         } else {
            afh ☃xx = afh.a(☃.b());
            if (!this.a(☃xx, ☃.i())) {
               return false;
            } else {
               ☃x.a(☃.b(), ☃.i());
               ☃x.p_();
               ☃.h(☃);
               ☃.b(na.T);
               if (!☃.bA.d && --☃.b <= 0) {
                  ☃.bi.a(☃.bi.c, null);
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }

   private boolean a(afh var1, int var2) {
      return ☃ == afi.N || ☃ == afi.O || ☃ == afi.aK || ☃ == afi.P || ☃ == afi.Q || ☃ == afi.g || ☃ == afi.I ? true : ☃ == afi.H && ☃ == akc.a.c.a();
   }

   @Override
   public zw c(adm var1, cj var2) {
      alg ☃ = this.f(☃, ☃);
      return ☃ != null && ☃.b() != null ? ☃.b() : zy.bQ;
   }

   @Override
   public int j(adm var1, cj var2) {
      alg ☃ = this.f(☃, ☃);
      return ☃ != null && ☃.b() != null ? ☃.c() : 0;
   }

   @Override
   public boolean M() {
      return true;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(☃, ☃) && adm.a(☃, ☃.b());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!adm.a(☃, ☃.b())) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      alg ☃ = this.f(☃, ☃);
      if (☃ != null && ☃.b() != null) {
         a(☃, ☃, new zx(☃.b(), 1, ☃.c()));
      }

      super.b(☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      super.a(☃, ☃, ☃, ☃);
      if (☃.bA.d) {
         alg ☃ = this.f(☃, ☃);
         if (☃ != null) {
            ☃.a(null, 0);
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.bQ;
   }

   private alg f(adm var1, cj var2) {
      akw ☃ = ☃.s(☃);
      return ☃ instanceof alg ? (alg)☃ : null;
   }

   @Override
   public akw a(adm var1, int var2) {
      afh ☃ = null;
      int ☃x = 0;
      switch (☃) {
         case 1:
            ☃ = afi.O;
            ☃x = agw.a.b.b();
            break;
         case 2:
            ☃ = afi.N;
            break;
         case 3:
            ☃ = afi.g;
            ☃x = aio.a.a.a();
            break;
         case 4:
            ☃ = afi.g;
            ☃x = aio.a.b.a();
            break;
         case 5:
            ☃ = afi.g;
            ☃x = aio.a.c.a();
            break;
         case 6:
            ☃ = afi.g;
            ☃x = aio.a.d.a();
            break;
         case 7:
            ☃ = afi.Q;
            break;
         case 8:
            ☃ = afi.P;
            break;
         case 9:
            ☃ = afi.aK;
            break;
         case 10:
            ☃ = afi.I;
            break;
         case 11:
            ☃ = afi.H;
            ☃x = akc.a.c.a();
            break;
         case 12:
            ☃ = afi.g;
            ☃x = aio.a.e.a();
            break;
         case 13:
            ☃ = afi.g;
            ☃x = aio.a.f.a();
      }

      return new alg(zw.a(☃), ☃x);
   }

   @Override
   protected ama e() {
      return new ama(this, b, a);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      agx.a ☃ = agx.a.a;
      akw ☃x = ☃.s(☃);
      if (☃x instanceof alg) {
         alg ☃xx = (alg)☃x;
         zw ☃xxx = ☃xx.b();
         if (☃xxx instanceof yo) {
            int ☃xxxx = ☃xx.c();
            afh ☃xxxxx = afh.a(☃xxx);
            if (☃xxxxx == afi.g) {
               switch (aio.a.a(☃xxxx)) {
                  case a:
                     ☃ = agx.a.l;
                     break;
                  case b:
                     ☃ = agx.a.m;
                     break;
                  case c:
                     ☃ = agx.a.n;
                     break;
                  case d:
                     ☃ = agx.a.o;
                     break;
                  case e:
                     ☃ = agx.a.p;
                     break;
                  case f:
                     ☃ = agx.a.q;
                     break;
                  default:
                     ☃ = agx.a.a;
               }
            } else if (☃xxxxx == afi.H) {
               switch (☃xxxx) {
                  case 0:
                     ☃ = agx.a.t;
                     break;
                  case 2:
                     ☃ = agx.a.u;
                     break;
                  default:
                     ☃ = agx.a.a;
               }
            } else if (☃xxxxx == afi.N) {
               ☃ = agx.a.k;
            } else if (☃xxxxx == afi.O) {
               switch (agw.a.a(agw.b.b, ☃xxxx)) {
                  case b:
                     ☃ = agx.a.b;
                     break;
                  case c:
                     ☃ = agx.a.c;
                     break;
                  case d:
                     ☃ = agx.a.d;
                     break;
                  case e:
                     ☃ = agx.a.e;
                     break;
                  case f:
                     ☃ = agx.a.f;
                     break;
                  case g:
                     ☃ = agx.a.g;
                     break;
                  case h:
                     ☃ = agx.a.h;
                     break;
                  case i:
                     ☃ = agx.a.i;
                     break;
                  case j:
                     ☃ = agx.a.j;
                     break;
                  default:
                     ☃ = agx.a.a;
               }
            } else if (☃xxxxx == afi.Q) {
               ☃ = agx.a.r;
            } else if (☃xxxxx == afi.P) {
               ☃ = agx.a.s;
            } else if (☃xxxxx == afi.I) {
               ☃ = agx.a.t;
            } else if (☃xxxxx == afi.aK) {
               ☃ = agx.a.v;
            }
         }
      }

      return ☃.a(b, ☃);
   }

   @Override
   public adf m() {
      return adf.c;
   }

   public static enum a implements nw {
      a("empty"),
      b("rose"),
      c("blue_orchid"),
      d("allium"),
      e("houstonia"),
      f("red_tulip"),
      g("orange_tulip"),
      h("white_tulip"),
      i("pink_tulip"),
      j("oxeye_daisy"),
      k("dandelion"),
      l("oak_sapling"),
      m("spruce_sapling"),
      n("birch_sapling"),
      o("jungle_sapling"),
      p("acacia_sapling"),
      q("dark_oak_sapling"),
      r("mushroom_red"),
      s("mushroom_brown"),
      t("dead_bush"),
      u("fern"),
      v("cactus");

      private final String w;

      private a(String var3) {
         this.w = ☃;
      }

      @Override
      public String toString() {
         return this.w;
      }

      @Override
      public String l() {
         return this.w;
      }
   }
}
