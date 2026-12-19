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
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.u = ☃;
      this.d = ns.c(☃.s * 32.0);
      this.e = ns.c(☃.t * 32.0);
      this.f = ns.c(☃.u * 32.0);
      this.g = ns.d(☃.y * 256.0F / 360.0F);
      this.h = ns.d(☃.z * 256.0F / 360.0F);
      this.i = ns.d(☃.aC() * 256.0F / 360.0F);
      this.y = ☃.C;
   }

   @Override
   public boolean equals(Object var1) {
      return ☃ instanceof lh ? ((lh)☃).a.F() == this.a.F() : false;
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
         this.b(☃);
      }

      if (this.w != this.a.m || this.a.m != null && this.m % 60 == 0) {
         this.w = this.a.m;
         this.a(new hl(0, this.a, this.a.m));
      }

      if (this.a instanceof uo && this.m % 10 == 0) {
         uo ☃ = (uo)this.a;
         zx ☃x = ☃.o();
         if (☃x != null && ☃x.b() instanceof aab) {
            atg ☃xx = zy.bd.a(☃x, this.a.o);

            for (wn ☃xxx : ☃) {
               lf ☃xxxx = (lf)☃xxx;
               ☃xx.a(☃xxxx, ☃x);
               ff ☃xxxxx = zy.bd.c(☃x, this.a.o, ☃xxxx);
               if (☃xxxxx != null) {
                  ☃xxxx.a.a(☃xxxxx);
               }
            }
         }

         this.b();
      }

      if (this.m % this.c == 0 || this.a.ai || this.a.H().a()) {
         if (this.a.m == null) {
            this.v++;
            int ☃ = ns.c(this.a.s * 32.0);
            int ☃x = ns.c(this.a.t * 32.0);
            int ☃xx = ns.c(this.a.u * 32.0);
            int ☃xxxx = ns.d(this.a.y * 256.0F / 360.0F);
            int ☃xxxxx = ns.d(this.a.z * 256.0F / 360.0F);
            int ☃xxxxxx = ☃ - this.d;
            int ☃xxxxxxx = ☃x - this.e;
            int ☃xxxxxxxx = ☃xx - this.f;
            ff ☃xxxxxxxxx = null;
            boolean ☃xxxxxxxxxx = Math.abs(☃xxxxxx) >= 4 || Math.abs(☃xxxxxxx) >= 4 || Math.abs(☃xxxxxxxx) >= 4 || this.m % 60 == 0;
            boolean ☃xxxxxxxxxxx = Math.abs(☃xxxx - this.g) >= 4 || Math.abs(☃xxxxx - this.h) >= 4;
            if (this.m > 0 || this.a instanceof wq) {
               if (☃xxxxxx >= -128
                  && ☃xxxxxx < 128
                  && ☃xxxxxxx >= -128
                  && ☃xxxxxxx < 128
                  && ☃xxxxxxxx >= -128
                  && ☃xxxxxxxx < 128
                  && this.v <= 400
                  && !this.x
                  && this.y == this.a.C) {
                  if ((!☃xxxxxxxxxx || !☃xxxxxxxxxxx) && !(this.a instanceof wq)) {
                     if (☃xxxxxxxxxx) {
                        ☃xxxxxxxxx = new gv.a(this.a.F(), (byte)☃xxxxxx, (byte)☃xxxxxxx, (byte)☃xxxxxxxx, this.a.C);
                     } else if (☃xxxxxxxxxxx) {
                        ☃xxxxxxxxx = new gv.c(this.a.F(), (byte)☃xxxx, (byte)☃xxxxx, this.a.C);
                     }
                  } else {
                     ☃xxxxxxxxx = new gv.b(this.a.F(), (byte)☃xxxxxx, (byte)☃xxxxxxx, (byte)☃xxxxxxxx, (byte)☃xxxx, (byte)☃xxxxx, this.a.C);
                  }
               } else {
                  this.y = this.a.C;
                  this.v = 0;
                  ☃xxxxxxxxx = new hz(this.a.F(), ☃, ☃x, ☃xx, (byte)☃xxxx, (byte)☃xxxxx, this.a.C);
               }
            }

            if (this.u) {
               double ☃xxxxxxxxxxxx = this.a.v - this.j;
               double ☃xxxxxxxxxxxxx = this.a.w - this.k;
               double ☃xxxxxxxxxxxxxx = this.a.x - this.l;
               double ☃xxxxxxxxxxxxxxx = 0.02;
               double ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxx * ☃xxxxxxxxxxxxx + ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx;
               if (☃xxxxxxxxxxxxxxxx > ☃xxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx || ☃xxxxxxxxxxxxxxxx > 0.0 && this.a.v == 0.0 && this.a.w == 0.0 && this.a.x == 0.0) {
                  this.j = this.a.v;
                  this.k = this.a.w;
                  this.l = this.a.x;
                  this.a(new hm(this.a.F(), this.j, this.k, this.l));
               }
            }

            if (☃xxxxxxxxx != null) {
               this.a(☃xxxxxxxxx);
            }

            this.b();
            if (☃xxxxxxxxxx) {
               this.d = ☃;
               this.e = ☃x;
               this.f = ☃xx;
            }

            if (☃xxxxxxxxxxx) {
               this.g = ☃xxxx;
               this.h = ☃xxxxx;
            }

            this.x = false;
         } else {
            int ☃xxxxxxxxxxxx = ns.d(this.a.y * 256.0F / 360.0F);
            int ☃xxxxxxxxxxxxx = ns.d(this.a.z * 256.0F / 360.0F);
            boolean ☃xxxxxxxxxxxxxx = Math.abs(☃xxxxxxxxxxxx - this.g) >= 4 || Math.abs(☃xxxxxxxxxxxxx - this.h) >= 4;
            if (☃xxxxxxxxxxxxxx) {
               this.a(new gv.c(this.a.F(), (byte)☃xxxxxxxxxxxx, (byte)☃xxxxxxxxxxxxx, this.a.C));
               this.g = ☃xxxxxxxxxxxx;
               this.h = ☃xxxxxxxxxxxxx;
            }

            this.d = ns.c(this.a.s * 32.0);
            this.e = ns.c(this.a.t * 32.0);
            this.f = ns.c(this.a.u * 32.0);
            this.b();
            this.x = true;
         }

         int ☃xxxxxxxxxxxx = ns.d(this.a.aC() * 256.0F / 360.0F);
         if (Math.abs(☃xxxxxxxxxxxx - this.i) >= 4) {
            this.a(new hf(this.a, (byte)☃xxxxxxxxxxxx));
            this.i = ☃xxxxxxxxxxxx;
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
      pz ☃ = this.a.H();
      if (☃.a()) {
         this.b(new hk(this.a.F(), ☃, false));
      }

      if (this.a instanceof pr) {
         qi ☃x = (qi)((pr)this.a).by();
         Set<qc> ☃xx = ☃x.b();
         if (!☃xx.isEmpty()) {
            this.b(new ia(this.a.F(), ☃xx));
         }

         ☃xx.clear();
      }
   }

   public void a(ff var1) {
      for (lf ☃ : this.o) {
         ☃.a.a(☃);
      }
   }

   public void b(ff var1) {
      this.a(☃);
      if (this.a instanceof lf) {
         ((lf)this.a).a.a(☃);
      }
   }

   public void a() {
      for (lf ☃ : this.o) {
         ☃.d(this.a);
      }
   }

   public void a(lf var1) {
      if (this.o.contains(☃)) {
         ☃.d(this.a);
         this.o.remove(☃);
      }
   }

   public void b(lf var1) {
      if (☃ != this.a) {
         if (this.c(☃)) {
            if (!this.o.contains(☃) && (this.e(☃) || this.a.n)) {
               this.o.add(☃);
               ff ☃ = this.c();
               ☃.a.a(☃);
               if (!this.a.H().d()) {
                  ☃.a.a(new hk(this.a.F(), this.a.H(), true));
               }

               dn ☃x = this.a.aV();
               if (☃x != null) {
                  ☃.a.a(new gj(this.a.F(), ☃x));
               }

               if (this.a instanceof pr) {
                  qi ☃xx = (qi)((pr)this.a).by();
                  Collection<qc> ☃xxx = ☃xx.c();
                  if (!☃xxx.isEmpty()) {
                     ☃.a.a(new ia(this.a.F(), ☃xxx));
                  }
               }

               this.j = this.a.v;
               this.k = this.a.w;
               this.l = this.a.x;
               if (this.u && !(☃ instanceof fn)) {
                  ☃.a.a(new hm(this.a.F(), this.a.v, this.a.w, this.a.x));
               }

               if (this.a.m != null) {
                  ☃.a.a(new hl(0, this.a, this.a.m));
               }

               if (this.a instanceof ps && ((ps)this.a).cd() != null) {
                  ☃.a.a(new hl(1, this.a, ((ps)this.a).cd()));
               }

               if (this.a instanceof pr) {
                  for (int ☃xx = 0; ☃xx < 5; ☃xx++) {
                     zx ☃xxx = ((pr)this.a).p(☃xx);
                     if (☃xxx != null) {
                        ☃.a.a(new hn(this.a.F(), ☃xx, ☃xxx));
                     }
                  }
               }

               if (this.a instanceof wn) {
                  wn ☃xxx = (wn)this.a;
                  if (☃xxx.bJ()) {
                     ☃.a.a(new ha(☃xxx, new cj(this.a)));
                  }
               }

               if (this.a instanceof pr) {
                  pr ☃xxx = (pr)this.a;

                  for (pf ☃xxxx : ☃xxx.bl()) {
                     ☃.a.a(new ib(this.a.F(), ☃xxxx));
                  }
               }
            }
         } else if (this.o.contains(☃)) {
            this.o.remove(☃);
            ☃.d(this.a);
         }
      }
   }

   public boolean c(lf var1) {
      double ☃ = ☃.s - this.d / 32;
      double ☃x = ☃.u - this.f / 32;
      return ☃ >= -this.b && ☃ <= this.b && ☃x >= -this.b && ☃x <= this.b && this.a.a(☃);
   }

   private boolean e(lf var1) {
      return ☃.u().t().a(☃, this.a.ae, this.a.ag);
   }

   public void b(List<wn> var1) {
      for (int ☃ = 0; ☃ < ☃.size(); ☃++) {
         this.b((lf)☃.get(☃));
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
         va ☃ = (va)this.a;
         return new fk(this.a, 10, ☃.s().a());
      } else if (this.a instanceof ux) {
         return new fk(this.a, 1);
      } else if (this.a instanceof pi) {
         this.i = ns.d(this.a.aC() * 256.0F / 360.0F);
         return new fn((pr)this.a);
      } else if (this.a instanceof ur) {
         pk ☃ = ((ur)this.a).b;
         return new fk(this.a, 90, ☃ != null ? ☃.F() : this.a.F());
      } else if (this.a instanceof wq) {
         pk ☃ = ((wq)this.a).c;
         return new fk(this.a, 60, ☃ != null ? ☃.F() : this.a.F());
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
         ws ☃ = (ws)this.a;
         fk ☃x = null;
         int ☃xx = 63;
         if (this.a instanceof ww) {
            ☃xx = 64;
         } else if (this.a instanceof xd) {
            ☃xx = 66;
         }

         if (☃.a != null) {
            ☃x = new fk(this.a, ☃xx, ((ws)this.a).a.F());
         } else {
            ☃x = new fk(this.a, ☃xx, 0);
         }

         ☃x.d((int)(☃.b * 8000.0));
         ☃x.e((int)(☃.c * 8000.0));
         ☃x.f((int)(☃.d * 8000.0));
         return ☃x;
      } else if (this.a instanceof wz) {
         return new fk(this.a, 62);
      } else if (this.a instanceof vj) {
         return new fk(this.a, 50);
      } else if (this.a instanceof uf) {
         return new fk(this.a, 51);
      } else if (this.a instanceof uy) {
         uy ☃xxx = (uy)this.a;
         return new fk(this.a, 70, afh.f(☃xxx.l()));
      } else if (this.a instanceof um) {
         return new fk(this.a, 78);
      } else if (this.a instanceof uq) {
         return new fo((uq)this.a);
      } else if (this.a instanceof uo) {
         uo ☃xxx = (uo)this.a;
         fk ☃xxxx = new fk(this.a, 71, ☃xxx.b.b());
         cj ☃xxxxx = ☃xxx.n();
         ☃xxxx.a(ns.d((float)(☃xxxxx.n() * 32)));
         ☃xxxx.b(ns.d((float)(☃xxxxx.o() * 32)));
         ☃xxxx.c(ns.d((float)(☃xxxxx.p() * 32)));
         return ☃xxxx;
      } else if (this.a instanceof up) {
         up ☃xxx = (up)this.a;
         fk ☃xxxx = new fk(this.a, 77);
         cj ☃xxxxx = ☃xxx.n();
         ☃xxxx.a(ns.d((float)(☃xxxxx.n() * 32)));
         ☃xxxx.b(ns.d((float)(☃xxxxx.o() * 32)));
         ☃xxxx.c(ns.d((float)(☃xxxxx.p() * 32)));
         return ☃xxxx;
      } else if (this.a instanceof pp) {
         return new fl((pp)this.a);
      } else {
         throw new IllegalArgumentException("Don't know how to add " + this.a.getClass() + "!");
      }
   }

   public void d(lf var1) {
      if (this.o.contains(☃)) {
         this.o.remove(☃);
         ☃.d(this.a);
      }
   }
}
