import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class adi {
   private final boolean a;
   private final boolean b;
   private final Random c = new Random();
   private final adm d;
   private final double e;
   private final double f;
   private final double g;
   private final pk h;
   private final float i;
   private final List<cj> j = Lists.newArrayList();
   private final Map<wn, aui> k = Maps.newHashMap();

   public adi(adm var1, pk var2, double var3, double var5, double var7, float var9, List<cj> var10) {
      this(☃, ☃, ☃, ☃, ☃, ☃, false, true, ☃);
   }

   public adi(adm var1, pk var2, double var3, double var5, double var7, float var9, boolean var10, boolean var11, List<cj> var12) {
      this(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.j.addAll(☃);
   }

   public adi(adm var1, pk var2, double var3, double var5, double var7, float var9, boolean var10, boolean var11) {
      this.d = ☃;
      this.h = ☃;
      this.i = ☃;
      this.e = ☃;
      this.f = ☃;
      this.g = ☃;
      this.a = ☃;
      this.b = ☃;
   }

   public void a() {
      Set<cj> ☃ = Sets.newHashSet();
      int ☃x = 16;

      for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
         for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
            for (int ☃xxxx = 0; ☃xxxx < 16; ☃xxxx++) {
               if (☃xx == 0 || ☃xx == 15 || ☃xxx == 0 || ☃xxx == 15 || ☃xxxx == 0 || ☃xxxx == 15) {
                  double ☃xxxxx = ☃xx / 15.0F * 2.0F - 1.0F;
                  double ☃xxxxxx = ☃xxx / 15.0F * 2.0F - 1.0F;
                  double ☃xxxxxxx = ☃xxxx / 15.0F * 2.0F - 1.0F;
                  double ☃xxxxxxxx = Math.sqrt(☃xxxxx * ☃xxxxx + ☃xxxxxx * ☃xxxxxx + ☃xxxxxxx * ☃xxxxxxx);
                  ☃xxxxx /= ☃xxxxxxxx;
                  ☃xxxxxx /= ☃xxxxxxxx;
                  ☃xxxxxxx /= ☃xxxxxxxx;
                  float ☃xxxxxxxxx = this.i * (0.7F + this.d.s.nextFloat() * 0.6F);
                  double ☃xxxxxxxxxx = this.e;
                  double ☃xxxxxxxxxxx = this.f;
                  double ☃xxxxxxxxxxxx = this.g;

                  for (float ☃xxxxxxxxxxxxx = 0.3F; ☃xxxxxxxxx > 0.0F; ☃xxxxxxxxx -= 0.22500001F) {
                     cj ☃xxxxxxxxxxxxxx = new cj(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx);
                     alz ☃xxxxxxxxxxxxxxx = this.d.p(☃xxxxxxxxxxxxxx);
                     if (☃xxxxxxxxxxxxxxx.c().t() != arm.a) {
                        float ☃xxxxxxxxxxxxxxxx = this.h != null ? this.h.a(this, this.d, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx) : ☃xxxxxxxxxxxxxxx.c().a(null);
                        ☃xxxxxxxxx -= (☃xxxxxxxxxxxxxxxx + 0.3F) * 0.3F;
                     }

                     if (☃xxxxxxxxx > 0.0F && (this.h == null || this.h.a(this, this.d, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxx))) {
                        ☃.add(☃xxxxxxxxxxxxxx);
                     }

                     ☃xxxxxxxxxx += ☃xxxxx * 0.3F;
                     ☃xxxxxxxxxxx += ☃xxxxxx * 0.3F;
                     ☃xxxxxxxxxxxx += ☃xxxxxxx * 0.3F;
                  }
               }
            }
         }
      }

      this.j.addAll(☃);
      float ☃xx = this.i * 2.0F;
      int ☃xxx = ns.c(this.e - ☃xx - 1.0);
      int ☃xxxxx = ns.c(this.e + ☃xx + 1.0);
      int ☃xxxxxx = ns.c(this.f - ☃xx - 1.0);
      int ☃xxxxxxx = ns.c(this.f + ☃xx + 1.0);
      int ☃xxxxxxxx = ns.c(this.g - ☃xx - 1.0);
      int ☃xxxxxxxxx = ns.c(this.g + ☃xx + 1.0);
      List<pk> ☃xxxxxxxxxx = this.d.b(this.h, new aug(☃xxx, ☃xxxxxx, ☃xxxxxxxx, ☃xxxxx, ☃xxxxxxx, ☃xxxxxxxxx));
      aui ☃xxxxxxxxxxx = new aui(this.e, this.f, this.g);

      for (int ☃xxxxxxxxxxxx = 0; ☃xxxxxxxxxxxx < ☃xxxxxxxxxx.size(); ☃xxxxxxxxxxxx++) {
         pk ☃xxxxxxxxxxxxx = ☃xxxxxxxxxx.get(☃xxxxxxxxxxxx);
         if (!☃xxxxxxxxxxxxx.aW()) {
            double ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.f(this.e, this.f, this.g) / ☃xx;
            if (☃xxxxxxxxxxxxxxxx <= 1.0) {
               double ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.s - this.e;
               double ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.t + ☃xxxxxxxxxxxxx.aS() - this.f;
               double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.u - this.g;
               double ☃xxxxxxxxxxxxxxxxxxxx = ns.a(
                  ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxx
               );
               if (☃xxxxxxxxxxxxxxxxxxxx != 0.0) {
                  ☃xxxxxxxxxxxxxxxxx /= ☃xxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxx /= ☃xxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxx /= ☃xxxxxxxxxxxxxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxxx = this.d.a(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxx.aR());
                  double ☃xxxxxxxxxxxxxxxxxxxxxx = (1.0 - ☃xxxxxxxxxxxxxxxx) * ☃xxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxx.a(
                     ow.a(this), (float)((int)((☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxx) / 2.0 * 8.0 * ☃xx + 1.0))
                  );
                  double ☃xxxxxxxxxxxxxxxxxxxxxxx = acr.a(☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx);
                  ☃xxxxxxxxxxxxx.v += ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxx.w += ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxx.x += ☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxx;
                  if (☃xxxxxxxxxxxxx instanceof wn && !((wn)☃xxxxxxxxxxxxx).bA.a) {
                     this.k
                        .put(
                           (wn)☃xxxxxxxxxxxxx,
                           new aui(
                              ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx,
                              ☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx
                           )
                        );
                  }
               }
            }
         }
      }
   }

   public void a(boolean var1) {
      this.d.a(this.e, this.f, this.g, "random.explode", 4.0F, (1.0F + (this.d.s.nextFloat() - this.d.s.nextFloat()) * 0.2F) * 0.7F);
      if (!(this.i < 2.0F) && this.b) {
         this.d.a(cy.c, this.e, this.f, this.g, 1.0, 0.0, 0.0);
      } else {
         this.d.a(cy.b, this.e, this.f, this.g, 1.0, 0.0, 0.0);
      }

      if (this.b) {
         for (cj ☃ : this.j) {
            afh ☃x = this.d.p(☃).c();
            if (☃) {
               double ☃xx = ☃.n() + this.d.s.nextFloat();
               double ☃xxx = ☃.o() + this.d.s.nextFloat();
               double ☃xxxx = ☃.p() + this.d.s.nextFloat();
               double ☃xxxxx = ☃xx - this.e;
               double ☃xxxxxx = ☃xxx - this.f;
               double ☃xxxxxxx = ☃xxxx - this.g;
               double ☃xxxxxxxx = ns.a(☃xxxxx * ☃xxxxx + ☃xxxxxx * ☃xxxxxx + ☃xxxxxxx * ☃xxxxxxx);
               ☃xxxxx /= ☃xxxxxxxx;
               ☃xxxxxx /= ☃xxxxxxxx;
               ☃xxxxxxx /= ☃xxxxxxxx;
               double ☃xxxxxxxxx = 0.5 / (☃xxxxxxxx / this.i + 0.1);
               ☃xxxxxxxxx *= this.d.s.nextFloat() * this.d.s.nextFloat() + 0.3F;
               ☃xxxxx *= ☃xxxxxxxxx;
               ☃xxxxxx *= ☃xxxxxxxxx;
               ☃xxxxxxx *= ☃xxxxxxxxx;
               this.d.a(cy.a, (☃xx + this.e * 1.0) / 2.0, (☃xxx + this.f * 1.0) / 2.0, (☃xxxx + this.g * 1.0) / 2.0, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
               this.d.a(cy.l, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
            }

            if (☃x.t() != arm.a) {
               if (☃x.a(this)) {
                  ☃x.a(this.d, ☃, this.d.p(☃), 1.0F / this.i, 0);
               }

               this.d.a(☃, afi.a.Q(), 3);
               ☃x.a(this.d, ☃, this);
            }
         }
      }

      if (this.a) {
         for (cj ☃ : this.j) {
            if (this.d.p(☃).c().t() == arm.a && this.d.p(☃.b()).c().o() && this.c.nextInt(3) == 0) {
               this.d.a(☃, afi.ab.Q());
            }
         }
      }
   }

   public Map<wn, aui> b() {
      return this.k;
   }

   public pr c() {
      if (this.h == null) {
         return null;
      } else if (this.h instanceof vj) {
         return ((vj)this.h).j();
      } else {
         return this.h instanceof pr ? (pr)this.h : null;
      }
   }

   public void d() {
      this.j.clear();
   }

   public List<cj> e() {
      return this.j;
   }
}
