import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;

public class bec {
   private static final jy b = new jy("textures/particle/particles.png");
   protected adm a;
   private List<beb>[][] c = new List[4][];
   private List<bep> d = Lists.newArrayList();
   private bmj e;
   private Random f = new Random();
   private Map<Integer, bed> g = Maps.newHashMap();

   public bec(adm var1, bmj var2) {
      this.a = snowman;
      this.e = snowman;

      for (int snowman = 0; snowman < 4; snowman++) {
         this.c[snowman] = new List[2];

         for (int snowmanx = 0; snowmanx < 2; snowmanx++) {
            this.c[snowman][snowmanx] = Lists.newArrayList();
         }
      }

      this.c();
   }

   private void c() {
      this.a(cy.a.c(), new bdp.a());
      this.a(cy.e.c(), new bdl.a());
      this.a(cy.f.c(), new bek.a());
      this.a(cy.g.c(), new beq.a());
      this.a(cy.N.c(), new ber.a());
      this.a(cy.h.c(), new bel.a());
      this.a(cy.i.c(), new bem.b());
      this.a(cy.j.c(), new bdm.b());
      this.a(cy.k.c(), new bdm.a());
      this.a(cy.l.c(), new beh.a());
      this.a(cy.m.c(), new bdx.a());
      this.a(cy.n.c(), new bej.d());
      this.a(cy.o.c(), new bej.b());
      this.a(cy.p.c(), new bej.c());
      this.a(cy.q.c(), new bej.a());
      this.a(cy.r.c(), new bej.e());
      this.a(cy.s.c(), new bdn.b());
      this.a(cy.t.c(), new bdn.a());
      this.a(cy.u.c(), new bdt.a());
      this.a(cy.v.c(), new bem.a());
      this.a(cy.w.c(), new bem.b());
      this.a(cy.x.c(), new bea.a());
      this.a(cy.y.c(), new bef.a());
      this.a(cy.z.c(), new bdo.a());
      this.a(cy.A.c(), new bdr.a());
      this.a(cy.B.c(), new bdy.a());
      this.a(cy.C.c(), new bds.a());
      this.a(cy.D.c(), new bee.a());
      this.a(cy.E.c(), new beg.a());
      this.a(cy.F.c(), new bdk.c());
      this.a(cy.G.c(), new bei.a());
      this.a(cy.H.c(), new bdk.b());
      this.a(cy.I.c(), new bdt.b());
      this.a(cy.J.c(), new bdj.a());
      this.a(cy.K.c(), new bdk.a());
      this.a(cy.L.c(), new beo.a());
      this.a(cy.M.c(), new ben.a());
      this.a(cy.c.c(), new bdv.a());
      this.a(cy.b.c(), new bdu.a());
      this.a(cy.d.c(), new bdq.d());
      this.a(cy.P.c(), new bdz.a());
   }

   public void a(int var1, bed var2) {
      this.g.put(snowman, snowman);
   }

   public void a(pk var1, cy var2) {
      this.d.add(new bep(this.a, snowman, snowman));
   }

