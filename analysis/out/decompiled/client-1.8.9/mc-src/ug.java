import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

public class ug extends ps implements uc, ud, vq {
   public double a;
   public double b;
   public double c;
   public double[][] bk = new double[64][3];
   public int bl = -1;
   public ue[] bm;
   public ue bn;
   public ue bo;
   public ue bp;
   public ue bq;
   public ue br;
   public ue bs;
   public ue bt;
   public float bu;
   public float bv;
   public boolean bw;
   public boolean bx;
   private pk bA;
   public int by;
   public uf bz;

   public ug(adm var1) {
      super(☃);
      this.bm = new ue[]{
         this.bn = new ue(this, "head", 6.0F, 6.0F),
         this.bo = new ue(this, "body", 8.0F, 8.0F),
         this.bp = new ue(this, "tail", 4.0F, 4.0F),
         this.bq = new ue(this, "tail", 4.0F, 4.0F),
         this.br = new ue(this, "tail", 4.0F, 4.0F),
         this.bs = new ue(this, "wing", 4.0F, 4.0F),
         this.bt = new ue(this, "wing", 4.0F, 4.0F)
      };
      this.i(this.bu());
      this.a(16.0F, 8.0F);
      this.T = true;
      this.ab = true;
      this.b = 100.0;
      this.ah = true;
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(200.0);
   }

   @Override
   protected void h() {
      super.h();
   }

   public double[] b(int var1, float var2) {
      if (this.bn() <= 0.0F) {
         ☃ = 0.0F;
      }

      ☃ = 1.0F - ☃;
      int ☃ = this.bl - ☃ * 1 & 63;
      int ☃x = this.bl - ☃ * 1 - 1 & 63;
      double[] ☃xx = new double[3];
      double ☃xxx = this.bk[☃][0];
      double ☃xxxx = ns.g(this.bk[☃x][0] - ☃xxx);
      ☃xx[0] = ☃xxx + ☃xxxx * ☃;
      ☃xxx = this.bk[☃][1];
      ☃xxxx = this.bk[☃x][1] - ☃xxx;
      ☃xx[1] = ☃xxx + ☃xxxx * ☃;
      ☃xx[2] = this.bk[☃][2] + (this.bk[☃x][2] - this.bk[☃][2]) * ☃;
      return ☃xx;
   }

