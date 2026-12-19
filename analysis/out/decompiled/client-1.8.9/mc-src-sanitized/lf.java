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
      super(snowman, snowman);
      snowman.b = this;
      this.c = snowman;
      cj snowman = snowman.M();
      if (!snowman.t.o() && snowman.P().r() != adp.a.d) {
         int snowmanx = Math.max(5, snowman.aw() - 6);
         int snowmanxx = ns.c(snowman.af().b(snowman.n(), snowman.p()));
         if (snowmanxx < snowmanx) {
            snowmanx = snowmanxx;
         }

         if (snowmanxx <= 1) {
            snowmanx = 1;
         }

         snowman = snowman.r(snowman.a(this.V.nextInt(snowmanx * 2) - snowmanx, 0, this.V.nextInt(snowmanx * 2) - snowmanx));
      }

      this.b = snowman;
      this.bK = snowman.ap().a((wn)this);
      this.S = 0.0F;
      this.a(snowman, 0.0F, 0.0F);

      while (!snowman.a(this, this.aR()).isEmpty() && this.t < 255.0) {
         this.b(this.s, this.t + 1.0, this.u);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      if (snowman.b("playerGameType", 99)) {
         if (MinecraftServer.N().ax()) {
            this.c.a(MinecraftServer.N().m());
         } else {
            this.c.a(adp.a.a(snowman.f("playerGameType")));
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("playerGameType", this.c.b().a());
   }

   @Override
   public void a(int var1) {
      super.a(snowman);
      this.bP = -1;
   }

   @Override
   public void b(int var1) {
      super.b(snowman);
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
         int snowman = Math.min(this.bJ.size(), Integer.MAX_VALUE);
         int[] snowmanx = new int[snowman];
         Iterator<Integer> snowmanxx = this.bJ.iterator();
         int snowmanxxx = 0;

         while (snowmanxx.hasNext() && snowmanxxx < snowman) {
            snowmanx[snowmanxxx++] = snowmanxx.next();
            snowmanxx.remove();
         }

         this.a.a(new hb(snowmanx));
      }

      if (!this.f.isEmpty()) {
         List<amy> snowman = Lists.newArrayList();
         Iterator<adg> snowmanx = this.f.iterator();
         List<akw> snowmanxx = Lists.newArrayList();

         while (snowmanx.hasNext() && snowman.size() < 10) {
            adg snowmanxxx = snowmanx.next();
            if (snowmanxxx != null) {
               if (this.o.e(new cj(snowmanxxx.a << 4, 0, snowmanxxx.b << 4))) {
                  amy snowmanxxxx = this.o.a(snowmanxxx.a, snowmanxxx.b);
                  if (snowmanxxxx.i()) {
                     snowman.add(snowmanxxxx);
                     snowmanxx.addAll(((le)this.o).a(snowmanxxx.a * 16, 0, snowmanxxx.b * 16, snowmanxxx.a * 16 + 16, 256, snowmanxxx.b * 16 + 16));
                     snowmanx.remove();
                  }
               }
            } else {
               snowmanx.remove();
            }
         }

         if (!snowman.isEmpty()) {
            if (snowman.size() == 1) {
               this.a.a(new go(snowman.get(0), true, 65535));
            } else {
               this.a.a(new gp(snowman));
            }

            for (akw snowmanxxx : snowmanxx) {
               this.a(snowmanxxx);
            }

            for (amy snowmanxxx : snowman) {
               this.u().s().a(this, snowmanxxx);
            }
         }
      }

      pk snowman = this.C();
      if (snowman != this) {
         if (!snowman.ai()) {
            this.e(this);
         } else {
            this.a(snowman.s, snowman.t, snowman.u, snowman.y, snowman.z);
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

         for (int snowman = 0; snowman < this.bi.o_(); snowman++) {
            zx snowmanx = this.bi.a(snowman);
            if (snowmanx != null && snowmanx.b().f()) {
               ff snowmanxx = ((yy)snowmanx.b()).c(snowmanx, this.o, this);
               if (snowmanxx != null) {
                  this.a.a(snowmanxx);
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

            for (auk snowmanx : this.cp().a(auu.g)) {
               this.cp().c(this.e_(), snowmanx).a(Arrays.asList(this));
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
         b snowmanx = b.a(var4, "Ticking player");
         c snowmanxx = snowmanx.a("Player being ticked");
         this.a(snowmanxx);
         throw new e(snowmanx);
      }
   }

   protected void i_() {
      ady snowman = this.o.b(new cj(ns.c(this.s), 0, ns.c(this.u)));
      String snowmanx = snowman.ah;
      nc snowmanxx = this.A().b(mr.L);
      if (snowmanxx == null) {
         snowmanxx = this.A().a(mr.L, new nc());
      }

      snowmanxx.add(snowmanx);
      if (this.A().b(mr.L) && snowmanxx.size() >= ady.n.size()) {
         Set<ady> snowmanxxx = Sets.newHashSet(ady.n);

         for (String snowmanxxxx : snowmanxx) {
            Iterator<ady> snowmanxxxxx = snowmanxxx.iterator();

            while (snowmanxxxxx.hasNext()) {
               ady snowmanxxxxxx = snowmanxxxxx.next();
               if (snowmanxxxxxx.ah.equals(snowmanxxxx)) {
                  snowmanxxxxx.remove();
               }
            }

            if (snowmanxxx.isEmpty()) {
               break;
            }
         }

         if (snowmanxxx.isEmpty()) {
            this.b(mr.L);
         }
      }
   }

   @Override
   public void a(ow var1) {
      if (this.o.Q().b("showDeathMessages")) {
         auq snowman = this.bO();
         if (snowman == null || snowman.j() == auq.a.a) {
            this.b.ap().a(this.bs().b());
         } else if (snowman.j() == auq.a.c) {
            this.b.ap().a(this, this.bs().b());
         } else if (snowman.j() == auq.a.d) {
            this.b.ap().b(this, this.bs().b());
         }
      }

      if (!this.o.Q().b("keepInventory")) {
         this.bi.n();
      }

      for (auk snowman : this.o.Z().a(auu.d)) {
         aum snowmanx = this.cp().c(this.e_(), snowman);
         snowmanx.a();
      }

      pr snowman = this.bt();
      if (snowman != null) {
         pm.a snowmanx = pm.a.get(pm.a(snowman));
         if (snowmanx != null) {
            this.b(snowmanx.e);
         }

         snowman.b(this, this.aW);
      }

      this.b(na.y);
      this.a(na.h);
      this.bs().g();
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         boolean snowman = this.b.ae() && this.cr() && "fall".equals(snowman.p);
         if (!snowman && this.bQ > 0 && snowman != ow.j) {
            return false;
         } else {
            if (snowman instanceof ox) {
               pk snowmanx = snowman.j();
               if (snowmanx instanceof wn && !this.a((wn)snowmanx)) {
                  return false;
               }

               if (snowmanx instanceof wq) {
                  wq snowmanxx = (wq)snowmanx;
                  if (snowmanxx.c instanceof wn && !this.a((wn)snowmanxx.c)) {
                     return false;
                  }
               }
            }

            return super.a(snowman, snowman);
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return !this.cr() ? false : super.a(snowman);
   }

   private boolean cr() {
      return this.b.aj();
   }

   @Override
   public void c(int var1) {
      if (this.am == 1 && snowman == 1) {
         this.b(mr.D);
         this.o.e(this);
         this.i = true;
         this.a.a(new gm(4, 0.0F));
      } else {
         if (this.am == 0 && snowman == 1) {
            this.b(mr.C);
            cj snowman = this.b.a(snowman).m();
            if (snowman != null) {
               this.a.a(snowman.n(), snowman.o(), snowman.p(), 0.0F, 0.0F);
            }

            snowman = 1;
         } else {
            this.b(mr.y);
         }

         this.b.ap().a(this, snowman);
         this.bP = -1;
         this.bM = -1.0F;
         this.bN = -1;
      }
   }

   @Override
   public boolean a(lf var1) {
      if (snowman.v()) {
         return this.C() == this;
      } else {
         return this.v() ? false : super.a(snowman);
      }
   }

   private void a(akw var1) {
      if (snowman != null) {
         ff snowman = snowman.y_();
         if (snowman != null) {
            this.a.a(snowman);
         }
      }
   }

   @Override
   public void a(pk var1, int var2) {
      super.a(snowman, snowman);
      this.bk.b();
   }

   @Override
   public wn.a a(cj var1) {
      wn.a snowman = super.a(snowman);
      if (snowman == wn.a.a) {
         ff snowmanx = new ha(this, snowman);
         this.u().s().a(this, snowmanx);
         this.a.a(this.s, this.t, this.u, this.y, this.z);
         this.a.a(snowmanx);
      }

      return snowman;
   }

   @Override
   public void a(boolean var1, boolean var2, boolean var3) {
      if (this.bJ()) {
         this.u().s().b(this, new fq(this, 2));
      }

      super.a(snowman, snowman, snowman);
      if (this.a != null) {
         this.a.a(this.s, this.t, this.u, this.y, this.z);
      }
   }

   @Override
   public void a(pk var1) {
      pk snowman = this.m;
      super.a(snowman);
      if (snowman != snowman) {
         this.a.a(new hl(0, this, this.m));
         this.a.a(this.s, this.t, this.u, this.y, this.z);
      }
   }

   @Override
   protected void a(double var1, boolean var3, afh var4, cj var5) {
   }

   public void a(double var1, boolean var3) {
      int snowman = ns.c(this.s);
      int snowmanx = ns.c(this.t - 0.2F);
      int snowmanxx = ns.c(this.u);
      cj snowmanxxx = new cj(snowman, snowmanx, snowmanxx);
      afh snowmanxxxx = this.o.p(snowmanxxx).c();
      if (snowmanxxxx.t() == arm.a) {
         afh snowmanxxxxx = this.o.p(snowmanxxx.b()).c();
         if (snowmanxxxxx instanceof agt || snowmanxxxxx instanceof akl || snowmanxxxxx instanceof agu) {
            snowmanxxx = snowmanxxx.b();
            snowmanxxxx = this.o.p(snowmanxxx).c();
         }
      }

      super.a(snowman, snowman, snowmanxxxx, snowmanxxx);
   }

   @Override
   public void a(aln var1) {
      snowman.a(this);
      this.a.a(new gw(snowman.v()));
   }

   private void cs() {
      this.bV = this.bV % 100 + 1;
   }

   @Override
   public void a(ol var1) {
      this.cs();
      this.a.a(new gc(this.bV, snowman.k(), snowman.f_()));
      this.bk = snowman.a(this.bi, this);
      this.bk.d = this.bV;
      this.bk.a((xn)this);
   }

   @Override
   public void a(og var1) {
      if (this.bk != this.bj) {
         this.n();
      }

      if (snowman instanceof oo) {
         oo snowman = (oo)snowman;
         if (snowman.r_() && !this.a(snowman.i()) && !this.v()) {
            this.a.a(new fy(new fb("container.isLocked", snowman.f_()), (byte)2));
            this.a.a(new gs("random.door_close", this.s, this.t, this.u, 1.0F, 1.0F));
            return;
         }
      }

      this.cs();
      if (snowman instanceof ol) {
         this.a.a(new gc(this.bV, ((ol)snowman).k(), snowman.f_(), snowman.o_()));
         this.bk = ((ol)snowman).a(this.bi, this);
      } else {
         this.a.a(new gc(this.bV, "minecraft:container", snowman.f_(), snowman.o_()));
         this.bk = new xo(this.bi, snowman, this);
      }

      this.bk.d = this.bV;
      this.bk.a((xn)this);
   }

   @Override
   public void a(acy var1) {
      this.cs();
      this.bk = new yb(this.bi, snowman, this.o);
      this.bk.d = this.bV;
      this.bk.a((xn)this);
      og snowman = ((yb)this.bk).e();
      eu snowmanx = snowman.f_();
      this.a.a(new gc(this.bV, "minecraft:villager", snowmanx, snowman.o_()));
      ada snowmanxx = snowman.b_(this);
      if (snowmanxx != null) {
         em snowmanxxx = new em(Unpooled.buffer());
         snowmanxxx.writeInt(this.bV);
         snowmanxx.a(snowmanxxx);
         this.a.a(new gg("MC|TrList", snowmanxxx));
      }
   }

   @Override
   public void a(tp var1, og var2) {
      if (this.bk != this.bj) {
         this.n();
      }

      this.cs();
      this.a.a(new gc(this.bV, "EntityHorse", snowman.f_(), snowman.o_(), snowman.F()));
      this.bk = new xx(this.bi, snowman, snowman, this);
      this.bk.d = this.bV;
      this.bk.a((xn)this);
   }

   @Override
   public void a(zx var1) {
      zw snowman = snowman.b();
      if (snowman == zy.bN) {
         this.a.a(new gg("MC|BOpen", new em(Unpooled.buffer())));
      }
   }

   @Override
   public void a(xi var1, int var2, zx var3) {
      if (!(snowman.a(snowman) instanceof yf)) {
         if (!this.g) {
            this.a.a(new gf(snowman.d, snowman, snowman));
         }
      }
   }

   public void a(xi var1) {
      this.a(snowman, snowman.a());
   }

   @Override
   public void a(xi var1, List<zx> var2) {
      this.a.a(new gd(snowman.d, snowman));
      this.a.a(new gf(-1, -1, this.bi.p()));
   }

   @Override
   public void a(xi var1, int var2, int var3) {
      this.a.a(new ge(snowman.d, snowman, snowman));
   }

   @Override
   public void a(xi var1, og var2) {
      for (int snowman = 0; snowman < snowman.g(); snowman++) {
         this.a.a(new ge(snowman.d, snowman, snowman.a_(snowman)));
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
         if (snowman >= -1.0F && snowman <= 1.0F) {
            this.aZ = snowman;
         }

         if (snowman >= -1.0F && snowman <= 1.0F) {
            this.ba = snowman;
         }

         this.aY = snowman;
         this.c(snowman);
      }
   }

   @Override
   public void a(mw var1, int var2) {
      if (snowman != null) {
         this.bK.b(this, snowman, snowman);

         for (auk snowman : this.cp().a(snowman.k())) {
            this.cp().c(this.e_(), snowman).a(snowman);
         }

         if (this.bK.e()) {
            this.bK.a(this);
         }
      }
   }

   @Override
   public void a(mw var1) {
      if (snowman != null) {
         this.bK.a(this, snowman, 0);

         for (auk snowman : this.cp().a(snowman.k())) {
            this.cp().c(this.e_(), snowman).c(0);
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
      this.a.a(new fy(snowman));
   }

   @Override
   protected void s() {
      this.a.a(new gi(this, (byte)9));
      super.s();
   }

   @Override
   public void a(zx var1, int var2) {
      super.a(snowman, snowman);
      if (snowman != null && snowman.b() != null && snowman.b().e(snowman) == aba.b) {
         this.u().s().b(this, new fq(this, 3));
      }
   }

   @Override
   public void a(wn var1, boolean var2) {
      super.a(snowman, snowman);
      this.bP = -1;
      this.bM = -1.0F;
      this.bN = -1;
      this.bJ.addAll(((lf)snowman).bJ);
   }

   @Override
   protected void a(pf var1) {
      super.a(snowman);
      this.a.a(new ib(this.F(), snowman));
   }

   @Override
   protected void a(pf var1, boolean var2) {
      super.a(snowman, snowman);
      this.a.a(new ib(this.F(), snowman));
   }

   @Override
   protected void b(pf var1) {
      super.b(snowman);
      this.a.a(new hc(this.F(), snowman));
   }

   @Override
   public void a(double var1, double var3, double var5) {
      this.a.a(snowman, snowman, snowman, this.y, this.z);
   }

   @Override
   public void b(pk var1) {
      this.u().s().b(this, new fq(snowman, 4));
   }

   @Override
   public void c(pk var1) {
      this.u().s().b(this, new fq(snowman, 5));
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
      this.c.a(snowman);
      this.a.a(new gm(3, snowman.a()));
      if (snowman == adp.a.e) {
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
      this.a.a(new fy(snowman));
   }

   @Override
   public boolean a(int var1, String var2) {
      if ("seed".equals(snowman) && !this.b.ae()) {
         return true;
      } else if (!"tell".equals(snowman) && !"help".equals(snowman) && !"me".equals(snowman) && !"trigger".equals(snowman)) {
         if (this.b.ap().h(this.cd())) {
            lz snowman = this.b.ap().m().b(this.cd());
            return snowman != null ? snowman.a() >= snowman : this.b.p() >= snowman;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   public String w() {
      String snowman = this.a.a.b().toString();
      snowman = snowman.substring(snowman.indexOf("/") + 1);
      return snowman.substring(0, snowman.indexOf(":"));
   }

   public void a(ih var1) {
      this.bI = snowman.a();
      this.bR = snowman.c();
      this.bS = snowman.d();
      this.H().b(10, (byte)snowman.e());
   }

   public wn.b y() {
      return this.bR;
   }

   public void a(String var1, String var2) {
      this.a.a(new hd(snowman, snowman));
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
      if (snowman instanceof wn) {
         this.a.a(new hb(snowman.F()));
      } else {
         this.bJ.add(snowman.F());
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
      pk snowman = this.C();
      this.bU = (pk)(snowman == null ? this : snowman);
      if (snowman != this.bU) {
         this.a.a(new hh(this.bU));
         this.a(this.bU.s, this.bU.t, this.bU.u);
      }
   }

   @Override
   public void f(pk var1) {
      if (this.c.b() == adp.a.e) {
         this.e(snowman);
      } else {
         super.f(snowman);
      }
   }

   public long D() {
      return this.bT;
   }

   public eu E() {
      return null;
   }
}