   public beb a(int var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      bed snowman = this.g.get(snowman);
      if (snowman != null) {
         beb snowmanx = snowman.a(snowman, this.a, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         if (snowmanx != null) {
            this.a(snowmanx);
            return snowmanx;
         }
      }

      return null;
   }

   public void a(beb var1) {
      int snowman = snowman.a();
      int snowmanx = snowman.j() != 1.0F ? 0 : 1;
      if (this.c[snowman][snowmanx].size() >= 4000) {
         this.c[snowman][snowmanx].remove(0);
      }

      this.c[snowman][snowmanx].add(snowman);
   }

   public void a() {
      for (int snowman = 0; snowman < 4; snowman++) {
         this.a(snowman);
      }

      List<bep> snowman = Lists.newArrayList();

      for (bep snowmanx : this.d) {
         snowmanx.t_();
         if (snowmanx.I) {
            snowman.add(snowmanx);
         }
      }

      this.d.removeAll(snowman);
   }

   private void a(int var1) {
      for (int snowman = 0; snowman < 2; snowman++) {
         this.a(this.c[snowman][snowman]);
      }
   }

   private void a(List<beb> var1) {
      List<beb> snowman = Lists.newArrayList();

      for (int snowmanx = 0; snowmanx < snowman.size(); snowmanx++) {
         beb snowmanxx = snowman.get(snowmanx);
         this.d(snowmanxx);
         if (snowmanxx.I) {
            snowman.add(snowmanxx);
         }
      }

      snowman.removeAll(snowman);
   }

   private void d(final beb var1) {
      try {
         snowman.t_();
      } catch (Throwable var6) {
         b snowman = b.a(var6, "Ticking Particle");
         c snowmanx = snowman.a("Particle being ticked");
         final int snowmanxx = snowman.a();
         snowmanx.a("Particle", new Callable<String>() {
            public String a() throws Exception {
               return snowman.toString();
            }
         });
         snowmanx.a("Particle Type", new Callable<String>() {
            public String a() throws Exception {
               if (snowman == 0) {
                  return "MISC_TEXTURE";
               } else if (snowman == 1) {
                  return "TERRAIN_TEXTURE";
               } else {
                  return snowman == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + snowman;
               }
            }
         });
         throw new e(snowman);
      }
   }

   public void a(pk var1, float var2) {
      float snowman = auz.b();
      float snowmanx = auz.d();
      float snowmanxx = auz.e();
      float snowmanxxx = auz.f();
      float snowmanxxxx = auz.c();
      beb.aw = snowman.P + (snowman.s - snowman.P) * snowman;
      beb.ax = snowman.Q + (snowman.t - snowman.Q) * snowman;
      beb.ay = snowman.R + (snowman.u - snowman.R) * snowman;
      bfl.l();
      bfl.b(770, 771);
      bfl.a(516, 0.003921569F);

      for (final int snowmanxxxxx = 0; snowmanxxxxx < 3; snowmanxxxxx++) {
         for (int snowmanxxxxxx = 0; snowmanxxxxxx < 2; snowmanxxxxxx++) {
            if (!this.c[snowmanxxxxx][snowmanxxxxxx].isEmpty()) {
               switch (snowmanxxxxxx) {
                  case 0:
                     bfl.a(false);
                     break;
                  case 1:
                     bfl.a(true);
               }

               switch (snowmanxxxxx) {
                  case 0:
                  default:
                     this.e.a(b);
                     break;
                  case 1:
                     this.e.a(bmh.g);
               }

               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfx snowmanxxxxxxx = bfx.a();
               bfd snowmanxxxxxxxx = snowmanxxxxxxx.c();
               snowmanxxxxxxxx.a(7, bms.d);

               for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < this.c[snowmanxxxxx][snowmanxxxxxx].size(); snowmanxxxxxxxxx++) {
                  final beb snowmanxxxxxxxxxx = this.c[snowmanxxxxx][snowmanxxxxxx].get(snowmanxxxxxxxxx);

                  try {
                     snowmanxxxxxxxxxx.a(snowmanxxxxxxxx, snowman, snowman, snowman, snowmanxxxx, snowmanx, snowmanxx, snowmanxxx);
                  } catch (Throwable var18) {
                     b snowmanxxxxxxxxxxx = b.a(var18, "Rendering Particle");
                     c snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.a("Particle being rendered");
                     snowmanxxxxxxxxxxxx.a("Particle", new Callable<String>() {
                        public String a() throws Exception {
                           return snowman.toString();
                        }
                     });
                     snowmanxxxxxxxxxxxx.a("Particle Type", new Callable<String>() {
                        public String a() throws Exception {
                           if (snowman == 0) {
                              return "MISC_TEXTURE";
                           } else if (snowman == 1) {
                              return "TERRAIN_TEXTURE";
                           } else {
                              return snowman == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + snowman;
                           }
                        }
                     });
                     throw new e(snowmanxxxxxxxxxxx);
                  }
               }

               snowmanxxxxxxx.b();
            }
         }
      }

      bfl.a(true);
      bfl.k();
      bfl.a(516, 0.1F);
   }

