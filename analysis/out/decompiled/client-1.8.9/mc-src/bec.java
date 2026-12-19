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
      this.a = ☃;
      this.e = ☃;

      for (int ☃ = 0; ☃ < 4; ☃++) {
         this.c[☃] = new List[2];

         for (int ☃x = 0; ☃x < 2; ☃x++) {
            this.c[☃][☃x] = Lists.newArrayList();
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
      this.g.put(☃, ☃);
   }

   public void a(pk var1, cy var2) {
      this.d.add(new bep(this.a, ☃, ☃));
   }

   public beb a(int var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      bed ☃ = this.g.get(☃);
      if (☃ != null) {
         beb ☃x = ☃.a(☃, this.a, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
         if (☃x != null) {
            this.a(☃x);
            return ☃x;
         }
      }

      return null;
   }

   public void a(beb var1) {
      int ☃ = ☃.a();
      int ☃x = ☃.j() != 1.0F ? 0 : 1;
      if (this.c[☃][☃x].size() >= 4000) {
         this.c[☃][☃x].remove(0);
      }

      this.c[☃][☃x].add(☃);
   }

   public void a() {
      for (int ☃ = 0; ☃ < 4; ☃++) {
         this.a(☃);
      }

      List<bep> ☃ = Lists.newArrayList();

      for (bep ☃x : this.d) {
         ☃x.t_();
         if (☃x.I) {
            ☃.add(☃x);
         }
      }

      this.d.removeAll(☃);
   }

   private void a(int var1) {
      for (int ☃ = 0; ☃ < 2; ☃++) {
         this.a(this.c[☃][☃]);
      }
   }

   private void a(List<beb> var1) {
      List<beb> ☃ = Lists.newArrayList();

      for (int ☃x = 0; ☃x < ☃.size(); ☃x++) {
         beb ☃xx = ☃.get(☃x);
         this.d(☃xx);
         if (☃xx.I) {
            ☃.add(☃xx);
         }
      }

      ☃.removeAll(☃);
   }

   private void d(final beb var1) {
      try {
         ☃.t_();
      } catch (Throwable var6) {
         b ☃ = b.a(var6, "Ticking Particle");
         c ☃x = ☃.a("Particle being ticked");
         final int ☃xx = ☃.a();
         ☃x.a("Particle", new Callable<String>() {
            public String a() throws Exception {
               return ☃.toString();
            }
         });
         ☃x.a("Particle Type", new Callable<String>() {
            public String a() throws Exception {
               if (☃ == 0) {
                  return "MISC_TEXTURE";
               } else if (☃ == 1) {
                  return "TERRAIN_TEXTURE";
               } else {
                  return ☃ == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + ☃;
               }
            }
         });
         throw new e(☃);
      }
   }

   public void a(pk var1, float var2) {
      float ☃ = auz.b();
      float ☃x = auz.d();
      float ☃xx = auz.e();
      float ☃xxx = auz.f();
      float ☃xxxx = auz.c();
      beb.aw = ☃.P + (☃.s - ☃.P) * ☃;
      beb.ax = ☃.Q + (☃.t - ☃.Q) * ☃;
      beb.ay = ☃.R + (☃.u - ☃.R) * ☃;
      bfl.l();
      bfl.b(770, 771);
      bfl.a(516, 0.003921569F);

      for (final int ☃xxxxx = 0; ☃xxxxx < 3; ☃xxxxx++) {
         for (int ☃xxxxxx = 0; ☃xxxxxx < 2; ☃xxxxxx++) {
            if (!this.c[☃xxxxx][☃xxxxxx].isEmpty()) {
               switch (☃xxxxxx) {
                  case 0:
                     bfl.a(false);
                     break;
                  case 1:
                     bfl.a(true);
               }

               switch (☃xxxxx) {
                  case 0:
                  default:
                     this.e.a(b);
                     break;
                  case 1:
                     this.e.a(bmh.g);
               }

               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfx ☃xxxxxxx = bfx.a();
               bfd ☃xxxxxxxx = ☃xxxxxxx.c();
               ☃xxxxxxxx.a(7, bms.d);

               for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < this.c[☃xxxxx][☃xxxxxx].size(); ☃xxxxxxxxx++) {
                  final beb ☃xxxxxxxxxx = this.c[☃xxxxx][☃xxxxxx].get(☃xxxxxxxxx);

                  try {
                     ☃xxxxxxxxxx.a(☃xxxxxxxx, ☃, ☃, ☃, ☃xxxx, ☃x, ☃xx, ☃xxx);
                  } catch (Throwable var18) {
                     b ☃xxxxxxxxxxx = b.a(var18, "Rendering Particle");
                     c ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.a("Particle being rendered");
                     ☃xxxxxxxxxxxx.a("Particle", new Callable<String>() {
                        public String a() throws Exception {
                           return ☃.toString();
                        }
                     });
                     ☃xxxxxxxxxxxx.a("Particle Type", new Callable<String>() {
                        public String a() throws Exception {
                           if (☃ == 0) {
                              return "MISC_TEXTURE";
                           } else if (☃ == 1) {
                              return "TERRAIN_TEXTURE";
                           } else {
                              return ☃ == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + ☃;
                           }
                        }
                     });
                     throw new e(☃xxxxxxxxxxx);
                  }
               }

               ☃xxxxxxx.b();
            }
         }
      }

      bfl.a(true);
      bfl.k();
      bfl.a(516, 0.1F);
   }

   public void b(pk var1, float var2) {
      float ☃ = (float) (Math.PI / 180.0);
      float ☃x = ns.b(☃.y * (float) (Math.PI / 180.0));
      float ☃xx = ns.a(☃.y * (float) (Math.PI / 180.0));
      float ☃xxx = -☃xx * ns.a(☃.z * (float) (Math.PI / 180.0));
      float ☃xxxx = ☃x * ns.a(☃.z * (float) (Math.PI / 180.0));
      float ☃xxxxx = ns.b(☃.z * (float) (Math.PI / 180.0));

      for (int ☃xxxxxx = 0; ☃xxxxxx < 2; ☃xxxxxx++) {
         List<beb> ☃xxxxxxx = this.c[3][☃xxxxxx];
         if (!☃xxxxxxx.isEmpty()) {
            bfx ☃xxxxxxxx = bfx.a();
            bfd ☃xxxxxxxxx = ☃xxxxxxxx.c();

            for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx < ☃xxxxxxx.size(); ☃xxxxxxxxxx++) {
               beb ☃xxxxxxxxxxx = ☃xxxxxxx.get(☃xxxxxxxxxx);
               ☃xxxxxxxxxxx.a(☃xxxxxxxxx, ☃, ☃, ☃x, ☃xxxxx, ☃xx, ☃xxx, ☃xxxx);
            }
         }
      }
   }

   public void a(adm var1) {
      this.a = ☃;

      for (int ☃ = 0; ☃ < 4; ☃++) {
         for (int ☃x = 0; ☃x < 2; ☃x++) {
            this.c[☃][☃x].clear();
         }
      }

      this.d.clear();
   }

   public void a(cj var1, alz var2) {
      if (☃.c().t() != arm.a) {
         ☃ = ☃.c().a(☃, this.a, ☃);
         int ☃ = 4;

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
               for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
                  double ☃xxxx = ☃.n() + (☃x + 0.5) / ☃;
                  double ☃xxxxx = ☃.o() + (☃xx + 0.5) / ☃;
                  double ☃xxxxxx = ☃.p() + (☃xxx + 0.5) / ☃;
                  this.a(new beo(this.a, ☃xxxx, ☃xxxxx, ☃xxxxxx, ☃xxxx - ☃.n() - 0.5, ☃xxxxx - ☃.o() - 0.5, ☃xxxxxx - ☃.p() - 0.5, ☃).a(☃));
               }
            }
         }
      }
   }

   public void a(cj var1, cq var2) {
      alz ☃ = this.a.p(☃);
      afh ☃x = ☃.c();
      if (☃x.b() != -1) {
         int ☃xx = ☃.n();
         int ☃xxx = ☃.o();
         int ☃xxxx = ☃.p();
         float ☃xxxxx = 0.1F;
         double ☃xxxxxx = ☃xx + this.f.nextDouble() * (☃x.C() - ☃x.B() - ☃xxxxx * 2.0F) + ☃xxxxx + ☃x.B();
         double ☃xxxxxxx = ☃xxx + this.f.nextDouble() * (☃x.E() - ☃x.D() - ☃xxxxx * 2.0F) + ☃xxxxx + ☃x.D();
         double ☃xxxxxxxx = ☃xxxx + this.f.nextDouble() * (☃x.G() - ☃x.F() - ☃xxxxx * 2.0F) + ☃xxxxx + ☃x.F();
         if (☃ == cq.a) {
            ☃xxxxxxx = ☃xxx + ☃x.D() - ☃xxxxx;
         }

         if (☃ == cq.b) {
            ☃xxxxxxx = ☃xxx + ☃x.E() + ☃xxxxx;
         }

         if (☃ == cq.c) {
            ☃xxxxxxxx = ☃xxxx + ☃x.F() - ☃xxxxx;
         }

         if (☃ == cq.d) {
            ☃xxxxxxxx = ☃xxxx + ☃x.G() + ☃xxxxx;
         }

         if (☃ == cq.e) {
            ☃xxxxxx = ☃xx + ☃x.B() - ☃xxxxx;
         }

         if (☃ == cq.f) {
            ☃xxxxxx = ☃xx + ☃x.C() + ☃xxxxx;
         }

         this.a(new beo(this.a, ☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 0.0, 0.0, 0.0, ☃).a(☃).a(0.2F).h(0.6F));
      }
   }

   public void b(beb var1) {
      this.a(☃, 1, 0);
   }

   public void c(beb var1) {
      this.a(☃, 0, 1);
   }

   private void a(beb var1, int var2, int var3) {
      for (int ☃ = 0; ☃ < 4; ☃++) {
         if (this.c[☃][☃].contains(☃)) {
            this.c[☃][☃].remove(☃);
            this.c[☃][☃].add(☃);
         }
      }
   }

   public String b() {
      int ☃ = 0;

      for (int ☃x = 0; ☃x < 4; ☃x++) {
         for (int ☃xx = 0; ☃xx < 2; ☃xx++) {
            ☃ += this.c[☃x][☃xx].size();
         }
      }

      return "" + ☃;
   }
}
