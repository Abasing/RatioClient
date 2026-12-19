import com.google.common.base.Predicate;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class le extends adm implements od {
   private static final Logger a = LogManager.getLogger();
   private final MinecraftServer I;
   private final la J;
   private final lc K;
   private final Set<adw> L = Sets.newHashSet();
   private final TreeSet<adw> M = new TreeSet<>();
   private final Map<UUID, pk> N = Maps.newHashMap();
   public ld b;
   public boolean c;
   private boolean O;
   private int P;
   private final adu Q;
   private final adt R = new adt();
   protected final tg d = new tg(this);
   private le.a[] S = new le.a[]{new le.a(), new le.a()};
   private int T;
   private static final List<ob> U = Lists.newArrayList(
      new ob[]{
         new ob(zy.y, 0, 1, 3, 10),
         new ob(zw.a(afi.f), 0, 1, 3, 10),
         new ob(zw.a(afi.r), 0, 1, 3, 10),
         new ob(zy.t, 0, 1, 1, 3),
         new ob(zy.p, 0, 1, 1, 5),
         new ob(zy.s, 0, 1, 1, 3),
         new ob(zy.o, 0, 1, 1, 5),
         new ob(zy.e, 0, 2, 3, 5),
         new ob(zy.P, 0, 2, 3, 3),
         new ob(zw.a(afi.s), 0, 1, 3, 10)
      }
   );
   private List<adw> V = Lists.newArrayList();

   public le(MinecraftServer var1, atp var2, ato var3, int var4, nt var5) {
      super(☃, ☃, anm.a(☃), ☃, false);
      this.I = ☃;
      this.J = new la(this);
      this.K = new lc(this);
      this.t.a(this);
      this.v = this.k();
      this.Q = new adu(this);
      this.B();
      this.C();
      this.af().a(☃.aI());
   }

   @Override
   public adm b() {
      this.z = new aua(this.w);
      String ☃ = th.a(this.t);
      th ☃x = (th)this.z.a(th.class, ☃);
      if (☃x == null) {
         this.A = new th(this);
         this.z.a(☃, this.A);
      } else {
         this.A = ☃x;
         this.A.a(this);
      }

      this.C = new kk(this.I);
      aup ☃xx = (aup)this.z.a(aup.class, "scoreboard");
      if (☃xx == null) {
         ☃xx = new aup();
         this.z.a("scoreboard", ☃xx);
      }

      ☃xx.a(this.C);
      ((kk)this.C).a(☃xx);
      this.af().c(this.x.C(), this.x.D());
      this.af().c(this.x.I());
      this.af().b(this.x.H());
      this.af().c(this.x.J());
      this.af().b(this.x.K());
      if (this.x.F() > 0L) {
         this.af().a(this.x.E(), this.x.G(), this.x.F());
      } else {
         this.af().a(this.x.E());
      }

      return this;
   }

   @Override
   public void c() {
      super.c();
      if (this.P().t() && this.aa() != oj.d) {
         this.P().a(oj.d);
      }

      this.t.m().b();
      if (this.f()) {
         if (this.Q().b("doDaylightCycle")) {
            long ☃ = this.x.g() + 24000L;
            this.x.c(☃ - ☃ % 24000L);
         }

         this.e();
      }

      this.B.a("mobSpawner");
      if (this.Q().b("doMobSpawning") && this.x.u() != adr.g) {
         this.R.a(this, this.F, this.G, this.x.f() % 400L == 0L);
      }

      this.B.c("chunkSource");
      this.v.d();
      int ☃ = this.a(1.0F);
      if (☃ != this.ab()) {
         this.c(☃);
      }

      this.x.b(this.x.f() + 1L);
      if (this.Q().b("doDaylightCycle")) {
         this.x.c(this.x.g() + 1L);
      }

      this.B.c("tickPending");
      this.a(false);
      this.B.c("tickBlocks");
      this.h();
      this.B.c("chunkMap");
      this.K.b();
      this.B.c("village");
      this.A.a();
      this.d.a();
      this.B.c("portalForcer");
      this.Q.a(this.K());
      this.B.b();
      this.ak();
   }

   public ady.c a(pt var1, cj var2) {
      List<ady.c> ☃ = this.N().a(☃, ☃);
      return ☃ != null && !☃.isEmpty() ? oa.a(this.s, ☃) : null;
   }

   public boolean a(pt var1, ady.c var2, cj var3) {
      List<ady.c> ☃ = this.N().a(☃, ☃);
      return ☃ != null && !☃.isEmpty() ? ☃.contains(☃) : false;
   }

   @Override
   public void d() {
      this.O = false;
      if (!this.j.isEmpty()) {
         int ☃ = 0;
         int ☃x = 0;

         for (wn ☃xx : this.j) {
            if (☃xx.v()) {
               ☃++;
            } else if (☃xx.bJ()) {
               ☃x++;
            }
         }

         this.O = ☃x > 0 && ☃x >= this.j.size() - ☃;
      }
   }

   protected void e() {
      this.O = false;

      for (wn ☃ : this.j) {
         if (☃.bJ()) {
            ☃.a(false, false, true);
         }
      }

      this.ag();
   }

   private void ag() {
      this.x.g(0);
      this.x.b(false);
      this.x.f(0);
      this.x.a(false);
   }

   public boolean f() {
      if (this.O && !this.D) {
         for (wn ☃ : this.j) {
            if (☃.v() || !☃.cf()) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void g() {
      if (this.x.d() <= 0) {
         this.x.b(this.F() + 1);
      }

      int ☃ = this.x.c();
      int ☃x = this.x.e();
      int ☃xx = 0;

      while (this.c(new cj(☃, 0, ☃x)).t() == arm.a) {
         ☃ += this.s.nextInt(8) - this.s.nextInt(8);
         ☃x += this.s.nextInt(8) - this.s.nextInt(8);
         if (++☃xx == 10000) {
            break;
         }
      }

      this.x.a(☃);
      this.x.c(☃x);
   }

   @Override
   protected void h() {
      super.h();
      if (this.x.u() == adr.g) {
         for (adg ☃ : this.E) {
            this.a(☃.a, ☃.b).b(false);
         }
      } else {
         int ☃ = 0;
         int ☃x = 0;

         for (adg ☃xx : this.E) {
            int ☃xxx = ☃xx.a * 16;
            int ☃xxxx = ☃xx.b * 16;
            this.B.a("getChunk");
            amy ☃xxxxx = this.a(☃xx.a, ☃xx.b);
            this.a(☃xxx, ☃xxxx, ☃xxxxx);
            this.B.c("tickChunk");
            ☃xxxxx.b(false);
            this.B.c("thunder");
            if (this.s.nextInt(100000) == 0 && this.S() && this.R()) {
               this.m = this.m * 3 + 1013904223;
               int ☃xxxxxx = this.m >> 2;
               cj ☃xxxxxxx = this.a(new cj(☃xxx + (☃xxxxxx & 15), 0, ☃xxxx + (☃xxxxxx >> 8 & 15)));
               if (this.C(☃xxxxxxx)) {
                  this.c(new uv(this, ☃xxxxxxx.n(), ☃xxxxxxx.o(), ☃xxxxxxx.p()));
               }
            }

            this.B.c("iceandsnow");
            if (this.s.nextInt(16) == 0) {
               this.m = this.m * 3 + 1013904223;
               int ☃xxxxxx = this.m >> 2;
               cj ☃xxxxxxx = this.q(new cj(☃xxx + (☃xxxxxx & 15), 0, ☃xxxx + (☃xxxxxx >> 8 & 15)));
               cj ☃xxxxxxxx = ☃xxxxxxx.b();
               if (this.w(☃xxxxxxxx)) {
                  this.a(☃xxxxxxxx, afi.aI.Q());
               }

               if (this.S() && this.f(☃xxxxxxx, true)) {
                  this.a(☃xxxxxxx, afi.aH.Q());
               }

               if (this.S() && this.b(☃xxxxxxxx).e()) {
                  this.p(☃xxxxxxxx).c().k(this, ☃xxxxxxxx);
               }
            }

            this.B.c("tickBlocks");
            int ☃xxxxxxxxx = this.Q().c("randomTickSpeed");
            if (☃xxxxxxxxx > 0) {
               for (amz ☃xxxxxxxxxx : ☃xxxxx.h()) {
                  if (☃xxxxxxxxxx != null && ☃xxxxxxxxxx.b()) {
                     for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < ☃xxxxxxxxx; ☃xxxxxxxxxxx++) {
                        this.m = this.m * 3 + 1013904223;
                        int ☃xxxxxxxxxxxx = this.m >> 2;
                        int ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxx & 15;
                        int ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxx >> 8 & 15;
                        int ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx >> 16 & 15;
                        ☃x++;
                        alz ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxx.a(☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx);
                        afh ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx.c();
                        if (☃xxxxxxxxxxxxxxxxx.y()) {
                           ☃++;
                           ☃xxxxxxxxxxxxxxxxx.a(
                              this, new cj(☃xxxxxxxxxxxxx + ☃xxx, ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxx.d(), ☃xxxxxxxxxxxxxx + ☃xxxx), ☃xxxxxxxxxxxxxxxx, this.s
                           );
                        }
                     }
                  }
               }
            }

            this.B.b();
         }
      }
   }

   protected cj a(cj var1) {
      cj ☃ = this.q(☃);
      aug ☃x = new aug(☃, new cj(☃.n(), this.U(), ☃.p())).b(3.0, 3.0, 3.0);
      List<pr> ☃xx = this.a(pr.class, ☃x, new Predicate<pr>() {
         public boolean a(pr var1) {
            return ☃ != null && ☃.ai() && le.this.i(☃.c());
         }
      });
      return !☃xx.isEmpty() ? ☃xx.get(this.s.nextInt(☃xx.size())).c() : ☃;
   }

   @Override
   public boolean a(cj var1, afh var2) {
      adw ☃ = new adw(☃, ☃);
      return this.V.contains(☃);
   }

   @Override
   public void a(cj var1, afh var2, int var3) {
      this.a(☃, ☃, ☃, 0);
   }

   @Override
   public void a(cj var1, afh var2, int var3, int var4) {
      adw ☃ = new adw(☃, ☃);
      int ☃x = 0;
      if (this.e && ☃.t() != arm.a) {
         if (☃.N()) {
            int var8 = 8;
            if (this.a(☃.a.a(-var8, -var8, -var8), ☃.a.a((int)var8, (int)var8, (int)var8))) {
               alz ☃xx = this.p(☃.a);
               if (☃xx.c().t() != arm.a && ☃xx.c() == ☃.a()) {
                  ☃xx.c().b(this, ☃.a, ☃xx, this.s);
               }
            }

            return;
         }

         ☃ = 1;
      }

      if (this.a(☃.a(-☃x, -☃x, -☃x), ☃.a(☃x, ☃x, ☃x))) {
         if (☃.t() != arm.a) {
            ☃.a(☃ + this.x.f());
            ☃.a(☃);
         }

         if (!this.L.contains(☃)) {
            this.L.add(☃);
            this.M.add(☃);
         }
      }
   }

   @Override
   public void b(cj var1, afh var2, int var3, int var4) {
      adw ☃ = new adw(☃, ☃);
      ☃.a(☃);
      if (☃.t() != arm.a) {
         ☃.a(☃ + this.x.f());
      }

      if (!this.L.contains(☃)) {
         this.L.add(☃);
         this.M.add(☃);
      }
   }

   @Override
   public void i() {
      if (this.j.isEmpty()) {
         if (this.P++ >= 1200) {
            return;
         }
      } else {
         this.j();
      }

      super.i();
   }

   public void j() {
      this.P = 0;
   }

   @Override
   public boolean a(boolean var1) {
      if (this.x.u() == adr.g) {
         return false;
      } else {
         int ☃ = this.M.size();
         if (☃ != this.L.size()) {
            throw new IllegalStateException("TickNextTick list out of synch");
         } else {
            if (☃ > 1000) {
               ☃ = 1000;
            }

            this.B.a("cleaning");

            for (int ☃x = 0; ☃x < ☃; ☃x++) {
               adw ☃xx = this.M.first();
               if (!☃ && ☃xx.b > this.x.f()) {
                  break;
               }

               this.M.remove(☃xx);
               this.L.remove(☃xx);
               this.V.add(☃xx);
            }

            this.B.b();
            this.B.a("ticking");
            Iterator<adw> ☃x = this.V.iterator();

            while (☃x.hasNext()) {
               adw ☃xx = ☃x.next();
               ☃x.remove();
               int ☃xxx = 0;
               if (this.a(☃xx.a.a(-☃xxx, -☃xxx, -☃xxx), ☃xx.a.a(☃xxx, ☃xxx, ☃xxx))) {
                  alz ☃xxxx = this.p(☃xx.a);
                  if (☃xxxx.c().t() != arm.a && afh.a(☃xxxx.c(), ☃xx.a())) {
                     try {
                        ☃xxxx.c().b(this, ☃xx.a, ☃xxxx, this.s);
                     } catch (Throwable var10) {
                        b ☃xxxxx = b.a(var10, "Exception while ticking a block");
                        c ☃xxxxxx = ☃xxxxx.a("Block being ticked");
                        c.a(☃xxxxxx, ☃xx.a, ☃xxxx);
                        throw new e(☃xxxxx);
                     }
                  }
               } else {
                  this.a(☃xx.a, ☃xx.a(), 0);
               }
            }

            this.B.b();
            this.V.clear();
            return !this.M.isEmpty();
         }
      }
   }

   @Override
   public List<adw> a(amy var1, boolean var2) {
      adg ☃ = ☃.j();
      int ☃x = (☃.a << 4) - 2;
      int ☃xx = ☃x + 16 + 2;
      int ☃xxx = (☃.b << 4) - 2;
      int ☃xxxx = ☃xxx + 16 + 2;
      return this.a(new aqe(☃x, 0, ☃xxx, ☃xx, 256, ☃xxxx), ☃);
   }

   @Override
   public List<adw> a(aqe var1, boolean var2) {
      List<adw> ☃ = null;

      for (int ☃x = 0; ☃x < 2; ☃x++) {
         Iterator<adw> ☃xx;
         if (☃x == 0) {
            ☃xx = this.M.iterator();
         } else {
            ☃xx = this.V.iterator();
         }

         while (☃xx.hasNext()) {
            adw ☃xxx = ☃xx.next();
            cj ☃xxxx = ☃xxx.a;
            if (☃xxxx.n() >= ☃.a && ☃xxxx.n() < ☃.d && ☃xxxx.p() >= ☃.c && ☃xxxx.p() < ☃.f) {
               if (☃) {
                  this.L.remove(☃xxx);
                  ☃xx.remove();
               }

               if (☃ == null) {
                  ☃ = Lists.newArrayList();
               }

               ☃.add(☃xxx);
            }
         }
      }

      return ☃;
   }

   @Override
   public void a(pk var1, boolean var2) {
      if (!this.ai() && (☃ instanceof tm || ☃ instanceof tz)) {
         ☃.J();
      }

      if (!this.ah() && ☃ instanceof wh) {
         ☃.J();
      }

      super.a(☃, ☃);
   }

   private boolean ah() {
      return this.I.ah();
   }

   private boolean ai() {
      return this.I.ag();
   }

   @Override
   protected amv k() {
      and ☃ = this.w.a(this.t);
      this.b = new ld(this, ☃, this.t.c());
      return this.b;
   }

   public List<akw> a(int var1, int var2, int var3, int var4, int var5, int var6) {
      List<akw> ☃ = Lists.newArrayList();

      for (int ☃x = 0; ☃x < this.h.size(); ☃x++) {
         akw ☃xx = this.h.get(☃x);
         cj ☃xxx = ☃xx.v();
         if (☃xxx.n() >= ☃ && ☃xxx.o() >= ☃ && ☃xxx.p() >= ☃ && ☃xxx.n() < ☃ && ☃xxx.o() < ☃ && ☃xxx.p() < ☃) {
            ☃.add(☃xx);
         }
      }

      return ☃;
   }

   @Override
   public boolean a(wn var1, cj var2) {
      return !this.I.a(this, ☃, ☃) && this.af().a(☃);
   }

   @Override
   public void a(adp var1) {
      if (!this.x.w()) {
         try {
            this.b(☃);
            if (this.x.u() == adr.g) {
               this.aj();
            }

            super.a(☃);
         } catch (Throwable var6) {
            b ☃ = b.a(var6, "Exception initializing level");

            try {
               this.a(☃);
            } catch (Throwable var5) {
            }

            throw new e(☃);
         }

         this.x.d(true);
      }
   }

   private void aj() {
      this.x.f(false);
      this.x.c(true);
      this.x.b(false);
      this.x.a(false);
      this.x.i(1000000000);
      this.x.c(6000L);
      this.x.a(adp.a.e);
      this.x.g(false);
      this.x.a(oj.a);
      this.x.e(true);
      this.Q().a("doDaylightCycle", "false");
   }

   private void b(adp var1) {
      if (!this.t.e()) {
         this.x.a(cj.a.b(this.t.i()));
      } else if (this.x.u() == adr.g) {
         this.x.a(cj.a.a());
      } else {
         this.y = true;
         aec ☃ = this.t.m();
         List<ady> ☃x = ☃.a();
         Random ☃xx = new Random(this.J());
         cj ☃xxx = ☃.a(0, 0, 256, ☃x, ☃xx);
         int ☃xxxx = 0;
         int ☃xxxxx = this.t.i();
         int ☃xxxxxx = 0;
         if (☃xxx != null) {
            ☃xxxx = ☃xxx.n();
            ☃xxxxxx = ☃xxx.p();
         } else {
            a.warn("Unable to find spawn biome");
         }

         int ☃xxxxxxx = 0;

         while (!this.t.a(☃xxxx, ☃xxxxxx)) {
            ☃xxxx += ☃xx.nextInt(64) - ☃xx.nextInt(64);
            ☃xxxxxx += ☃xx.nextInt(64) - ☃xx.nextInt(64);
            if (++☃xxxxxxx == 1000) {
               break;
            }
         }

         this.x.a(new cj(☃xxxx, ☃xxxxx, ☃xxxxxx));
         this.y = false;
         if (☃.c()) {
            this.l();
         }
      }
   }

   protected void l() {
      aol ☃ = new aol(U, 10);

      for (int ☃x = 0; ☃x < 10; ☃x++) {
         int ☃xx = this.x.c() + this.s.nextInt(6) - this.s.nextInt(6);
         int ☃xxx = this.x.e() + this.s.nextInt(6) - this.s.nextInt(6);
         cj ☃xxxx = this.r(new cj(☃xx, 0, ☃xxx)).a();
         if (☃.b(this, this.s, ☃xxxx)) {
            break;
         }
      }
   }

   public cj m() {
      return this.t.h();
   }

   public void a(boolean var1, nu var2) throws adn {
      if (this.v.e()) {
         if (☃ != null) {
            ☃.a("Saving level");
         }

         this.a();
         if (☃ != null) {
            ☃.c("Saving chunks");
         }

         this.v.a(☃, ☃);

         for (amy ☃ : Lists.newArrayList(this.b.a())) {
            if (☃ != null && !this.K.a(☃.a, ☃.b)) {
               this.b.b(☃.a, ☃.b);
            }
         }
      }
   }

   public void n() {
      if (this.v.e()) {
         this.v.c();
      }
   }

   protected void a() throws adn {
      this.I();
      this.x.a(this.af().h());
      this.x.d(this.af().f());
      this.x.c(this.af().g());
      this.x.e(this.af().m());
      this.x.f(this.af().n());
      this.x.j(this.af().q());
      this.x.k(this.af().p());
      this.x.b(this.af().j());
      this.x.e(this.af().i());
      this.w.a(this.x, this.I.ap().t());
      this.z.a();
   }

   @Override
   protected void a(pk var1) {
      super.a(☃);
      this.l.a(☃.F(), ☃);
      this.N.put(☃.aK(), ☃);
      pk[] ☃ = ☃.aB();
      if (☃ != null) {
         for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
            this.l.a(☃[☃x].F(), ☃[☃x]);
         }
      }
   }

   @Override
   protected void b(pk var1) {
      super.b(☃);
      this.l.d(☃.F());
      this.N.remove(☃.aK());
      pk[] ☃ = ☃.aB();
      if (☃ != null) {
         for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
            this.l.d(☃[☃x].F());
         }
      }
   }

   @Override
   public boolean c(pk var1) {
      if (super.c(☃)) {
         this.I.ap().a(☃.s, ☃.t, ☃.u, 512.0, this.t.q(), new fm(☃));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(pk var1, byte var2) {
      this.s().b(☃, new gi(☃, ☃));
   }

   @Override
   public adi a(pk var1, double var2, double var4, double var6, float var8, boolean var9, boolean var10) {
      adi ☃ = new adi(this, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      ☃.a();
      ☃.a(false);
      if (!☃) {
         ☃.d();
      }

      for (wn ☃x : this.j) {
         if (☃x.e(☃, ☃, ☃) < 4096.0) {
            ((lf)☃x).a.a(new gk(☃, ☃, ☃, ☃, ☃.e(), ☃.b().get(☃x)));
         }
      }

      return ☃;
   }

   @Override
   public void c(cj var1, afh var2, int var3, int var4) {
      ade ☃ = new ade(☃, ☃, ☃, ☃);

      for (ade ☃x : this.S[this.T]) {
         if (☃x.equals(☃)) {
            return;
         }
      }

      this.S[this.T].add(☃);
   }

   private void ak() {
      while (!this.S[this.T].isEmpty()) {
         int ☃ = this.T;
         this.T ^= 1;

         for (ade ☃x : this.S[☃]) {
            if (this.a(☃x)) {
               this.I.ap().a(☃x.a().n(), ☃x.a().o(), ☃x.a().p(), 64.0, this.t.q(), new fu(☃x.a(), ☃x.d(), ☃x.b(), ☃x.c()));
            }
         }

         this.S[☃].clear();
      }
   }

   private boolean a(ade var1) {
      alz ☃ = this.p(☃.a());
      return ☃.c() == ☃.d() ? ☃.c().a(this, ☃.a(), ☃, ☃.b(), ☃.c()) : false;
   }

   public void o() {
      this.w.a();
   }

   @Override
   protected void p() {
      boolean ☃ = this.S();
      super.p();
      if (this.o != this.p) {
         this.I.ap().a(new gm(7, this.p), this.t.q());
      }

      if (this.q != this.r) {
         this.I.ap().a(new gm(8, this.r), this.t.q());
      }

      if (☃ != this.S()) {
         if (☃) {
            this.I.ap().a(new gm(2, 0.0F));
         } else {
            this.I.ap().a(new gm(1, 0.0F));
         }

         this.I.ap().a(new gm(7, this.p));
         this.I.ap().a(new gm(8, this.r));
      }
   }

   @Override
   protected int q() {
      return this.I.ap().s();
   }

   public MinecraftServer r() {
      return this.I;
   }

   public la s() {
      return this.J;
   }

   public lc t() {
      return this.K;
   }

   public adu u() {
      return this.Q;
   }

   public void a(cy var1, double var2, double var4, double var6, int var8, double var9, double var11, double var13, double var15, int... var17) {
      this.a(☃, false, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   public void a(cy var1, boolean var2, double var3, double var5, double var7, int var9, double var10, double var12, double var14, double var16, int... var18) {
      ff ☃ = new gr(☃, ☃, (float)☃, (float)☃, (float)☃, (float)☃, (float)☃, (float)☃, (float)☃, ☃, ☃);

      for (int ☃x = 0; ☃x < this.j.size(); ☃x++) {
         lf ☃xx = (lf)this.j.get(☃x);
         cj ☃xxx = ☃xx.c();
         double ☃xxxx = ☃xxx.c(☃, ☃, ☃);
         if (☃xxxx <= 256.0 || ☃ && ☃xxxx <= 65536.0) {
            ☃xx.a.a(☃);
         }
      }
   }

   public pk a(UUID var1) {
      return this.N.get(☃);
   }

   @Override
   public ListenableFuture<Object> a(Runnable var1) {
      return this.I.a(☃);
   }

   @Override
   public boolean aJ() {
      return this.I.aJ();
   }

   static class a extends ArrayList<ade> {
      private a() {
      }
   }
}
