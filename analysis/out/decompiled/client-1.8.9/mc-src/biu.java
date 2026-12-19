import com.google.common.collect.Maps;
import java.util.Map;

public class biu {
   private Map<Class<? extends pk>, biv<? extends pk>> k = Maps.newHashMap();
   private Map<String, bln> l = Maps.newHashMap();
   private bln m;
   private avn n;
   private double o;
   private double p;
   private double q;
   public bmj a;
   public adm b;
   public pk c;
   public pk d;
   public float e;
   public float f;
   public avh g;
   public double h;
   public double i;
   public double j;
   private boolean r = false;
   private boolean s = true;
   private boolean t = false;

   public biu(bmj var1, bjh var2) {
      this.a = ☃;
      this.k.put(vm.class, new bil(this));
      this.k.put(wc.class, new bka(this));
      this.k.put(tt.class, new bjs(this, new bbq(), 0.7F));
      this.k.put(tv.class, new bjv(this, new bbw(), 0.7F));
      this.k.put(to.class, new bin(this, new bbb(), 0.7F));
      this.k.put(tr.class, new bjp(this, new bbb(), 0.7F));
      this.k.put(ua.class, new bkl(this, new bcm(), 0.5F));
      this.k.put(tn.class, new bim(this, new bba(), 0.3F));
      this.k.put(ts.class, new bjq(this, new bbp(), 0.4F));
      this.k.put(tu.class, new bju(this, new bbu(), 0.3F));
      this.k.put(vz.class, new bjw(this));
      this.k.put(vp.class, new bit(this));
      this.k.put(vn.class, new bio(this));
      this.k.put(vo.class, new bis(this));
      this.k.put(tw.class, new bjz(this));
      this.k.put(wa.class, new bjx(this));
      this.k.put(wd.class, new bki(this));
      this.k.put(vl.class, new bij(this));
      this.k.put(vw.class, new bjt(this));
      this.k.put(we.class, new bkm(this));
      this.k.put(wb.class, new bjy(this, new bcc(16), 0.25F));
      this.k.put(vu.class, new bji(this));
      this.k.put(vs.class, new bjb(this, new bcn(), 0.5F, 6.0F));
      this.k.put(vr.class, new bja(this));
      this.k.put(tx.class, new bkb(this, new bcf(), 0.7F));
      this.k.put(wi.class, new bkh(this));
      this.k.put(ty.class, new bkg(this));
      this.k.put(tk.class, new bii(this));
      this.k.put(vt.class, new bjc(this));
      this.k.put(ug.class, new bir(this));
      this.k.put(uf.class, new biq(this));
      this.k.put(uk.class, new bkj(this));
      this.k.put(pk.class, new bip(this));
      this.k.put(uq.class, new bjr(this));
      this.k.put(uo.class, new bjg(this, ☃));
      this.k.put(up.class, new bjj(this));
      this.k.put(wq.class, new bih(this));
      this.k.put(wx.class, new bkc<>(this, zy.aD, ☃));
      this.k.put(xa.class, new bkc<>(this, zy.bu, ☃));
      this.k.put(wr.class, new bkc<>(this, zy.bH, ☃));
      this.k.put(wz.class, new bkc<>(this, zy.aP, ☃));
      this.k.put(xc.class, new bkd(this, ☃));
      this.k.put(xb.class, new bkc<>(this, zy.bK, ☃));
      this.k.put(wt.class, new bkc<>(this, zy.cb, ☃));
      this.k.put(wu.class, new biy(this, 2.0F));
      this.k.put(ww.class, new biy(this, 0.5F));
      this.k.put(xd.class, new bkk(this));
      this.k.put(uz.class, new bjf(this, ☃));
      this.k.put(pp.class, new biw(this));
      this.k.put(vj.class, new bkf(this));
      this.k.put(uy.class, new bix(this));
      this.k.put(um.class, new big(this));
      this.k.put(vi.class, new bke(this));
      this.k.put(vh.class, new bjn(this));
      this.k.put(va.class, new bjm(this));
      this.k.put(ux.class, new bik(this));
      this.k.put(ur.class, new biz(this));
      this.k.put(tp.class, new bjd(this, new bbh(), 0.75F));
      this.k.put(uv.class, new bjk(this));
      this.m = new bln(this);
      this.l.put("default", this.m);
      this.l.put("slim", new bln(this, true));
   }