   public void b(pk var1, float var2) {
      float snowman = (float) (Math.PI / 180.0);
      float snowmanx = ns.b(snowman.y * (float) (Math.PI / 180.0));
      float snowmanxx = ns.a(snowman.y * (float) (Math.PI / 180.0));
      float snowmanxxx = -snowmanxx * ns.a(snowman.z * (float) (Math.PI / 180.0));
      float snowmanxxxx = snowmanx * ns.a(snowman.z * (float) (Math.PI / 180.0));
      float snowmanxxxxx = ns.b(snowman.z * (float) (Math.PI / 180.0));

      for (int snowmanxxxxxx = 0; snowmanxxxxxx < 2; snowmanxxxxxx++) {
         List<beb> snowmanxxxxxxx = this.c[3][snowmanxxxxxx];
         if (!snowmanxxxxxxx.isEmpty()) {
            bfx snowmanxxxxxxxx = bfx.a();
            bfd snowmanxxxxxxxxx = snowmanxxxxxxxx.c();

            for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx < snowmanxxxxxxx.size(); snowmanxxxxxxxxxx++) {
               beb snowmanxxxxxxxxxxx = snowmanxxxxxxx.get(snowmanxxxxxxxxxx);
               snowmanxxxxxxxxxxx.a(snowmanxxxxxxxxx, snowman, snowman, snowmanx, snowmanxxxxx, snowmanxx, snowmanxxx, snowmanxxxx);
            }
         }
      }
   }

   public void a(adm var1) {
      this.a = snowman;

      for (int snowman = 0; snowman < 4; snowman++) {
         for (int snowmanx = 0; snowmanx < 2; snowmanx++) {
            this.c[snowman][snowmanx].clear();
         }
      }

      this.d.clear();
   }

   public void a(cj var1, alz var2) {
      if (snowman.c().t() != arm.a) {
         snowman = snowman.c().a(snowman, this.a, snowman);
         int snowman = 4;

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
               for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
                  double snowmanxxxx = snowman.n() + (snowmanx + 0.5) / snowman;
                  double snowmanxxxxx = snowman.o() + (snowmanxx + 0.5) / snowman;
                  double snowmanxxxxxx = snowman.p() + (snowmanxxx + 0.5) / snowman;
                  this.a(new beo(this.a, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxx - snowman.n() - 0.5, snowmanxxxxx - snowman.o() - 0.5, snowmanxxxxxx - snowman.p() - 0.5, snowman).a(snowman));
               }
            }
         }
      }
   }

   public void a(cj var1, cq var2) {
      alz snowman = this.a.p(snowman);
      afh snowmanx = snowman.c();
      if (snowmanx.b() != -1) {
         int snowmanxx = snowman.n();
         int snowmanxxx = snowman.o();
         int snowmanxxxx = snowman.p();
         float snowmanxxxxx = 0.1F;
         double snowmanxxxxxx = snowmanxx + this.f.nextDouble() * (snowmanx.C() - snowmanx.B() - snowmanxxxxx * 2.0F) + snowmanxxxxx + snowmanx.B();
         double snowmanxxxxxxx = snowmanxxx + this.f.nextDouble() * (snowmanx.E() - snowmanx.D() - snowmanxxxxx * 2.0F) + snowmanxxxxx + snowmanx.D();
         double snowmanxxxxxxxx = snowmanxxxx + this.f.nextDouble() * (snowmanx.G() - snowmanx.F() - snowmanxxxxx * 2.0F) + snowmanxxxxx + snowmanx.F();
         if (snowman == cq.a) {
            snowmanxxxxxxx = snowmanxxx + snowmanx.D() - snowmanxxxxx;
         }

         if (snowman == cq.b) {
            snowmanxxxxxxx = snowmanxxx + snowmanx.E() + snowmanxxxxx;
         }

         if (snowman == cq.c) {
            snowmanxxxxxxxx = snowmanxxxx + snowmanx.F() - snowmanxxxxx;
         }

         if (snowman == cq.d) {
            snowmanxxxxxxxx = snowmanxxxx + snowmanx.G() + snowmanxxxxx;
         }

         if (snowman == cq.e) {
            snowmanxxxxxx = snowmanxx + snowmanx.B() - snowmanxxxxx;
         }

         if (snowman == cq.f) {
            snowmanxxxxxx = snowmanxx + snowmanx.C() + snowmanxxxxx;
         }

         this.a(new beo(this.a, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 0.0, 0.0, 0.0, snowman).a(snowman).a(0.2F).h(0.6F));
      }
   }

   public void b(beb var1) {
      this.a(snowman, 1, 0);
   }

   public void c(beb var1) {
      this.a(snowman, 0, 1);
   }

   private void a(beb var1, int var2, int var3) {
      for (int snowman = 0; snowman < 4; snowman++) {
         if (this.c[snowman][snowman].contains(snowman)) {
            this.c[snowman][snowman].remove(snowman);
            this.c[snowman][snowman].add(snowman);
         }
      }
   }

   public String b() {
      int snowman = 0;

      for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < 2; snowmanxx++) {
            snowman += this.c[snowmanx][snowmanxx].size();
         }
      }

      return "" + snowman;
   }
}
