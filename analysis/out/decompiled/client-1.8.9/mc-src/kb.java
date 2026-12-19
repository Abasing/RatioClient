import com.mojang.authlib.GameProfile;
import java.io.PrintStream;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class kb {
   private static final PrintStream a = System.out;
   private static boolean b = false;
   private static final Logger c = LogManager.getLogger();

   public static boolean a() {
      return b;
   }

   static void b() {
      agg.N.a(zy.g, new ka() {
         @Override
         protected wv a(adm var1, cz var2) {
            wq ☃ = new wq(☃, ☃.a(), ☃.b(), ☃.c());
            ☃.a = 1;
            return ☃;
         }
      });
      agg.N.a(zy.aP, new ka() {
         @Override
         protected wv a(adm var1, cz var2) {
            return new wz(☃, ☃.a(), ☃.b(), ☃.c());
         }
      });
      agg.N.a(zy.aD, new ka() {
         @Override
         protected wv a(adm var1, cz var2) {
            return new wx(☃, ☃.a(), ☃.b(), ☃.c());
         }
      });
      agg.N.a(zy.bK, new ka() {
         @Override
         protected wv a(adm var1, cz var2) {
            return new xb(☃, ☃.a(), ☃.b(), ☃.c());
         }

         @Override
         protected float a() {
            return super.a() * 0.5F;
         }

         @Override
         protected float b() {
            return super.b() * 1.25F;
         }
      });
      agg.N.a(zy.bz, new cr() {
         private final cn b = new cn();

         @Override
         public zx a(ck var1, final zx var2) {
            return aai.f(☃.i()) ? (new ka() {
               @Override
               protected wv a(adm var1, cz var2x) {
                  return new xc(☃, ☃.a(), ☃.b(), ☃.c(), ☃.k());
               }

               @Override
               protected float a() {
                  return super.a() * 0.5F;
               }

               @Override
               protected float b() {
                  return super.b() * 1.25F;
               }
            }).a(☃, ☃) : this.b.a(☃, ☃);
         }
      });
      agg.N.a(zy.bJ, new cn() {
         @Override
         public zx b(ck var1, zx var2) {
            cq ☃ = agg.b(☃.f());
            double ☃x = ☃.a() + ☃.g();
            double ☃xx = ☃.d().o() + 0.2F;
            double ☃xxx = ☃.c() + ☃.i();
            pk ☃xxxx = aax.a(☃.i(), ☃.i(), ☃x, ☃xx, ☃xxx);
            if (☃xxxx instanceof pr && ☃.s()) {
               ((ps)☃xxxx).a(☃.q());
            }

            ☃.a(1);
            return ☃;
         }
      });
      agg.N.a(zy.cb, new cn() {
         @Override
         public zx b(ck var1, zx var2) {
            cq ☃ = agg.b(☃.f());
            double ☃x = ☃.a() + ☃.g();
            double ☃xx = ☃.d().o() + 0.2F;
            double ☃xxx = ☃.c() + ☃.i();
            wt ☃xxxx = new wt(☃.i(), ☃x, ☃xx, ☃xxx, ☃);
            ☃.i().d(☃xxxx);
            ☃.a(1);
            return ☃;
         }

         @Override
         protected void a(ck var1) {
            ☃.i().b(1002, ☃.d(), 0);
         }
      });
      agg.N.a(zy.bL, new cn() {
         @Override
         public zx b(ck var1, zx var2) {
            cq ☃ = agg.b(☃.f());
            cz ☃x = agg.a(☃);
            double ☃xx = ☃x.a() + ☃.g() * 0.3F;
            double ☃xxx = ☃x.b() + ☃.h() * 0.3F;
            double ☃xxxx = ☃x.c() + ☃.i() * 0.3F;
            adm ☃xxxxx = ☃.i();
            Random ☃xxxxxx = ☃xxxxx.s;
            double ☃xxxxxxx = ☃xxxxxx.nextGaussian() * 0.05 + ☃.g();
            double ☃xxxxxxxx = ☃xxxxxx.nextGaussian() * 0.05 + ☃.h();
            double ☃xxxxxxxxx = ☃xxxxxx.nextGaussian() * 0.05 + ☃.i();
            ☃xxxxx.d(new ww(☃xxxxx, ☃xx, ☃xxx, ☃xxxx, ☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx));
            ☃.a(1);
            return ☃;
         }

         @Override
         protected void a(ck var1) {
            ☃.i().b(1009, ☃.d(), 0);
         }
      });
      agg.N.a(zy.aE, new cn() {
         private final cn b = new cn();

         @Override
         public zx b(ck var1, zx var2) {
            cq ☃ = agg.b(☃.f());
            adm ☃x = ☃.i();
            double ☃xx = ☃.a() + ☃.g() * 1.125F;
            double ☃xxx = ☃.b() + ☃.h() * 1.125F;
            double ☃xxxx = ☃.c() + ☃.i() * 1.125F;
            cj ☃xxxxx = ☃.d().a(☃);
            arm ☃xxxxxx = ☃x.p(☃xxxxx).c().t();
            double ☃xxxxxxx;
            if (arm.h.equals(☃xxxxxx)) {
               ☃xxxxxxx = 1.0;
            } else {
               if (!arm.a.equals(☃xxxxxx) || !arm.h.equals(☃x.p(☃xxxxx.b()).c().t())) {
                  return this.b.a(☃, ☃);
               }

               ☃xxxxxxx = 0.0;
            }

            ux ☃xxxxxxxx = new ux(☃x, ☃xx, ☃xxx + ☃xxxxxxx, ☃xxxx);
            ☃x.d(☃xxxxxxxx);
            ☃.a(1);
            return ☃;
         }

         @Override
         protected void a(ck var1) {
            ☃.i().b(1000, ☃.d(), 0);
         }
      });
      cr ☃ = new cn() {
         private final cn b = new cn();

         @Override
         public zx b(ck var1, zx var2) {
            yv ☃ = (yv)☃.b();
            cj ☃x = ☃.d().a(agg.b(☃.f()));
            if (☃.a(☃.i(), ☃x)) {
               ☃.a(zy.aw);
               ☃.b = 1;
               return ☃;
            } else {
               return this.b.a(☃, ☃);
            }
         }
      };
      agg.N.a(zy.ay, ☃);
      agg.N.a(zy.ax, ☃);
      agg.N.a(zy.aw, new cn() {
         private final cn b = new cn();

         @Override
         public zx b(ck var1, zx var2) {
            adm ☃ = ☃.i();
            cj ☃x = ☃.d().a(agg.b(☃.f()));
            alz ☃xx = ☃.p(☃x);
            afh ☃xxx = ☃xx.c();
            arm ☃xxxx = ☃xxx.t();
            zw ☃xxxxx;
            if (arm.h.equals(☃xxxx) && ☃xxx instanceof ahv && ☃xx.b(ahv.b) == 0) {
               ☃xxxxx = zy.ax;
            } else {
               if (!arm.i.equals(☃xxxx) || !(☃xxx instanceof ahv) || ☃xx.b(ahv.b) != 0) {
                  return super.b(☃, ☃);
               }

               ☃xxxxx = zy.ay;
            }

            ☃.g(☃x);
            if (--☃.b == 0) {
               ☃.a(☃xxxxx);
               ☃.b = 1;
            } else if (☃.<alc>h().a(new zx(☃xxxxx)) < 0) {
               this.b.a(☃, new zx(☃xxxxx));
            }

            return ☃;
         }
      });
      agg.N.a(zy.d, new cn() {
         private boolean b = true;

         @Override
         protected zx b(ck var1, zx var2) {
            adm ☃ = ☃.i();
            cj ☃x = ☃.d().a(agg.b(☃.f()));
            if (☃.d(☃x)) {
               ☃.a(☃x, afi.ab.Q());
               if (☃.a(1, ☃.s)) {
                  ☃.b = 0;
               }
            } else if (☃.p(☃x).c() == afi.W) {
               afi.W.d(☃, ☃x, afi.W.Q().a(ake.a, true));
               ☃.g(☃x);
            } else {
               this.b = false;
            }

            return ☃;
         }

         @Override
         protected void a(ck var1) {
            if (this.b) {
               ☃.i().b(1000, ☃.d(), 0);
            } else {
               ☃.i().b(1001, ☃.d(), 0);
            }
         }
      });
      agg.N.a(zy.aW, new cn() {
         private boolean b = true;

         @Override
         protected zx b(ck var1, zx var2) {
            if (zd.a == zd.a(☃.i())) {
               adm ☃ = ☃.i();
               cj ☃x = ☃.d().a(agg.b(☃.f()));
               if (ze.a(☃, ☃, ☃x)) {
                  if (!☃.D) {
                     ☃.b(2005, ☃x, 0);
                  }
               } else {
                  this.b = false;
               }

               return ☃;
            } else {
               return super.b(☃, ☃);
            }
         }

         @Override
         protected void a(ck var1) {
            if (this.b) {
               ☃.i().b(1000, ☃.d(), 0);
            } else {
               ☃.i().b(1001, ☃.d(), 0);
            }
         }
      });
      agg.N.a(zw.a(afi.W), new cn() {
         @Override
         protected zx b(ck var1, zx var2) {
            adm ☃ = ☃.i();
            cj ☃x = ☃.d().a(agg.b(☃.f()));
            vj ☃xx = new vj(☃, ☃x.n() + 0.5, ☃x.o(), ☃x.p() + 0.5, null);
            ☃.d(☃xx);
            ☃.a(☃xx, "game.tnt.primed", 1.0F, 1.0F);
            ☃.b--;
            return ☃;
         }
      });
      agg.N.a(zy.bX, new cn() {
         private boolean b = true;

         @Override
         protected zx b(ck var1, zx var2) {
            adm ☃ = ☃.i();
            cq ☃x = agg.b(☃.f());
            cj ☃xx = ☃.d().a(☃x);
            ajm ☃xxx = afi.ce;
            if (!☃.d(☃xx) || !☃xxx.b(☃, ☃xx, ☃)) {
               this.b = false;
            } else if (!☃.D) {
               ☃.a(☃xx, ☃xxx.Q().a(ajm.a, cq.b), 3);
               akw ☃xxxx = ☃.s(☃xx);
               if (☃xxxx instanceof alo) {
                  if (☃.i() == 3) {
                     GameProfile ☃xxxxx = null;
                     if (☃.n()) {
                        dn ☃xxxxxx = ☃.o();
                        if (☃xxxxxx.b("SkullOwner", 10)) {
                           ☃xxxxx = dy.a(☃xxxxxx.m("SkullOwner"));
                        } else if (☃xxxxxx.b("SkullOwner", 8)) {
                           String ☃xxxxxxx = ☃xxxxxx.j("SkullOwner");
                           if (!nx.b(☃xxxxxxx)) {
                              ☃xxxxx = new GameProfile(null, ☃xxxxxxx);
                           }
                        }
                     }

                     ((alo)☃xxxx).a(☃xxxxx);
                  } else {
                     ((alo)☃xxxx).a(☃.i());
                  }

                  ((alo)☃xxxx).b(☃x.d().b() * 4);
                  afi.ce.a(☃, ☃xx, (alo)☃xxxx);
               }

               ☃.b--;
            }

            return ☃;
         }

         @Override
         protected void a(ck var1) {
            if (this.b) {
               ☃.i().b(1000, ☃.d(), 0);
            } else {
               ☃.i().b(1001, ☃.d(), 0);
            }
         }
      });
      agg.N.a(zw.a(afi.aU), new cn() {
         private boolean b = true;

         @Override
         protected zx b(ck var1, zx var2) {
            adm ☃ = ☃.i();
            cj ☃x = ☃.d().a(agg.b(☃.f()));
            aiv ☃xx = (aiv)afi.aU;
            if (☃.d(☃x) && ☃xx.e(☃, ☃x)) {
               if (!☃.D) {
                  ☃.a(☃x, ☃xx.Q(), 3);
               }

               ☃.b--;
            } else {
               this.b = false;
            }

            return ☃;
         }

         @Override
         protected void a(ck var1) {
            if (this.b) {
               ☃.i().b(1000, ☃.d(), 0);
            } else {
               ☃.i().b(1001, ☃.d(), 0);
            }
         }
      });
   }

   public static void c() {
      if (!b) {
         b = true;
         if (c.isDebugEnabled()) {
            d();
         }

         afh.S();
         agv.l();
         zw.t();
         na.a();
         b();
      }
   }

   private static void d() {
      System.setErr(new kg("STDERR", System.err));
      System.setOut(new kg("STDOUT", a));
   }

   public static void a(String var0) {
      a.println(☃);
   }
}
