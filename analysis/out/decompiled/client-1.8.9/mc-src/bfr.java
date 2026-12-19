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
      this.h = ☃;
      this.j = ☃.af();
      this.i = ☃.P();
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
      bmh ☃ = this.h.T();

      for (int ☃x = 0; ☃x < this.z.length; ☃x++) {
         this.z[☃x] = ☃.a("minecraft:blocks/destroy_stage_" + ☃x);
      }
   }

   public void b() {
      if (bqs.O) {
         if (blu.b() == null) {
            blu.a();
         }

         jy ☃ = new jy("shaders/post/entity_outline.json");

         try {
            this.B = new blr(this.h.P(), this.h.Q(), this.h.b(), ☃);
            this.B.a(this.h.d, this.h.e);
            this.A = this.B.a("final");
         } catch (IOException var3) {
            b.warn("Failed to load shader: " + ☃, var3);
            this.B = null;
            this.A = null;
         } catch (JsonSyntaxException var4) {
            b.warn("Failed to load shader: " + ☃, var4);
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
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      if (this.v != null) {
         this.v.c();
      }

      if (this.r >= 0) {
         avd.b(this.r);
         this.r = -1;
      }

      if (this.Y) {
         this.v = new bmt(this.s);
         this.a(☃x, -16.0F, true);
         ☃x.e();
         ☃x.b();
         this.v.a(☃x.f());
      } else {
         this.r = avd.a(1);
         GL11.glNewList(this.r, 4864);
         this.a(☃x, -16.0F, true);
         ☃.b();
         GL11.glEndList();
      }
   }

   private void p() {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      if (this.u != null) {
         this.u.c();
      }

      if (this.q >= 0) {
         avd.b(this.q);
         this.q = -1;
      }

      if (this.Y) {
         this.u = new bmt(this.s);
         this.a(☃x, 16.0F, false);
         ☃x.e();
         ☃x.b();
         this.u.a(☃x.f());
      } else {
         this.q = avd.a(1);
         GL11.glNewList(this.q, 4864);
         this.a(☃x, 16.0F, false);
         ☃.b();
         GL11.glEndList();
      }
   }

   private void a(bfd var1, float var2, boolean var3) {
      int ☃ = 64;
      int ☃x = 6;
      ☃.a(7, bms.e);

      for (int ☃xx = -384; ☃xx <= 384; ☃xx += 64) {
         for (int ☃xxx = -384; ☃xxx <= 384; ☃xxx += 64) {
            float ☃xxxx = ☃xx;
            float ☃xxxxx = ☃xx + 64;
            if (☃) {
               ☃xxxxx = ☃xx;
               ☃xxxx = ☃xx + 64;
            }

            ☃.b((double)☃xxxx, (double)☃, (double)☃xxx).d();
            ☃.b((double)☃xxxxx, (double)☃, (double)☃xxx).d();
            ☃.b((double)☃xxxxx, (double)☃, (double)(☃xxx + 64)).d();
            ☃.b((double)☃xxxx, (double)☃, (double)(☃xxx + 64)).d();
         }
      }
   }

   private void q() {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      if (this.t != null) {
         this.t.c();
      }

      if (this.p >= 0) {
         avd.b(this.p);
         this.p = -1;
      }

      if (this.Y) {
         this.t = new bmt(this.s);
         this.a(☃x);
         ☃x.e();
         ☃x.b();
         this.t.a(☃x.f());
      } else {
         this.p = avd.a(1);
         bfl.E();
         GL11.glNewList(this.p, 4864);
         this.a(☃x);
         ☃.b();
         GL11.glEndList();
         bfl.F();
      }
   }

   private void a(bfd var1) {
      Random ☃ = new Random(10842L);
      ☃.a(7, bms.e);

      for (int ☃x = 0; ☃x < 1500; ☃x++) {
         double ☃xx = ☃.nextFloat() * 2.0F - 1.0F;
         double ☃xxx = ☃.nextFloat() * 2.0F - 1.0F;
         double ☃xxxx = ☃.nextFloat() * 2.0F - 1.0F;
         double ☃xxxxx = 0.15F + ☃.nextFloat() * 0.1F;
         double ☃xxxxxx = ☃xx * ☃xx + ☃xxx * ☃xxx + ☃xxxx * ☃xxxx;
         if (☃xxxxxx < 1.0 && ☃xxxxxx > 0.01) {
            ☃xxxxxx = 1.0 / Math.sqrt(☃xxxxxx);
            ☃xx *= ☃xxxxxx;
            ☃xxx *= ☃xxxxxx;
            ☃xxxx *= ☃xxxxxx;
            double ☃xxxxxxx = ☃xx * 100.0;
            double ☃xxxxxxxx = ☃xxx * 100.0;
            double ☃xxxxxxxxx = ☃xxxx * 100.0;
            double ☃xxxxxxxxxx = Math.atan2(☃xx, ☃xxxx);
            double ☃xxxxxxxxxxx = Math.sin(☃xxxxxxxxxx);
            double ☃xxxxxxxxxxxx = Math.cos(☃xxxxxxxxxx);
            double ☃xxxxxxxxxxxxx = Math.atan2(Math.sqrt(☃xx * ☃xx + ☃xxxx * ☃xxxx), ☃xxx);
            double ☃xxxxxxxxxxxxxx = Math.sin(☃xxxxxxxxxxxxx);
            double ☃xxxxxxxxxxxxxxx = Math.cos(☃xxxxxxxxxxxxx);
            double ☃xxxxxxxxxxxxxxxx = ☃.nextDouble() * Math.PI * 2.0;
            double ☃xxxxxxxxxxxxxxxxx = Math.sin(☃xxxxxxxxxxxxxxxx);
            double ☃xxxxxxxxxxxxxxxxxx = Math.cos(☃xxxxxxxxxxxxxxxx);

            for (int ☃xxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxx++) {
               double ☃xxxxxxxxxxxxxxxxxxxx = 0.0;
               double ☃xxxxxxxxxxxxxxxxxxxxx = ((☃xxxxxxxxxxxxxxxxxxx & 2) - 1) * ☃xxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxx = ((☃xxxxxxxxxxxxxxxxxxx + 1 & 2) - 1) * ☃xxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxx = 0.0;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx + 0.0 * ☃xxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0 * ☃xxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxx;
               ☃.b(☃xxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx).d();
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
      this.j.a(☃);
      this.k = ☃;
      if (☃ != null) {
         ☃.a(this);
         this.a();
      }
   }

   public void a() {
      if (this.k != null) {
         this.ac = true;
         afi.t.b(this.h.t.i);
         afi.u.b(this.h.t.i);
         this.P = this.h.t.c;
         boolean ☃ = this.Y;
         this.Y = bqs.f();
         if (☃ && !this.Y) {
            this.O = new bft();
            this.a = new bhr();
         } else if (!☃ && this.Y) {
            this.O = new bfy();
            this.a = new bhv();
         }

         if (☃ != this.Y) {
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
            pk ☃x = this.h.ac();
            if (☃x != null) {
               this.o.a(☃x.s, ☃x.u);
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
            this.B.a(☃, ☃);
         }
      }
   }

   public void a(pk var1, bia var2, float var3) {
      if (this.Q > 0) {
         this.Q--;
      } else {
         double ☃ = ☃.p + (☃.s - ☃.p) * ☃;
         double ☃x = ☃.q + (☃.t - ☃.q) * ☃;
         double ☃xx = ☃.r + (☃.u - ☃.r) * ☃;
         this.k.B.a("prepare");
         bhc.a.a(this.k, this.h.P(), this.h.k, this.h.ac(), ☃);
         this.j.a(this.k, this.h.k, this.h.ac(), this.h.i, this.h.t, ☃);
         this.R = 0;
         this.S = 0;
         this.T = 0;
         pk ☃xxx = this.h.ac();
         double ☃xxxx = ☃xxx.P + (☃xxx.s - ☃xxx.P) * ☃;
         double ☃xxxxx = ☃xxx.Q + (☃xxx.t - ☃xxx.Q) * ☃;
         double ☃xxxxxx = ☃xxx.R + (☃xxx.u - ☃xxx.R) * ☃;
         bhc.b = ☃xxxx;
         bhc.c = ☃xxxxx;
         bhc.d = ☃xxxxxx;
         this.j.a(☃xxxx, ☃xxxxx, ☃xxxxxx);
         this.h.o.i();
         this.k.B.c("global");
         List<pk> ☃xxxxxxx = this.k.E();
         this.R = ☃xxxxxxx.size();

         for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < this.k.k.size(); ☃xxxxxxxx++) {
            pk ☃xxxxxxxxx = this.k.k.get(☃xxxxxxxx);
            this.S++;
            if (☃xxxxxxxxx.h(☃, ☃x, ☃xx)) {
               this.j.a(☃xxxxxxxxx, ☃);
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

            for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < ☃xxxxxxx.size(); ☃xxxxxxxxx++) {
               pk ☃xxxxxxxxxx = ☃xxxxxxx.get(☃xxxxxxxxx);
               boolean ☃xxxxxxxxxxx = this.h.ac() instanceof pr && ((pr)this.h.ac()).bJ();
               boolean ☃xxxxxxxxxxxx = ☃xxxxxxxxxx.h(☃, ☃x, ☃xx)
                  && (☃xxxxxxxxxx.ah || ☃.a(☃xxxxxxxxxx.aR()) || ☃xxxxxxxxxx.l == this.h.h)
                  && ☃xxxxxxxxxx instanceof wn;
               if ((☃xxxxxxxxxx != this.h.ac() || this.h.t.aB != 0 || ☃xxxxxxxxxxx) && ☃xxxxxxxxxxxx) {
                  this.j.a(☃xxxxxxxxxx, ☃);
               }
            }

            this.j.c(false);
            avc.b();
            bfl.a(false);
            this.B.a(☃);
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

         for (bfr.a ☃xxxxxxxxxx : this.m) {
            amy ☃xxxxxxxxxxx = this.k.f(☃xxxxxxxxxx.a.j());
            ne<pk> ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.s()[☃xxxxxxxxxx.a.j().o() / 16];
            if (!☃xxxxxxxxxxxx.isEmpty()) {
               for (pk ☃xxxxxxxxxxxxx : ☃xxxxxxxxxxxx) {
                  boolean ☃xxxxxxxxxxxxxx = this.j.a(☃xxxxxxxxxxxxx, ☃, ☃, ☃x, ☃xx) || ☃xxxxxxxxxxxxx.l == this.h.h;
                  if (☃xxxxxxxxxxxxxx) {
                     boolean ☃xxxxxxxxxxxxxxx = this.h.ac() instanceof pr ? ((pr)this.h.ac()).bJ() : false;
                     if (☃xxxxxxxxxxxxx == this.h.ac() && this.h.t.aB == 0 && !☃xxxxxxxxxxxxxxx
                        || ☃xxxxxxxxxxxxx.t >= 0.0 && ☃xxxxxxxxxxxxx.t < 256.0 && !this.k.e(new cj(☃xxxxxxxxxxxxx))) {
                        continue;
                     }

                     this.S++;
                     this.j.a(☃xxxxxxxxxxxxx, ☃);
                  }

                  if (!☃xxxxxxxxxxxxxx && ☃xxxxxxxxxxxxx instanceof xd) {
                     this.h.af().b(☃xxxxxxxxxxxxx, ☃);
                  }
               }
            }
         }

         this.k.B.c("blockentities");
         avc.b();

         for (bfr.a ☃xxxxxxxxxxx : this.m) {
            List<akw> ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.a.g().b();
            if (!☃xxxxxxxxxxxx.isEmpty()) {
               for (akw ☃xxxxxxxxxxxxx : ☃xxxxxxxxxxxx) {
                  bhc.a.a(☃xxxxxxxxxxxxx, ☃, -1);
               }
            }
         }

         synchronized (this.n) {
            for (akw ☃xxxxxxxxxxxx : this.n) {
               bhc.a.a(☃xxxxxxxxxxxx, ☃, -1);
            }
         }

         this.s();

         for (kw ☃xxxxxxxxxxxx : this.x.values()) {
            cj ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxx.b();
            akw ☃xxxxxxxxxxxxxxx = this.k.s(☃xxxxxxxxxxxxx);
            if (☃xxxxxxxxxxxxxxx instanceof aky) {
               aky ☃xxxxxxxxxxxxxxxx = (aky)☃xxxxxxxxxxxxxxx;
               if (☃xxxxxxxxxxxxxxxx.h != null) {
                  ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.a(cq.e);
                  ☃xxxxxxxxxxxxxxx = this.k.s(☃xxxxxxxxxxxxx);
               } else if (☃xxxxxxxxxxxxxxxx.f != null) {
                  ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.a(cq.c);
                  ☃xxxxxxxxxxxxxxx = this.k.s(☃xxxxxxxxxxxxx);
               }
            }

            afh ☃xxxxxxxxxxxxxxxx = this.k.p(☃xxxxxxxxxxxxx).c();
            if (☃xxxxxxxxxxxxxxx != null
               && (☃xxxxxxxxxxxxxxxx instanceof afs || ☃xxxxxxxxxxxxxxxx instanceof agp || ☃xxxxxxxxxxxxxxxx instanceof ajl || ☃xxxxxxxxxxxxxxxx instanceof ajm)
               )
             {
               bhc.a.a(☃xxxxxxxxxxxxxxx, ☃, ☃xxxxxxxxxxxx.c());
            }
         }

         this.t();
         this.h.o.h();
         this.h.A.b();
      }
   }

   public String f() {
      int ☃ = this.o.f.length;
      int ☃x = 0;

      for (bfr.a ☃xx : this.m) {
         bhq ☃xxx = ☃xx.a.b;
         if (☃xxx != bhq.a && !☃xxx.a()) {
            ☃x++;
         }
      }

      return String.format("C: %d/%d %sD: %d, %s", ☃x, ☃, this.h.G ? "(s) " : "", this.P, this.N.a());
   }

   public String g() {
      return "E: " + this.S + "/" + this.R + ", B: " + this.T + ", I: " + (this.R - this.T - this.S);
   }

   public void a(pk var1, double var2, bia var4, int var5, boolean var6) {
      if (this.h.t.c != this.P) {
         this.a();
      }

      this.k.B.a("camera");
      double ☃ = ☃.s - this.C;
      double ☃x = ☃.t - this.D;
      double ☃xx = ☃.u - this.E;
      if (this.F != ☃.ae || this.G != ☃.af || this.H != ☃.ag || ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx > 16.0) {
         this.C = ☃.s;
         this.D = ☃.t;
         this.E = ☃.u;
         this.F = ☃.ae;
         this.G = ☃.af;
         this.H = ☃.ag;
         this.o.a(☃.s, ☃.u);
      }

      this.k.B.c("renderlistcamera");
      double ☃xxx = ☃.P + (☃.s - ☃.P) * ☃;
      double ☃xxxx = ☃.Q + (☃.t - ☃.Q) * ☃;
      double ☃xxxxx = ☃.R + (☃.u - ☃.R) * ☃;
      this.O.a(☃xxx, ☃xxxx, ☃xxxxx);
      this.k.B.c("cull");
      if (this.V != null) {
         bic ☃xxxxxx = new bic(this.V);
         ☃xxxxxx.a(this.X.a, this.X.b, this.X.c);
         ☃ = ☃xxxxxx;
      }

      this.h.A.c("culling");
      cj ☃xxxxxx = new cj(☃xxx, ☃xxxx + ☃.aS(), ☃xxxxx);
      bht ☃xxxxxxx = this.o.a(☃xxxxxx);
      cj ☃xxxxxxxx = new cj(ns.c(☃xxx / 16.0) * 16, ns.c(☃xxxx / 16.0) * 16, ns.c(☃xxxxx / 16.0) * 16);
      this.ac = this.ac || !this.l.isEmpty() || ☃.s != this.I || ☃.t != this.J || ☃.u != this.K || ☃.z != this.L || ☃.y != this.M;
      this.I = ☃.s;
      this.J = ☃.t;
      this.K = ☃.u;
      this.L = ☃.z;
      this.M = ☃.y;
      boolean ☃xxxxxxxxx = this.V != null;
      if (!☃xxxxxxxxx && this.ac) {
         this.ac = false;
         this.m = Lists.newArrayList();
         Queue<bfr.a> ☃xxxxxxxxxx = Lists.newLinkedList();
         boolean ☃xxxxxxxxxxx = this.h.G;
         if (☃xxxxxxx != null) {
            boolean ☃xxxxxxxxxxxx = false;
            bfr.a ☃xxxxxxxxxxxxx = new bfr.a(☃xxxxxxx, null, 0);
            Set<cq> ☃xxxxxxxxxxxxxx = this.c(☃xxxxxx);
            if (☃xxxxxxxxxxxxxx.size() == 1) {
               Vector3f ☃xxxxxxxxxxxxxxx = this.a(☃, ☃);
               cq ☃xxxxxxxxxxxxxxxx = cq.a(☃xxxxxxxxxxxxxxx.x, ☃xxxxxxxxxxxxxxx.y, ☃xxxxxxxxxxxxxxx.z).d();
               ☃xxxxxxxxxxxxxx.remove(☃xxxxxxxxxxxxxxxx);
            }

            if (☃xxxxxxxxxxxxxx.isEmpty()) {
               ☃xxxxxxxxxxxx = true;
            }

            if (☃xxxxxxxxxxxx && !☃) {
               this.m.add(☃xxxxxxxxxxxxx);
            } else {
               if (☃ && this.k.p(☃xxxxxx).c().c()) {
                  ☃xxxxxxxxxxx = false;
               }

               ☃xxxxxxx.a(☃);
               ☃xxxxxxxxxx.add(☃xxxxxxxxxxxxx);
            }
         } else {
            int ☃xxxxxxxxxxxxxxx = ☃xxxxxx.o() > 0 ? 248 : 8;

            for (int ☃xxxxxxxxxxxxxxxx = -this.P; ☃xxxxxxxxxxxxxxxx <= this.P; ☃xxxxxxxxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxxxxxxxx = -this.P; ☃xxxxxxxxxxxxxxxxx <= this.P; ☃xxxxxxxxxxxxxxxxx++) {
                  bht ☃xxxxxxxxxxxxxxxxxx = this.o.a(new cj((☃xxxxxxxxxxxxxxxx << 4) + 8, ☃xxxxxxxxxxxxxxx, (☃xxxxxxxxxxxxxxxxx << 4) + 8));
                  if (☃xxxxxxxxxxxxxxxxxx != null && ☃.a(☃xxxxxxxxxxxxxxxxxx.c)) {
                     ☃xxxxxxxxxxxxxxxxxx.a(☃);
                     ☃xxxxxxxxxx.add(new bfr.a(☃xxxxxxxxxxxxxxxxxx, null, 0));
                  }
               }
            }
         }

         while (!☃xxxxxxxxxx.isEmpty()) {
            bfr.a ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxx.poll();
            bht ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.a;
            cq ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.b;
            cj ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx.j();
            this.m.add(☃xxxxxxxxxxxxxxx);

            for (cq ☃xxxxxxxxxxxxxxxxxxxx : cq.values()) {
               bht ☃xxxxxxxxxxxxxxxxxxxxx = this.a(☃xxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx);
               if ((!☃xxxxxxxxxxx || !☃xxxxxxxxxxxxxxx.c.contains(☃xxxxxxxxxxxxxxxxxxxx.d()))
                  && (!☃xxxxxxxxxxx || ☃xxxxxxxxxxxxxxxxxx == null || ☃xxxxxxxxxxxxxxxx.g().a(☃xxxxxxxxxxxxxxxxxx.d(), ☃xxxxxxxxxxxxxxxxxxxx))
                  && ☃xxxxxxxxxxxxxxxxxxxxx != null
                  && ☃xxxxxxxxxxxxxxxxxxxxx.a(☃)
                  && ☃.a(☃xxxxxxxxxxxxxxxxxxxxx.c)) {
                  bfr.a ☃xxxxxxxxxxxxxxxxxxxxxx = new bfr.a(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx.d + 1);
                  ☃xxxxxxxxxxxxxxxxxxxxxx.c.addAll(☃xxxxxxxxxxxxxxx.c);
                  ☃xxxxxxxxxxxxxxxxxxxxxx.c.add(☃xxxxxxxxxxxxxxxxxxxx);
                  ☃xxxxxxxxxx.add(☃xxxxxxxxxxxxxxxxxxxxxx);
               }
            }
         }
      }

      if (this.U) {
         this.a(☃xxx, ☃xxxx, ☃xxxxx);
         this.U = false;
      }

      this.N.e();
      Set<bht> ☃xxxxxxxxxx = this.l;
      this.l = Sets.newLinkedHashSet();

      for (bfr.a ☃xxxxxxxxxxx : this.m) {
         bht ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxx.a;
         if (☃xxxxxxxxxxxxxxx.l() || ☃xxxxxxxxxx.contains(☃xxxxxxxxxxxxxxx)) {
            this.ac = true;
            if (this.a(☃xxxxxxxx, ☃xxxxxxxxxxx.a)) {
               this.h.A.a("build near");
               this.N.b(☃xxxxxxxxxxxxxxx);
               ☃xxxxxxxxxxxxxxx.a(false);
               this.h.A.b();
            } else {
               this.l.add(☃xxxxxxxxxxxxxxx);
            }
         }
      }

      this.l.addAll(☃xxxxxxxxxx);
      this.h.A.b();
   }

   private boolean a(cj var1, bht var2) {
      cj ☃ = ☃.j();
      if (ns.a(☃.n() - ☃.n()) > 16) {
         return false;
      } else {
         return ns.a(☃.o() - ☃.o()) > 16 ? false : ns.a(☃.p() - ☃.p()) <= 16;
      }
   }

   private Set<cq> c(cj var1) {
      bhw ☃ = new bhw();
      cj ☃x = new cj(☃.n() >> 4 << 4, ☃.o() >> 4 << 4, ☃.p() >> 4 << 4);
      amy ☃xx = this.k.f(☃x);

      for (cj.a ☃xxx : cj.b(☃x, ☃x.a(15, 15, 15))) {
         if (☃xx.a(☃xxx).c()) {
            ☃.a(☃xxx);
         }
      }

      return ☃.b(☃);
   }

   private bht a(cj var1, bht var2, cq var3) {
      cj ☃ = ☃.a(☃);
      if (ns.a(☃.n() - ☃.n()) > this.P * 16) {
         return null;
      } else if (☃.o() < 0 || ☃.o() >= 256) {
         return null;
      } else {
         return ns.a(☃.p() - ☃.p()) > this.P * 16 ? null : this.o.a(☃);
      }
   }

   private void a(double var1, double var3, double var5) {
      this.V = new bib();
      ((bib)this.V).b();
      bqq ☃ = new bqq(this.V.c);
      ☃.transpose();
      bqq ☃x = new bqq(this.V.b);
      ☃x.transpose();
      bqq ☃xx = new bqq();
      bqq.mul(☃x, ☃, ☃xx);
      ☃xx.invert();
      this.X.a = ☃;
      this.X.b = ☃;
      this.X.c = ☃;
      this.W[0] = new Vector4f(-1.0F, -1.0F, -1.0F, 1.0F);
      this.W[1] = new Vector4f(1.0F, -1.0F, -1.0F, 1.0F);
      this.W[2] = new Vector4f(1.0F, 1.0F, -1.0F, 1.0F);
      this.W[3] = new Vector4f(-1.0F, 1.0F, -1.0F, 1.0F);
      this.W[4] = new Vector4f(-1.0F, -1.0F, 1.0F, 1.0F);
      this.W[5] = new Vector4f(1.0F, -1.0F, 1.0F, 1.0F);
      this.W[6] = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
      this.W[7] = new Vector4f(-1.0F, 1.0F, 1.0F, 1.0F);

      for (int ☃xxx = 0; ☃xxx < 8; ☃xxx++) {
         bqq.transform(☃xx, this.W[☃xxx], this.W[☃xxx]);
         this.W[☃xxx].x = this.W[☃xxx].x / this.W[☃xxx].w;
         this.W[☃xxx].y = this.W[☃xxx].y / this.W[☃xxx].w;
         this.W[☃xxx].z = this.W[☃xxx].z / this.W[☃xxx].w;
         this.W[☃xxx].w = 1.0F;
      }
   }

   protected Vector3f a(pk var1, double var2) {
      float ☃ = (float)(☃.B + (☃.z - ☃.B) * ☃);
      float ☃x = (float)(☃.A + (☃.y - ☃.A) * ☃);
      if (ave.A().t.aB == 2) {
         ☃ += 180.0F;
      }

      float ☃xx = ns.b(-☃x * (float) (Math.PI / 180.0) - (float) Math.PI);
      float ☃xxx = ns.a(-☃x * (float) (Math.PI / 180.0) - (float) Math.PI);
      float ☃xxxx = -ns.b(-☃ * (float) (Math.PI / 180.0));
      float ☃xxxxx = ns.a(-☃ * (float) (Math.PI / 180.0));
      return new Vector3f(☃xxx * ☃xxxx, ☃xxxxx, ☃xx * ☃xxxx);
   }

   public int a(adf var1, double var2, int var4, pk var5) {
      avc.a();
      if (☃ == adf.d) {
         this.h.A.a("translucent_sort");
         double ☃ = ☃.s - this.Z;
         double ☃x = ☃.t - this.aa;
         double ☃xx = ☃.u - this.ab;
         if (☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx > 1.0) {
            this.Z = ☃.s;
            this.aa = ☃.t;
            this.ab = ☃.u;
            int ☃xxx = 0;

            for (bfr.a ☃xxxx : this.m) {
               if (☃xxxx.a.b.d(☃) && ☃xxx++ < 15) {
                  this.N.c(☃xxxx.a);
               }
            }
         }

         this.h.A.b();
      }

      this.h.A.a("filterempty");
      int ☃ = 0;
      boolean ☃x = ☃ == adf.d;
      int ☃xx = ☃x ? this.m.size() - 1 : 0;
      int ☃xxx = ☃x ? -1 : this.m.size();
      int ☃xxxxx = ☃x ? -1 : 1;

      for (int ☃xxxxxx = ☃xx; ☃xxxxxx != ☃xxx; ☃xxxxxx += ☃xxxxx) {
         bht ☃xxxxxxx = this.m.get(☃xxxxxx).a;
         if (!☃xxxxxxx.g().b(☃)) {
            ☃++;
            this.O.a(☃xxxxxxx, ☃);
         }
      }

      this.h.A.c("render_" + ☃);
      this.a(☃);
      this.h.A.b();
      return ☃;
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

      this.O.a(☃);
      if (bqs.f()) {
         for (bmv ☃ : bms.a.h()) {
            bmv.b ☃x = ☃.b();
            int ☃xx = ☃.d();
            switch (☃x) {
               case a:
                  GL11.glDisableClientState(32884);
                  break;
               case d:
                  bqs.l(bqs.q + ☃xx);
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
      while (☃.hasNext()) {
         kw ☃ = ☃.next();
         int ☃x = ☃.d();
         if (this.w - ☃x > 400) {
            ☃.remove();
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
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();

      for (int ☃xx = 0; ☃xx < 6; ☃xx++) {
         bfl.E();
         if (☃xx == 1) {
            bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
         }

         if (☃xx == 2) {
            bfl.b(-90.0F, 1.0F, 0.0F, 0.0F);
         }

         if (☃xx == 3) {
            bfl.b(180.0F, 1.0F, 0.0F, 0.0F);
         }

         if (☃xx == 4) {
            bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
         }

         if (☃xx == 5) {
            bfl.b(-90.0F, 0.0F, 0.0F, 1.0F);
         }

         ☃x.a(7, bms.i);
         ☃x.b(-100.0, -100.0, -100.0).a(0.0, 0.0).b(40, 40, 40, 255).d();
         ☃x.b(-100.0, -100.0, 100.0).a(0.0, 16.0).b(40, 40, 40, 255).d();
         ☃x.b(100.0, -100.0, 100.0).a(16.0, 16.0).b(40, 40, 40, 255).d();
         ☃x.b(100.0, -100.0, -100.0).a(16.0, 0.0).b(40, 40, 40, 255).d();
         ☃.b();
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
         aui ☃ = this.k.a(this.h.ac(), ☃);
         float ☃x = (float)☃.a;
         float ☃xx = (float)☃.b;
         float ☃xxx = (float)☃.c;
         if (☃ != 2) {
            float ☃xxxx = (☃x * 30.0F + ☃xx * 59.0F + ☃xxx * 11.0F) / 100.0F;
            float ☃xxxxx = (☃x * 30.0F + ☃xx * 70.0F) / 100.0F;
            float ☃xxxxxx = (☃x * 30.0F + ☃xxx * 70.0F) / 100.0F;
            ☃x = ☃xxxx;
            ☃xx = ☃xxxxx;
            ☃xxx = ☃xxxxxx;
         }

         bfl.c(☃x, ☃xx, ☃xxx);
         bfx ☃xxxx = bfx.a();
         bfd ☃xxxxx = ☃xxxx.c();
         bfl.a(false);
         bfl.m();
         bfl.c(☃x, ☃xx, ☃xxx);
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
         float[] ☃xxxxxx = this.k.t.a(this.k.c(☃), ☃);
         if (☃xxxxxx != null) {
            bfl.x();
            bfl.j(7425);
            bfl.E();
            bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(ns.a(this.k.d(☃)) < 0.0F ? 180.0F : 0.0F, 0.0F, 0.0F, 1.0F);
            bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
            float ☃xxxxxxx = ☃xxxxxx[0];
            float ☃xxxxxxxx = ☃xxxxxx[1];
            float ☃xxxxxxxxx = ☃xxxxxx[2];
            if (☃ != 2) {
               float ☃xxxxxxxxxx = (☃xxxxxxx * 30.0F + ☃xxxxxxxx * 59.0F + ☃xxxxxxxxx * 11.0F) / 100.0F;
               float ☃xxxxxxxxxxx = (☃xxxxxxx * 30.0F + ☃xxxxxxxx * 70.0F) / 100.0F;
               float ☃xxxxxxxxxxxx = (☃xxxxxxx * 30.0F + ☃xxxxxxxxx * 70.0F) / 100.0F;
               ☃xxxxxxx = ☃xxxxxxxxxx;
               ☃xxxxxxxx = ☃xxxxxxxxxxx;
               ☃xxxxxxxxx = ☃xxxxxxxxxxxx;
            }

            ☃xxxxx.a(6, bms.f);
            ☃xxxxx.b(0.0, 100.0, 0.0).a(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxx[3]).d();
            int ☃xxxxxxxxxx = 16;

            for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx <= 16; ☃xxxxxxxxxxx++) {
               float ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx * (float) Math.PI * 2.0F / 16.0F;
               float ☃xxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxx);
               float ☃xxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxx);
               ☃xxxxx.b((double)(☃xxxxxxxxxxxxx * 120.0F), (double)(☃xxxxxxxxxxxxxx * 120.0F), (double)(-☃xxxxxxxxxxxxxx * 40.0F * ☃xxxxxx[3]))
                  .a(☃xxxxxx[0], ☃xxxxxx[1], ☃xxxxxx[2], 0.0F)
                  .d();
            }

            ☃xxxx.b();
            bfl.F();
            bfl.j(7424);
         }

         bfl.w();
         bfl.a(770, 1, 1, 0);
         bfl.E();
         float ☃xxxxxxx = 1.0F - this.k.j(☃);
         bfl.c(1.0F, 1.0F, 1.0F, ☃xxxxxxx);
         bfl.b(-90.0F, 0.0F, 1.0F, 0.0F);
         bfl.b(this.k.c(☃) * 360.0F, 1.0F, 0.0F, 0.0F);
         float ☃xxxxxxxx = 30.0F;
         this.i.a(d);
         ☃xxxxx.a(7, bms.g);
         ☃xxxxx.b((double)(-☃xxxxxxxx), 100.0, (double)(-☃xxxxxxxx)).a(0.0, 0.0).d();
         ☃xxxxx.b((double)☃xxxxxxxx, 100.0, (double)(-☃xxxxxxxx)).a(1.0, 0.0).d();
         ☃xxxxx.b((double)☃xxxxxxxx, 100.0, (double)☃xxxxxxxx).a(1.0, 1.0).d();
         ☃xxxxx.b((double)(-☃xxxxxxxx), 100.0, (double)☃xxxxxxxx).a(0.0, 1.0).d();
         ☃xxxx.b();
         ☃xxxxxxxx = 20.0F;
         this.i.a(c);
         int ☃xxxxxxxxx = this.k.x();
         int ☃xxxxxxxxxx = ☃xxxxxxxxx % 4;
         int ☃xxxxxxxxxxx = ☃xxxxxxxxx / 4 % 2;
         float ☃xxxxxxxxxxxx = (☃xxxxxxxxxx + 0) / 4.0F;
         float ☃xxxxxxxxxxxxx = (☃xxxxxxxxxxx + 0) / 2.0F;
         float ☃xxxxxxxxxxxxxx = (☃xxxxxxxxxx + 1) / 4.0F;
         float ☃xxxxxxxxxxxxxxx = (☃xxxxxxxxxxx + 1) / 2.0F;
         ☃xxxxx.a(7, bms.g);
         ☃xxxxx.b((double)(-☃xxxxxxxx), -100.0, (double)☃xxxxxxxx).a((double)☃xxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxx).d();
         ☃xxxxx.b((double)☃xxxxxxxx, -100.0, (double)☃xxxxxxxx).a((double)☃xxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxx).d();
         ☃xxxxx.b((double)☃xxxxxxxx, -100.0, (double)(-☃xxxxxxxx)).a((double)☃xxxxxxxxxxxx, (double)☃xxxxxxxxxxxxx).d();
         ☃xxxxx.b((double)(-☃xxxxxxxx), -100.0, (double)(-☃xxxxxxxx)).a((double)☃xxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxx).d();
         ☃xxxx.b();
         bfl.x();
         float ☃xxxxxxxxxxxxxxxx = this.k.g(☃) * ☃xxxxxxx;
         if (☃xxxxxxxxxxxxxxxx > 0.0F) {
            bfl.c(☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx);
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
         double ☃xxxxxxxxxxxxxxxxx = this.h.h.e(☃).b - this.k.X();
         if (☃xxxxxxxxxxxxxxxxx < 0.0) {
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
            float ☃xxxxxxxxxxxxxxxxxx = 1.0F;
            float ☃xxxxxxxxxxxxxxxxxxx = -((float)(☃xxxxxxxxxxxxxxxxx + 65.0));
            float ☃xxxxxxxxxxxxxxxxxxxx = -1.0F;
            ☃xxxxx.a(7, bms.f);
            ☃xxxxx.b(-1.0, (double)☃xxxxxxxxxxxxxxxxxxx, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, (double)☃xxxxxxxxxxxxxxxxxxx, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, (double)☃xxxxxxxxxxxxxxxxxxx, -1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(-1.0, (double)☃xxxxxxxxxxxxxxxxxxx, -1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, (double)☃xxxxxxxxxxxxxxxxxxx, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, (double)☃xxxxxxxxxxxxxxxxxxx, -1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(-1.0, (double)☃xxxxxxxxxxxxxxxxxxx, -1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(-1.0, (double)☃xxxxxxxxxxxxxxxxxxx, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            ☃xxxxx.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            ☃xxxx.b();
         }

         if (this.k.t.g()) {
            bfl.c(☃x * 0.2F + 0.04F, ☃xx * 0.2F + 0.04F, ☃xxx * 0.6F + 0.1F);
         } else {
            bfl.c(☃x, ☃xx, ☃xxx);
         }

         bfl.E();
         bfl.b(0.0F, -((float)(☃xxxxxxxxxxxxxxxxx - 16.0)), 0.0F);
         bfl.o(this.r);
         bfl.F();
         bfl.w();
         bfl.a(true);
      }
   }

   public void b(float var1, int var2) {
      if (this.h.f.t.d()) {
         if (this.h.t.e() == 2) {
            this.c(☃, ☃);
         } else {
            bfl.p();
            float ☃ = (float)(this.h.ac().Q + (this.h.ac().t - this.h.ac().Q) * ☃);
            int ☃x = 32;
            int ☃xx = 8;
            bfx ☃xxx = bfx.a();
            bfd ☃xxxx = ☃xxx.c();
            this.i.a(e);
            bfl.l();
            bfl.a(770, 771, 1, 0);
            aui ☃xxxxx = this.k.e(☃);
            float ☃xxxxxx = (float)☃xxxxx.a;
            float ☃xxxxxxx = (float)☃xxxxx.b;
            float ☃xxxxxxxx = (float)☃xxxxx.c;
            if (☃ != 2) {
               float ☃xxxxxxxxx = (☃xxxxxx * 30.0F + ☃xxxxxxx * 59.0F + ☃xxxxxxxx * 11.0F) / 100.0F;
               float ☃xxxxxxxxxx = (☃xxxxxx * 30.0F + ☃xxxxxxx * 70.0F) / 100.0F;
               float ☃xxxxxxxxxxx = (☃xxxxxx * 30.0F + ☃xxxxxxxx * 70.0F) / 100.0F;
               ☃xxxxxx = ☃xxxxxxxxx;
               ☃xxxxxxx = ☃xxxxxxxxxx;
               ☃xxxxxxxx = ☃xxxxxxxxxxx;
            }

            float ☃xxxxxxxxx = 4.8828125E-4F;
            double ☃xxxxxxxxxx = this.w + ☃;
            double ☃xxxxxxxxxxx = this.h.ac().p + (this.h.ac().s - this.h.ac().p) * ☃ + ☃xxxxxxxxxx * 0.03F;
            double ☃xxxxxxxxxxxx = this.h.ac().r + (this.h.ac().u - this.h.ac().r) * ☃;
            int ☃xxxxxxxxxxxxx = ns.c(☃xxxxxxxxxxx / 2048.0);
            int ☃xxxxxxxxxxxxxx = ns.c(☃xxxxxxxxxxxx / 2048.0);
            ☃xxxxxxxxxxx -= ☃xxxxxxxxxxxxx * 2048;
            ☃xxxxxxxxxxxx -= ☃xxxxxxxxxxxxxx * 2048;
            float ☃xxxxxxxxxxxxxxx = this.k.t.f() - ☃ + 0.33F;
            float ☃xxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxxx * 4.8828125E-4);
            float ☃xxxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxxxx * 4.8828125E-4);
            ☃xxxx.a(7, bms.i);

            for (int ☃xxxxxxxxxxxxxxxxxx = -256; ☃xxxxxxxxxxxxxxxxxx < 256; ☃xxxxxxxxxxxxxxxxxx += 32) {
               for (int ☃xxxxxxxxxxxxxxxxxxx = -256; ☃xxxxxxxxxxxxxxxxxxx < 256; ☃xxxxxxxxxxxxxxxxxxx += 32) {
                  ☃xxxx.b((double)(☃xxxxxxxxxxxxxxxxxx + 0), (double)☃xxxxxxxxxxxxxxx, (double)(☃xxxxxxxxxxxxxxxxxxx + 32))
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxx + 0) * 4.8828125E-4F + ☃xxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxx + 32) * 4.8828125E-4F + ☃xxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 0.8F)
                     .d();
                  ☃xxxx.b((double)(☃xxxxxxxxxxxxxxxxxx + 32), (double)☃xxxxxxxxxxxxxxx, (double)(☃xxxxxxxxxxxxxxxxxxx + 32))
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxx + 32) * 4.8828125E-4F + ☃xxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxx + 32) * 4.8828125E-4F + ☃xxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 0.8F)
                     .d();
                  ☃xxxx.b((double)(☃xxxxxxxxxxxxxxxxxx + 32), (double)☃xxxxxxxxxxxxxxx, (double)(☃xxxxxxxxxxxxxxxxxxx + 0))
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxx + 32) * 4.8828125E-4F + ☃xxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxx + 0) * 4.8828125E-4F + ☃xxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 0.8F)
                     .d();
                  ☃xxxx.b((double)(☃xxxxxxxxxxxxxxxxxx + 0), (double)☃xxxxxxxxxxxxxxx, (double)(☃xxxxxxxxxxxxxxxxxxx + 0))
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxx + 0) * 4.8828125E-4F + ☃xxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxx + 0) * 4.8828125E-4F + ☃xxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 0.8F)
                     .d();
               }
            }

            ☃xxx.b();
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
      float ☃ = (float)(this.h.ac().Q + (this.h.ac().t - this.h.ac().Q) * ☃);
      bfx ☃x = bfx.a();
      bfd ☃xx = ☃x.c();
      float ☃xxx = 12.0F;
      float ☃xxxx = 4.0F;
      double ☃xxxxx = this.w + ☃;
      double ☃xxxxxx = (this.h.ac().p + (this.h.ac().s - this.h.ac().p) * ☃ + ☃xxxxx * 0.03F) / 12.0;
      double ☃xxxxxxx = (this.h.ac().r + (this.h.ac().u - this.h.ac().r) * ☃) / 12.0 + 0.33F;
      float ☃xxxxxxxx = this.k.t.f() - ☃ + 0.33F;
      int ☃xxxxxxxxx = ns.c(☃xxxxxx / 2048.0);
      int ☃xxxxxxxxxx = ns.c(☃xxxxxxx / 2048.0);
      ☃xxxxxx -= ☃xxxxxxxxx * 2048;
      ☃xxxxxxx -= ☃xxxxxxxxxx * 2048;
      this.i.a(e);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      aui ☃xxxxxxxxxxx = this.k.e(☃);
      float ☃xxxxxxxxxxxx = (float)☃xxxxxxxxxxx.a;
      float ☃xxxxxxxxxxxxx = (float)☃xxxxxxxxxxx.b;
      float ☃xxxxxxxxxxxxxx = (float)☃xxxxxxxxxxx.c;
      if (☃ != 2) {
         float ☃xxxxxxxxxxxxxxx = (☃xxxxxxxxxxxx * 30.0F + ☃xxxxxxxxxxxxx * 59.0F + ☃xxxxxxxxxxxxxx * 11.0F) / 100.0F;
         float ☃xxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxx * 30.0F + ☃xxxxxxxxxxxxx * 70.0F) / 100.0F;
         float ☃xxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxx * 30.0F + ☃xxxxxxxxxxxxxx * 70.0F) / 100.0F;
         ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx;
         ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
         ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx;
      }

      float ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx * 0.9F;
      float ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx * 0.9F;
      float ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx * 0.9F;
      float ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx * 0.7F;
      float ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx * 0.7F;
      float ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx * 0.7F;
      float ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx * 0.8F;
      float ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx * 0.8F;
      float ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx * 0.8F;
      float ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0.00390625F;
      float ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ns.c(☃xxxxxx) * 0.00390625F;
      float ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ns.c(☃xxxxxxx) * 0.00390625F;
      float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(☃xxxxxx - ns.c(☃xxxxxx));
      float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = (float)(☃xxxxxxx - ns.c(☃xxxxxxx));
      int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8;
      int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 4;
      float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 9.765625E-4F;
      bfl.a(12.0F, 1.0F, 12.0F);

      for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 2; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
         if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 0) {
            bfl.a(false, false, false, false);
         } else {
            switch (☃) {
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

         for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = -3; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 4; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
            for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = -3; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 4; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
               ☃xx.a(7, bms.l);
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               if (☃xxxxxxxx > -5.0F) {
                  ☃xx.b(
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                        (double)(☃xxxxxxxx + 0.0F),
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                     )
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, -1.0F, 0.0F)
                     .d();
                  ☃xx.b(
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                        (double)(☃xxxxxxxx + 0.0F),
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                     )
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, -1.0F, 0.0F)
                     .d();
                  ☃xx.b(
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                        (double)(☃xxxxxxxx + 0.0F),
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                     )
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, -1.0F, 0.0F)
                     .d();
                  ☃xx.b(
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                        (double)(☃xxxxxxxx + 0.0F),
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                     )
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, -1.0F, 0.0F)
                     .d();
               }

               if (☃xxxxxxxx <= 5.0F) {
                  ☃xx.b(
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                        (double)(☃xxxxxxxx + 4.0F - 9.765625E-4F),
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                     )
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, 1.0F, 0.0F)
                     .d();
                  ☃xx.b(
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                        (double)(☃xxxxxxxx + 4.0F - 9.765625E-4F),
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                     )
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, 1.0F, 0.0F)
                     .d();
                  ☃xx.b(
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                        (double)(☃xxxxxxxx + 4.0F - 9.765625E-4F),
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                     )
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, 1.0F, 0.0F)
                     .d();
                  ☃xx.b(
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                        (double)(☃xxxxxxxx + 4.0F - 9.765625E-4F),
                        (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                     )
                     .a(
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                        (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .a(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, 0.8F)
                     .c(0.0F, 1.0F, 0.0F)
                     .d();
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > -1) {
                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 8;
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                        )
                        .a(
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, 0.8F)
                        .c(-1.0F, 0.0F, 0.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxx + 4.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                        )
                        .a(
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, 0.8F)
                        .c(-1.0F, 0.0F, 0.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxx + 4.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, 0.8F)
                        .c(-1.0F, 0.0F, 0.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, 0.8F)
                        .c(-1.0F, 0.0F, 0.0F)
                        .d();
                  }
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 1) {
                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 8;
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F),
                           (double)(☃xxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                        )
                        .a(
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, 0.8F)
                        .c(1.0F, 0.0F, 0.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F),
                           (double)(☃xxxxxxxx + 4.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F)
                        )
                        .a(
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, 0.8F)
                        .c(1.0F, 0.0F, 0.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F),
                           (double)(☃xxxxxxxx + 4.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, 0.8F)
                        .c(1.0F, 0.0F, 0.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F),
                           (double)(☃xxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxx
                           ),
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx)
                        )
                        .a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, 0.8F)
                        .c(1.0F, 0.0F, 0.0F)
                        .d();
                  }
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > -1) {
                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 8;
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxx + 4.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, -1.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                           (double)(☃xxxxxxxx + 4.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, -1.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                           (double)(☃xxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, -1.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F)
                        )
                        .a(
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, -1.0F)
                        .d();
                  }
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx <= 1) {
                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 8;
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxx + 4.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F)
                        )
                        .a(
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, 1.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                           (double)(☃xxxxxxxx + 4.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F)
                        )
                        .a(
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, 1.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F),
                           (double)(☃xxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F)
                        )
                        .a(
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 8.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, 1.0F)
                        .d();
                     ☃xx.b(
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxx + 0.0F),
                           (double)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1.0F - 9.765625E-4F)
                        )
                        .a(
                           (double)((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0F) * 0.00390625F + ☃xxxxxxxxxxxxxxxxxxxxxxxxx),
                           (double)(
                              (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) * 0.00390625F
                                 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                           )
                        )
                        .a(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, 0.8F)
                        .c(0.0F, 0.0F, 1.0F)
                        .d();
                  }
               }

               ☃x.b();
            }
         }
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.k();
      bfl.o();
   }

   public void a(long var1) {
      this.ac = this.ac | this.N.a(☃);
      if (!this.l.isEmpty()) {
         Iterator<bht> ☃ = this.l.iterator();

         while (☃.hasNext()) {
            bht ☃x = ☃.next();
            if (!this.N.a(☃x)) {
               break;
            }

            ☃x.a(false);
            ☃.remove();
            long ☃xx = ☃ - System.nanoTime();
            if (☃xx < 0L) {
               break;
            }
         }
      }
   }

   public void a(pk var1, float var2) {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      ams ☃xx = this.k.af();
      double ☃xxx = this.h.t.c * 16;
      if (!(☃.s < ☃xx.d() - ☃xxx) || !(☃.s > ☃xx.b() + ☃xxx) || !(☃.u < ☃xx.e() - ☃xxx) || !(☃.u > ☃xx.c() + ☃xxx)) {
         double ☃xxxx = 1.0 - ☃xx.a(☃) / ☃xxx;
         ☃xxxx = Math.pow(☃xxxx, 4.0);
         double ☃xxxxx = ☃.P + (☃.s - ☃.P) * ☃;
         double ☃xxxxxx = ☃.Q + (☃.t - ☃.Q) * ☃;
         double ☃xxxxxxx = ☃.R + (☃.u - ☃.R) * ☃;
         bfl.l();
         bfl.a(770, 1, 1, 0);
         this.i.a(g);
         bfl.a(false);
         bfl.E();
         int ☃xxxxxxxx = ☃xx.a().a();
         float ☃xxxxxxxxx = (☃xxxxxxxx >> 16 & 0xFF) / 255.0F;
         float ☃xxxxxxxxxx = (☃xxxxxxxx >> 8 & 0xFF) / 255.0F;
         float ☃xxxxxxxxxxx = (☃xxxxxxxx & 0xFF) / 255.0F;
         bfl.c(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx, (float)☃xxxx);
         bfl.a(-3.0F, -3.0F);
         bfl.q();
         bfl.a(516, 0.1F);
         bfl.d();
         bfl.p();
         float ☃xxxxxxxxxxxx = (float)(ave.J() % 3000L) / 3000.0F;
         float ☃xxxxxxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxxxxxxx = 128.0F;
         ☃x.a(7, bms.g);
         ☃x.c(-☃xxxxx, -☃xxxxxx, -☃xxxxxxx);
         double ☃xxxxxxxxxxxxxxxx = Math.max((double)ns.c(☃xxxxxxx - ☃xxx), ☃xx.c());
         double ☃xxxxxxxxxxxxxxxxx = Math.min((double)ns.f(☃xxxxxxx + ☃xxx), ☃xx.e());
         if (☃xxxxx > ☃xx.d() - ☃xxx) {
            float ☃xxxxxxxxxxxxxxxxxx = 0.0F;

            for (double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxx += 0.5F) {
               double ☃xxxxxxxxxxxxxxxxxxxx = Math.min(1.0, ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx);
               float ☃xxxxxxxxxxxxxxxxxxxxx = (float)☃xxxxxxxxxxxxxxxxxxxx * 0.5F;
               ☃x.b(☃xx.d(), 256.0, ☃xxxxxxxxxxxxxxxxxxx).a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 0.0F)).d();
               ☃x.b(☃xx.d(), 256.0, ☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx)
                  .a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 0.0F))
                  .d();
               ☃x.b(☃xx.d(), 0.0, ☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx)
                  .a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 128.0F))
                  .d();
               ☃x.b(☃xx.d(), 0.0, ☃xxxxxxxxxxxxxxxxxxx).a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 128.0F)).d();
               ☃xxxxxxxxxxxxxxxxxxx++;
            }
         }

         if (☃xxxxx < ☃xx.b() + ☃xxx) {
            float ☃xxxxxxxxxxxxxxxxxx = 0.0F;

            for (double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxx += 0.5F) {
               double ☃xxxxxxxxxxxxxxxxxxxx = Math.min(1.0, ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx);
               float ☃xxxxxxxxxxxxxxxxxxxxx = (float)☃xxxxxxxxxxxxxxxxxxxx * 0.5F;
               ☃x.b(☃xx.b(), 256.0, ☃xxxxxxxxxxxxxxxxxxx).a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 0.0F)).d();
               ☃x.b(☃xx.b(), 256.0, ☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx)
                  .a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 0.0F))
                  .d();
               ☃x.b(☃xx.b(), 0.0, ☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx)
                  .a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 128.0F))
                  .d();
               ☃x.b(☃xx.b(), 0.0, ☃xxxxxxxxxxxxxxxxxxx).a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 128.0F)).d();
               ☃xxxxxxxxxxxxxxxxxxx++;
            }
         }

         ☃xxxxxxxxxxxxxxxx = Math.max((double)ns.c(☃xxxxx - ☃xxx), ☃xx.b());
         ☃xxxxxxxxxxxxxxxxx = Math.min((double)ns.f(☃xxxxx + ☃xxx), ☃xx.d());
         if (☃xxxxxxx > ☃xx.e() - ☃xxx) {
            float ☃xxxxxxxxxxxxxxxxxx = 0.0F;

            for (double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxx += 0.5F) {
               double ☃xxxxxxxxxxxxxxxxxxxx = Math.min(1.0, ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx);
               float ☃xxxxxxxxxxxxxxxxxxxxx = (float)☃xxxxxxxxxxxxxxxxxxxx * 0.5F;
               ☃x.b(☃xxxxxxxxxxxxxxxxxxx, 256.0, ☃xx.e()).a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 0.0F)).d();
               ☃x.b(☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx, 256.0, ☃xx.e())
                  .a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 0.0F))
                  .d();
               ☃x.b(☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx, 0.0, ☃xx.e())
                  .a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 128.0F))
                  .d();
               ☃x.b(☃xxxxxxxxxxxxxxxxxxx, 0.0, ☃xx.e()).a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 128.0F)).d();
               ☃xxxxxxxxxxxxxxxxxxx++;
            }
         }

         if (☃xxxxxxx < ☃xx.c() + ☃xxx) {
            float ☃xxxxxxxxxxxxxxxxxx = 0.0F;

            for (double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxx += 0.5F) {
               double ☃xxxxxxxxxxxxxxxxxxxx = Math.min(1.0, ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxx);
               float ☃xxxxxxxxxxxxxxxxxxxxx = (float)☃xxxxxxxxxxxxxxxxxxxx * 0.5F;
               ☃x.b(☃xxxxxxxxxxxxxxxxxxx, 256.0, ☃xx.c()).a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 0.0F)).d();
               ☃x.b(☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx, 256.0, ☃xx.c())
                  .a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 0.0F))
                  .d();
               ☃x.b(☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx, 0.0, ☃xx.c())
                  .a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 128.0F))
                  .d();
               ☃x.b(☃xxxxxxxxxxxxxxxxxxx, 0.0, ☃xx.c()).a((double)(☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx), (double)(☃xxxxxxxxxxxx + 128.0F)).d();
               ☃xxxxxxxxxxxxxxxxxxx++;
            }
         }

         ☃.b();
         ☃x.c(0.0, 0.0, 0.0);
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
      double ☃ = ☃.P + (☃.s - ☃.P) * ☃;
      double ☃x = ☃.Q + (☃.t - ☃.Q) * ☃;
      double ☃xx = ☃.R + (☃.u - ☃.R) * ☃;
      if (!this.x.isEmpty()) {
         this.i.a(bmh.g);
         this.s();
         ☃.a(7, bms.a);
         ☃.c(-☃, -☃x, -☃xx);
         ☃.c();
         Iterator<kw> ☃xxx = this.x.values().iterator();

         while (☃xxx.hasNext()) {
            kw ☃xxxx = ☃xxx.next();
            cj ☃xxxxx = ☃xxxx.b();
            double ☃xxxxxx = ☃xxxxx.n() - ☃;
            double ☃xxxxxxx = ☃xxxxx.o() - ☃x;
            double ☃xxxxxxxx = ☃xxxxx.p() - ☃xx;
            afh ☃xxxxxxxxx = this.k.p(☃xxxxx).c();
            if (!(☃xxxxxxxxx instanceof afs) && !(☃xxxxxxxxx instanceof agp) && !(☃xxxxxxxxx instanceof ajl) && !(☃xxxxxxxxx instanceof ajm)) {
               if (☃xxxxxx * ☃xxxxxx + ☃xxxxxxx * ☃xxxxxxx + ☃xxxxxxxx * ☃xxxxxxxx > 1024.0) {
                  ☃xxx.remove();
               } else {
                  alz ☃xxxxxxxxxx = this.k.p(☃xxxxx);
                  if (☃xxxxxxxxxx.c().t() != arm.a) {
                     int ☃xxxxxxxxxxx = ☃xxxx.c();
                     bmi ☃xxxxxxxxxxxx = this.z[☃xxxxxxxxxxx];
                     bgd ☃xxxxxxxxxxxxx = this.h.ae();
                     ☃xxxxxxxxxxxxx.a(☃xxxxxxxxxx, ☃xxxxx, ☃xxxxxxxxxxxx, this.k);
                  }
               }
            }
         }

         ☃.b();
         ☃.c(0.0, 0.0, 0.0);
         this.t();
      }
   }

   public void a(wn var1, auh var2, int var3, float var4) {
      if (☃ == 0 && ☃.a == auh.a.b) {
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.c(0.0F, 0.0F, 0.0F, 0.4F);
         GL11.glLineWidth(2.0F);
         bfl.x();
         bfl.a(false);
         float ☃ = 0.002F;
         cj ☃x = ☃.a();
         afh ☃xx = this.k.p(☃x).c();
         if (☃xx.t() != arm.a && this.k.af().a(☃x)) {
            ☃xx.a((adq)this.k, ☃x);
            double ☃xxx = ☃.P + (☃.s - ☃.P) * ☃;
            double ☃xxxx = ☃.Q + (☃.t - ☃.Q) * ☃;
            double ☃xxxxx = ☃.R + (☃.u - ☃.R) * ☃;
            a(☃xx.b((adm)this.k, ☃x).b(0.002F, 0.002F, 0.002F).c(-☃xxx, -☃xxxx, -☃xxxxx));
         }

         bfl.a(true);
         bfl.w();
         bfl.k();
      }
   }

   public static void a(aug var0) {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      ☃x.a(3, bms.e);
      ☃x.b(☃.a, ☃.b, ☃.c).d();
      ☃x.b(☃.d, ☃.b, ☃.c).d();
      ☃x.b(☃.d, ☃.b, ☃.f).d();
      ☃x.b(☃.a, ☃.b, ☃.f).d();
      ☃x.b(☃.a, ☃.b, ☃.c).d();
      ☃.b();
      ☃x.a(3, bms.e);
      ☃x.b(☃.a, ☃.e, ☃.c).d();
      ☃x.b(☃.d, ☃.e, ☃.c).d();
      ☃x.b(☃.d, ☃.e, ☃.f).d();
      ☃x.b(☃.a, ☃.e, ☃.f).d();
      ☃x.b(☃.a, ☃.e, ☃.c).d();
      ☃.b();
      ☃x.a(1, bms.e);
      ☃x.b(☃.a, ☃.b, ☃.c).d();
      ☃x.b(☃.a, ☃.e, ☃.c).d();
      ☃x.b(☃.d, ☃.b, ☃.c).d();
      ☃x.b(☃.d, ☃.e, ☃.c).d();
      ☃x.b(☃.d, ☃.b, ☃.f).d();
      ☃x.b(☃.d, ☃.e, ☃.f).d();
      ☃x.b(☃.a, ☃.b, ☃.f).d();
      ☃x.b(☃.a, ☃.e, ☃.f).d();
      ☃.b();
   }

   public static void a(aug var0, int var1, int var2, int var3, int var4) {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      ☃x.a(3, bms.f);
      ☃x.b(☃.a, ☃.b, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.d, ☃.b, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.d, ☃.b, ☃.f).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.a, ☃.b, ☃.f).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.a, ☃.b, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃.b();
      ☃x.a(3, bms.f);
      ☃x.b(☃.a, ☃.e, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.d, ☃.e, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.d, ☃.e, ☃.f).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.a, ☃.e, ☃.f).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.a, ☃.e, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃.b();
      ☃x.a(1, bms.f);
      ☃x.b(☃.a, ☃.b, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.a, ☃.e, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.d, ☃.b, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.d, ☃.e, ☃.c).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.d, ☃.b, ☃.f).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.d, ☃.e, ☃.f).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.a, ☃.b, ☃.f).b(☃, ☃, ☃, ☃).d();
      ☃x.b(☃.a, ☃.e, ☃.f).b(☃, ☃, ☃, ☃).d();
      ☃.b();
   }

   private void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.o.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   @Override
   public void a(cj var1) {
      int ☃ = ☃.n();
      int ☃x = ☃.o();
      int ☃xx = ☃.p();
      this.b(☃ - 1, ☃x - 1, ☃xx - 1, ☃ + 1, ☃x + 1, ☃xx + 1);
   }

   @Override
   public void b(cj var1) {
      int ☃ = ☃.n();
      int ☃x = ☃.o();
      int ☃xx = ☃.p();
      this.b(☃ - 1, ☃x - 1, ☃xx - 1, ☃ + 1, ☃x + 1, ☃xx + 1);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b(☃ - 1, ☃ - 1, ☃ - 1, ☃ + 1, ☃ + 1, ☃ + 1);
   }

   @Override
   public void a(String var1, cj var2) {
      bpj ☃ = this.y.get(☃);
      if (☃ != null) {
         this.h.W().b(☃);
         this.y.remove(☃);
      }

      if (☃ != null) {
         aak ☃x = aak.b(☃);
         if (☃x != null) {
            this.h.q.a(☃x.g());
         }

         bpj var5 = bpf.a(new jy(☃), ☃.n(), ☃.o(), ☃.p());
         this.y.put(☃, var5);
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
         this.b(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } catch (Throwable var19) {
         b ☃ = b.a(var19, "Exception while adding particle");
         c ☃x = ☃.a("Particle being added");
         ☃x.a("ID", ☃);
         if (☃ != null) {
            ☃x.a("Parameters", ☃);
         }

         ☃x.a("Position", new Callable<String>() {
            public String a() throws Exception {
               return c.a(☃, ☃, ☃);
            }
         });
         throw new e(☃);
      }
   }

   private void a(cy var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.a(☃.c(), ☃.e(), ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   private beb b(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      if (this.h != null && this.h.ac() != null && this.h.j != null) {
         int ☃ = this.h.t.aM;
         if (☃ == 1 && this.k.s.nextInt(3) == 0) {
            ☃ = 2;
         }

         double ☃x = this.h.ac().s - ☃;
         double ☃xx = this.h.ac().t - ☃;
         double ☃xxx = this.h.ac().u - ☃;
         if (☃) {
            return this.h.j.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
         } else {
            double ☃xxxx = 16.0;
            if (☃x * ☃x + ☃xx * ☃xx + ☃xxx * ☃xxx > 256.0) {
               return null;
            } else {
               return ☃ > 1 ? null : this.h.j.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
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
      switch (☃) {
         case 1013:
         case 1018:
            if (this.h.ac() != null) {
               double ☃ = ☃.n() - this.h.ac().s;
               double ☃x = ☃.o() - this.h.ac().t;
               double ☃xx = ☃.p() - this.h.ac().u;
               double ☃xxx = Math.sqrt(☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx);
               double ☃xxxx = this.h.ac().s;
               double ☃xxxxx = this.h.ac().t;
               double ☃xxxxxx = this.h.ac().u;
               if (☃xxx > 0.0) {
                  ☃xxxx += ☃ / ☃xxx * 2.0;
                  ☃xxxxx += ☃x / ☃xxx * 2.0;
                  ☃xxxxxx += ☃xx / ☃xxx * 2.0;
               }

               if (☃ == 1013) {
                  this.k.a(☃xxxx, ☃xxxxx, ☃xxxxxx, "mob.wither.spawn", 1.0F, 1.0F, false);
               } else {
                  this.k.a(☃xxxx, ☃xxxxx, ☃xxxxxx, "mob.enderdragon.end", 5.0F, 1.0F, false);
               }
            }
      }
   }

   @Override
   public void a(wn var1, int var2, cj var3, int var4) {
      Random ☃ = this.k.s;
      switch (☃) {
         case 1000:
            this.k.a(☃, "random.click", 1.0F, 1.0F, false);
            break;
         case 1001:
            this.k.a(☃, "random.click", 1.0F, 1.2F, false);
            break;
         case 1002:
            this.k.a(☃, "random.bow", 1.0F, 1.2F, false);
            break;
         case 1003:
            this.k.a(☃, "random.door_open", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1004:
            this.k.a(☃, "random.fizz", 0.5F, 2.6F + (☃.nextFloat() - ☃.nextFloat()) * 0.8F, false);
            break;
         case 1005:
            if (zw.b(☃) instanceof aak) {
               this.k.a(☃, "records." + ((aak)zw.b(☃)).a);
            } else {
               this.k.a(☃, null);
            }
            break;
         case 1006:
            this.k.a(☃, "random.door_close", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1007:
            this.k.a(☃, "mob.ghast.charge", 10.0F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1008:
            this.k.a(☃, "mob.ghast.fireball", 10.0F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1009:
            this.k.a(☃, "mob.ghast.fireball", 2.0F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1010:
            this.k.a(☃, "mob.zombie.wood", 2.0F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1011:
            this.k.a(☃, "mob.zombie.metal", 2.0F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1012:
            this.k.a(☃, "mob.zombie.woodbreak", 2.0F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1014:
            this.k.a(☃, "mob.wither.shoot", 2.0F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1015:
            this.k.a(☃, "mob.bat.takeoff", 0.05F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1016:
            this.k.a(☃, "mob.zombie.infect", 2.0F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1017:
            this.k.a(☃, "mob.zombie.unfect", 2.0F, (☃.nextFloat() - ☃.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1020:
            this.k.a(☃, "random.anvil_break", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1021:
            this.k.a(☃, "random.anvil_use", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1022:
            this.k.a(☃, "random.anvil_land", 0.3F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2000:
            int ☃x = ☃ % 3 - 1;
            int ☃xx = ☃ / 3 % 3 - 1;
            double ☃xxx = ☃.n() + ☃x * 0.6 + 0.5;
            double ☃xxxx = ☃.o() + 0.5;
            double ☃xxxxx = ☃.p() + ☃xx * 0.6 + 0.5;

            for (int ☃xxxxxx = 0; ☃xxxxxx < 10; ☃xxxxxx++) {
               double ☃xxxxxxx = ☃.nextDouble() * 0.2 + 0.01;
               double ☃xxxxxxxx = ☃xxx + ☃x * 0.01 + (☃.nextDouble() - 0.5) * ☃xx * 0.5;
               double ☃xxxxxxxxxx = ☃xxxx + (☃.nextDouble() - 0.5) * 0.5;
               double ☃xxxxxxxxxxx = ☃xxxxx + ☃xx * 0.01 + (☃.nextDouble() - 0.5) * ☃x * 0.5;
               double ☃xxxxxxxxxxxx = ☃x * ☃xxxxxxx + ☃.nextGaussian() * 0.01;
               double ☃xxxxxxxxxxxxx = -0.03 + ☃.nextGaussian() * 0.01;
               double ☃xxxxxxxxxxxxxx = ☃xx * ☃xxxxxxx + ☃.nextGaussian() * 0.01;
               this.a(cy.l, ☃xxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx);
            }
            break;
         case 2001:
            afh ☃x = afh.c(☃ & 4095);
            if (☃x.t() != arm.a) {
               this.h.W().a(new bpf(new jy(☃x.H.a()), (☃x.H.d() + 1.0F) / 2.0F, ☃x.H.e() * 0.8F, ☃.n() + 0.5F, ☃.o() + 0.5F, ☃.p() + 0.5F));
            }

            this.h.j.a(☃, ☃x.a(☃ >> 12 & 0xFF));
            break;
         case 2002:
            double ☃x = ☃.n();
            double ☃xx = ☃.o();
            double ☃xxx = ☃.p();

            for (int ☃xxxx = 0; ☃xxxx < 8; ☃xxxx++) {
               this.a(cy.K, ☃x, ☃xx, ☃xxx, ☃.nextGaussian() * 0.15, ☃.nextDouble() * 0.2, ☃.nextGaussian() * 0.15, zw.b(zy.bz), ☃);
            }

            int ☃xxxx = zy.bz.g(☃);
            float ☃xxxxx = (☃xxxx >> 16 & 0xFF) / 255.0F;
            float ☃xxxxxx = (☃xxxx >> 8 & 0xFF) / 255.0F;
            float ☃xxxxxxx = (☃xxxx >> 0 & 0xFF) / 255.0F;
            cy ☃xxxxxxxx = cy.n;
            if (zy.bz.h(☃)) {
               ☃xxxxxxxx = cy.o;
            }

            for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 100; ☃xxxxxxxxx++) {
               double ☃xxxxxxxxxx = ☃.nextDouble() * 4.0;
               double ☃xxxxxxxxxxx = ☃.nextDouble() * Math.PI * 2.0;
               double ☃xxxxxxxxxxxx = Math.cos(☃xxxxxxxxxxx) * ☃xxxxxxxxxx;
               double ☃xxxxxxxxxxxxx = 0.01 + ☃.nextDouble() * 0.5;
               double ☃xxxxxxxxxxxxxx = Math.sin(☃xxxxxxxxxxx) * ☃xxxxxxxxxx;
               beb ☃xxxxxxxxxxxxxxx = this.b(
                  ☃xxxxxxxx.c(),
                  ☃xxxxxxxx.e(),
                  ☃x + ☃xxxxxxxxxxxx * 0.1,
                  ☃xx + 0.3,
                  ☃xxx + ☃xxxxxxxxxxxxxx * 0.1,
                  ☃xxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxx
               );
               if (☃xxxxxxxxxxxxxxx != null) {
                  float ☃xxxxxxxxxxxxxxxx = 0.75F + ☃.nextFloat() * 0.25F;
                  ☃xxxxxxxxxxxxxxx.b(☃xxxxx * ☃xxxxxxxxxxxxxxxx, ☃xxxxxx * ☃xxxxxxxxxxxxxxxx, ☃xxxxxxx * ☃xxxxxxxxxxxxxxxx);
                  ☃xxxxxxxxxxxxxxx.a((float)☃xxxxxxxxxx);
               }
            }

            this.k.a(☃, "game.potion.smash", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2003:
            double ☃x = ☃.n() + 0.5;
            double ☃xx = ☃.o();
            double ☃xxx = ☃.p() + 0.5;

            for (int ☃xxxx = 0; ☃xxxx < 8; ☃xxxx++) {
               this.a(cy.K, ☃x, ☃xx, ☃xxx, ☃.nextGaussian() * 0.15, ☃.nextDouble() * 0.2, ☃.nextGaussian() * 0.15, zw.b(zy.bH));
            }

            for (double ☃xxxx = 0.0; ☃xxxx < Math.PI * 2; ☃xxxx += Math.PI / 20) {
               this.a(cy.y, ☃x + Math.cos(☃xxxx) * 5.0, ☃xx - 0.4, ☃xxx + Math.sin(☃xxxx) * 5.0, Math.cos(☃xxxx) * -5.0, 0.0, Math.sin(☃xxxx) * -5.0);
               this.a(cy.y, ☃x + Math.cos(☃xxxx) * 5.0, ☃xx - 0.4, ☃xxx + Math.sin(☃xxxx) * 5.0, Math.cos(☃xxxx) * -7.0, 0.0, Math.sin(☃xxxx) * -7.0);
            }
            break;
         case 2004:
            for (int ☃x = 0; ☃x < 20; ☃x++) {
               double ☃xx = ☃.n() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               double ☃xxx = ☃.o() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               double ☃xxxx = ☃.p() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               this.k.a(cy.l, ☃xx, ☃xxx, ☃xxxx, 0.0, 0.0, 0.0, new int[0]);
               this.k.a(cy.A, ☃xx, ☃xxx, ☃xxxx, 0.0, 0.0, 0.0, new int[0]);
            }
            break;
         case 2005:
            ze.a(this.k, ☃, ☃);
      }
   }

   @Override
   public void b(int var1, cj var2, int var3) {
      if (☃ >= 0 && ☃ < 10) {
         kw ☃ = this.x.get(☃);
         if (☃ == null || ☃.b().n() != ☃.n() || ☃.b().o() != ☃.o() || ☃.b().p() != ☃.p()) {
            ☃ = new kw(☃, ☃);
            this.x.put(☃, ☃);
         }

         ☃.a(☃);
         ☃.b(this.w);
      } else {
         this.x.remove(☃);
      }
   }

   public void m() {
      this.ac = true;
   }

   public void a(Collection<akw> var1, Collection<akw> var2) {
      synchronized (this.n) {
         this.n.removeAll(☃);
         this.n.addAll(☃);
      }
   }

   class a {
      final bht a;
      final cq b;
      final Set<cq> c = EnumSet.noneOf(cq.class);
      final int d;

      private a(bht var2, cq var3, int var4) {
         this.a = ☃;
         this.b = ☃;
         this.d = ☃;
      }
   }
}