   @Override
   public void m() {
      if (this.o.D) {
         float ☃ = ns.b(this.bv * (float) Math.PI * 2.0F);
         float ☃x = ns.b(this.bu * (float) Math.PI * 2.0F);
         if (☃x <= -0.3F && ☃ >= -0.3F && !this.R()) {
            this.o.a(this.s, this.t, this.u, "mob.enderdragon.wings", 5.0F, 0.8F + this.V.nextFloat() * 0.3F, false);
         }
      }

      this.bu = this.bv;
      if (this.bn() <= 0.0F) {
         float ☃ = (this.V.nextFloat() - 0.5F) * 8.0F;
         float ☃x = (this.V.nextFloat() - 0.5F) * 4.0F;
         float ☃xx = (this.V.nextFloat() - 0.5F) * 8.0F;
         this.o.a(cy.b, this.s + ☃, this.t + 2.0 + ☃x, this.u + ☃xx, 0.0, 0.0, 0.0);
      } else {
         this.n();
         float ☃ = 0.2F / (ns.a(this.v * this.v + this.x * this.x) * 10.0F + 1.0F);
         ☃ *= (float)Math.pow(2.0, this.w);
         if (this.bx) {
            this.bv += ☃ * 0.5F;
         } else {
            this.bv += ☃;
         }

         this.y = ns.g(this.y);
         if (this.ce()) {
            this.bv = 0.5F;
         } else {
            if (this.bl < 0) {
               for (int ☃x = 0; ☃x < this.bk.length; ☃x++) {
                  this.bk[☃x][0] = this.y;
                  this.bk[☃x][1] = this.t;
               }
            }

            if (++this.bl == this.bk.length) {
               this.bl = 0;
            }

            this.bk[this.bl][0] = this.y;
            this.bk[this.bl][1] = this.t;
            if (this.o.D) {
               if (this.bc > 0) {
                  double ☃x = this.s + (this.bd - this.s) / this.bc;
                  double ☃xx = this.t + (this.be - this.t) / this.bc;
                  double ☃xxx = this.u + (this.bf - this.u) / this.bc;
                  double ☃xxxx = ns.g(this.bg - this.y);
                  this.y = (float)(this.y + ☃xxxx / this.bc);
                  this.z = (float)(this.z + (this.bh - this.z) / this.bc);
                  this.bc--;
                  this.b(☃x, ☃xx, ☃xxx);
                  this.b(this.y, this.z);
               }
            } else {
               double ☃x = this.a - this.s;
               double ☃xx = this.b - this.t;
               double ☃xxx = this.c - this.u;
               double ☃xxxx = ☃x * ☃x + ☃xx * ☃xx + ☃xxx * ☃xxx;
               if (this.bA != null) {
                  this.a = this.bA.s;
                  this.c = this.bA.u;
                  double ☃xxxxx = this.a - this.s;
                  double ☃xxxxxx = this.c - this.u;
                  double ☃xxxxxxx = Math.sqrt(☃xxxxx * ☃xxxxx + ☃xxxxxx * ☃xxxxxx);
                  double ☃xxxxxxxx = 0.4F + ☃xxxxxxx / 80.0 - 1.0;
                  if (☃xxxxxxxx > 10.0) {
                     ☃xxxxxxxx = 10.0;
                  }

                  this.b = this.bA.aR().b + ☃xxxxxxxx;
               } else {
                  this.a = this.a + this.V.nextGaussian() * 2.0;
                  this.c = this.c + this.V.nextGaussian() * 2.0;
               }

               if (this.bw || ☃xxxx < 100.0 || ☃xxxx > 22500.0 || this.D || this.E) {
                  this.cf();
               }

               ☃xx /= ns.a(☃x * ☃x + ☃xxx * ☃xxx);
               float ☃xxxxx = 0.6F;
               ☃xx = ns.a(☃xx, (double)(-☃xxxxx), (double)☃xxxxx);
               this.w += ☃xx * 0.1F;
               this.y = ns.g(this.y);
               double ☃xxxxxx = 180.0 - ns.b(☃x, ☃xxx) * 180.0 / (float) Math.PI;
               double ☃xxxxxxx = ns.g(☃xxxxxx - this.y);
               if (☃xxxxxxx > 50.0) {
                  ☃xxxxxxx = 50.0;
               }

               if (☃xxxxxxx < -50.0) {
                  ☃xxxxxxx = -50.0;
               }

               aui ☃xxxxxxxx = new aui(this.a - this.s, this.b - this.t, this.c - this.u).a();
               double ☃xxxxxxxxx = -ns.b(this.y * (float) Math.PI / 180.0F);
               aui ☃xxxxxxxxxx = new aui(ns.a(this.y * (float) Math.PI / 180.0F), this.w, ☃xxxxxxxxx).a();
               float ☃xxxxxxxxxxx = ((float)☃xxxxxxxxxx.b(☃xxxxxxxx) + 0.5F) / 1.5F;
               if (☃xxxxxxxxxxx < 0.0F) {
                  ☃xxxxxxxxxxx = 0.0F;
               }

               this.bb *= 0.8F;
               float ☃xxxxxxxxxxxx = ns.a(this.v * this.v + this.x * this.x) * 1.0F + 1.0F;
               double ☃xxxxxxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x) * 1.0 + 1.0;
               if (☃xxxxxxxxxxxxx > 40.0) {
                  ☃xxxxxxxxxxxxx = 40.0;
               }

               this.bb = (float)(this.bb + ☃xxxxxxx * (0.7F / ☃xxxxxxxxxxxxx / ☃xxxxxxxxxxxx));
               this.y = this.y + this.bb * 0.1F;
               float ☃xxxxxxxxxxxxxx = (float)(2.0 / (☃xxxxxxxxxxxxx + 1.0));
               float ☃xxxxxxxxxxxxxxx = 0.06F;
               this.a(0.0F, -1.0F, ☃xxxxxxxxxxxxxxx * (☃xxxxxxxxxxx * ☃xxxxxxxxxxxxxx + (1.0F - ☃xxxxxxxxxxxxxx)));
               if (this.bx) {
                  this.d(this.v * 0.8F, this.w * 0.8F, this.x * 0.8F);
               } else {
                  this.d(this.v, this.w, this.x);
               }

               aui ☃xxxxxxxxxxxxxxxx = new aui(this.v, this.w, this.x).a();
               float ☃xxxxxxxxxxxxxxxxx = ((float)☃xxxxxxxxxxxxxxxx.b(☃xxxxxxxxxx) + 1.0F) / 2.0F;
               ☃xxxxxxxxxxxxxxxxx = 0.8F + 0.15F * ☃xxxxxxxxxxxxxxxxx;
               this.v *= ☃xxxxxxxxxxxxxxxxx;
               this.x *= ☃xxxxxxxxxxxxxxxxx;
               this.w *= 0.91F;
            }

            this.aI = this.y;
            this.bn.J = this.bn.K = 3.0F;
            this.bp.J = this.bp.K = 2.0F;
            this.bq.J = this.bq.K = 2.0F;
            this.br.J = this.br.K = 2.0F;
            this.bo.K = 3.0F;
            this.bo.J = 5.0F;
            this.bs.K = 2.0F;
            this.bs.J = 4.0F;
            this.bt.K = 3.0F;
            this.bt.J = 4.0F;
            float ☃xxxxxxxxxxxxxx = (float)(this.b(5, 1.0F)[1] - this.b(10, 1.0F)[1]) * 10.0F / 180.0F * (float) Math.PI;
            float ☃xxxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxxxx);
            float ☃xxxxxxxxxxxxxxxx = -ns.a(☃xxxxxxxxxxxxxx);
            float ☃xxxxxxxxxxxxxxxxx = this.y * (float) Math.PI / 180.0F;
            float ☃xxxxxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxxxxx);
            float ☃xxxxxxxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxxxxxxx);
            this.bo.t_();
            this.bo.b(this.s + ☃xxxxxxxxxxxxxxxxxx * 0.5F, this.t, this.u - ☃xxxxxxxxxxxxxxxxxxx * 0.5F, 0.0F, 0.0F);
            this.bs.t_();
            this.bs.b(this.s + ☃xxxxxxxxxxxxxxxxxxx * 4.5F, this.t + 2.0, this.u + ☃xxxxxxxxxxxxxxxxxx * 4.5F, 0.0F, 0.0F);
            this.bt.t_();
            this.bt.b(this.s - ☃xxxxxxxxxxxxxxxxxxx * 4.5F, this.t + 2.0, this.u - ☃xxxxxxxxxxxxxxxxxx * 4.5F, 0.0F, 0.0F);
            if (!this.o.D && this.au == 0) {
               this.a(this.o.b(this, this.bs.aR().b(4.0, 2.0, 4.0).c(0.0, -2.0, 0.0)));
               this.a(this.o.b(this, this.bt.aR().b(4.0, 2.0, 4.0).c(0.0, -2.0, 0.0)));
               this.b(this.o.b(this, this.bn.aR().b(1.0, 1.0, 1.0)));
            }

            double[] ☃xxxxxxxxxxxxxxxxxxxx = this.b(5, 1.0F);
            double[] ☃xxxxxxxxxxxxxxxxxxxxx = this.b(0, 1.0F);
            float ☃xxxxxxxxxxxxxxxxxxxxxx = ns.a(this.y * (float) Math.PI / 180.0F - this.bb * 0.01F);
            float ☃xxxxxxxxxxxxxxxxxxxxxxx = ns.b(this.y * (float) Math.PI / 180.0F - this.bb * 0.01F);
            this.bn.t_();
            this.bn
               .b(
                  this.s + ☃xxxxxxxxxxxxxxxxxxxxxx * 5.5F * ☃xxxxxxxxxxxxxxx,
                  this.t + (☃xxxxxxxxxxxxxxxxxxxxx[1] - ☃xxxxxxxxxxxxxxxxxxxx[1]) * 1.0 + ☃xxxxxxxxxxxxxxxx * 5.5F,
                  this.u - ☃xxxxxxxxxxxxxxxxxxxxxxx * 5.5F * ☃xxxxxxxxxxxxxxx,
                  0.0F,
                  0.0F
               );

            for (int ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxx < 3; ☃xxxxxxxxxxxxxxxxxxxxxxxx++) {
               ue ☃xxxxxxxxxxxxxxxxxxxxxxxxx = null;
               if (☃xxxxxxxxxxxxxxxxxxxxxxxx == 0) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxx = this.bp;
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxxxx == 1) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxx = this.bq;
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxxxx == 2) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxx = this.br;
               }

               double[] ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = this.b(12 + ☃xxxxxxxxxxxxxxxxxxxxxxxx * 2, 1.0F);
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = this.y * (float) Math.PI / 180.0F
                  + this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxx[0] - ☃xxxxxxxxxxxxxxxxxxxx[0]) * (float) Math.PI / 180.0F * 1.0F;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxx);
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxx);
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1.5F;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxxx + 1) * 2.0F;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx.t_();
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx.b(
                  this.s
                     - (☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        * ☃xxxxxxxxxxxxxxx,
                  this.t
                     + (☃xxxxxxxxxxxxxxxxxxxxxxxxxx[1] - ☃xxxxxxxxxxxxxxxxxxxx[1]) * 1.0
                     - (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * ☃xxxxxxxxxxxxxxxx
                     + 1.5,
                  this.u
                     + (☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        * ☃xxxxxxxxxxxxxxx,
                  0.0F,
                  0.0F
               );
            }

            if (!this.o.D) {
               this.bx = this.b(this.bn.aR()) | this.b(this.bo.aR());
            }
         }
      }
   }

   private void n() {
      if (this.bz != null) {
         if (this.bz.I) {
            if (!this.o.D) {
               this.a(this.bn, ow.a(null), 10.0F);
            }

            this.bz = null;
         } else if (this.W % 10 == 0 && this.bn() < this.bu()) {
            this.i(this.bn() + 1.0F);
         }
      }

      if (this.V.nextInt(10) == 0) {
         float ☃ = 32.0F;
         List<uf> ☃x = this.o.a(uf.class, this.aR().b(☃, ☃, ☃));
         uf ☃xx = null;
         double ☃xxx = Double.MAX_VALUE;

         for (uf ☃xxxx : ☃x) {
            double ☃xxxxx = ☃xxxx.h(this);
            if (☃xxxxx < ☃xxx) {
               ☃xxx = ☃xxxxx;
               ☃xx = ☃xxxx;
            }
         }

         this.bz = ☃xx;
      }
   }

   private void a(List<pk> var1) {
      double ☃ = (this.bo.aR().a + this.bo.aR().d) / 2.0;
      double ☃x = (this.bo.aR().c + this.bo.aR().f) / 2.0;

      for (pk ☃xx : ☃) {
         if (☃xx instanceof pr) {
            double ☃xxx = ☃xx.s - ☃;
            double ☃xxxx = ☃xx.u - ☃x;
            double ☃xxxxx = ☃xxx * ☃xxx + ☃xxxx * ☃xxxx;
            ☃xx.g(☃xxx / ☃xxxxx * 4.0, 0.2F, ☃xxxx / ☃xxxxx * 4.0);
         }
      }
   }

   private void b(List<pk> var1) {
      for (int ☃ = 0; ☃ < ☃.size(); ☃++) {
         pk ☃x = ☃.get(☃);
         if (☃x instanceof pr) {
            ☃x.a(ow.a((pr)this), 10.0F);
            this.a(this, ☃x);
         }
      }
   }

   private void cf() {
      this.bw = false;
      List<wn> ☃ = Lists.newArrayList(this.o.j);
      Iterator<wn> ☃x = ☃.iterator();

      while (☃x.hasNext()) {
         if (☃x.next().v()) {
            ☃x.remove();
         }
      }

      if (this.V.nextInt(2) == 0 && !☃.isEmpty()) {
         this.bA = ☃.get(this.V.nextInt(☃.size()));
      } else {
         boolean ☃xx;
         do {
            this.a = 0.0;
            this.b = 70.0F + this.V.nextFloat() * 50.0F;
            this.c = 0.0;
            this.a = this.a + (this.V.nextFloat() * 120.0F - 60.0F);
            this.c = this.c + (this.V.nextFloat() * 120.0F - 60.0F);
            double ☃xxx = this.s - this.a;
            double ☃xxxx = this.t - this.b;
            double ☃xxxxx = this.u - this.c;
            ☃xx = ☃xxx * ☃xxx + ☃xxxx * ☃xxxx + ☃xxxxx * ☃xxxxx > 100.0;
         } while (!☃xx);

         this.bA = null;
      }
   }

   private float b(double var1) {
      return (float)ns.g(☃);
   }

   private boolean b(aug var1) {
      int ☃ = ns.c(☃.a);
      int ☃x = ns.c(☃.b);
      int ☃xx = ns.c(☃.c);
      int ☃xxx = ns.c(☃.d);
      int ☃xxxx = ns.c(☃.e);
      int ☃xxxxx = ns.c(☃.f);
      boolean ☃xxxxxx = false;
      boolean ☃xxxxxxx = false;

      for (int ☃xxxxxxxx = ☃; ☃xxxxxxxx <= ☃xxx; ☃xxxxxxxx++) {
         for (int ☃xxxxxxxxx = ☃x; ☃xxxxxxxxx <= ☃xxxx; ☃xxxxxxxxx++) {
            for (int ☃xxxxxxxxxx = ☃xx; ☃xxxxxxxxxx <= ☃xxxxx; ☃xxxxxxxxxx++) {
               cj ☃xxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx);
               afh ☃xxxxxxxxxxxx = this.o.p(☃xxxxxxxxxxx).c();
               if (☃xxxxxxxxxxxx.t() != arm.a) {
                  if (☃xxxxxxxxxxxx != afi.cv
                     && ☃xxxxxxxxxxxx != afi.Z
                     && ☃xxxxxxxxxxxx != afi.bH
                     && ☃xxxxxxxxxxxx != afi.h
                     && ☃xxxxxxxxxxxx != afi.bX
                     && this.o.Q().b("mobGriefing")) {
                     ☃xxxxxxx = this.o.g(☃xxxxxxxxxxx) || ☃xxxxxxx;
                  } else {
                     ☃xxxxxx = true;
                  }
               }
            }
         }
      }

      if (☃xxxxxxx) {
         double ☃xxxxxxxx = ☃.a + (☃.d - ☃.a) * this.V.nextFloat();
         double ☃xxxxxxxxx = ☃.b + (☃.e - ☃.b) * this.V.nextFloat();
         double ☃xxxxxxxxxxx = ☃.c + (☃.f - ☃.c) * this.V.nextFloat();
         this.o.a(cy.b, ☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxxx, 0.0, 0.0, 0.0);
      }

      return ☃xxxxxx;
   }

   @Override
   public boolean a(ue var1, ow var2, float var3) {
      if (☃ != this.bn) {
         ☃ = ☃ / 4.0F + 1.0F;
      }

      float ☃ = this.y * (float) Math.PI / 180.0F;
      float ☃x = ns.a(☃);
      float ☃xx = ns.b(☃);
      this.a = this.s + ☃x * 5.0F + (this.V.nextFloat() - 0.5F) * 2.0F;
      this.b = this.t + this.V.nextFloat() * 3.0F + 1.0;
      this.c = this.u - ☃xx * 5.0F + (this.V.nextFloat() - 0.5F) * 2.0F;
      this.bA = null;
      if (☃.j() instanceof wn || ☃.c()) {
         this.e(☃, ☃);
      }

      return true;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (☃ instanceof ox && ((ox)☃).w()) {
         this.e(☃, ☃);
      }

      return false;
   }

   protected boolean e(ow var1, float var2) {
      return super.a(☃, ☃);
   }

   @Override
   public void G() {
      this.J();
   }

   @Override
   protected void aZ() {
      this.by++;
      if (this.by >= 180 && this.by <= 200) {
         float ☃ = (this.V.nextFloat() - 0.5F) * 8.0F;
         float ☃x = (this.V.nextFloat() - 0.5F) * 4.0F;
         float ☃xx = (this.V.nextFloat() - 0.5F) * 8.0F;
         this.o.a(cy.c, this.s + ☃, this.t + 2.0 + ☃x, this.u + ☃xx, 0.0, 0.0, 0.0);
      }

      boolean ☃ = this.o.Q().b("doMobLoot");
      if (!this.o.D) {
         if (this.by > 150 && this.by % 5 == 0 && ☃) {
            int ☃x = 1000;

            while (☃x > 0) {
               int ☃xx = pp.a(☃x);
               ☃x -= ☃xx;
               this.o.d(new pp(this.o, this.s, this.t, this.u, ☃xx));
            }
         }

         if (this.by == 1) {
            this.o.a(1018, new cj(this), 0);
         }
      }

      this.d(0.0, 0.1F, 0.0);
      this.aI = this.y += 20.0F;
      if (this.by == 200 && !this.o.D) {
         if (☃) {
            int ☃x = 2000;

            while (☃x > 0) {
               int ☃xx = pp.a(☃x);
               ☃x -= ☃xx;
               this.o.d(new pp(this.o, this.s, this.t, this.u, ☃xx));
            }
         }

         this.a(new cj(this.s, 64.0, this.u));
         this.J();
      }
   }

   private void a(cj var1) {
      int ☃ = 4;
      double ☃x = 12.25;
      double ☃xx = 6.25;

      for (int ☃xxx = -1; ☃xxx <= 32; ☃xxx++) {
         for (int ☃xxxx = -4; ☃xxxx <= 4; ☃xxxx++) {
            for (int ☃xxxxx = -4; ☃xxxxx <= 4; ☃xxxxx++) {
               double ☃xxxxxx = ☃xxxx * ☃xxxx + ☃xxxxx * ☃xxxxx;
               if (!(☃xxxxxx > 12.25)) {
                  cj ☃xxxxxxx = ☃.a(☃xxxx, ☃xxx, ☃xxxxx);
                  if (☃xxx < 0) {
                     if (☃xxxxxx <= 6.25) {
                        this.o.a(☃xxxxxxx, afi.h.Q());
                     }
                  } else if (☃xxx > 0) {
                     this.o.a(☃xxxxxxx, afi.a.Q());
                  } else if (☃xxxxxx > 6.25) {
                     this.o.a(☃xxxxxxx, afi.h.Q());
                  } else {
                     this.o.a(☃xxxxxxx, afi.bF.Q());
                  }
               }
            }
         }
      }

      this.o.a(☃, afi.h.Q());
      this.o.a(☃.a(), afi.h.Q());
      cj ☃xxx = ☃.b(2);
      this.o.a(☃xxx, afi.h.Q());
      this.o.a(☃xxx.e(), afi.aa.Q().a(akf.a, cq.f));
      this.o.a(☃xxx.f(), afi.aa.Q().a(akf.a, cq.e));
      this.o.a(☃xxx.c(), afi.aa.Q().a(akf.a, cq.d));
      this.o.a(☃xxx.d(), afi.aa.Q().a(akf.a, cq.c));
      this.o.a(☃.b(3), afi.h.Q());
      this.o.a(☃.b(4), afi.bI.Q());
   }

   @Override
   protected void D() {
   }

   @Override
   public pk[] aB() {
      return this.bm;
   }

   @Override
   public boolean ad() {
      return false;
   }

   @Override
   public adm a() {
      return this.o;
   }

   @Override
   protected String z() {
      return "mob.enderdragon.growl";
   }

   @Override
   protected String bo() {
      return "mob.enderdragon.hit";
   }

   @Override
   protected float bB() {
      return 5.0F;
   }
}
