import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lh {
   private static final Logger p = LogManager.getLogger();
   public pk a;
   public int b;
   public int c;
   public int d;
   public int e;
   public int f;
   public int g;
   public int h;
   public int i;
   public double j;
   public double k;
   public double l;
   public int m;
   private double q;
   private double r;
   private double s;
   private boolean t;
   private boolean u;
   private int v;
   private pk w;
   private boolean x;
   private boolean y;
   public boolean n;
   public Set<lf> o = Sets.newHashSet();

   public lh(pk var1, int var2, int var3, boolean var4) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.u = snowman;
      this.d = ns.c(snowman.s * 32.0);
      this.e = ns.c(snowman.t * 32.0);
      this.f = ns.c(snowman.u * 32.0);
      this.g = ns.d(snowman.y * 256.0F / 360.0F);
      this.h = ns.d(snowman.z * 256.0F / 360.0F);
      this.i = ns.d(snowman.aC() * 256.0F / 360.0F);
      this.y = snowman.C;
   }

   @Override
   public boolean equals(Object var1) {
      return snowman instanceof lh ? ((lh)snowman).a.F() == this.a.F() : false;
   }

   @Override
   public int hashCode() {
      return this.a.F();
   }

   public void a(List<wn> var1) {
      this.n = false;
      if (!this.t || this.a.e(this.q, this.r, this.s) > 16.0) {
         this.q = this.a.s;
         this.r = this.a.t;
         this.s = this.a.u;
         this.t = true;
         this.n = true;
         this.b(snowman);
      }

      if (this.w != this.a.m || this.a.m != null && this.m % 60 == 0) {
         this.w = this.a.m;
         this.a(new hl(0, this.a, this.a.m));
      }

      if (this.a instanceof uo && this.m % 10 == 0) {
         uo snowman = (uo)this.a;
         zx snowmanx = snowman.o();
         if (snowmanx != null && snowmanx.b() instanceof aab) {
            atg snowmanxx = zy.bd.a(snowmanx, this.a.o);

            for (wn snowmanxxx : snowman) {
               lf snowmanxxxx = (lf)snowmanxxx;
               snowmanxx.a(snowmanxxxx, snowmanx);
               ff snowmanxxxxx = zy.bd.c(snowmanx, this.a.o, snowmanxxxx);
               if (snowmanxxxxx != null) {
                  snowmanxxxx.a.a(snowmanxxxxx);
               }
            }
         }

         this.b();
      }

      if (this.m % this.c == 0 || this.a.ai || this.a.H().a()) {
         if (this.a.m == null) {
            this.v++;
            int snowman = ns.c(this.a.s * 32.0);
            int snowmanx = ns.c(this.a.t * 32.0);
            int snowmanxx = ns.c(this.a.u * 32.0);
            int snowmanxxxx = ns.d(this.a.y * 256.0F / 360.0F);
            int snowmanxxxxx = ns.d(this.a.z * 256.0F / 360.0F);
            int snowmanxxxxxx = snowman - this.d;
            int snowmanxxxxxxx = snowmanx - this.e;
            int snowmanxxxxxxxx = snowmanxx - this.f;
            ff snowmanxxxxxxxxx = null;
            boolean snowmanxxxxxxxxxx = Math.abs(snowmanxxxxxx) >= 4 || Math.abs(snowmanxxxxxxx) >= 4 || Math.abs(snowmanxxxxxxxx) >= 4 || this.m % 60 == 0;
            boolean snowmanxxxxxxxxxxx = Math.abs(snowmanxxxx - this.g) >= 4 || Math.abs(snowmanxxxxx - this.h) >= 4;
            if (this.m > 0 || this.a instanceof wq) {
               if (snowmanxxxxxx >= -128
                  && snowmanxxxxxx < 128
                  && snowmanxxxxxxx >= -128
                  && snowmanxxxxxxx < 128
                  && snowmanxxxxxxxx >= -128
                  && snowmanxxxxxxxx < 128
                  && this.v <= 400
                  && !this.x
                  && this.y == this.a.C) {
                  if ((!snowmanxxxxxxxxxx || !snowmanxxxxxxxxxxx) && !(this.a instanceof wq)) {
                     if (snowmanxxxxxxxxxx) {
                        snowmanxxxxxxxxx = new gv.a(this.a.F(), (byte)snowmanxxxxxx, (byte)snowmanxxxxxxx, (byte)snowmanxxxxxxxx, this.a.C);
                     } else if (snowmanxxxxxxxxxxx) {
                        snowmanxxxxxxxxx = new gv.c(this.a.F(), (byte)snowmanxxxx, (byte)snowmanxxxxx, this.a.C);
                     }
                  } else {
                     snowmanxxxxxxxxx = new gv.b(this.a.F(), (byte)snowmanxxxxxx, (byte)snowmanxxxxxxx, (byte)snowmanxxxxxxxx, (byte)snowmanxxxx, (byte)snowmanxxxxx, this.a.C);
                  }
               } else {
                  this.y = this.a.C;
                  this.v = 0;
                  snowmanxxxxxxxxx = new hz(this.a.F(), snowman, snowmanx, snowmanxx, (byte)snowmanxxxx, (byte)snowmanxxxxx, this.a.C);
               }
            }

            if (this.u) {
               double snowmanxxxxxxxxxxxx = this.a.v - this.j;
               double snowmanxxxxxxxxxxxxx = this.a.w - this.k;
               double snowmanxxxxxxxxxxxxxx = this.a.x - this.l;
               double snowmanxxxxxxxxxxxxxxx = 0.02;
               double snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx;
               if (snowmanxxxxxxxxxxxxxxxx > snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx || snowmanxxxxxxxxxxxxxxxx > 0.0 && this.a.v == 0.0 && this.a.w == 0.0 && this.a.x == 0.0) {
                  this.j = this.a.v;
                  this.k = this.a.w;
                  this.l = this.a.x;
                  this.a(new hm(this.a.F(), this.j, this.k, this.l));
               }
            }

            if (snowmanxxxxxxxxx != null) {
               this.a(snowmanxxxxxxxxx);
            }

            this.b();
            if (snowmanxxxxxxxxxx) {
               this.d = snowman;
               this.e = snowmanx;
               this.f = snowmanxx;
            }

            if (snowmanxxxxxxxxxxx) {
               this.g = snowmanxxxx;
               this.h = snowmanxxxxx;
            }

            this.x = false;
         } else {
            int snowmanxxxxxxxxxxxx = ns.d(this.a.y * 256.0F / 360.0F);
            int snowmanxxxxxxxxxxxxx = ns.d(this.a.z * 256.0F / 360.0F);
            boolean snowmanxxxxxxxxxxxxxx = Math.abs(snowmanxxxxxxxxxxxx - this.g) >= 4 || Math.abs(snowmanxxxxxxxxxxxxx - this.h) >= 4;
            if (snowmanxxxxxxxxxxxxxx) {
               this.a(new gv.c(this.a.F(), (byte)snowmanxxxxxxxxxxxx, (byte)snowmanxxxxxxxxxxxxx, this.a.C));
               this.g = snowmanxxxxxxxxxxxx;
               this.h = snowmanxxxxxxxxxxxxx;
            }

            this.d = ns.c(this.a.s * 32.0);
            this.e = ns.c(this.a.t * 32.0);
            this.f = ns.c(this.a.u * 32.0);
            this.b();
            this.x = true;
         }

         int snowmanxxxxxxxxxxxx = ns.d(this.a.aC() * 256.0F / 360.0F);
         if (Math.abs(snowmanxxxxxxxxxxxx - this.i) >= 4) {
            this.a(new hf(this.a, (byte)snowmanxxxxxxxxxxxx));
            this.i = snowmanxxxxxxxxxxxx;
         }

         this.a.ai = false;
      }

      this.m++;
      if (this.a.G) {
         this.b(new hm(this.a));
         this.a.G = false;
      }
   }

   private void b() {
      pz snowman = this.a.H();
      if (snowman.a()) {
         this.b(new hk(this.a.F(), snowman, false));
      }

      if (this.a instanceof pr) {
         qi snowmanx = (qi)((pr)this.a).by();
         Set<qc> snowmanxx = snowmanx.b();
         if (!snowmanxx.isEmpty()) {
            this.b(new ia(this.a.F(), snowmanxx));
         }

         snowmanxx.clear();
      }
   }

   public void a(ff var1) {
      for (lf snowman : this.o) {
         snowman.a.a(snowman);
      }
   }

   public void b(ff var1) {
      this.a(snowman);
      if (this.a instanceof lf) {
         ((lf)this.a).a.a(snowman);
      }
   }

   public void a() {
      for (lf snowman : this.o) {
         snowman.d(this.a);
      }
   }

   public void a(lf var1) {
      if (this.o.contains(snowman)) {
         snowman.d(this.a);
         this.o.remove(snowman);
      }
   }

   public void b(lf var1) {
      if (snowman != this.a) {
         if (this.c(snowman)) {
            if (!this.o.contains(snowman) && (this.e(snowman) || this.a.n)) {
               this.o.add(snowman);
               ff snowman = this.c();
               snowman.a.a(snowman);
               if (!this.a.H().d()) {
                  snowman.a.a(new hk(this.a.F(), this.a.H(), true));
               }

               dn snowmanx = this.a.aV();
               if (snowmanx != null) {
                  snowman.a.a(new gj(this.a.F(), snowmanx));
               }

               if (this.a instanceof pr) {
                  qi snowmanxx = (qi)((pr)this.a).by();
                  Collection<qc> snowmanxxx = snowmanxx.c();
                  if (!snowmanxxx.isEmpty()) {
                     snowman.a.a(new ia(this.a.F(), snowmanxxx));
                  }
               }

               this.j = this.a.v;
               this.k = this.a.w;
               this.l = this.a.x;
               if (this.u && !(snowman instanceof fn)) {
                  snowman.a.a(new hm(this.a.F(), this.a.v, this.a.w, this.a.x));
               }

               if (this.a.m != null) {
                  snowman.a.a(new hl(0, this.a, this.a.m));
               }

               if (this.a instanceof ps && ((ps)this.a).cd() != null) {
                  snowman.a.a(new hl(1, this.a, ((ps)this.a).cd()));
               }

               if (this.a instanceof pr) {
                  for (int snowmanxx = 0; snowmanxx < 5; snowmanxx++) {
                     zx snowmanxxx = ((pr)this.a).p(snowmanxx);
                     if (snowmanxxx != null) {
                        snowman.a.a(new hn(this.a.F(), snowmanxx, snowmanxxx));
                     }
                  }
               }

               if (this.a instanceof wn) {
                  wn snowmanxxx = (wn)this.a;
                  if (snowmanxxx.bJ()) {
                     snowman.a.a(new ha(snowmanxxx, new cj(this.a)));
                  }
               }

               if (this.a instanceof pr) {
                  pr snowmanxxx = (pr)this.a;

                  for (pf snowmanxxxx : snowmanxxx.bl()) {
                     snowman.a.a(new ib(this.a.F(), snowmanxxxx));
                  }
               }
            }
         } else if (this.o.contains(snowman)) {
            this.o.remove(snowman);
            snowman.d(this.a);
         }
      }
   }

   public boolean c(lf var1) {
      double snowman = snowman.s - this.d / 32;
      double snowmanx = snowman.u - this.f / 32;
      return snowman >= -this.b && snowman <= this.b && snowmanx >= -this.b && snowmanx <= this.b && this.a.a(snowman);
   }

   private boolean e(lf var1) {
      return snowman.u().t().a(snowman, this.a.ae, this.a.ag);
   }

   public void b(List<wn> var1) {
      for (int snowman = 0; snowman < snowman.size(); snowman++) {
         this.b((lf)snowman.get(snowman));
      }
   }

   private ff c() {
      if (this.a.I) {
         p.warn("Fetching addPacket for removed entity");
      }

      if (this.a instanceof uz) {
         return new fk(this.a, 2, 1);
      } else if (this.a instanceof lf) {
         return new fp((wn)this.a);
      } else if (this.a instanceof va) {
         va snowman = (va)this.a;
         return new fk(this.a, 10, snowman.s().a());
      } else if (this.a instanceof ux) {
         return new fk(this.a, 1);
      } else if (this.a instanceof pi) {
         this.i = ns.d(this.a.aC() * 256.0F / 360.0F);
         return new fn((pr)this.a);
      } else if (this.a instanceof ur) {
         pk snowman = ((ur)this.a).b;
         return new fk(this.a, 90, snowman != null ? snowman.F() : this.a.F());
      } else if (this.a instanceof wq) {
         pk snowman = ((wq)this.a).c;
         return new fk(this.a, 60, snowman != null ? snowman.F() : this.a.F());
      } else if (this.a instanceof wx) {
         return new fk(this.a, 61);
      } else if (this.a instanceof xc) {
         return new fk(this.a, 73, ((xc)this.a).o());
      } else if (this.a instanceof xb) {
         return new fk(this.a, 75);
      } else if (this.a instanceof xa) {
         return new fk(this.a, 65);
      } else if (this.a instanceof wr) {
         return new fk(this.a, 72);
      } else if (this.a instanceof wt) {
         return new fk(this.a, 76);
      } else if (this.a instanceof ws) {
         ws snowman = (ws)this.a;
         fk snowmanx = null;
         int snowmanxx = 63;
         if (this.a instanceof ww) {
            snowmanxx = 64;
         } else if (this.a instanceof xd) {
            snowmanxx = 66;
         }

         if (snowman.a != null) {
            snowmanx = new fk(this.a, snowmanxx, ((ws)this.a).a.F());
         } else {
            snowmanx = new fk(this.a, snowmanxx, 0);
         }

         snowmanx.d((int)(snowman.b * 8000.0));
         snowmanx.e((int)(snowman.c * 8000.0));
         snowmanx.f((int)(snowman.d * 8000.0));
         return snowmanx;
      } else if (this.a instanceof wz) {
         return new fk(this.a, 62);
      } else if (this.a instanceof vj) {
         return new fk(this.a, 50);
      } else if (this.a instanceof uf) {
         return new fk(this.a, 51);
      } else if (this.a instanceof uy) {
         uy snowmanxxx = (uy)this.a;
         return new fk(this.a, 70, afh.f(snowmanxxx.l()));
      } else if (this.a instanceof um) {
         return new fk(this.a, 78);
      } else if (this.a instanceof uq) {
         return new fo((uq)this.a);
      } else if (this.a instanceof uo) {
         uo snowmanxxx = (uo)this.a;
         fk snowmanxxxx = new fk(this.a, 71, snowmanxxx.b.b());
         cj snowmanxxxxx = snowmanxxx.n();
         snowmanxxxx.a(ns.d((float)(snowmanxxxxx.n() * 32)));
         snowmanxxxx.b(ns.d((float)(snowmanxxxxx.o() * 32)));
         snowmanxxxx.c(ns.d((float)(snowmanxxxxx.p() * 32)));
         return snowmanxxxx;
      } else if (this.a instanceof up) {
         up snowmanxxx = (up)this.a;
         fk snowmanxxxx = new fk(this.a, 77);
         cj snowmanxxxxx = snowmanxxx.n();
         snowmanxxxx.a(ns.d((float)(snowmanxxxxx.n() * 32)));
         snowmanxxxx.b(ns.d((float)(snowmanxxxxx.o() * 32)));
         snowmanxxxx.c(ns.d((float)(snowmanxxxxx.p() * 32)));
         return snowmanxxxx;
      } else if (this.a instanceof pp) {
         return new fl((pp)this.a);
      } else {
         throw new IllegalArgumentException("Don't know how to add " + this.a.getClass() + "!");
      }
   }

   public void d(lf var1) {
      if (this.o.contains(snowman)) {
         this.o.remove(snowman);
         snowman.d(this.a);
      }
   }
}
