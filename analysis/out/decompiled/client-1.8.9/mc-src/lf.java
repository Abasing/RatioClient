import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lf extends wn implements xn {
   private static final Logger bH = LogManager.getLogger();
   private String bI = "en_US";
   public lm a;
   public final MinecraftServer b;
   public final lg c;
   public double d;
   public double e;
   public final List<adg> f = Lists.newLinkedList();
   private final List<Integer> bJ = Lists.newLinkedList();
   private final mv bK;
   private float bL = Float.MIN_VALUE;
   private float bM = -1.0E8F;
   private int bN = -99999999;
   private boolean bO = true;
   private int bP = -99999999;
   private int bQ = 60;
   private wn.b bR;
   private boolean bS = true;
   private long bT = System.currentTimeMillis();
   private pk bU = null;
   private int bV;
   public boolean g;
   public int h;
   public boolean i;

   public lf(MinecraftServer var1, le var2, GameProfile var3, lg var4) {
      super(☃, ☃);
      ☃.b = this;
      this.c = ☃;
      cj ☃ = ☃.M();
      if (!☃.t.o() && ☃.P().r() != adp.a.d) {
         int ☃x = Math.max(5, ☃.aw() - 6);
         int ☃xx = ns.c(☃.af().b(☃.n(), ☃.p()));
         if (☃xx < ☃x) {
            ☃x = ☃xx;
         }

         if (☃xx <= 1) {
            ☃x = 1;
         }

         ☃ = ☃.r(☃.a(this.V.nextInt(☃x * 2) - ☃x, 0, this.V.nextInt(☃x * 2) - ☃x));
      }

      this.b = ☃;
      this.bK = ☃.ap().a((wn)this);
      this.S = 0.0F;
      this.a(☃, 0.0F, 0.0F);

      while (!☃.a(this, this.aR()).isEmpty() && this.t < 255.0) {
         this.b(this.s, this.t + 1.0, this.u);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      if (☃.b("playerGameType", 99)) {
         if (MinecraftServer.N().ax()) {
            this.c.a(MinecraftServer.N().m());
         } else {
            this.c.a(adp.a.a(☃.f("playerGameType")));
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("playerGameType", this.c.b().a());
   }

   @Override
   public void a(int var1) {
      super.a(☃);
      this.bP = -1;
   }

   @Override
   public void b(int var1) {
      super.b(☃);
      this.bP = -1;
   }

   public void g_() {
      this.bk.a((xn)this);
   }

   @Override
   public void h_() {
      super.h_();
      this.a.a(new gy(this.bs(), gy.a.a));
   }

   @Override
   public void j() {
      super.j();
      this.a.a(new gy(this.bs(), gy.a.b));
   }

   @Override
   public void t_() {
      this.c.a();
      this.bQ--;
      if (this.Z > 0) {
         this.Z--;
      }

      this.bk.b();
      if (!this.o.D && !this.bk.a((wn)this)) {
         this.n();
         this.bk = this.bj;
      }

      while (!this.bJ.isEmpty()) {
         int ☃ = Math.min(this.bJ.size(), Integer.MAX_VALUE);
         int[] ☃x = new int[☃];
         Iterator<Integer> ☃xx = this.bJ.iterator();
         int ☃xxx = 0;

         while (☃xx.hasNext() && ☃xxx < ☃) {
            ☃x[☃xxx++] = ☃xx.next();
            ☃xx.remove();
         }

         this.a.a(new hb(☃x));
      }

      if (!this.f.isEmpty()) {
         List<amy> ☃ = Lists.newArrayList();
         Iterator<adg> ☃x = this.f.iterator();
         List<akw> ☃xx = Lists.newArrayList();

         while (☃x.hasNext() && ☃.size() < 10) {
            adg ☃xxx = ☃x.next();
            if (☃xxx != null) {
               if (this.o.e(new cj(☃xxx.a << 4, 0, ☃xxx.b << 4))) {
                  amy ☃xxxx = this.o.a(☃xxx.a, ☃xxx.b);
                  if (☃xxxx.i()) {
                     ☃.add(☃xxxx);
                     ☃xx.addAll(((le)this.o).a(☃xxx.a * 16, 0, ☃xxx.b * 16, ☃xxx.a * 16 + 16, 256, ☃xxx.b * 16 + 16));
                     ☃x.remove();
                  }
               }
            } else {
               ☃x.remove();
            }
         }

         if (!☃.isEmpty()) {
            if (☃.size() == 1) {
               this.a.a(new go(☃.get(0), true, 65535));
            } else {
               this.a.a(new gp(☃));
            }

            for (akw ☃xxx : ☃xx) {
               this.a(☃xxx);
            }

            for (amy ☃xxx : ☃) {
               this.u().s().a(this, ☃xxx);
            }
         }
      }

      pk ☃ = this.C();
      if (☃ != this) {
         if (!☃.ai()) {
            this.e(this);
         } else {
            this.a(☃.s, ☃.t, ☃.u, ☃.y, ☃.z);
            this.b.ap().d(this);
            if (this.av()) {
               this.e(this);
            }
         }
      }
   }

   public void l() {
      try {
         super.t_();

         for (int ☃ = 0; ☃ < this.bi.o_(); ☃++) {
            zx ☃x = this.bi.a(☃);
            if (☃x != null && ☃x.b().f()) {
               ff ☃xx = ((yy)☃x.b()).c(☃x, this.o, this);
               if (☃xx != null) {
                  this.a.a(☃xx);
               }
            }
         }

         if (this.bn() != this.bM || this.bN != this.bl.a() || this.bl.e() == 0.0F != this.bO) {
            this.a.a(new hp(this.bn(), this.bl.a(), this.bl.e()));
            this.bM = this.bn();
            this.bN = this.bl.a();
            this.bO = this.bl.e() == 0.0F;
         }

         if (this.bn() + this.bN() != this.bL) {
            this.bL = this.bn() + this.bN();

            for (auk ☃x : this.cp().a(auu.g)) {
               this.cp().c(this.e_(), ☃x).a(Arrays.asList(this));
            }
         }

         if (this.bC != this.bP) {
            this.bP = this.bC;
            this.a.a(new ho(this.bD, this.bC, this.bB));
         }

         if (this.W % 20 * 5 == 0 && !this.A().a(mr.L)) {
            this.i_();
         }
      } catch (Throwable var4) {
         b ☃x = b.a(var4, "Ticking player");
         c ☃xx = ☃x.a("Player being ticked");
         this.a(☃xx);
         throw new e(☃x);
      }
   }

   protected void i_() {
      ady ☃ = this.o.b(new cj(ns.c(this.s), 0, ns.c(this.u)));
      String ☃x = ☃.ah;
      nc ☃xx = this.A().b(mr.L);
      if (☃xx == null) {
         ☃xx = this.A().a(mr.L, new nc());
      }

      ☃xx.add(☃x);
      if (this.A().b(mr.L) && ☃xx.size() >= ady.n.size()) {
         Set<ady> ☃xxx = Sets.newHashSet(ady.n);

         for (String ☃xxxx : ☃xx) {
            Iterator<ady> ☃xxxxx = ☃xxx.iterator();

            while (☃xxxxx.hasNext()) {
               ady ☃xxxxxx = ☃xxxxx.next();
               if (☃xxxxxx.ah.equals(☃xxxx)) {
                  ☃xxxxx.remove();
               }
            }

            if (☃xxx.isEmpty()) {
               break;
            }
         }

         if (☃xxx.isEmpty()) {
            this.b(mr.L);
         }
      }
   }

   @Override
   public void a(ow var1) {
      if (this.o.Q().b("showDeathMessages")) {
         auq ☃ = this.bO();
         if (☃ == null || ☃.j() == auq.a.a) {
            this.b.ap().a(this.bs().b());
         } else if (☃.j() == auq.a.c) {
            this.b.ap().a(this, this.bs().b());
         } else if (☃.j() == auq.a.d) {
            this.b.ap().b(this, this.bs().b());
         }
      }

      if (!this.o.Q().b("keepInventory")) {
         this.bi.n();
      }

      for (auk ☃ : this.o.Z().a(auu.d)) {
         aum ☃x = this.cp().c(this.e_(), ☃);
         ☃x.a();
      }

      pr ☃ = this.bt();
      if (☃ != null) {
         pm.a ☃x = pm.a.get(pm.a(☃));
         if (☃x != null) {
            this.b(☃x.e);
         }

         ☃.b(this, this.aW);
      }

      this.b(na.y);
      this.a(na.h);
      this.bs().g();
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else {
         boolean ☃ = this.b.ae() && this.cr() && "fall".equals(☃.p);
         if (!☃ && this.bQ > 0 && ☃ != ow.j) {
            return false;
         } else {
            if (☃ instanceof ox) {
               pk ☃x = ☃.j();
               if (☃x instanceof wn && !this.a((wn)☃x)) {
                  return false;
               }

               if (☃x instanceof wq) {
                  wq ☃xx = (wq)☃x;
                  if (☃xx.c instanceof wn && !this.a((wn)☃xx.c)) {
                     return false;
                  }
               }
            }

            return super.a(☃, ☃);
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return !this.cr() ? false : super.a(☃);
   }

   private boolean cr() {
      return this.b.aj();
   }

   @Override
   public void c(int var1) {
      if (this.am == 1 && ☃ == 1) {
         this.b(mr.D);
         this.o.e(this);
         this.i = true;
         this.a.a(new gm(4, 0.0F));
      } else {
         if (this.am == 0 && ☃ == 1) {
            this.b(mr.C);
            cj ☃ = this.b.a(☃).m();
            if (☃ != null) {
               this.a.a(☃.n(), ☃.o(), ☃.p(), 0.0F, 0.0F);
            }

            ☃ = 1;
         } else {
            this.b(mr.y);
         }

         this.b.ap().a(this, ☃);
         this.bP = -1;
         this.bM = -1.0F;
         this.bN = -1;
      }
   }

   @Override
   public boolean a(lf var1) {
      if (☃.v()) {
         return this.C() == this;
      } else {
         return this.v() ? false : super.a(☃);
      }
   }

   private void a(akw var1) {
      if (☃ != null) {
         ff ☃ = ☃.y_();
         if (☃ != null) {
            this.a.a(☃);
         }
      }
   }

   @Override
   public void a(pk var1, int var2) {
      super.a(☃, ☃);
      this.bk.b();
   }

   @Override
   public wn.a a(cj var1) {
      wn.a ☃ = super.a(☃);
      if (☃ == wn.a.a) {
         ff ☃x = new ha(this, ☃);
         this.u().s().a(this, ☃x);
         this.a.a(this.s, this.t, this.u, this.y, this.z);
         this.a.a(☃x);
      }

      return ☃;
   }

   @Override
   public void a(boolean var1, boolean var2, boolean var3) {
      if (this.bJ()) {
         this.u().s().b(this, new fq(this, 2));
      }

      super.a(☃, ☃, ☃);
      if (this.a != null) {
         this.a.a(this.s, this.t, this.u, this.y, this.z);
      }
   }

   @Override
   public void a(pk var1) {
      pk ☃ = this.m;
      super.a(☃);
      if (☃ != ☃) {
         this.a.a(new hl(0, this, this.m));
         this.a.a(this.s, this.t, this.u, this.y, this.z);
      }
   }

   @Override
   protected void a(double var1, boolean var3, afh var4, cj var5) {
   }

   public void a(double var1, boolean var3) {
      int ☃ = ns.c(this.s);
      int ☃x = ns.c(this.t - 0.2F);
      int ☃xx = ns.c(this.u);
      cj ☃xxx = new cj(☃, ☃x, ☃xx);
      afh ☃xxxx = this.o.p(☃xxx).c();
      if (☃xxxx.t() == arm.a) {
         afh ☃xxxxx = this.o.p(☃xxx.b()).c();
         if (☃xxxxx instanceof agt || ☃xxxxx instanceof akl || ☃xxxxx instanceof agu) {
            ☃xxx = ☃xxx.b();
            ☃xxxx = this.o.p(☃xxx).c();
         }
      }

      super.a(☃, ☃, ☃xxxx, ☃xxx);
   }

   @Override
   public void a(aln var1) {
      ☃.a(this);
      this.a.a(new gw(☃.v()));
   }

   private void cs() {
      this.bV = this.bV % 100 + 1;
   }

   @Override
   public void a(ol var1) {
      this.cs();
      this.a.a(new gc(this.bV, ☃.k(), ☃.f_()));
      this.bk = ☃.a(this.bi, this);
      this.bk.d = this.bV;
      this.bk.a((xn)this);
   }

   @Override
   public void a(og var1) {
      if (this.bk != this.bj) {
         this.n();
      }

      if (☃ instanceof oo) {
         oo ☃ = (oo)☃;
         if (☃.r_() && !this.a(☃.i()) && !this.v()) {
            this.a.a(new fy(new fb("container.isLocked", ☃.f_()), (byte)2));
            this.a.a(new gs("random.door_close", this.s, this.t, this.u, 1.0F, 1.0F));
            return;
         }
      }

      this.cs();
      if (☃ instanceof ol) {
         this.a.a(new gc(this.bV, ((ol)☃).k(), ☃.f_(), ☃.o_()));
         this.bk = ((ol)☃).a(this.bi, this);
      } else {
         this.a.a(new gc(this.bV, "minecraft:container", ☃.f_(), ☃.o_()));
         this.bk = new xo(this.bi, ☃, this);
      }

      this.bk.d = this.bV;
      this.bk.a((xn)this);
   }

   @Override
   public void a(acy var1) {
      this.cs();
      this.bk = new yb(this.bi, ☃, this.o);
      this.bk.d = this.bV;
      this.bk.a((xn)this);
      og ☃ = ((yb)this.bk).e();
      eu ☃x = ☃.f_();
      this.a.a(new gc(this.bV, "minecraft:villager", ☃x, ☃.o_()));
      ada ☃xx = ☃.b_(this);
      if (☃xx != null) {
         em ☃xxx = new em(Unpooled.buffer());
         ☃xxx.writeInt(this.bV);
         ☃xx.a(☃xxx);
         this.a.a(new gg("MC|TrList", ☃xxx));
      }
   }

   @Override
   public void a(tp var1, og var2) {
      if (this.bk != this.bj) {
         this.n();
      }

      this.cs();
      this.a.a(new gc(this.bV, "EntityHorse", ☃.f_(), ☃.o_(), ☃.F()));
      this.bk = new xx(this.bi, ☃, ☃, this);
      this.bk.d = this.bV;
      this.bk.a((xn)this);
   }

   @Override
   public void a(zx var1) {
      zw ☃ = ☃.b();
      if (☃ == zy.bN) {
         this.a.a(new gg("MC|BOpen", new em(Unpooled.buffer())));
      }
   }

   @Override
   public void a(xi var1, int var2, zx var3) {
      if (!(☃.a(☃) instanceof yf)) {
         if (!this.g) {
            this.a.a(new gf(☃.d, ☃, ☃));
         }
      }
   }

   public void a(xi var1) {
      this.a(☃, ☃.a());
   }

   @Override
   public void a(xi var1, List<zx> var2) {
      this.a.a(new gd(☃.d, ☃));
      this.a.a(new gf(-1, -1, this.bi.p()));
   }

   @Override
   public void a(xi var1, int var2, int var3) {
      this.a.a(new ge(☃.d, ☃, ☃));
   }

   @Override
   public void a(xi var1, og var2) {
      for (int ☃ = 0; ☃ < ☃.g(); ☃++) {
         this.a.a(new ge(☃.d, ☃, ☃.a_(☃)));
      }
   }

   @Override
   public void n() {
      this.a.a(new gb(this.bk.d));
      this.p();
   }

   public void o() {
      if (!this.g) {
         this.a.a(new gf(-1, -1, this.bi.p()));
      }
   }

   public void p() {
      this.bk.b((wn)this);
      this.bk = this.bj;
   }

   public void a(float var1, float var2, boolean var3, boolean var4) {
      if (this.m != null) {
         if (☃ >= -1.0F && ☃ <= 1.0F) {
            this.aZ = ☃;
         }

         if (☃ >= -1.0F && ☃ <= 1.0F) {
            this.ba = ☃;
         }

         this.aY = ☃;
         this.c(☃);
      }
   }

   @Override
   public void a(mw var1, int var2) {
      if (☃ != null) {
         this.bK.b(this, ☃, ☃);

         for (auk ☃ : this.cp().a(☃.k())) {
            this.cp().c(this.e_(), ☃).a(☃);
         }

         if (this.bK.e()) {
            this.bK.a(this);
         }
      }
   }

   @Override
   public void a(mw var1) {
      if (☃ != null) {
         this.bK.a(this, ☃, 0);

         for (auk ☃ : this.cp().a(☃.k())) {
            this.cp().c(this.e_(), ☃).c(0);
         }

         if (this.bK.e()) {
            this.bK.a(this);
         }
      }
   }

   public void q() {
      if (this.l != null) {
         this.l.a((pk)this);
      }

      if (this.bw) {
         this.a(true, false, false);
      }
   }

   public void r() {
      this.bM = -1.0E8F;
   }

   @Override
   public void b(eu var1) {
      this.a.a(new fy(☃));
   }

   @Override
   protected void s() {
      this.a.a(new gi(this, (byte)9));
      super.s();
   }

   @Override
   public void a(zx var1, int var2) {
      super.a(☃, ☃);
      if (☃ != null && ☃.b() != null && ☃.b().e(☃) == aba.b) {
         this.u().s().b(this, new fq(this, 3));
      }
   }

   @Override
   public void a(wn var1, boolean var2) {
      super.a(☃, ☃);
      this.bP = -1;
      this.bM = -1.0F;
      this.bN = -1;
      this.bJ.addAll(((lf)☃).bJ);
   }

   @Override
   protected void a(pf var1) {
      super.a(☃);
      this.a.a(new ib(this.F(), ☃));
   }

   @Override
   protected void a(pf var1, boolean var2) {
      super.a(☃, ☃);
      this.a.a(new ib(this.F(), ☃));
   }

   @Override
   protected void b(pf var1) {
      super.b(☃);
      this.a.a(new hc(this.F(), ☃));
   }

   @Override
   public void a(double var1, double var3, double var5) {
      this.a.a(☃, ☃, ☃, this.y, this.z);
   }

   @Override
   public void b(pk var1) {
      this.u().s().b(this, new fq(☃, 4));
   }

   @Override
   public void c(pk var1) {
      this.u().s().b(this, new fq(☃, 5));
   }

   @Override
   public void t() {
      if (this.a != null) {
         this.a.a(new gx(this.bA));
         this.B();
      }
   }

   public le u() {
      return (le)this.o;
   }

   @Override
   public void a(adp.a var1) {
      this.c.a(☃);
      this.a.a(new gm(3, ☃.a()));
      if (☃ == adp.a.e) {
         this.a(null);
      } else {
         this.e(this);
      }

      this.t();
      this.bP();
   }

   @Override
   public boolean v() {
      return this.c.b() == adp.a.e;
   }

   @Override
   public void a(eu var1) {
      this.a.a(new fy(☃));
   }

   @Override
   public boolean a(int var1, String var2) {
      if ("seed".equals(☃) && !this.b.ae()) {
         return true;
      } else if (!"tell".equals(☃) && !"help".equals(☃) && !"me".equals(☃) && !"trigger".equals(☃)) {
         if (this.b.ap().h(this.cd())) {
            lz ☃ = this.b.ap().m().b(this.cd());
            return ☃ != null ? ☃.a() >= ☃ : this.b.p() >= ☃;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   public String w() {
      String ☃ = this.a.a.b().toString();
      ☃ = ☃.substring(☃.indexOf("/") + 1);
      return ☃.substring(0, ☃.indexOf(":"));
   }

   public void a(ih var1) {
      this.bI = ☃.a();
      this.bR = ☃.c();
      this.bS = ☃.d();
      this.H().b(10, (byte)☃.e());
   }

   public wn.b y() {
      return this.bR;
   }

   public void a(String var1, String var2) {
      this.a.a(new hd(☃, ☃));
   }

   @Override
   public cj c() {
      return new cj(this.s, this.t + 0.5, this.u);
   }

   public void z() {
      this.bT = MinecraftServer.az();
   }

   public mv A() {
      return this.bK;
   }

   @Override
   public void d(pk var1) {
      if (☃ instanceof wn) {
         this.a.a(new hb(☃.F()));
      } else {
         this.bJ.add(☃.F());
      }
   }

   @Override
   protected void B() {
      if (this.v()) {
         this.bj();
         this.e(true);
      } else {
         super.B();
      }

      this.u().s().a(this);
   }

   public pk C() {
      return (pk)(this.bU == null ? this : this.bU);
   }

   public void e(pk var1) {
      pk ☃ = this.C();
      this.bU = (pk)(☃ == null ? this : ☃);
      if (☃ != this.bU) {
         this.a.a(new hh(this.bU));
         this.a(this.bU.s, this.bU.t, this.bU.u);
      }
   }

   @Override
   public void f(pk var1) {
      if (this.c.b() == adp.a.e) {
         this.e(☃);
      } else {
         super.f(☃);
      }
   }

   public long D() {
      return this.bT;
   }

   public eu E() {
      return null;
   }
}
