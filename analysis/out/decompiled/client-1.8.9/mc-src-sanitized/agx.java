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
      float snowman = 0.375F;
      float snowmanx = snowman / 2.0F;
      this.a(0.5F - snowmanx, 0.0F, 0.5F - snowmanx, 0.5F + snowmanx, snowman, 0.5F + snowmanx);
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
      akw snowman = snowman.s(snowman);
      if (snowman instanceof alg) {
         zw snowmanx = ((alg)snowman).b();
         if (snowmanx instanceof yo) {
            return afh.a(snowmanx).a(snowman, snowman, snowman);
         }
      }

      return 16777215;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      zx snowman = snowman.bi.h();
      if (snowman != null && snowman.b() instanceof yo) {
         alg snowmanx = this.f(snowman, snowman);
         if (snowmanx == null) {
            return false;
         } else if (snowmanx.b() != null) {
            return false;
         } else {
            afh snowmanxx = afh.a(snowman.b());
            if (!this.a(snowmanxx, snowman.i())) {
               return false;
            } else {
               snowmanx.a(snowman.b(), snowman.i());
               snowmanx.p_();
               snowman.h(snowman);
               snowman.b(na.T);
               if (!snowman.bA.d && --snowman.b <= 0) {
                  snowman.bi.a(snowman.bi.c, null);
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }

   private boolean a(afh var1, int var2) {
      return snowman == afi.N || snowman == afi.O || snowman == afi.aK || snowman == afi.P || snowman == afi.Q || snowman == afi.g || snowman == afi.I ? true : snowman == afi.H && snowman == akc.a.c.a();
   }

   @Override
   public zw c(adm var1, cj var2) {
      alg snowman = this.f(snowman, snowman);
      return snowman != null && snowman.b() != null ? snowman.b() : zy.bQ;
   }

   @Override
   public int j(adm var1, cj var2) {
      alg snowman = this.f(snowman, snowman);
      return snowman != null && snowman.b() != null ? snowman.c() : 0;
   }

   @Override
   public boolean M() {
      return true;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(snowman, snowman) && adm.a(snowman, snowman.b());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!adm.a(snowman, snowman.b())) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      alg snowman = this.f(snowman, snowman);
      if (snowman != null && snowman.b() != null) {
         a(snowman, snowman, new zx(snowman.b(), 1, snowman.c()));
      }

      super.b(snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      super.a(snowman, snowman, snowman, snowman);
      if (snowman.bA.d) {
         alg snowman = this.f(snowman, snowman);
         if (snowman != null) {
            snowman.a(null, 0);
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.bQ;
   }

   private alg f(adm var1, cj var2) {
      akw snowman = snowman.s(snowman);
      return snowman instanceof alg ? (alg)snowman : null;
   }

   @Override
   public akw a(adm var1, int var2) {
      afh snowman = null;
      int snowmanx = 0;
      switch (snowman) {
         case 1:
            snowman = afi.O;
            snowmanx = agw.a.b.b();
            break;
         case 2:
            snowman = afi.N;
            break;
         case 3:
            snowman = afi.g;
            snowmanx = aio.a.a.a();
            break;
         case 4:
            snowman = afi.g;
            snowmanx = aio.a.b.a();
            break;
         case 5:
            snowman = afi.g;
            snowmanx = aio.a.c.a();
            break;
         case 6:
            snowman = afi.g;
            snowmanx = aio.a.d.a();
            break;
         case 7:
            snowman = afi.Q;
            break;
         case 8:
            snowman = afi.P;
            break;
         case 9:
            snowman = afi.aK;
            break;
         case 10:
            snowman = afi.I;
            break;
         case 11:
            snowman = afi.H;
            snowmanx = akc.a.c.a();
            break;
         case 12:
            snowman = afi.g;
            snowmanx = aio.a.e.a();
            break;
         case 13:
            snowman = afi.g;
            snowmanx = aio.a.f.a();
      }

      return new alg(zw.a(snowman), snowmanx);
   }

   @Override
   protected ama e() {
      return new ama(this, b, a);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      agx.a snowman = agx.a.a;
      akw snowmanx = snowman.s(snowman);
      if (snowmanx instanceof alg) {
         alg snowmanxx = (alg)snowmanx;
         zw snowmanxxx = snowmanxx.b();
         if (snowmanxxx instanceof yo) {
            int snowmanxxxx = snowmanxx.c();
            afh snowmanxxxxx = afh.a(snowmanxxx);
            if (snowmanxxxxx == afi.g) {
               switch (aio.a.a(snowmanxxxx)) {
                  case a:
                     snowman = agx.a.l;
                     break;
                  case b:
                     snowman = agx.a.m;
                     break;
                  case c:
                     snowman = agx.a.n;
                     break;
                  case d:
                     snowman = agx.a.o;
                     break;
                  case e:
                     snowman = agx.a.p;
                     break;
                  case f:
                     snowman = agx.a.q;
                     break;
                  default:
                     snowman = agx.a.a;
               }
            } else if (snowmanxxxxx == afi.H) {
               switch (snowmanxxxx) {
                  case 0:
                     snowman = agx.a.t;
                     break;
                  case 2:
                     snowman = agx.a.u;
                     break;
                  default:
                     snowman = agx.a.a;
               }
            } else if (snowmanxxxxx == afi.N) {
               snowman = agx.a.k;
            } else if (snowmanxxxxx == afi.O) {
               switch (agw.a.a(agw.b.b, snowmanxxxx)) {
                  case b:
                     snowman = agx.a.b;
                     break;
                  case c:
                     snowman = agx.a.c;
                     break;
                  case d:
                     snowman = agx.a.d;
                     break;
                  case e:
                     snowman = agx.a.e;
                     break;
                  case f:
                     snowman = agx.a.f;
                     break;
                  case g:
                     snowman = agx.a.g;
                     break;
                  case h:
                     snowman = agx.a.h;
                     break;
                  case i:
                     snowman = agx.a.i;
                     break;
                  case j:
                     snowman = agx.a.j;
                     break;
                  default:
                     snowman = agx.a.a;
               }
            } else if (snowmanxxxxx == afi.Q) {
               snowman = agx.a.r;
            } else if (snowmanxxxxx == afi.P) {
               snowman = agx.a.s;
            } else if (snowmanxxxxx == afi.I) {
               snowman = agx.a.t;
            } else if (snowmanxxxxx == afi.aK) {
               snowman = agx.a.v;
            }
         }
      }

      return snowman.a(b, snowman);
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
         this.w = snowman;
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
