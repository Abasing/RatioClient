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
      this.a = snowman;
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
      this.k.put(uo.class, new bjg(this, snowman));
      this.k.put(up.class, new bjj(this));
      this.k.put(wq.class, new bih(this));
      this.k.put(wx.class, new bkc<>(this, zy.aD, snowman));
      this.k.put(xa.class, new bkc<>(this, zy.bu, snowman));
      this.k.put(wr.class, new bkc<>(this, zy.bH, snowman));
      this.k.put(wz.class, new bkc<>(this, zy.aP, snowman));
      this.k.put(xc.class, new bkd(this, snowman));
      this.k.put(xb.class, new bkc<>(this, zy.bK, snowman));
      this.k.put(wt.class, new bkc<>(this, zy.cb, snowman));
      this.k.put(wu.class, new biy(this, 2.0F));
      this.k.put(ww.class, new biy(this, 0.5F));
      this.k.put(xd.class, new bkk(this));
      this.k.put(uz.class, new bjf(this, snowman));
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
      this.o = snowman;
      this.p = snowman;
      this.q = snowman;
   }

   public <T extends pk> biv<T> a(Class<? extends pk> var1) {
      biv<? extends pk> snowman = this.k.get(snowman);
      if (snowman == null && snowman != pk.class) {
         snowman = this.a((Class<? extends pk>)snowman.getSuperclass());
         this.k.put(snowman, snowman);
      }

      return (biv<T>)snowman;
   }

   public <T extends pk> biv<T> a(pk var1) {
      if (snowman instanceof bet) {
         String snowman = ((bet)snowman).l();
         bln snowmanx = this.l.get(snowman);
         return snowmanx != null ? snowmanx : this.m;
      } else {
         return this.a((Class<? extends pk>)snowman.getClass());
      }
   }

   public void a(adm var1, avn var2, pk var3, pk var4, avh var5, float var6) {
      this.b = snowman;
      this.g = snowman;
      this.c = snowman;
      this.d = snowman;
      this.n = snowman;
      if (snowman instanceof pr && ((pr)snowman).bJ()) {
         alz snowman = snowman.p(new cj(snowman));
         afh snowmanx = snowman.c();
         if (snowmanx == afi.C) {
            int snowmanxx = snowman.b(afg.O).b();
            this.e = snowmanxx * 90 + 180;
            this.f = 0.0F;
         }
      } else {
         this.e = snowman.A + (snowman.y - snowman.A) * snowman;
         this.f = snowman.B + (snowman.z - snowman.B) * snowman;
      }

      if (snowman.aB == 2) {
         this.e += 180.0F;
      }

      this.h = snowman.P + (snowman.s - snowman.P) * snowman;
      this.i = snowman.Q + (snowman.t - snowman.Q) * snowman;
      this.j = snowman.R + (snowman.u - snowman.R) * snowman;
   }

   public void a(float var1) {
      this.e = snowman;
   }

   public boolean a() {
      return this.s;
   }

   public void a(boolean var1) {
      this.s = snowman;
   }

   public void b(boolean var1) {
      this.t = snowman;
   }

   public boolean b() {
      return this.t;
   }

   public boolean a(pk var1, float var2) {
      return this.a(snowman, snowman, false);
   }

   public boolean a(pk var1, bia var2, double var3, double var5, double var7) {
      biv<pk> snowman = this.a(snowman);
      return snowman != null && snowman.a(snowman, snowman, snowman, snowman, snowman);
   }

   public boolean a(pk var1, float var2, boolean var3) {
      if (snowman.W == 0) {
         snowman.P = snowman.s;
         snowman.Q = snowman.t;
         snowman.R = snowman.u;
      }

      double snowman = snowman.P + (snowman.s - snowman.P) * snowman;
      double snowmanx = snowman.Q + (snowman.t - snowman.Q) * snowman;
      double snowmanxx = snowman.R + (snowman.u - snowman.R) * snowman;
      float snowmanxxx = snowman.A + (snowman.y - snowman.A) * snowman;
      int snowmanxxxx = snowman.b(snowman);
      if (snowman.at()) {
         snowmanxxxx = 15728880;
      }

      int snowmanxxxxx = snowmanxxxx % 65536;
      int snowmanxxxxxx = snowmanxxxx / 65536;
      bqs.a(bqs.r, snowmanxxxxx / 1.0F, snowmanxxxxxx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      return this.a(snowman, snowman - this.o, snowmanx - this.p, snowmanxx - this.q, snowmanxxx, snowman, snowman);
   }

   public void b(pk var1, float var2) {
      double snowman = snowman.P + (snowman.s - snowman.P) * snowman;
      double snowmanx = snowman.Q + (snowman.t - snowman.Q) * snowman;
      double snowmanxx = snowman.R + (snowman.u - snowman.R) * snowman;
      biv<pk> snowmanxxx = this.a(snowman);
      if (snowmanxxx != null && this.a != null) {
         int snowmanxxxx = snowman.b(snowman);
         int snowmanxxxxx = snowmanxxxx % 65536;
         int snowmanxxxxxx = snowmanxxxx / 65536;
         bqs.a(bqs.r, snowmanxxxxx / 1.0F, snowmanxxxxxx / 1.0F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         snowmanxxx.a(snowman, snowman - this.o, snowmanx - this.p, snowmanxx - this.q);
      }
   }

   public boolean a(pk var1, double var2, double var4, double var6, float var8, float var9) {
      return this.a(snowman, snowman, snowman, snowman, snowman, snowman, false);
   }

   public boolean a(pk var1, double var2, double var4, double var6, float var8, float var9, boolean var10) {
      biv<pk> snowman = null;

      try {
         snowman = this.a(snowman);
         if (snowman != null && this.a != null) {
            try {
               if (snowman instanceof bjl) {
                  ((bjl)snowman).a(this.r);
               }

               snowman.a(snowman, snowman, snowman, snowman, snowman, snowman);
            } catch (Throwable var18) {
               throw new e(b.a(var18, "Rendering entity in world"));
            }

            try {
               if (!this.r) {
                  snowman.b(snowman, snowman, snowman, snowman, snowman, snowman);
               }
            } catch (Throwable var17) {
               throw new e(b.a(var17, "Post-rendering entity in world"));
            }

            if (this.t && !snowman.ax() && !snowman) {
               try {
                  this.b(snowman, snowman, snowman, snowman, snowman, snowman);
               } catch (Throwable var16) {
                  throw new e(b.a(var16, "Rendering entity hitbox in world"));
               }
            }
         } else if (this.a != null) {
            return false;
         }

         return true;
      } catch (Throwable var19) {
         b snowmanx = b.a(var19, "Rendering entity in world");
         c snowmanxx = snowmanx.a("Entity being rendered");
         snowman.a(snowmanxx);
         c snowmanxxx = snowmanx.a("Renderer details");
         snowmanxxx.a("Assigned renderer", snowman);
         snowmanxxx.a("Location", c.a(snowman, snowman, snowman));
         snowmanxxx.a("Rotation", snowman);
         snowmanxxx.a("Delta", snowman);
         throw new e(snowmanx);
      }
   }

   private void b(pk var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.a(false);
      bfl.x();
      bfl.f();
      bfl.p();
      bfl.k();
      float snowman = snowman.J / 2.0F;
      aug snowmanx = snowman.aR();
      aug snowmanxx = new aug(snowmanx.a - snowman.s + snowman, snowmanx.b - snowman.t + snowman, snowmanx.c - snowman.u + snowman, snowmanx.d - snowman.s + snowman, snowmanx.e - snowman.t + snowman, snowmanx.f - snowman.u + snowman);
      bfr.a(snowmanxx, 255, 255, 255, 255);
      if (snowman instanceof pr) {
         float snowmanxxx = 0.01F;
         bfr.a(new aug(snowman - snowman, snowman + snowman.aS() - 0.01F, snowman - snowman, snowman + snowman, snowman + snowman.aS() + 0.01F, snowman + snowman), 255, 0, 0, 255);
      }

      bfx snowmanxxx = bfx.a();
      bfd snowmanxxxx = snowmanxxx.c();
      aui snowmanxxxxx = snowman.d(snowman);
      snowmanxxxx.a(3, bms.f);
      snowmanxxxx.b(snowman, snowman + snowman.aS(), snowman).b(0, 0, 255, 255).d();
      snowmanxxxx.b(snowman + snowmanxxxxx.a * 2.0, snowman + snowman.aS() + snowmanxxxxx.b * 2.0, snowman + snowmanxxxxx.c * 2.0).b(0, 0, 255, 255).d();
      snowmanxxx.b();
      bfl.w();
      bfl.e();
      bfl.o();
      bfl.k();
      bfl.a(true);
   }

   public void a(adm var1) {
      this.b = snowman;
   }

   public double b(double var1, double var3, double var5) {
      double snowman = snowman - this.h;
      double snowmanx = snowman - this.i;
      double snowmanxx = snowman - this.j;
      return snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
   }

   public avn c() {
      return this.n;
   }

   public void c(boolean var1) {
      this.r = snowman;
   }
}