   public void a(double var1, double var3, double var5) {
      this.o = ☃;
      this.p = ☃;
      this.q = ☃;
   }

   public <T extends pk> biv<T> a(Class<? extends pk> var1) {
      biv<? extends pk> ☃ = this.k.get(☃);
      if (☃ == null && ☃ != pk.class) {
         ☃ = this.a((Class<? extends pk>)☃.getSuperclass());
         this.k.put(☃, ☃);
      }

      return (biv<T>)☃;
   }

   public <T extends pk> biv<T> a(pk var1) {
      if (☃ instanceof bet) {
         String ☃ = ((bet)☃).l();
         bln ☃x = this.l.get(☃);
         return ☃x != null ? ☃x : this.m;
      } else {
         return this.a((Class<? extends pk>)☃.getClass());
      }
   }

   public void a(adm var1, avn var2, pk var3, pk var4, avh var5, float var6) {
      this.b = ☃;
      this.g = ☃;
      this.c = ☃;
      this.d = ☃;
      this.n = ☃;
      if (☃ instanceof pr && ((pr)☃).bJ()) {
         alz ☃ = ☃.p(new cj(☃));
         afh ☃x = ☃.c();
         if (☃x == afi.C) {
            int ☃xx = ☃.b(afg.O).b();
            this.e = ☃xx * 90 + 180;
            this.f = 0.0F;
         }
      } else {
         this.e = ☃.A + (☃.y - ☃.A) * ☃;
         this.f = ☃.B + (☃.z - ☃.B) * ☃;
      }

      if (☃.aB == 2) {
         this.e += 180.0F;
      }

      this.h = ☃.P + (☃.s - ☃.P) * ☃;
      this.i = ☃.Q + (☃.t - ☃.Q) * ☃;
      this.j = ☃.R + (☃.u - ☃.R) * ☃;
   }

   public void a(float var1) {
      this.e = ☃;
   }

   public boolean a() {
      return this.s;
   }

   public void a(boolean var1) {
      this.s = ☃;
   }

   public void b(boolean var1) {
      this.t = ☃;
   }

   public boolean b() {
      return this.t;
   }

   public boolean a(pk var1, float var2) {
      return this.a(☃, ☃, false);
   }

   public boolean a(pk var1, bia var2, double var3, double var5, double var7) {
      biv<pk> ☃ = this.a(☃);
      return ☃ != null && ☃.a(☃, ☃, ☃, ☃, ☃);
   }

