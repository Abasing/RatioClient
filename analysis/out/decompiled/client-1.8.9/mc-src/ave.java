import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.net.SocketAddress;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.OpenGLException;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.util.glu.GLU;

public class ave implements od, os {
   private static final Logger K = LogManager.getLogger();
   private static final jy L = new jy("textures/gui/title/mojang.png");
   public static final boolean a = g.a() == g.a.d;
   public static byte[] b = new byte[10485760];
   private static final List<DisplayMode> M = Lists.newArrayList(new DisplayMode[]{new DisplayMode(2560, 1600), new DisplayMode(2880, 1800)});
   private final File N;
   private final PropertyMap O;
   private final PropertyMap P;
   private bde Q;
   private bmj R;
   private static ave S;
   public bda c;
   private boolean T;
   private boolean U = true;
   private boolean V;
   private b W;
   public int d;
   public int e;
   private boolean X = false;
   private avl Y = new avl(20.0F);
   private or Z = new or("client", this, MinecraftServer.az());
   public bdb f;
   public bfr g;
   private biu aa;
   private bjh ab;
   private bfn ac;
   public bew h;
   private pk ad;
   public pk i;
   public bec j;
   private final avm ae;
   private boolean af;
   public avn k;
   public avn l;
   public axu m;
   public avi n;
   public bfk o;
   private int ag;
   private int ah;
   private int ai;
   private bpo aj;
   public ayd p;
   public avo q;
   public boolean r;
   public auh s;
   public avh t;
   public avf u;
   public final File v;
   private final File ak;
   private final String al;
   private final Proxy am;
   private atr an;
   private static int ao;
   private int ap;
   private String aq;
   private int ar;
   public boolean w;
   long x = J();
   private int as;
   public final nh y = new nh();
   long z = System.nanoTime();
   private final boolean at;
   private final boolean au;
   private ek av;
   private boolean aw;
   public final nt A = new nt();
   private long ax = -1L;
   private bng ay;
   private final bny az = new bny();
   private final List<bnk> aA = Lists.newArrayList();
   private final bna aB;
   private bnm aC;
   private bns aD;
   private bqm aE;
   private bfw aF;
   private bmh aG;
   private bpz aH;
   private bpv aI;
   private jy aJ;
   private final MinecraftSessionService aK;
   private bnp aL;
   private final Queue<FutureTask<?>> aM = Queues.newArrayDeque();
   private long aN = 0L;
   private final Thread aO = Thread.currentThread();
   private bou aP;
   private bgd aQ;
   volatile boolean B = true;
   public String C = "";
   public boolean D = false;
   public boolean E = false;
   public boolean F = false;
   public boolean G = true;
   long H = J();
   int I;
   long J = -1L;
   private String aR = "root";

   public ave(bao var1) {
      S = this;
      this.v = ☃.c.a;
      this.ak = ☃.c.c;
      this.N = ☃.c.b;
      this.al = ☃.d.b;
      this.O = ☃.a.b;
      this.P = ☃.a.c;
      this.aB = new bna(new bmy(☃.c.c, ☃.c.d).a());
      this.am = ☃.a.d == null ? Proxy.NO_PROXY : ☃.a.d;
      this.aK = new YggdrasilAuthenticationService(☃.a.d, UUID.randomUUID().toString()).createMinecraftSessionService();
      this.ae = ☃.a.a;
      K.info("Setting user: " + this.ae.c());
      K.info("(Session ID is " + this.ae.a() + ")");
      this.au = ☃.d.a;
      this.d = ☃.b.a > 0 ? ☃.b.a : 1;
      this.e = ☃.b.b > 0 ? ☃.b.b : 1;
      this.ah = ☃.b.a;
      this.ai = ☃.b.b;
      this.T = ☃.b.c;
      this.at = as();
      this.aj = new bpo(this);
      if (☃.e.a != null) {
         this.aq = ☃.e.a;
         this.ar = ☃.e.b;
      }

      ImageIO.setUseCache(false);
      kb.c();
   }

   public void a() {
      this.B = true;

      try {
         this.am();
      } catch (Throwable var11) {
         b ☃ = b.a(var11, "Initializing game");
         ☃.a("Initialization");
         this.c(this.b(☃));
         return;
      }

      try {
         try {
            while (this.B) {
               if (this.V && this.W != null) {
                  this.c(this.W);
                  return;
               } else {
                  try {
                     this.av();
                  } catch (OutOfMemoryError var10) {
                     this.l();
                     this.a(new axo());
                     System.gc();
                  }
               }
            }

            return;
         } catch (avk var12) {
         } catch (e var13) {
            this.b(var13.a());
            this.l();
            K.fatal("Reported exception thrown!", var13);
            this.c(var13.a());
         } catch (Throwable var14) {
            b ☃ = this.b(new b("Unexpected error", var14));
            this.l();
            K.fatal("Unreported exception thrown!", var14);
            this.c(☃);
         }
      } finally {
         this.g();
      }
   }

   private void am() throws LWJGLException, IOException {
      this.t = new avh(this, this.v);
      this.aA.add(this.aB);
      this.at();
      if (this.t.C > 0 && this.t.B > 0) {
         this.d = this.t.B;
         this.e = this.t.C;
      }

      K.info("LWJGL Version: " + Sys.getVersion());
      this.ar();
      this.aq();
      this.ap();
      bqs.a();
      this.aF = new bfw(this.d, this.e, true);
      this.aF.a(0.0F, 0.0F, 0.0F, 0.0F);
      this.an();
      this.aC = new bnm(this.N, new File(this.v, "server-resource-packs"), this.aB, this.az, this.t);
      this.ay = new bnn(this.az);
      this.aD = new bns(this.az, this.t.aN);
      this.ay.a(this.aD);
      this.e();
      this.R = new bmj(this.ay);
      this.ay.a(this.R);
      this.a(this.R);
      this.ao();
      this.aL = new bnp(this.R, new File(this.ak, "skins"), this.aK);
      this.an = new atk(new File(this.v, "saves"));
      this.aH = new bpz(this.ay, this.t);
      this.ay.a(this.aH);
      this.aI = new bpv(this);
      this.k = new avn(this.t, new jy("textures/font/ascii.png"), this.R, false);
      if (this.t.aN != null) {
         this.k.a(this.d());
         this.k.b(this.aD.b());
      }

      this.l = new avn(this.t, new jy("textures/font/ascii_sga.png"), this.R, false);
      this.ay.a(this.k);
      this.ay.a(this.l);
      this.ay.a(new bnf());
      this.ay.a(new bne());
      mr.f.a(new ms() {
         @Override
         public String a(String var1) {
            try {
               return String.format(☃, avh.c(ave.this.t.af.i()));
            } catch (Exception var3) {
               return "Error: " + var3.getLocalizedMessage();
            }
         }
      });
      this.u = new avf();
      this.b("Pre startup");
      bfl.w();
      bfl.j(7425);
      bfl.a(1.0);
      bfl.j();
      bfl.c(515);
      bfl.d();
      bfl.a(516, 0.1F);
      bfl.e(1029);
      bfl.n(5889);
      bfl.D();
      bfl.n(5888);
      this.b("Startup");
      this.aG = new bmh("textures");
      this.aG.a(this.t.J);
      this.R.a(bmh.g, (bmn)this.aG);
      this.R.a(bmh.g);
      this.aG.a(false, this.t.J > 0);
      this.aP = new bou(this.aG);
      this.ay.a(this.aP);
      this.ab = new bjh(this.R, this.aP);
      this.aa = new biu(this.R, this.ab);
      this.ac = new bfn(this);
      this.ay.a(this.ab);
      this.o = new bfk(this, this.ay);
      this.ay.a(this.o);
      this.aQ = new bgd(this.aP.c(), this.t);
      this.ay.a(this.aQ);
      this.g = new bfr(this);
      this.ay.a(this.g);
      this.p = new ayd(this);
      bfl.b(0, 0, this.d, this.e);
      this.j = new bec(this.f, this.R);
      this.b("Post startup");
      this.q = new avo(this);
      if (this.aq != null) {
         this.a(new awz(new aya(), this, this.aq, this.ar));
      } else {
         this.a(new aya());
      }

      this.R.c(this.aJ);
      this.aJ = null;
      this.n = new avi(this);
      if (this.t.s && !this.T) {
         this.q();
      }

      try {
         Display.setVSyncEnabled(this.t.t);
      } catch (OpenGLException var2) {
         this.t.t = false;
         this.t.b();
      }

      this.g.b();
   }

   private void an() {
      this.az.a(new boo(), bon.class);
      this.az.a(new boe(), bod.class);
      this.az.a(new bob(), boa.class);
      this.az.a(new bok(), boj.class);
      this.az.a(new boh(), bog.class);
   }

   private void ao() {
      try {
         this.aE = new bqn(this, (Property)Iterables.getFirst(this.O.get("twitch_access_token"), null));
      } catch (Throwable var2) {
         this.aE = new bqo(var2);
         K.error("Couldn't initialize twitch stream");
      }
   }

