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
      this(snowman, snowman, snowman, snowman, snowman, snowman, false, true, snowman);
   }

   public adi(adm var1, pk var2, double var3, double var5, double var7, float var9, boolean var10, boolean var11, List<cj> var12) {
      this(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.j.addAll(snowman);
   }

   public adi(adm var1, pk var2, double var3, double var5, double var7, float var9, boolean var10, boolean var11) {
      this.d = snowman;
      this.h = snowman;
      this.i = snowman;
      this.e = snowman;
      this.f = snowman;
      this.g = snowman;
      this.a = snowman;
      this.b = snowman;
   }

   public void a() {
      Set<cj> snowman = Sets.newHashSet();
      int snowmanx = 16;

      for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
            for (int snowmanxxxx = 0; snowmanxxxx < 16; snowmanxxxx++) {
               if (snowmanxx == 0 || snowmanxx == 15 || snowmanxxx == 0 || snowmanxxx == 15 || snowmanxxxx == 0 || snowmanxxxx == 15) {
                  double snowmanxxxxx = snowmanxx / 15.0F * 2.0F - 1.0F;
                  double snowmanxxxxxx = snowmanxxx / 15.0F * 2.0F - 1.0F;
                  double snowmanxxxxxxx = snowmanxxxx / 15.0F * 2.0F - 1.0F;
                  double snowmanxxxxxxxx = Math.sqrt(snowmanxxxxx * snowmanxxxxx + snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxx * snowmanxxxxxxx);
                  snowmanxxxxx /= snowmanxxxxxxxx;
                  snowmanxxxxxx /= snowmanxxxxxxxx;
                  snowmanxxxxxxx /= snowmanxxxxxxxx;
                  float snowmanxxxxxxxxx = this.i * (0.7F + this.d.s.nextFloat() * 0.6F);
                  double snowmanxxxxxxxxxx = this.e;
                  double snowmanxxxxxxxxxxx = this.f;
                  double snowmanxxxxxxxxxxxx = this.g;

                  for (float snowmanxxxxxxxxxxxxx = 0.3F; snowmanxxxxxxxxx > 0.0F; snowmanxxxxxxxxx -= 0.22500001F) {
                     cj snowmanxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx);
                     alz snowmanxxxxxxxxxxxxxxx = this.d.p(snowmanxxxxxxxxxxxxxx);
                     if (snowmanxxxxxxxxxxxxxxx.c().t() != arm.a) {
                        float snowmanxxxxxxxxxxxxxxxx = this.h != null ? this.h.a(this, this.d, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx) : snowmanxxxxxxxxxxxxxxx.c().a(null);
                        snowmanxxxxxxxxx -= (snowmanxxxxxxxxxxxxxxxx + 0.3F) * 0.3F;
                     }

                     if (snowmanxxxxxxxxx > 0.0F && (this.h == null || this.h.a(this, this.d, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxx))) {
                        snowman.add(snowmanxxxxxxxxxxxxxx);
                     }

                     snowmanxxxxxxxxxx += snowmanxxxxx * 0.3F;
                     snowmanxxxxxxxxxxx += snowmanxxxxxx * 0.3F;
                     snowmanxxxxxxxxxxxx += snowmanxxxxxxx * 0.3F;
                  }
               }
            }
         }
      }

      this.j.addAll(snowman);
      float snowmanxx = this.i * 2.0F;
      int snowmanxxx = ns.c(this.e - snowmanxx - 1.0);
      int snowmanxxxxx = ns.c(this.e + snowmanxx + 1.0);
      int snowmanxxxxxx = ns.c(this.f - snowmanxx - 1.0);
      int snowmanxxxxxxx = ns.c(this.f + snowmanxx + 1.0);
      int snowmanxxxxxxxx = ns.c(this.g - snowmanxx - 1.0);
      int snowmanxxxxxxxxx = ns.c(this.g + snowmanxx + 1.0);
      List<pk> snowmanxxxxxxxxxx = this.d.b(this.h, new aug(snowmanxxx, snowmanxxxxxx, snowmanxxxxxxxx, snowmanxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxx));
      aui snowmanxxxxxxxxxxx = new aui(this.e, this.f, this.g);

      for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx < snowmanxxxxxxxxxx.size(); snowmanxxxxxxxxxxxx++) {
         pk snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxx.get(snowmanxxxxxxxxxxxx);
         if (!snowmanxxxxxxxxxxxxx.aW()) {
            double snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.f(this.e, this.f, this.g) / snowmanxx;
            if (snowmanxxxxxxxxxxxxxxxx <= 1.0) {
               double snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.s - this.e;
               double snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.t + snowmanxxxxxxxxxxxxx.aS() - this.f;
               double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.u - this.g;
               double snowmanxxxxxxxxxxxxxxxxxxxx = ns.a(
                  snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxx
               );
               if (snowmanxxxxxxxxxxxxxxxxxxxx != 0.0) {
                  snowmanxxxxxxxxxxxxxxxxx /= snowmanxxxxxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxxxxxxx /= snowmanxxxxxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxxxxxxxx /= snowmanxxxxxxxxxxxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxx = this.d.a(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxx.aR());
                  double snowmanxxxxxxxxxxxxxxxxxxxxxx = (1.0 - snowmanxxxxxxxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxx.a(
                     ow.a(this), (float)((int)((snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxx) / 2.0 * 8.0 * snowmanxx + 1.0))
                  );
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxx = acr.a(snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx);
                  snowmanxxxxxxxxxxxxx.v += snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxx.w += snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxx.x += snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxxxx instanceof wn && !((wn)snowmanxxxxxxxxxxxxx).bA.a) {
                     this.k
                        .put(
                           (wn)snowmanxxxxxxxxxxxxx,
                           new aui(
                              snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx,
                              snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx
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
         for (cj snowman : this.j) {
            afh snowmanx = this.d.p(snowman).c();
            if (snowman) {
               double snowmanxx = snowman.n() + this.d.s.nextFloat();
               double snowmanxxx = snowman.o() + this.d.s.nextFloat();
               double snowmanxxxx = snowman.p() + this.d.s.nextFloat();
               double snowmanxxxxx = snowmanxx - this.e;
               double snowmanxxxxxx = snowmanxxx - this.f;
               double snowmanxxxxxxx = snowmanxxxx - this.g;
               double snowmanxxxxxxxx = ns.a(snowmanxxxxx * snowmanxxxxx + snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxx * snowmanxxxxxxx);
               snowmanxxxxx /= snowmanxxxxxxxx;
               snowmanxxxxxx /= snowmanxxxxxxxx;
               snowmanxxxxxxx /= snowmanxxxxxxxx;
               double snowmanxxxxxxxxx = 0.5 / (snowmanxxxxxxxx / this.i + 0.1);
               snowmanxxxxxxxxx *= this.d.s.nextFloat() * this.d.s.nextFloat() + 0.3F;
               snowmanxxxxx *= snowmanxxxxxxxxx;
               snowmanxxxxxx *= snowmanxxxxxxxxx;
               snowmanxxxxxxx *= snowmanxxxxxxxxx;
               this.d.a(cy.a, (snowmanxx + this.e * 1.0) / 2.0, (snowmanxxx + this.f * 1.0) / 2.0, (snowmanxxxx + this.g * 1.0) / 2.0, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
               this.d.a(cy.l, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
            }

            if (snowmanx.t() != arm.a) {
               if (snowmanx.a(this)) {
                  snowmanx.a(this.d, snowman, this.d.p(snowman), 1.0F / this.i, 0);
               }

               this.d.a(snowman, afi.a.Q(), 3);
               snowmanx.a(this.d, snowman, this);
            }
         }
      }

      if (this.a) {
         for (cj snowman : this.j) {
            if (this.d.p(snowman).c().t() == arm.a && this.d.p(snowman.b()).c().o() && this.c.nextInt(3) == 0) {
               this.d.a(snowman, afi.ab.Q());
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
