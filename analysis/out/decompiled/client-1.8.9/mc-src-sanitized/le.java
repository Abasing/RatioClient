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
      super(snowman, snowman, anm.a(snowman), snowman, false);
      this.I = snowman;
      this.J = new la(this);
      this.K = new lc(this);
      this.t.a(this);
      this.v = this.k();
      this.Q = new adu(this);
      this.B();
      this.C();
      this.af().a(snowman.aI());
   }

   @Override
   public adm b() {
      this.z = new aua(this.w);
      String snowman = th.a(this.t);
      th snowmanx = (th)this.z.a(th.class, snowman);
      if (snowmanx == null) {
         this.A = new th(this);
         this.z.a(snowman, this.A);
      } else {
         this.A = snowmanx;
         this.A.a(this);
      }

      this.C = new kk(this.I);
      aup snowmanxx = (aup)this.z.a(aup.class, "scoreboard");
      if (snowmanxx == null) {
         snowmanxx = new aup();
         this.z.a("scoreboard", snowmanxx);
      }

      snowmanxx.a(this.C);
      ((kk)this.C).a(snowmanxx);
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
            long snowman = this.x.g() + 24000L;
            this.x.c(snowman - snowman % 24000L);
         }

         this.e();
      }

      this.B.a("mobSpawner");
      if (this.Q().b("doMobSpawning") && this.x.u() != adr.g) {
         this.R.a(this, this.F, this.G, this.x.f() % 400L == 0L);
      }

      this.B.c("chunkSource");
      this.v.d();
      int snowman = this.a(1.0F);
      if (snowman != this.ab()) {
         this.c(snowman);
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
      List<ady.c> snowman = this.N().a(snowman, snowman);
      return snowman != null && !snowman.isEmpty() ? oa.a(this.s, snowman) : null;
   }

   public boolean a(pt var1, ady.c var2, cj var3) {
      List<ady.c> snowman = this.N().a(snowman, snowman);
      return snowman != null && !snowman.isEmpty() ? snowman.contains(snowman) : false;
   }

   @Override
   public void d() {
      this.O = false;
      if (!this.j.isEmpty()) {
         int snowman = 0;
         int snowmanx = 0;

         for (wn snowmanxx : this.j) {
            if (snowmanxx.v()) {
               snowman++;
            } else if (snowmanxx.bJ()) {
               snowmanx++;
            }
         }

         this.O = snowmanx > 0 && snowmanx >= this.j.size() - snowman;
      }
   }

   protected void e() {
      this.O = false;

      for (wn snowman : this.j) {
         if (snowman.bJ()) {
            snowman.a(false, false, true);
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
         for (wn snowman : this.j) {
            if (snowman.v() || !snowman.cf()) {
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

      int snowman = this.x.c();
      int snowmanx = this.x.e();
      int snowmanxx = 0;

      while (this.c(new cj(snowman, 0, snowmanx)).t() == arm.a) {
         snowman += this.s.nextInt(8) - this.s.nextInt(8);
         snowmanx += this.s.nextInt(8) - this.s.nextInt(8);
         if (++snowmanxx == 10000) {
            break;
         }
      }

      this.x.a(snowman);
      this.x.c(snowmanx);
   }

   @Override
   protected void h() {
      super.h();
      if (this.x.u() == adr.g) {
         for (adg snowman : this.E) {
            this.a(snowman.a, snowman.b).b(false);
         }
      } else {
         int snowman = 0;
         int snowmanx = 0;

         for (adg snowmanxx : this.E) {
            int snowmanxxx = snowmanxx.a * 16;
            int snowmanxxxx = snowmanxx.b * 16;
            this.B.a("getChunk");
            amy snowmanxxxxx = this.a(snowmanxx.a, snowmanxx.b);
            this.a(snowmanxxx, snowmanxxxx, snowmanxxxxx);
            this.B.c("tickChunk");
            snowmanxxxxx.b(false);
            this.B.c("thunder");
            if (this.s.nextInt(100000) == 0 && this.S() && this.R()) {
               this.m = this.m * 3 + 1013904223;
               int snowmanxxxxxx = this.m >> 2;
               cj snowmanxxxxxxx = this.a(new cj(snowmanxxx + (snowmanxxxxxx & 15), 0, snowmanxxxx + (snowmanxxxxxx >> 8 & 15)));
               if (this.C(snowmanxxxxxxx)) {
                  this.c(new uv(this, snowmanxxxxxxx.n(), snowmanxxxxxxx.o(), snowmanxxxxxxx.p()));
               }
            }

            this.B.c("iceandsnow");
            if (this.s.nextInt(16) == 0) {
               this.m = this.m * 3 + 1013904223;
               int snowmanxxxxxx = this.m >> 2;
               cj snowmanxxxxxxx = this.q(new cj(snowmanxxx + (snowmanxxxxxx & 15), 0, snowmanxxxx + (snowmanxxxxxx >> 8 & 15)));
               cj snowmanxxxxxxxx = snowmanxxxxxxx.b();
               if (this.w(snowmanxxxxxxxx)) {
                  this.a(snowmanxxxxxxxx, afi.aI.Q());
               }

               if (this.S() && this.f(snowmanxxxxxxx, true)) {
                  this.a(snowmanxxxxxxx, afi.aH.Q());
               }

               if (this.S() && this.b(snowmanxxxxxxxx).e()) {
                  this.p(snowmanxxxxxxxx).c().k(this, snowmanxxxxxxxx);
               }
            }

            this.B.c("tickBlocks");
            int snowmanxxxxxxxxx = this.Q().c("randomTickSpeed");
            if (snowmanxxxxxxxxx > 0) {
               for (amz snowmanxxxxxxxxxx : snowmanxxxxx.h()) {
                  if (snowmanxxxxxxxxxx != null && snowmanxxxxxxxxxx.b()) {
                     for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < snowmanxxxxxxxxx; snowmanxxxxxxxxxxx++) {
                        this.m = this.m * 3 + 1013904223;
                        int snowmanxxxxxxxxxxxx = this.m >> 2;
                        int snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx & 15;
                        int snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx >> 8 & 15;
                        int snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx >> 16 & 15;
                        snowmanx++;
                        alz snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx.a(snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx);
                        afh snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx.c();
                        if (snowmanxxxxxxxxxxxxxxxxx.y()) {
                           snowman++;
                           snowmanxxxxxxxxxxxxxxxxx.a(
                              this, new cj(snowmanxxxxxxxxxxxxx + snowmanxxx, snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxx.d(), snowmanxxxxxxxxxxxxxx + snowmanxxxx), snowmanxxxxxxxxxxxxxxxx, this.s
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
      cj snowman = this.q(snowman);
      aug snowmanx = new aug(snowman, new cj(snowman.n(), this.U(), snowman.p())).b(3.0, 3.0, 3.0);
      List<pr> snowmanxx = this.a(pr.class, snowmanx, new Predicate<pr>() {
         public boolean a(pr var1) {
            return snowman != null && snowman.ai() && le.this.i(snowman.c());
         }
      });
      return !snowmanxx.isEmpty() ? snowmanxx.get(this.s.nextInt(snowmanxx.size())).c() : snowman;
   }

   @Override
   public boolean a(cj var1, afh var2) {
      adw snowman = new adw(snowman, snowman);
      return this.V.contains(snowman);
   }

   @Override
   public void a(cj var1, afh var2, int var3) {
      this.a(snowman, snowman, snowman, 0);
   }

   @Override
   public void a(cj var1, afh var2, int var3, int var4) {
      adw snowman = new adw(snowman, snowman);
      int snowmanx = 0;
      if (this.e && snowman.t() != arm.a) {
         if (snowman.N()) {
            int var8 = 8;
            if (this.a(snowman.a.a(-var8, -var8, -var8), snowman.a.a((int)var8, (int)var8, (int)var8))) {
               alz snowmanxx = this.p(snowman.a);
               if (snowmanxx.c().t() != arm.a && snowmanxx.c() == snowman.a()) {
                  snowmanxx.c().b(this, snowman.a, snowmanxx, this.s);
               }
            }

            return;
         }

         snowman = 1;
      }

      if (this.a(snowman.a(-snowmanx, -snowmanx, -snowmanx), snowman.a(snowmanx, snowmanx, snowmanx))) {
         if (snowman.t() != arm.a) {
            snowman.a(snowman + this.x.f());
            snowman.a(snowman);
         }

         if (!this.L.contains(snowman)) {
            this.L.add(snowman);
            this.M.add(snowman);
         }
      }
   }

   @Override
   public void b(cj var1, afh var2, int var3, int var4) {
      adw snowman = new adw(snowman, snowman);
      snowman.a(snowman);
      if (snowman.t() != arm.a) {
         snowman.a(snowman + this.x.f());
      }

      if (!this.L.contains(snowman)) {
         this.L.add(snowman);
         this.M.add(snowman);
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
         int snowman = this.M.size();
         if (snowman != this.L.size()) {
            throw new IllegalStateException("TickNextTick list out of synch");
         } else {
            if (snowman > 1000) {
               snowman = 1000;
            }

            this.B.a("cleaning");

            for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
               adw snowmanxx = this.M.first();
               if (!snowman && snowmanxx.b > this.x.f()) {
                  break;
               }

               this.M.remove(snowmanxx);
               this.L.remove(snowmanxx);
               this.V.add(snowmanxx);
            }

            this.B.b();
            this.B.a("ticking");
            Iterator<adw> snowmanx = this.V.iterator();

            while (snowmanx.hasNext()) {
               adw snowmanxx = snowmanx.next();
               snowmanx.remove();
               int snowmanxxx = 0;
               if (this.a(snowmanxx.a.a(-snowmanxxx, -snowmanxxx, -snowmanxxx), snowmanxx.a.a(snowmanxxx, snowmanxxx, snowmanxxx))) {
                  alz snowmanxxxx = this.p(snowmanxx.a);
                  if (snowmanxxxx.c().t() != arm.a && afh.a(snowmanxxxx.c(), snowmanxx.a())) {
                     try {
                        snowmanxxxx.c().b(this, snowmanxx.a, snowmanxxxx, this.s);
                     } catch (Throwable var10) {
                        b snowmanxxxxx = b.a(var10, "Exception while ticking a block");
                        c snowmanxxxxxx = snowmanxxxxx.a("Block being ticked");
                        c.a(snowmanxxxxxx, snowmanxx.a, snowmanxxxx);
                        throw new e(snowmanxxxxx);
                     }
                  }
               } else {
                  this.a(snowmanxx.a, snowmanxx.a(), 0);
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
      adg snowman = snowman.j();
      int snowmanx = (snowman.a << 4) - 2;
      int snowmanxx = snowmanx + 16 + 2;
      int snowmanxxx = (snowman.b << 4) - 2;
      int snowmanxxxx = snowmanxxx + 16 + 2;
      return this.a(new aqe(snowmanx, 0, snowmanxxx, snowmanxx, 256, snowmanxxxx), snowman);
   }

   @Override
   public List<adw> a(aqe var1, boolean var2) {
      List<adw> snowman = null;

      for (int snowmanx = 0; snowmanx < 2; snowmanx++) {
         Iterator<adw> snowmanxx;
         if (snowmanx == 0) {
            snowmanxx = this.M.iterator();
         } else {
            snowmanxx = this.V.iterator();
         }

         while (snowmanxx.hasNext()) {
            adw snowmanxxx = snowmanxx.next();
            cj snowmanxxxx = snowmanxxx.a;
            if (snowmanxxxx.n() >= snowman.a && snowmanxxxx.n() < snowman.d && snowmanxxxx.p() >= snowman.c && snowmanxxxx.p() < snowman.f) {
               if (snowman) {
                  this.L.remove(snowmanxxx);
                  snowmanxx.remove();
               }

               if (snowman == null) {
                  snowman = Lists.newArrayList();
               }

               snowman.add(snowmanxxx);
            }
         }
      }

      return snowman;
   }

   @Override
   public void a(pk var1, boolean var2) {
      if (!this.ai() && (snowman instanceof tm || snowman instanceof tz)) {
         snowman.J();
      }

      if (!this.ah() && snowman instanceof wh) {
         snowman.J();
      }

      super.a(snowman, snowman);
   }

   private boolean ah() {
      return this.I.ah();
   }

   private boolean ai() {
      return this.I.ag();
   }

   @Override
   protected amv k() {
      and snowman = this.w.a(this.t);
      this.b = new ld(this, snowman, this.t.c());
      return this.b;
   }

   public List<akw> a(int var1, int var2, int var3, int var4, int var5, int var6) {
      List<akw> snowman = Lists.newArrayList();

      for (int snowmanx = 0; snowmanx < this.h.size(); snowmanx++) {
         akw snowmanxx = this.h.get(snowmanx);
         cj snowmanxxx = snowmanxx.v();
         if (snowmanxxx.n() >= snowman && snowmanxxx.o() >= snowman && snowmanxxx.p() >= snowman && snowmanxxx.n() < snowman && snowmanxxx.o() < snowman && snowmanxxx.p() < snowman) {
            snowman.add(snowmanxx);
         }
      }

      return snowman;
   }

   @Override
   public boolean a(wn var1, cj var2) {
      return !this.I.a(this, snowman, snowman) && this.af().a(snowman);
   }

   @Override
   public void a(adp var1) {
      if (!this.x.w()) {
         try {
            this.b(snowman);
            if (this.x.u() == adr.g) {
               this.aj();
            }

            super.a(snowman);
         } catch (Throwable var6) {
            b snowman = b.a(var6, "Exception initializing level");

            try {
               this.a(snowman);
            } catch (Throwable var5) {
            }

            throw new e(snowman);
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
         aec snowman = this.t.m();
         List<ady> snowmanx = snowman.a();
         Random snowmanxx = new Random(this.J());
         cj snowmanxxx = snowman.a(0, 0, 256, snowmanx, snowmanxx);
         int snowmanxxxx = 0;
         int snowmanxxxxx = this.t.i();
         int snowmanxxxxxx = 0;
         if (snowmanxxx != null) {
            snowmanxxxx = snowmanxxx.n();
            snowmanxxxxxx = snowmanxxx.p();
         } else {
            a.warn("Unable to find spawn biome");
         }

         int snowmanxxxxxxx = 0;

         while (!this.t.a(snowmanxxxx, snowmanxxxxxx)) {
            snowmanxxxx += snowmanxx.nextInt(64) - snowmanxx.nextInt(64);
            snowmanxxxxxx += snowmanxx.nextInt(64) - snowmanxx.nextInt(64);
            if (++snowmanxxxxxxx == 1000) {
               break;
            }
         }

         this.x.a(new cj(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx));
         this.y = false;
         if (snowman.c()) {
            this.l();
         }
      }
   }

   protected void l() {
      aol snowman = new aol(U, 10);

      for (int snowmanx = 0; snowmanx < 10; snowmanx++) {
         int snowmanxx = this.x.c() + this.s.nextInt(6) - this.s.nextInt(6);
         int snowmanxxx = this.x.e() + this.s.nextInt(6) - this.s.nextInt(6);
         cj snowmanxxxx = this.r(new cj(snowmanxx, 0, snowmanxxx)).a();
         if (snowman.b(this, this.s, snowmanxxxx)) {
            break;
         }
      }
   }

   public cj m() {
      return this.t.h();
   }

   public void a(boolean var1, nu var2) throws adn {
      if (this.v.e()) {
         if (snowman != null) {
            snowman.a("Saving level");
         }

         this.a();
         if (snowman != null) {
            snowman.c("Saving chunks");
         }

         this.v.a(snowman, snowman);

         for (amy snowman : Lists.newArrayList(this.b.a())) {
            if (snowman != null && !this.K.a(snowman.a, snowman.b)) {
               this.b.b(snowman.a, snowman.b);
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
      super.a(snowman);
      this.l.a(snowman.F(), snowman);
      this.N.put(snowman.aK(), snowman);
      pk[] snowman = snowman.aB();
      if (snowman != null) {
         for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
            this.l.a(snowman[snowmanx].F(), snowman[snowmanx]);
         }
      }
   }

   @Override
   protected void b(pk var1) {
      super.b(snowman);
      this.l.d(snowman.F());
      this.N.remove(snowman.aK());
      pk[] snowman = snowman.aB();
      if (snowman != null) {
         for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
            this.l.d(snowman[snowmanx].F());
         }
      }
   }

   @Override
   public boolean c(pk var1) {
      if (super.c(snowman)) {
         this.I.ap().a(snowman.s, snowman.t, snowman.u, 512.0, this.t.q(), new fm(snowman));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(pk var1, byte var2) {
      this.s().b(snowman, new gi(snowman, snowman));
   }

   @Override
   public adi a(pk var1, double var2, double var4, double var6, float var8, boolean var9, boolean var10) {
      adi snowman = new adi(this, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      snowman.a();
      snowman.a(false);
      if (!snowman) {
         snowman.d();
      }

      for (wn snowmanx : this.j) {
         if (snowmanx.e(snowman, snowman, snowman) < 4096.0) {
            ((lf)snowmanx).a.a(new gk(snowman, snowman, snowman, snowman, snowman.e(), snowman.b().get(snowmanx)));
         }
      }

      return snowman;
   }

   @Override
   public void c(cj var1, afh var2, int var3, int var4) {
      ade snowman = new ade(snowman, snowman, snowman, snowman);

      for (ade snowmanx : this.S[this.T]) {
         if (snowmanx.equals(snowman)) {
            return;
         }
      }

      this.S[this.T].add(snowman);
   }

   private void ak() {
      while (!this.S[this.T].isEmpty()) {
         int snowman = this.T;
         this.T ^= 1;

         for (ade snowmanx : this.S[snowman]) {
            if (this.a(snowmanx)) {
               this.I.ap().a(snowmanx.a().n(), snowmanx.a().o(), snowmanx.a().p(), 64.0, this.t.q(), new fu(snowmanx.a(), snowmanx.d(), snowmanx.b(), snowmanx.c()));
            }
         }

         this.S[snowman].clear();
      }
   }

   private boolean a(ade var1) {
      alz snowman = this.p(snowman.a());
      return snowman.c() == snowman.d() ? snowman.c().a(this, snowman.a(), snowman, snowman.b(), snowman.c()) : false;
   }

   public void o() {
      this.w.a();
   }

   @Override
   protected void p() {
      boolean snowman = this.S();
      super.p();
      if (this.o != this.p) {
         this.I.ap().a(new gm(7, this.p), this.t.q());
      }

      if (this.q != this.r) {
         this.I.ap().a(new gm(8, this.r), this.t.q());
      }

      if (snowman != this.S()) {
         if (snowman) {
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
      this.a(snowman, false, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public void a(cy var1, boolean var2, double var3, double var5, double var7, int var9, double var10, double var12, double var14, double var16, int... var18) {
      ff snowman = new gr(snowman, snowman, (float)snowman, (float)snowman, (float)snowman, (float)snowman, (float)snowman, (float)snowman, (float)snowman, snowman, snowman);

      for (int snowmanx = 0; snowmanx < this.j.size(); snowmanx++) {
         lf snowmanxx = (lf)this.j.get(snowmanx);
         cj snowmanxxx = snowmanxx.c();
         double snowmanxxxx = snowmanxxx.c(snowman, snowman, snowman);
         if (snowmanxxxx <= 256.0 || snowman && snowmanxxxx <= 65536.0) {
            snowmanxx.a.a(snowman);
         }
      }
   }

   public pk a(UUID var1) {
      return this.N.get(snowman);
   }

   @Override
   public ListenableFuture<Object> a(Runnable var1) {
      return this.I.a(snowman);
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