   private void ap() throws LWJGLException {
      Display.setResizable(true);
      Display.setTitle("Minecraft 1.8.9");

      try {
         Display.create(new PixelFormat().withDepthBits(24));
      } catch (LWJGLException var4) {
         K.error("Couldn't set pixel format", var4);

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var3) {
         }

         if (this.T) {
            this.au();
         }

         Display.create();
      }
   }

   private void aq() throws LWJGLException {
      if (this.T) {
         Display.setFullscreen(true);
         DisplayMode ☃ = Display.getDisplayMode();
         this.d = Math.max(1, ☃.getWidth());
         this.e = Math.max(1, ☃.getHeight());
      } else {
         Display.setDisplayMode(new DisplayMode(this.d, this.e));
      }
   }

   private void ar() {
      g.a ☃ = g.a();
      if (☃ != g.a.d) {
         InputStream ☃x = null;
         InputStream ☃xx = null;

         try {
            ☃x = this.aB.c(new jy("icons/icon_16x16.png"));
            ☃xx = this.aB.c(new jy("icons/icon_32x32.png"));
            if (☃x != null && ☃xx != null) {
               Display.setIcon(new ByteBuffer[]{this.a(☃x), this.a(☃xx)});
            }
         } catch (IOException var8) {
            K.error("Couldn't set icon", var8);
         } finally {
            IOUtils.closeQuietly(☃x);
            IOUtils.closeQuietly(☃xx);
         }
      }
   }

   private static boolean as() {
      String[] ☃ = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"};

      for (String ☃x : ☃) {
         String ☃xx = System.getProperty(☃x);
         if (☃xx != null && ☃xx.contains("64")) {
            return true;
         }
      }

      return false;
   }

   public bfw b() {
      return this.aF;
   }

   public String c() {
      return this.al;
   }

   private void at() {
      Thread ☃ = new Thread("Timer hack thread") {
         @Override
         public void run() {
            while (ave.this.B) {
               try {
                  Thread.sleep(2147483647L);
               } catch (InterruptedException var2) {
               }
            }
         }
      };
      ☃.setDaemon(true);
      ☃.start();
   }

   public void a(b var1) {
      this.V = true;
      this.W = ☃;
   }

   public void c(b var1) {
      File ☃ = new File(A().v, "crash-reports");
      File ☃x = new File(☃, "crash-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + "-client.txt");
      kb.a(☃.e());
      if (☃.f() != null) {
         kb.a("#@!@# Game crashed! Crash report saved to: #@!@# " + ☃.f());
         System.exit(-1);
      } else if (☃.a(☃x)) {
         kb.a("#@!@# Game crashed! Crash report saved to: #@!@# " + ☃x.getAbsolutePath());
         System.exit(-1);
      } else {
         kb.a("#@?@# Game crashed! Crash report could not be saved. #@?@#");
         System.exit(-2);
      }
   }

   public boolean d() {
      return this.aD.a() || this.t.aO;
   }

   public void e() {
      List<bnk> ☃ = Lists.newArrayList(this.aA);

      for (bnm.a ☃x : this.aC.c()) {
         ☃.add(☃x.c());
      }

      if (this.aC.e() != null) {
         ☃.add(this.aC.e());
      }

      try {
         this.ay.a(☃);
      } catch (RuntimeException var4) {
         K.info("Caught error stitching, removing all assigned resourcepacks", var4);
         ☃.clear();
         ☃.addAll(this.aA);
         this.aC.a(Collections.emptyList());
         this.ay.a(☃);
         this.t.k.clear();
         this.t.l.clear();
         this.t.b();
      }

      this.aD.a(☃);
      if (this.g != null) {
         this.g.a();
      }
   }

   private ByteBuffer a(InputStream var1) throws IOException {
      BufferedImage ☃ = ImageIO.read(☃);
      int[] ☃x = ☃.getRGB(0, 0, ☃.getWidth(), ☃.getHeight(), null, 0, ☃.getWidth());
      ByteBuffer ☃xx = ByteBuffer.allocate(4 * ☃x.length);

      for (int ☃xxx : ☃x) {
         ☃xx.putInt(☃xxx << 8 | ☃xxx >> 24 & 0xFF);
      }

      ((Buffer)☃xx).flip();
      return ☃xx;
   }

   private void au() throws LWJGLException {
      Set<DisplayMode> ☃ = Sets.newHashSet();
      Collections.addAll(☃, Display.getAvailableDisplayModes());
      DisplayMode ☃x = Display.getDesktopDisplayMode();
      if (!☃.contains(☃x) && g.a() == g.a.d) {
         for (DisplayMode ☃xx : M) {
            boolean ☃xxx = true;

            for (DisplayMode ☃xxxx : ☃) {
               if (☃xxxx.getBitsPerPixel() == 32 && ☃xxxx.getWidth() == ☃xx.getWidth() && ☃xxxx.getHeight() == ☃xx.getHeight()) {
                  ☃xxx = false;
                  break;
               }
            }

            if (!☃xxx) {
               for (DisplayMode ☃xxxxx : ☃) {
                  if (☃xxxxx.getBitsPerPixel() == 32 && ☃xxxxx.getWidth() == ☃xx.getWidth() / 2 && ☃xxxxx.getHeight() == ☃xx.getHeight() / 2) {
                     ☃x = ☃xxxxx;
                     break;
                  }
               }
            }
         }
      }

      Display.setDisplayMode(☃x);
      this.d = ☃x.getWidth();
      this.e = ☃x.getHeight();
   }

   private void a(bmj var1) throws LWJGLException {
      avr ☃ = new avr(this);
      int ☃x = ☃.e();
      bfw ☃xx = new bfw(☃.a() * ☃x, ☃.b() * ☃x, true);
      ☃xx.a(false);
      bfl.n(5889);
      bfl.D();
      bfl.a(0.0, ☃.a(), ☃.b(), 0.0, 1000.0, 3000.0);
      bfl.n(5888);
      bfl.D();
      bfl.b(0.0F, 0.0F, -2000.0F);
      bfl.f();
      bfl.n();
      bfl.i();
      bfl.w();
      InputStream ☃xxx = null;

      try {
         ☃xxx = this.aB.a(L);
         this.aJ = ☃.a("logo", new blz(ImageIO.read(☃xxx)));
         ☃.a(this.aJ);
      } catch (IOException var12) {
         K.error("Unable to load logo: " + L, var12);
      } finally {
         IOUtils.closeQuietly(☃xxx);
      }

      bfx ☃xxxx = bfx.a();
      bfd ☃xxxxx = ☃xxxx.c();
      ☃xxxxx.a(7, bms.i);
      ☃xxxxx.b(0.0, (double)this.e, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
      ☃xxxxx.b((double)this.d, (double)this.e, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
      ☃xxxxx.b((double)this.d, 0.0, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
      ☃xxxxx.b(0.0, 0.0, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
      ☃xxxx.b();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      int ☃xxxxxx = 256;
      int ☃xxxxxxx = 256;
      this.a((☃.a() - ☃xxxxxx) / 2, (☃.b() - ☃xxxxxxx) / 2, 0, 0, ☃xxxxxx, ☃xxxxxxx, 255, 255, 255, 255);
      bfl.f();
      bfl.n();
      ☃xx.e();
      ☃xx.c(☃.a() * ☃x, ☃.b() * ☃x);
      bfl.d();
      bfl.a(516, 0.1F);
      this.h();
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      float ☃ = 0.00390625F;
      float ☃x = 0.00390625F;
      bfd ☃xx = bfx.a().c();
      ☃xx.a(7, bms.i);
      ☃xx.b((double)☃, (double)(☃ + ☃), 0.0).a((double)(☃ * ☃), (double)((☃ + ☃) * ☃x)).b(☃, ☃, ☃, ☃).d();
      ☃xx.b((double)(☃ + ☃), (double)(☃ + ☃), 0.0).a((double)((☃ + ☃) * ☃), (double)((☃ + ☃) * ☃x)).b(☃, ☃, ☃, ☃).d();
      ☃xx.b((double)(☃ + ☃), (double)☃, 0.0).a((double)((☃ + ☃) * ☃), (double)(☃ * ☃x)).b(☃, ☃, ☃, ☃).d();
      ☃xx.b((double)☃, (double)☃, 0.0).a((double)(☃ * ☃), (double)(☃ * ☃x)).b(☃, ☃, ☃, ☃).d();
      bfx.a().b();
   }

   public atr f() {
      return this.an;
   }

   public void a(axu var1) {
      if (this.m != null) {
         this.m.m();
      }

      if (☃ == null && this.f == null) {
         ☃ = new aya();
      } else if (☃ == null && this.h.bn() <= 0.0F) {
         ☃ = new axe();
      }

      if (☃ instanceof aya) {
         this.t.aC = false;
         this.q.d().a();
      }

      this.m = ☃;
      if (☃ != null) {
         this.o();
         avr ☃ = new avr(this);
         int ☃x = ☃.a();
         int ☃xx = ☃.b();
         ☃.a(this, ☃x, ☃xx);
         this.r = false;
      } else {
         this.aH.e();
         this.n();
      }
   }

   private void b(String var1) {
      if (this.U) {
         int ☃ = GL11.glGetError();
         if (☃ != 0) {
            String ☃x = GLU.gluErrorString(☃);
            K.error("########## GL ERROR ##########");
            K.error("@ " + ☃);
            K.error(☃ + ": " + ☃x);
         }
      }
   }

   public void g() {
      try {
         this.aE.f();
         K.info("Stopping!");

         try {
            this.a(null);
         } catch (Throwable var5) {
         }

         this.aH.d();
      } finally {
         Display.destroy();
         if (!this.V) {
            System.exit(0);
         }
      }

      System.gc();
   }

   private void av() {
      long ☃ = System.nanoTime();
      this.A.a("root");
      if (Display.isCreated() && Display.isCloseRequested()) {
         this.m();
      }

      if (this.af && this.f != null) {
         float ☃x = this.Y.c;
         this.Y.a();
         this.Y.c = ☃x;
      } else {
         this.Y.a();
      }

      this.A.a("scheduledExecutables");
      synchronized (this.aM) {
         while (!this.aM.isEmpty()) {
            g.a(this.aM.poll(), K);
         }
      }

      this.A.b();
      long ☃x = System.nanoTime();
      this.A.a("tick");

      for (int ☃xx = 0; ☃xx < this.Y.b; ☃xx++) {
         this.s();
      }

      this.A.c("preRenderErrors");
      long ☃xx = System.nanoTime() - ☃x;
      this.b("Pre render");
      this.A.c("sound");
      this.aH.a(this.h, this.Y.c);
      this.A.b();
      this.A.a("render");
      bfl.E();
      bfl.m(16640);
      this.aF.a(true);
      this.A.a("display");
      bfl.w();
      if (this.h != null && this.h.aj()) {
         this.t.aB = 0;
      }

      this.A.b();
      if (!this.r) {
         this.A.c("gameRenderer");
         this.o.a(this.Y.c, ☃);
         this.A.b();
      }

      this.A.b();
      if (this.t.aC && this.t.aD && !this.t.aA) {
         if (!this.A.a) {
            this.A.a();
         }

         this.A.a = true;
         this.a(☃xx);
      } else {
         this.A.a = false;
         this.J = System.nanoTime();
      }

      this.p.a();
      this.aF.e();
      bfl.F();
      bfl.E();
      this.aF.c(this.d, this.e);
      bfl.F();
      bfl.E();
      this.o.b(this.Y.c);
      bfl.F();
      this.A.a("root");
      this.h();
      Thread.yield();
      this.A.a("stream");
      this.A.a("update");
      this.aE.g();
      this.A.c("submit");
      this.aE.h();
      this.A.b();
      this.A.b();
      this.b("Post render");
      this.I++;
      this.af = this.F() && this.m != null && this.m.d() && !this.aj.b();
      long ☃xxx = System.nanoTime();
      this.y.a(☃xxx - this.z);
      this.z = ☃xxx;

      while (J() >= this.H + 1000L) {
         ao = this.I;
         this.C = String.format(
            "%d fps (%d chunk update%s) T: %s%s%s%s%s",
            ao,
            bht.a,
            bht.a != 1 ? "s" : "",
            this.t.g == avh.a.i.f() ? "inf" : this.t.g,
            this.t.t ? " vsync" : "",
            this.t.i ? "" : " fast",
            this.t.h == 0 ? "" : (this.t.h == 1 ? " fast-clouds" : " fancy-clouds"),
            bqs.f() ? " vbo" : ""
         );
         bht.a = 0;
         this.H += 1000L;
         this.I = 0;
         this.Z.b();
         if (!this.Z.d()) {
            this.Z.a();
         }
      }

      if (this.k()) {
         this.A.a("fpslimit_wait");
         Display.sync(this.j());
         this.A.b();
      }

      this.A.b();
   }

   public void h() {
      this.A.a("display_update");
      Display.update();
      this.A.b();
      this.i();
   }

   protected void i() {
      if (!this.T && Display.wasResized()) {
         int ☃ = this.d;
         int ☃x = this.e;
         this.d = Display.getWidth();
         this.e = Display.getHeight();
         if (this.d != ☃ || this.e != ☃x) {
            if (this.d <= 0) {
               this.d = 1;
            }

            if (this.e <= 0) {
               this.e = 1;
            }

            this.a(this.d, this.e);
         }
      }
   }

   public int j() {
      return this.f == null && this.m != null ? 30 : this.t.g;
   }

   public boolean k() {
      return this.j() < avh.a.i.f();
   }

   public void l() {
      try {
         b = new byte[0];
         this.g.k();
      } catch (Throwable var3) {
      }

      try {
         System.gc();
         this.a(null);
      } catch (Throwable var2) {
      }

      System.gc();
   }

   private void b(int var1) {
      List<nt.a> ☃ = this.A.b(this.aR);
      if (☃ != null && !☃.isEmpty()) {
         nt.a ☃x = ☃.remove(0);
         if (☃ == 0) {
            if (☃x.c.length() > 0) {
               int ☃xx = this.aR.lastIndexOf(".");
               if (☃xx >= 0) {
                  this.aR = this.aR.substring(0, ☃xx);
               }
            }
         } else {
            ☃--;
            if (☃ < ☃.size() && !☃.get(☃).c.equals("unspecified")) {
               if (this.aR.length() > 0) {
                  this.aR = this.aR + ".";
               }

               this.aR = this.aR + ☃.get(☃).c;
            }
         }
      }
   }

   private void a(long var1) {
      if (this.A.a) {
         List<nt.a> ☃ = this.A.b(this.aR);
         nt.a ☃x = ☃.remove(0);
         bfl.m(256);
         bfl.n(5889);
         bfl.g();
         bfl.D();
         bfl.a(0.0, this.d, this.e, 0.0, 1000.0, 3000.0);
         bfl.n(5888);
         bfl.D();
         bfl.b(0.0F, 0.0F, -2000.0F);
         GL11.glLineWidth(1.0F);
         bfl.x();
         bfx ☃xx = bfx.a();
         bfd ☃xxx = ☃xx.c();
         int ☃xxxx = 160;
         int ☃xxxxx = this.d - ☃xxxx - 10;
         int ☃xxxxxx = this.e - ☃xxxx * 2;
         bfl.l();
         ☃xxx.a(7, bms.f);
         ☃xxx.b((double)(☃xxxxx - ☃xxxx * 1.1F), (double)(☃xxxxxx - ☃xxxx * 0.6F - 16.0F), 0.0).b(200, 0, 0, 0).d();
         ☃xxx.b((double)(☃xxxxx - ☃xxxx * 1.1F), (double)(☃xxxxxx + ☃xxxx * 2), 0.0).b(200, 0, 0, 0).d();
         ☃xxx.b((double)(☃xxxxx + ☃xxxx * 1.1F), (double)(☃xxxxxx + ☃xxxx * 2), 0.0).b(200, 0, 0, 0).d();
         ☃xxx.b((double)(☃xxxxx + ☃xxxx * 1.1F), (double)(☃xxxxxx - ☃xxxx * 0.6F - 16.0F), 0.0).b(200, 0, 0, 0).d();
         ☃xx.b();
         bfl.k();
         double ☃xxxxxxx = 0.0;

         for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃.size(); ☃xxxxxxxx++) {
            nt.a ☃xxxxxxxxx = ☃.get(☃xxxxxxxx);
            int ☃xxxxxxxxxx = ns.c(☃xxxxxxxxx.a / 4.0) + 1;
            ☃xxx.a(6, bms.f);
            int ☃xxxxxxxxxxx = ☃xxxxxxxxx.a();
            int ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx >> 16 & 0xFF;
            int ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx >> 8 & 0xFF;
            int ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxx & 0xFF;
            ☃xxx.b((double)☃xxxxx, (double)☃xxxxxx, 0.0).b(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, 255).d();

            for (int ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxx; ☃xxxxxxxxxxxxxxx >= 0; ☃xxxxxxxxxxxxxxx--) {
               float ☃xxxxxxxxxxxxxxxx = (float)((☃xxxxxxx + ☃xxxxxxxxx.a * ☃xxxxxxxxxxxxxxx / ☃xxxxxxxxxx) * (float) Math.PI * 2.0 / 100.0);
               float ☃xxxxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxxxx) * ☃xxxx;
               float ☃xxxxxxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxxxxxx) * ☃xxxx * 0.5F;
               ☃xxx.b((double)(☃xxxxx + ☃xxxxxxxxxxxxxxxxx), (double)(☃xxxxxx - ☃xxxxxxxxxxxxxxxxxx), 0.0)
                  .b(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, 255)
                  .d();
            }

            ☃xx.b();
            ☃xxx.a(5, bms.f);

            for (int ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxx; ☃xxxxxxxxxxxxxxx >= 0; ☃xxxxxxxxxxxxxxx--) {
               float ☃xxxxxxxxxxxxxxxx = (float)((☃xxxxxxx + ☃xxxxxxxxx.a * ☃xxxxxxxxxxxxxxx / ☃xxxxxxxxxx) * (float) Math.PI * 2.0 / 100.0);
               float ☃xxxxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxxxx) * ☃xxxx;
               float ☃xxxxxxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxxxxxx) * ☃xxxx * 0.5F;
               ☃xxx.b((double)(☃xxxxx + ☃xxxxxxxxxxxxxxxxx), (double)(☃xxxxxx - ☃xxxxxxxxxxxxxxxxxx), 0.0)
                  .b(☃xxxxxxxxxxxx >> 1, ☃xxxxxxxxxxxxx >> 1, ☃xxxxxxxxxxxxxx >> 1, 255)
                  .d();
               ☃xxx.b((double)(☃xxxxx + ☃xxxxxxxxxxxxxxxxx), (double)(☃xxxxxx - ☃xxxxxxxxxxxxxxxxxx + 10.0F), 0.0)
                  .b(☃xxxxxxxxxxxx >> 1, ☃xxxxxxxxxxxxx >> 1, ☃xxxxxxxxxxxxxx >> 1, 255)
                  .d();
            }

            ☃xx.b();
            ☃xxxxxxx += ☃xxxxxxxxx.a;
         }

         DecimalFormat ☃xxxxxxxx = new DecimalFormat("##0.00");
         bfl.w();
         String ☃xxxxxxxxx = "";
         if (!☃x.c.equals("unspecified")) {
            ☃xxxxxxxxx = ☃xxxxxxxxx + "[0] ";
         }

         if (☃x.c.length() == 0) {
            ☃xxxxxxxxx = ☃xxxxxxxxx + "ROOT ";
         } else {
            ☃xxxxxxxxx = ☃xxxxxxxxx + ☃x.c + " ";
         }

         int ☃xxxxxxxxxx = 16777215;
         this.k.a(☃xxxxxxxxx, (float)(☃xxxxx - ☃xxxx), (float)(☃xxxxxx - ☃xxxx / 2 - 16), ☃xxxxxxxxxx);
         this.k.a(☃xxxxxxxxx = ☃xxxxxxxx.format(☃x.b) + "%", (float)(☃xxxxx + ☃xxxx - this.k.a(☃xxxxxxxxx)), (float)(☃xxxxxx - ☃xxxx / 2 - 16), ☃xxxxxxxxxx);

         for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < ☃.size(); ☃xxxxxxxxxxx++) {
            nt.a ☃xxxxxxxxxxxx = ☃.get(☃xxxxxxxxxxx);
            String ☃xxxxxxxxxxxxx = "";
            if (☃xxxxxxxxxxxx.c.equals("unspecified")) {
               ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx + "[?] ";
            } else {
               ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx + "[" + (☃xxxxxxxxxxx + 1) + "] ";
            }

            ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxxx + ☃xxxxxxxxxxxx.c;
            this.k.a(☃xxxxxxxxxxxxx, (float)(☃xxxxx - ☃xxxx), (float)(☃xxxxxx + ☃xxxx / 2 + ☃xxxxxxxxxxx * 8 + 20), ☃xxxxxxxxxxxx.a());
            this.k
               .a(
                  ☃xxxxxxxxxxxxx = ☃xxxxxxxx.format(☃xxxxxxxxxxxx.a) + "%",
                  (float)(☃xxxxx + ☃xxxx - 50 - this.k.a(☃xxxxxxxxxxxxx)),
                  (float)(☃xxxxxx + ☃xxxx / 2 + ☃xxxxxxxxxxx * 8 + 20),
                  ☃xxxxxxxxxxxx.a()
               );
            this.k
               .a(
                  ☃xxxxxxxxxxxxx = ☃xxxxxxxx.format(☃xxxxxxxxxxxx.b) + "%",
                  (float)(☃xxxxx + ☃xxxx - this.k.a(☃xxxxxxxxxxxxx)),
                  (float)(☃xxxxxx + ☃xxxx / 2 + ☃xxxxxxxxxxx * 8 + 20),
                  ☃xxxxxxxxxxxx.a()
               );
         }
      }
   }

   public void m() {
      this.B = false;
   }

   public void n() {
      if (Display.isActive()) {
         if (!this.w) {
            this.w = true;
            this.u.a();
            this.a(null);
            this.ag = 10000;
         }
      }
   }

   public void o() {
      if (this.w) {
         avb.a();
         this.w = false;
         this.u.b();
      }
   }

   public void p() {
      if (this.m == null) {
         this.a(new axp());
         if (this.F() && !this.aj.b()) {
            this.aH.a();
         }
      }
   }

   private void b(boolean var1) {
      if (!☃) {
         this.ag = 0;
      }

      if (this.ag <= 0 && !this.h.bS()) {
         if (☃ && this.s != null && this.s.a == auh.a.b) {
            cj ☃ = this.s.a();
            if (this.f.p(☃).c().t() != arm.a && this.c.c(☃, this.s.b)) {
               this.j.a(☃, this.s.b);
               this.h.bw();
            }
         } else {
            this.c.c();
         }
      }
   }

   private void aw() {
      if (this.ag <= 0) {
         this.h.bw();
         if (this.s == null) {
            K.error("Null returned as 'hitResult', this shouldn't happen!");
            if (this.c.g()) {
               this.ag = 10;
            }
         } else {
            switch (this.s.a) {
               case c:
                  this.c.a(this.h, this.s.d);
                  break;
               case b:
                  cj ☃ = this.s.a();
                  if (this.f.p(☃).c().t() != arm.a) {
                     this.c.b(☃, this.s.b);
                     break;
                  }
               case a:
               default:
                  if (this.c.g()) {
                     this.ag = 10;
                  }
            }
         }
      }
   }

   private void ax() {
      if (!this.c.m()) {
         this.ap = 4;
         boolean ☃ = true;
         zx ☃x = this.h.bi.h();
         if (this.s == null) {
            K.warn("Null returned as 'hitResult', this shouldn't happen!");
         } else {
            switch (this.s.a) {
               case c:
                  if (this.c.a(this.h, this.s.d, this.s)) {
                     ☃ = false;
                  } else if (this.c.b(this.h, this.s.d)) {
                     ☃ = false;
                  }
                  break;
               case b:
                  cj ☃xx = this.s.a();
                  if (this.f.p(☃xx).c().t() != arm.a) {
                     int ☃xxx = ☃x != null ? ☃x.b : 0;
                     if (this.c.a(this.h, this.f, ☃x, ☃xx, this.s.b, this.s.c)) {
                        ☃ = false;
                        this.h.bw();
                     }

                     if (☃x == null) {
                        return;
                     }

                     if (☃x.b == 0) {
                        this.h.bi.a[this.h.bi.c] = null;
                     } else if (☃x.b != ☃xxx || this.c.h()) {
                        this.o.c.b();
                     }
                  }
            }
         }

         if (☃) {
            zx ☃xx = this.h.bi.h();
            if (☃xx != null && this.c.a(this.h, this.f, ☃xx)) {
               this.o.c.c();
            }
         }
      }
   }

   public void q() {
      try {
         this.T = !this.T;
         this.t.s = this.T;
         if (this.T) {
            this.au();
            this.d = Display.getDisplayMode().getWidth();
            this.e = Display.getDisplayMode().getHeight();
            if (this.d <= 0) {
               this.d = 1;
            }

            if (this.e <= 0) {
               this.e = 1;
            }
         } else {
            Display.setDisplayMode(new DisplayMode(this.ah, this.ai));
            this.d = this.ah;
            this.e = this.ai;
            if (this.d <= 0) {
               this.d = 1;
            }

            if (this.e <= 0) {
               this.e = 1;
            }
         }

         if (this.m != null) {
            this.a(this.d, this.e);
         } else {
            this.ay();
         }

         Display.setFullscreen(this.T);
         Display.setVSyncEnabled(this.t.t);
         this.h();
      } catch (Exception var2) {
         K.error("Couldn't toggle fullscreen", var2);
      }
   }

   private void a(int var1, int var2) {
      this.d = Math.max(1, ☃);
      this.e = Math.max(1, ☃);
      if (this.m != null) {
         avr ☃ = new avr(this);
         this.m.b(this, ☃.a(), ☃.b());
      }

      this.n = new avi(this);
      this.ay();
   }

   private void ay() {
      this.aF.a(this.d, this.e);
      if (this.o != null) {
         this.o.a(this.d, this.e);
      }
   }

   public bpv r() {
      return this.aI;
   }

   public void s() {
      if (this.ap > 0) {
         this.ap--;
      }

      this.A.a("gui");
      if (!this.af) {
         this.q.c();
      }

      this.A.b();
      this.o.a(1.0F);
      this.A.a("gameMode");
      if (!this.af && this.f != null) {
         this.c.e();
      }

      this.A.c("textures");
      if (!this.af) {
         this.R.e();
      }

      if (this.m == null && this.h != null) {
         if (this.h.bn() <= 0.0F) {
            this.a(null);
         } else if (this.h.bJ() && this.f != null) {
            this.a(new axk());
         }
      } else if (this.m != null && this.m instanceof axk && !this.h.bJ()) {
         this.a(null);
      }

      if (this.m != null) {
         this.ag = 10000;
      }

      if (this.m != null) {
         try {
            this.m.p();
         } catch (Throwable var7) {
            b ☃ = b.a(var7, "Updating screen events");
            c ☃x = ☃.a("Affected screen");
            ☃x.a("Screen name", new Callable<String>() {
               public String a() throws Exception {
                  return ave.this.m.getClass().getCanonicalName();
               }
            });
            throw new e(☃);
         }

         if (this.m != null) {
            try {
               this.m.e();
            } catch (Throwable var6) {
               b ☃ = b.a(var6, "Ticking screen");
               c ☃x = ☃.a("Affected screen");
               ☃x.a("Screen name", new Callable<String>() {
                  public String a() throws Exception {
                     return ave.this.m.getClass().getCanonicalName();
                  }
               });
               throw new e(☃);
            }
         }
      }

      if (this.m == null || this.m.p) {
         this.A.c("mouse");

         while (Mouse.next()) {
            int ☃ = Mouse.getEventButton();
            avb.a(☃ - 100, Mouse.getEventButtonState());
            if (Mouse.getEventButtonState()) {
               if (this.h.v() && ☃ == 2) {
                  this.q.g().b();
               } else {
                  avb.a(☃ - 100);
               }
            }

            long ☃x = J() - this.x;
            if (☃x <= 200L) {
               int ☃xx = Mouse.getEventDWheel();
               if (☃xx != 0) {
                  if (this.h.v()) {
                     ☃xx = ☃xx < 0 ? -1 : 1;
                     if (this.q.g().a()) {
                        this.q.g().b(-☃xx);
                     } else {
                        float ☃xxx = ns.a(this.h.bA.a() + ☃xx * 0.005F, 0.0F, 0.2F);
                        this.h.bA.a(☃xxx);
                     }
                  } else {
                     this.h.bi.d(☃xx);
                  }
               }

               if (this.m == null) {
                  if (!this.w && Mouse.getEventButtonState()) {
                     this.n();
                  }
               } else if (this.m != null) {
                  this.m.k();
               }
            }
         }

         if (this.ag > 0) {
            this.ag--;
         }

         this.A.c("keyboard");

         while (Keyboard.next()) {
            int ☃x = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
            avb.a(☃x, Keyboard.getEventKeyState());
            if (Keyboard.getEventKeyState()) {
               avb.a(☃x);
            }

            if (this.ax > 0L) {
               if (J() - this.ax >= 6000L) {
                  throw new e(new b("Manually triggered debug crash", new Throwable()));
               }

               if (!Keyboard.isKeyDown(46) || !Keyboard.isKeyDown(61)) {
                  this.ax = -1L;
               }
            } else if (Keyboard.isKeyDown(46) && Keyboard.isKeyDown(61)) {
               this.ax = J();
            }

            this.Z();
            if (Keyboard.getEventKeyState()) {
               if (☃x == 62 && this.o != null) {
                  this.o.c();
               }

               if (this.m != null) {
                  this.m.l();
               } else {
                  if (☃x == 1) {
                     this.p();
                  }

                  if (☃x == 32 && Keyboard.isKeyDown(61) && this.q != null) {
                     this.q.d().a();
                  }

                  if (☃x == 31 && Keyboard.isKeyDown(61)) {
                     this.e();
                  }

                  if (☃x == 17 && Keyboard.isKeyDown(61)) {
                  }

                  if (☃x == 18 && Keyboard.isKeyDown(61)) {
                  }

                  if (☃x == 47 && Keyboard.isKeyDown(61)) {
                  }

                  if (☃x == 38 && Keyboard.isKeyDown(61)) {
                  }

                  if (☃x == 22 && Keyboard.isKeyDown(61)) {
                  }

                  if (☃x == 20 && Keyboard.isKeyDown(61)) {
                     this.e();
                  }

                  if (☃x == 33 && Keyboard.isKeyDown(61)) {
                     this.t.a(avh.a.f, axu.r() ? -1 : 1);
                  }

                  if (☃x == 30 && Keyboard.isKeyDown(61)) {
                     this.g.a();
                  }

                  if (☃x == 35 && Keyboard.isKeyDown(61)) {
                     this.t.y = !this.t.y;
                     this.t.b();
                  }

                  if (☃x == 48 && Keyboard.isKeyDown(61)) {
                     this.aa.b(!this.aa.b());
                  }

                  if (☃x == 25 && Keyboard.isKeyDown(61)) {
                     this.t.z = !this.t.z;
                     this.t.b();
                  }

                  if (☃x == 59) {
                     this.t.aA = !this.t.aA;
                  }

                  if (☃x == 61) {
                     this.t.aC = !this.t.aC;
                     this.t.aD = axu.r();
                     this.t.aE = axu.s();
                  }

                  if (this.t.ao.f()) {
                     this.t.aB++;
                     if (this.t.aB > 2) {
                        this.t.aB = 0;
                     }

                     if (this.t.aB == 0) {
                        this.o.a(this.ac());
                     } else if (this.t.aB == 1) {
                        this.o.a(null);
                     }

                     this.g.m();
                  }

                  if (this.t.ap.f()) {
                     this.t.aG = !this.t.aG;
                  }
               }

               if (this.t.aC && this.t.aD) {
                  if (☃x == 11) {
                     this.b(0);
                  }

                  for (int ☃xxx = 0; ☃xxx < 9; ☃xxx++) {
                     if (☃x == 2 + ☃xxx) {
                        this.b(☃xxx + 1);
                     }
                  }
               }
            }
         }

         for (int ☃xxxx = 0; ☃xxxx < 9; ☃xxxx++) {
            if (this.t.aw[☃xxxx].f()) {
               if (this.h.v()) {
                  this.q.g().a(☃xxxx);
               } else {
                  this.h.bi.c = ☃xxxx;
               }
            }
         }

         boolean ☃xxxxx = this.t.m != wn.b.c;

         while (this.t.af.f()) {
            if (this.c.j()) {
               this.h.u();
            } else {
               this.u().a(new ig(ig.a.c));
               this.a(new azc(this.h));
            }
         }

         while (this.t.ah.f()) {
            if (!this.h.v()) {
               this.h.a(axu.q());
            }
         }

         while (this.t.ak.f() && ☃xxxxx) {
            this.a(new awv());
         }

         if (this.m == null && this.t.am.f() && ☃xxxxx) {
            this.a(new awv("/"));
         }

         if (this.h.bS()) {
            if (!this.t.ag.d()) {
               this.c.c(this.h);
            }

            while (this.t.ai.f()) {
            }

            while (this.t.ag.f()) {
            }

            while (this.t.aj.f()) {
            }
         } else {
            while (this.t.ai.f()) {
               this.aw();
            }

            while (this.t.ag.f()) {
               this.ax();
            }

            while (this.t.aj.f()) {
               this.az();
            }
         }

         if (this.t.ag.d() && this.ap == 0 && !this.h.bS()) {
            this.ax();
         }

         this.b(this.m == null && this.t.ai.d() && this.w);
      }

      if (this.f != null) {
         if (this.h != null) {
            this.as++;
            if (this.as == 30) {
               this.as = 0;
               this.f.h(this.h);
            }
         }

         this.A.c("gameRenderer");
         if (!this.af) {
            this.o.e();
         }

         this.A.c("levelRenderer");
         if (!this.af) {
            this.g.j();
         }

         this.A.c("level");
         if (!this.af) {
            if (this.f.ac() > 0) {
               this.f.d(this.f.ac() - 1);
            }

            this.f.i();
         }
      } else if (this.o.a()) {
         this.o.b();
      }

      if (!this.af) {
         this.aI.c();
         this.aH.c();
      }

      if (this.f != null) {
         if (!this.af) {
            this.f.a(this.f.aa() != oj.a, true);

            try {
               this.f.c();
            } catch (Throwable var8) {
               b ☃xxxxx = b.a(var8, "Exception in world tick");
               if (this.f == null) {
                  c ☃xxxxxx = ☃xxxxx.a("Affected level");
                  ☃xxxxxx.a("Problem", "Level is null!");
               } else {
                  this.f.a(☃xxxxx);
               }

               throw new e(☃xxxxx);
            }
         }

         this.A.c("animateTick");
         if (!this.af && this.f != null) {
            this.f.b(ns.c(this.h.s), ns.c(this.h.t), ns.c(this.h.u));
         }

         this.A.c("particles");
         if (!this.af) {
            this.j.a();
         }
      } else if (this.av != null) {
         this.A.c("pendingConnection");
         this.av.a();
      }

      this.A.b();
      this.x = J();
   }

   public void a(String var1, String var2, adp var3) {
      this.a(null);
      System.gc();
      atp ☃ = this.an.a(☃, false);
      ato ☃x = ☃.d();
      if (☃x == null && ☃ != null) {
         ☃x = new ato(☃, ☃);
         ☃.a(☃x);
      }

      if (☃ == null) {
         ☃ = new adp(☃x);
      }

      try {
         this.aj = new bpo(this, ☃, ☃, ☃);
         this.aj.D();
         this.aw = true;
      } catch (Throwable var10) {
         b ☃xx = b.a(var10, "Starting integrated server");
         c ☃xxx = ☃xx.a("Starting integrated server");
         ☃xxx.a("Level ID", ☃);
         ☃xxx.a("Level Name", ☃);
         throw new e(☃xx);
      }

      this.n.a(bnq.a("menu.loadingLevel"));

      while (!this.aj.ar()) {
         String ☃xx = this.aj.j();
         if (☃xx != null) {
            this.n.c(bnq.a(☃xx));
         } else {
            this.n.c("");
         }

         try {
            Thread.sleep(200L);
         } catch (InterruptedException var9) {
         }
      }

      this.a(null);
      SocketAddress ☃xx = this.aj.aq().a();
      ek ☃xxx = ek.a(☃xx);
      ☃xxx.a(new bcx(☃xxx, this, null));
      ☃xxx.a(new jc(47, ☃xx.toString(), 0, el.d));
      ☃xxx.a(new jl(this.L().e()));
      this.av = ☃xxx;
   }

   public void a(bdb var1) {
      this.a(☃, "");
   }

   public void a(bdb var1, String var2) {
      if (☃ == null) {
         bcy ☃ = this.u();
         if (☃ != null) {
            ☃.b();
         }

         if (this.aj != null && this.aj.O()) {
            this.aj.w();
            this.aj.a();
         }

         this.aj = null;
         this.p.b();
         this.o.k().a();
      }

      this.ad = null;
      this.av = null;
      if (this.n != null) {
         this.n.b(☃);
         this.n.c("");
      }

      if (☃ == null && this.f != null) {
         this.aC.f();
         this.q.i();
         this.a(null);
         this.aw = false;
      }

      this.aH.b();
      this.f = ☃;
      if (☃ != null) {
         if (this.g != null) {
            this.g.a(☃);
         }

         if (this.j != null) {
            this.j.a(☃);
         }

         if (this.h == null) {
            this.h = this.c.a(☃, new nb());
            this.c.b(this.h);
         }

         this.h.I();
         ☃.d(this.h);
         this.h.b = new bev(this.t);
         this.c.a(this.h);
         this.ad = this.h;
      } else {
         this.an.d();
         this.h = null;
      }

      System.gc();
      this.x = 0L;
   }

   public void a(int var1) {
      this.f.g();
      this.f.a();
      int ☃ = 0;
      String ☃x = null;
      if (this.h != null) {
         ☃ = this.h.F();
         this.f.e(this.h);
         ☃x = this.h.w();
      }

      this.ad = null;
      bew ☃xx = this.h;
      this.h = this.c.a(this.f, this.h == null ? new nb() : this.h.x());
      this.h.H().a(☃xx.H().c());
      this.h.am = ☃;
      this.ad = this.h;
      this.h.I();
      this.h.f(☃x);
      this.f.d(this.h);
      this.c.b(this.h);
      this.h.b = new bev(this.t);
      this.h.d(☃);
      this.c.a(this.h);
      this.h.k(☃xx.cq());
      if (this.m instanceof axe) {
         this.a(null);
      }
   }

   public final boolean t() {
      return this.au;
   }

   public bcy u() {
      return this.h != null ? this.h.a : null;
   }

   public static boolean v() {
      return S == null || !S.t.aA;
   }

   public static boolean w() {
      return S != null && S.t.i;
   }

   public static boolean x() {
      return S != null && S.t.j != 0;
   }

   private void az() {
      if (this.s != null) {
         boolean ☃ = this.h.bA.d;
         int ☃x = 0;
         boolean ☃xx = false;
         akw ☃xxx = null;
         zw ☃xxxx;
         if (this.s.a == auh.a.b) {
            cj ☃xxxxx = this.s.a();
            afh ☃xxxxxx = this.f.p(☃xxxxx).c();
            if (☃xxxxxx.t() == arm.a) {
               return;
            }

            ☃xxxx = ☃xxxxxx.c((adm)this.f, ☃xxxxx);
            if (☃xxxx == null) {
               return;
            }

            if (☃ && axu.q()) {
               ☃xxx = this.f.s(☃xxxxx);
            }

            afh ☃xxxxxxx = ☃xxxx instanceof yo && !☃xxxxxx.M() ? afh.a(☃xxxx) : ☃xxxxxx;
            ☃x = ☃xxxxxxx.j(this.f, ☃xxxxx);
            ☃xx = ☃xxxx.k();
         } else {
            if (this.s.a != auh.a.c || this.s.d == null || !☃) {
               return;
            }

            if (this.s.d instanceof uq) {
               ☃xxxx = zy.an;
            } else if (this.s.d instanceof up) {
               ☃xxxx = zy.cn;
            } else if (this.s.d instanceof uo) {
               uo ☃xxxxxxx = (uo)this.s.d;
               zx ☃xxxxxxxx = ☃xxxxxxx.o();
               if (☃xxxxxxxx == null) {
                  ☃xxxx = zy.bP;
               } else {
                  ☃xxxx = ☃xxxxxxxx.b();
                  ☃x = ☃xxxxxxxx.i();
                  ☃xx = true;
               }
            } else if (this.s.d instanceof va) {
               va ☃xxxxxxx = (va)this.s.d;
               switch (☃xxxxxxx.s()) {
                  case c:
                     ☃xxxx = zy.aO;
                     break;
                  case b:
                     ☃xxxx = zy.aN;
                     break;
                  case d:
                     ☃xxxx = zy.ch;
                     break;
                  case f:
                     ☃xxxx = zy.ci;
                     break;
                  case g:
                     ☃xxxx = zy.cp;
                     break;
                  default:
                     ☃xxxx = zy.az;
               }
            } else if (this.s.d instanceof ux) {
               ☃xxxx = zy.aE;
            } else if (this.s.d instanceof um) {
               ☃xxxx = zy.cj;
            } else {
               ☃xxxx = zy.bJ;
               ☃x = pm.a(this.s.d);
               ☃xx = true;
               if (!pm.a.containsKey(☃x)) {
                  return;
               }
            }
         }

         wm ☃xxxxxxx = this.h.bi;
         if (☃xxx == null) {
            ☃xxxxxxx.a(☃xxxx, ☃x, ☃xx, ☃);
         } else {
            zx ☃xxxxxxxx = this.a(☃xxxx, ☃x, ☃xxx);
            ☃xxxxxxx.a(☃xxxxxxx.c, ☃xxxxxxxx);
         }

         if (☃) {
            int ☃xxxxxxxx = this.h.bj.c.size() - 9 + ☃xxxxxxx.c;
            this.c.a(☃xxxxxxx.a(☃xxxxxxx.c), ☃xxxxxxxx);
         }
      }
   }

   private zx a(zw var1, int var2, akw var3) {
      zx ☃ = new zx(☃, 1, ☃);
      dn ☃x = new dn();
      ☃.b(☃x);
      if (☃ == zy.bX && ☃x.c("Owner")) {
         dn ☃xx = ☃x.m("Owner");
         dn ☃xxx = new dn();
         ☃xxx.a("SkullOwner", ☃xx);
         ☃.d(☃xxx);
         return ☃;
      } else {
         ☃.a("BlockEntityTag", ☃x);
         dn ☃xx = new dn();
         du ☃xxx = new du();
         ☃xxx.a(new ea("(+NBT)"));
         ☃xx.a("Lore", ☃xxx);
         ☃.a("display", ☃xx);
         return ☃;
      }
   }

   public b b(b var1) {
      ☃.g().a("Launched Version", new Callable<String>() {
         public String a() {
            return ave.this.al;
         }
      });
      ☃.g().a("LWJGL", new Callable<String>() {
         public String a() {
            return Sys.getVersion();
         }
      });
      ☃.g().a("OpenGL", new Callable<String>() {
         public String a() {
            return GL11.glGetString(7937) + " GL version " + GL11.glGetString(7938) + ", " + GL11.glGetString(7936);
         }
      });
      ☃.g().a("GL Caps", new Callable<String>() {
         public String a() {
            return bqs.c();
         }
      });
      ☃.g().a("Using VBOs", new Callable<String>() {
         public String a() {
            return ave.this.t.u ? "Yes" : "No";
         }
      });
      ☃.g()
         .a(
            "Is Modded",
            new Callable<String>() {
               public String a() throws Exception {
                  String ☃ = ClientBrandRetriever.getClientModName();
                  if (!☃.equals("vanilla")) {
                     return "Definitely; Client brand changed to '" + ☃ + "'";
                  } else {
                     return ave.class.getSigners() == null
                        ? "Very likely; Jar signature invalidated"
                        : "Probably not. Jar signature remains and client brand is untouched.";
                  }
               }
            }
         );
      ☃.g().a("Type", new Callable<String>() {
         public String a() throws Exception {
            return "Client (map_client.txt)";
         }
      });
      ☃.g().a("Resource Packs", new Callable<String>() {
         public String a() throws Exception {
            StringBuilder ☃ = new StringBuilder();

            for (String ☃x : ave.this.t.k) {
               if (☃.length() > 0) {
                  ☃.append(", ");
               }

               ☃.append(☃x);
               if (ave.this.t.l.contains(☃x)) {
                  ☃.append(" (incompatible)");
               }
            }

            return ☃.toString();
         }
      });
      ☃.g().a("Current Language", new Callable<String>() {
         public String a() throws Exception {
            return ave.this.aD.c().toString();
         }
      });
      ☃.g().a("Profiler Position", new Callable<String>() {
         public String a() throws Exception {
            return ave.this.A.a ? ave.this.A.c() : "N/A (disabled)";
         }
      });
      ☃.g().a("CPU", new Callable<String>() {
         public String a() {
            return bqs.j();
         }
      });
      if (this.f != null) {
         this.f.a(☃);
      }

      return ☃;
   }

   public static ave A() {
      return S;
   }

   public ListenableFuture<Object> B() {
      return this.a(new Runnable() {
         @Override
         public void run() {
            ave.this.e();
         }
      });
   }

   @Override
   public void a(or var1) {
      ☃.a("fps", ao);
      ☃.a("vsync_enabled", this.t.t);
      ☃.a("display_frequency", Display.getDisplayMode().getFrequency());
      ☃.a("display_type", this.T ? "fullscreen" : "windowed");
      ☃.a("run_time", (MinecraftServer.az() - ☃.g()) / 60L * 1000L);
      ☃.a("current_action", this.aA());
      String ☃ = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? "little" : "big";
      ☃.a("endianness", ☃);
      ☃.a("resource_packs", this.aC.c().size());
      int ☃x = 0;

      for (bnm.a ☃xx : this.aC.c()) {
         ☃.a("resource_pack[" + ☃x++ + "]", ☃xx.d());
      }

      if (this.aj != null && this.aj.av() != null) {
         ☃.a("snooper_partner", this.aj.av().f());
      }
   }

   private String aA() {
      if (this.aj != null) {
         return this.aj.b() ? "hosting_lan" : "singleplayer";
      } else if (this.Q != null) {
         return this.Q.d() ? "playing_lan" : "multiplayer";
      } else {
         return "out_of_game";
      }
   }

   @Override
   public void b(or var1) {
      ☃.b("opengl_version", GL11.glGetString(7938));
      ☃.b("opengl_vendor", GL11.glGetString(7936));
      ☃.b("client_brand", ClientBrandRetriever.getClientModName());
      ☃.b("launched_version", this.al);
      ContextCapabilities ☃ = GLContext.getCapabilities();
      ☃.b("gl_caps[ARB_arrays_of_arrays]", ☃.GL_ARB_arrays_of_arrays);
      ☃.b("gl_caps[ARB_base_instance]", ☃.GL_ARB_base_instance);
      ☃.b("gl_caps[ARB_blend_func_extended]", ☃.GL_ARB_blend_func_extended);
      ☃.b("gl_caps[ARB_clear_buffer_object]", ☃.GL_ARB_clear_buffer_object);
      ☃.b("gl_caps[ARB_color_buffer_float]", ☃.GL_ARB_color_buffer_float);
      ☃.b("gl_caps[ARB_compatibility]", ☃.GL_ARB_compatibility);
      ☃.b("gl_caps[ARB_compressed_texture_pixel_storage]", ☃.GL_ARB_compressed_texture_pixel_storage);
      ☃.b("gl_caps[ARB_compute_shader]", ☃.GL_ARB_compute_shader);
      ☃.b("gl_caps[ARB_copy_buffer]", ☃.GL_ARB_copy_buffer);
      ☃.b("gl_caps[ARB_copy_image]", ☃.GL_ARB_copy_image);
      ☃.b("gl_caps[ARB_depth_buffer_float]", ☃.GL_ARB_depth_buffer_float);
      ☃.b("gl_caps[ARB_compute_shader]", ☃.GL_ARB_compute_shader);
      ☃.b("gl_caps[ARB_copy_buffer]", ☃.GL_ARB_copy_buffer);
      ☃.b("gl_caps[ARB_copy_image]", ☃.GL_ARB_copy_image);
      ☃.b("gl_caps[ARB_depth_buffer_float]", ☃.GL_ARB_depth_buffer_float);
      ☃.b("gl_caps[ARB_depth_clamp]", ☃.GL_ARB_depth_clamp);
      ☃.b("gl_caps[ARB_depth_texture]", ☃.GL_ARB_depth_texture);
      ☃.b("gl_caps[ARB_draw_buffers]", ☃.GL_ARB_draw_buffers);
      ☃.b("gl_caps[ARB_draw_buffers_blend]", ☃.GL_ARB_draw_buffers_blend);
      ☃.b("gl_caps[ARB_draw_elements_base_vertex]", ☃.GL_ARB_draw_elements_base_vertex);
      ☃.b("gl_caps[ARB_draw_indirect]", ☃.GL_ARB_draw_indirect);
      ☃.b("gl_caps[ARB_draw_instanced]", ☃.GL_ARB_draw_instanced);
      ☃.b("gl_caps[ARB_explicit_attrib_location]", ☃.GL_ARB_explicit_attrib_location);
      ☃.b("gl_caps[ARB_explicit_uniform_location]", ☃.GL_ARB_explicit_uniform_location);
      ☃.b("gl_caps[ARB_fragment_layer_viewport]", ☃.GL_ARB_fragment_layer_viewport);
      ☃.b("gl_caps[ARB_fragment_program]", ☃.GL_ARB_fragment_program);
      ☃.b("gl_caps[ARB_fragment_shader]", ☃.GL_ARB_fragment_shader);
      ☃.b("gl_caps[ARB_fragment_program_shadow]", ☃.GL_ARB_fragment_program_shadow);
      ☃.b("gl_caps[ARB_framebuffer_object]", ☃.GL_ARB_framebuffer_object);
      ☃.b("gl_caps[ARB_framebuffer_sRGB]", ☃.GL_ARB_framebuffer_sRGB);
      ☃.b("gl_caps[ARB_geometry_shader4]", ☃.GL_ARB_geometry_shader4);
      ☃.b("gl_caps[ARB_gpu_shader5]", ☃.GL_ARB_gpu_shader5);
      ☃.b("gl_caps[ARB_half_float_pixel]", ☃.GL_ARB_half_float_pixel);
      ☃.b("gl_caps[ARB_half_float_vertex]", ☃.GL_ARB_half_float_vertex);
      ☃.b("gl_caps[ARB_instanced_arrays]", ☃.GL_ARB_instanced_arrays);
      ☃.b("gl_caps[ARB_map_buffer_alignment]", ☃.GL_ARB_map_buffer_alignment);
      ☃.b("gl_caps[ARB_map_buffer_range]", ☃.GL_ARB_map_buffer_range);
      ☃.b("gl_caps[ARB_multisample]", ☃.GL_ARB_multisample);
      ☃.b("gl_caps[ARB_multitexture]", ☃.GL_ARB_multitexture);
      ☃.b("gl_caps[ARB_occlusion_query2]", ☃.GL_ARB_occlusion_query2);
      ☃.b("gl_caps[ARB_pixel_buffer_object]", ☃.GL_ARB_pixel_buffer_object);
      ☃.b("gl_caps[ARB_seamless_cube_map]", ☃.GL_ARB_seamless_cube_map);
      ☃.b("gl_caps[ARB_shader_objects]", ☃.GL_ARB_shader_objects);
      ☃.b("gl_caps[ARB_shader_stencil_export]", ☃.GL_ARB_shader_stencil_export);
      ☃.b("gl_caps[ARB_shader_texture_lod]", ☃.GL_ARB_shader_texture_lod);
      ☃.b("gl_caps[ARB_shadow]", ☃.GL_ARB_shadow);
      ☃.b("gl_caps[ARB_shadow_ambient]", ☃.GL_ARB_shadow_ambient);
      ☃.b("gl_caps[ARB_stencil_texturing]", ☃.GL_ARB_stencil_texturing);
      ☃.b("gl_caps[ARB_sync]", ☃.GL_ARB_sync);
      ☃.b("gl_caps[ARB_tessellation_shader]", ☃.GL_ARB_tessellation_shader);
      ☃.b("gl_caps[ARB_texture_border_clamp]", ☃.GL_ARB_texture_border_clamp);
      ☃.b("gl_caps[ARB_texture_buffer_object]", ☃.GL_ARB_texture_buffer_object);
      ☃.b("gl_caps[ARB_texture_cube_map]", ☃.GL_ARB_texture_cube_map);
      ☃.b("gl_caps[ARB_texture_cube_map_array]", ☃.GL_ARB_texture_cube_map_array);
      ☃.b("gl_caps[ARB_texture_non_power_of_two]", ☃.GL_ARB_texture_non_power_of_two);
      ☃.b("gl_caps[ARB_uniform_buffer_object]", ☃.GL_ARB_uniform_buffer_object);
      ☃.b("gl_caps[ARB_vertex_blend]", ☃.GL_ARB_vertex_blend);
      ☃.b("gl_caps[ARB_vertex_buffer_object]", ☃.GL_ARB_vertex_buffer_object);
      ☃.b("gl_caps[ARB_vertex_program]", ☃.GL_ARB_vertex_program);
      ☃.b("gl_caps[ARB_vertex_shader]", ☃.GL_ARB_vertex_shader);
      ☃.b("gl_caps[EXT_bindable_uniform]", ☃.GL_EXT_bindable_uniform);
      ☃.b("gl_caps[EXT_blend_equation_separate]", ☃.GL_EXT_blend_equation_separate);
      ☃.b("gl_caps[EXT_blend_func_separate]", ☃.GL_EXT_blend_func_separate);
      ☃.b("gl_caps[EXT_blend_minmax]", ☃.GL_EXT_blend_minmax);
      ☃.b("gl_caps[EXT_blend_subtract]", ☃.GL_EXT_blend_subtract);
      ☃.b("gl_caps[EXT_draw_instanced]", ☃.GL_EXT_draw_instanced);
      ☃.b("gl_caps[EXT_framebuffer_multisample]", ☃.GL_EXT_framebuffer_multisample);
      ☃.b("gl_caps[EXT_framebuffer_object]", ☃.GL_EXT_framebuffer_object);
      ☃.b("gl_caps[EXT_framebuffer_sRGB]", ☃.GL_EXT_framebuffer_sRGB);
      ☃.b("gl_caps[EXT_geometry_shader4]", ☃.GL_EXT_geometry_shader4);
      ☃.b("gl_caps[EXT_gpu_program_parameters]", ☃.GL_EXT_gpu_program_parameters);
      ☃.b("gl_caps[EXT_gpu_shader4]", ☃.GL_EXT_gpu_shader4);
      ☃.b("gl_caps[EXT_multi_draw_arrays]", ☃.GL_EXT_multi_draw_arrays);
      ☃.b("gl_caps[EXT_packed_depth_stencil]", ☃.GL_EXT_packed_depth_stencil);
      ☃.b("gl_caps[EXT_paletted_texture]", ☃.GL_EXT_paletted_texture);
      ☃.b("gl_caps[EXT_rescale_normal]", ☃.GL_EXT_rescale_normal);
      ☃.b("gl_caps[EXT_separate_shader_objects]", ☃.GL_EXT_separate_shader_objects);
      ☃.b("gl_caps[EXT_shader_image_load_store]", ☃.GL_EXT_shader_image_load_store);
      ☃.b("gl_caps[EXT_shadow_funcs]", ☃.GL_EXT_shadow_funcs);
      ☃.b("gl_caps[EXT_shared_texture_palette]", ☃.GL_EXT_shared_texture_palette);
      ☃.b("gl_caps[EXT_stencil_clear_tag]", ☃.GL_EXT_stencil_clear_tag);
      ☃.b("gl_caps[EXT_stencil_two_side]", ☃.GL_EXT_stencil_two_side);
      ☃.b("gl_caps[EXT_stencil_wrap]", ☃.GL_EXT_stencil_wrap);
      ☃.b("gl_caps[EXT_texture_3d]", ☃.GL_EXT_texture_3d);
      ☃.b("gl_caps[EXT_texture_array]", ☃.GL_EXT_texture_array);
      ☃.b("gl_caps[EXT_texture_buffer_object]", ☃.GL_EXT_texture_buffer_object);
      ☃.b("gl_caps[EXT_texture_integer]", ☃.GL_EXT_texture_integer);
      ☃.b("gl_caps[EXT_texture_lod_bias]", ☃.GL_EXT_texture_lod_bias);
      ☃.b("gl_caps[EXT_texture_sRGB]", ☃.GL_EXT_texture_sRGB);
      ☃.b("gl_caps[EXT_vertex_shader]", ☃.GL_EXT_vertex_shader);
      ☃.b("gl_caps[EXT_vertex_weighting]", ☃.GL_EXT_vertex_weighting);
      ☃.b("gl_caps[gl_max_vertex_uniforms]", GL11.glGetInteger(35658));
      GL11.glGetError();
      ☃.b("gl_caps[gl_max_fragment_uniforms]", GL11.glGetInteger(35657));
      GL11.glGetError();
      ☃.b("gl_caps[gl_max_vertex_attribs]", GL11.glGetInteger(34921));
      GL11.glGetError();
      ☃.b("gl_caps[gl_max_vertex_texture_image_units]", GL11.glGetInteger(35660));
      GL11.glGetError();
      ☃.b("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(34930));
      GL11.glGetError();
      ☃.b("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(35071));
      GL11.glGetError();
      ☃.b("gl_max_texture_size", C());
   }

   public static int C() {
      for (int ☃ = 16384; ☃ > 0; ☃ >>= 1) {
         GL11.glTexImage2D(32868, 0, 6408, ☃, ☃, 0, 6408, 5121, (ByteBuffer)null);
         int ☃x = GL11.glGetTexLevelParameteri(32868, 0, 4096);
         if (☃x != 0) {
            return ☃;
         }
      }

      return -1;
   }

   @Override
   public boolean ad() {
      return this.t.r;
   }

   public void a(bde var1) {
      this.Q = ☃;
   }

   public bde D() {
      return this.Q;
   }

   public boolean E() {
      return this.aw;
   }

   public boolean F() {
      return this.aw && this.aj != null;
   }

   public bpo G() {
      return this.aj;
   }

   public static void H() {
      if (S != null) {
         bpo ☃ = S.G();
         if (☃ != null) {
            ☃.t();
         }
      }
   }

   public or I() {
      return this.Z;
   }

   public static long J() {
      return Sys.getTime() * 1000L / Sys.getTimerResolution();
   }

   public boolean K() {
      return this.T;
   }

   public avm L() {
      return this.ae;
   }

   public PropertyMap M() {
      return this.O;
   }

   public PropertyMap N() {
      if (this.P.isEmpty()) {
         GameProfile ☃ = this.aa().fillProfileProperties(this.ae.e(), false);
         this.P.putAll(☃.getProperties());
      }

      return this.P;
   }

   public Proxy O() {
      return this.am;
   }

   public bmj P() {
      return this.R;
   }

   public bni Q() {
      return this.ay;
   }

   public bnm R() {
      return this.aC;
   }

   public bns S() {
      return this.aD;
   }

   public bmh T() {
      return this.aG;
   }

   public boolean U() {
      return this.at;
   }

   public boolean V() {
      return this.af;
   }

   public bpz W() {
      return this.aH;
   }

   public bpv.a X() {
      if (this.h != null) {
         if (this.h.o.t instanceof ann) {
            return bpv.a.e;
         } else if (this.h.o.t instanceof anp) {
            return bfc.c != null && bfc.b > 0 ? bpv.a.f : bpv.a.g;
         } else {
            return this.h.bA.d && this.h.bA.c ? bpv.a.c : bpv.a.b;
         }
      } else {
         return bpv.a.a;
      }
   }

   public bqm Y() {
      return this.aE;
   }

   public void Z() {
      int ☃ = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() : Keyboard.getEventKey();
      if (☃ != 0 && !Keyboard.isRepeatEvent()) {
         if (!(this.m instanceof ayj) || ((ayj)this.m).g <= J() - 20L) {
            if (Keyboard.getEventKeyState()) {
               if (☃ == this.t.as.i()) {
                  if (this.Y().k()) {
                     this.Y().r();
                  } else if (this.Y().j()) {
                     this.a(new awy(new awx() {
                        @Override
                        public void a(boolean var1, int var2) {
                           if (☃) {
                              ave.this.Y().q();
                           }

                           ave.this.a(null);
                        }
                     }, bnq.a("stream.confirm_start"), "", 0));
                  } else if (!this.Y().A() || !this.Y().i()) {
                     baa.a(this.m);
                  } else if (this.f != null) {
                     this.q.d().a(new fa("Not ready to start streaming yet!"));
                  }
               } else if (☃ == this.t.at.i()) {
                  if (this.Y().k()) {
                     if (this.Y().l()) {
                        this.Y().o();
                     } else {
                        this.Y().n();
                     }
                  }
               } else if (☃ == this.t.au.i()) {
                  if (this.Y().k()) {
                     this.Y().m();
                  }
               } else if (☃ == this.t.av.i()) {
                  this.aE.a(true);
               } else if (☃ == this.t.aq.i()) {
                  this.q();
               } else if (☃ == this.t.an.i()) {
                  this.q.d().a(avj.a(this.v, this.d, this.e, this.aF));
               }
            } else if (☃ == this.t.av.i()) {
               this.aE.a(false);
            }
         }
      }
   }

   public MinecraftSessionService aa() {
      return this.aK;
   }

   public bnp ab() {
      return this.aL;
   }

   public pk ac() {
      return this.ad;
   }

   public void a(pk var1) {
      this.ad = ☃;
      this.o.a(☃);
   }

   public <V> ListenableFuture<V> a(Callable<V> var1) {
      Validate.notNull(☃);
      if (!this.aJ()) {
         ListenableFutureTask<V> ☃ = ListenableFutureTask.create(☃);
         synchronized (this.aM) {
            this.aM.add(☃);
            return ☃;
         }
      } else {
         try {
            return Futures.immediateFuture(☃.call());
         } catch (Exception var6) {
            return Futures.immediateFailedCheckedFuture(var6);
         }
      }
   }

   @Override
   public ListenableFuture<Object> a(Runnable var1) {
      Validate.notNull(☃);
      return this.a(Executors.callable(☃));
   }

   @Override
   public boolean aJ() {
      return Thread.currentThread() == this.aO;
   }

   public bgd ae() {
      return this.aQ;
   }

   public biu af() {
      return this.aa;
   }

   public bjh ag() {
      return this.ab;
   }

   public bfn ah() {
      return this.ac;
   }

   public static int ai() {
      return ao;
   }

   public nh aj() {
      return this.y;
   }

   public static Map<String, String> ak() {
      Map<String, String> ☃ = Maps.newHashMap();
      ☃.put("X-Minecraft-Username", A().L().c());
      ☃.put("X-Minecraft-UUID", A().L().b());
      ☃.put("X-Minecraft-Version", "1.8.9");
      return ☃;
   }

   public boolean al() {
      return this.X;
   }

   public void a(boolean var1) {
      this.X = ☃;
   }
}
