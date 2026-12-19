import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class bfr implements ado, bnj {
   private static final Logger b = LogManager.getLogger();
   private static final jy c = new jy("textures/environment/moon_phases.png");
   private static final jy d = new jy("textures/environment/sun.png");
   private static final jy e = new jy("textures/environment/clouds.png");
   private static final jy f = new jy("textures/environment/end_sky.png");
   private static final jy g = new jy("textures/misc/forcefield.png");
   private final ave h;
   private final bmj i;
   private final biu j;
   private bdb k;
   private Set<bht> l = Sets.newLinkedHashSet();
   private List<bfr.a> m = Lists.newArrayListWithCapacity(69696);
   private final Set<akw> n = Sets.newHashSet();
   private bga o;
   private int p = -1;
   private int q = -1;
   private int r = -1;
   private bmu s;
   private bmt t;
   private bmt u;
   private bmt v;
   private int w;
   private final Map<Integer, kw> x = Maps.newHashMap();
   private final Map<cj, bpj> y = Maps.newHashMap();
   private final bmi[] z = new bmi[10];
   private bfw A;
   private blr B;
   private double C = Double.MIN_VALUE;
   private double D = Double.MIN_VALUE;
   private double E = Double.MIN_VALUE;
   private int F = Integer.MIN_VALUE;
   private int G = Integer.MIN_VALUE;
   private int H = Integer.MIN_VALUE;
   private double I = Double.MIN_VALUE;
   private double J = Double.MIN_VALUE;
   private double K = Double.MIN_VALUE;
   private double L = Double.MIN_VALUE;
   private double M = Double.MIN_VALUE;
   private final bho N = new bho();
   private bfh O;
   private int P = -1;
   private int Q = 2;
   private int R;
   private int S;
   private int T;
   private boolean U = false;
   private bid V;
   private final Vector4f[] W = new Vector4f[8];
   private final bqr X = new bqr();
   private boolean Y = false;
   bhu a;
   private double Z;
   private double aa;
   private double ab;
   private boolean ac = true;

   public bfr(ave var1) {
      this.h = snowman;
      this.j = snowman.af();
      this.i = snowman.P();
      this.i.a(g);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      bfl.i(0);
      this.n();
      this.Y = bqs.f();
      if (this.Y) {
         this.O = new bfy();
         this.a = new bhv();
      } else {
         this.O = new bft();
         this.a = new bhr();
      }

      this.s = new bmu();
      this.s.a(new bmv(0, bmv.a.a, bmv.b.a, 3));
      this.q();
      this.p();
      this.o();
   }

   @Override
   public void a(bni var1) {
      this.n();
   }

   private void n() {
      bmh snowman = this.h.T();

      for (int snowmanx = 0; snowmanx < this.z.length; snowmanx++) {
         this.z[snowmanx] = snowman.a("minecraft:blocks/destroy_stage_" + snowmanx);
      }
   }

   public void b() {
      if (bqs.O) {
         if (blu.b() == null) {
            blu.a();
         }

         jy snowman = new jy("shaders/post/entity_outline.json");

         try {
            this.B = new blr(this.h.P(), this.h.Q(), this.h.b(), snowman);
            this.B.a(this.h.d, this.h.e);
            this.A = this.B.a("final");
         } catch (IOException var3) {
            b.warn("Failed to load shader: " + snowman, var3);
            this.B = null;
            this.A = null;
         } catch (JsonSyntaxException var4) {
            b.warn("Failed to load shader: " + snowman, var4);
            this.B = null;
            this.A = null;
         }
      } else {
         this.B = null;
         this.A = null;
      }
   }

   public void c() {
      if (this.d()) {
         bfl.l();
         bfl.a(770, 771, 0, 1);
         this.A.a(this.h.d, this.h.e, false);
         bfl.k();
      }
   }

   protected boolean d() {
      return this.A != null && this.B != null && this.h.h != null && this.h.h.v() && this.h.t.ar.d();
   }

   private void o() {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      if (this.v != null) {
         this.v.c();
      }

      if (this.r >= 0) {
         avd.b(this.r);
         this.r = -1;
      }

      if (this.Y) {
         this.v = new bmt(this.s);
         this.a(snowmanx, -16.0F, true);
         snowmanx.e();
         snowmanx.b();
         this.v.a(snowmanx.f());
      } else {
         this.r = avd.a(1);
         GL11.glNewList(this.r, 4864);
         this.a(snowmanx, -16.0F, true);
         snowman.b();
         GL11.glEndList();
      }
   }

   private void p() {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      if (this.u != null) {
         this.u.c();
      }

      if (this.q >= 0) {
         avd.b(this.q);
         this.q = -1;
      }

      if (this.Y) {
         this.u = new bmt(this.s);
         this.a(snowmanx, 16.0F, false);
         snowmanx.e();
         snowmanx.b();
         this.u.a(snowmanx.f());
      } else {
         this.q = avd.a(1);
         GL11.glNewList(this.q, 4864);
         this.a(snowmanx, 16.0F, false);
         snowman.b();
         GL11.glEndList();
      }
   }

   private void a(bfd var1, float var2, boolean var3) {
      int snowman = 64;
      int snowmanx = 6;
      snowman.a(7, bms.e);

      for (int snowmanxx = -384; snowmanxx <= 384; snowmanxx += 64) {
         for (int snowmanxxx = -384; snowmanxxx <= 384; snowmanxxx += 64) {
            float snowmanxxxx = snowmanxx;
            float snowmanxxxxx = snowmanxx + 64;
            if (snowman) {
               snowmanxxxxx = snowmanxx;
               snowmanxxxx = snowmanxx + 64;
            }

            snowman.b((double)snowmanxxxx, (double)snowman, (double)snowmanxxx).d();
            snowman.b((double)snowmanxxxxx, (double)snowman, (double)snowmanxxx).d();
            snowman.b((double)snowmanxxxxx, (double)snowman, (double)(snowmanxxx + 64)).d();
            snowman.b((double)snowmanxxxx, (double)snowman, (double)(snowmanxxx + 64)).d();
         }
      }
   }

   private void q() {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      if (this.t != null) {
         this.t.c();
      }

      if (this.p >= 0) {
         avd.b(this.p);
         this.p = -1;
      }

      if (this.Y) {
         this.t = new bmt(this.s);
         this.a(snowmanx);
         snowmanx.e();
         snowmanx.b();
         this.t.a(snowmanx.f());
      } else {
         this.p = avd.a(1);
         bfl.E();
         GL11.glNewList(this.p, 4864);
         this.a(snowmanx);
         snowman.b();
         GL11.glEndList();
         bfl.F();
      }
   }

   private void a(bfd var1) {
      Random snowman = new Random(10842L);
      snowman.a(7, bms.e);

      for (int snowmanx = 0; snowmanx < 1500; snowmanx++) {
         double snowmanxx = snowman.nextFloat() * 2.0F - 1.0F;
         double snowmanxxx = snowman.nextFloat() * 2.0F - 1.0F;
         double snowmanxxxx = snowman.nextFloat() * 2.0F - 1.0F;
         double snowmanxxxxx = 0.15F + snowman.nextFloat() * 0.1F;
         double snowmanxxxxxx = snowmanxx * snowmanxx + snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx;
         if (snowmanxxxxxx < 1.0 && snowmanxxxxxx > 0.01) {
            snowmanxxxxxx = 1.0 / Math.sqrt(snowmanxxxxxx);
            snowmanxx *= snowmanxxxxxx;
            snowmanxxx *= snowmanxxxxxx;
            snowmanxxxx *= snowmanxxxxxx;
            double snowmanxxxxxxx = snowmanxx * 100.0;
            double snowmanxxxxxxxx = snowmanxxx * 100.0;
            double snowmanxxxxxxxxx = snowmanxxxx * 100.0;
            double snowmanxxxxxxxxxx = Math.atan2(snowmanxx, snowmanxxxx);
            double snowmanxxxxxxxxxxx = Math.sin(snowmanxxxxxxxxxx);
            double snowmanxxxxxxxxxxxx = Math.cos(snowmanxxxxxxxxxx);
            double snowmanxxxxxxxxxxxxx = Math.atan2(Math.sqrt(snowmanxx * snowmanxx + snowmanxxxx * snowmanxxxx), snowmanxxx);
            double snowmanxxxxxxxxxxxxxx = Math.sin(snowmanxxxxxxxxxxxxx);
            double snowmanxxxxxxxxxxxxxxx = Math.cos(snowmanxxxxxxxxxxxxx);
            double snowmanxxxxxxxxxxxxxxxx = snowman.nextDouble() * Math.PI * 2.0;
            double snowmanxxxxxxxxxxxxxxxxx = Math.sin(snowmanxxxxxxxxxxxxxxxx);
            double snowmanxxxxxxxxxxxxxxxxxx = Math.cos(snowmanxxxxxxxxxxxxxxxx);

            for (int snowmanxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxx++) {
               double snowmanxxxxxxxxxxxxxxxxxxxx = 0.0;
               double snowmanxxxxxxxxxxxxxxxxxxxxx = ((snowmanxxxxxxxxxxxxxxxxxxx & 2) - 1) * snowmanxxxxx;
               double snowmanxxxxxxxxxxxxxxxxxxxxxx = ((snowmanxxxxxxxxxxxxxxxxxxx + 1 & 2) - 1) * snowmanxxxxx;
               double snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
               double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx + 0.0 * snowmanxxxxxxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 * snowmanxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxx;
               snowman.b(snowmanxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx).d();
            }
         }
      }
   }

   public void a(bdb var1) {
      if (this.k != null) {
         this.k.b(this);
      }

      this.C = Double.MIN_VALUE;
      this.D = Double.MIN_VALUE;
      this.E = Double.MIN_VALUE;
      this.F = Integer.MIN_VALUE;
      this.G = Integer.MIN_VALUE;
      this.H = Integer.MIN_VALUE;
      this.j.a(snowman);
      this.k = snowman;
      if (snowman != null) {
         snowman.a(this);
         this.a();
      }
   }

   public void a() {
      if (this.k != null) {
         this.ac = true;
         afi.t.b(this.h.t.i);
         afi.u.b(this.h.t.i);
         this.P = this.h.t.c;
         boolean snowman = this.Y;
         this.Y = bqs.f();
         if (snowman && !this.Y) {
            this.O = new bft();
            this.a = new bhr();
         } else if (!snowman && this.Y) {
            this.O = new bfy();
            this.a = new bhv();
         }

         if (snowman != this.Y) {
            this.q();
            this.p();
            this.o();
         }

         if (this.o != null) {
            this.o.a();
         }

         this.e();
         synchronized (this.n) {
            this.n.clear();
         }

         this.o = new bga(this.k, this.h.t.c, this, this.a);
         if (this.k != null) {
            pk snowmanx = this.h.ac();
            if (snowmanx != null) {
               this.o.a(snowmanx.s, snowmanx.u);
            }
         }

         this.Q = 2;
      }
   }

   protected void e() {
      this.l.clear();
      this.N.b();
   }

   public void a(int var1, int var2) {
      if (bqs.O) {
         if (this.B != null) {
            this.B.a(snowman, snowman);
         }
      }
   }

   public void a(pk var1, bia var2, float var3) {
      if (this.Q > 0) {
         this.Q--;
      } else {
         double snowman = snowman.p + (snowman.s - snowman.p) * snowman;
         double snowmanx = snowman.q + (snowman.t - snowman.q) * snowman;
         double snowmanxx = snowman.r + (snowman.u - snowman.r) * snowman;
         this.k.B.a("prepare");
         bhc.a.a(this.k, this.h.P(), this.h.k, this.h.ac(), snowman);
         this.j.a(this.k, this.h.k, this.h.ac(), this.h.i, this.h.t, snowman);
         this.R = 0;
         this.S = 0;
         this.T = 0;
         pk snowmanxxx = this.h.ac();
         double snowmanxxxx = snowmanxxx.P + (snowmanxxx.s - snowmanxxx.P) * snowman;
         double snowmanxxxxx = snowmanxxx.Q + (snowmanxxx.t - snowmanxxx.Q) * snowman;
         double snowmanxxxxxx = snowmanxxx.R + (snowmanxxx.u - snowmanxxx.R) * snowman;
         bhc.b = snowmanxxxx;
         bhc.c = snowmanxxxxx;
         bhc.d = snowmanxxxxxx;
         this.j.a(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
         this.h.o.i();
         this.k.B.c("global");
         List<pk> snowmanxxxxxxx = this.k.E();
         this.R = snowmanxxxxxxx.size();

         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < this.k.k.size(); snowmanxxxxxxxx++) {
            pk snowmanxxxxxxxxx = this.k.k.get(snowmanxxxxxxxx);
            this.S++;
            if (snowmanxxxxxxxxx.h(snowman, snowmanx, snowmanxx)) {
               this.j.a(snowmanxxxxxxxxx, snowman);
            }
         }

         if (this.d()) {
            bfl.c(519);
            bfl.n();
            this.A.f();
            this.A.a(false);
            this.k.B.c("entityOutlines");
            avc.a();
            this.j.c(true);

            for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < snowmanxxxxxxx.size(); snowmanxxxxxxxxx++) {
               pk snowmanxxxxxxxxxx = snowmanxxxxxxx.get(snowmanxxxxxxxxx);
               boolean snowmanxxxxxxxxxxx = this.h.ac() instanceof pr && ((pr)this.h.ac()).bJ();
               boolean snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx.h(snowman, snowmanx, snowmanxx)
                  && (snowmanxxxxxxxxxx.ah || snowman.a(snowmanxxxxxxxxxx.aR()) || snowmanxxxxxxxxxx.l == this.h.h)
                  && snowmanxxxxxxxxxx instanceof wn;
               if ((snowmanxxxxxxxxxx != this.h.ac() || this.h.t.aB != 0 || snowmanxxxxxxxxxxx) && snowmanxxxxxxxxxxxx) {
                  this.j.a(snowmanxxxxxxxxxx, snowman);
               }
            }

            this.j.c(false);
            avc.b();
            bfl.a(false);
            this.B.a(snowman);
            bfl.e();
            bfl.a(true);
            this.h.b().a(false);
            bfl.m();
            bfl.l();
            bfl.g();
            bfl.c(515);
            bfl.j();
            bfl.d();
         }

         this.k.B.c("entities");

         for (bfr.a snowmanxxxxxxxxxx : this.m) {
            amy snowmanxxxxxxxxxxx = this.k.f(snowmanxxxxxxxxxx.a.j());
            ne<pk> snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.s()[snowmanxxxxxxxxxx.a.j().o() / 16];
            if (!snowmanxxxxxxxxxxxx.isEmpty()) {
               for (pk snowmanxxxxxxxxxxxxx : snowmanxxxxxxxxxxxx) {
                  boolean snowmanxxxxxxxxxxxxxx = this.j.a(snowmanxxxxxxxxxxxxx, snowman, snowman, snowmanx, snowmanxx) || snowmanxxxxxxxxxxxxx.l == this.h.h;
                  if (snowmanxxxxxxxxxxxxxx) {
                     boolean snowmanxxxxxxxxxxxxxxx = this.h.ac() instanceof pr ? ((pr)this.h.ac()).bJ() : false;
                     if (snowmanxxxxxxxxxxxxx == this.h.ac() && this.h.t.aB == 0 && !snowmanxxxxxxxxxxxxxxx
                        || snowmanxxxxxxxxxxxxx.t >= 0.0 && snowmanxxxxxxxxxxxxx.t < 256.0 && !this.k.e(new cj(snowmanxxxxxxxxxxxxx))) {
                        continue;
                     }

                     this.S++;
                     this.j.a(snowmanxxxxxxxxxxxxx, snowman);
                  }

                  if (!snowmanxxxxxxxxxxxxxx && snowmanxxxxxxxxxxxxx instanceof xd) {
                     this.h.af().b(snowmanxxxxxxxxxxxxx, snowman);
                  }
               }
            }
         }

         this.k.B.c("blockentities");
         avc.b();

         for (bfr.a snowmanxxxxxxxxxxx : this.m) {
            List<akw> snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.a.g().b();
            if (!snowmanxxxxxxxxxxxx.isEmpty()) {
               for (akw snowmanxxxxxxxxxxxxx : snowmanxxxxxxxxxxxx) {
                  bhc.a.a(snowmanxxxxxxxxxxxxx, snowman, -1);
               }
            }
         }

         synchronized (this.n) {
            for (akw snowmanxxxxxxxxxxxx : this.n) {
               bhc.a.a(snowmanxxxxxxxxxxxx, snowman, -1);
            }
         }

         this.s();

         for (kw snowmanxxxxxxxxxxxx : this.x.values()) {
            cj snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.b();
            akw snowmanxxxxxxxxxxxxxxx = this.k.s(snowmanxxxxxxxxxxxxx);
            if (snowmanxxxxxxxxxxxxxxx instanceof aky) {
               aky snowmanxxxxxxxxxxxxxxxx = (aky)snowmanxxxxxxxxxxxxxxx;
               if (snowmanxxxxxxxxxxxxxxxx.h != null) {
                  snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.a(cq.e);
                  snowmanxxxxxxxxxxxxxxx = this.k.s(snowmanxxxxxxxxxxxxx);
               } else if (snowmanxxxxxxxxxxxxxxxx.f != null) {
                  snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.a(cq.c);
                  snowmanxxxxxxxxxxxxxxx = this.k.s(snowmanxxxxxxxxxxxxx);
               }
            }

            afh snowmanxxxxxxxxxxxxxxxx = this.k.p(snowmanxxxxxxxxxxxxx).c();
            if (snowmanxxxxxxxxxxxxxxx != null
               && (snowmanxxxxxxxxxxxxxxxx instanceof afs || snowmanxxxxxxxxxxxxxxxx instanceof agp || snowmanxxxxxxxxxxxxxxxx instanceof ajl || snowmanxxxxxxxxxxxxxxxx instanceof ajm)
               )
             {
               bhc.a.a(snowmanxxxxxxxxxxxxxxx, snowman, snowmanxxxxxxxxxxxx.c());
            }
         }

         this.t();
         this.h.o.h();
         this.h.A.b();
      }
   }

   public String f() {
      int snowman = this.o.f.length;
      int snowmanx = 0;

      for (bfr.a snowmanxx : this.m) {
         bhq snowmanxxx = snowmanxx.a.b;
         if (snowmanxxx != bhq.a && !snowmanxxx.a()) {
            snowmanx++;
         }
      }

      return String.format("C: %d/%d %sD: %d, %s", snowmanx, snowman, this.h.G ? "(s) " : "", this.P, this.N.a());
   }

   public String g() {
      return "E: " + this.S + "/" + this.R + ", B: " + this.T + ", I: " + (this.R - this.T - this.S);
   }

   public void a(pk var1, double var2, bia var4, int var5, boolean var6) {
      if (this.h.t.c != this.P) {
         this.a();
      }

      this.k.B.a("camera");
      double snowman = snowman.s - this.C;
      double snowmanx = snowman.t - this.D;
      double snowmanxx = snowman.u - this.E;
      if (this.F != snowman.ae || this.G != snowman.af || this.H != snowman.ag || snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx > 16.0) {
         this.C = snowman.s;
         this.D = snowman.t;
         this.E = snowman.u;
         this.F = snowman.ae;
         this.G = snowman.af;
         this.H = snowman.ag;
         this.o.a(snowman.s, snowman.u);
      }

      this.k.B.c("renderlistcamera");
      double snowmanxxx = snowman.P + (snowman.s - snowman.P) * snowman;
      double snowmanxxxx = snowman.Q + (snowman.t - snowman.Q) * snowman;
      double snowmanxxxxx = snowman.R + (snowman.u - snowman.R) * snowman;
      this.O.a(snowmanxxx, snowmanxxxx, snowmanxxxxx);
      this.k.B.c("cull");
      if (this.V != null) {
         bic snowmanxxxxxx = new bic(this.V);
         snowmanxxxxxx.a(this.X.a, this.X.b, this.X.c);
         snowman = snowmanxxxxxx;
      }

      this.h.A.c("culling");
      cj snowmanxxxxxx = new cj(snowmanxxx, snowmanxxxx + snowman.aS(), snowmanxxxxx);
      bht snowmanxxxxxxx = this.o.a(snowmanxxxxxx);
      cj snowmanxxxxxxxx = new cj(ns.c(snowmanxxx / 16.0) * 16, ns.c(snowmanxxxx / 16.0) * 16, ns.c(snowmanxxxxx / 16.0) * 16);
      this.ac = this.ac || !this.l.isEmpty() || snowman.s != this.I || snowman.t != this.J || snowman.u != this.K || snowman.z != this.L || snowman.y != this.M;
      this.I = snowman.s;
      this.J = snowman.t;
      this.K = snowman.u;
      this.L = snowman.z;
      this.M = snowman.y;
      boolean snowmanxxxxxxxxx = this.V != null;
      if (!snowmanxxxxxxxxx && this.ac) {
         this.ac = false;
         this.m = Lists.newArrayList();
         Queue<bfr.a> snowmanxxxxxxxxxx = Lists.newLinkedList();
         boolean snowmanxxxxxxxxxxx = this.h.G;
         if (snowmanxxxxxxx != null) {
            boolean snowmanxxxxxxxxxxxx = false;
            bfr.a snowmanxxxxxxxxxxxxx = new bfr.a(snowmanxxxxxxx, null, 0);
            Set<cq> snowmanxxxxxxxxxxxxxx = this.c(snowmanxxxxxx);
            if (snowmanxxxxxxxxxxxxxx.size() == 1) {
               Vector3f snowmanxxxxxxxxxxxxxxx = this.a(snowman, snowman);
               cq snowmanxxxxxxxxxxxxxxxx = cq.a(snowmanxxxxxxxxxxxxxxx.x, snowmanxxxxxxxxxxxxxxx.y, snowmanxxxxxxxxxxxxxxx.z).d();
               snowmanxxxxxxxxxxxxxx.remove(snowmanxxxxxxxxxxxxxxxx);
            }

            if (snowmanxxxxxxxxxxxxxx.isEmpty()) {
               snowmanxxxxxxxxxxxx = true;
            }

            if (snowmanxxxxxxxxxxxx && !snowman) {
               this.m.add(snowmanxxxxxxxxxxxxx);
            } else {
               if (snowman && this.k.p(snowmanxxxxxx).c().c()) {
                  snowmanxxxxxxxxxxx = false;
               }

               snowmanxxxxxxx.a(snowman);
               snowmanxxxxxxxxxx.add(snowmanxxxxxxxxxxxxx);
            }
         } else {
            int snowmanxxxxxxxxxxxxxxx = snowmanxxxxxx.o() > 0 ? 248 : 8;

            for (int snowmanxxxxxxxxxxxxxxxx = -this.P; snowmanxxxxxxxxxxxxxxxx <= this.P; snowmanxxxxxxxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxxxxxxxx = -this.P; snowmanxxxxxxxxxxxxxxxxx <= this.P; snowmanxxxxxxxxxxxxxxxxx++) {
                  bht snowmanxxxxxxxxxxxxxxxxxx = this.o.a(new cj((snowmanxxxxxxxxxxxxxxxx << 4) + 8, snowmanxxxxxxxxxxxxxxx, (snowmanxxxxxxxxxxxxxxxxx << 4) + 8));
                  if (snowmanxxxxxxxxxxxxxxxxxx != null && snowman.a(snowmanxxxxxxxxxxxxxxxxxx.c)) {
                     snowmanxxxxxxxxxxxxxxxxxx.a(snowman);
                     snowmanxxxxxxxxxx.add(new bfr.a(snowmanxxxxxxxxxxxxxxxxxx, null, 0));
                  }
               }
            }
         }

         while (!snowmanxxxxxxxxxx.isEmpty()) {
            bfr.a snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx.poll();
            bht snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.a;
            cq snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.b;
            cj snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx.j();
            this.m.add(snowmanxxxxxxxxxxxxxxx);

            for (cq snowmanxxxxxxxxxxxxxxxxxxxx : cq.values()) {
               bht snowmanxxxxxxxxxxxxxxxxxxxxx = this.a(snowmanxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx);
               if ((!snowmanxxxxxxxxxxx || !snowmanxxxxxxxxxxxxxxx.c.contains(snowmanxxxxxxxxxxxxxxxxxxxx.d()))
                  && (!snowmanxxxxxxxxxxx || snowmanxxxxxxxxxxxxxxxxxx == null || snowmanxxxxxxxxxxxxxxxx.g().a(snowmanxxxxxxxxxxxxxxxxxx.d(), snowmanxxxxxxxxxxxxxxxxxxxx))
                  && snowmanxxxxxxxxxxxxxxxxxxxxx != null
                  && snowmanxxxxxxxxxxxxxxxxxxxxx.a(snowman)
                  && snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxx.c)) {
                  bfr.a snowmanxxxxxxxxxxxxxxxxxxxxxx = new bfr.a(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx.d + 1);
                  snowmanxxxxxxxxxxxxxxxxxxxxxx.c.addAll(snowmanxxxxxxxxxxxxxxx.c);
                  snowmanxxxxxxxxxxxxxxxxxxxxxx.c.add(snowmanxxxxxxxxxxxxxxxxxxxx);
                  snowmanxxxxxxxxxx.add(snowmanxxxxxxxxxxxxxxxxxxxxxx);
               }
            }
         }
      }

      if (this.U) {
         this.a(snowmanxxx, snowmanxxxx, snowmanxxxxx);
         this.U = false;
      }

      this.N.e();
      Set<bht> snowmanxxxxxxxxxx = this.l;
      this.l = Sets.newLinkedHashSet();

      for (bfr.a snowmanxxxxxxxxxxx : this.m) {
         bht snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.a;
         if (snowmanxxxxxxxxxxxxxxx.l() || snowmanxxxxxxxxxx.contains(snowmanxxxxxxxxxxxxxxx)) {
            this.ac = true;
            if (this.a(snowmanxxxxxxxx, snowmanxxxxxxxxxxx.a)) {
               this.h.A.a("build near");
               this.N.b(snowmanxxxxxxxxxxxxxxx);
               snowmanxxxxxxxxxxxxxxx.a(false);
               this.h.A.b();
            } else {
               this.l.add(snowmanxxxxxxxxxxxxxxx);
            }
         }
      }

      this.l.addAll(snowmanxxxxxxxxxx);
      this.h.A.b();
   }

   private boolean a(cj var1, bht var2) {
      cj snowman = snowman.j();
      if (ns.a(snowman.n() - snowman.n()) > 16) {
         return false;
      } else {
         return ns.a(snowman.o() - snowman.o()) > 16 ? false : ns.a(snowman.p() - snowman.p()) <= 16;
      }
   }

   private Set<cq> c(cj var1) {
      bhw snowman = new bhw();
      cj snowmanx = new cj(snowman.n() >> 4 << 4, snowman.o() >> 4 << 4, snowman.p() >> 4 << 4);
      amy snowmanxx = this.k.f(snowmanx);

      for (cj.a snowmanxxx : cj.b(snowmanx, snowmanx.a(15, 15, 15))) {
         if (snowmanxx.a(snowmanxxx).c()) {
            snowman.a(snowmanxxx);
         }
      }

      return snowman.b(snowman);
   }

   private bht a(cj var1, bht var2, cq var3) {
      cj snowman = snowman.a(snowman);
      if (ns.a(snowman.n() - snowman.n()) > this.P * 16) {
         return null;
      } else if (snowman.o() < 0 || snowman.o() >= 256) {
         return null;
      } else {
         return ns.a(snowman.p() - snowman.p()) > this.P * 16 ? null : this.o.a(snowman);
      }
   }

   private void a(double var1, double var3, double var5) {
      this.V = new bib();
      ((bib)this.V).b();
      bqq snowman = new bqq(this.V.c);
      snowman.transpose();
      bqq snowmanx = new bqq(this.V.b);
      snowmanx.transpose();
      bqq snowmanxx = new bqq();
      bqq.mul(snowmanx, snowman, snowmanxx);
      snowmanxx.invert();
      this.X.a = snowman;
      this.X.b = snowman;
      this.X.c = snowman;
      this.W[0] = new Vector4f(-1.0F, -1.0F, -1.0F, 1.0F);
      this.W[1] = new Vector4f(1.0F, -1.0F, -1.0F, 1.0F);
      this.W[2] = new Vector4f(1.0F, 1.0F, -1.0F, 1.0F);
      this.W[3] = new Vector4f(-1.0F, 1.0F, -1.0F, 1.0F);
      this.W[4] = new Vector4f(-1.0F, -1.0F, 1.0F, 1.0F);
      this.W[5] = new Vector4f(1.0F, -1.0F, 1.0F, 1.0F);
      this.W[6] = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
      this.W[7] = new Vector4f(-1.0F, 1.0F, 1.0F, 1.0F);

      for (int snowmanxxx = 0; snowmanxxx < 8; snowmanxxx++) {
         bqq.transform(snowmanxx, this.W[snowmanxxx], this.W[snowmanxxx]);
         this.W[snowmanxxx].x = this.W[snowmanxxx].x / this.W[snowmanxxx].w;
         this.W[snowmanxxx].y = this.W[snowmanxxx].y / this.W[snowmanxxx].w;
         this.W[snowmanxxx].z = this.W[snowmanxxx].z / this.W[snowmanxxx].w;
         this.W[snowmanxxx].w = 1.0F;
      }
   }

   protected Vector3f a(pk var1, double var2) {
      float snowman = (float)(snowman.B + (snowman.z - snowman.B) * snowman);
      float snowmanx = (float)(snowman.A + (snowman.y - snowman.A) * snowman);
      if (ave.A().t.aB == 2) {
         snowman += 180.0F;
      }

      float snowmanxx = ns.b(-snowmanx * (float) (Math.PI / 180.0) - (float) Math.PI);
      float snowmanxxx = ns.a(-snowmanx * (float) (Math.PI / 180.0) - (float) Math.PI);
      float snowmanxxxx = -ns.b(-snowman * (float) (Math.PI / 180.0));
      float snowmanxxxxx = ns.a(-snowman * (float) (Math.PI / 180.0));
      return new Vector3f(snowmanxxx * snowmanxxxx, snowmanxxxxx, snowmanxx * snowmanxxxx);
   }

   public int a(adf var1, double var2, int var4, pk var5) {
      avc.a();
      if (snowman == adf.d) {
         this.h.A.a("translucent_sort");
         double snowman = snowman.s - this.Z;
         double snowmanx = snowman.t - this.aa;
         double snowmanxx = snowman.u - this.ab;
         if (snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx > 1.0) {
            this.Z = snowman.s;
            this.aa = snowman.t;
            this.ab = snowman.u;
            int snowmanxxx = 0;

            for (bfr.a snowmanxxxx : this.m) {
               if (snowmanxxxx.a.b.d(snowman) && snowmanxxx++ < 15) {
                  this.N.c(snowmanxxxx.a);
               }
            }
         }

         this.h.A.b();
      }

      this.h.A.a("filterempty");
      int snowman = 0;
      boolean snowmanx = snowman == adf.d;
      int snowmanxx = snowmanx ? this.m.size() - 1 : 0;
      int snowmanxxx = snowmanx ? -1 : this.m.size();
      int snowmanxxxxx = snowmanx ? -1 : 1;

      for (int snowmanxxxxxx = snowmanxx; snowmanxxxxxx != snowmanxxx; snowmanxxxxxx += snowmanxxxxx) {
         bht snowmanxxxxxxx = this.m.get(snowmanxxxxxx).a;
         if (!snowmanxxxxxxx.g().b(snowman)) {
            snowman++;
            this.O.a(snowmanxxxxxxx, snowman);
         }
      }

      this.h.A.c("render_" + snowman);
      this.a(snowman);
      this.h.A.b();
      return snowman;
   }

   private void a(adf var1) {
      this.h.o.i();
      if (bqs.f()) {
         GL11.glEnableClientState(32884);
         bqs.l(bqs.q);
         GL11.glEnableClientState(32888);
         bqs.l(bqs.r);
         GL11.glEnableClientState(32888);
         bqs.l(bqs.q);
         GL11.glEnableClientState(32886);
      }

      this.O.a(snowman);
      if (bqs.f()) {
         for (bmv snowman : bms.a.h()) {
            bmv.b snowmanx = snowman.b();
            int snowmanxx = snowman.d();
            switch (snowmanx) {
               case a:
                  GL11.glDisableClientState(32884);
                  break;
               case d:
                  bqs.l(bqs.q + snowmanxx);
                  GL11.glDisableClientState(32888);
                  bqs.l(bqs.q);
                  break;
               case c:
                  GL11.glDisableClientState(32886);
                  bfl.G();
            }
         }
      }

      this.h.o.h();
   }

   private void a(Iterator<kw> var1) {
      while (snowman.hasNext()) {
         kw snowman = snowman.next();
         int snowmanx = snowman.d();
         if (this.w - snowmanx > 400) {
            snowman.remove();
         }
      }
   }

   public void j() {
      this.w++;
      if (this.w % 20 == 0) {
         this.a(this.x.values().iterator());
      }
   }

   private void r() {
      bfl.n();
      bfl.c();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      avc.a();
      bfl.a(false);
      this.i.a(f);
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();

      for (int snowmanxx = 0; snowmanxx < 6; snowmanxx++) {
         bfl.E();
         if (snowmanxx == 1) {
            bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
         }

         if (snowmanxx == 2) {
            bfl.b(-90.0F, 1.0F, 0.0F, 0.0F);
         }

         if (snowmanxx == 3) {
            bfl.b(180.0F, 1.0F, 0.0F, 0.0F);
         }

         if (snowmanxx == 4) {
            bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
         }

         if (snowmanxx == 5) {
            bfl.b(-90.0F, 0.0F, 0.0F, 1.0F);
         }

         snowmanx.a(7, bms.i);
         snowmanx.b(-100.0, -100.0, -100.0).a(0.0, 0.0).b(40, 40, 40, 255).d();
         snowmanx.b(-100.0, -100.0, 100.0).a(0.0, 16.0).b(40, 40, 40, 255).d();
         snowmanx.b(100.0, -100.0, 100.0).a(16.0, 16.0).b(40, 40, 40, 255).d();
         snowmanx.b(100.0, -100.0, -100.0).a(16.0, 0.0).b(40, 40, 40, 255).d();
         snowman.b();
         bfl.F();
      }

      bfl.a(true);
      bfl.w();
      bfl.d();
   }

   public void a(float var1, int var2) {
      if (this.h.f.t.q() == 1) {
         this.r();
      } else if (this.h.f.t.d()) {
         bfl.x();
         aui snowman = this.k.a(this.h.ac(), snowman);
         float snowmanx = (float)snowman.a;
         float snowmanxx = (float)snowman.b;
         float snowmanxxx = (float)snowman.c;
         if (snowman != 2) {
            float snowmanxxxx = (snowmanx * 30.0F + snowmanxx * 59.0F + snowmanxxx * 11.0F) / 100.0F;
            float snowmanxxxxx = (snowmanx * 30.0F + snowmanxx * 70.0F) / 100.0F;
            float snowmanxxxxxx = (snowmanx * 30.0F + snowmanxxx * 70.0F) / 100.0F;
            snowmanx = snowmanxxxx;
            snowmanxx = snowmanxxxxx;
            snowmanxxx = snowmanxxxxxx;
         }

         bfl.c(snowmanx, snowmanxx, snowmanxxx);
         bfx snowmanxxxx = bfx.a();
         bfd snowmanxxxxx = snowmanxxxx.c();
         bfl.a(false);
         bfl.m();
         bfl.c(snowmanx, snowmanxx, snowmanxxx);
         if (this.Y) {
            this.u.a();
            GL11.glEnableClientState(32884);
            GL11.glVertexPointer(3, 5126, 12, 0L);
            this.u.a(7);
            this.u.b();
            GL11.glDisableClientState(32884);
         } else {
            bfl.o(this.q);
         }

         bfl.n();
         bfl.c();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         avc.a();
         float[] snowmanxxxxxx = this.k.t.a(this.k.c(snowman), snowman);
         if (snowmanxxxxxx != null) {
            bfl.x();
            bfl.j(7425);
            bfl.E();
            bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(ns.a(this.k.d(snowman)) < 0.0F ? 180.0F : 0.0F, 0.0F, 0.0F, 1.0F);
            bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
            float snowmanxxxxxxx = snowmanxxxxxx[0];
            float snowmanxxxxxxxx = snowmanxxxxxx[1];
            float snowmanxxxxxxxxx = snowmanxxxxxx[2];
            if (snowman != 2) {
               float snowmanxxxxxxxxxx = (snowmanxxxxxxx * 30.0F + snowmanxxxxxxxx * 59.0F + snowmanxxxxxxxxx * 11.0F) / 100.0F;
               float snowmanxxxxxxxxxxx = (snowmanxxxxxxx * 30.0F + snowmanxxxxxxxx * 70.0F) / 100.0F;
               float snowmanxxxxxxxxxxxx = (snowmanxxxxxxx * 30.0F + snowmanxxxxxxxxx * 70.0F) / 100.0F;
               snowmanxxxxxxx = snowmanxxxxxxxxxx;
               snowmanxxxxxxxx = snowmanxxxxxxxxxxx;
               snowmanxxxxxxxxx = snowmanxxxxxxxxxxxx;
            }

            snowmanxxxxx.a(6, bms.f);
            snowmanxxxxx.b(0.0, 100.0, 0.0).a(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxx[3]).d();
            int snowmanxxxxxxxxxx = 16;

            for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx <= 16; snowmanxxxxxxxxxxx++) {
               float snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx * (float) Math.PI * 2.0F / 16.0F;
               float snowmanxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxx);
               float snowmanxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxx);
               snowmanxxxxx.b((double)(snowmanxxxxxxxxxxxxx * 120.0F), (double)(snowmanxxxxxxxxxxxxxx * 120.0F), (double)(-snowmanxxxxxxxxxxxxxx * 40.0F * snowmanxxxxxx[3]))
                  .a(snowmanxxxxxx[0], snowmanxxxxxx[1], snowmanxxxxxx[2], 0.0F)
                  .d();
            }

            snowmanxxxx.b();
            bfl.F();
            bfl.j(7424);
         }

         bfl.w();
         bfl.a(770, 1, 1, 0);
         bfl.E();
         float snowmanxxxxxxx = 1.0F - this.k.j(snowman);
         bfl.c(1.0F, 1.0F, 1.0F, snowmanxxxxxxx);
         bfl.b(-90.0F, 0.0F, 1.0F, 0.0F);
         bfl.b(this.k.c(snowman) * 360.0F, 1.0F, 0.0F, 0.0F);
         float snowmanxxxxxxxx = 30.0F;
         this.i.a(d);
         snowmanxxxxx.a(7, bms.g);
         snowmanxxxxx.b((double)(-snowmanxxxxxxxx), 100.0, (double)(-snowmanxxxxxxxx)).a(0.0, 0.0).d();
         snowmanxxxxx.b((double)snowmanxxxxxxxx, 100.0, (double)(-snowmanxxxxxxxx)).a(1.0, 0.0).d();
         snowmanxxxxx.b((double)snowmanxxxxxxxx, 100.0, (double)snowmanxxxxxxxx).a(1.0, 1.0).d();
         snowmanxxxxx.b((double)(-snowmanxxxxxxxx), 100.0, (double)snowmanxxxxxxxx).a(0.0, 1.0).d();
         snowmanxxxx.b();
         snowmanxxxxxxxx = 20.0F;
         this.i.a(c);
         int snowmanxxxxxxxxx = this.k.x();
         int snowmanxxxxxxxxxx = snowmanxxxxxxxxx % 4;
         int snowmanxxxxxxxxxxx = snowmanxxxxxxxxx / 4 % 2;
         float snowmanxxxxxxxxxxxx = (snowmanxxxxxxxxxx + 0) / 4.0F;
         float snowmanxxxxxxxxxxxxx = (snowmanxxxxxxxxxxx + 0) / 2.0F;
         float snowmanxxxxxxxxxxxxxx = (snowmanxxxxxxxxxx + 1) / 4.0F;
         float snowmanxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxx + 1) / 2.0F;
         snowmanxxxxx.a(7, bms.g);
         snowmanxxxxx.b((double)(-snowmanxxxxxxxx), -100.0, (double)snowmanxxxxxxxx).a((double)snowmanxxxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxxxx).d();
         snowmanxxxxx.b((double)snowmanxxxxxxxx, -100.0, (double)snowmanxxxxxxxx).a((double)snowmanxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxxxx).d();
         snowmanxxxxx.b((double)snowmanxxxxxxxx, -100.0, (double)(-snowmanxxxxxxxx)).a((double)snowmanxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxx).d();
         snowmanxxxxx.b((double)(-snowmanxxxxxxxx), -100.0, (double)(-snowmanxxxxxxxx)).a((double)snowmanxxxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxx).d();
         snowmanxxxx.b();
         bfl.x();
         float snowmanxxxxxxxxxxxxxxxx = this.k.g(snowman) * snowmanxxxxxxx;
         if (snowmanxxxxxxxxxxxxxxxx > 0.0F) {
            bfl.c(snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx);
            if (this.Y) {
               this.t.a();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.t.a(7);
               this.t.b();
               GL11.glDisableClientState(32884);
            } else {
               bfl.o(this.p);
            }
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.k();
         bfl.d();
         bfl.m();
         bfl.F();
         bfl.x();
         bfl.c(0.0F, 0.0F, 0.0F);
         double snowmanxxxxxxxxxxxxxxxxx = this.h.h.e(snowman).b - this.k.X();
         if (snowmanxxxxxxxxxxxxxxxxx < 0.0) {
            bfl.E();
            bfl.b(0.0F, 12.0F, 0.0F);
            if (this.Y) {
               this.v.a();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.v.a(7);
               this.v.b();
               GL11.glDisableClientState(32884);
            } else {
               bfl.o(this.r);
            }

            bfl.F();
            float snowmanxxxxxxxxxxxxxxxxxx = 1.0F;
            float snowmanxxxxxxxxxxxxxxxxxxx = -((float)(snowmanxxxxxxxxxxxxxxxxx + 65.0));
            float snowmanxxxxxxxxxxxxxxxxxxxx = -1.0F;
            snowmanxxxxx.a(7, bms.f);
            snowmanxxxxx.b(-1.0, (double)snowmanxxxxxxxxxxxxxxxxxxx, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, (double)snowmanxxxxxxxxxxxxxxxxxxx, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, (double)snowmanxxxxxxxxxxxxxxxxxxx, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(-1.0, (double)snowmanxxxxxxxxxxxxxxxxxxx, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, (double)snowmanxxxxxxxxxxxxxxxxxxx, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, (double)snowmanxxxxxxxxxxxxxxxxxxx, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(-1.0, (double)snowmanxxxxxxxxxxxxxxxxxxx, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(-1.0, (double)snowmanxxxxxxxxxxxxxxxxxxx, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            snowmanxxxxx.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            snowmanxxxx.b();
         }

         if (this.k.t.g()) {
            bfl.c(snowmanx * 0.2F + 0.04F, snowmanxx * 0.2F + 0.04F, snowmanxxx * 0.6F + 0.1F);
         } else {
            bfl.c(snowmanx, snowmanxx, snowmanxxx);
         }

         bfl.E();
         bfl.b(0.0F, -((float)(snowmanxxxxxxxxxxxxxxxxx - 16.0)), 0.0F);
         bfl.o(this.r);
         bfl.F();
         bfl.w();
         bfl.a(true);
      }
   }

   public void b(float var1, int var2) {
      if (this.h.f.t.d()) {
         if (this.h.t.e() == 2) {
            this.c(snowman, snowman);
         } else {
            bfl.p();
            float snowman = (float)(this.h.ac().Q + (this.h.ac().t - this.h.ac().Q) * snowman);
            int snowmanx = 32;
            int snowmanxx = 8;
            bfx snowmanxxx = bfx.a();
            bfd snowmanxxxx = snowmanxxx.c();
            this.i.a(e);
            bfl.l();
            bfl.a(770, 771, 1, 0);
            aui snowmanxxxxx = this.k.e(snowman);
            float snowmanxxxxxx = (float)snowmanxxxxx.a;
            float snowmanxxxxxxx = (float)snowmanxxxxx.b;
            float snowmanxxxxxxxx = (float)snowmanxxxxx.c;
            if (snowman != 2) {
               float snowmanxxxxxxxxx = (snowmanxxxxxx * 30.0F + snowmanxxxxxxx * 59.0F + snowmanxxxxxxxx * 11.0F) / 100.0F;
               float snowmanxxxxxxxxxx = (snowmanxxxxxx * 30.0F + snowmanxxxxxxx * 70.0F) / 100.0F;
               float snowmanxxxxxxxxxxx = (snowmanxxxxxx * 30.0F + snowmanxxxxxxxx * 70.0F) / 100.0F;
               snowmanxxxxxx = snowmanxxxxxxxxx;
               snowmanxxxxxxx = snowmanxxxxxxxxxx;
               snowmanxxxxxxxx = snowmanxxxxxxxxxxx;
            }

            float snowmanxxxxxxxxx = 4.8828125E-4F;
            double snowmanxxxxxxxxxx = this.w + snowman;
            double snowmanxxxxxxxxxxx = this.h.ac().p + (this.h.ac().s - this.h.ac().p) * snowman + snowmanxxxxxxxxxx * 0.03F;
            double snowmanxxxxxxxxxxxx = this.h.ac().r + (this.h.ac().u - this.h.ac().r) * snowman;
            int snowmanxxxxxxxxxxxxx = ns.c(snowmanxxxxxxxxxxx / 2048.0);
            int snowmanxxxxxxxxxxxxxx = ns.c(snowmanxxxxxxxxxxxx / 2048.0);
            snowmanxxxxxxxxxxx -= snowmanxxxxxxxxxxxxx * 2048;
            snowmanxxxxxxxxxxxx -= snowmanxxxxxxxxxxxxxx * 2048;
            float snowmanxxxxxxxxxxxxxxx = this.k.t.f() - snowman + 0.33F;
            float snowmanxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxx * 4.8828125E-4);
            float snowmanxxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxxx * 4.8828125E-4);
            snowmanxxxx.a(7, bms.i);

            for (int snowmanxxxxxxxxxxxxxxxxxx = -256; snowmanxxxxxxxxxxxxxxxxxx < 256; snowmanxxxxxxxxxxxxxxxxxx += 32) {
               for (int snowmanxxxxxxxxxxxxxxxxxxx = -256; snowmanxxxxxxxxxxxxxxxxxxx < 256; snowmanxxxxxxxxxxxxxxxxxxx += 32) {
                  snowmanxxxx.b((double)(snowmanxxxxxxxxxxxxxxxxxx + 0), (double)snowmanxxxxxxxxxxxxxxx, (double)(snowmanxxxxxxxxxxxxxxxxxxx + 32))
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxx + 0) * 4.8828125E-4F + snowmanxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxx + 32) * 4.8828125E-4F + snowmanxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 0.8F)
                     .d();
                  snowmanxxxx.b((double)(snowmanxxxxxxxxxxxxxxxxxx + 32), (double)snowmanxxxxxxxxxxxxxxx, (double)(snowmanxxxxxxxxxxxxxxxxxxx + 32))
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxx + 32) * 4.8828125E-4F + snowmanxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxx + 32) * 4.8828125E-4F + snowmanxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 0.8F)
                     .d();
                  snowmanxxxx.b((double)(snowmanxxxxxxxxxxxxxxxxxx + 32), (double)snowmanxxxxxxxxxxxxxxx, (double)(snowmanxxxxxxxxxxxxxxxxxxx + 0))
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxx + 32) * 4.8828125E-4F + snowmanxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxx + 0) * 4.8828125E-4F + snowmanxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 0.8F)
                     .d();
                  snowmanxxxx.b((double)(snowmanxxxxxxxxxxxxxxxxxx + 0), (double)snowmanxxxxxxxxxxxxxxx, (double)(snowmanxxxxxxxxxxxxxxxxxxx + 0))
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxx + 0) * 4.8828125E-4F + snowmanxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxx + 0) * 4.8828125E-4F + snowmanxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 0.8F)
                     .d();
               }
            }

            snowmanxxx.b();
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.k();
            bfl.o();
         }
      }
   }

   public boolean a(double var1, double var3, double var5, float var7) {
      return false;
   }

   private void c(float var1, int var2) {
      bfl.p();
      float snowman = (float)(this.h.ac().Q + (this.h.ac().t - this.h.ac().Q) * snowman);
      bfx snowmanx = bfx.a();
      bfd snowmanxx = snowmanx.c();
      float snowmanxxx = 12.0F;
      float snowmanxxxx = 4.0F;
      double snowmanxxxxx = this.w + snowman;
      double snowmanxxxxxx = (this.h.ac().p + (this.h.ac().s - this.h.ac().p) * snowman + snowmanxxxxx * 0.03F) / 12.0;
      double snowmanxxxxxxx = (this.h.ac().r + (this.h.ac().u - this.h.ac().r) * snowman) / 12.0 + 0.33F;
      float snowmanxxxxxxxx = this.k.t.f() - snowman + 0.33F;
      int snowmanxxxxxxxxx = ns.c(snowmanxxxxxx / 2048.0);
      int snowmanxxxxxxxxxx = ns.c(snowmanxxxxxxx / 2048.0);
      snowmanxxxxxx -= snowmanxxxxxxxxx * 2048;
      snowmanxxxxxxx -= snowmanxxxxxxxxxx * 2048;
      this.i.a(e);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      aui snowmanxxxxxxxxxxx = this.k.e(snowman);
      float snowmanxxxxxxxxxxxx = (float)snowmanxxxxxxxxxxx.a;
      float snowmanxxxxxxxxxxxxx = (float)snowmanxxxxxxxxxxx.b;
      float snowmanxxxxxxxxxxxxxx = (float)snowmanxxxxxxxxxxx.c;
      if (snowman != 2) {
         float snowmanxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxx * 30.0F + snowmanxxxxxxxxxxxxx * 59.0F + snowmanxxxxxxxxxxxxxx * 11.0F) / 100.0F;
         float snowmanxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxx * 30.0F + snowmanxxxxxxxxxxxxx * 70.0F) / 100.0F;
         float snowmanxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxx * 30.0F + snowmanxxxxxxxxxxxxxx * 70.0F) / 100.0F;
         snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx;
         snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
         snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx;
      }

      float snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * 0.9F;
      float snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx * 0.9F;
      float snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx * 0.9F;
      float snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * 0.7F;
      float snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx * 0.7F;
      float snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx * 0.7F;
      float snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * 0.8F;
      float snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx * 0.8F;
      float snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx * 0.8F;
      float snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0.00390625F;
      float snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = ns.c(snowmanxxxxxx) * 0.00390625F;
      float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.c(snowmanxxxxxxx) * 0.00390625F;
      float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxx - ns.c(snowmanxxxxxx));
      float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxx - ns.c(snowmanxxxxxxx));
      int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8;
      int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 4;
      float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 9.765625E-4F;
      bfl.a(12.0F, 1.0F, 12.0F);

      for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 2; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
         if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 0) {
            bfl.a(false, false, false, false);
         } else {
            switch (snowman) {
               case 0:
                  bfl.a(false, true, true, true);
                  break;
               case 1:
                  bfl.a(true, false, false, true);
                  break;
               case 2:
                  bfl.a(true, true, true, true);
            }
         }

         for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = -3; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 4; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = -3; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 4; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
               snowmanxx.a(7, bms.l);
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8;
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8;
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               if (snowmanxxxxxxxx > -5.0F) {
                  snowmanxx.b(
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                        (double)(snowmanxxxxxxxx + 0.0F),
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                     )
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, -1.0F, 0.0F)
                     .d();
                  snowmanxx.b(
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                        (double)(snowmanxxxxxxxx + 0.0F),
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                     )
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, -1.0F, 0.0F)
                     .d();
                  snowmanxx.b(
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                        (double)(snowmanxxxxxxxx + 0.0F),
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                     )
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, -1.0F, 0.0F)
                     .d();
                  snowmanxx.b(
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                        (double)(snowmanxxxxxxxx + 0.0F),
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                     )
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, -1.0F, 0.0F)
                     .d();
               }

               if (snowmanxxxxxxxx <= 5.0F) {
                  snowmanxx.b(
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                        (double)(snowmanxxxxxxxx + 4.0F - 9.765625E-4F),
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                     )
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, 1.0F, 0.0F)
                     .d();
                  snowmanxx.b(
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                        (double)(snowmanxxxxxxxx + 4.0F - 9.765625E-4F),
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                     )
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, 1.0F, 0.0F)
                     .d();
                  snowmanxx.b(
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                        (double)(snowmanxxxxxxxx + 4.0F - 9.765625E-4F),
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                     )
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, 1.0F, 0.0F)
                     .d();
                  snowmanxx.b(
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                        (double)(snowmanxxxxxxxx + 4.0F - 9.765625E-4F),
                        (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                     )
                     .a(
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, 1.0F, 0.0F)
                     .d();
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > -1) {
                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 8;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                        )
                        .a(
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(-1.0F, 0.0F, 0.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxx + 4.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                        )
                        .a(
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(-1.0F, 0.0F, 0.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxx + 4.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(-1.0F, 0.0F, 0.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(-1.0F, 0.0F, 0.0F)
                        .d();
                  }
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 1) {
                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 8;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F),
                           (double)(snowmanxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                        )
                        .a(
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(1.0F, 0.0F, 0.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F),
                           (double)(snowmanxxxxxxxx + 4.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                        )
                        .a(
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(1.0F, 0.0F, 0.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F),
                           (double)(snowmanxxxxxxxx + 4.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(1.0F, 0.0F, 0.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F),
                           (double)(snowmanxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(1.0F, 0.0F, 0.0F)
                        .d();
                  }
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > -1) {
                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 8;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxx + 4.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, -1.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                           (double)(snowmanxxxxxxxx + 4.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, -1.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                           (double)(snowmanxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, -1.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, -1.0F)
                        .d();
                  }
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 1) {
                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 8;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxx + 4.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F)
                        )
                        .a(
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, 1.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                           (double)(snowmanxxxxxxxx + 4.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F)
                        )
                        .a(
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, 1.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                           (double)(snowmanxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F)
                        )
                        .a(
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, 1.0F)
                        .d();
                     snowmanxx.b(
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxx + 0.0F),
                           (double)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F)
                        )
                        .a(
                           (double)((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, 1.0F)
                        .d();
                  }
               }

               snowmanx.b();
            }
         }
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.k();
      bfl.o();
   }

   public void a(long var1) {
      this.ac = this.ac | this.N.a(snowman);
      if (!this.l.isEmpty()) {
         Iterator<bht> snowman = this.l.iterator();

         while (snowman.hasNext()) {
            bht snowmanx = snowman.next();
            if (!this.N.a(snowmanx)) {
               break;
            }

            snowmanx.a(false);
            snowman.remove();
            long snowmanxx = snowman - System.nanoTime();
            if (snowmanxx < 0L) {
               break;
            }
         }
      }
   }

   public void a(pk var1, float var2) {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      ams snowmanxx = this.k.af();
      double snowmanxxx = this.h.t.c * 16;
      if (!(snowman.s < snowmanxx.d() - snowmanxxx) || !(snowman.s > snowmanxx.b() + snowmanxxx) || !(snowman.u < snowmanxx.e() - snowmanxxx) || !(snowman.u > snowmanxx.c() + snowmanxxx)) {
         double snowmanxxxx = 1.0 - snowmanxx.a(snowman) / snowmanxxx;
         snowmanxxxx = Math.pow(snowmanxxxx, 4.0);
         double snowmanxxxxx = snowman.P + (snowman.s - snowman.P) * snowman;
         double snowmanxxxxxx = snowman.Q + (snowman.t - snowman.Q) * snowman;
         double snowmanxxxxxxx = snowman.R + (snowman.u - snowman.R) * snowman;
         bfl.l();
         bfl.a(770, 1, 1, 0);
         this.i.a(g);
         bfl.a(false);
         bfl.E();
         int snowmanxxxxxxxx = snowmanxx.a().a();
         float snowmanxxxxxxxxx = (snowmanxxxxxxxx >> 16 & 0xFF) / 255.0F;
         float snowmanxxxxxxxxxx = (snowmanxxxxxxxx >> 8 & 0xFF) / 255.0F;
         float snowmanxxxxxxxxxxx = (snowmanxxxxxxxx & 0xFF) / 255.0F;
         bfl.c(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, (float)snowmanxxxx);
         bfl.a(-3.0F, -3.0F);
         bfl.q();
         bfl.a(516, 0.1F);
         bfl.d();
         bfl.p();
         float snowmanxxxxxxxxxxxx = (float)(ave.J() % 3000L) / 3000.0F;
         float snowmanxxxxxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxxxxxxx = 128.0F;
         snowmanx.a(7, bms.g);
         snowmanx.c(-snowmanxxxxx, -snowmanxxxxxx, -snowmanxxxxxxx);
         double snowmanxxxxxxxxxxxxxxxx = Math.max((double)ns.c(snowmanxxxxxxx - snowmanxxx), snowmanxx.c());
         double snowmanxxxxxxxxxxxxxxxxx = Math.min((double)ns.f(snowmanxxxxxxx + snowmanxxx), snowmanxx.e());
         if (snowmanxxxxx > snowmanxx.d() - snowmanxxx) {
            float snowmanxxxxxxxxxxxxxxxxxx = 0.0F;

            for (double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxx += 0.5F) {
               double snowmanxxxxxxxxxxxxxxxxxxxx = Math.min(1.0, snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx);
               float snowmanxxxxxxxxxxxxxxxxxxxxx = (float)snowmanxxxxxxxxxxxxxxxxxxxx * 0.5F;
               snowmanx.b(snowmanxx.d(), 256.0, snowmanxxxxxxxxxxxxxxxxxxx).a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 0.0F)).d();
               snowmanx.b(snowmanxx.d(), 256.0, snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx)
                  .a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 0.0F))
                  .d();
               snowmanx.b(snowmanxx.d(), 0.0, snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx)
                  .a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 128.0F))
                  .d();
               snowmanx.b(snowmanxx.d(), 0.0, snowmanxxxxxxxxxxxxxxxxxxx).a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 128.0F)).d();
               snowmanxxxxxxxxxxxxxxxxxxx++;
            }
         }

         if (snowmanxxxxx < snowmanxx.b() + snowmanxxx) {
            float snowmanxxxxxxxxxxxxxxxxxx = 0.0F;

            for (double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxx += 0.5F) {
               double snowmanxxxxxxxxxxxxxxxxxxxx = Math.min(1.0, snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx);
               float snowmanxxxxxxxxxxxxxxxxxxxxx = (float)snowmanxxxxxxxxxxxxxxxxxxxx * 0.5F;
               snowmanx.b(snowmanxx.b(), 256.0, snowmanxxxxxxxxxxxxxxxxxxx).a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 0.0F)).d();
               snowmanx.b(snowmanxx.b(), 256.0, snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx)
                  .a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 0.0F))
                  .d();
               snowmanx.b(snowmanxx.b(), 0.0, snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx)
                  .a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 128.0F))
                  .d();
               snowmanx.b(snowmanxx.b(), 0.0, snowmanxxxxxxxxxxxxxxxxxxx).a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 128.0F)).d();
               snowmanxxxxxxxxxxxxxxxxxxx++;
            }
         }

         snowmanxxxxxxxxxxxxxxxx = Math.max((double)ns.c(snowmanxxxxx - snowmanxxx), snowmanxx.b());
         snowmanxxxxxxxxxxxxxxxxx = Math.min((double)ns.f(snowmanxxxxx + snowmanxxx), snowmanxx.d());
         if (snowmanxxxxxxx > snowmanxx.e() - snowmanxxx) {
            float snowmanxxxxxxxxxxxxxxxxxx = 0.0F;

            for (double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxx += 0.5F) {
               double snowmanxxxxxxxxxxxxxxxxxxxx = Math.min(1.0, snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx);
               float snowmanxxxxxxxxxxxxxxxxxxxxx = (float)snowmanxxxxxxxxxxxxxxxxxxxx * 0.5F;
               snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxx, 256.0, snowmanxx.e()).a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 0.0F)).d();
               snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx, 256.0, snowmanxx.e())
                  .a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 0.0F))
                  .d();
               snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx, 0.0, snowmanxx.e())
                  .a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 128.0F))
                  .d();
               snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxx, 0.0, snowmanxx.e()).a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 128.0F)).d();
               snowmanxxxxxxxxxxxxxxxxxxx++;
            }
         }

         if (snowmanxxxxxxx < snowmanxx.c() + snowmanxxx) {
            float snowmanxxxxxxxxxxxxxxxxxx = 0.0F;

            for (double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxx += 0.5F) {
               double snowmanxxxxxxxxxxxxxxxxxxxx = Math.min(1.0, snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxx);
               float snowmanxxxxxxxxxxxxxxxxxxxxx = (float)snowmanxxxxxxxxxxxxxxxxxxxx * 0.5F;
               snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxx, 256.0, snowmanxx.c()).a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 0.0F)).d();
               snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx, 256.0, snowmanxx.c())
                  .a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 0.0F))
                  .d();
               snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx, 0.0, snowmanxx.c())
                  .a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 128.0F))
                  .d();
               snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxx, 0.0, snowmanxx.c()).a((double)(snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxxxxxxxx + 128.0F)).d();
               snowmanxxxxxxxxxxxxxxxxxxx++;
            }
         }

         snowman.b();
         snowmanx.c(0.0, 0.0, 0.0);
         bfl.o();
         bfl.c();
         bfl.a(0.0F, 0.0F);
         bfl.r();
         bfl.d();
         bfl.k();
         bfl.F();
         bfl.a(true);
      }
   }

   private void s() {
      bfl.a(774, 768, 1, 0);
      bfl.l();
      bfl.c(1.0F, 1.0F, 1.0F, 0.5F);
      bfl.a(-3.0F, -3.0F);
      bfl.q();
      bfl.a(516, 0.1F);
      bfl.d();
      bfl.E();
   }

   private void t() {
      bfl.c();
      bfl.a(0.0F, 0.0F);
      bfl.r();
      bfl.d();
      bfl.a(true);
      bfl.F();
   }

   public void a(bfx var1, bfd var2, pk var3, float var4) {
      double snowman = snowman.P + (snowman.s - snowman.P) * snowman;
      double snowmanx = snowman.Q + (snowman.t - snowman.Q) * snowman;
      double snowmanxx = snowman.R + (snowman.u - snowman.R) * snowman;
      if (!this.x.isEmpty()) {
         this.i.a(bmh.g);
         this.s();
         snowman.a(7, bms.a);
         snowman.c(-snowman, -snowmanx, -snowmanxx);
         snowman.c();
         Iterator<kw> snowmanxxx = this.x.values().iterator();

         while (snowmanxxx.hasNext()) {
            kw snowmanxxxx = snowmanxxx.next();
            cj snowmanxxxxx = snowmanxxxx.b();
            double snowmanxxxxxx = snowmanxxxxx.n() - snowman;
            double snowmanxxxxxxx = snowmanxxxxx.o() - snowmanx;
            double snowmanxxxxxxxx = snowmanxxxxx.p() - snowmanxx;
            afh snowmanxxxxxxxxx = this.k.p(snowmanxxxxx).c();
            if (!(snowmanxxxxxxxxx instanceof afs) && !(snowmanxxxxxxxxx instanceof agp) && !(snowmanxxxxxxxxx instanceof ajl) && !(snowmanxxxxxxxxx instanceof ajm)) {
               if (snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxx * snowmanxxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxx > 1024.0) {
                  snowmanxxx.remove();
               } else {
                  alz snowmanxxxxxxxxxx = this.k.p(snowmanxxxxx);
                  if (snowmanxxxxxxxxxx.c().t() != arm.a) {
                     int snowmanxxxxxxxxxxx = snowmanxxxx.c();
                     bmi snowmanxxxxxxxxxxxx = this.z[snowmanxxxxxxxxxxx];
                     bgd snowmanxxxxxxxxxxxxx = this.h.ae();
                     snowmanxxxxxxxxxxxxx.a(snowmanxxxxxxxxxx, snowmanxxxxx, snowmanxxxxxxxxxxxx, this.k);
                  }
               }
            }
         }

         snowman.b();
         snowman.c(0.0, 0.0, 0.0);
         this.t();
      }
   }

   public void a(wn var1, auh var2, int var3, float var4) {
      if (snowman == 0 && snowman.a == auh.a.b) {
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.c(0.0F, 0.0F, 0.0F, 0.4F);
         GL11.glLineWidth(2.0F);
         bfl.x();
         bfl.a(false);
         float snowman = 0.002F;
         cj snowmanx = snowman.a();
         afh snowmanxx = this.k.p(snowmanx).c();
         if (snowmanxx.t() != arm.a && this.k.af().a(snowmanx)) {
            snowmanxx.a((adq)this.k, snowmanx);
            double snowmanxxx = snowman.P + (snowman.s - snowman.P) * snowman;
            double snowmanxxxx = snowman.Q + (snowman.t - snowman.Q) * snowman;
            double snowmanxxxxx = snowman.R + (snowman.u - snowman.R) * snowman;
            a(snowmanxx.b((adm)this.k, snowmanx).b(0.002F, 0.002F, 0.002F).c(-snowmanxxx, -snowmanxxxx, -snowmanxxxxx));
         }

         bfl.a(true);
         bfl.w();
         bfl.k();
      }
   }

   public static void a(aug var0) {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      snowmanx.a(3, bms.e);
      snowmanx.b(snowman.a, snowman.b, snowman.c).d();
      snowmanx.b(snowman.d, snowman.b, snowman.c).d();
      snowmanx.b(snowman.d, snowman.b, snowman.f).d();
      snowmanx.b(snowman.a, snowman.b, snowman.f).d();
      snowmanx.b(snowman.a, snowman.b, snowman.c).d();
      snowman.b();
      snowmanx.a(3, bms.e);
      snowmanx.b(snowman.a, snowman.e, snowman.c).d();
      snowmanx.b(snowman.d, snowman.e, snowman.c).d();
      snowmanx.b(snowman.d, snowman.e, snowman.f).d();
      snowmanx.b(snowman.a, snowman.e, snowman.f).d();
      snowmanx.b(snowman.a, snowman.e, snowman.c).d();
      snowman.b();
      snowmanx.a(1, bms.e);
      snowmanx.b(snowman.a, snowman.b, snowman.c).d();
      snowmanx.b(snowman.a, snowman.e, snowman.c).d();
      snowmanx.b(snowman.d, snowman.b, snowman.c).d();
      snowmanx.b(snowman.d, snowman.e, snowman.c).d();
      snowmanx.b(snowman.d, snowman.b, snowman.f).d();
      snowmanx.b(snowman.d, snowman.e, snowman.f).d();
      snowmanx.b(snowman.a, snowman.b, snowman.f).d();
      snowmanx.b(snowman.a, snowman.e, snowman.f).d();
      snowman.b();
   }

   public static void a(aug var0, int var1, int var2, int var3, int var4) {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      snowmanx.a(3, bms.f);
      snowmanx.b(snowman.a, snowman.b, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.d, snowman.b, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.d, snowman.b, snowman.f).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.a, snowman.b, snowman.f).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.a, snowman.b, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowman.b();
      snowmanx.a(3, bms.f);
      snowmanx.b(snowman.a, snowman.e, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.d, snowman.e, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.d, snowman.e, snowman.f).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.a, snowman.e, snowman.f).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.a, snowman.e, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowman.b();
      snowmanx.a(1, bms.f);
      snowmanx.b(snowman.a, snowman.b, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.a, snowman.e, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.d, snowman.b, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.d, snowman.e, snowman.c).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.d, snowman.b, snowman.f).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.d, snowman.e, snowman.f).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.a, snowman.b, snowman.f).b(snowman, snowman, snowman, snowman).d();
      snowmanx.b(snowman.a, snowman.e, snowman.f).b(snowman, snowman, snowman, snowman).d();
      snowman.b();
   }

   private void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.o.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(cj var1) {
      int snowman = snowman.n();
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p();
      this.b(snowman - 1, snowmanx - 1, snowmanxx - 1, snowman + 1, snowmanx + 1, snowmanxx + 1);
   }

   @Override
   public void b(cj var1) {
      int snowman = snowman.n();
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p();
      this.b(snowman - 1, snowmanx - 1, snowmanxx - 1, snowman + 1, snowmanx + 1, snowmanxx + 1);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b(snowman - 1, snowman - 1, snowman - 1, snowman + 1, snowman + 1, snowman + 1);
   }

   @Override
   public void a(String var1, cj var2) {
      bpj snowman = this.y.get(snowman);
      if (snowman != null) {
         this.h.W().b(snowman);
         this.y.remove(snowman);
      }

      if (snowman != null) {
         aak snowmanx = aak.b(snowman);
         if (snowmanx != null) {
            this.h.q.a(snowmanx.g());
         }

         bpj var5 = bpf.a(new jy(snowman), snowman.n(), snowman.o(), snowman.p());
         this.y.put(snowman, var5);
         this.h.W().a(var5);
      }
   }

   @Override
   public void a(String var1, double var2, double var4, double var6, float var8, float var9) {
   }

   @Override
   public void a(wn var1, String var2, double var3, double var5, double var7, float var9, float var10) {
   }

   @Override
   public void a(int var1, boolean var2, final double var3, final double var5, final double var7, double var9, double var11, double var13, int... var15) {
      try {
         this.b(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } catch (Throwable var19) {
         b snowman = b.a(var19, "Exception while adding particle");
         c snowmanx = snowman.a("Particle being added");
         snowmanx.a("ID", snowman);
         if (snowman != null) {
            snowmanx.a("Parameters", snowman);
         }

         snowmanx.a("Position", new Callable<String>() {
            public String a() throws Exception {
               return c.a(snowman, snowman, snowman);
            }
         });
         throw new e(snowman);
      }
   }

   private void a(cy var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.a(snowman.c(), snowman.e(), snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   private beb b(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      if (this.h != null && this.h.ac() != null && this.h.j != null) {
         int snowman = this.h.t.aM;
         if (snowman == 1 && this.k.s.nextInt(3) == 0) {
            snowman = 2;
         }

         double snowmanx = this.h.ac().s - snowman;
         double snowmanxx = this.h.ac().t - snowman;
         double snowmanxxx = this.h.ac().u - snowman;
         if (snowman) {
            return this.h.j.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         } else {
            double snowmanxxxx = 16.0;
            if (snowmanx * snowmanx + snowmanxx * snowmanxx + snowmanxxx * snowmanxxx > 256.0) {
               return null;
            } else {
               return snowman > 1 ? null : this.h.j.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
            }
         }
      } else {
         return null;
      }
   }

   @Override
   public void a(pk var1) {
   }

   @Override
   public void b(pk var1) {
   }

   public void k() {
   }

   @Override
   public void a(int var1, cj var2, int var3) {
      switch (snowman) {
         case 1013:
         case 1018:
            if (this.h.ac() != null) {
               double snowman = snowman.n() - this.h.ac().s;
               double snowmanx = snowman.o() - this.h.ac().t;
               double snowmanxx = snowman.p() - this.h.ac().u;
               double snowmanxxx = Math.sqrt(snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx);
               double snowmanxxxx = this.h.ac().s;
               double snowmanxxxxx = this.h.ac().t;
               double snowmanxxxxxx = this.h.ac().u;
               if (snowmanxxx > 0.0) {
                  snowmanxxxx += snowman / snowmanxxx * 2.0;
                  snowmanxxxxx += snowmanx / snowmanxxx * 2.0;
                  snowmanxxxxxx += snowmanxx / snowmanxxx * 2.0;
               }

               if (snowman == 1013) {
                  this.k.a(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, "mob.wither.spawn", 1.0F, 1.0F, false);
               } else {
                  this.k.a(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, "mob.enderdragon.end", 5.0F, 1.0F, false);
               }
            }
      }
   }

   @Override
   public void a(wn var1, int var2, cj var3, int var4) {
      Random snowman = this.k.s;
      switch (snowman) {
         case 1000:
            this.k.a(snowman, "random.click", 1.0F, 1.0F, false);
            break;
         case 1001:
            this.k.a(snowman, "random.click", 1.0F, 1.2F, false);
            break;
         case 1002:
            this.k.a(snowman, "random.bow", 1.0F, 1.2F, false);
            break;
         case 1003:
            this.k.a(snowman, "random.door_open", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1004:
            this.k.a(snowman, "random.fizz", 0.5F, 2.6F + (snowman.nextFloat() - snowman.nextFloat()) * 0.8F, false);
            break;
         case 1005:
            if (zw.b(snowman) instanceof aak) {
               this.k.a(snowman, "records." + ((aak)zw.b(snowman)).a);
            } else {
               this.k.a(snowman, null);
            }
            break;
         case 1006:
            this.k.a(snowman, "random.door_close", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1007:
            this.k.a(snowman, "mob.ghast.charge", 10.0F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1008:
            this.k.a(snowman, "mob.ghast.fireball", 10.0F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1009:
            this.k.a(snowman, "mob.ghast.fireball", 2.0F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1010:
            this.k.a(snowman, "mob.zombie.wood", 2.0F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1011:
            this.k.a(snowman, "mob.zombie.metal", 2.0F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1012:
            this.k.a(snowman, "mob.zombie.woodbreak", 2.0F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1014:
            this.k.a(snowman, "mob.wither.shoot", 2.0F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1015:
            this.k.a(snowman, "mob.bat.takeoff", 0.05F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1016:
            this.k.a(snowman, "mob.zombie.infect", 2.0F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1017:
            this.k.a(snowman, "mob.zombie.unfect", 2.0F, (snowman.nextFloat() - snowman.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1020:
            this.k.a(snowman, "random.anvil_break", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1021:
            this.k.a(snowman, "random.anvil_use", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1022:
            this.k.a(snowman, "random.anvil_land", 0.3F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2000:
            int snowmanx = snowman % 3 - 1;
            int snowmanxx = snowman / 3 % 3 - 1;
            double snowmanxxx = snowman.n() + snowmanx * 0.6 + 0.5;
            double snowmanxxxx = snowman.o() + 0.5;
            double snowmanxxxxx = snowman.p() + snowmanxx * 0.6 + 0.5;

            for (int snowmanxxxxxx = 0; snowmanxxxxxx < 10; snowmanxxxxxx++) {
               double snowmanxxxxxxx = snowman.nextDouble() * 0.2 + 0.01;
               double snowmanxxxxxxxx = snowmanxxx + snowmanx * 0.01 + (snowman.nextDouble() - 0.5) * snowmanxx * 0.5;
               double snowmanxxxxxxxxxx = snowmanxxxx + (snowman.nextDouble() - 0.5) * 0.5;
               double snowmanxxxxxxxxxxx = snowmanxxxxx + snowmanxx * 0.01 + (snowman.nextDouble() - 0.5) * snowmanx * 0.5;
               double snowmanxxxxxxxxxxxx = snowmanx * snowmanxxxxxxx + snowman.nextGaussian() * 0.01;
               double snowmanxxxxxxxxxxxxx = -0.03 + snowman.nextGaussian() * 0.01;
               double snowmanxxxxxxxxxxxxxx = snowmanxx * snowmanxxxxxxx + snowman.nextGaussian() * 0.01;
               this.a(cy.l, snowmanxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx);
            }
            break;
         case 2001:
            afh snowmanx = afh.c(snowman & 4095);
            if (snowmanx.t() != arm.a) {
               this.h.W().a(new bpf(new jy(snowmanx.H.a()), (snowmanx.H.d() + 1.0F) / 2.0F, snowmanx.H.e() * 0.8F, snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F));
            }

            this.h.j.a(snowman, snowmanx.a(snowman >> 12 & 0xFF));
            break;
         case 2002:
            double snowmanx = snowman.n();
            double snowmanxx = snowman.o();
            double snowmanxxx = snowman.p();

            for (int snowmanxxxx = 0; snowmanxxxx < 8; snowmanxxxx++) {
               this.a(cy.K, snowmanx, snowmanxx, snowmanxxx, snowman.nextGaussian() * 0.15, snowman.nextDouble() * 0.2, snowman.nextGaussian() * 0.15, zw.b(zy.bz), snowman);
            }

            int snowmanxxxx = zy.bz.g(snowman);
            float snowmanxxxxx = (snowmanxxxx >> 16 & 0xFF) / 255.0F;
            float snowmanxxxxxx = (snowmanxxxx >> 8 & 0xFF) / 255.0F;
            float snowmanxxxxxxx = (snowmanxxxx >> 0 & 0xFF) / 255.0F;
            cy snowmanxxxxxxxx = cy.n;
            if (zy.bz.h(snowman)) {
               snowmanxxxxxxxx = cy.o;
            }

            for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 100; snowmanxxxxxxxxx++) {
               double snowmanxxxxxxxxxx = snowman.nextDouble() * 4.0;
               double snowmanxxxxxxxxxxx = snowman.nextDouble() * Math.PI * 2.0;
               double snowmanxxxxxxxxxxxx = Math.cos(snowmanxxxxxxxxxxx) * snowmanxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxx = 0.01 + snowman.nextDouble() * 0.5;
               double snowmanxxxxxxxxxxxxxx = Math.sin(snowmanxxxxxxxxxxx) * snowmanxxxxxxxxxx;
               beb snowmanxxxxxxxxxxxxxxx = this.b(
                  snowmanxxxxxxxx.c(),
                  snowmanxxxxxxxx.e(),
                  snowmanx + snowmanxxxxxxxxxxxx * 0.1,
                  snowmanxx + 0.3,
                  snowmanxxx + snowmanxxxxxxxxxxxxxx * 0.1,
                  snowmanxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxx
               );
               if (snowmanxxxxxxxxxxxxxxx != null) {
                  float snowmanxxxxxxxxxxxxxxxx = 0.75F + snowman.nextFloat() * 0.25F;
                  snowmanxxxxxxxxxxxxxxx.b(snowmanxxxxx * snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxx * snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxx * snowmanxxxxxxxxxxxxxxxx);
                  snowmanxxxxxxxxxxxxxxx.a((float)snowmanxxxxxxxxxx);
               }
            }

            this.k.a(snowman, "game.potion.smash", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2003:
            double snowmanx = snowman.n() + 0.5;
            double snowmanxx = snowman.o();
            double snowmanxxx = snowman.p() + 0.5;

            for (int snowmanxxxx = 0; snowmanxxxx < 8; snowmanxxxx++) {
               this.a(cy.K, snowmanx, snowmanxx, snowmanxxx, snowman.nextGaussian() * 0.15, snowman.nextDouble() * 0.2, snowman.nextGaussian() * 0.15, zw.b(zy.bH));
            }

            for (double snowmanxxxx = 0.0; snowmanxxxx < Math.PI * 2; snowmanxxxx += Math.PI / 20) {
               this.a(cy.y, snowmanx + Math.cos(snowmanxxxx) * 5.0, snowmanxx - 0.4, snowmanxxx + Math.sin(snowmanxxxx) * 5.0, Math.cos(snowmanxxxx) * -5.0, 0.0, Math.sin(snowmanxxxx) * -5.0);
               this.a(cy.y, snowmanx + Math.cos(snowmanxxxx) * 5.0, snowmanxx - 0.4, snowmanxxx + Math.sin(snowmanxxxx) * 5.0, Math.cos(snowmanxxxx) * -7.0, 0.0, Math.sin(snowmanxxxx) * -7.0);
            }
            break;
         case 2004:
            for (int snowmanx = 0; snowmanx < 20; snowmanx++) {
               double snowmanxx = snowman.n() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               double snowmanxxx = snowman.o() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               double snowmanxxxx = snowman.p() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               this.k.a(cy.l, snowmanxx, snowmanxxx, snowmanxxxx, 0.0, 0.0, 0.0, new int[0]);
               this.k.a(cy.A, snowmanxx, snowmanxxx, snowmanxxxx, 0.0, 0.0, 0.0, new int[0]);
            }
            break;
         case 2005:
            ze.a(this.k, snowman, snowman);
      }
   }

   @Override
   public void b(int var1, cj var2, int var3) {
      if (snowman >= 0 && snowman < 10) {
         kw snowman = this.x.get(snowman);
         if (snowman == null || snowman.b().n() != snowman.n() || snowman.b().o() != snowman.o() || snowman.b().p() != snowman.p()) {
            snowman = new kw(snowman, snowman);
            this.x.put(snowman, snowman);
         }

         snowman.a(snowman);
         snowman.b(this.w);
      } else {
         this.x.remove(snowman);
      }
   }

   public void m() {
      this.ac = true;
   }

   public void a(Collection<akw> var1, Collection<akw> var2) {
      synchronized (this.n) {
         this.n.removeAll(snowman);
         this.n.addAll(snowman);
      }
   }

   class a {
      final bht a;
      final cq b;
      final Set<cq> c = EnumSet.noneOf(cq.class);
      final int d;

      private a(bht var2, cq var3, int var4) {
         this.a = snowman;
         this.b = snowman;
         this.d = snowman;
      }
   }
}
