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
            wq snowman = new wq(snowman, snowman.a(), snowman.b(), snowman.c());
            snowman.a = 1;
            return snowman;
         }
      });
      agg.N.a(zy.aP, new ka() {
         @Override
         protected wv a(adm var1, cz var2) {
            return new wz(snowman, snowman.a(), snowman.b(), snowman.c());
         }
      });
      agg.N.a(zy.aD, new ka() {
         @Override
         protected wv a(adm var1, cz var2) {
            return new wx(snowman, snowman.a(), snowman.b(), snowman.c());
         }
      });
      agg.N.a(zy.bK, new ka() {
         @Override
         protected wv a(adm var1, cz var2) {
            return new xb(snowman, snowman.a(), snowman.b(), snowman.c());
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
            return aai.f(snowman.i()) ? (new ka() {
               @Override
               protected wv a(adm var1, cz var2x) {
                  return new xc(snowman, snowman.a(), snowman.b(), snowman.c(), snowman.k());
               }

               @Override
               protected float a() {
                  return super.a() * 0.5F;
               }

               @Override
               protected float b() {
                  return super.b() * 1.25F;
               }
            }).a(snowman, snowman) : this.b.a(snowman, snowman);
         }
      });
      agg.N.a(zy.bJ, new cn() {
         @Override
         public zx b(ck var1, zx var2) {
            cq snowman = agg.b(snowman.f());
            double snowmanx = snowman.a() + snowman.g();
            double snowmanxx = snowman.d().o() + 0.2F;
            double snowmanxxx = snowman.c() + snowman.i();
            pk snowmanxxxx = aax.a(snowman.i(), snowman.i(), snowmanx, snowmanxx, snowmanxxx);
            if (snowmanxxxx instanceof pr && snowman.s()) {
               ((ps)snowmanxxxx).a(snowman.q());
            }

            snowman.a(1);
            return snowman;
         }
      });
      agg.N.a(zy.cb, new cn() {
         @Override
         public zx b(ck var1, zx var2) {
            cq snowman = agg.b(snowman.f());
            double snowmanx = snowman.a() + snowman.g();
            double snowmanxx = snowman.d().o() + 0.2F;
            double snowmanxxx = snowman.c() + snowman.i();
            wt snowmanxxxx = new wt(snowman.i(), snowmanx, snowmanxx, snowmanxxx, snowman);
            snowman.i().d(snowmanxxxx);
            snowman.a(1);
            return snowman;
         }

         @Override
         protected void a(ck var1) {
            snowman.i().b(1002, snowman.d(), 0);
         }
      });
      agg.N.a(zy.bL, new cn() {
         @Override
         public zx b(ck var1, zx var2) {
            cq snowman = agg.b(snowman.f());
            cz snowmanx = agg.a(snowman);
            double snowmanxx = snowmanx.a() + snowman.g() * 0.3F;
            double snowmanxxx = snowmanx.b() + snowman.h() * 0.3F;
            double snowmanxxxx = snowmanx.c() + snowman.i() * 0.3F;
            adm snowmanxxxxx = snowman.i();
            Random snowmanxxxxxx = snowmanxxxxx.s;
            double snowmanxxxxxxx = snowmanxxxxxx.nextGaussian() * 0.05 + snowman.g();
            double snowmanxxxxxxxx = snowmanxxxxxx.nextGaussian() * 0.05 + snowman.h();
            double snowmanxxxxxxxxx = snowmanxxxxxx.nextGaussian() * 0.05 + snowman.i();
            snowmanxxxxx.d(new ww(snowmanxxxxx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx));
            snowman.a(1);
            return snowman;
         }

         @Override
         protected void a(ck var1) {
            snowman.i().b(1009, snowman.d(), 0);
         }
      });
      agg.N.a(zy.aE, new cn() {
         private final cn b = new cn();

         @Override
         public zx b(ck var1, zx var2) {
            cq snowman = agg.b(snowman.f());
            adm snowmanx = snowman.i();
            double snowmanxx = snowman.a() + snowman.g() * 1.125F;
            double snowmanxxx = snowman.b() + snowman.h() * 1.125F;
            double snowmanxxxx = snowman.c() + snowman.i() * 1.125F;
            cj snowmanxxxxx = snowman.d().a(snowman);
            arm snowmanxxxxxx = snowmanx.p(snowmanxxxxx).c().t();
            double snowmanxxxxxxx;
            if (arm.h.equals(snowmanxxxxxx)) {
               snowmanxxxxxxx = 1.0;
            } else {
               if (!arm.a.equals(snowmanxxxxxx) || !arm.h.equals(snowmanx.p(snowmanxxxxx.b()).c().t())) {
                  return this.b.a(snowman, snowman);
               }

               snowmanxxxxxxx = 0.0;
            }

            ux snowmanxxxxxxxx = new ux(snowmanx, snowmanxx, snowmanxxx + snowmanxxxxxxx, snowmanxxxx);
            snowmanx.d(snowmanxxxxxxxx);
            snowman.a(1);
            return snowman;
         }

         @Override
         protected void a(ck var1) {
            snowman.i().b(1000, snowman.d(), 0);
         }
      });
      cr snowman = new cn() {
         private final cn b = new cn();

         @Override
         public zx b(ck var1, zx var2) {
            yv snowman = (yv)snowman.b();
            cj snowmanx = snowman.d().a(agg.b(snowman.f()));
            if (snowman.a(snowman.i(), snowmanx)) {
               snowman.a(zy.aw);
               snowman.b = 1;
               return snowman;
            } else {
               return this.b.a(snowman, snowman);
            }
         }
      };
      agg.N.a(zy.ay, snowman);
      agg.N.a(zy.ax, snowman);
      agg.N.a(zy.aw, new cn() {
         private final cn b = new cn();

         @Override
         public zx b(ck var1, zx var2) {
            adm snowman = snowman.i();
            cj snowmanx = snowman.d().a(agg.b(snowman.f()));
            alz snowmanxx = snowman.p(snowmanx);
            afh snowmanxxx = snowmanxx.c();
            arm snowmanxxxx = snowmanxxx.t();
            zw snowmanxxxxx;
            if (arm.h.equals(snowmanxxxx) && snowmanxxx instanceof ahv && snowmanxx.b(ahv.b) == 0) {
               snowmanxxxxx = zy.ax;
            } else {
               if (!arm.i.equals(snowmanxxxx) || !(snowmanxxx instanceof ahv) || snowmanxx.b(ahv.b) != 0) {
                  return super.b(snowman, snowman);
               }

               snowmanxxxxx = zy.ay;
            }

            snowman.g(snowmanx);
            if (--snowman.b == 0) {
               snowman.a(snowmanxxxxx);
               snowman.b = 1;
            } else if (snowman.<alc>h().a(new zx(snowmanxxxxx)) < 0) {
               this.b.a(snowman, new zx(snowmanxxxxx));
            }

            return snowman;
         }
      });
      agg.N.a(zy.d, new cn() {
         private boolean b = true;

         @Override
         protected zx b(ck var1, zx var2) {
            adm snowman = snowman.i();
            cj snowmanx = snowman.d().a(agg.b(snowman.f()));
            if (snowman.d(snowmanx)) {
               snowman.a(snowmanx, afi.ab.Q());
               if (snowman.a(1, snowman.s)) {
                  snowman.b = 0;
               }
            } else if (snowman.p(snowmanx).c() == afi.W) {
               afi.W.d(snowman, snowmanx, afi.W.Q().a(ake.a, true));
               snowman.g(snowmanx);
            } else {
               this.b = false;
            }

            return snowman;
         }

         @Override
         protected void a(ck var1) {
            if (this.b) {
               snowman.i().b(1000, snowman.d(), 0);
            } else {
               snowman.i().b(1001, snowman.d(), 0);
            }
         }
      });
      agg.N.a(zy.aW, new cn() {
         private boolean b = true;

         @Override
         protected zx b(ck var1, zx var2) {
            if (zd.a == zd.a(snowman.i())) {
               adm snowman = snowman.i();
               cj snowmanx = snowman.d().a(agg.b(snowman.f()));
               if (ze.a(snowman, snowman, snowmanx)) {
                  if (!snowman.D) {
                     snowman.b(2005, snowmanx, 0);
                  }
               } else {
                  this.b = false;
               }

               return snowman;
            } else {
               return super.b(snowman, snowman);
            }
         }

         @Override
         protected void a(ck var1) {
            if (this.b) {
               snowman.i().b(1000, snowman.d(), 0);
            } else {
               snowman.i().b(1001, snowman.d(), 0);
            }
         }
      });
      agg.N.a(zw.a(afi.W), new cn() {
         @Override
         protected zx b(ck var1, zx var2) {
            adm snowman = snowman.i();
            cj snowmanx = snowman.d().a(agg.b(snowman.f()));
            vj snowmanxx = new vj(snowman, snowmanx.n() + 0.5, snowmanx.o(), snowmanx.p() + 0.5, null);
            snowman.d(snowmanxx);
            snowman.a(snowmanxx, "game.tnt.primed", 1.0F, 1.0F);
            snowman.b--;
            return snowman;
         }
      });
      agg.N.a(zy.bX, new cn() {
         private boolean b = true;

         @Override
         protected zx b(ck var1, zx var2) {
            adm snowman = snowman.i();
            cq snowmanx = agg.b(snowman.f());
            cj snowmanxx = snowman.d().a(snowmanx);
            ajm snowmanxxx = afi.ce;
            if (!snowman.d(snowmanxx) || !snowmanxxx.b(snowman, snowmanxx, snowman)) {
               this.b = false;
            } else if (!snowman.D) {
               snowman.a(snowmanxx, snowmanxxx.Q().a(ajm.a, cq.b), 3);
               akw snowmanxxxx = snowman.s(snowmanxx);
               if (snowmanxxxx instanceof alo) {
                  if (snowman.i() == 3) {
                     GameProfile snowmanxxxxx = null;
                     if (snowman.n()) {
                        dn snowmanxxxxxx = snowman.o();
                        if (snowmanxxxxxx.b("SkullOwner", 10)) {
                           snowmanxxxxx = dy.a(snowmanxxxxxx.m("SkullOwner"));
                        } else if (snowmanxxxxxx.b("SkullOwner", 8)) {
                           String snowmanxxxxxxx = snowmanxxxxxx.j("SkullOwner");
                           if (!nx.b(snowmanxxxxxxx)) {
                              snowmanxxxxx = new GameProfile(null, snowmanxxxxxxx);
                           }
                        }
                     }

                     ((alo)snowmanxxxx).a(snowmanxxxxx);
                  } else {
                     ((alo)snowmanxxxx).a(snowman.i());
                  }

                  ((alo)snowmanxxxx).b(snowmanx.d().b() * 4);
                  afi.ce.a(snowman, snowmanxx, (alo)snowmanxxxx);
               }

               snowman.b--;
            }

            return snowman;
         }

         @Override
         protected void a(ck var1) {
            if (this.b) {
               snowman.i().b(1000, snowman.d(), 0);
            } else {
               snowman.i().b(1001, snowman.d(), 0);
            }
         }
      });
      agg.N.a(zw.a(afi.aU), new cn() {
         private boolean b = true;

         @Override
         protected zx b(ck var1, zx var2) {
            adm snowman = snowman.i();
            cj snowmanx = snowman.d().a(agg.b(snowman.f()));
            aiv snowmanxx = (aiv)afi.aU;
            if (snowman.d(snowmanx) && snowmanxx.e(snowman, snowmanx)) {
               if (!snowman.D) {
                  snowman.a(snowmanx, snowmanxx.Q(), 3);
               }

               snowman.b--;
            } else {
               this.b = false;
            }

            return snowman;
         }

         @Override
         protected void a(ck var1) {
            if (this.b) {
               snowman.i().b(1000, snowman.d(), 0);
            } else {
               snowman.i().b(1001, snowman.d(), 0);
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
      a.println(snowman);
   }
}