   public boolean a(pk var1, float var2, boolean var3) {
      if (☃.W == 0) {
         ☃.P = ☃.s;
         ☃.Q = ☃.t;
         ☃.R = ☃.u;
      }

      double ☃ = ☃.P + (☃.s - ☃.P) * ☃;
      double ☃x = ☃.Q + (☃.t - ☃.Q) * ☃;
      double ☃xx = ☃.R + (☃.u - ☃.R) * ☃;
      float ☃xxx = ☃.A + (☃.y - ☃.A) * ☃;
      int ☃xxxx = ☃.b(☃);
      if (☃.at()) {
         ☃xxxx = 15728880;
      }

      int ☃xxxxx = ☃xxxx % 65536;
      int ☃xxxxxx = ☃xxxx / 65536;
      bqs.a(bqs.r, ☃xxxxx / 1.0F, ☃xxxxxx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      return this.a(☃, ☃ - this.o, ☃x - this.p, ☃xx - this.q, ☃xxx, ☃, ☃);
   }

   public void b(pk var1, float var2) {
      double ☃ = ☃.P + (☃.s - ☃.P) * ☃;
      double ☃x = ☃.Q + (☃.t - ☃.Q) * ☃;
      double ☃xx = ☃.R + (☃.u - ☃.R) * ☃;
      biv<pk> ☃xxx = this.a(☃);
      if (☃xxx != null && this.a != null) {
         int ☃xxxx = ☃.b(☃);
         int ☃xxxxx = ☃xxxx % 65536;
         int ☃xxxxxx = ☃xxxx / 65536;
         bqs.a(bqs.r, ☃xxxxx / 1.0F, ☃xxxxxx / 1.0F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         ☃xxx.a(☃, ☃ - this.o, ☃x - this.p, ☃xx - this.q);
      }
   }

   public boolean a(pk var1, double var2, double var4, double var6, float var8, float var9) {
      return this.a(☃, ☃, ☃, ☃, ☃, ☃, false);
   }

   public boolean a(pk var1, double var2, double var4, double var6, float var8, float var9, boolean var10) {
      biv<pk> ☃ = null;

      try {
         ☃ = this.a(☃);
         if (☃ != null && this.a != null) {
            try {
               if (☃ instanceof bjl) {
                  ((bjl)☃).a(this.r);
               }

               ☃.a(☃, ☃, ☃, ☃, ☃, ☃);
            } catch (Throwable var18) {
               throw new e(b.a(var18, "Rendering entity in world"));
            }

            try {
               if (!this.r) {
                  ☃.b(☃, ☃, ☃, ☃, ☃, ☃);
               }
            } catch (Throwable var17) {
               throw new e(b.a(var17, "Post-rendering entity in world"));
            }

            if (this.t && !☃.ax() && !☃) {
               try {
                  this.b(☃, ☃, ☃, ☃, ☃, ☃);
               } catch (Throwable var16) {
                  throw new e(b.a(var16, "Rendering entity hitbox in world"));
               }
            }
         } else if (this.a != null) {
            return false;
         }

         return true;
      } catch (Throwable var19) {
         b ☃x = b.a(var19, "Rendering entity in world");
         c ☃xx = ☃x.a("Entity being rendered");
         ☃.a(☃xx);
         c ☃xxx = ☃x.a("Renderer details");
         ☃xxx.a("Assigned renderer", ☃);
         ☃xxx.a("Location", c.a(☃, ☃, ☃));
         ☃xxx.a("Rotation", ☃);
         ☃xxx.a("Delta", ☃);
         throw new e(☃x);
      }
   }

   private void b(pk var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.a(false);
      bfl.x();
      bfl.f();
      bfl.p();
      bfl.k();
      float ☃ = ☃.J / 2.0F;
      aug ☃x = ☃.aR();
      aug ☃xx = new aug(☃x.a - ☃.s + ☃, ☃x.b - ☃.t + ☃, ☃x.c - ☃.u + ☃, ☃x.d - ☃.s + ☃, ☃x.e - ☃.t + ☃, ☃x.f - ☃.u + ☃);
      bfr.a(☃xx, 255, 255, 255, 255);
      if (☃ instanceof pr) {
         float ☃xxx = 0.01F;
         bfr.a(new aug(☃ - ☃, ☃ + ☃.aS() - 0.01F, ☃ - ☃, ☃ + ☃, ☃ + ☃.aS() + 0.01F, ☃ + ☃), 255, 0, 0, 255);
      }

      bfx ☃xxx = bfx.a();
      bfd ☃xxxx = ☃xxx.c();
      aui ☃xxxxx = ☃.d(☃);
      ☃xxxx.a(3, bms.f);
      ☃xxxx.b(☃, ☃ + ☃.aS(), ☃).b(0, 0, 255, 255).d();
      ☃xxxx.b(☃ + ☃xxxxx.a * 2.0, ☃ + ☃.aS() + ☃xxxxx.b * 2.0, ☃ + ☃xxxxx.c * 2.0).b(0, 0, 255, 255).d();
      ☃xxx.b();
      bfl.w();
      bfl.e();
      bfl.o();
      bfl.k();
      bfl.a(true);
   }

   public void a(adm var1) {
      this.b = ☃;
   }

   public double b(double var1, double var3, double var5) {
      double ☃ = ☃ - this.h;
      double ☃x = ☃ - this.i;
      double ☃xx = ☃ - this.j;
      return ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
   }

   public avn c() {
      return this.n;
   }

   public void c(boolean var1) {
      this.r = ☃;
   }
}
